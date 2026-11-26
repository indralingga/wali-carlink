package com.j5evo.carlink.ui.phone;

/* JADX INFO: compiled from: PhoneMainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "success", "", "list", "", "Lcom/j5evo/carlink/license/CarlinkTrialItem;", androidx.core.app.NotificationCompat.CATEGORY_ERROR, "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class PhoneMainActivity$showAdminPanelDialog$5$1$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3<java.lang.Boolean, java.util.List<? extends com.j5evo.carlink.license.CarlinkTrialItem>, java.lang.String, kotlin.Unit> {
    final /* synthetic */ com.j5evo.carlink.ui.phone.PhoneMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PhoneMainActivity$showAdminPanelDialog$5$1$3(com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity) {
        super(3);
        this.this$0 = phoneMainActivity;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, java.util.List<? extends com.j5evo.carlink.license.CarlinkTrialItem> list, java.lang.String str) {
        invoke(bool.booleanValue(), (java.util.List<com.j5evo.carlink.license.CarlinkTrialItem>) list, str);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(boolean z, final java.util.List<com.j5evo.carlink.license.CarlinkTrialItem> list, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "list");
        if (!z || list.isEmpty()) {
            if (z) {
                str = "Belum ada riwayat perangkat trial di server.";
            } else if (str == null) {
                str = "Gagal memuat list.";
            }
            android.widget.Toast.makeText(this.this$0, str, 1).show();
            return;
        }
        java.util.List<com.j5evo.carlink.license.CarlinkTrialItem> list2 = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (com.j5evo.carlink.license.CarlinkTrialItem carlinkTrialItem : list2) {
            java.lang.String str2 = carlinkTrialItem.isExpired() ? "HABIS" : "Sisa " + (carlinkTrialItem.getRemainingSeconds() / 60) + "m";
            arrayList.add((carlinkTrialItem.getName().length() > 0 ? carlinkTrialItem.getName() + " - " : "") + kotlin.text.StringsKt.take(carlinkTrialItem.getDeviceId(), 12) + "... [" + str2 + "]");
        }
        java.lang.String[] strArr = (java.lang.String[]) arrayList.toArray(new java.lang.String[0]);
        final com.j5evo.carlink.ui.phone.PhoneMainActivity phoneMainActivity = this.this$0;
        new androidx.appcompat.app.AlertDialog.Builder(this.this$0).setTitle("📋 Pilih Perangkat untuk di-Reset").setItems(strArr, new android.content.DialogInterface.OnClickListener() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$5$1$3$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$5$1$3.invoke$lambda$2(list, phoneMainActivity, dialogInterface, i);
            }
        }).setNegativeButton("Tutup", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(java.util.List list, final com.j5evo.carlink.ui.phone.PhoneMainActivity this$0, android.content.DialogInterface dialogInterface, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "$list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        final com.j5evo.carlink.license.CarlinkTrialItem carlinkTrialItem = (com.j5evo.carlink.license.CarlinkTrialItem) list.get(i);
        new androidx.appcompat.app.AlertDialog.Builder(this$0).setTitle("Konfirmasi Reset").setMessage("Reset masa uji coba perangkat:\n\nID: " + carlinkTrialItem.getDeviceId() + "\n\nPengguna ini akan mendapatkan waktu uji coba baru.").setPositiveButton("Reset", new android.content.DialogInterface.OnClickListener() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$5$1$3$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(android.content.DialogInterface dialogInterface2, int i2) throws org.json.JSONException {
                com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$5$1$3.invoke$lambda$2$lambda$1(this$0, carlinkTrialItem, dialogInterface2, i2);
            }
        }).setNegativeButton("Batal", (android.content.DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$1(final com.j5evo.carlink.ui.phone.PhoneMainActivity this$0, com.j5evo.carlink.license.CarlinkTrialItem selectedTrial, android.content.DialogInterface dialogInterface, int i) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(selectedTrial, "$selectedTrial");
        com.j5evo.carlink.license.LicenseManager.INSTANCE.resetServerTrial(this$0, selectedTrial.getDeviceId(), false, new kotlin.jvm.functions.Function2<java.lang.Boolean, java.lang.String, kotlin.Unit>() { // from class: com.j5evo.carlink.ui.phone.PhoneMainActivity$showAdminPanelDialog$5$1$3$1$1$1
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
                android.widget.Toast.makeText(this$0, msg, 1).show();
                this$0.updateLicenseUi();
                this$0.notifyLicenseUpdated();
            }
        });
    }
}
