package com.example.ragheef;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.LinearLayout;

/** الاستلام: تأكيد بإدخال رقم الحجز، أو مباشرة من قائمة المنتظرين. */
public class PointPickupActivity extends TabActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setup(R.string.nav_pickup, R.string.dialog_pickup_message,
                R.menu.menu_point_nav, R.id.nav_point_pickup);
        tilInput.setVisibility(View.VISIBLE);
        etInput.setHint(R.string.hint_booking_code);
        etInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS
                | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        etInput.setTextDirection(View.TEXT_DIRECTION_LTR);
        etInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                submit();
                return true;
            }
            return false;
        });
        etInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                tilInput.setError(null);
                tilInput.setErrorEnabled(false);
            }
        });
        btnAction.setVisibility(View.VISIBLE);
        btnAction.setText(R.string.btn_confirm_pickup);
        btnAction.setOnClickListener(v -> submit());
    }

    private void submit() {
        String value = etInput.getText() == null ? "" : etInput.getText().toString();
        String error = PointActions.confirmPickup(this, account.id, value);
        if (error == null) {
            etInput.setText("");
            refresh();
        } else {
            tilInput.setError(error);
        }
    }

    @Override
    protected void render() {
        addSection(R.string.section_waiting_pickup);
        LinearLayout card = addCard();
        for (Store.Booking b : store.bookingsAt(account.id)) {
            if (Store.CONFIRMED.equals(b.status)) {
                View row = addRecord(card, b.person, getString(R.string.booking_meta, b.code,
                        UiUtils.loavesText(this, b.loaves)), b.status);
                setAction(row, R.id.btn_record_primary, R.string.btn_confirm_pickup, () ->
                        InputDialog.confirm(this, R.string.dialog_pickup_title,
                                getString(R.string.dialog_pickup_person, b.person,
                                        UiUtils.loavesText(this, b.loaves)),
                                R.string.btn_confirm, false, () -> {
                                    PointActions.confirmPickup(this, account.id, b.code);
                                    refresh();
                                }));
            }
        }
        if (card.getChildCount() == 0) {
            UiUtils.addEmptyRow(card, R.string.msg_no_waiting);
        }
    }
}
