package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
final class h extends com.google.android.apps.auto.sdk.nav.state.d {
    private /* synthetic */ com.google.android.apps.auto.sdk.nav.NavigationStateManager a;

    h(com.google.android.apps.auto.sdk.nav.NavigationStateManager navigationStateManager) {
        this.a = navigationStateManager;
    }

    @Override // com.google.android.apps.auto.sdk.nav.state.c
    public final void a(com.google.android.apps.auto.sdk.nav.state.a aVar) throws android.os.RemoteException {
        synchronized (this.a) {
            this.a.a = aVar;
            if (aVar != null) {
                com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig carInstrumentClusterConfigA = aVar.a();
                if (carInstrumentClusterConfigA != null) {
                    this.a.b = carInstrumentClusterConfigA;
                } else {
                    android.util.Log.w("NavigationStateManager", "Received null instrument cluster config");
                }
            } else {
                android.util.Log.e("NavigationStateManager", "Received null INavigationStateCallback");
            }
        }
    }
}
