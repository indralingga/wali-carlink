package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
final class h implements java.lang.Runnable {
    private /* synthetic */ com.google.android.apps.auto.sdk.ui.PagedListView a;

    h(com.google.android.apps.auto.sdk.ui.PagedListView pagedListView) {
        this.a = pagedListView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.updatePaginationButtons(true);
    }
}
