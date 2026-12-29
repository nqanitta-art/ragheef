package com.example.ragheef;

import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

/**
 * شاشة 6ب: رئيسية المخبز.
 */
public class BakeryHomeActivity extends AppCompatActivity {

    private static final int MAX_AVAILABLE_QTY = 5000;

    private ConstraintLayout bakeryHomeRoot;
    private TextView tvBakeryGreeting;
    private TextView tvAvailableQty;
    private TextView tvScheduledNote;
    private TextView btnUpdateQty;
    private TextView tvNewRequestsBadge;
    private LinearLayout containerRequests;
    private TextView tvNoRequests;
    private LinearLayout containerSchedule;
    private BottomNavigationView bottomNav;

    private Store store;
    private Store.Account account;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.enableEdgeToEdge(this, false);
        setContentView(R.layout.activity_bakery_home);

        bindViews();
        UiUtils.applySystemBarsPadding(bakeryHomeRoot, bottomNav);
        NavHelper.setupUserNav(this, bottomNav, R.id.nav_bakery_home);
        store = Store.get(this);
        account = store.current();
        btnUpdateQty.setOnClickListener(v -> showUpdateQtyDialog());
    }

    @Override
    protected void onResume() {
        super.onResume();
        ((TextView) findViewById(R.id.tv_bakery_title)).setText(account.org);
        tvBakeryGreeting.setText(getString(R.string.home_greeting, account.firstName()));
        renderAll();
    }

    private void bindViews() {
        bakeryHomeRoot = findViewById(R.id.bakery_home_root);
        tvBakeryGreeting = findViewById(R.id.tv_bakery_greeting);
        tvAvailableQty = findViewById(R.id.tv_available_qty);
        tvScheduledNote = findViewById(R.id.tv_scheduled_note);
        btnUpdateQty = findViewById(R.id.btn_update_qty);
        tvNewRequestsBadge = findViewById(R.id.tv_new_requests_badge);
        containerRequests = findViewById(R.id.container_requests);
        tvNoRequests = findViewById(R.id.tv_no_requests);
        containerSchedule = findViewById(R.id.container_schedule);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    private void renderAll() {
        renderAvailable();
        renderRequests();
        renderSchedule();
    }

    private void renderAvailable() {
        tvAvailableQty.setText(UiUtils.loavesText(this, account.available));
        int scheduled = 0;
        for (Store.Supply d : store.suppliesFor(account.id, Store.APPROVED)) {
            scheduled += d.qty;
        }
        tvScheduledNote.setText(getString(R.string.bakery_scheduled_note,
                UiUtils.loavesText(this, scheduled)));
    }

    private void renderRequests() {
        containerRequests.removeAllViews();
        List<Store.Supply> requests = store.suppliesFor(account.id, Store.PENDING);
        for (Store.Supply request : requests) {
            BakeryActions.addRequestCard(this, containerRequests, request, this::renderAll);
        }
        boolean empty = requests.isEmpty();
        tvNoRequests.setVisibility(empty ? View.VISIBLE : View.GONE);
        tvNewRequestsBadge.setVisibility(empty ? View.GONE : View.VISIBLE);
        tvNewRequestsBadge.setText(getString(R.string.new_requests_badge, requests.size()));
    }

    private void renderSchedule() {
        containerSchedule.removeAllViews();
        for (Store.Supply d : store.suppliesFor(account.id, Store.APPROVED)) {
            View row = getLayoutInflater().inflate(R.layout.item_delivery_row, containerSchedule, false);
            ((TextView) row.findViewById(R.id.tv_delivery_point)).setText(BakeryActions.pointName(this, d));
            ((TextView) row.findViewById(R.id.tv_delivery_qty)).setText(UiUtils.loavesText(this, d.qty));
            ((TextView) row.findViewById(R.id.tv_delivery_time)).setText(UiUtils.timeText(this, d.minutes));
            UiUtils.addRow(containerSchedule, row);
        }
        if (containerSchedule.getChildCount() == 0) {
            UiUtils.addEmptyRow(containerSchedule, R.string.msg_no_deliveries);
        }
    }

    // ===================== الإجراءات =====================

    private void showUpdateQtyDialog() {
        InputDialog.show(this,
                R.string.dialog_update_qty_title,
                getString(R.string.dialog_update_qty_message),
                R.string.label_available_qty,
                R.string.hint_available_qty,
                InputType.TYPE_CLASS_NUMBER,
                false,
                String.valueOf(account.available),
                R.string.btn_save,
                value -> {
                    int qty = InputDialog.parseInt(value);
                    if (qty < 0 || qty > MAX_AVAILABLE_QTY) {
                        return getString(R.string.err_available_qty);
                    }
                    account.available = qty;
                    store.save();
                    renderAvailable();
                    Toast.makeText(this, R.string.msg_qty_updated, Toast.LENGTH_SHORT).show();
                    return null;
                });
    }
}
