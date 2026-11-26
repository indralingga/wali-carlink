package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarNavigationStatusManager {

    public interface CarNavigationStatusListener {
        void onStart(int i, int i2, int i3, int i4, int i5);

        void onStop();
    }

    void registerListener(com.google.android.gms.car.CarNavigationStatusManager.CarNavigationStatusListener carNavigationStatusListener) throws com.google.android.gms.car.CarNotConnectedException;

    boolean sendNavigationStatus(int i) throws com.google.android.gms.car.CarNotConnectedException;

    boolean sendNavigationTurnDistanceEvent(int i, int i2, int i3, int i4) throws com.google.android.gms.car.CarNotConnectedException;

    boolean sendNavigationTurnEvent(int i, java.lang.String str, int i2, int i3, byte[] bArr, int i4) throws com.google.android.gms.car.CarNotConnectedException;

    void unregisterListener();
}
