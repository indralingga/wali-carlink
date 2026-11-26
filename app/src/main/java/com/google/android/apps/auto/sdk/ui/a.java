package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends androidx.recyclerview.widget.DefaultItemAnimator {
    private final com.google.android.apps.auto.sdk.ui.CarLayoutManager a;
    private final androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorFinishedListener b = new com.google.android.apps.auto.sdk.ui.b(this);

    public a(com.google.android.apps.auto.sdk.ui.CarLayoutManager carLayoutManager) {
        this.a = carLayoutManager;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(androidx.recyclerview.widget.RecyclerView.ViewHolder viewHolder, androidx.recyclerview.widget.RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        float alpha = viewHolder2 != null ? viewHolder2.itemView.getAlpha() : 0.0f;
        boolean zAnimateChange = super.animateChange(viewHolder, viewHolder2, i, i2, i3, i4);
        if (viewHolder2 != null) {
            viewHolder2.itemView.setAlpha(alpha);
        }
        return zAnimateChange;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public final void onMoveFinished(androidx.recyclerview.widget.RecyclerView.ViewHolder viewHolder) {
        isRunning(this.b);
    }
}
