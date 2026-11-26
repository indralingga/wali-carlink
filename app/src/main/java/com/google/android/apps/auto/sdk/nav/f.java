package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
final class f implements java.lang.Runnable {
    private /* synthetic */ com.google.android.apps.auto.sdk.nav.ClientMode a;
    private /* synthetic */ com.google.android.apps.auto.sdk.nav.d b;

    f(com.google.android.apps.auto.sdk.nav.d dVar, com.google.android.apps.auto.sdk.nav.ClientMode clientMode) {
        this.b = dVar;
        this.a = clientMode;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.onAndroidAutoStart(this.a);
    }
}
