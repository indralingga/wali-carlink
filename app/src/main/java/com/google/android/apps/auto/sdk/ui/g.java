package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
final class g implements java.lang.Runnable {
    private /* synthetic */ com.google.android.apps.auto.sdk.ui.PagedListView a;

    g(com.google.android.apps.auto.sdk.ui.PagedListView pagedListView) {
        this.a = pagedListView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsUpPressed = this.a.c.isUpPressed();
        boolean zIsDownPressed = this.a.c.isDownPressed();
        if (zIsUpPressed && zIsDownPressed) {
            return;
        }
        if (zIsUpPressed) {
            this.a.mRecyclerView.pageUp();
        } else if (zIsDownPressed) {
            this.a.mRecyclerView.pageDown();
        }
    }
}
