package com.example.ragheef;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.IdRes;
import androidx.annotation.MenuRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** أساس شاشات القوائم (حجوزاتي / التوريد / الطلبات...): عنوان وحقل وزر اختياريين وبطاقات. */
public abstract class TabActivity extends AppCompatActivity {

    protected Store store;
    protected Store.Account account;
    protected LinearLayout container;
    protected TextInputLayout tilInput;
    protected TextInputEditText etInput;
    protected MaterialButton btnAction;

    protected void setup(@StringRes int title, @StringRes int subtitle, @MenuRes int menu, @IdRes int tab) {
        UiUtils.enableEdgeToEdge(this, false);
        setContentView(R.layout.activity_tab);
        store = Store.get(this);
        account = store.current();
        container = findViewById(R.id.container_tab);
        tilInput = findViewById(R.id.til_tab_input);
        etInput = findViewById(R.id.et_tab_input);
        btnAction = findViewById(R.id.btn_tab_action);
        ((TextView) findViewById(R.id.tv_tab_title)).setText(title);
        ((TextView) findViewById(R.id.tv_tab_subtitle)).setText(subtitle);

        BottomNavigationView nav = findViewById(R.id.bottom_nav);
        nav.inflateMenu(menu);
        UiUtils.applySystemBarsPadding(findViewById(R.id.tab_root), nav);
        NavHelper.setupUserNav(this, nav, tab);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    /** يعيد رسم القوائم من المخزن. */
    protected final void refresh() {
        container.removeAllViews();
        render();
    }

    protected abstract void render();

    protected void addSection(@StringRes int title) {
        TextView tv = (TextView) getLayoutInflater().inflate(R.layout.item_section_title, container, false);
        tv.setText(title);
        container.addView(tv);
    }

    protected LinearLayout addCard() {
        LinearLayout card = (LinearLayout) getLayoutInflater().inflate(R.layout.item_card, container, false);
        container.addView(card);
        return card;
    }

    /** سطر بعنوان وتفاصيل وحالة. الأزرار مخفية لحد ما ينادى setAction. */
    protected View addRecord(LinearLayout card, String title, String meta, String status) {
        View row = getLayoutInflater().inflate(R.layout.item_record, card, false);
        ((TextView) row.findViewById(R.id.tv_record_title)).setText(title);
        ((TextView) row.findViewById(R.id.tv_record_meta)).setText(meta);
        UiUtils.bindStatus(row.findViewById(R.id.tv_record_status), status);
        UiUtils.addRow(card, row);
        return row;
    }

    protected void setAction(View row, @IdRes int buttonId, @StringRes int text, Runnable action) {
        MaterialButton button = row.findViewById(buttonId);
        button.setText(text);
        button.setVisibility(View.VISIBLE);
        button.setOnClickListener(v -> action.run());
        row.findViewById(R.id.group_record_actions).setVisibility(View.VISIBLE);
    }
}
