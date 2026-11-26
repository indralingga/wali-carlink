package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SearchCallback {
    public abstract void onSearchItemSelected(com.google.android.apps.auto.sdk.SearchItem searchItem);

    public void onSearchStart() {
    }

    public void onSearchStop() {
    }

    public abstract boolean onSearchSubmitted(java.lang.String str);

    public abstract void onSearchTextChanged(java.lang.String str);
}
