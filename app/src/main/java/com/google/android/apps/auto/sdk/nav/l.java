package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
final class l implements java.lang.Runnable {
    private /* synthetic */ com.google.android.apps.auto.sdk.nav.i a;

    l(com.google.android.apps.auto.sdk.nav.i iVar) {
        this.a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.onRequestSuggestionUpdates();
    }
}
