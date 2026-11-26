package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public interface MenuAdapterCallback {
    void activateAlphaJumpKeyboard(java.util.List<com.google.android.apps.auto.sdk.AlphaJumpKeyItem> list);

    void disableAlphaJump();

    void enableAlphaJump();

    void hideLoadingIndicator();

    void notifyDataSetChanged(com.google.android.apps.auto.sdk.MenuAdapter menuAdapter);

    void notifyItemChanged(com.google.android.apps.auto.sdk.MenuAdapter menuAdapter, int i);

    void showLoadingIndicator();
}
