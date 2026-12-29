package com.example.ragheef;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class RoleActivity extends AppCompatActivity {

    private static final String STATE_ROLE = "state_role";

    private ConstraintLayout roleRoot;
    private TextView tvRoleTitle;
    private TextView tvRoleSubtitle;

    private LinearLayout cardCitizen;
    private LinearLayout cardPoint;
    private LinearLayout cardBakery;

    private FrameLayout iconBgCitizen;
    private FrameLayout iconBgPoint;
    private FrameLayout iconBgBakery;

    private ImageView radioCitizen;
    private ImageView radioPoint;
    private ImageView radioBakery;

    private TextView tvCitizenTitle;
    private TextView tvPointTitle;
    private TextView tvBakeryTitle;

    private MaterialButton btnContinue;
    private BottomNavigationView bottomNav;

    // الدور المختار حالياً (افتراضياً: مواطن)
    private String selectedRole = NavHelper.ROLE_CITIZEN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.enableEdgeToEdge(this, false);
        setContentView(R.layout.activity_role);

        bindViews();
        UiUtils.applySystemBarsPadding(roleRoot, bottomNav);
        NavHelper.setupGuestNav(this, bottomNav, R.id.nav_guest_register);

        if (savedInstanceState != null) {
            selectedRole = savedInstanceState.getString(STATE_ROLE, NavHelper.ROLE_CITIZEN);
        }

        cardCitizen.setOnClickListener(v -> selectRole(NavHelper.ROLE_CITIZEN));
        cardPoint.setOnClickListener(v -> selectRole(NavHelper.ROLE_POINT));
        cardBakery.setOnClickListener(v -> selectRole(NavHelper.ROLE_BAKERY));

        btnContinue.setOnClickListener(v -> {
            Bundle extras = new Bundle();
            extras.putString(NavHelper.EXTRA_ROLE, selectedRole);
            NavHelper.open(this, NavHelper.SCREEN_REGISTER, extras, false);
        });

        selectRole(selectedRole);
    }

    private void bindViews() {
        roleRoot = findViewById(R.id.role_root);
        tvRoleTitle = findViewById(R.id.tv_role_title);
        tvRoleSubtitle = findViewById(R.id.tv_role_subtitle);

        cardCitizen = findViewById(R.id.card_citizen);
        cardPoint = findViewById(R.id.card_point);
        cardBakery = findViewById(R.id.card_bakery);

        iconBgCitizen = findViewById(R.id.icon_bg_citizen);
        iconBgPoint = findViewById(R.id.icon_bg_point);
        iconBgBakery = findViewById(R.id.icon_bg_bakery);

        radioCitizen = findViewById(R.id.radio_citizen);
        radioPoint = findViewById(R.id.radio_point);
        radioBakery = findViewById(R.id.radio_bakery);

        tvCitizenTitle = findViewById(R.id.tv_citizen_title);
        tvPointTitle = findViewById(R.id.tv_point_title);
        tvBakeryTitle = findViewById(R.id.tv_bakery_title);

        btnContinue = findViewById(R.id.btn_continue);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    /** يحدّث شكل البطاقات ونص الزر حسب الدور المختار. */
    private void selectRole(String role) {
        selectedRole = role;

        updateCard(cardCitizen, iconBgCitizen, radioCitizen, NavHelper.ROLE_CITIZEN.equals(role));
        updateCard(cardPoint, iconBgPoint, radioPoint, NavHelper.ROLE_POINT.equals(role));
        updateCard(cardBakery, iconBgBakery, radioBakery, NavHelper.ROLE_BAKERY.equals(role));

        String roleName;
        if (NavHelper.ROLE_POINT.equals(role)) {
            roleName = tvPointTitle.getText().toString();
        } else if (NavHelper.ROLE_BAKERY.equals(role)) {
            roleName = tvBakeryTitle.getText().toString();
        } else {
            roleName = tvCitizenTitle.getText().toString();
        }
        btnContinue.setText(getString(R.string.btn_continue_as, roleName));
    }

    private void updateCard(LinearLayout card, FrameLayout iconBg, ImageView radio, boolean selected) {
        card.setBackgroundResource(selected
                ? R.drawable.bg_option_card_selected
                : R.drawable.bg_option_card);
        iconBg.setBackgroundResource(selected
                ? R.drawable.bg_circle_white
                : R.drawable.bg_circle_soft);
        radio.setImageResource(selected
                ? R.drawable.ic_check_circle
                : R.drawable.bg_radio_empty);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(STATE_ROLE, selectedRole);
    }
}
