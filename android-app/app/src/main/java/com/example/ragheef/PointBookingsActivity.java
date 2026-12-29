package com.example.ragheef;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.LinearLayout;

import java.util.Locale;

/** الحجوزات: كل حجوزات النقطة مع بحث بالاسم أو رقم الحجز. */
public class PointBookingsActivity extends TabActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setup(R.string.nav_point_bookings, R.string.point_bookings_subtitle,
                R.menu.menu_point_nav, R.id.nav_point_bookings);
        tilInput.setVisibility(View.VISIBLE);
        tilInput.setStartIconDrawable(R.drawable.ic_search);
        etInput.setHint(R.string.hint_search_booking);
        etInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                refresh();
            }
        });
    }

    @Override
    protected void render() {
        String query = etInput.getText() == null ? ""
                : etInput.getText().toString().trim().toUpperCase(Locale.US);
        LinearLayout card = addCard();
        for (Store.Booking b : store.bookingsAt(account.id)) {
            if (b.person.toUpperCase(Locale.US).contains(query) || b.code.contains(query)) {
                addRecord(card, b.person, getString(R.string.record_meta_3, b.code,
                        UiUtils.loavesText(this, b.loaves), UiUtils.dateText(this, b.at)), b.status);
            }
        }
        if (card.getChildCount() == 0) {
            UiUtils.addEmptyRow(card, query.isEmpty() ? R.string.msg_no_bookings : R.string.msg_no_match);
        }
    }
}
