package com.example.ragheef;

import android.app.Activity;
import android.text.InputType;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;
import java.util.Locale;

/** إجراءات نقطة التوزيع المشتركة بين الرئيسية وشاشتي التوريد والاستلام. */
final class PointActions {

    static final int MAX_SUPPLY_QTY = 2000;

    private PointActions() {
    }

    /** يأكد استلام حجز برقمه. بيرجع نص الخطأ، أو null إذا تم. */
    static String confirmPickup(Activity activity, String pointId, String input) {
        String code = normalizeCode(input);
        if (!code.matches("^RG-\\d{4}$")) {
            return activity.getString(R.string.err_booking_code_format);
        }
        Store store = Store.get(activity);
        for (Store.Booking b : store.bookingsAt(pointId)) {
            if (!b.code.equals(code) || Store.CANCELLED.equals(b.status)) {
                continue;
            }
            if (Store.PICKED_UP.equals(b.status)) {
                return activity.getString(R.string.err_booking_already_picked);
            }
            store.confirmPickup(b);
            Toast.makeText(activity, activity.getString(R.string.msg_pickup_done, code),
                    Toast.LENGTH_SHORT).show();
            return null;
        }
        return activity.getString(R.string.err_booking_not_found);
    }

    /** بيقبل "rg-4827" أو "4827" وبيحوّلهم لـ "RG-4827". */
    private static String normalizeCode(String raw) {
        String code = raw.trim().replace(" ", "").toUpperCase(Locale.US);
        if (code.matches("^\\d{4}$")) {
            code = "RG-" + code;
        } else if (code.matches("^RG\\d{4}$")) {
            code = "RG-" + code.substring(2);
        }
        return code;
    }

    /** طلب توريد: إذا في أكثر من مخبز بيختار المخبز أول. */
    static void requestSupply(Activity activity, String pointId, Runnable onChange) {
        List<Store.Account> bakeries = Store.get(activity).bakeries();
        if (bakeries.size() == 1) {
            showQtyDialog(activity, pointId, bakeries.get(0), onChange);
            return;
        }
        String[] names = new String[bakeries.size()];
        for (int i = 0; i < names.length; i++) {
            names[i] = bakeries.get(i).org;
        }
        AlertDialog dialog = new MaterialAlertDialogBuilder(activity)
                .setTitle(R.string.dialog_choose_bakery)
                .setItems(names, (d, which) ->
                        showQtyDialog(activity, pointId, bakeries.get(which), onChange))
                .setNegativeButton(R.string.btn_cancel, null)
                .create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        }
        dialog.show();
    }

    private static void showQtyDialog(Activity activity, String pointId, Store.Account bakery,
                                      Runnable onChange) {
        InputDialog.show(activity,
                R.string.dialog_supply_title,
                activity.getString(R.string.dialog_supply_message, bakery.org),
                R.string.label_supply_qty,
                R.string.hint_supply_qty,
                InputType.TYPE_CLASS_NUMBER,
                false,
                null,
                R.string.btn_send,
                value -> {
                    int qty = InputDialog.parseInt(value);
                    if (qty < 1 || qty > MAX_SUPPLY_QTY) {
                        return activity.getString(R.string.err_supply_qty);
                    }
                    Store.get(activity).requestSupply(pointId, bakery.id, qty);
                    onChange.run();
                    Toast.makeText(activity, R.string.msg_supply_sent, Toast.LENGTH_SHORT).show();
                    return null;
                });
    }
}
