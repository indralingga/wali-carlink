package com.google.android.apps.auto.sdk.vanagon;

/* JADX INFO: loaded from: classes2.dex */
final class c extends android.content.BroadcastReceiver {
    private /* synthetic */ com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient a;

    c(com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient phoneSysUiClient) {
        this.a = phoneSysUiClient;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context context, android.content.Intent intent) {
        if (this.a.x != null) {
            if (com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.isAndroidAutoRunning(context)) {
                this.a.x.onEnterPhoneMode();
            } else {
                this.a.x.onExitPhoneMode();
            }
        }
    }
}
