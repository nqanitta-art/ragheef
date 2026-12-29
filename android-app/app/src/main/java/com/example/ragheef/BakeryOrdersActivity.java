package com.example.ragheef;

import android.os.Bundle;
import android.widget.LinearLayout;

import java.util.List;

/** الطلبات: الجديدة (موافقة / تعديل / رفض) والمرفوضة أو الملغية. */
public class BakeryOrdersActivity extends TabActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setup(R.string.nav_orders, R.string.orders_subtitle,
                R.menu.menu_bakery_nav, R.id.nav_bakery_orders);
    }

    @Override
    protected void render() {
        addSection(R.string.section_new_requests);
        List<Store.Supply> pending = store.suppliesFor(account.id, Store.PENDING);
        for (Store.Supply s : pending) {
            BakeryActions.addRequestCard(this, container, s, this::refresh);
        }
        if (pending.isEmpty()) {
            UiUtils.addEmptyRow(addCard(), R.string.msg_no_new_requests);
        }

        List<Store.Supply> closed = store.suppliesFor(account.id, Store.REJECTED);
        closed.addAll(store.suppliesFor(account.id, Store.CANCELLED));
        if (!closed.isEmpty()) {
            addSection(R.string.section_closed_requests);
            LinearLayout card = addCard();
            for (Store.Supply s : closed) {
                addRecord(card, BakeryActions.pointName(this, s),
                        getString(R.string.record_meta_2, UiUtils.loavesText(this, s.qty),
                                UiUtils.dateText(this, s.at)), s.status);
            }
        }
    }
}
