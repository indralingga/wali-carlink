package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
abstract class e<T> {
    private com.google.android.apps.auto.sdk.nav.NavigationClientConfig a;

    e() {
    }

    abstract T a();

    final void a(com.google.android.apps.auto.sdk.nav.NavigationClientConfig navigationClientConfig) {
        this.a = navigationClientConfig;
    }

    protected final boolean b() {
        if (this.a != null) {
            return true;
        }
        if (!android.util.Log.isLoggable("GH.NavManager", 5)) {
            return false;
        }
        android.util.Log.w("GH.NavManager", "Navigation client is not yet registered. Call registerClient() first");
        return false;
    }
}
