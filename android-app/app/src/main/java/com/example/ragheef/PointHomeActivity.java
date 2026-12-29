package com.example.ragheef;

import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.List;

/**
 * شاشة 6أ: رئيسية نقطة التوزيع.
 */
public class PointHomeActivity extends AppCompatActivity {

    /** كم حجز بيظهر بقسم "أحدث الحجوزات". */
    private static final int RECENT_COUNT = 5;

    private ConstraintLayout pointHomeRoot;
    private TextView tvPointGreeting;
    private TextView tvStatReceived;
    private TextView tvStatReserved;
    private TextView tvStatAvailable;
    private TextView tvCapacityValue;
    private LinearProgressIndicator progressCapacity;
    private MaterialButton btnConfirmPickup;
    private MaterialButton btnRequestSupply;
    private TextView tvSupplyMeta;
    private LinearLayout containerBookings;
    private BottomNavigationView bottomNav;

    private Store store;
    private Store.Account account;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.enableEdgeToEdge(this, false);
        setContentView(R.layout.activity_point_home);

        bindViews();
        UiUtils.applySystemBarsPadding(pointHomeRoot, bottomNav);
        NavHelper.setupUserNav(this, bottomNav, R.id.nav_point_home);
        store = Store.get(this);
        account = store.current();

        btnConfirmPickup.setOnClickListener(v -> showPickupDialog());
        btnRequestSupply.setOnClickListener(v ->
                PointActions.requestSupply(this, account.id, this::renderSupply));
    }

    @Override
    protected void onResume() {
        super.onResume();
        ((TextView) findViewById(R.id.tv_point_title)).setText(account.org);
        tvPointGreeting.setText(getString(R.string.home_greeting, account.firstName()));
        renderStats();
        renderSupply();
        renderBookings();
    }

    private void bindViews() {
        pointHomeRoot = findViewById(R.id.point_home_root);
        tvPointGreeting = findViewById(R.id.tv_point_greeting);
        tvStatReceived = findViewById(R.id.tv_stat_received);
        tvStatReserved = findViewById(R.id.tv_stat_reserved);
        tvStatAvailable = findViewById(R.id.tv_stat_available);
        tvCapacityValue = findViewById(R.id.tv_capacity_value);
        progressCapacity = findViewById(R.id.progress_capacity);
        btnConfirmPickup = findViewById(R.id.btn_confirm_pickup);
        btnRequestSupply = findViewById(R.id.btn_request_supply);
        tvSupplyMeta = findViewById(R.id.tv_supply_meta);
        containerBookings = findViewById(R.id.container_bookings);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    private void renderStats() {
        Store.Point point = store.point(account.id);
        tvStatReceived.setText(String.valueOf(point.received));
        tvStatReserved.setText(String.valueOf(point.reserved));
        tvStatAvailable.setText(String.valueOf(point.remaining()));
        tvCapacityValue.setText(getString(R.string.capacity_value, point.reserved, point.received));
        progressCapacity.setProgress(point.received == 0 ? 0
                : Math.round(point.reserved * 100f / point.received));
    }

    private void renderSupply() {
        List<Store.Supply> supplies = store.suppliesOf(account.id);
        TextView tvBakery = findViewById(R.id.tv_supply_bakery);
        TextView tvStatus = findViewById(R.id.tv_supply_status);
        int visibility = supplies.isEmpty() ? View.GONE : View.VISIBLE;
        tvSupplyMeta.setVisibility(visibility);
        tvStatus.setVisibility(visibility);
        if (supplies.isEmpty()) {
            tvBakery.setText(R.string.msg_no_supplies);
            return;
        }
        Store.Supply last = supplies.get(0);
        tvBakery.setText(store.accountById(last.bakeryId).org);
        tvSupplyMeta.setText(getString(R.string.supply_meta, last.qty, UiUtils.dateText(this, last.at)));
        UiUtils.bindStatus(tvStatus, last.status);
    }

    private void renderBookings() {
        containerBookings.removeAllViews();
        List<Store.Booking> bookings = store.bookingsAt(account.id);
        for (Store.Booking b : bookings.subList(0, Math.min(RECENT_COUNT, bookings.size()))) {
            View row = getLayoutInflater().inflate(R.layout.item_point_booking, containerBookings, false);
            ((TextView) row.findViewById(R.id.tv_booking_person)).setText(b.person);
            ((TextView) row.findViewById(R.id.tv_booking_meta)).setText(getString(R.string.booking_meta,
                    b.code, UiUtils.loavesText(this, b.loaves)));
            UiUtils.bindStatus(row.findViewById(R.id.tv_booking_state), b.status);
            UiUtils.addRow(containerBookings, row);
        }
        if (bookings.isEmpty()) {
            UiUtils.addEmptyRow(containerBookings, R.string.msg_no_bookings);
        }
    }

    // ===================== تأكيد استلام =====================

    private void showPickupDialog() {
        InputDialog.show(this,
                R.string.dialog_pickup_title,
                getString(R.string.dialog_pickup_message),
                R.string.label_booking_code,
                R.string.hint_booking_code,
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS
                        | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS,
                true,
                null,
                R.string.btn_confirm,
                value -> {
                    String error = PointActions.confirmPickup(this, account.id, value);
                    renderBookings();
                    return error;
                });
    }
}
