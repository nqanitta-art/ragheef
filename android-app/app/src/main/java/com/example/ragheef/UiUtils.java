package com.example.ragheef;

import android.content.Context;
import android.graphics.Color;
import android.text.format.DateUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.StringRes;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Locale;

public final class UiUtils {

    private static final int DARK_SCRIM = Color.argb(0x80, 0x1B, 0x1B, 0x1B);

    private UiUtils() {
    }

    /**
     * يفعّل العرض من الحافة للحافة.
     * darkBackground = true إذا خلفية أعلى الشاشة غامقة (أيقونات شريط الحالة بيضاء).
     */
    public static void enableEdgeToEdge(ComponentActivity activity, boolean darkBackground) {
        SystemBarStyle statusStyle = darkBackground
                ? SystemBarStyle.dark(Color.TRANSPARENT)
                : SystemBarStyle.light(Color.TRANSPARENT, DARK_SCRIM);
        SystemBarStyle navStyle = SystemBarStyle.light(Color.TRANSPARENT, DARK_SCRIM);
        EdgeToEdge.enable(activity, statusStyle, navStyle);
    }

    /**
     * يضيف padding للجذر بقدر شريط الحالة وشريط النظام والكيبورد.
     * bottomNav: شريط التنقل السفلي في الشاشة، أو null إذا ما في شريط.
     * لما يفتح الكيبورد بنخفي شريط التنقل عشان ما يضغط النموذج، وبنرجعه لما يسكر.
     */
    public static void applySystemBarsPadding(View root, View bottomNav) {
        final int startLeft = root.getPaddingLeft();
        final int startTop = root.getPaddingTop();
        final int startRight = root.getPaddingRight();
        final int startBottom = root.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());
            boolean imeVisible = insets.isVisible(WindowInsetsCompat.Type.ime());

            int bottom;
            if (bottomNav != null) {
                // شريط التنقل بيتعامل مع شريط النظام السفلي لحاله
                bottomNav.setVisibility(imeVisible ? View.GONE : View.VISIBLE);
                bottom = imeVisible ? ime.bottom : 0;
            } else {
                bottom = Math.max(bars.bottom, ime.bottom);
            }

            v.setPadding(
                    startLeft + bars.left,
                    startTop + bars.top,
                    startRight + bars.right,
                    startBottom + bottom);
            return insets;
        });
    }

    /** عدد الأرغفة بالصيغة العربية الصحيحة مهما كانت لغة الجهاز. */
    public static String loavesText(Context context, int count) {
        int mod100 = count % 100;
        if (count == 0) {
            return context.getString(R.string.loaves_zero);
        } else if (count == 1) {
            return context.getString(R.string.loaves_one);
        } else if (count == 2) {
            return context.getString(R.string.loaves_two);
        } else if (mod100 >= 3 && mod100 <= 10) {
            return context.getString(R.string.loaves_few, count);
        } else if (mod100 >= 11) {
            return context.getString(R.string.loaves_many, count);
        }
        return context.getString(R.string.loaves_other, count);
    }

    public static float dp(Context context, float value) {
        return value * context.getResources().getDisplayMetrics().density;
    }

    public static boolean isToday(long time) {
        return DateUtils.isToday(time);
    }

    /** وقت من اليوم (بالدقائق من بدايته) مثل "6:30 صباحاً". */
    public static String timeText(Context context, int minutes) {
        int hour = minutes / 60;
        int hour12 = hour % 12 == 0 ? 12 : hour % 12;
        String clock = String.format(Locale.US, "%d:%02d", hour12, minutes % 60);
        return context.getString(hour < 12 ? R.string.time_am : R.string.time_pm, clock);
    }

    /** "اليوم 6:30 صباحاً" أو التاريخ إذا كان يوم ثاني. */
    public static String dateText(Context context, long time) {
        Calendar c = Calendar.getInstance();
        c.setTimeInMillis(time);
        if (isToday(time)) {
            return context.getString(R.string.date_today, timeText(context,
                    c.get(Calendar.HOUR_OF_DAY) * 60 + c.get(Calendar.MINUTE)));
        }
        return String.format(Locale.US, "%d/%d/%d", c.get(Calendar.DAY_OF_MONTH),
                c.get(Calendar.MONTH) + 1, c.get(Calendar.YEAR));
    }

    /** رقم الهاتف بمسافات: 0599 000 123. */
    public static String phoneText(String phone) {
        return phone.length() == 10
                ? phone.substring(0, 4) + " " + phone.substring(4, 7) + " " + phone.substring(7)
                : phone;
    }

    /** يلوّن ويكتب حالة الحجز أو طلب التوريد. */
    public static void bindStatus(TextView pill, String status) {
        int text;
        boolean active = false;
        switch (status) {
            case Store.CONFIRMED:
                text = R.string.booking_status_confirmed;
                active = true;
                break;
            case Store.PENDING:
                text = R.string.status_pending_approval;
                active = true;
                break;
            case Store.APPROVED:
                text = R.string.status_approved;
                active = true;
                break;
            case Store.PICKED_UP:
                text = R.string.status_picked_up;
                break;
            case Store.DELIVERED:
                text = R.string.status_delivered;
                break;
            case Store.REJECTED:
                text = R.string.status_rejected;
                break;
            default:
                text = R.string.status_cancelled;
        }
        pill.setText(text);
        pill.setBackgroundResource(active ? R.drawable.bg_pill_light : R.drawable.bg_pill_neutral);
        pill.setTextColor(pill.getContext().getColor(active ? R.color.primary_dark : R.color.text_secondary));
    }

    /** يضيف سطر للبطاقة مع خط فاصل قبله إذا مش أول سطر. */
    public static void addRow(LinearLayout card, View row) {
        if (card.getChildCount() > 0) {
            View divider = new View(card.getContext());
            divider.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, Math.round(dp(card.getContext(), 1))));
            divider.setBackgroundResource(R.color.divider);
            card.addView(divider);
        }
        card.addView(row);
    }

    /** سطر رسالة داخل بطاقة فاضية. */
    public static void addEmptyRow(LinearLayout card, @StringRes int message) {
        TextView tv = new TextView(card.getContext());
        tv.setText(message);
        tv.setTextColor(card.getContext().getColor(R.color.text_secondary));
        tv.setTextSize(13);
        tv.setGravity(Gravity.CENTER);
        int pad = Math.round(dp(card.getContext(), 16));
        tv.setPadding(0, pad, 0, pad);
        card.addView(tv);
    }
}
