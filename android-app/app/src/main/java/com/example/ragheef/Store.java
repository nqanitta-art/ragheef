package com.example.ragheef;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * مخزن بيانات التطبيق على الجهاز (بدون خادم).
 * الأدوار الثلاثة بتقرأ من نفس المخزن: حجز المواطن بيظهر عند النقطة، وطلب النقطة بيوصل المخبز.
 */
public final class Store {

    /** حصة المواطن اليومية. */
    public static final int DAILY_LOAVES = 10;
    /** موعد التسليم الافتراضي: 7:00 صباحاً (بالدقائق من بداية اليوم). */
    public static final int DEFAULT_DELIVERY_MINUTES = 7 * 60;

    // حالات الحجز
    public static final String CONFIRMED = "confirmed";
    public static final String PICKED_UP = "picked_up";
    // حالات طلب التوريد
    public static final String PENDING = "pending";
    public static final String APPROVED = "approved";
    public static final String DELIVERED = "delivered";
    public static final String REJECTED = "rejected";
    // مشتركة
    public static final String CANCELLED = "cancelled";

    private static final String PREFS = "ragheef_store";
    private static final String KEY_STATE = "state";

    private static Store instance;

    final List<Account> accounts = new ArrayList<>();
    final List<Point> points = new ArrayList<>();
    final List<Booking> bookings = new ArrayList<>();
    final List<Supply> supplies = new ArrayList<>();
    private int nextCode = 4837;
    private String sessionId = "";

    private final SharedPreferences prefs;

    public static synchronized Store get(Context context) {
        if (instance == null) {
            instance = new Store(context.getApplicationContext());
        }
        return instance;
    }

    private Store(Context context) {
        prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String saved = prefs.getString(KEY_STATE, null);
        if (saved == null) {
            DemoData.fill(context, this);
            save();
            return;
        }
        try {
            read(new JSONObject(saved));
        } catch (JSONException e) {
            throw new IllegalStateException("Saved data is corrupted", e);
        }
    }

    // ===================== الحسابات =====================

    /** الحساب المسجّل دخوله حالياً، أو null. */
    public Account current() {
        return accountById(sessionId);
    }

    public Account accountById(String id) {
        for (Account a : accounts) {
            if (a.id.equals(id)) {
                return a;
            }
        }
        return null;
    }

    /** يبحث برقم الهاتف أو البريد. */
    public Account findAccount(String identifier) {
        String phone = normalizePhone(identifier);
        String email = normalizeEmail(identifier);
        for (Account a : accounts) {
            if (a.phone.equals(phone) || a.email.equals(email)) {
                return a;
            }
        }
        return null;
    }

    /** بيرجع الحساب إذا كلمة المرور صحيحة، وبيبدأ الجلسة. */
    public Account login(String identifier, String password) {
        Account account = findAccount(identifier);
        if (account == null || !MessageDigest.isEqual(
                account.hash.getBytes(), hash(password, account.salt).getBytes())) {
            return null;
        }
        sessionId = account.id;
        save();
        return account;
    }

    public void logout() {
        sessionId = "";
        save();
    }

    public void register(String role, String org, String name, String phone, String email,
                         String city, String password) {
        Account a = addAccount(UUID.randomUUID().toString(), role, org, name, phone, email, city, password);
        if (NavHelper.ROLE_POINT.equals(role)) {
            // نقطة جديدة: ما عندها خبز لحد ما يوصلها أول توريد
            points.add(new Point(a.id, org, city, 0, 0, true));
        }
        save();
    }

    Account addAccount(String id, String role, String org, String name, String phone, String email,
                       String city, String password) {
        Account a = new Account();
        a.id = id;
        a.role = role;
        a.org = org;
        a.name = name;
        a.phone = normalizePhone(phone);
        a.email = normalizeEmail(email);
        a.city = city;
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);
        a.salt = Base64.encodeToString(salt, Base64.NO_WRAP);
        a.hash = hash(password, a.salt);
        accounts.add(a);
        return a;
    }

    public void updateAccount(Account a, String org, String name, String phone, String email, String city) {
        a.org = org;
        a.name = name;
        a.phone = normalizePhone(phone);
        a.email = normalizeEmail(email);
        a.city = city;
        Point point = point(a.id);
        if (point != null) {
            point.name = org;
            point.address = city;
        }
        for (Booking b : bookings) {
            if (b.ownerId.equals(a.id)) {
                b.person = name;
            }
        }
        save();
    }

    public List<Account> bakeries() {
        List<Account> out = new ArrayList<>();
        for (Account a : accounts) {
            if (NavHelper.ROLE_BAKERY.equals(a.role)) {
                out.add(a);
            }
        }
        return out;
    }

    // ===================== النقاط والحجوزات =====================

    public Point point(String id) {
        for (Point p : points) {
            if (p.id.equals(id)) {
                return p;
            }
        }
        return null;
    }

    /** حجز اليوم: المؤكد، أو اللي تم استلامه اليوم. بيرجع null إذا ما في. */
    public Booking todayBooking(String ownerId) {
        Booking pickedToday = null;
        for (Booking b : bookingsOf(ownerId)) {
            if (CONFIRMED.equals(b.status)) {
                return b;
            }
            if (pickedToday == null && PICKED_UP.equals(b.status) && UiUtils.isToday(b.at)) {
                pickedToday = b;
            }
        }
        return pickedToday;
    }

    /** حجوزات مواطن، الأحدث أولاً. */
    public List<Booking> bookingsOf(String ownerId) {
        List<Booking> out = new ArrayList<>();
        for (Booking b : bookings) {
            if (b.ownerId.equals(ownerId)) {
                out.add(b);
            }
        }
        Collections.sort(out, (a, b) -> Long.compare(b.at, a.at));
        return out;
    }

    /** حجوزات نقطة، الأحدث أولاً. */
    public List<Booking> bookingsAt(String pointId) {
        List<Booking> out = new ArrayList<>();
        for (Booking b : bookings) {
            if (b.pointId.equals(pointId)) {
                out.add(b);
            }
        }
        Collections.sort(out, (a, b) -> Long.compare(b.at, a.at));
        return out;
    }

    /** يحجز الحصة من نقطة، أو ينقل الحجز المؤكد إلها. بيرجع false إذا ما بزبط. */
    public boolean book(Account citizen, Point target) {
        Booking today = todayBooking(citizen.id);
        if (!target.canBook() || (today != null && PICKED_UP.equals(today.status))) {
            return false;
        }
        if (today != null) {
            release(today);
            today.pointId = target.id;
            today.at = System.currentTimeMillis();
        } else {
            bookings.add(new Booking(String.format(Locale.US, "RG-%04d", nextCode++), citizen.id,
                    citizen.name, target.id, DAILY_LOAVES, CONFIRMED, System.currentTimeMillis()));
        }
        target.reserved += DAILY_LOAVES;
        save();
        return true;
    }

    public void cancelBooking(Booking booking) {
        if (!CONFIRMED.equals(booking.status)) {
            return;
        }
        release(booking);
        booking.status = CANCELLED;
        save();
    }

    private void release(Booking booking) {
        Point point = point(booking.pointId);
        if (point != null) {
            point.reserved = Math.max(0, point.reserved - booking.loaves);
        }
    }

    public void confirmPickup(Booking booking) {
        booking.status = PICKED_UP;
        booking.at = System.currentTimeMillis();
        save();
    }

    // ===================== التوريد =====================

    /** طلبات نقطة، الأحدث أولاً. */
    public List<Supply> suppliesOf(String pointId) {
        List<Supply> out = new ArrayList<>();
        for (Supply s : supplies) {
            if (s.pointId.equals(pointId)) {
                out.add(s);
            }
        }
        Collections.sort(out, (a, b) -> Long.compare(b.at, a.at));
        return out;
    }

    /** طلبات مخبز بحالة معينة. */
    public List<Supply> suppliesFor(String bakeryId, String status) {
        List<Supply> out = new ArrayList<>();
        for (Supply s : supplies) {
            if (s.bakeryId.equals(bakeryId) && s.status.equals(status)) {
                out.add(s);
            }
        }
        Collections.sort(out, (a, b) -> Integer.compare(a.minutes, b.minutes));
        return out;
    }

    public void requestSupply(String pointId, String bakeryId, int qty) {
        supplies.add(new Supply(pointId, bakeryId, qty, DEFAULT_DELIVERY_MINUTES, PENDING,
                System.currentTimeMillis()));
        save();
    }

    /** الموافقة بتخصم الكمية من المتاح. بيرجع false إذا المتاح ما بكفي. */
    public boolean approve(Supply supply, Account bakery) {
        if (!PENDING.equals(supply.status) || supply.qty > bakery.available) {
            return false;
        }
        bakery.available -= supply.qty;
        supply.status = APPROVED;
        save();
        return true;
    }

    /** تم التسليم: الكمية بتنضاف لرصيد النقطة وبتصير متاحة للحجز. */
    public void deliver(Supply supply) {
        if (!APPROVED.equals(supply.status)) {
            return;
        }
        supply.status = DELIVERED;
        Point point = point(supply.pointId);
        if (point != null) {
            point.received += supply.qty;
        }
        save();
    }

    public void setStatus(Supply supply, String status) {
        supply.status = status;
        save();
    }

    // ===================== الحفظ =====================

    public void save() {
        try {
            prefs.edit().putString(KEY_STATE, write().toString()).apply();
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
    }

    private JSONObject write() throws JSONException {
        JSONArray a = new JSONArray();
        for (Account x : accounts) {
            a.put(new JSONObject().put("id", x.id).put("role", x.role).put("org", x.org)
                    .put("name", x.name).put("phone", x.phone).put("email", x.email).put("city", x.city)
                    .put("salt", x.salt).put("hash", x.hash).put("available", x.available));
        }
        JSONArray p = new JSONArray();
        for (Point x : points) {
            p.put(new JSONObject().put("id", x.id).put("name", x.name).put("address", x.address)
                    .put("received", x.received).put("reserved", x.reserved).put("open", x.open));
        }
        JSONArray b = new JSONArray();
        for (Booking x : bookings) {
            b.put(new JSONObject().put("code", x.code).put("owner", x.ownerId).put("person", x.person)
                    .put("point", x.pointId).put("loaves", x.loaves).put("status", x.status).put("at", x.at));
        }
        JSONArray s = new JSONArray();
        for (Supply x : supplies) {
            s.put(new JSONObject().put("point", x.pointId).put("bakery", x.bakeryId).put("qty", x.qty)
                    .put("minutes", x.minutes).put("status", x.status).put("at", x.at));
        }
        return new JSONObject().put("accounts", a).put("points", p).put("bookings", b)
                .put("supplies", s).put("nextCode", nextCode).put("session", sessionId);
    }

    private void read(JSONObject root) throws JSONException {
        JSONArray a = root.getJSONArray("accounts");
        for (int i = 0; i < a.length(); i++) {
            JSONObject o = a.getJSONObject(i);
            Account x = new Account();
            x.id = o.getString("id");
            x.role = o.getString("role");
            x.org = o.getString("org");
            x.name = o.getString("name");
            x.phone = o.getString("phone");
            x.email = o.getString("email");
            x.city = o.getString("city");
            x.salt = o.getString("salt");
            x.hash = o.getString("hash");
            x.available = o.getInt("available");
            accounts.add(x);
        }
        JSONArray p = root.getJSONArray("points");
        for (int i = 0; i < p.length(); i++) {
            JSONObject o = p.getJSONObject(i);
            points.add(new Point(o.getString("id"), o.getString("name"), o.getString("address"),
                    o.getInt("received"), o.getInt("reserved"), o.getBoolean("open")));
        }
        JSONArray b = root.getJSONArray("bookings");
        for (int i = 0; i < b.length(); i++) {
            JSONObject o = b.getJSONObject(i);
            bookings.add(new Booking(o.getString("code"), o.getString("owner"), o.getString("person"),
                    o.getString("point"), o.getInt("loaves"), o.getString("status"), o.getLong("at")));
        }
        JSONArray s = root.getJSONArray("supplies");
        for (int i = 0; i < s.length(); i++) {
            JSONObject o = s.getJSONObject(i);
            supplies.add(new Supply(o.getString("point"), o.getString("bakery"), o.getInt("qty"),
                    o.getInt("minutes"), o.getString("status"), o.getLong("at")));
        }
        nextCode = root.getInt("nextCode");
        sessionId = root.getString("session");
    }

    // ===================== أدوات =====================

    private static String normalizePhone(String phone) {
        return phone.replace(" ", "");
    }

    private static String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.US);
    }

    /** كلمة المرور ما بتنحفظ كنص، بس بصمة مع salt. */
    private static String hash(String password, String salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(),
                    Base64.decode(salt, Base64.NO_WRAP), 10000, 160);
            byte[] key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(spec).getEncoded();
            return Base64.encodeToString(key, Base64.NO_WRAP);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    // ===================== النماذج =====================

    public static final class Account {
        String id;
        String role;
        /** اسم النقطة أو المخبز (فاضي للمواطن). */
        String org;
        String name;
        String phone;
        String email;
        String city;
        String salt;
        String hash;
        /** للمخبز: الكمية المتاحة للتوريد. */
        int available;

        String firstName() {
            return name.split(" ")[0];
        }
    }

    public static final class Point {
        /** نفس رقم حساب النقطة إذا إلها حساب. */
        final String id;
        String name;
        String address;
        int received;
        int reserved;
        boolean open;

        Point(String id, String name, String address, int received, int reserved, boolean open) {
            this.id = id;
            this.name = name;
            this.address = address;
            this.received = received;
            this.reserved = reserved;
            this.open = open;
        }

        int remaining() {
            return Math.max(0, received - reserved);
        }

        boolean canBook() {
            return open && remaining() >= DAILY_LOAVES;
        }
    }

    public static final class Booking {
        final String code;
        final String ownerId;
        String person;
        String pointId;
        final int loaves;
        String status;
        long at;

        Booking(String code, String ownerId, String person, String pointId, int loaves,
                String status, long at) {
            this.code = code;
            this.ownerId = ownerId;
            this.person = person;
            this.pointId = pointId;
            this.loaves = loaves;
            this.status = status;
            this.at = at;
        }
    }

    public static final class Supply {
        final String pointId;
        final String bakeryId;
        int qty;
        /** موعد التسليم بالدقائق من بداية اليوم. */
        int minutes;
        String status;
        final long at;

        Supply(String pointId, String bakeryId, int qty, int minutes, String status, long at) {
            this.pointId = pointId;
            this.bakeryId = bakeryId;
            this.qty = qty;
            this.minutes = minutes;
            this.status = status;
            this.at = at;
        }
    }
}
