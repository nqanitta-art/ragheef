package com.example.ragheef;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import java.util.List;

/** حجوزاتي: كل حجوزات المواطن، مع إلغاء الحجز المؤكد. */
public class CitizenBookingsActivity extends TabActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setup(R.string.nav_bookings, R.string.bookings_subtitle,
                R.menu.menu_citizen_nav, R.id.nav_citizen_bookings);
    }

    @Override
    protected void render() {
        List<Store.Booking> bookings = store.bookingsOf(account.id);
        LinearLayout card = addCard();
        if (bookings.isEmpty()) {
            UiUtils.addEmptyRow(card, R.string.msg_no_bookings);
        }
        for (Store.Booking b : bookings) {
            View row = addRecord(card, store.point(b.pointId).name,
                    getString(R.string.record_meta_3, b.code, UiUtils.loavesText(this, b.loaves),
                            UiUtils.dateText(this, b.at)), b.status);
            if (Store.CONFIRMED.equals(b.status)) {
                setAction(row, R.id.btn_record_danger, R.string.btn_cancel_booking, () -> confirmCancel(b));
            }
        }
    }

    private void confirmCancel(Store.Booking booking) {
        InputDialog.confirm(this, R.string.btn_cancel_booking,
                getString(R.string.dialog_cancel_booking_message, booking.code),
                R.string.btn_cancel_booking, true, () -> {
                    store.cancelBooking(booking);
                    refresh();
                    Toast.makeText(this, R.string.msg_booking_cancelled, Toast.LENGTH_SHORT).show();
                });
    }
}
