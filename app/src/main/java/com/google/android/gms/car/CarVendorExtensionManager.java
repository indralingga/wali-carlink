package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarVendorExtensionManager {

    public interface CarVendorExtensionListener {
        void onData(byte[] bArr);
    }

    byte[] getServiceData() throws com.google.android.gms.car.CarNotConnectedException;

    java.lang.String getServiceName() throws com.google.android.gms.car.CarNotConnectedException;

    void registerListener(com.google.android.gms.car.CarVendorExtensionManager.CarVendorExtensionListener carVendorExtensionListener);

    void release();

    void sendData(byte[] bArr) throws com.google.android.gms.car.CarNotConnectedException, java.io.IOException;

    void sendData(byte[] bArr, int i, int i2) throws com.google.android.gms.car.CarNotConnectedException, java.io.IOException;

    void unregisterListener();
}
