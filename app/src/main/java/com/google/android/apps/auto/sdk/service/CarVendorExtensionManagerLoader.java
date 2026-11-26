package com.google.android.apps.auto.sdk.service;

/* JADX INFO: loaded from: classes2.dex */
public class CarVendorExtensionManagerLoader {
    public static final java.lang.String VENDOR_EXTENSION_LOADER_SERVICE = "vec_loader";
    private com.google.android.gms.car.CarApi a;

    protected CarVendorExtensionManagerLoader(com.google.android.gms.car.CarApi carApi) {
        this.a = carApi;
    }

    public com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager getManager(java.lang.String str) throws java.lang.SecurityException, android.support.car.CarNotConnectedException {
        try {
            return new com.google.android.apps.auto.sdk.service.vec.a(this.a.getVendorExtensionManager(str));
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        } catch (com.google.android.gms.car.CarNotSupportedException unused) {
            return null;
        }
    }
}
