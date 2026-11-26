package com.j5evo.carlink.car;

/* JADX INFO: compiled from: CarMainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/j5evo/carlink/car/CarMainActivity$setupCarMediaSession$1$1", "Landroid/support/v4/media/session/MediaSessionCompat$Callback;", "onMediaButtonEvent", "", "mediaButtonEvent", "Landroid/content/Intent;", "onPause", "", "onPlay", "onSkipToNext", "onSkipToPrevious", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CarMainActivity$setupCarMediaSession$1$1 extends android.support.v4.media.session.MediaSessionCompat.Callback {
    final /* synthetic */ com.j5evo.carlink.car.CarMainActivity this$0;

    CarMainActivity$setupCarMediaSession$1$1(com.j5evo.carlink.car.CarMainActivity carMainActivity) {
        this.this$0 = carMainActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPlay$lambda$0(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.triggerPlay();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPlay() {
        android.os.Handler handler = this.this$0.clockHandler;
        final com.j5evo.carlink.car.CarMainActivity carMainActivity = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1.onPlay$lambda$0(carMainActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPause$lambda$1(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.triggerPause();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onPause() {
        android.os.Handler handler = this.this$0.clockHandler;
        final com.j5evo.carlink.car.CarMainActivity carMainActivity = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1.onPause$lambda$1(carMainActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSkipToNext$lambda$2(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.triggerNext();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSkipToNext() {
        android.os.Handler handler = this.this$0.clockHandler;
        final com.j5evo.carlink.car.CarMainActivity carMainActivity = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1.onSkipToNext$lambda$2(carMainActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSkipToPrevious$lambda$3(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.triggerPrev();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    public void onSkipToPrevious() {
        android.os.Handler handler = this.this$0.clockHandler;
        final com.j5evo.carlink.car.CarMainActivity carMainActivity = this.this$0;
        handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1.onSkipToPrevious$lambda$3(carMainActivity);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0037, code lost:
    
        if (r0 != 275) goto L35;
     */
    @Override // android.support.v4.media.session.MediaSessionCompat.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onMediaButtonEvent(android.content.Intent mediaButtonEvent) {
        android.view.KeyEvent keyEvent = mediaButtonEvent != null ? (android.view.KeyEvent) mediaButtonEvent.getParcelableExtra("android.intent.extra.KEY_EVENT") : null;
        if (keyEvent != null && keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 79 || keyCode == 85) {
                android.os.Handler handler = this.this$0.clockHandler;
                final com.j5evo.carlink.car.CarMainActivity carMainActivity = this.this$0;
                handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1.onMediaButtonEvent$lambda$6(carMainActivity);
                    }
                });
                return true;
            }
            if (keyCode != 87) {
                if (keyCode != 88) {
                    if (keyCode == 126) {
                        android.os.Handler handler2 = this.this$0.clockHandler;
                        final com.j5evo.carlink.car.CarMainActivity carMainActivity2 = this.this$0;
                        handler2.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1$$ExternalSyntheticLambda6
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1.onMediaButtonEvent$lambda$7(carMainActivity2);
                            }
                        });
                        return true;
                    }
                    if (keyCode == 127) {
                        android.os.Handler handler3 = this.this$0.clockHandler;
                        final com.j5evo.carlink.car.CarMainActivity carMainActivity3 = this.this$0;
                        handler3.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1$$ExternalSyntheticLambda7
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1.onMediaButtonEvent$lambda$8(carMainActivity3);
                            }
                        });
                        return true;
                    }
                    if (keyCode != 274) {
                    }
                }
                android.os.Handler handler4 = this.this$0.clockHandler;
                final com.j5evo.carlink.car.CarMainActivity carMainActivity4 = this.this$0;
                handler4.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1.onMediaButtonEvent$lambda$5(carMainActivity4);
                    }
                });
                return true;
            }
            android.os.Handler handler5 = this.this$0.clockHandler;
            final com.j5evo.carlink.car.CarMainActivity carMainActivity5 = this.this$0;
            handler5.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.car.CarMainActivity$setupCarMediaSession$1$1.onMediaButtonEvent$lambda$4(carMainActivity5);
                }
            });
            return true;
        }
        return super.onMediaButtonEvent(mediaButtonEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaButtonEvent$lambda$4(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.triggerNext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaButtonEvent$lambda$5(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.triggerPrev();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaButtonEvent$lambda$6(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.triggerPlayPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaButtonEvent$lambda$7(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.triggerPlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaButtonEvent$lambda$8(com.j5evo.carlink.car.CarMainActivity this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.triggerPause();
    }
}
