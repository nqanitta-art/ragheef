package com.example.ragheef;

import android.content.Context;

import java.util.Calendar;

/** بيانات تجريبية بتنضاف أول مرة يفتح فيها التطبيق. */
final class DemoData {

    /** كلمة مرور الحسابات التجريبية الثلاثة (أرقامها في strings.xml: demo_*_phone). */
    private static final String DEMO_PASSWORD = "ragheef123";

    private static final String CITIZEN = "demo_citizen";
    private static final String RIMAL = "demo_point_rimal";
    private static final String NASR = "demo_point_nasr";
    private static final String TELHAWA = "demo_point_telhawa";
    private static final String DARAJ = "demo_point_daraj";
    private static final String BAKERY = "demo_bakery";

    private DemoData() {
    }

    static void fill(Context c, Store s) {
        s.addAccount(CITIZEN, NavHelper.ROLE_CITIZEN, "", c.getString(R.string.demo_citizen_full_name),
                c.getString(R.string.demo_citizen_phone), c.getString(R.string.demo_citizen_email),
                c.getString(R.string.demo_citizen_area), DEMO_PASSWORD);
        s.addAccount(RIMAL, NavHelper.ROLE_POINT, c.getString(R.string.demo_point_rimal),
                c.getString(R.string.demo_point_manager_full), c.getString(R.string.demo_point_phone),
                c.getString(R.string.demo_point_email), c.getString(R.string.demo_point_full_address),
                DEMO_PASSWORD);
        s.addAccount(BAKERY, NavHelper.ROLE_BAKERY, c.getString(R.string.demo_bakery_name),
                c.getString(R.string.demo_bakery_owner_full), c.getString(R.string.demo_bakery_phone),
                c.getString(R.string.demo_bakery_email), c.getString(R.string.demo_bakery_address),
                DEMO_PASSWORD).available = 600;

        s.points.add(new Store.Point(RIMAL, c.getString(R.string.demo_point_rimal),
                c.getString(R.string.demo_point_full_address), 400, 280, true));
        s.points.add(new Store.Point(NASR, c.getString(R.string.demo_point_nasr),
                c.getString(R.string.demo_point_nasr_address), 1000, 965, true));
        s.points.add(new Store.Point("demo_point_shujaiya", c.getString(R.string.demo_point_shujaiya),
                c.getString(R.string.demo_point_shujaiya_address), 800, 800, false));
        s.points.add(new Store.Point("demo_point_tuffah", c.getString(R.string.demo_point_tuffah),
                c.getString(R.string.demo_point_tuffah_address), 600, 290, true));
        s.points.add(new Store.Point(TELHAWA, c.getString(R.string.demo_point_telhawa),
                c.getString(R.string.demo_point_telhawa_address), 0, 0, true));
        s.points.add(new Store.Point(DARAJ, c.getString(R.string.demo_point_daraj),
                c.getString(R.string.demo_point_daraj_address), 0, 0, true));

        Calendar day = Calendar.getInstance();
        day.set(Calendar.HOUR_OF_DAY, 0);
        day.set(Calendar.MINUTE, 0);
        day.set(Calendar.SECOND, 0);
        day.set(Calendar.MILLISECOND, 0);
        long at = day.getTimeInMillis();

        s.bookings.add(new Store.Booking("RG-4827", CITIZEN, c.getString(R.string.demo_citizen_full_name),
                RIMAL, Store.DAILY_LOAVES, Store.CONFIRMED, at + 3));
        s.bookings.add(new Store.Booking("RG-4831", "", c.getString(R.string.demo_person_mahmoud),
                RIMAL, 8, Store.PICKED_UP, at + 2));
        s.bookings.add(new Store.Booking("RG-4836", "", c.getString(R.string.demo_person_heba),
                RIMAL, 6, Store.PICKED_UP, at + 1));

        s.supplies.add(new Store.Supply(TELHAWA, BAKERY, 300, 7 * 60, Store.PENDING, at));
        s.supplies.add(new Store.Supply(DARAJ, BAKERY, 250, 7 * 60 + 30, Store.PENDING, at));
        s.supplies.add(new Store.Supply(RIMAL, BAKERY, 400, 6 * 60 + 30, Store.APPROVED, at));
        s.supplies.add(new Store.Supply(NASR, BAKERY, 300, 7 * 60, Store.APPROVED, at));
    }
}
