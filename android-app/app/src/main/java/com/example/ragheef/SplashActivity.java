package com.example.ragheef;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DELAY_MS = 2500L;

    private ConstraintLayout splashRoot;
    private LinearLayout splashContent;
    private FrameLayout logoContainer;
    private ImageView imgLogo;
    private TextView tvAppName;
    private TextView tvTagline;
    private BottomNavigationView bottomNav;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean autoContinue = false;

    private final Runnable goToRoleScreen = new Runnable() {
        @Override
        public void run() {
            autoContinue = false;
            // إذا المستخدم مسجّل دخوله من قبل بنفتح رئيسيته مباشرة
            Store.Account account = Store.get(SplashActivity.this).current();
            NavHelper.open(SplashActivity.this, account == null
                    ? NavHelper.SCREEN_ROLE : NavHelper.homeScreenFor(account.role), null, true);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UiUtils.enableEdgeToEdge(this, true);
        setContentView(R.layout.activity_splash);

        bindViews();
        UiUtils.applySystemBarsPadding(splashRoot, bottomNav);
        NavHelper.setupGuestNav(this, bottomNav, R.id.nav_guest_home);

        // إذا فُتحت من تبويب "الرئيسية" ما ننتقل تلقائياً
        boolean openedFromNav = getIntent().getBooleanExtra(NavHelper.EXTRA_FROM_NAV, false);
        autoContinue = !openedFromNav;

        // الضغط على الشاشة أو الشعار ينقل فوراً لاختيار الدور
        splashRoot.setOnClickListener(v -> skipToNext());
        splashContent.setOnClickListener(v -> skipToNext());
        logoContainer.setOnClickListener(v -> skipToNext());

        if (savedInstanceState == null) {
            playIntroAnimation();
        }
    }

    private void bindViews() {
        splashRoot = findViewById(R.id.splash_root);
        splashContent = findViewById(R.id.splash_content);
        logoContainer = findViewById(R.id.logo_container);
        imgLogo = findViewById(R.id.img_logo);
        tvAppName = findViewById(R.id.tv_app_name);
        tvTagline = findViewById(R.id.tv_tagline);
        bottomNav = findViewById(R.id.bottom_nav);
    }

    private void playIntroAnimation() {
        float shift = UiUtils.dp(this, 24);

        logoContainer.setAlpha(0f);
        logoContainer.setScaleX(0.6f);
        logoContainer.setScaleY(0.6f);
        logoContainer.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(600)
                .setInterpolator(new OvershootInterpolator(1.2f))
                .start();

        imgLogo.setRotation(-20f);
        imgLogo.animate()
                .rotation(0f)
                .setStartDelay(150)
                .setDuration(600)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        tvAppName.setAlpha(0f);
        tvAppName.setTranslationY(shift);
        tvAppName.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(250)
                .setDuration(500)
                .setInterpolator(new DecelerateInterpolator())
                .start();

        tvTagline.setAlpha(0f);
        tvTagline.setTranslationY(shift);
        tvTagline.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(400)
                .setDuration(500)
                .setInterpolator(new DecelerateInterpolator())
                .start();
    }

    private void skipToNext() {
        handler.removeCallbacks(goToRoleScreen);
        goToRoleScreen.run();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (autoContinue) {
            handler.postDelayed(goToRoleScreen, SPLASH_DELAY_MS);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(goToRoleScreen);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
