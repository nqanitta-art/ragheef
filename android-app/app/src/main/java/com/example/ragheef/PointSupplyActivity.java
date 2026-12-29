package com.example.ragheef;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import java.util.List;

/** التوريد: طلبات النقطة من المخابز وحالتها. */
public class PointSupplyActivity extends TabActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setup(R.string.nav_supply, R.string.supply_subtitle,
                R.menu.menu_point_nav, R.id.nav_point_supply);
        btnAction.setVisibility(View.VISIBLE);
        btnAction.setText(R.string.btn_request_supply);
        btnAction.setOnClickListener(v -> PointActions.requestSupply(this, account.id, this::refresh));
    }

    @Override
    protected void render() {
        List<Store.Supply> supplies = store.suppliesOf(account.id);
        LinearLayout card = addCard();
        if (supplies.isEmpty()) {
            UiUtils.addEmptyRow(card, R.string.msg_no_supplies);
        }
        for (Store.Supply s : supplies) {
            View row = addRecord(card, store.accountById(s.bakeryId).org,
                    getString(R.string.record_meta_2, UiUtils.loavesText(this, s.qty),
                            getString(R.string.delivery_at, UiUtils.timeText(this, s.minutes))), s.status);
            if (Store.PENDING.equals(s.status)) {
                setAction(row, R.id.btn_record_danger, R.string.btn_cancel_supply, () -> confirmCancel(s));
            }
        }
    }

    private void confirmCancel(Store.Supply supply) {
        InputDialog.confirm(this, R.string.btn_cancel_supply,
                getString(R.string.dialog_cancel_supply_message, UiUtils.loavesText(this, supply.qty)),
                R.string.btn_cancel_supply, true, () -> {
                    store.setStatus(supply, Store.CANCELLED);
                    refresh();
                    Toast.makeText(this, R.string.msg_supply_cancelled, Toast.LENGTH_SHORT).show();
                });
    }
}
