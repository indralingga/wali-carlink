package com.j5evo.carlink.car;

/* JADX INFO: compiled from: CarMainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "currentMs", "", "totalMs", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class CarMainActivity$initLocalPlayer$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2<java.lang.Long, java.lang.Long, kotlin.Unit> {
    final /* synthetic */ com.j5evo.carlink.car.CarMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarMainActivity$initLocalPlayer$1$2(com.j5evo.carlink.car.CarMainActivity carMainActivity) {
        super(2);
        this.this$0 = carMainActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Long l, java.lang.Long l2) {
        invoke(l.longValue(), l2.longValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(final long j, final long j2) {
        android.os.Handler handler = this.this$0.clockHandler;
        final com.j5evo.carlink.car.CarMainActivity carMainActivity = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$initLocalPlayer$1$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.car.CarMainActivity$initLocalPlayer$1$2.invoke$lambda$0(carMainActivity, j, j2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(com.j5evo.carlink.car.CarMainActivity this$0, long j, long j2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.syncLyricsWithPosition(j / 1000.0d);
        if (this$0.isLocalVideoFullscreen) {
            this$0.updateFullscreenProgress(j, j2);
        }
    }
}
