package com.example.ragheef;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public final class NavHelper {

    // مفاتيح البيانات المرسلة بين الشاشات
    public static final String EXTRA_FROM_NAV = "extra_from_nav";
    public static final String EXTRA_ROLE = "extra_role";

    // أنواع الحسابات
    public static final String ROLE_CITIZEN = "citizen";
    public static final String ROLE_POINT = "point";
    public static final String ROLE_BAKERY = "bakery";

    // أسماء الشاشات
    public static final String SCREEN_SPLASH = "SplashActivity";
    public static final String SCREEN_ROLE = "RoleActivity";
    public static final String SCREEN_REGISTER = "RegisterActivity";
    public static final String SCREEN_LOGIN = "LoginActivity";
    public static final String SCREEN_CITIZEN_HOME = "CitizenHomeActivity";
    public static final String SCREEN_POINT_HOME = "PointHomeActivity";
    public static final String SCREEN_BAKERY_HOME = "BakeryHomeActivity";
    public static final String SCREEN_CITIZEN_PROFILE = "CitizenProfileActivity";
    public static final String SCREEN_CITIZEN_BOOKINGS = "CitizenBookingsActivity";
    public static final String SCREEN_POINT_PROFILE = "PointProfileActivity";
    public static final String SCREEN_BAKERY_PROFILE = "BakeryProfileActivity";
    public static final String SCREEN_POINT_SUPPLY = "PointSupplyActivity";
    public static final String SCREEN_POINT_BOOKINGS = "PointBookingsActivity";
    public static final String SCREEN_POINT_PICKUP = "PointPickupActivity";
    public static final String SCREEN_BAKERY_ORDERS = "BakeryOrdersActivity";
    public static final String SCREEN_BAKERY_DELIVERY = "BakeryDeliveryActivity";
    public static final String SCREEN_EDIT_PROFILE = "EditProfileActivity";

    /** اسم الشاشة الرئيسية لكل نوع حساب. */
    public static String homeScreenFor(String role) {
        if (ROLE_POINT.equals(role)) {
            return SCREEN_POINT_HOME;
        } else if (ROLE_BAKERY.equals(role)) {
            return SCREEN_BAKERY_HOME;
        }
        return SCREEN_CITIZEN_HOME;
    }

    private NavHelper() {
    }

    public static boolean open(Activity from, String screenName) {
        return open(from, screenName, null, false);
    }

    /**
     * يفتح شاشة باسمها. إذا الشاشة لسا مش موجودة بيظهر Toast بدل ما يصير Crash.
     */
    public static boolean open(Activity from, String screenName, Bundle extras, boolean finishCurrent) {
        String currentClass = from.getClass().getName();
        String packageName = currentClass.substring(0, currentClass.lastIndexOf('.'));
        try {
            Class<?> target = Class.forName(packageName + "." + screenName);
            Intent intent = new Intent(from, target);
            // ضغطتين سريعات على نفس التبويب ما بيفتحوا الشاشة مرتين
            intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            if (extras != null) {
                intent.putExtras(extras);
            }
            from.startActivity(intent);
            if (finishCurrent) {
                from.finish();
            }
            return true;
        } catch (ClassNotFoundException | ActivityNotFoundException e) {
            Toast.makeText(from, R.string.msg_screen_coming_soon, Toast.LENGTH_SHORT).show();
            return false;
        }
    }

    /** يجهّز شريط التنقل السفلي لشاشات الزائر (قبل تسجيل الدخول). */
    public static void setupGuestNav(Activity activity, BottomNavigationView nav, int currentItemId) {
        nav.setSelectedItemId(currentItemId);

        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == currentItemId) {
                return true;
            }

            boolean opened;
            if (id == R.id.nav_guest_home) {
                Bundle extras = new Bundle();
                extras.putBoolean(EXTRA_FROM_NAV, true);
                opened = open(activity, SCREEN_SPLASH, extras, true);
            } else if (id == R.id.nav_guest_register) {
                opened = open(activity, SCREEN_ROLE, null, true);
            } else if (id == R.id.nav_guest_login) {
                opened = open(activity, SCREEN_LOGIN, null, true);
            } else {
                opened = false;
            }

            if (opened) {
                activity.overridePendingTransition(0, 0);
            }
            return opened;
        });

        nav.setOnItemReselectedListener(item -> {
            // لا شيء: نحن أصلاً في هذه الشاشة
        });
    }

    /**
     * شريط التنقل بعد تسجيل الدخول (لكل الأدوار).
     * الرئيسية بتضل مفتوحة تحت، وباقي التبويبات بتنفتح فوقها.
     */
    public static void setupUserNav(Activity activity, BottomNavigationView nav, int currentItemId) {
        nav.setSelectedItemId(currentItemId);
        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == currentItemId) {
                return true;
            }
            if (isHomeTab(id)) {
                activity.finish();
                activity.overridePendingTransition(0, 0);
                return true;
            }
            if (open(activity, screenForTab(id), null, !isHomeTab(currentItemId))) {
                activity.overridePendingTransition(0, 0);
            }
            // false: التبويب المختار هون بيضل نفسه لما نرجع
            return false;
        });
        nav.setOnItemReselectedListener(item -> {
            // نحن أصلاً في هذه الشاشة
        });
    }

    private static boolean isHomeTab(int id) {
        return id == R.id.nav_citizen_home || id == R.id.nav_point_home || id == R.id.nav_bakery_home;
    }

    private static String screenForTab(int id) {
        if (id == R.id.nav_citizen_bookings) {
            return SCREEN_CITIZEN_BOOKINGS;
        } else if (id == R.id.nav_citizen_profile) {
            return SCREEN_CITIZEN_PROFILE;
        } else if (id == R.id.nav_point_supply) {
            return SCREEN_POINT_SUPPLY;
        } else if (id == R.id.nav_point_bookings) {
            return SCREEN_POINT_BOOKINGS;
        } else if (id == R.id.nav_point_pickup) {
            return SCREEN_POINT_PICKUP;
        } else if (id == R.id.nav_point_profile) {
            return SCREEN_POINT_PROFILE;
        } else if (id == R.id.nav_bakery_orders) {
            return SCREEN_BAKERY_ORDERS;
        } else if (id == R.id.nav_bakery_delivery) {
            return SCREEN_BAKERY_DELIVERY;
        }
        return SCREEN_BAKERY_PROFILE;
    }
}
