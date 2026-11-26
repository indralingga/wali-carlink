package com.j5evo.carlink.service;

/* JADX INFO: compiled from: CarNavService.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/j5evo/carlink/service/CarNavService;", "Landroidx/car/app/CarAppService;", "()V", "createHostValidator", "Landroidx/car/app/validation/HostValidator;", "onCreateSession", "Landroidx/car/app/Session;", "sessionInfo", "Landroidx/car/app/SessionInfo;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CarNavService extends androidx.car.app.CarAppService {
    public static final int $stable = 0;

    @Override // androidx.car.app.CarAppService
    public androidx.car.app.validation.HostValidator createHostValidator() {
        androidx.car.app.validation.HostValidator ALLOW_ALL_HOSTS_VALIDATOR = androidx.car.app.validation.HostValidator.ALLOW_ALL_HOSTS_VALIDATOR;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(ALLOW_ALL_HOSTS_VALIDATOR, "ALLOW_ALL_HOSTS_VALIDATOR");
        return ALLOW_ALL_HOSTS_VALIDATOR;
    }

    @Override // androidx.car.app.CarAppService
    public androidx.car.app.Session onCreateSession(androidx.car.app.SessionInfo sessionInfo) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return new androidx.car.app.Session() { // from class: com.j5evo.carlink.service.CarNavService.onCreateSession.1
            @Override // androidx.car.app.Session
            public androidx.car.app.Screen onCreateScreen(android.content.Intent intent) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
                androidx.car.app.CarContext carContext = getCarContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(carContext, "getCarContext(...)");
                return new com.j5evo.carlink.car.CarNavScreen(carContext);
            }
        };
    }
}
