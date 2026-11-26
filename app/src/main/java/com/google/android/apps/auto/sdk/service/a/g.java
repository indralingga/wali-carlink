package com.google.android.apps.auto.sdk.service.a;

/* JADX INFO: loaded from: classes2.dex */
final class g implements com.google.android.apps.auto.sdk.service.a.c.d<android.support.car.hardware.CarSensorManager.OnSensorChangedListener, com.google.android.apps.auto.sdk.service.a.h> {
    private /* synthetic */ com.google.android.apps.auto.sdk.service.a.f a;

    g(com.google.android.apps.auto.sdk.service.a.f fVar) {
        this.a = fVar;
    }

    @Override // com.google.android.apps.auto.sdk.service.a.c.d
    public final /* synthetic */ com.google.android.apps.auto.sdk.service.a.c.a a(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener) {
        return new com.google.android.apps.auto.sdk.service.a.h(this.a, onSensorChangedListener);
    }
}
