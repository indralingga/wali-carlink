package com.google.android.apps.auto.sdk.service.vec;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager {
    private final com.google.android.gms.car.CarVendorExtensionManager a;
    private com.google.android.apps.auto.sdk.service.vec.b b;

    public a(com.google.android.gms.car.CarVendorExtensionManager carVendorExtensionManager) {
        this.a = carVendorExtensionManager;
    }

    @Override // com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager
    public final byte[] getServiceData() throws android.support.car.CarNotConnectedException {
        try {
            return this.a.getServiceData();
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager
    public final java.lang.String getServiceName() throws android.support.car.CarNotConnectedException {
        try {
            return this.a.getServiceName();
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager
    public final void registerListener(com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager.CarVendorExtensionListener carVendorExtensionListener) {
        com.google.android.apps.auto.sdk.service.vec.b bVar = this.b;
        if (bVar == null || bVar.a != carVendorExtensionListener) {
            com.google.android.apps.auto.sdk.service.vec.b bVar2 = new com.google.android.apps.auto.sdk.service.vec.b(this, carVendorExtensionListener);
            this.b = bVar2;
            this.a.registerListener(bVar2);
        }
    }

    @Override // com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager
    public final void release() {
        this.a.release();
        this.b = null;
    }

    @Override // com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager
    public final void sendData(byte[] bArr) throws java.io.IOException, android.support.car.CarNotConnectedException {
        try {
            this.a.sendData(bArr);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager
    public final void sendData(byte[] bArr, int i, int i2) throws java.io.IOException, android.support.car.CarNotConnectedException {
        try {
            this.a.sendData(bArr, i, i2);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager
    public final void unregisterListener() {
        this.a.unregisterListener();
        this.b = null;
    }
}
