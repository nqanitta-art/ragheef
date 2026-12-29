package com.example.ragheef;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputLayout;

/** تعديل بيانات الحساب، لكل الأدوار. */
public class EditProfileActivity extends AppCompatActivity {

    private Store store;
    private Store.Account account;
    private boolean hasOrg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.enableEdgeToEdge(this, false);
        setContentView(R.layout.activity_edit_profile);
        UiUtils.applySystemBarsPadding(findViewById(R.id.edit_profile_root), null);

        store = Store.get(this);
        account = store.current();
        hasOrg = !NavHelper.ROLE_CITIZEN.equals(account.role);

        if (hasOrg) {
            boolean isPoint = NavHelper.ROLE_POINT.equals(account.role);
            setLabel(R.id.tv_label_org_name, isPoint ? R.string.label_point_name : R.string.label_bakery_name);
            setLabel(R.id.tv_label_full_name, isPoint ? R.string.label_manager_name : R.string.label_owner_name);
            setLabel(R.id.tv_label_city, R.string.label_address);
        } else {
            findViewById(R.id.tv_label_org_name).setVisibility(View.GONE);
            findViewById(R.id.til_org_name).setVisibility(View.GONE);
        }

        // بعد تدوير الشاشة الحقول بترجّع نصها لحالها
        if (savedInstanceState == null) {
            setText(R.id.et_org_name, account.org);
            setText(R.id.et_full_name, account.name);
            setText(R.id.et_phone, account.phone);
            setText(R.id.et_email, account.email);
            setText(R.id.et_city, account.city);
        }

        findViewById(R.id.btn_save_profile).setOnClickListener(v -> save());
        findViewById(R.id.btn_cancel_edit).setOnClickListener(v -> finish());
    }

    private void save() {
        String org = text(R.id.et_org_name);
        String name = text(R.id.et_full_name);
        String phone = text(R.id.et_phone).replace(" ", "");
        String email = text(R.id.et_email);
        String city = text(R.id.et_city);

        // & وليس && عشان تظهر كل الأخطاء مرة وحدة
        boolean valid = check(R.id.til_org_name, !hasOrg || !org.isEmpty(), R.string.err_required)
                & check(R.id.til_full_name, !name.isEmpty(), R.string.err_required)
                & check(R.id.til_phone, phone.matches("^05\\d{8}$"), R.string.err_invalid_phone)
                & check(R.id.til_email, Patterns.EMAIL_ADDRESS.matcher(email).matches(),
                        R.string.err_invalid_email)
                & check(R.id.til_city, !city.isEmpty(), R.string.err_required);
        if (!valid
                || !check(R.id.til_phone, isFree(phone), R.string.err_phone_taken)
                || !check(R.id.til_email, isFree(email), R.string.err_email_taken)) {
            return;
        }

        store.updateAccount(account, org, name, phone, email, city);
        Toast.makeText(this, R.string.msg_profile_saved, Toast.LENGTH_SHORT).show();
        finish();
    }

    /** الهاتف أو البريد مش مستخدم بحساب ثاني. */
    private boolean isFree(String identifier) {
        Store.Account other = store.findAccount(identifier);
        return other == null || other == account;
    }

    private boolean check(@IdRes int layoutId, boolean ok, @StringRes int error) {
        TextInputLayout layout = findViewById(layoutId);
        layout.setError(ok ? null : getString(error));
        layout.setErrorEnabled(!ok);
        return ok;
    }

    private void setLabel(@IdRes int id, @StringRes int text) {
        ((TextView) findViewById(id)).setText(text);
    }

    private void setText(@IdRes int id, String text) {
        ((TextView) findViewById(id)).setText(text);
    }

    private String text(@IdRes int id) {
        return ((TextView) findViewById(id)).getText().toString().trim();
    }
}
