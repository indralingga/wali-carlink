package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
final class c implements android.animation.ValueAnimator.AnimatorUpdateListener {
    private /* synthetic */ com.google.android.apps.auto.sdk.ui.FabDrawable a;

    c(com.google.android.apps.auto.sdk.ui.FabDrawable fabDrawable) {
        this.a = fabDrawable;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
        this.a.a();
    }
}
