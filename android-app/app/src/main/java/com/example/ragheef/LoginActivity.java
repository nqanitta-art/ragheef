package com.example.ragheef;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.inputmethod.EditorInfo;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private ConstraintLayout loginRoot;
    private TextInputLayout tilIdentifier;
    private TextInputLayout tilLoginPassword;
    private TextInputEditText etIdentifier;
    private TextInputEditText etLoginPassword;
    private MaterialButton btnLogin;
    private TextView tvCreateAccountLink;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.enableEdgeToEdge(this, false);
        setContentView(R.layout.activity_login);

        bindViews();
        UiUtils.applySystemBarsPadding(loginRoot, bottomNav);
        NavHelper.setupGuestNav(this, bottomNav, R.id.nav_guest_login);

        btnLogin.setOnClickListener(v -> submit());
        tvCreateAccountLink.setOnClickListener(v ->
                NavHelper.open(this, NavHelper.SCREEN_ROLE, null, true));

        // زر "تم" في الكيبورد بعد كلمة المرور = دخول
        etLoginPassword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                submit();
                return true;
            }
            return false;
        });

        clearErrorOnType(etIdentifier, tilIdentifier);
        clearErrorOnType(etLoginPassword, tilLoginPassword);
    }

    private void bindViews() {
        loginRoot = findViewById(R.id.login_root);
        tilIdentifier = findViewById(R.id.til_identifier);
        tilLoginPassword = findViewById(R.id.til_login_password);
        etIdentifier = findViewById(R.id.et_identifier);
        etLoginPassword = findViewById(R.id.et_login_password);
        btnLogin = findViewById(R.id.btn_login);
        tvCreateAccountLink = findViewById(R.id.tv_create_account_link);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    /** التحقق من الحقول ثم الدخول. نوع الحساب بيحدد الرئيسية اللي بتفتح. */
    private void submit() {
        // Enter من كيبورد حقيقي بينبعت مرتين (كبس ورفع)، فبنتجاهل الثانية بعد ما نجح الدخول
        if (isFinishing()) {
            return;
        }

        String identifier = textOf(etIdentifier);
        String password = textOf(etLoginPassword);

        boolean valid = true;

        if (TextUtils.isEmpty(identifier)) {
            tilIdentifier.setError(getString(R.string.err_required));
            valid = false;
        } else if (!isPhone(identifier) && !Patterns.EMAIL_ADDRESS.matcher(identifier).matches()) {
            tilIdentifier.setError(getString(R.string.err_invalid_identifier));
            valid = false;
        }

        if (TextUtils.isEmpty(password)) {
            tilLoginPassword.setError(getString(R.string.err_required));
            valid = false;
        } else if (password.length() < 6) {
            tilLoginPassword.setError(getString(R.string.err_short_password));
            valid = false;
        }

        if (!valid) {
            return;
        }

        Store.Account account = Store.get(this).login(identifier, password);
        if (account == null) {
            tilLoginPassword.setError(getString(R.string.err_login_failed));
            return;
        }

        Toast.makeText(this, R.string.msg_login_success, Toast.LENGTH_SHORT).show();
        // بنسكّر كل شاشات الزائر (مثل اختيار الدور) عشان زر الرجوع ما يرجّع إلها بعد الدخول
        if (NavHelper.open(this, NavHelper.homeScreenFor(account.role))) {
            finishAffinity();
        }
    }

    private boolean isPhone(String value) {
        return value.replace(" ", "").matches("^05\\d{8}$");
    }

    private String textOf(TextInputEditText editText) {
        return editText.getText() == null ? "" : editText.getText().toString().trim();
    }

    /** يمسح الخطأ ويلغي المساحة المحجوزة له تحت الحقل. */
    private void clearError(TextInputLayout layout) {
        if (layout.isErrorEnabled()) {
            layout.setError(null);
            layout.setErrorEnabled(false);
        }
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
