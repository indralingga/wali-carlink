package com.google.android.apps.auto.sdk.service.a;

/* JADX INFO: loaded from: classes2.dex */
final class h implements com.google.android.apps.auto.sdk.service.a.c.a<android.support.car.hardware.CarSensorManager.OnSensorChangedListener>, com.google.android.gms.car.CarSensorManager.CarSensorEventListener {
    private android.support.car.hardware.CarSensorManager.OnSensorChangedListener a;
    private com.google.android.apps.auto.sdk.service.a.f b;

    public h(com.google.android.apps.auto.sdk.service.a.f fVar, android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener) {
        this.a = onSensorChangedListener;
        this.b = fVar;
    }

    @Override // com.google.android.apps.auto.sdk.service.a.c.a
    public final /* synthetic */ android.support.car.hardware.CarSensorManager.OnSensorChangedListener a() {
        return this.a;
    }

    @Override // com.google.android.gms.car.CarSensorManager.CarSensorEventListener
    public final void onSensorChanged(int i, long j, float[] fArr, byte[] bArr) {
        this.a.onSensorChanged(this.b, new android.support.car.hardware.CarSensorEvent(i, j, fArr, bArr, (long[]) null));
    }
}
