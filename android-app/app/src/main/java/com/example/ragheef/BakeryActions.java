package com.example.ragheef;

import android.app.Activity;
import android.text.InputType;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

/** بطاقة طلب التوريد (موافقة / تعديل / رفض)، مشتركة بين رئيسية المخبز وشاشة الطلبات. */
final class BakeryActions {

    private BakeryActions() {
    }

    static void addRequestCard(Activity activity, ViewGroup parent, Store.Supply supply, Runnable onChange) {
        View card = activity.getLayoutInflater().inflate(R.layout.item_supply_request, parent, false);
        ((TextView) card.findViewById(R.id.tv_request_point)).setText(pointName(activity, supply));
        ((TextView) card.findViewById(R.id.tv_request_time)).setText(activity.getString(
                R.string.request_delivery_time, UiUtils.timeText(activity, supply.minutes)));
        ((TextView) card.findViewById(R.id.tv_request_qty)).setText(
                UiUtils.loavesText(activity, supply.qty));
        card.findViewById(R.id.btn_request_approve).setOnClickListener(v -> approve(activity, supply, onChange));
        card.findViewById(R.id.btn_request_edit).setOnClickListener(v -> edit(activity, supply, onChange));
        card.findViewById(R.id.btn_request_reject).setOnClickListener(v -> reject(activity, supply, onChange));
        parent.addView(card);
    }

    static String pointName(Activity activity, Store.Supply supply) {
        return Store.get(activity).point(supply.pointId).name;
    }

    /** الموافقة بتنقل الطلب لجدول التسليم وبتخصم الكمية من المتاح. */
    private static void approve(Activity activity, Store.Supply supply, Runnable onChange) {
        Store store = Store.get(activity);
        Store.Account bakery = store.current();
        if (!store.approve(supply, bakery)) {
            Toast.makeText(activity, activity.getString(R.string.err_not_enough_qty,
                    UiUtils.loavesText(activity, bakery.available)), Toast.LENGTH_LONG).show();
            return;
        }
        onChange.run();
        toast(activity, R.string.msg_request_approved, supply);
    }

    private static void edit(Activity activity, Store.Supply supply, Runnable onChange) {
        InputDialog.show(activity,
                R.string.dialog_edit_request_title,
                activity.getString(R.string.dialog_edit_request_message, pointName(activity, supply)),
                R.string.label_supply_qty,
                R.string.hint_supply_qty,
                InputType.TYPE_CLASS_NUMBER,
                false,
                String.valueOf(supply.qty),
                R.string.btn_save,
                value -> {
                    int qty = InputDialog.parseInt(value);
                    if (qty < 1 || qty > PointActions.MAX_SUPPLY_QTY) {
                        return activity.getString(R.string.err_supply_qty);
                    }
                    supply.qty = qty;
                    Store.get(activity).save();
                    onChange.run();
                    toast(activity, R.string.msg_request_edited, supply);
                    return null;
                });
    }

    private static void reject(Activity activity, Store.Supply supply, Runnable onChange) {
        InputDialog.confirm(activity,
                R.string.dialog_reject_title,
                activity.getString(R.string.dialog_reject_message, pointName(activity, supply)),
                R.string.btn_reject,
                true,
                () -> {
                    Store.get(activity).setStatus(supply, Store.REJECTED);
                    onChange.run();
                    toast(activity, R.string.msg_request_rejected, supply);
                });
    }

    private static void toast(Activity activity, int message, Store.Supply supply) {
        Toast.makeText(activity, activity.getString(message, pointName(activity, supply)),
                Toast.LENGTH_SHORT).show();
    }
}
