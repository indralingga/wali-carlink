package com.google.android.apps.auto.sdk.service.vec;

/* JADX INFO: loaded from: classes2.dex */
final class b implements com.google.android.apps.auto.sdk.service.a.c.a<com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager.CarVendorExtensionListener>, com.google.android.gms.car.CarVendorExtensionManager.CarVendorExtensionListener {
    com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager.CarVendorExtensionListener a;
    private com.google.android.apps.auto.sdk.service.vec.a b;

    public b(com.google.android.apps.auto.sdk.service.vec.a aVar, com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager.CarVendorExtensionListener carVendorExtensionListener) {
        this.a = carVendorExtensionListener;
        this.b = aVar;
    }

    @Override // com.google.android.apps.auto.sdk.service.a.c.a
    public final /* synthetic */ com.google.android.apps.auto.sdk.service.vec.CarVendorExtensionManager.CarVendorExtensionListener a() {
        return this.a;
    }

    @Override // com.google.android.gms.car.CarVendorExtensionManager.CarVendorExtensionListener
    public final void onData(byte[] bArr) {
        this.a.onData(this.b, bArr);
    }
}
