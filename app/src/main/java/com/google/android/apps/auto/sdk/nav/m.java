package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
final class m implements java.lang.Runnable {
    private /* synthetic */ com.google.android.apps.auto.sdk.nav.i a;

    m(com.google.android.apps.auto.sdk.nav.i iVar) {
        this.a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.onStopSuggestionUpdates();
    }
}
