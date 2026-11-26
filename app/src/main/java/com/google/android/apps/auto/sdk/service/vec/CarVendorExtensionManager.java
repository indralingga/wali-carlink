package com.google.android.apps.auto.sdk.service.vec;

/* JADX INFO: loaded from: classes2.dex */
public interface CarVendorExtensionManager {
    public static final java.lang.String PERMISSION_VENDOR_EXTENSION = "com.google.android.gms.permission.CAR_VENDOR_EXTENSION";

    public interface CarVendorExtensionListener {
        void onData(com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager carVendorExtensionManager, byte[] bArr);
    }

    byte[] getServiceData() throws android.support.car.CarNotConnectedException;

    java.lang.String getServiceName() throws android.support.car.CarNotConnectedException;

    void registerListener(com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager.CarVendorExtensionListener carVendorExtensionListener);

    void release();

    void sendData(byte[] bArr) throws java.io.IOException, android.support.car.CarNotConnectedException;

    void sendData(byte[] bArr, int i, int i2) throws java.io.IOException, android.support.car.CarNotConnectedException;

    void unregisterListener();
}
