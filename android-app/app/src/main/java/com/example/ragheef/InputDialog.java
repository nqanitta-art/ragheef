package com.example.ragheef;

import android.app.Activity;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AlertDialog;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * نافذة فيها حقل إدخال واحد (تأكيد استلام / طلب توريد / تحديث كمية...).
 * النافذة ما بتتسكّر إلا لما التحقق ينجح.
 */
public final class InputDialog {

    /** بيرجع نص الخطأ، أو null إذا القيمة مقبولة (وساعتها بتتسكّر النافذة). */
    public interface Validator {
        @Nullable
        String validate(String value);
    }

    private InputDialog() {
    }

    public static AlertDialog show(Activity activity,
                                   @StringRes int titleRes,
                                   CharSequence message,
                                   @StringRes int labelRes,
                                   @StringRes int hintRes,
                                   int inputType,
                                   boolean ltrText,
                                   @Nullable String prefill,
                                   @StringRes int positiveRes,
                                   Validator validator) {
        View content = LayoutInflater.from(activity).inflate(R.layout.dialog_single_input, null);
        TextView tvMessage = content.findViewById(R.id.tv_dialog_message);
        TextView tvLabel = content.findViewById(R.id.tv_dialog_label);
        TextInputLayout til = content.findViewById(R.id.til_dialog_input);
        TextInputEditText et = content.findViewById(R.id.et_dialog_input);

        tvMessage.setText(message);
        tvLabel.setText(labelRes);
        et.setHint(hintRes);
        et.setInputType(inputType);
        if (ltrText) {
            // نص لاتيني (مثل رقم الحجز) بنخلّيه من اليسار
            et.setTextDirection(View.TEXT_DIRECTION_LTR);
        }
        if (prefill != null) {
            et.setText(prefill);
            et.setSelection(prefill.length());
        }

        // أول ما المستخدم يعدّل النص بنشيل رسالة الخطأ
        et.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (til.isErrorEnabled()) {
                    til.setError(null);
                    til.setErrorEnabled(false);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        AlertDialog dialog = new MaterialAlertDialogBuilder(activity)
                .setTitle(titleRes)
                .setView(content)
                // الزر بنربطه بعد العرض عشان النافذة ما تتسكّر لما يكون في خطأ
                .setPositiveButton(positiveRes, null)
                .setNegativeButton(R.string.btn_cancel, null)
                .create();
        if (dialog.getWindow() != null) {
            // النافذة بتاخد اتجاه لغة الجهاز، فبنثبّتها من اليمين لليسار
            dialog.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
            dialog.getWindow().setSoftInputMode(
                    WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        }
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String value = et.getText() == null ? "" : et.getText().toString().trim();
            String error = validator.validate(value);
            if (error == null) {
                dialog.dismiss();
            } else {
                til.setError(error);
            }
        });
        et.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                dialog.getButton(AlertDialog.BUTTON_POSITIVE).performClick();
                return true;
            }
            return false;
        });
        et.requestFocus();
        return dialog;
    }

    /** نافذة تأكيد بسيطة بدون حقل (مثل الرفض أو تسجيل الخروج). */
    public static AlertDialog confirm(Activity activity,
                                      @StringRes int titleRes,
                                      CharSequence message,
                                      @StringRes int positiveRes,
                                      boolean destructive,
                                      Runnable onConfirm) {
        AlertDialog dialog = new MaterialAlertDialogBuilder(activity)
                .setTitle(titleRes)
                .setMessage(message)
                .setPositiveButton(positiveRes, (d, which) -> onConfirm.run())
                .setNegativeButton(R.string.btn_back, null)
                .create();
        if (dialog.getWindow() != null) {
            dialog.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        }
        dialog.show();
        if (destructive) {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(activity.getColor(R.color.error));
        }
        return dialog;
    }

    /** يحوّل النص لرقم، وبيرجع -1 إذا مش رقم صحيح. */
    public static int parseInt(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
