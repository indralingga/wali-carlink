package com.j5evo.carlink.car;

/* JADX INFO: compiled from: CarMainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "playing", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class CarMainActivity$initLocalPlayer$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> {
    final /* synthetic */ com.j5evo.carlink.car.CarMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarMainActivity$initLocalPlayer$1$1(com.j5evo.carlink.car.CarMainActivity carMainActivity) {
        super(1);
        this.this$0 = carMainActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool) {
        invoke(bool.booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(final boolean z) {
        android.os.Handler handler = this.this$0.clockHandler;
        final com.j5evo.carlink.car.CarMainActivity carMainActivity = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$initLocalPlayer$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.car.CarMainActivity$initLocalPlayer$1$1.invoke$lambda$0(carMainActivity, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(com.j5evo.carlink.car.CarMainActivity this$0, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.isPlaying = z;
        android.widget.ImageView imageView = this$0.btnMiniPlayPause;
        android.widget.TextView textView = null;
        if (imageView == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("btnMiniPlayPause");
            imageView = null;
        }
        imageView.setImageResource(z ? com.j5evo.carlink.R.drawable.ic_pause_white : com.j5evo.carlink.R.drawable.ic_play_arrow);
        android.widget.ImageView imageView2 = this$0.btnFullscreenPlayPause;
        if (imageView2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("btnFullscreenPlayPause");
            imageView2 = null;
        }
        imageView2.setImageResource(z ? com.j5evo.carlink.R.drawable.ic_pause_white : com.j5evo.carlink.R.drawable.ic_play_arrow);
        android.widget.TextView textView2 = this$0.tvMiniSubtitle;
        if (textView2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvMiniSubtitle");
        } else {
            textView = textView2;
        }
        textView.setText(z ? "Sedang Memutar · Media HP" : "Dijeda · Media HP");
        this$0.updateVisualizer(z);
    }
}
