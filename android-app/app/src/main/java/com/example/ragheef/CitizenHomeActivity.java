package com.example.ragheef;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.textfield.TextInputEditText;

public class CitizenHomeActivity extends AppCompatActivity {

    /** إذا المتبقي أقل من هذه النسبة بيصير شريط الكمية برتقالي. */
    private static final int LOW_STOCK_PERCENT = 15;

    private ConstraintLayout citizenHomeRoot;
    private TextView tvGreeting;
    private TextView tvBookingCode;
    private TextView tvBookingPickup;
    private TextView tvBookingLoaves;
    private TextView tvBookingStatus;
    private TextInputEditText etSearch;
    private LinearLayout containerPoints;
    private TextView tvNoPoints;
    private BottomNavigationView bottomNav;

    private Store store;
    private Store.Account account;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.enableEdgeToEdge(this, false);
        setContentView(R.layout.activity_citizen_home);

        bindViews();
        UiUtils.applySystemBarsPadding(citizenHomeRoot, bottomNav);
        NavHelper.setupUserNav(this, bottomNav, R.id.nav_citizen_home);
        store = Store.get(this);
        account = store.current();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                renderPoints();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        tvGreeting.setText(getString(R.string.home_greeting, account.firstName()));
        ((TextView) findViewById(R.id.tv_area)).setText(account.city);
        renderBookingCard();
        renderPoints();
    }

    private void bindViews() {
        citizenHomeRoot = findViewById(R.id.citizen_home_root);
        tvGreeting = findViewById(R.id.tv_greeting);
        tvBookingCode = findViewById(R.id.tv_booking_code);
        tvBookingPickup = findViewById(R.id.tv_booking_pickup);
        tvBookingLoaves = findViewById(R.id.tv_booking_loaves);
        tvBookingStatus = findViewById(R.id.tv_booking_status);
        etSearch = findViewById(R.id.et_search);
        containerPoints = findViewById(R.id.container_points);
        tvNoPoints = findViewById(R.id.tv_no_points);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    private void renderBookingCard() {
        Store.Booking today = store.todayBooking(account.id);
        tvBookingStatus.setVisibility(today == null ? View.GONE : View.VISIBLE);
        tvBookingLoaves.setText(UiUtils.loavesText(this,
                today == null ? Store.DAILY_LOAVES : today.loaves));
        if (today == null) {
            tvBookingCode.setText(R.string.booking_none);
            tvBookingPickup.setText(R.string.booking_none_hint);
            return;
        }
        tvBookingCode.setText(today.code);
        tvBookingPickup.setText(getString(R.string.booking_pickup, store.point(today.pointId).name));
        tvBookingStatus.setText(Store.PICKED_UP.equals(today.status)
                ? R.string.status_picked_up : R.string.booking_status_confirmed);
    }

    /** يرسم بطاقات النقاط حسب نص البحث. */
    private void renderPoints() {
        String query = etSearch.getText() == null ? "" : etSearch.getText().toString().trim();
        LayoutInflater inflater = LayoutInflater.from(this);
        containerPoints.removeAllViews();

        Store.Booking today = store.todayBooking(account.id);
        int shown = 0;
        for (Store.Point point : store.points) {
            if (!point.name.contains(query) && !point.address.contains(query)) {
                continue;
            }

            View item = inflater.inflate(R.layout.item_point, containerPoints, false);
            bindPointItem(item, point, today);
            containerPoints.addView(item);
            shown++;
        }

        tvNoPoints.setVisibility(shown == 0 ? View.VISIBLE : View.GONE);
    }

    private void bindPointItem(View item, Store.Point point, Store.Booking today) {
        TextView tvName = item.findViewById(R.id.tv_point_name);
        TextView tvAddress = item.findViewById(R.id.tv_point_address);
        MaterialButton btnAction = item.findViewById(R.id.btn_point_action);
        LinearProgressIndicator progress = item.findViewById(R.id.progress_point_stock);
        TextView tvRemaining = item.findViewById(R.id.tv_point_remaining);

        tvName.setText(point.name);
        tvAddress.setText(point.address);

        int remaining = point.remaining();
        boolean available = point.canBook();
        int percent = point.received == 0 ? 0 : (remaining * 100) / point.received;

        progress.setProgress(available ? percent : 0);
        progress.setIndicatorColor(ContextCompat.getColor(this,
                percent < LOW_STOCK_PERCENT ? R.color.secondary : R.color.primary));

        if (available) {
            tvRemaining.setText(getString(R.string.point_remaining, remaining, point.received));
        } else {
            tvRemaining.setText(R.string.point_sold_out);
        }

        boolean pickedToday = today != null && Store.PICKED_UP.equals(today.status);
        if (today != null && today.pointId.equals(point.id)) {
            styleAction(btnAction, R.string.btn_booked, R.color.primary_light, R.color.primary_dark);
            btnAction.setOnClickListener(null);
            btnAction.setClickable(false);
        } else if (available) {
            styleAction(btnAction, R.string.btn_book, R.color.secondary, R.color.on_secondary);
            btnAction.setOnClickListener(v -> {
                if (pickedToday) {
                    Toast.makeText(this, R.string.msg_already_picked_today, Toast.LENGTH_SHORT).show();
                } else {
                    confirmBooking(point, today != null);
                }
            });
        } else {
            styleAction(btnAction, R.string.status_stopped, R.color.border, R.color.text_secondary);
            btnAction.setOnClickListener(v ->
                    Toast.makeText(this, R.string.msg_booking_stopped, Toast.LENGTH_SHORT).show());
        }
    }

    private void styleAction(MaterialButton button, @StringRes int textRes, int bgColor, int textColor) {
        button.setText(textRes);
        button.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, bgColor)));
        button.setTextColor(ContextCompat.getColor(this, textColor));
        button.setClickable(true);
    }

    /** نافذة تأكيد قبل الحجز، أو قبل نقل الحجز لنقطة ثانية. */
    private void confirmBooking(Store.Point point, boolean moving) {
        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialog_book_title)
                .setMessage(getString(moving
                        ? R.string.dialog_book_message : R.string.dialog_book_new_message, point.name))
                .setNegativeButton(R.string.btn_cancel, null)
                .setPositiveButton(R.string.btn_confirm, (d, which) -> {
                    boolean booked = store.book(account, point);
                    renderBookingCard();
                    renderPoints();
                    Toast.makeText(this, booked ? getString(R.string.msg_booked, point.name)
                            : getString(R.string.msg_booking_stopped), Toast.LENGTH_SHORT).show();
                })
                .create();
        // النافذة بتاخد اتجاه لغة الجهاز، فبنثبّتها من اليمين لليسار قبل ما تنعرض
        if (dialog.getWindow() != null) {
            dialog.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        }
        dialog.show();
    }
}
