package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MenuAdapter {
    com.google.android.apps.auto.sdk.MenuAdapterCallback a;
    private final android.util.SparseArray<com.google.android.apps.auto.sdk.MenuAdapter> b = new android.util.SparseArray<>();
    private com.google.android.apps.auto.sdk.MenuAdapter c;
    private boolean d;
    protected android.os.Bundle mConfig;

    public final com.google.android.apps.auto.sdk.MenuAdapter a() {
        return this.c;
    }

    public final com.google.android.apps.auto.sdk.MenuAdapter a(int i) {
        return this.b.get(i);
    }

    public final void a(int i, com.google.android.apps.auto.sdk.MenuAdapter menuAdapter) {
        this.b.put(i, menuAdapter);
    }

    final void a(android.os.Bundle bundle) {
        this.mConfig = bundle;
        if (android.util.Log.isLoggable("CSL.MenuAdapter", 3)) {
            java.lang.String strValueOf = java.lang.String.valueOf(bundle);
            java.lang.String strValueOf2 = java.lang.String.valueOf(this);
            android.util.Log.d("CSL.MenuAdapter", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 38 + java.lang.String.valueOf(strValueOf2).length()).append("recieved new config bundle ").append(strValueOf).append(" in object ").append(strValueOf2).toString());
        }
    }

    public final void a(com.google.android.apps.auto.sdk.MenuAdapter menuAdapter) {
        this.c = menuAdapter;
    }

    public abstract com.google.android.apps.auto.sdk.MenuItem getMenuItem(int i);

    public abstract int getMenuItemCount();

    public java.lang.String getTitle() {
        return null;
    }

    public void hideLoadingIndicator() {
        if (this.d) {
            this.d = false;
            com.google.android.apps.auto.sdk.MenuAdapterCallback menuAdapterCallback = this.a;
            if (menuAdapterCallback != null) {
                menuAdapterCallback.hideLoadingIndicator();
            }
        }
    }

    public void notifyDataSetChanged() {
        if (this.a == null) {
            android.util.Log.w("CSL.MenuAdapter", "Cannot notify dataset changed because this MenuAdapter is not connected to a root menu");
        } else {
            this.b.clear();
            this.a.notifyDataSetChanged(this);
        }
    }

    public void notifyItemChanged(int i) {
        if (this.a == null) {
            android.util.Log.w("CSL.MenuAdapter", "Cannot notify item changed because this MenuAdapter is not connected to a root menu");
        } else {
            this.b.put(i, null);
            this.a.notifyItemChanged(this, i);
        }
    }

    public void onAttach(com.google.android.apps.auto.sdk.MenuAdapterCallback menuAdapterCallback) {
        this.a = menuAdapterCallback;
        if (this.d) {
            showLoadingIndicator();
        }
        onEnter();
    }

    public void onDetach() {
        onExit();
        if (this.d) {
            hideLoadingIndicator();
        }
        this.a = null;
    }

    public void onEnter() {
    }

    public void onExit() {
    }

    public com.google.android.apps.auto.sdk.MenuAdapter onLoadSubmenu(int i) {
        return null;
    }

    public void onMenuItemClicked(int i) {
    }

    public void showLoadingIndicator() {
        if (this.d) {
            return;
        }
        this.d = true;
        com.google.android.apps.auto.sdk.MenuAdapterCallback menuAdapterCallback = this.a;
        if (menuAdapterCallback != null) {
            menuAdapterCallback.showLoadingIndicator();
        }
    }
}
