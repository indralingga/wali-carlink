package com.j5evo.carlink.ui.phone;

/* JADX INFO: compiled from: PhoneMainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J$\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000e"}, d2 = {"com/j5evo/carlink/ui/phone/PhoneMainActivity$showAdminPanelDialog$adapter$1", "Landroid/widget/BaseAdapter;", "getCount", "", "getItem", "", "position", "getItemId", "", "getView", "Landroid/view/View;", "convertView", "parent", "Landroid/view/ViewGroup;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PhoneMainActivity$showAdminPanelDialog$adapter$1 extends android.widget.BaseAdapter {
    final /* synthetic */ java.util.List<com.j5evo.carlink.license.CarlinkLicenseItem> $licenseItems;
    final /* synthetic */ android.widget.ProgressBar $pbLoading;
    final /* synthetic */ android.widget.TextView $tvEmpty;
    final /* synthetic */ com.j5evo.carlink.ui.phone.PhoneMainActivity this$0;

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    PhoneMainActivity$showAdminPanelDialog$adapter$1(java.util.List<com.j5evo.carlink.license.CarlinkLicenseItem> list, com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity, android.widget.ProgressBar progressBar, android.widget.TextView textView) {
        this.$licenseItems = list;
        this.this$0 = phoneMainActivity;
        this.$pbLoading = progressBar;
        this.$tvEmpty = textView;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.$licenseItems.size();
    }

    @Override // android.widget.Adapter
    public java.lang.Object getItem(int position) {
        return this.$licenseItems.get(position);
    }

    @Override // android.widget.Adapter
    public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
        android.view.View viewInflate;
        java.lang.String str;
        if (convertView == null) {
            viewInflate = android.view.LayoutInflater.from(parent != null ? parent.getContext() : null).inflate(com.j5evo.carlink.R.layout.item_admin_license, parent, false);
        } else {
            viewInflate = convertView;
        }
        final com.j5evo.carlink.license.CarlinkLicenseItem carlinkLicenseItem = this.$licenseItems.get(position);
        android.widget.TextView textView = (android.widget.TextView) viewInflate.findViewById(com.j5evo.carlink.R.id.tv_item_name);
        android.widget.TextView textView2 = (android.widget.TextView) viewInflate.findViewById(com.j5evo.carlink.R.id.tv_item_phone);
        android.widget.TextView textView3 = (android.widget.TextView) viewInflate.findViewById(com.j5evo.carlink.R.id.tv_item_duration);
        android.widget.TextView textView4 = (android.widget.TextView) viewInflate.findViewById(com.j5evo.carlink.R.id.tv_item_license_key);
        android.widget.TextView textView5 = (android.widget.TextView) viewInflate.findViewById(com.j5evo.carlink.R.id.tv_item_device_status);
        android.widget.TextView textView6 = (android.widget.TextView) viewInflate.findViewById(com.j5evo.carlink.R.id.tv_item_device_id);
        android.widget.Button button = (android.widget.Button) viewInflate.findViewById(com.j5evo.carlink.R.id.btn_item_copy_key);
        android.widget.Button button2 = (android.widget.Button) viewInflate.findViewById(com.j5evo.carlink.R.id.btn_item_reset_device);
        android.widget.Button button3 = (android.widget.Button) viewInflate.findViewById(com.j5evo.carlink.R.id.btn_item_delete);
        textView.setText(carlinkLicenseItem.getName());
        textView2.setText("No HP: " + carlinkLicenseItem.getPhone());
        textView4.setText(carlinkLicenseItem.getLicenseKey());
        if (kotlin.jvm.internal.Intrinsics.areEqual(carlinkLicenseItem.getDurationType(), "1_YEAR")) {
            java.lang.String expiresAt = carlinkLicenseItem.getExpiresAt();
            if (expiresAt == null || expiresAt.length() == 0) {
                str = "1 Tahun (Saat aktivasi)";
            } else {
                str = "s.d. " + com.j5evo.carlink.license.LicenseManager.INSTANCE.formatExpiryDate(carlinkLicenseItem.getExpiresAt());
            }
            textView3.setText("⏳ " + str + " (Ubah)");
            textView3.setTextColor(android.graphics.Color.parseColor("#00E5FF"));
        } else {
            textView3.setText("♾️ Seumur Hidup (Ubah)");
            textView3.setTextColor(android.graphics.Color.parseColor("#00E676"));
        }
        final com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this.this$0;
        final android.widget.ProgressBar progressBar = this.$pbLoading;
        final android.widget.TextView textView7 = this.$tvEmpty;
        final java.util.List<com.j5evo.carlink.license.CarlinkLicenseItem> list = this.$licenseItems;
        android.view.View view = viewInflate;
        textView3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1.getView$lambda$1(carlinkLicenseItem, phoneMainActivity, progressBar, textView7, list, this, view2);
            }
        });
        java.lang.String deviceId = carlinkLicenseItem.getDeviceId();
        if (deviceId == null || deviceId.length() == 0) {
            textView5.setText("BELUM TERIKAT (SIAP PAKAI)");
            textView5.setBackgroundResource(com.j5evo.carlink.R.drawable.bg_license_badge_trial);
            textView5.setTextColor(android.graphics.Color.parseColor("#FFD600"));
            textView6.setText("ID Mesin: Belum diaktifkan di HP pengguna");
            button2.setVisibility(8);
        } else {
            textView5.setText("TERIKAT MESIN");
            textView5.setBackgroundResource(com.j5evo.carlink.R.drawable.bg_license_badge_active);
            textView5.setTextColor(android.graphics.Color.parseColor("#00E676"));
            textView6.setText("ID Mesin: " + carlinkLicenseItem.getDeviceId());
            button2.setVisibility(0);
        }
        final com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity2 = this.this$0;
        button.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1.getView$lambda$2(phoneMainActivity2, carlinkLicenseItem, view2);
            }
        });
        final com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity3 = this.this$0;
        final android.widget.ProgressBar progressBar2 = this.$pbLoading;
        final android.widget.TextView textView8 = this.$tvEmpty;
        final java.util.List<com.j5evo.carlink.license.CarlinkLicenseItem> list2 = this.$licenseItems;
        button2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1.getView$lambda$4(phoneMainActivity3, carlinkLicenseItem, progressBar2, textView8, list2, this, view2);
            }
        });
        final com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity4 = this.this$0;
        final android.widget.ProgressBar progressBar3 = this.$pbLoading;
        final android.widget.TextView textView9 = this.$tvEmpty;
        final java.util.List<com.j5evo.carlink.license.CarlinkLicenseItem> list3 = this.$licenseItems;
        button3.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1.getView$lambda$6(phoneMainActivity4, carlinkLicenseItem, progressBar3, textView9, list3, this, view2);
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNull(view);
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$1(final com.j5evo.carlink.license.CarlinkLicenseItem item, final com.j5evo.carlink.ui.phone.PhoneMainActivity this$0, final android.widget.ProgressBar progressBar, final android.widget.TextView textView, final java.util.List licenseItems, final com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 this$1, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(licenseItems, "$licenseItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$1, "this$1");
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(item.getDurationType(), "1_YEAR");
        final java.lang.String str = zAreEqual ? "LIFETIME" : "1_YEAR";
        new androidx.appcompat.app.AlertDialog.Builder(this$0).setTitle("Ubah Durasi Lisensi").setMessage("Ubah durasi lisensi untuk '" + item.getName() + "' menjadi '" + (zAreEqual ? "Seumur Hidup (Lifetime)" : "1 Tahun (365 Hari)") + "'?").setPositiveButton("Ya, Ubah", new android.content.DialogInterface.OnClickListener() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
                com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1.getView$lambda$1$lambda$0(progressBar, item, str, this$0, textView, licenseItems, this$1, dialogInterface, i);
            }
        }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$1$lambda$0(final android.widget.ProgressBar progressBar, com.j5evo.carlink.license.CarlinkLicenseItem item, java.lang.String targetType, final com.j5evo.carlink.ui.phone.PhoneMainActivity this$0, final android.widget.TextView textView, final java.util.List licenseItems, final com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 this$1, android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(targetType, "$targetType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(licenseItems, "$licenseItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$1, "this$1");
        progressBar.setVisibility(0);
        com.j5evo.carlink.license.LicenseManager.INSTANCE.adminUpdateDuration(item.getId(), targetType, new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$getView$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                progressBar.setVisibility(8);
                android.widget.Toast.makeText(this$0, msg, 0).show();
                if (z) {
                    com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
                    android.widget.ProgressBar pbLoading = progressBar;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(pbLoading, "$pbLoading");
                    android.widget.TextView tvEmpty = textView;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(tvEmpty, "$tvEmpty");
                    phoneMainActivity.loadAdminData(pbLoading, tvEmpty, licenseItems, this$1);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$2(com.j5evo.carlink.ui.phone.PhoneMainActivity this$0, com.j5evo.carlink.license.CarlinkLicenseItem item, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        java.lang.Object systemService = this$0.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((android.content.ClipboardManager) systemService).setPrimaryClip(android.content.ClipData.newPlainText("Carlink License Key", item.getLicenseKey()));
        android.widget.Toast.makeText(this$0, "Kode disalin: " + item.getLicenseKey(), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$4(final com.j5evo.carlink.ui.phone.PhoneMainActivity this$0, final com.j5evo.carlink.license.CarlinkLicenseItem item, final android.widget.ProgressBar progressBar, final android.widget.TextView textView, final java.util.List licenseItems, final com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 this$1, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(licenseItems, "$licenseItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$1, "this$1");
        new androidx.appcompat.app.AlertDialog.Builder(this$0).setTitle("Reset ID Mesin?").setMessage("Apakah pengguna '" + item.getName() + "' ingin mengganti smartphone? ID mesin akan dikosongkan agar lisensi dapat dipakai di smartphone baru.").setPositiveButton("Reset", new android.content.DialogInterface.OnClickListener() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
                com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1.getView$lambda$4$lambda$3(item, this$0, progressBar, textView, licenseItems, this$1, dialogInterface, i);
            }
        }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$4$lambda$3(com.j5evo.carlink.license.CarlinkLicenseItem item, final com.j5evo.carlink.ui.phone.PhoneMainActivity this$0, final android.widget.ProgressBar progressBar, final android.widget.TextView textView, final java.util.List licenseItems, final com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 this$1, android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(licenseItems, "$licenseItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$1, "this$1");
        com.j5evo.carlink.license.LicenseManager.INSTANCE.adminResetDevice(item.getId(), new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$getView$3$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                android.widget.Toast.makeText(this$0, msg, 0).show();
                if (z) {
                    com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
                    android.widget.ProgressBar pbLoading = progressBar;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(pbLoading, "$pbLoading");
                    android.widget.TextView tvEmpty = textView;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(tvEmpty, "$tvEmpty");
                    phoneMainActivity.loadAdminData(pbLoading, tvEmpty, licenseItems, this$1);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$6(final com.j5evo.carlink.ui.phone.PhoneMainActivity this$0, final com.j5evo.carlink.license.CarlinkLicenseItem item, final android.widget.ProgressBar progressBar, final android.widget.TextView textView, final java.util.List licenseItems, final com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 this$1, android.view.View view) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(licenseItems, "$licenseItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$1, "this$1");
        new androidx.appcompat.app.AlertDialog.Builder(this$0).setTitle("Hapus Lisensi?").setMessage("Apakah Anda yakin ingin menghapus lisensi '" + item.getName() + "' (" + item.getLicenseKey() + ")? Pengguna ini tidak akan bisa mengakses Carlink lagi.").setPositiveButton("Hapus", new android.content.DialogInterface.OnClickListener() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
                com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1.getView$lambda$6$lambda$5(item, this$0, progressBar, textView, licenseItems, this$1, dialogInterface, i);
            }
        }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$6$lambda$5(com.j5evo.carlink.license.CarlinkLicenseItem item, final com.j5evo.carlink.ui.phone.PhoneMainActivity this$0, final android.widget.ProgressBar progressBar, final android.widget.TextView textView, final java.util.List licenseItems, final com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1 this$1, android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(item, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(licenseItems, "$licenseItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$1, "this$1");
        com.j5evo.carlink.license.LicenseManager.INSTANCE.adminDeleteLicense(item.getId(), new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$adapter$1$getView$4$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                android.widget.Toast.makeText(this$0, msg, 0).show();
                if (z) {
                    com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this$0;
                    android.widget.ProgressBar pbLoading = progressBar;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(pbLoading, "$pbLoading");
                    android.widget.TextView tvEmpty = textView;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(tvEmpty, "$tvEmpty");
                    phoneMainActivity.loadAdminData(pbLoading, tvEmpty, licenseItems, this$1);
                }
            }
        });
    }
}
