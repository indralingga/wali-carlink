package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarApi {

    public interface CarConnectionCallback {
        void onConnected(int i);

        void onDisconnected();
    }

    int getCarConnectionType() throws com.google.android.gms.car.CarNotConnectedException;

    java.lang.Object getCarManager(java.lang.String str) throws com.google.android.gms.car.CarNotSupportedException, com.google.android.gms.car.CarNotConnectedException;

    com.google.android.gms.car.CarVendorExtensionManager getVendorExtensionManager(java.lang.String str) throws com.google.android.gms.car.CarNotSupportedException, com.google.android.gms.car.CarNotConnectedException;

    boolean isConnectedToCar();

    void registerCarConnectionListener(com.google.android.gms.car.CarApi.CarConnectionCallback carConnectionCallback);

    void unregisterCarConnectionListener(com.google.android.gms.car.CarApi.CarConnectionCallback carConnectionCallback);
}
