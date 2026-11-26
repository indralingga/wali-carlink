package com.j5evo.carlink.service;

/* JADX INFO: compiled from: CarLinkService.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/j5evo/carlink/service/CarLinkService;", "Lcom/google/android/apps/auto/sdk/CarActivityService;", "()V", "getCarActivity", "Ljava/lang/Class;", "Lcom/google/android/apps/auto/sdk/CarActivity;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CarLinkService extends com.google.android.apps.auto.sdk.CarActivityService {
    public static final int $stable = 0;

    @Override // com.google.android.apps.auto.sdk.CarActivityService, com.google.android.gms.car.d, com.google.android.gms.car.CarActivityServiceProxy.ServiceCallbacks
    public java.lang.Class<? extends com.google.android.apps.auto.sdk.CarActivity> getCarActivity() {
        return com.j5evo.carlink.car.CarMainActivity.class;
    }
}
