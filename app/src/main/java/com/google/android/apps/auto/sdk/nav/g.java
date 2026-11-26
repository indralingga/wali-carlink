package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
final class g implements java.lang.Runnable {
    private /* synthetic */ com.google.android.apps.auto.sdk.nav.d a;

    g(com.google.android.apps.auto.sdk.nav.d dVar) {
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.onAndroidAutoStop();
    }
}
