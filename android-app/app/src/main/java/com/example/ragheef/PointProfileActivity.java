package com.example.ragheef;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/**
 * شاشة 7ب: الملف الشخصي لنقطة التوزيع.
 */
public class PointProfileActivity extends AppCompatActivity {

    private ConstraintLayout pointProfileRoot;
    private MaterialButton btnEditProfile;
    private MaterialButton btnLogout;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.enableEdgeToEdge(this, false);
        setContentView(R.layout.activity_point_profile);

        bindViews();
        UiUtils.applySystemBarsPadding(pointProfileRoot, bottomNav);
        NavHelper.setupUserNav(this, bottomNav, R.id.nav_point_profile);

        btnEditProfile.setOnClickListener(v -> NavHelper.open(this, NavHelper.SCREEN_EDIT_PROFILE));

        btnLogout.setOnClickListener(v -> confirmLogout());

        // زر الرجوع بيرجّع لرئيسية النقطة بدل ما يسكّر التطبيق
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                openHome();
            }
        });
    }

    private void bindViews() {
        pointProfileRoot = findViewById(R.id.point_profile_root);
        btnEditProfile = findViewById(R.id.btn_edit_profile);
        btnLogout = findViewById(R.id.btn_logout);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    @Override
    protected void onResume() {
        super.onResume();
        Store.Account account = Store.get(this).current();
        ((TextView) findViewById(R.id.tv_profile_name)).setText(account.org);
        ((TextView) findViewById(R.id.tv_profile_manager)).setText(account.name);
        ((TextView) findViewById(R.id.tv_profile_phone)).setText(UiUtils.phoneText(account.phone));
        ((TextView) findViewById(R.id.tv_profile_email)).setText(account.email);
        ((TextView) findViewById(R.id.tv_profile_address)).setText(account.city);
    }

    /** الرئيسية مفتوحة تحت هاي الشاشة، فبيكفي نسكّر الملف الشخصي. */
    private void openHome() {
        finish();
        overridePendingTransition(0, 0);
    }

    private void confirmLogout() {
        AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialog_logout_title)
                .setMessage(R.string.dialog_logout_message)
                .setPositiveButton(R.string.btn_logout, (d, which) -> logout())
                .setNegativeButton(R.string.btn_cancel, null)
                .create();
        // النافذة بتاخد اتجاه لغة الجهاز، فبنثبّتها من اليمين لليسار قبل ما تنعرض
        if (dialog.getWindow() != null) {
            dialog.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        }
        dialog.show();
        // زر تسجيل الخروج بالأحمر عشان يبيّن إنه إجراء مهم
        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setTextColor(getColor(R.color.error));
    }

    /** يرجع لشاشة الدخول ويمسح كل الشاشات السابقة. */
    private void logout() {
        Store.get(this).logout();
        Toast.makeText(this, R.string.msg_logged_out, Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
