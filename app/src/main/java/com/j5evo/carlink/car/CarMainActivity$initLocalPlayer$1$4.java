package com.j5evo.carlink.car;

/* JADX INFO: compiled from: CarMainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class CarMainActivity$initLocalPlayer$1$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    final /* synthetic */ com.j5evo.carlink.car.CarMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarMainActivity$initLocalPlayer$1$4(com.j5evo.carlink.car.CarMainActivity carMainActivity) {
        super(0);
        this.this$0 = carMainActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
        invoke2();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        android.os.Handler handler = this.this$0.clockHandler;
        final com.j5evo.carlink.car.CarMainActivity carMainActivity = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$initLocalPlayer$1$4$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.car.CarMainActivity$initLocalPlayer$1$4.invoke$lambda$0(carMainActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.playNextLocalMedia();
    }
}
