package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
final class b implements androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorFinishedListener {
    private /* synthetic */ com.google.android.apps.auto.sdk.ui.a a;

    b(com.google.android.apps.auto.sdk.ui.a aVar) {
        this.a = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorFinishedListener
    public final void onAnimationsFinished() {
        this.a.a.offsetRows();
    }
}
