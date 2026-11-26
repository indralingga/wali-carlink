package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
final class e implements com.google.android.apps.auto.sdk.ui.PagedScrollBarView.PaginationListener {
    private /* synthetic */ com.google.android.apps.auto.sdk.ui.PagedListView a;

    e(com.google.android.apps.auto.sdk.ui.PagedListView pagedListView) {
        this.a = pagedListView;
    }

    @Override // com.google.android.apps.auto.sdk.ui.PagedScrollBarView.PaginationListener
    public final void onPaginate(int i) {
        if (i == 0) {
            this.a.mRecyclerView.pageUp();
            if (this.a.mOnScrollListener != null) {
                this.a.mOnScrollListener.onScrollUpButtonClicked();
                return;
            }
            return;
        }
        if (i != 1) {
            android.util.Log.e("PagedListView", new java.lang.StringBuilder(42).append("Unknown pagination direction (").append(i).append(")").toString());
            return;
        }
        this.a.mRecyclerView.pageDown();
        if (this.a.mOnScrollListener != null) {
            this.a.mOnScrollListener.onScrollDownButtonClicked();
        }
    }
}
