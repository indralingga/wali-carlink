package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
final class k implements java.lang.Runnable {
    private /* synthetic */ com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion a;
    private /* synthetic */ com.google.android.apps.auto.sdk.nav.i b;

    k(com.google.android.apps.auto.sdk.nav.i iVar, com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion navigationSuggestion) {
        this.b = iVar;
        this.a = navigationSuggestion;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.onSuggestionShown(this.a);
    }
}
