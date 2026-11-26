package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AlphaJumpMenuAdapter extends com.google.android.apps.auto.sdk.MenuAdapter {
    protected static final java.util.List<java.lang.Character> SUPPORTED_CHARACTER_LIST;
    protected static final java.util.Set<java.lang.Character> SUPPORTED_CHARACTER_SET;
    private boolean b;
    private boolean c;
    protected final java.util.List<com.google.android.apps.auto.sdk.AlphaJumpKeyItem> mAlphaJumpKeyItemList = new java.util.ArrayList();

    static {
        java.util.List<java.lang.Character> listUnmodifiableList = java.util.Collections.unmodifiableList(java.util.Arrays.asList('0', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'));
        SUPPORTED_CHARACTER_LIST = listUnmodifiableList;
        SUPPORTED_CHARACTER_SET = java.util.Collections.unmodifiableSet(new java.util.HashSet(listUnmodifiableList));
    }

    public AlphaJumpMenuAdapter() {
        new java.util.ArrayList();
    }

    private final void b() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.a == null) {
            return;
        }
        boolean z4 = false;
        boolean z5 = getMenuItemCount() >= 12;
        if (this.mConfig != null) {
            z2 = this.mConfig.getBoolean("touch_enabled", false);
            z = getMenuItemCount() >= this.mConfig.getInt("minimum_menu_items_for_alpha_jump", 12);
            z3 = this.mConfig.getBoolean("alpha_jump_language_supported", false);
        } else {
            if (android.util.Log.isLoggable("CSL.AlphaJumpMenuAdapte", 3)) {
                android.util.Log.d("CSL.AlphaJumpMenuAdapte", "config was null");
            }
            z = z5;
            z2 = false;
            z3 = false;
        }
        if (!this.c && z2 && z && z3) {
            z4 = true;
        }
        if (android.util.Log.isLoggable("CSL.AlphaJumpMenuAdapte", 3)) {
            android.util.Log.d("CSL.AlphaJumpMenuAdapte", java.lang.String.format("touchEnabled %s, isLongList %s, isLanguageSupported %s, showAlphaJump %s", java.lang.Boolean.valueOf(z2), java.lang.Boolean.valueOf(z), java.lang.Boolean.valueOf(z3), java.lang.Boolean.valueOf(z4)));
        }
        if (z4) {
            this.b = true;
            this.a.enableAlphaJump();
        }
    }

    @Override // com.google.android.apps.auto.sdk.MenuAdapter
    public void hideLoadingIndicator() {
        super.hideLoadingIndicator();
        this.c = false;
        b();
    }

    @Override // com.google.android.apps.auto.sdk.MenuAdapter
    public void notifyDataSetChanged() {
        if (this.a == null) {
            android.util.Log.w("CSL.AlphaJumpMenuAdapte", "Cannot notify dataset changed because this AlphaJumpMenuAdapter is not connected to a root menu");
            return;
        }
        if (this.b) {
            this.a.disableAlphaJump();
        }
        super.notifyDataSetChanged();
        b();
    }

    @Override // com.google.android.apps.auto.sdk.MenuAdapter
    public void onAttach(com.google.android.apps.auto.sdk.MenuAdapterCallback menuAdapterCallback) {
        super.onAttach(menuAdapterCallback);
        b();
    }

    @Override // com.google.android.apps.auto.sdk.MenuAdapter
    public void onDetach() {
        this.b = false;
        this.c = false;
        this.a.disableAlphaJump();
        super.onDetach();
    }

    @Override // com.google.android.apps.auto.sdk.MenuAdapter
    public void showLoadingIndicator() {
        super.showLoadingIndicator();
        this.c = true;
    }
}
