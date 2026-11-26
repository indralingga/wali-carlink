package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
final class f extends androidx.recyclerview.widget.RecyclerView.OnScrollListener {
    private /* synthetic */ com.google.android.apps.auto.sdk.ui.PagedListView a;

    f(com.google.android.apps.auto.sdk.ui.PagedListView pagedListView) {
        this.a = pagedListView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(androidx.recyclerview.widget.RecyclerView recyclerView, int i) {
        if (this.a.mOnScrollListener != null) {
            this.a.mOnScrollListener.onScrollStateChanged(recyclerView, i);
        }
        if (i == 0) {
            this.a.mHandler.postDelayed(this.a.mPaginationRunnable, 400L);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(androidx.recyclerview.widget.RecyclerView recyclerView, int i, int i2) {
        if (this.a.mOnScrollListener != null) {
            this.a.mOnScrollListener.onScrolled(recyclerView, i, i2);
            if (!this.a.mLayoutManager.isAtTop() && this.a.mLayoutManager.isAtBottom()) {
                this.a.mOnScrollListener.onReachBottom();
            } else if (this.a.mLayoutManager.isAtTop() || !this.a.mLayoutManager.isAtBottom()) {
                this.a.mOnScrollListener.onLeaveBottom();
            }
        }
        this.a.updatePaginationButtons(false);
    }
}
