package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationSuggestionManager extends com.google.android.apps.auto.sdk.nav.e<com.google.android.apps.auto.sdk.nav.suggestion.c> {
    private com.google.android.apps.auto.sdk.nav.suggestion.a b;
    private final com.google.android.apps.auto.sdk.nav.suggestion.c c = new com.google.android.apps.auto.sdk.nav.i(this);
    private final com.google.android.apps.auto.sdk.nav.a a = new com.google.android.apps.auto.sdk.nav.a(new android.os.Handler(android.os.Looper.getMainLooper()));

    @Override // com.google.android.apps.auto.sdk.nav.e
    final /* synthetic */ com.google.android.apps.auto.sdk.nav.suggestion.c a() {
        return this.c;
    }

    final void c() {
        this.a.a();
    }

    public void onRequestSuggestionUpdates() {
    }

    public void onStopSuggestionUpdates() {
    }

    public void onSuggestionDismissed(com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion navigationSuggestion) {
    }

    public void onSuggestionShown(com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion navigationSuggestion) {
    }

    public void sendNavigationSuggestions(com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion[] navigationSuggestionArr) throws android.os.RemoteException {
        synchronized (this) {
            if (b()) {
                com.google.android.apps.auto.sdk.nav.suggestion.a aVar = this.b;
                if (aVar != null) {
                    aVar.a(navigationSuggestionArr);
                }
            }
        }
    }
}
