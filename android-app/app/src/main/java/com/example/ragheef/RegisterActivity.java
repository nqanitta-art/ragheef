package com.example.ragheef;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {

    private static final String STATE_ROLE = "state_role";

    private ConstraintLayout registerRoot;
    private TextView tvRegisterTitle;
    private TextView tvRegisterSubtitle;

    // التبويبات
    private TextView tabCitizen;
    private TextView tabPoint;
    private TextView tabBakery;

    // نموذج الحساب المشترك
    private LinearLayout formAccount;
    private LinearLayout groupOrgName;
    private TextView tvLabelOrgName;
    private TextView tvLabelFullName;
    private TextView tvLabelCity;
    private TextInputLayout tilOrgName;
    private TextInputLayout tilFullName;
    private TextInputLayout tilPhone;
    private TextInputLayout tilEmail;
    private TextInputLayout tilCity;
    private TextInputLayout tilPassword;
    private TextInputEditText etOrgName;
    private TextInputEditText etFullName;
    private TextInputEditText etPhone;
    private TextInputEditText etEmail;
    private TextInputEditText etCity;
    private TextInputEditText etPassword;

    private MaterialButton btnCreateAccount;
    private TextView tvHaveAccount;
    private TextView tvLoginLink;
    private BottomNavigationView bottomNav;

    private String currentRole = NavHelper.ROLE_CITIZEN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.enableEdgeToEdge(this, false);
        setContentView(R.layout.activity_register);

        bindViews();
        UiUtils.applySystemBarsPadding(registerRoot, bottomNav);
        NavHelper.setupGuestNav(this, bottomNav, R.id.nav_guest_register);

        tabCitizen.setOnClickListener(v -> selectTab(NavHelper.ROLE_CITIZEN));
        tabPoint.setOnClickListener(v -> selectTab(NavHelper.ROLE_POINT));
        tabBakery.setOnClickListener(v -> selectTab(NavHelper.ROLE_BAKERY));

        btnCreateAccount.setOnClickListener(v -> submit());
        tvLoginLink.setOnClickListener(v -> openLogin());

        clearErrorOnType(etOrgName, tilOrgName);
        clearErrorOnType(etFullName, tilFullName);
        clearErrorOnType(etPhone, tilPhone);
        clearErrorOnType(etEmail, tilEmail);
        clearErrorOnType(etCity, tilCity);
        clearErrorOnType(etPassword, tilPassword);

        String role = savedInstanceState != null
                ? savedInstanceState.getString(STATE_ROLE)
                : getIntent().getStringExtra(NavHelper.EXTRA_ROLE);
        selectTab(role != null ? role : NavHelper.ROLE_CITIZEN);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(STATE_ROLE, currentRole);
    }

    private void bindViews() {
        registerRoot = findViewById(R.id.register_root);
        tvRegisterTitle = findViewById(R.id.tv_register_title);
        tvRegisterSubtitle = findViewById(R.id.tv_register_subtitle);

        tabCitizen = findViewById(R.id.tab_citizen);
        tabPoint = findViewById(R.id.tab_point);
        tabBakery = findViewById(R.id.tab_bakery);

        formAccount = findViewById(R.id.form_account);
        groupOrgName = findViewById(R.id.group_org_name);
        tvLabelOrgName = findViewById(R.id.tv_label_org_name);
        tvLabelFullName = findViewById(R.id.tv_label_full_name);
        tvLabelCity = findViewById(R.id.tv_label_city);
        tilOrgName = findViewById(R.id.til_org_name);
        tilFullName = findViewById(R.id.til_full_name);
        tilPhone = findViewById(R.id.til_phone);
        tilEmail = findViewById(R.id.til_email);
        tilCity = findViewById(R.id.til_city);
        tilPassword = findViewById(R.id.til_password);
        etOrgName = findViewById(R.id.et_org_name);
        etFullName = findViewById(R.id.et_full_name);
        etPhone = findViewById(R.id.et_phone);
        etEmail = findViewById(R.id.et_email);
        etCity = findViewById(R.id.et_city);
        etPassword = findViewById(R.id.et_password);

        btnCreateAccount = findViewById(R.id.btn_create_account);
        tvHaveAccount = findViewById(R.id.tv_have_account);
        tvLoginLink = findViewById(R.id.tv_login_link);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    /** تبديل التبويب وتحديث الحقول والعناوين حسب نوع الحساب. */
    private void selectTab(String role) {
        if (!NavHelper.ROLE_POINT.equals(role) && !NavHelper.ROLE_BAKERY.equals(role)) {
            role = NavHelper.ROLE_CITIZEN;
        }
        currentRole = role;

        styleTab(tabCitizen, NavHelper.ROLE_CITIZEN.equals(role));
        styleTab(tabPoint, NavHelper.ROLE_POINT.equals(role));
        styleTab(tabBakery, NavHelper.ROLE_BAKERY.equals(role));

        clearAllErrors();

        boolean isPoint = NavHelper.ROLE_POINT.equals(role);
        boolean isBakery = NavHelper.ROLE_BAKERY.equals(role);
        boolean hasOrg = isPoint || isBakery;

        groupOrgName.setVisibility(hasOrg ? View.VISIBLE : View.GONE);
        setTopMargin(tvLabelFullName, hasOrg ? 14 : 20);

        if (isPoint) {
            tvRegisterSubtitle.setText(R.string.register_subtitle_point);
            tvLabelOrgName.setText(R.string.label_point_name);
            etOrgName.setHint(R.string.hint_point_name);
            tvLabelFullName.setText(R.string.label_manager_name);
            etFullName.setHint(R.string.hint_manager_name);
            tvLabelCity.setText(R.string.label_address);
            etCity.setHint(R.string.hint_address);
            btnCreateAccount.setText(R.string.btn_create_point);
        } else if (isBakery) {
            tvRegisterSubtitle.setText(R.string.register_subtitle_bakery);
            tvLabelOrgName.setText(R.string.label_bakery_name);
            etOrgName.setHint(R.string.hint_bakery_name);
            tvLabelFullName.setText(R.string.label_owner_name);
            etFullName.setHint(R.string.hint_owner_name);
            tvLabelCity.setText(R.string.label_address);
            etCity.setHint(R.string.hint_bakery_address);
            btnCreateAccount.setText(R.string.btn_create_bakery);
        } else {
            tvRegisterSubtitle.setText(R.string.register_subtitle);
            tvLabelFullName.setText(R.string.label_full_name);
            etFullName.setHint(R.string.hint_full_name);
            tvLabelCity.setText(R.string.label_city);
            etCity.setHint(R.string.hint_city);
            btnCreateAccount.setText(R.string.btn_create_citizen);
        }
        formAccount.setVisibility(View.VISIBLE);
    }

    private void styleTab(TextView tab, boolean selected) {
        if (selected) {
            tab.setBackgroundResource(R.drawable.bg_segment_selected);
            tab.setTextColor(ContextCompat.getColor(this, R.color.white));
        } else {
            tab.setBackground(null);
            tab.setTextColor(ContextCompat.getColor(this, R.color.text_secondary));
        }
    }

    private void setTopMargin(View view, int dp) {
        ViewGroup.MarginLayoutParams lp = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        lp.topMargin = Math.round(UiUtils.dp(this, dp));
        view.setLayoutParams(lp);
    }

    private void clearAllErrors() {
        clearError(tilOrgName);
        clearError(tilFullName);
        clearError(tilPhone);
        clearError(tilEmail);
        clearError(tilCity);
        clearError(tilPassword);
    }

    /** يمسح الخطأ ويلغي المساحة المحجوزة له تحت الحقل. */
    private void clearError(TextInputLayout layout) {
        if (layout.isErrorEnabled()) {
            layout.setError(null);
            layout.setErrorEnabled(false);
        }
    }

    /** التحقق من الحقول ثم إنشاء الحساب وحفظه على الجهاز. */
    private void submit() {
        boolean isPoint = NavHelper.ROLE_POINT.equals(currentRole);
        boolean isBakery = NavHelper.ROLE_BAKERY.equals(currentRole);

        String orgName = textOf(etOrgName);
        String name = textOf(etFullName);
        String phone = textOf(etPhone).replace(" ", "");
        String email = textOf(etEmail);
        String city = textOf(etCity);
        String password = textOf(etPassword);

        boolean valid = true;

        if ((isPoint || isBakery) && TextUtils.isEmpty(orgName)) {
            tilOrgName.setError(getString(R.string.err_required));
            valid = false;
        }

        if (TextUtils.isEmpty(name)) {
            tilFullName.setError(getString(R.string.err_required));
            valid = false;
        }

        if (TextUtils.isEmpty(phone)) {
            tilPhone.setError(getString(R.string.err_required));
            valid = false;
        } else if (!phone.matches("^05\\d{8}$")) {
            tilPhone.setError(getString(R.string.err_invalid_phone));
            valid = false;
        }

        if (TextUtils.isEmpty(email)) {
            tilEmail.setError(getString(R.string.err_required));
            valid = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError(getString(R.string.err_invalid_email));
            valid = false;
        }

        if (TextUtils.isEmpty(city)) {
            tilCity.setError(getString(R.string.err_required));
            valid = false;
        }

        if (TextUtils.isEmpty(password)) {
            tilPassword.setError(getString(R.string.err_required));
            valid = false;
        } else if (password.length() < 6) {
            tilPassword.setError(getString(R.string.err_short_password));
            valid = false;
        }

        if (!valid) {
            return;
        }

        Store store = Store.get(this);
        if (store.findAccount(phone) != null) {
            tilPhone.setError(getString(R.string.err_phone_taken));
            return;
        }
        if (store.findAccount(email) != null) {
            tilEmail.setError(getString(R.string.err_email_taken));
            return;
        }
        store.register(currentRole, isPoint || isBakery ? orgName : "", name, phone, email, city, password);

        int successMsg = isPoint ? R.string.msg_point_created
                : isBakery ? R.string.msg_bakery_created
                : R.string.msg_account_created;
        Toast.makeText(this, successMsg, Toast.LENGTH_SHORT).show();
        openLogin();
    }

    private void openLogin() {
        NavHelper.open(this, NavHelper.SCREEN_LOGIN, null, true);
    }

    private String textOf(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString().trim();
    }

    private void clearErrorOnType(TextInputEditText editText, TextInputLayout layout) {
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                clearError(layout);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }
}
