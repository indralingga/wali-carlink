package com.wali.carlink.ui.phone;

/* JADX INFO: compiled from: PhoneMainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J.\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u000eH\u0002J\u0012\u0010!\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020&H\u0014J\b\u0010'\u001a\u00020\u000eH\u0014J\b\u0010(\u001a\u00020\u000eH\u0002J\u0016\u0010)\u001a\u00020\u000e2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0+H\u0002J\b\u0010,\u001a\u00020\u000eH\u0002J\b\u0010-\u001a\u00020\u000eH\u0002J\b\u0010.\u001a\u00020\u000eH\u0002J\b\u0010/\u001a\u00020\u000eH\u0002J\b\u00100\u001a\u00020\u000eH\u0002J*\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u0002032\b\b\u0002\u00106\u001a\u000203H\u0002J\b\u00107\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/wali/carlink/ui/phone/PhoneMainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "btnPhoneAdmin", "Landroid/widget/LinearLayout;", "btnPhoneConfig", "btnPhoneLicenseMenu", "licenseStatusDialog", "Landroidx/appcompat/app/AlertDialog;", "mainHandler", "Landroid/os/Handler;", "tvMenuLicenseStatus", "Landroid/widget/TextView;", "applyPhoneCardDimensions", "", "ivCard", "Landroid/widget/ImageView;", "bmpWidth", "", "bmpHeight", "checkAndRequestAllPermissions", "handleLogoMemberCardClick", "initViews", "loadAdminData", "pbLoading", "Landroid/widget/ProgressBar;", "tvEmpty", "licenseItems", "", "Lcom/wali/carlink/license/CarlinkLicenseItem;", "adapter", "Landroid/widget/BaseAdapter;", "notifyLicenseUpdated", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "onResume", "showActivateDialog", "showAddUserDialog", "onAdded", "Lkotlin/Function0;", "showAdminLoginPrompt", "showAdminPanelDialog", "showDeleteLicenseConfirmDialog", "showLicenseStatusDialog", "showMemberCardDialog", "showNewLicenseSuccessDialog", "name", "", "phone", "key", "durationType", "updateLicenseUi", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PhoneMainActivity extends androidx.appcompat.app.AppCompatActivity {
    public static final int $stable = 8;
    private android.widget.LinearLayout btnPhoneAdmin;
    private android.widget.LinearLayout btnPhoneConfig;
    private android.widget.LinearLayout btnPhoneLicenseMenu;
    private androidx.appcompat.app.AlertDialog licenseStatusDialog;
    private androidx.appcompat.app.AlertDialog activateDialog;
    private androidx.appcompat.app.AlertDialog adminPanelDialog;
    private final android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
    private android.widget.TextView tvMenuLicenseStatus;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(android.os.Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!isTaskRoot()) {
            android.content.Intent intent = getIntent();
            if (intent != null && intent.hasCategory(android.content.Intent.CATEGORY_LAUNCHER) && android.content.Intent.ACTION_MAIN.equals(intent.getAction())) {
                finish();
                return;
            }
        }
        com.wali.carlink.utils.CarSettingsManager.INSTANCE.ensureCurrentAsDefaultLocked(this);
        setContentView(com.wali.carlink.R.layout.activity_phone_main);
        checkAndRequestAllPermissions();
        initViews();
        updateLicenseUi();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent.getBooleanExtra("REQUEST_ALL_PERMISSIONS", false)) {
            checkAndRequestAllPermissions();
        }
        if (intent.getBooleanExtra("AUTO_PICK_VIDEO_FOLDER", false)) {
            android.content.Intent intent2 = new android.content.Intent(this, (java.lang.Class<?>) com.wali.carlink.ui.phone.ConfigActivity.class);
            intent2.putExtra("AUTO_PICK_VIDEO_FOLDER", true);
            startActivity(intent2);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() throws java.lang.Throwable {
        super.onResume();
        updateLicenseUi();
        com.wali.carlink.license.LicenseManager.INSTANCE.syncLicenseWithServer(this, new kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity.onResume.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool) {
                invoke(bool.booleanValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    com.wali.carlink.ui.phone.PhoneMainActivity.this.updateLicenseUi();
                }
            }
        });
    }

    private final void initViews() {
        android.view.View viewFindViewById = findViewById(com.wali.carlink.R.id.btn_phone_license_menu);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.btnPhoneLicenseMenu = (android.widget.LinearLayout) viewFindViewById;
        android.view.View viewFindViewById2 = findViewById(com.wali.carlink.R.id.tv_menu_license_status);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvMenuLicenseStatus = (android.widget.TextView) viewFindViewById2;
        android.view.View viewFindViewById3 = findViewById(com.wali.carlink.R.id.btn_phone_config);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.btnPhoneConfig = (android.widget.LinearLayout) viewFindViewById3;
        android.view.View viewFindViewById4 = findViewById(com.wali.carlink.R.id.btn_phone_admin);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.btnPhoneAdmin = (android.widget.LinearLayout) viewFindViewById4;
        ((android.widget.ImageView) findViewById(com.wali.carlink.R.id.iv_phone_logo)).setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.initViews$lambda$1(this.f$0, view);
            }
        });
        android.widget.LinearLayout linearLayout = this.btnPhoneLicenseMenu;
        android.widget.LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("btnPhoneLicenseMenu");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) throws java.lang.Throwable {
                com.wali.carlink.ui.phone.PhoneMainActivity.initViews$lambda$2(this.f$0, view);
            }
        });
        android.view.View btnLaunchCar = findViewById(com.wali.carlink.R.id.btn_phone_launch_car);
        if (btnLaunchCar != null) {
            btnLaunchCar.setOnClickListener(new android.view.View.OnClickListener() {
                @Override
                public final void onClick(android.view.View view) {
                    PhoneMainActivity.this.startActivity(new android.content.Intent(PhoneMainActivity.this, com.wali.carlink.car.CarMainActivity.class));
                }
            });
        }
        android.widget.LinearLayout linearLayout3 = this.btnPhoneConfig;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("btnPhoneConfig");
            linearLayout3 = null;
        }
        linearLayout3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.initViews$lambda$3(this.f$0, view);
            }
        });
        android.widget.LinearLayout linearLayout4 = this.btnPhoneAdmin;
        if (linearLayout4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("btnPhoneAdmin");
        } else {
            linearLayout2 = linearLayout4;
        }
        linearLayout2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.initViews$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$1(com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.handleLogoMemberCardClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$2(com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.view.View view) throws java.lang.Throwable {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showLicenseStatusDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$3(com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startActivity(new android.content.Intent(this$0, (java.lang.Class<?>) com.wali.carlink.ui.phone.ConfigActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$4(com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (com.wali.carlink.license.LicenseManager.INSTANCE.isAdmin(this$0)) {
            this$0.showAdminPanelDialog();
        } else {
            this$0.showAdminLoginPrompt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLicenseUi() {
        java.lang.String str;
        java.lang.String str2;
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        android.widget.LinearLayout linearLayout = null;
        if (com.wali.carlink.license.LicenseManager.INSTANCE.isActivated(phoneMainActivity)) {
            java.lang.String userName = com.wali.carlink.license.LicenseManager.INSTANCE.getUserName(phoneMainActivity);
            java.lang.String durationType = com.wali.carlink.license.LicenseManager.INSTANCE.getDurationType(phoneMainActivity);
            java.lang.String expiresAt = com.wali.carlink.license.LicenseManager.INSTANCE.getExpiresAt(phoneMainActivity);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(durationType, "1_YEAR") || (str2 = expiresAt) == null || str2.length() == 0) {
                str = kotlin.jvm.internal.Intrinsics.areEqual(durationType, "1_YEAR") ? "1 Tahun" : "Seumur Hidup";
            } else {
                str = "1 Tahun (s.d. " + com.wali.carlink.license.LicenseManager.INSTANCE.formatExpiryDate(expiresAt) + ")";
            }
            android.widget.TextView textView = this.tvMenuLicenseStatus;
            if (textView == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMenuLicenseStatus");
                textView = null;
            }
            textView.setText("✅ Aktif " + str + (userName.length() > 0 ? " • " + userName : ""));
            android.widget.TextView textView2 = this.tvMenuLicenseStatus;
            if (textView2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMenuLicenseStatus");
                textView2 = null;
            }
            textView2.setTextColor(android.graphics.Color.parseColor("#00E676"));
        } else if (com.wali.carlink.license.LicenseManager.INSTANCE.isTrialActive(phoneMainActivity)) {
            java.lang.String trialDuration = com.wali.carlink.license.LicenseManager.INSTANCE.formatTrialDuration(com.wali.carlink.license.LicenseManager.INSTANCE.getRemainingTrialMinutes(phoneMainActivity));
            android.widget.TextView textView3 = this.tvMenuLicenseStatus;
            if (textView3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMenuLicenseStatus");
                textView3 = null;
            }
            textView3.setText("⏱️ Mode Uji Coba: Sisa " + trialDuration);
            android.widget.TextView textView4 = this.tvMenuLicenseStatus;
            if (textView4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMenuLicenseStatus");
                textView4 = null;
            }
            textView4.setTextColor(android.graphics.Color.parseColor("#FFD600"));
        } else {
            android.widget.TextView textView5 = this.tvMenuLicenseStatus;
            if (textView5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMenuLicenseStatus");
                textView5 = null;
            }
            textView5.setText("🔒 Belum Aktif (Ketuk untuk Aktivasi)");
            android.widget.TextView textView6 = this.tvMenuLicenseStatus;
            if (textView6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMenuLicenseStatus");
                textView6 = null;
            }
            textView6.setTextColor(android.graphics.Color.parseColor("#FF5252"));
        }
        boolean z = com.wali.carlink.license.LicenseManager.INSTANCE.isActivated(phoneMainActivity) && com.wali.carlink.license.LicenseManager.INSTANCE.isAdmin(phoneMainActivity);
        android.widget.LinearLayout linearLayout2 = this.btnPhoneAdmin;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("btnPhoneAdmin");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setVisibility(z ? 0 : 8);
    }

    private final void showLicenseStatusDialog() throws java.lang.Throwable {
        if (this.licenseStatusDialog != null && this.licenseStatusDialog.isShowing()) {
            try {
                this.licenseStatusDialog.dismiss();
            } catch (java.lang.Throwable ignored) {}
        }
        android.view.View viewInflate = getLayoutInflater().inflate(com.wali.carlink.R.layout.dialog_license_status, (android.view.ViewGroup) null);
        final android.widget.TextView textView = (android.widget.TextView) viewInflate.findViewById(com.wali.carlink.R.id.tv_dialog_license_badge);
        final android.widget.TextView textView2 = (android.widget.TextView) viewInflate.findViewById(com.wali.carlink.R.id.tv_dialog_license_desc);
        final android.widget.LinearLayout linearLayout = (android.widget.LinearLayout) viewInflate.findViewById(com.wali.carlink.R.id.layout_dialog_user_info);
        final android.widget.TextView textView3 = (android.widget.TextView) viewInflate.findViewById(com.wali.carlink.R.id.tv_dialog_user_name);
        final android.widget.TextView textView4 = (android.widget.TextView) viewInflate.findViewById(com.wali.carlink.R.id.tv_dialog_user_phone);
        final android.widget.TextView textView5 = (android.widget.TextView) viewInflate.findViewById(com.wali.carlink.R.id.tv_dialog_user_license_key);
        android.widget.TextView textView6 = (android.widget.TextView) viewInflate.findViewById(com.wali.carlink.R.id.tv_dialog_device_id);
        android.widget.LinearLayout linearLayout2 = (android.widget.LinearLayout) viewInflate.findViewById(com.wali.carlink.R.id.layout_dialog_device_id);
        final android.widget.Button button = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_dialog_trial);
        final android.widget.Button button2 = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_dialog_activate);
        android.widget.LinearLayout linearLayout3 = (android.widget.LinearLayout) viewInflate.findViewById(com.wali.carlink.R.id.btn_dialog_whatsapp);
        android.widget.Button button3 = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_dialog_close);
        android.widget.ImageView imageView = (android.widget.ImageView) viewInflate.findViewById(com.wali.carlink.R.id.btn_dialog_close_icon);
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        final java.lang.String deviceId = com.wali.carlink.license.LicenseManager.INSTANCE.getDeviceId(phoneMainActivity);
        textView6.setText("ID Perangkat: " + deviceId);
        linearLayout2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showLicenseStatusDialog$lambda$5(this.f$0, deviceId, view);
            }
        });
        final androidx.appcompat.app.AlertDialog alertDialogCreate = new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity).setView(viewInflate).create();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        this.licenseStatusDialog = alertDialogCreate;
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.setCanceledOnTouchOutside(true);
        android.view.Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        showLicenseStatusDialog$refreshDialogUi(this, textView, linearLayout, textView3, textView4, textView5, textView2, button, button2);
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda27
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) throws java.lang.Throwable {
                com.wali.carlink.ui.phone.PhoneMainActivity.showLicenseStatusDialog$lambda$6(button, this, textView, linearLayout, textView3, textView4, textView5, textView2, button2, view);
            }
        });
        button2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda28
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) throws java.lang.Throwable {
                com.wali.carlink.ui.phone.PhoneMainActivity.showLicenseStatusDialog$lambda$7(alertDialogCreate, this, view);
            }
        });
        linearLayout3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda29
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showLicenseStatusDialog$lambda$8(this.f$0, view);
            }
        });
        button3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda30
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showLicenseStatusDialog$lambda$9(alertDialogCreate, view);
            }
        });
        imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showLicenseStatusDialog$lambda$10(alertDialogCreate, view);
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLicenseStatusDialog$lambda$5(com.wali.carlink.ui.phone.PhoneMainActivity this$0, java.lang.String deviceId, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "$deviceId");
        java.lang.Object systemService = this$0.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((android.content.ClipboardManager) systemService).setPrimaryClip(android.content.ClipData.newPlainText("ID Perangkat Carlink", deviceId));
        android.widget.Toast.makeText(this$0, "ID Perangkat disalin: " + deviceId, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLicenseStatusDialog$refreshDialogUi(com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity, android.widget.TextView textView, android.widget.LinearLayout linearLayout, android.widget.TextView textView2, android.widget.TextView textView3, android.widget.TextView textView4, android.widget.TextView textView5, android.widget.Button button, android.widget.Button button2) {
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3;
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity2 = phoneMainActivity;
        if (com.wali.carlink.license.LicenseManager.INSTANCE.isActivated(phoneMainActivity2)) {
            java.lang.String durationType = com.wali.carlink.license.LicenseManager.INSTANCE.getDurationType(phoneMainActivity2);
            java.lang.String expiresAt = com.wali.carlink.license.LicenseManager.INSTANCE.getExpiresAt(phoneMainActivity2);
            boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(durationType, "1_YEAR");
            if (!zAreEqual || (str3 = expiresAt) == null || str3.length() == 0) {
                str = zAreEqual ? "✅ AKTIF 1 TAHUN" : "✅ AKTIF SEUMUR HIDUP";
            } else {
                str = "✅ AKTIF (1 TAHUN s.d. " + com.wali.carlink.license.LicenseManager.INSTANCE.formatExpiryDate(expiresAt) + ")";
            }
            textView.setText(str);
            textView.setBackgroundResource(com.wali.carlink.R.drawable.bg_license_badge_active);
            textView.setTextColor(android.graphics.Color.parseColor("#00E676"));
            linearLayout.setVisibility(0);
            textView2.setText("Pemilik: " + com.wali.carlink.license.LicenseManager.INSTANCE.getUserName(phoneMainActivity2));
            textView3.setText("No HP: " + com.wali.carlink.license.LicenseManager.INSTANCE.getUserPhone(phoneMainActivity2));
            textView4.setText("Kode Lisensi: " + com.wali.carlink.license.LicenseManager.INSTANCE.getLicenseKey(phoneMainActivity2));
            textView5.setText((!zAreEqual || (str2 = expiresAt) == null || str2.length() == 0) ? "Lisensi resmi seumur hidup terikat secara permanen pada perangkat ini. Dashboard Carlink terbuka penuh." : "Lisensi resmi berlaku 1 tahun hingga " + com.wali.carlink.license.LicenseManager.INSTANCE.formatExpiryDate(expiresAt) + " pada perangkat ini. Dashboard Carlink terbuka penuh.");
            button.setVisibility(8);
            button2.setText("🗑️ Hapus Lisensi");
            button2.setBackgroundResource(com.wali.carlink.R.drawable.bg_button_gradient_red);
            return;
        }
        if (com.wali.carlink.license.LicenseManager.INSTANCE.isTrialActive(phoneMainActivity2)) {
            java.lang.String trialDuration = com.wali.carlink.license.LicenseManager.INSTANCE.formatTrialDuration(com.wali.carlink.license.LicenseManager.INSTANCE.getRemainingTrialMinutes(phoneMainActivity2));
            textView.setText("⏳ UJI COBA (" + trialDuration + ")");
            textView.setBackgroundResource(com.wali.carlink.R.drawable.bg_license_badge_trial);
            textView.setTextColor(android.graphics.Color.parseColor("#FFD600"));
            linearLayout.setVisibility(8);
            textView5.setText("Mode uji coba gratis aktif. Sisa waktu: " + trialDuration + " lagi.\nMasukkan kode lisensi seumur hidup agar dashboard tidak terkunci.");
            button.setVisibility(8);
            button2.setText("🔑 Aktivasi Lisensi");
            button2.setBackgroundResource(com.wali.carlink.R.drawable.bg_button_gradient_teal);
            return;
        }
        java.lang.String trialDuration2 = com.wali.carlink.license.LicenseManager.INSTANCE.formatTrialDuration(com.wali.carlink.license.LicenseManager.INSTANCE.getRemainingTrialMinutes(phoneMainActivity2));
        textView.setText("🔒 BELUM AKTIF");
        textView.setBackgroundResource(com.wali.carlink.R.drawable.bg_license_badge_locked);
        textView.setTextColor(android.graphics.Color.parseColor("#FF5252"));
        linearLayout.setVisibility(8);
        textView5.setText("Aplikasi belum diaktifkan (Sisa Uji Coba: " + trialDuration2 + "). Anda dapat mencoba demo gratis atau memasukkan kode lisensi seumur hidup.");
        button.setVisibility(0);
        button.setText("⏱️ Mulai / Cek Uji Coba");
        button2.setText("🔑 Aktivasi Lisensi");
        button2.setBackgroundResource(com.wali.carlink.R.drawable.bg_button_gradient_teal);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLicenseStatusDialog$lambda$6(final android.widget.Button button, final com.wali.carlink.ui.phone.PhoneMainActivity this$0, final android.widget.TextView textView, final android.widget.LinearLayout linearLayout, final android.widget.TextView textView2, final android.widget.TextView textView3, final android.widget.TextView textView4, final android.widget.TextView textView5, final android.widget.Button button2, android.view.View view) throws java.lang.Throwable {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        button.setEnabled(false);
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
        android.widget.Toast.makeText(phoneMainActivity, "Menghubungi server lisensi...", 0).show();
        com.wali.carlink.license.LicenseManager.INSTANCE.startOrCheckTrial(phoneMainActivity, new kotlin.jvm.functions.Function3<java.lang.Boolean, java.lang.String, java.lang.Integer, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showLicenseStatusDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.lang.String str, java.lang.Integer num) {
                invoke(bool.booleanValue(), str, num.intValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(boolean z, java.lang.String message, int i) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                button.setEnabled(true);
                android.widget.Toast.makeText(this$0, message + " (Sisa: " + com.wali.carlink.license.LicenseManager.INSTANCE.formatTrialDuration(i) + ")", 1).show();
                com.wali.carlink.ui.phone.PhoneMainActivity.showLicenseStatusDialog$refreshDialogUi(this$0, textView, linearLayout, textView2, textView3, textView4, textView5, button, button2);
                this$0.updateLicenseUi();
                this$0.notifyLicenseUpdated();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLicenseStatusDialog$lambda$7(androidx.appcompat.app.AlertDialog dialog, com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.view.View view) throws java.lang.Throwable {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        dialog.dismiss();
        if (com.wali.carlink.license.LicenseManager.INSTANCE.isActivated(this$0)) {
            this$0.showDeleteLicenseConfirmDialog();
        } else {
            this$0.showActivateDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLicenseStatusDialog$lambda$8(com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
        java.lang.String userPhone = com.wali.carlink.license.LicenseManager.INSTANCE.getUserPhone(phoneMainActivity);
        java.lang.String userName = com.wali.carlink.license.LicenseManager.INSTANCE.getUserName(phoneMainActivity);
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Order Lisensi\n\nNama : ");
        sb.append(userName).append("\nNo HP : ");
        sb.append(userPhone).append("\n\nMau order lisensi bagaimana caranya yah ?");
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        try {
            this$0.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("https://api.whatsapp.com/send?phone=6285117009904&text=" + android.net.Uri.encode(string))));
        } catch (java.lang.Exception e) {
            android.widget.Toast.makeText(phoneMainActivity, "Gagal membuka WhatsApp: " + e.getMessage(), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLicenseStatusDialog$lambda$9(androidx.appcompat.app.AlertDialog dialog, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLicenseStatusDialog$lambda$10(androidx.appcompat.app.AlertDialog dialog, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    private final void showDeleteLicenseConfirmDialog() {
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity).setTitle("🗑️ Hapus Lisensi dari Perangkat?").setMessage("Lisensi '" + com.wali.carlink.license.LicenseManager.INSTANCE.getUserName(phoneMainActivity) + "' (" + com.wali.carlink.license.LicenseManager.INSTANCE.getLicenseKey(phoneMainActivity) + ") akan dicabut dari HP ini.\n\nSistem akan memeriksa status uji coba jika masih ada sisa waktu, atau dashboard akan terkunci.").setPositiveButton("Hapus Lisensi", new android.content.DialogInterface.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda25
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) throws java.lang.Throwable {
                com.wali.carlink.ui.phone.PhoneMainActivity.showDeleteLicenseConfirmDialog$lambda$11(this.f$0, dialogInterface, i);
            }
        }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDeleteLicenseConfirmDialog$lambda$11(final com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.content.DialogInterface dialogInterface, int i) throws java.lang.Throwable {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
        com.wali.carlink.license.LicenseManager.INSTANCE.clearLocalLicense(phoneMainActivity);
        android.widget.Toast.makeText(phoneMainActivity, "Lisensi dihapus. Memeriksa sisa waktu uji coba...", 0).show();
        this$0.updateLicenseUi();
        this$0.notifyLicenseUpdated();
        com.wali.carlink.license.LicenseManager.INSTANCE.startOrCheckTrial(phoneMainActivity, new kotlin.jvm.functions.Function3<java.lang.Boolean, java.lang.String, java.lang.Integer, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showDeleteLicenseConfirmDialog$1$1
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.lang.String str, java.lang.Integer num) {
                invoke(bool.booleanValue(), str, num.intValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(boolean z, java.lang.String str, int i2) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
                this.this$0.updateLicenseUi();
                this.this$0.notifyLicenseUpdated();
                android.widget.Toast.makeText(this.this$0, "Sisa waktu uji coba: " + com.wali.carlink.license.LicenseManager.INSTANCE.formatTrialDuration(i2), 1).show();
            }
        });
    }

    private final void handleLogoMemberCardClick() {
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        if (kotlin.text.StringsKt.trim((java.lang.CharSequence) com.wali.carlink.license.LicenseManager.INSTANCE.getUserPhone(phoneMainActivity)).toString().length() == 0) {
            android.widget.Toast.makeText(phoneMainActivity, "Silakan aktivasi lisensi terlebih dahulu.", 0).show();
        } else {
            showMemberCardDialog();
        }
    }

    static /* synthetic */ void applyPhoneCardDimensions$default(com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity, android.widget.ImageView imageView, int i, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 2) != 0) {
            i = 635;
        }
        if ((i3 & 4) != 0) {
            i2 = 1024;
        }
        phoneMainActivity.applyPhoneCardDimensions(imageView, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyPhoneCardDimensions(android.widget.ImageView ivCard, int bmpWidth, int bmpHeight) {
        android.util.DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.heightPixels * 0.85f;
        float f2 = displayMetrics.widthPixels * 0.9f;
        float f3 = bmpHeight > 0 ? bmpWidth / bmpHeight : 0.6201172f;
        float f4 = f * f3;
        if (f4 > f2) {
            f = f2 / f3;
        } else {
            f2 = f4;
        }
        android.view.ViewGroup.LayoutParams layoutParams = ivCard.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new android.view.ViewGroup.LayoutParams((int) f2, (int) f);
        }
        layoutParams.width = (int) f2;
        layoutParams.height = (int) f;
        ivCard.setLayoutParams(layoutParams);
        ivCard.setScaleType(android.widget.ImageView.ScaleType.FIT_XY);
    }

    private final void showMemberCardDialog() {
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        android.view.View viewInflate = android.view.LayoutInflater.from(phoneMainActivity).inflate(com.wali.carlink.R.layout.dialog_member_card, (android.view.ViewGroup) null);
        final android.widget.ImageView imageView = (android.widget.ImageView) viewInflate.findViewById(com.wali.carlink.R.id.iv_card_pure_png);
        android.view.View viewFindViewById = viewInflate.findViewById(com.wali.carlink.R.id.card_dialog_root);
        final android.view.View viewFindViewById2 = viewInflate.findViewById(com.wali.carlink.R.id.layout_card_loading);
        final android.widget.TextView textView = (android.widget.TextView) viewInflate.findViewById(com.wali.carlink.R.id.tv_card_loading_status);
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) viewInflate.findViewById(com.wali.carlink.R.id.container_card_webview);
        final androidx.appcompat.app.AlertDialog alertDialogCreate = new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity, android.R.style.Theme.Black.NoTitleBar.Fullscreen).setView(viewInflate).create();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        android.view.Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
        viewFindViewById.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showMemberCardDialog$lambda$13(alertDialogCreate, view);
            }
        });
        imageView.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showMemberCardDialog$lambda$14(alertDialogCreate, view);
            }
        });
        viewFindViewById2.setVisibility(0);
        imageView.setVisibility(8);
        com.wali.carlink.license.MemberCardLoader memberCardLoader = com.wali.carlink.license.MemberCardLoader.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(viewGroup);
        memberCardLoader.loadCard(phoneMainActivity, viewGroup, new kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity.showMemberCardDialog.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.String str) {
                invoke2(str);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(java.lang.String msg) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
                textView.setText(msg);
            }
        }, new kotlin.jvm.functions.Function1<android.graphics.Bitmap, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity.showMemberCardDialog.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.graphics.Bitmap bitmap) {
                invoke2(bitmap);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(android.graphics.Bitmap bmp) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bmp, "bmp");
                viewFindViewById2.setVisibility(8);
                com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity2 = this;
                android.widget.ImageView ivCard = imageView;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(ivCard, "$ivCard");
                phoneMainActivity2.applyPhoneCardDimensions(ivCard, bmp.getWidth(), bmp.getHeight());
                imageView.setImageBitmap(bmp);
                imageView.setVisibility(0);
            }
        }, new kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity.showMemberCardDialog.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.String str) {
                invoke2(str);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(java.lang.String err) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(err, "err");
                viewFindViewById2.setVisibility(8);
                android.widget.Toast.makeText(this, err, 1).show();
                alertDialogCreate.dismiss();
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMemberCardDialog$lambda$13(androidx.appcompat.app.AlertDialog dialog, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMemberCardDialog$lambda$14(androidx.appcompat.app.AlertDialog dialog, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyLicenseUpdated() {
        try {
            sendBroadcast(new android.content.Intent("com.wali.carlink.ACTION_LICENSE_UPDATED"));
        } catch (java.lang.Exception unused) {
        }
    }

    private final void showActivateDialog() throws java.lang.Throwable {
        if (this.activateDialog != null && this.activateDialog.isShowing()) {
            try {
                this.activateDialog.dismiss();
            } catch (java.lang.Throwable ignored) {}
        }
        this.activateDialog = null;
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        android.view.View viewInflate = android.view.LayoutInflater.from(phoneMainActivity).inflate(com.wali.carlink.R.layout.dialog_activate_license, (android.view.ViewGroup) null);
        final android.widget.EditText editText = (android.widget.EditText) viewInflate.findViewById(com.wali.carlink.R.id.et_act_phone);
        final android.widget.EditText editText2 = (android.widget.EditText) viewInflate.findViewById(com.wali.carlink.R.id.et_act_license_key);
        android.widget.Button button = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_act_paste);
        android.widget.TextView textView = (android.widget.TextView) viewInflate.findViewById(com.wali.carlink.R.id.tv_act_device_info);
        android.widget.Button button2 = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_act_cancel);
        final android.widget.Button button3 = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_act_submit);
        textView.setText("ID Mesin Anda: " + com.wali.carlink.license.LicenseManager.INSTANCE.getDeviceId(phoneMainActivity));
        java.lang.String userPhone = com.wali.carlink.license.LicenseManager.INSTANCE.getUserPhone(phoneMainActivity);
        if (userPhone.length() > 0) {
            editText.setText(userPhone);
        }
        final androidx.appcompat.app.AlertDialog alertDialogCreate = new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity).setView(viewInflate).setCancelable(true).create();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        this.activateDialog = alertDialogCreate;
        alertDialogCreate.setOnCancelListener(new android.content.DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(android.content.DialogInterface dialogInterface) {
                PhoneMainActivity.this.activateDialog = null;
                try {
                    PhoneMainActivity.this.showLicenseStatusDialog();
                } catch (java.lang.Throwable ignored) {}
            }
        });
        android.view.Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showActivateDialog$lambda$15(this.f$0, editText2, view);
            }
        });
        button2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showActivateDialog$lambda$16(alertDialogCreate, view);
            }
        });
        button3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) throws java.lang.Throwable {
                com.wali.carlink.ui.phone.PhoneMainActivity.showActivateDialog$lambda$17(editText, editText2, this, button3, alertDialogCreate, view);
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActivateDialog$lambda$15(com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.widget.EditText editText, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        java.lang.Object systemService = this$0.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        android.content.ClipData primaryClip = ((android.content.ClipboardManager) systemService).getPrimaryClip();
        if (primaryClip == null || primaryClip.getItemCount() <= 0) {
            return;
        }
        editText.setText(kotlin.text.StringsKt.trim((java.lang.CharSequence) primaryClip.getItemAt(0).getText().toString()).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActivateDialog$lambda$16(androidx.appcompat.app.AlertDialog dialog, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showActivateDialog$lambda$17(android.widget.EditText editText, android.widget.EditText editText2, final com.wali.carlink.ui.phone.PhoneMainActivity this$0, final android.widget.Button button, final androidx.appcompat.app.AlertDialog dialog, android.view.View view) throws java.lang.Throwable {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        java.lang.String string = kotlin.text.StringsKt.trim((java.lang.CharSequence) editText.getText().toString()).toString();
        java.lang.String string2 = kotlin.text.StringsKt.trim((java.lang.CharSequence) editText2.getText().toString()).toString();
        if (string.length() == 0) {
            android.widget.Toast.makeText(this$0, "Harap masukkan No Handphone!", 0).show();
            return;
        }
        if (string2.length() == 0) {
            android.widget.Toast.makeText(this$0, "Harap masukkan Kode Lisensi!", 0).show();
            return;
        }
        button.setEnabled(false);
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
        android.widget.Toast.makeText(phoneMainActivity, "Menghubungi server aktivasi...", 0).show();
        com.wali.carlink.license.LicenseManager.INSTANCE.activateLicense(phoneMainActivity, string, string2, new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showActivateDialog$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.lang.String str) {
                invoke(bool.booleanValue(), str);
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(boolean z, java.lang.String message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                button.setEnabled(true);
                if (z) {
                    android.widget.Toast.makeText(this$0, message, 1).show();
                    dialog.dismiss();
                    this$0.activateDialog = null;
                    this$0.updateLicenseUi();
                    this$0.notifyLicenseUpdated();
                    try {
                        this$0.showLicenseStatusDialog();
                    } catch (java.lang.Throwable ignored) {}
                    return;
                }
                android.widget.Toast.makeText(this$0, message, 1).show();
            }
        });
    }

    private final void showAdminLoginPrompt() {
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        final android.widget.EditText editText = new android.widget.EditText(phoneMainActivity);
        editText.setHint("Masukkan PIN / Password Rahasia Admin");
        editText.setPadding(40, 30, 40, 30);
        editText.setTextColor(-1);
        editText.setHintTextColor(-7829368);
        editText.setInputType(129);
        new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity).setTitle("👑 Verifikasi Akses Admin").setMessage("Masukkan PIN / Password Rahasia Admin untuk membuka panel kelola lisensi:").setView(editText).setPositiveButton("Buka Panel", new android.content.DialogInterface.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminLoginPrompt$lambda$19(editText, this, dialogInterface, i);
            }
        }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
    
        if (r0.equals("J5-GHANY-MASTER") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        if (r0.equals(com.wali.carlink.license.LicenseManager.ADMIN_SECRET) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x002a, code lost:
    
        if (r0.equals("202688") != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        if (r0.equals("030288") == false) goto L18;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void showAdminLoginPrompt$lambda$19(android.widget.EditText input, com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.content.DialogInterface dialogInterface, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "$input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        java.lang.String string = kotlin.text.StringsKt.trim((java.lang.CharSequence) input.getText().toString()).toString();
        switch (string.hashCode()) {
            case -887175079:
                break;
            case -799577466:
                break;
            case 1422778629:
                break;
            case 1477329794:
                break;
            default:
                android.widget.Toast.makeText(this$0, "PIN / Password Admin Salah! Akses ditolak.", 1).show();
                return;
        }
        android.widget.Toast.makeText(this$0, "Akses Admin Terverifikasi!", 0).show();
        this$0.showAdminPanelDialog();
    }

    private final void showAdminPanelDialog() {
        if (this.adminPanelDialog != null && this.adminPanelDialog.isShowing()) {
            try {
                this.adminPanelDialog.dismiss();
            } catch (java.lang.Throwable ignored) {}
        }
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        android.view.View viewInflate = android.view.LayoutInflater.from(phoneMainActivity).inflate(com.wali.carlink.R.layout.dialog_admin_panel, (android.view.ViewGroup) null);
        android.widget.ImageButton imageButton = (android.widget.ImageButton) viewInflate.findViewById(com.wali.carlink.R.id.btn_admin_close);
        android.widget.Button button = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_admin_add_user);
        android.widget.Button button2 = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_admin_refresh);
        android.widget.Button button3 = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_admin_trial_config);
        android.widget.Button button4 = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_admin_reset_trial);
        final android.widget.ProgressBar progressBar = (android.widget.ProgressBar) viewInflate.findViewById(com.wali.carlink.R.id.pb_admin_loading);
        android.widget.ListView listView = (android.widget.ListView) viewInflate.findViewById(com.wali.carlink.R.id.lv_admin_licenses);
        final android.widget.TextView textView = (android.widget.TextView) viewInflate.findViewById(com.wali.carlink.R.id.tv_admin_empty);
        final androidx.appcompat.app.AlertDialog alertDialogCreate = new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity, android.R.style.Theme.Black.NoTitleBar.Fullscreen).setView(viewInflate).create();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        this.adminPanelDialog = alertDialogCreate;
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.setCanceledOnTouchOutside(true);
        final java.util.ArrayList arrayList = new java.util.ArrayList();
        final com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 phoneMainActivity$showAdminPanelDialog$adapter$1 = new com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1(arrayList, this, progressBar, textView);
        listView.setAdapter((android.widget.ListAdapter) phoneMainActivity$showAdminPanelDialog$adapter$1);
        imageButton.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$20(alertDialogCreate, view);
            }
        });
        button2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$21(this.f$0, progressBar, textView, arrayList, phoneMainActivity$showAdminPanelDialog$adapter$1, view);
            }
        });
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$22(this.f$0, progressBar, textView, arrayList, phoneMainActivity$showAdminPanelDialog$adapter$1, view);
            }
        });
        button3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$26(this.f$0, view);
            }
        });
        button4.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) throws java.lang.Throwable {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$31(this.f$0, view);
            }
        });
        showAdminPanelDialog$refreshList(this, progressBar, textView, arrayList, phoneMainActivity$showAdminPanelDialog$adapter$1);
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$refreshList(com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity, android.widget.ProgressBar progressBar, android.widget.TextView textView, java.util.List<com.wali.carlink.license.CarlinkLicenseItem> list, com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 phoneMainActivity$showAdminPanelDialog$adapter$1) {
        kotlin.jvm.internal.Intrinsics.checkNotNull(progressBar);
        kotlin.jvm.internal.Intrinsics.checkNotNull(textView);
        phoneMainActivity.loadAdminData(progressBar, textView, list, phoneMainActivity$showAdminPanelDialog$adapter$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$20(androidx.appcompat.app.AlertDialog dialog, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$21(com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.widget.ProgressBar progressBar, android.widget.TextView textView, java.util.List licenseItems, com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 adapter, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(licenseItems, "$licenseItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(adapter, "$adapter");
        showAdminPanelDialog$refreshList(this$0, progressBar, textView, licenseItems, adapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$22(final com.wali.carlink.ui.phone.PhoneMainActivity this$0, final android.widget.ProgressBar progressBar, final android.widget.TextView textView, final java.util.List licenseItems, final com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 adapter, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(licenseItems, "$licenseItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(adapter, "$adapter");
        this$0.showAddUserDialog(new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                invoke2();
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$refreshList(this.this$0, progressBar, textView, licenseItems, adapter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$26(final com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        final int[] iArr = {30, 60, 120, 360, 1440, -1};
        new androidx.appcompat.app.AlertDialog.Builder(this$0).setTitle("⏱️ Atur Durasi Waktu Uji Coba").setItems(new java.lang.String[]{"30 Menit", "1 Jam (Default)", "2 Jam", "6 Jam", "24 Jam (1 Hari)", "Kustom Menit..."}, new android.content.DialogInterface.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$26$lambda$25(iArr, this$0, dialogInterface, i);
            }
        }).setNegativeButton("Tutup", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$26$lambda$25(int[] minutesValues, final com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(minutesValues, "$minutesValues");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i2 = minutesValues[i];
        if (i2 > 0) {
            com.wali.carlink.license.LicenseManager.INSTANCE.setTrialDuration(this$0, i2, new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$4$1$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.lang.String str) {
                    invoke(bool.booleanValue(), str);
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(boolean z, java.lang.String msg) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
                    android.widget.Toast.makeText(this.this$0, msg, 0).show();
                }
            });
            return;
        }
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
        final android.widget.EditText editText = new android.widget.EditText(phoneMainActivity);
        editText.setInputType(2);
        editText.setHint("Contoh: 45 (dalam menit)");
        new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity).setTitle("Masukkan Durasi (Menit)").setView(editText).setPositiveButton("Simpan", new android.content.DialogInterface.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda24
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface2, int i3) throws org.json.JSONException {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$26$lambda$25$lambda$24(editText, this$0, dialogInterface2, i3);
            }
        }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$26$lambda$25$lambda$24(android.widget.EditText input, final com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "$input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        java.lang.Integer intOrNull = kotlin.text.StringsKt.toIntOrNull(kotlin.text.StringsKt.trim((java.lang.CharSequence) input.getText().toString()).toString());
        com.wali.carlink.license.LicenseManager.INSTANCE.setTrialDuration(this$0, intOrNull != null ? intOrNull.intValue() : 60, new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$4$1$2$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.lang.String str) {
                invoke(bool.booleanValue(), str);
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(boolean z, java.lang.String msg) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
                android.widget.Toast.makeText(this.this$0, msg, 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$31(final com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.view.View view) throws java.lang.Throwable {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
        final java.lang.String deviceId = com.wali.carlink.license.LicenseManager.INSTANCE.getDeviceId(phoneMainActivity);
        new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity).setTitle("🔄 Kelola & Reset Waktu Uji Coba").setItems(new java.lang.String[]{"📱 Reset Trial HP Ini (" + kotlin.text.StringsKt.take(deviceId, 8) + "...)", "✏️ Input ID Mesin Pengguna Lain (Manual)", "📋 Pilih dari Daftar HP Pengguna Trial", "⚠️ Reset SEMUA Pengguna Trial (Massal)"}, new android.content.DialogInterface.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda18
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$31$lambda$30(this.f$0, deviceId, dialogInterface, i);
            }
        }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$31$lambda$30$lambda$28(android.widget.EditText input, final com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "$input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        java.lang.String string = kotlin.text.StringsKt.trim((java.lang.CharSequence) input.getText().toString()).toString();
        if (string.length() > 0) {
            com.wali.carlink.license.LicenseManager.INSTANCE.resetServerTrial(this$0, string, false, new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$5$1$2$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.lang.String str) {
                    invoke(bool.booleanValue(), str);
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(boolean z, java.lang.String msg) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
                    android.widget.Toast.makeText(this.this$0, msg, 1).show();
                    this.this$0.updateLicenseUi();
                    this.this$0.notifyLicenseUpdated();
                }
            });
        } else {
            android.widget.Toast.makeText(this$0, "ID perangkat tidak boleh kosong.", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$31$lambda$30(final com.wali.carlink.ui.phone.PhoneMainActivity this$0, java.lang.String deviceId, android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "$deviceId");
        if (i == 0) {
            com.wali.carlink.license.LicenseManager.INSTANCE.resetServerTrial(this$0, deviceId, false, new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$5$1$1
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.lang.String str) {
                    invoke(bool.booleanValue(), str);
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(boolean z, java.lang.String msg) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
                    android.widget.Toast.makeText(this.this$0, msg, 0).show();
                    this.this$0.updateLicenseUi();
                    this.this$0.notifyLicenseUpdated();
                }
            });
            return;
        }
        if (i == 1) {
            com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
            final android.widget.EditText editText = new android.widget.EditText(phoneMainActivity);
            editText.setHint("Contoh: 4d88e0ab421...");
            editText.setSingleLine();
            new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity).setTitle("✏️ Input ID Mesin Pengguna").setMessage("Masukkan ID Mesin / Perangkat pengguna yang ingin Anda berikan reset waktu uji coba:").setView(editText).setPositiveButton("Reset Trial", new android.content.DialogInterface.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface dialogInterface2, int i2) throws org.json.JSONException {
                    com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$31$lambda$30$lambda$28(editText, this$0, dialogInterface2, i2);
                }
            }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
            return;
        }
        if (i == 2) {
            android.widget.Toast.makeText(this$0, "Memuat daftar perangkat trial dari server...", 0).show();
            com.wali.carlink.license.LicenseManager.INSTANCE.adminGetTrialList(new com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$5$1$3(this$0));
        } else {
            if (i != 3) {
                return;
            }
            new androidx.appcompat.app.AlertDialog.Builder(this$0).setTitle("⚠️ Konfirmasi Reset SEMUA Perangkat").setMessage("Apakah Anda yakin ingin mereset riwayat uji coba SEMUA pengguna di server? Semua pengguna yang masa uji cobanya habis akan mendapatkan masa uji coba baru.").setPositiveButton("Ya, Reset Semua", new android.content.DialogInterface.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface dialogInterface2, int i2) throws org.json.JSONException {
                    com.wali.carlink.ui.phone.PhoneMainActivity.showAdminPanelDialog$lambda$31$lambda$30$lambda$29(this.f$0, dialogInterface2, i2);
                }
            }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAdminPanelDialog$lambda$31$lambda$30$lambda$29(final com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.wali.carlink.license.LicenseManager.INSTANCE.resetServerTrial(this$0, null, true, new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$5$1$4$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.lang.String str) {
                invoke(bool.booleanValue(), str);
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(boolean z, java.lang.String msg) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
                android.widget.Toast.makeText(this.this$0, msg, 0).show();
                this.this$0.updateLicenseUi();
                this.this$0.notifyLicenseUpdated();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAdminData(final android.widget.ProgressBar pbLoading, final android.widget.TextView tvEmpty, final java.util.List<com.wali.carlink.license.CarlinkLicenseItem> licenseItems, final android.widget.BaseAdapter adapter) {
        pbLoading.setVisibility(0);
        tvEmpty.setVisibility(8);
        com.wali.carlink.license.LicenseManager.INSTANCE.adminGetLicenses(new kotlin.jvm.functions.Function3<java.lang.Boolean, java.util.List<? extends com.wali.carlink.license.CarlinkLicenseItem>, java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity.loadAdminData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.util.List<? extends com.wali.carlink.license.CarlinkLicenseItem> list, java.lang.String str) {
                invoke(bool.booleanValue(), (java.util.List<com.wali.carlink.license.CarlinkLicenseItem>) list, str);
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(boolean z, java.util.List<com.wali.carlink.license.CarlinkLicenseItem> list, java.lang.String str) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "list");
                pbLoading.setVisibility(8);
                if (z) {
                    licenseItems.clear();
                    licenseItems.addAll(list);
                    adapter.notifyDataSetChanged();
                    if (licenseItems.isEmpty()) {
                        tvEmpty.setVisibility(0);
                        tvEmpty.setText("Belum ada lisensi terdaftar di server.");
                        return;
                    } else {
                        tvEmpty.setVisibility(8);
                        return;
                    }
                }
                tvEmpty.setVisibility(0);
                tvEmpty.setText("Gagal memuat data: " + (str == null ? "Koneksi terputus" : str));
                com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
                if (str == null) {
                    str = "Gagal memuat data admin.";
                }
                android.widget.Toast.makeText(phoneMainActivity, str, 0).show();
            }
        });
    }

    private final void showAddUserDialog(final kotlin.jvm.functions.Function0<kotlin.Unit> onAdded) {
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        android.view.View viewInflate = android.view.LayoutInflater.from(phoneMainActivity).inflate(com.wali.carlink.R.layout.dialog_add_user, (android.view.ViewGroup) null);
        final android.widget.EditText editText = (android.widget.EditText) viewInflate.findViewById(com.wali.carlink.R.id.et_add_user_name);
        final android.widget.EditText editText2 = (android.widget.EditText) viewInflate.findViewById(com.wali.carlink.R.id.et_add_user_phone);
        final android.widget.RadioButton radioButton = (android.widget.RadioButton) viewInflate.findViewById(com.wali.carlink.R.id.rb_duration_lifetime);
        android.widget.Button button = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_add_user_cancel);
        final android.widget.Button button2 = (android.widget.Button) viewInflate.findViewById(com.wali.carlink.R.id.btn_add_user_submit);
        final androidx.appcompat.app.AlertDialog alertDialogCreate = new androidx.appcompat.app.AlertDialog.Builder(phoneMainActivity).setView(viewInflate).create();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        android.view.Window window = alertDialogCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAddUserDialog$lambda$32(alertDialogCreate, view);
            }
        });
        button2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) throws org.json.JSONException {
                com.wali.carlink.ui.phone.PhoneMainActivity.showAddUserDialog$lambda$33(editText, editText2, radioButton, this, button2, alertDialogCreate, onAdded, view);
            }
        });
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAddUserDialog$lambda$32(androidx.appcompat.app.AlertDialog dialog, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showAddUserDialog$lambda$33(android.widget.EditText editText, android.widget.EditText editText2, android.widget.RadioButton radioButton, final com.wali.carlink.ui.phone.PhoneMainActivity this$0, final android.widget.Button button, final androidx.appcompat.app.AlertDialog dialog, final kotlin.jvm.functions.Function0 onAdded, android.view.View view) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dialog, "$dialog");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onAdded, "$onAdded");
        final java.lang.String string = kotlin.text.StringsKt.trim((java.lang.CharSequence) editText.getText().toString()).toString();
        final java.lang.String string2 = kotlin.text.StringsKt.trim((java.lang.CharSequence) editText2.getText().toString()).toString();
        final java.lang.String str = (radioButton == null || !radioButton.isChecked()) ? "1_YEAR" : "LIFETIME";
        if (string.length() == 0 || string2.length() == 0) {
            android.widget.Toast.makeText(this$0, "Nama dan No HP wajib diisi!", 0).show();
            return;
        }
        button.setEnabled(false);
        android.widget.Toast.makeText(this$0, "Membuat lisensi di server...", 0).show();
        com.wali.carlink.license.LicenseManager.INSTANCE.adminAddLicense(string, string2, str, new kotlin.jvm.functions.Function3<java.lang.Boolean, java.lang.String, java.lang.String, kotlin.Unit>() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$showAddUserDialog$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.lang.String str2, java.lang.String str3) {
                invoke(bool.booleanValue(), str2, str3);
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(boolean z, java.lang.String str2, java.lang.String message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                button.setEnabled(true);
                if (z && str2 != null) {
                    dialog.dismiss();
                    onAdded.invoke();
                    this$0.showNewLicenseSuccessDialog(string, string2, str2, str);
                    return;
                }
                android.widget.Toast.makeText(this$0, message, 1).show();
            }
        });
    }

    static /* synthetic */ void showNewLicenseSuccessDialog$default(com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            str4 = "1_YEAR";
        }
        phoneMainActivity.showNewLicenseSuccessDialog(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNewLicenseSuccessDialog(final java.lang.String name, final java.lang.String phone, final java.lang.String key, java.lang.String durationType) {
        final java.lang.String str = kotlin.jvm.internal.Intrinsics.areEqual(durationType, "LIFETIME") ? "Seumur Hidup (Lifetime)" : "1 Tahun";
        new androidx.appcompat.app.AlertDialog.Builder(this).setTitle("🎉 Lisensi Berhasil Dibuat!").setMessage("Nama: " + name + "\nNo HP: " + phone + "\nMasa Aktif: " + str + "\nKode Lisensi: " + key + "\n\nLisensi siap diaktifkan oleh pengguna pada smartphone miliknya.").setPositiveButton("📋 Salin Kode", new android.content.DialogInterface.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda19
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showNewLicenseSuccessDialog$lambda$34(this.f$0, key, dialogInterface, i);
            }
        }).setNeutralButton("📲 Kirim WA", new android.content.DialogInterface.OnClickListener() { // from class: com.wali.carlink.ui.phone.PhoneMainActivity$$ExternalSyntheticLambda20
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.wali.carlink.ui.phone.PhoneMainActivity.showNewLicenseSuccessDialog$lambda$36(phone, name, key, str, this, dialogInterface, i);
            }
        }).setNegativeButton("Tutup", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNewLicenseSuccessDialog$lambda$34(com.wali.carlink.ui.phone.PhoneMainActivity this$0, java.lang.String key, android.content.DialogInterface dialogInterface, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "$key");
        java.lang.Object systemService = this$0.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((android.content.ClipboardManager) systemService).setPrimaryClip(android.content.ClipData.newPlainText("Kode Lisensi Carlink", key));
        android.widget.Toast.makeText(this$0, "Kode lisensi disalin: " + key, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNewLicenseSuccessDialog$lambda$36(java.lang.String phone, java.lang.String name, java.lang.String key, java.lang.String durationLabel, com.wali.carlink.ui.phone.PhoneMainActivity this$0, android.content.DialogInterface dialogInterface, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phone, "$phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "$name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "$key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(durationLabel, "$durationLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            java.lang.String strReplace = new kotlin.text.Regex("[^0-9]").replace(phone, "");
            if (kotlin.text.StringsKt.startsWith$default(strReplace, "0", false, 2, (java.lang.Object) null)) {
                java.lang.String strSubstring = strReplace.substring(1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                strReplace = "62" + strSubstring;
            }
            this$0.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse("https://api.whatsapp.com/send?phone=" + strReplace + "&text=" + java.net.URLEncoder.encode("Halo " + name + ", ini kode lisensi resmi J5Evo Carlink Anda:\n\n*Kode Lisensi: " + key + "*\n*No HP: " + phone + "*\n*Masa Aktif: " + durationLabel + "*\n\nSilakan buka aplikasi J5Evo Carlink di HP dan pilih 'Aktivasi Lisensi'. Nikmati fitur dashboard di Jaecoo J5 EV Anda!", "UTF-8"))));
        } catch (java.lang.Exception e) {
            android.widget.Toast.makeText(this$0, "Gagal membuka WhatsApp: " + e.getMessage(), 0).show();
        }
    }

    private final void checkAndRequestAllPermissions() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        com.wali.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this;
        if (androidx.core.content.ContextCompat.checkSelfPermission(phoneMainActivity, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        if (androidx.core.content.ContextCompat.checkSelfPermission(phoneMainActivity, "android.permission.RECORD_AUDIO") != 0) {
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            if (androidx.core.content.ContextCompat.checkSelfPermission(phoneMainActivity, "android.permission.READ_MEDIA_AUDIO") != 0) {
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
            }
            if (androidx.core.content.ContextCompat.checkSelfPermission(phoneMainActivity, "android.permission.READ_MEDIA_VIDEO") != 0) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
        } else if (androidx.core.content.ContextCompat.checkSelfPermission(phoneMainActivity, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            androidx.core.app.ActivityCompat.requestPermissions(this, (java.lang.String[]) arrayList2.toArray(new java.lang.String[0]), 1001);
        }
    }

    @Override
    public void onBackPressed() {
        if (this.activateDialog != null && this.activateDialog.isShowing()) {
            try {
                this.activateDialog.cancel();
            } catch (java.lang.Throwable ignored) {}
            return;
        }
        if (this.licenseStatusDialog != null && this.licenseStatusDialog.isShowing()) {
            try {
                this.licenseStatusDialog.dismiss();
            } catch (java.lang.Throwable ignored) {}
            this.licenseStatusDialog = null;
            return;
        }
        if (this.adminPanelDialog != null && this.adminPanelDialog.isShowing()) {
            try {
                this.adminPanelDialog.dismiss();
            } catch (java.lang.Throwable ignored) {}
            this.adminPanelDialog = null;
            return;
        }
        super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        try {
            if (this.activateDialog != null && this.activateDialog.isShowing()) {
                this.activateDialog.dismiss();
            }
        } catch (java.lang.Throwable ignored) {}
        this.activateDialog = null;
        try {
            if (this.licenseStatusDialog != null && this.licenseStatusDialog.isShowing()) {
                this.licenseStatusDialog.dismiss();
            }
        } catch (java.lang.Throwable ignored) {}
        this.licenseStatusDialog = null;
        try {
            if (this.adminPanelDialog != null && this.adminPanelDialog.isShowing()) {
                this.adminPanelDialog.dismiss();
            }
        } catch (java.lang.Throwable ignored) {}
        this.adminPanelDialog = null;
        super.onDestroy();
    }
}
