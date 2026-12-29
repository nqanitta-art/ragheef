package com.example.ragheef;

import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import java.util.List;

/** التسليم: جدول الطلبات الموافق عليها، تغيير الموعد، وتأكيد التسليم. */
public class BakeryDeliveryActivity extends TabActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setup(R.string.nav_delivery, R.string.delivery_subtitle,
                R.menu.menu_bakery_nav, R.id.nav_bakery_delivery);
    }

    @Override
    protected void render() {
        addSection(R.string.section_delivery_schedule);
        LinearLayout card = addCard();
        List<Store.Supply> scheduled = store.suppliesFor(account.id, Store.APPROVED);
        for (Store.Supply s : scheduled) {
            View row = addRecord(card, BakeryActions.pointName(this, s), meta(s), s.status);
            setAction(row, R.id.btn_record_primary, R.string.status_delivered, () -> confirmDelivered(s));
            setAction(row, R.id.btn_record_secondary, R.string.btn_change_time, () -> changeTime(s));
        }
        if (scheduled.isEmpty()) {
            UiUtils.addEmptyRow(card, R.string.msg_no_deliveries);
        }

        List<Store.Supply> delivered = store.suppliesFor(account.id, Store.DELIVERED);
        if (!delivered.isEmpty()) {
            addSection(R.string.section_delivered);
            LinearLayout done = addCard();
            for (Store.Supply s : delivered) {
                addRecord(done, BakeryActions.pointName(this, s), meta(s), s.status);
            }
        }
    }

    private String meta(Store.Supply s) {
        return getString(R.string.record_meta_2, UiUtils.loavesText(this, s.qty),
                UiUtils.timeText(this, s.minutes));
    }

    private void confirmDelivered(Store.Supply supply) {
        InputDialog.confirm(this, R.string.dialog_delivered_title,
                getString(R.string.dialog_delivered_message, UiUtils.loavesText(this, supply.qty),
                        BakeryActions.pointName(this, supply)),
                R.string.btn_confirm, false, () -> {
                    store.deliver(supply);
                    refresh();
                    Toast.makeText(this, R.string.msg_delivered, Toast.LENGTH_SHORT).show();
                });
    }

    private void changeTime(Store.Supply supply) {
        new TimePickerDialog(this, (view, hour, minute) -> {
            supply.minutes = hour * 60 + minute;
            store.save();
            refresh();
            Toast.makeText(this, R.string.msg_time_changed, Toast.LENGTH_SHORT).show();
        }, supply.minutes / 60, supply.minutes % 60, false).show();
    }
}
