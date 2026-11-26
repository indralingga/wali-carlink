package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NavigationProviderService extends android.app.Service {
    public static final java.lang.String NAV_PROVIDER_CATEGORY = "com.google.android.car.category.NAVIGATION_PROVIDER";
    private com.google.android.apps.auto.sdk.nav.NavigationClientConfig a;
    private final com.google.android.apps.auto.sdk.nav.a b = new com.google.android.apps.auto.sdk.nav.a(new android.os.Handler(android.os.Looper.getMainLooper()));
    private final com.google.android.apps.auto.sdk.nav.d c = new com.google.android.apps.auto.sdk.nav.d(this);

    public com.google.android.apps.auto.sdk.nav.NavigationClientConfig getClientConfig() {
        com.google.android.apps.auto.sdk.nav.NavigationClientConfig navigationClientConfig;
        synchronized (this) {
            navigationClientConfig = this.a;
        }
        return navigationClientConfig;
    }

    protected abstract int getMaxSupportedVersion();

    protected abstract int getMinSupportedVersion();

    protected com.google.android.apps.auto.sdk.nav.NavigationStateManager getNavigationStateManager() {
        return null;
    }

    protected com.google.android.apps.auto.sdk.nav.NavigationSuggestionManager getNavigationSuggestionManager() {
        return null;
    }

    protected void onAndroidAutoStart(com.google.android.apps.auto.sdk.nav.ClientMode clientMode) {
    }

    protected void onAndroidAutoStop() {
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return this.c;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (getNavigationSuggestionManager() != null) {
            getNavigationSuggestionManager().c();
        }
        this.b.a();
    }
}
