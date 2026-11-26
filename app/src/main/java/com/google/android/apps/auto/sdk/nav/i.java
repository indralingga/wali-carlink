package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
final class i extends com.google.android.apps.auto.sdk.nav.suggestion.d {
    final /* synthetic */ com.google.android.apps.auto.sdk.nav.NavigationSuggestionManager a;

    i(com.google.android.apps.auto.sdk.nav.NavigationSuggestionManager navigationSuggestionManager) {
        this.a = navigationSuggestionManager;
    }

    @Override // com.google.android.apps.auto.sdk.nav.suggestion.c
    public final void a() {
        this.a.a.a(new com.google.android.apps.auto.sdk.nav.l(this));
    }

    @Override // com.google.android.apps.auto.sdk.nav.suggestion.c
    public final void a(com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion navigationSuggestion) throws android.os.RemoteException {
        this.a.a.a(new com.google.android.apps.auto.sdk.nav.j(this, navigationSuggestion));
    }

    @Override // com.google.android.apps.auto.sdk.nav.suggestion.c
    public final void a(com.google.android.apps.auto.sdk.nav.suggestion.a aVar) throws android.os.RemoteException {
        synchronized (this.a) {
            this.a.b = aVar;
        }
    }

    @Override // com.google.android.apps.auto.sdk.nav.suggestion.c
    public final void b() {
        this.a.a.a(new com.google.android.apps.auto.sdk.nav.m(this));
    }

    @Override // com.google.android.apps.auto.sdk.nav.suggestion.c
    public final void b(com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion navigationSuggestion) throws android.os.RemoteException {
        this.a.a.a(new com.google.android.apps.auto.sdk.nav.k(this, navigationSuggestion));
    }
}
