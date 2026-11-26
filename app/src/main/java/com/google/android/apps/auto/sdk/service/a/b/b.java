package com.google.android.apps.auto.sdk.service.a.b;

/* JADX INFO: loaded from: classes2.dex */
final class b implements com.google.android.gms.car.CarNavigationStatusManager.CarNavigationStatusListener {
    android.support.car.navigation.CarNavigationStatusManager.CarNavigationCallback a;
    android.support.car.navigation.CarNavigationInstrumentCluster b;
    com.google.android.apps.auto.sdk.service.a.b.a c;

    b(com.google.android.apps.auto.sdk.service.a.b.a aVar) {
        this.c = aVar;
    }

    @Override // com.google.android.gms.car.CarNavigationStatusManager.CarNavigationStatusListener
    public final void onStart(int i, int i2, int i3, int i4, int i5) {
        this.b = i2 == 1 ? android.support.car.navigation.CarNavigationInstrumentCluster.createCustomImageCluster(i, i3, i4, i5) : android.support.car.navigation.CarNavigationInstrumentCluster.createCluster(i);
        android.support.car.navigation.CarNavigationStatusManager.CarNavigationCallback carNavigationCallback = this.a;
        if (carNavigationCallback != null) {
            carNavigationCallback.onInstrumentClusterStarted(this.c, this.b);
        }
    }

    @Override // com.google.android.gms.car.CarNavigationStatusManager.CarNavigationStatusListener
    public final void onStop() {
        android.support.car.navigation.CarNavigationStatusManager.CarNavigationCallback carNavigationCallback = this.a;
        if (carNavigationCallback != null) {
            carNavigationCallback.onInstrumentClusterStopped(this.c);
        }
    }
}
