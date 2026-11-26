package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class MenuController {
    com.google.android.apps.auto.sdk.MenuController.d a;
    com.google.android.apps.auto.sdk.MenuAdapter b;
    android.os.Bundle c;
    java.util.Stack<java.lang.Integer> d;
    private final android.content.Context e;
    private final com.google.android.apps.auto.sdk.m f;
    private final com.google.android.apps.auto.sdk.MenuAdapterCallback g;
    private com.google.android.apps.auto.sdk.MenuAdapter h;

    abstract class a implements com.google.android.apps.auto.sdk.MenuAdapterCallback {
        private a() {
        }

        /* synthetic */ a(com.google.android.apps.auto.sdk.MenuController menuController, byte b) {
            this();
        }

        final void a() {
            try {
                com.google.android.apps.auto.sdk.MenuController.this.f.d();
            } catch (android.os.RemoteException e) {
                android.util.Log.e("CSL.MenuController", "Error showing loading indication", e);
            }
        }

        final void a(com.google.android.apps.auto.sdk.MenuAdapter menuAdapter) {
            java.lang.String strValueOf = java.lang.String.valueOf(menuAdapter);
            android.util.Log.d("CSL.MenuController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 21).append("notifyDataSetChanged ").append(strValueOf).toString());
            if (menuAdapter != com.google.android.apps.auto.sdk.MenuController.this.a.a) {
                return;
            }
            try {
                com.google.android.apps.auto.sdk.MenuController.this.f.a();
            } catch (android.os.RemoteException e) {
                android.util.Log.e("CSL.MenuController", "Error notifying data set changed", e);
            }
        }

        @Override // com.google.android.apps.auto.sdk.MenuAdapterCallback
        public void activateAlphaJumpKeyboard(java.util.List<com.google.android.apps.auto.sdk.AlphaJumpKeyItem> list) {
            try {
                com.google.android.apps.auto.sdk.MenuController.this.f.a(list);
            } catch (android.os.RemoteException e) {
                android.util.Log.e("CSL.MenuController", "Error activating AlphaJumpKeyboard.", e);
            }
        }

        final void b() {
            try {
                com.google.android.apps.auto.sdk.MenuController.this.f.e();
            } catch (android.os.RemoteException e) {
                android.util.Log.e("CSL.MenuController", "Error hiding loading indicator", e);
            }
        }

        @Override // com.google.android.apps.auto.sdk.MenuAdapterCallback
        public void disableAlphaJump() {
            try {
                com.google.android.apps.auto.sdk.MenuController.this.f.g();
            } catch (android.os.RemoteException e) {
                android.util.Log.e("CSL.MenuController", "Error disabling AlphaJump.", e);
            }
        }

        @Override // com.google.android.apps.auto.sdk.MenuAdapterCallback
        public void enableAlphaJump() {
            try {
                com.google.android.apps.auto.sdk.MenuController.this.f.f();
            } catch (android.os.RemoteException e) {
                android.util.Log.e("CSL.MenuController", "Error enabling AlphaJump.", e);
            }
        }
    }

    static final class b extends com.google.android.apps.auto.sdk.MenuAdapter {
        private b() {
        }

        /* synthetic */ b(byte b) {
            this();
        }

        @Override // com.google.android.apps.auto.sdk.MenuAdapter
        public final com.google.android.apps.auto.sdk.MenuItem getMenuItem(int i) {
            return null;
        }

        @Override // com.google.android.apps.auto.sdk.MenuAdapter
        public final int getMenuItemCount() {
            return 0;
        }
    }

    final class c extends com.google.android.apps.auto.sdk.MenuController.a {
        private final android.os.Handler b;

        private c(com.google.android.apps.auto.sdk.MenuController menuController) {
            super(menuController, (byte) 0);
            this.b = new android.os.Handler();
        }

        /* synthetic */ c(com.google.android.apps.auto.sdk.MenuController menuController, byte b) {
            this(menuController);
        }

        @Override // com.google.android.apps.auto.sdk.MenuAdapterCallback
        public final void hideLoadingIndicator() {
            this.b.post(new java.lang.Runnable(this) { // from class: com.google.android.apps.auto.sdk.ab
                private final com.google.android.apps.auto.sdk.MenuController.c a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b();
                }
            });
        }

        @Override // com.google.android.apps.auto.sdk.MenuAdapterCallback
        public final void notifyDataSetChanged(final com.google.android.apps.auto.sdk.MenuAdapter menuAdapter) {
            this.b.post(new java.lang.Runnable(this, menuAdapter) { // from class: com.google.android.apps.auto.sdk.y
                private final com.google.android.apps.auto.sdk.MenuController.c a;
                private final com.google.android.apps.auto.sdk.MenuAdapter b;

                {
                    this.a = this;
                    this.b = menuAdapter;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(this.b);
                }
            });
        }

        @Override // com.google.android.apps.auto.sdk.MenuAdapterCallback
        public final void notifyItemChanged(final com.google.android.apps.auto.sdk.MenuAdapter menuAdapter, final int i) {
            this.b.post(new java.lang.Runnable(this, menuAdapter, i) { // from class: com.google.android.apps.auto.sdk.z
                private final com.google.android.apps.auto.sdk.MenuController.c a;
                private final com.google.android.apps.auto.sdk.MenuAdapter b;
                private final int c;

                {
                    this.a = this;
                    this.b = menuAdapter;
                    this.c = i;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.apps.auto.sdk.MenuController.c cVar = this.a;
                    com.google.android.apps.auto.sdk.MenuAdapter menuAdapter2 = this.b;
                    int i2 = this.c;
                    java.lang.String strValueOf = java.lang.String.valueOf(menuAdapter2);
                    android.util.Log.d("CSL.MenuController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 48).append("notifyItemChanged ").append(strValueOf).append(", displayPosition: ").append(i2).toString());
                    if (menuAdapter2 == com.google.android.apps.auto.sdk.MenuController.this.a.a) {
                        try {
                            com.google.android.apps.auto.sdk.MenuController.this.f.a(i2);
                        } catch (android.os.RemoteException e) {
                            android.util.Log.e("CSL.MenuController", "Error notifying item changed", e);
                        }
                    }
                }
            });
        }

        @Override // com.google.android.apps.auto.sdk.MenuAdapterCallback
        public final void showLoadingIndicator() {
            this.b.post(new java.lang.Runnable(this) { // from class: com.google.android.apps.auto.sdk.aa
                private final com.google.android.apps.auto.sdk.MenuController.c a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a();
                }
            });
        }
    }

    final class d extends com.google.android.apps.auto.sdk.l {
        com.google.android.apps.auto.sdk.MenuAdapter a;

        public d(com.google.android.apps.auto.sdk.MenuAdapter menuAdapter) {
            this.a = menuAdapter;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(com.google.android.apps.auto.sdk.MenuAdapter menuAdapter) {
            this.a.onDetach();
            boolean z = this.a != menuAdapter;
            this.a = menuAdapter;
            menuAdapter.a(com.google.android.apps.auto.sdk.MenuController.this.c);
            this.a.onAttach(com.google.android.apps.auto.sdk.MenuController.this.g);
            if (z) {
                this.a.notifyDataSetChanged();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i) {
            if (com.google.android.apps.auto.sdk.MenuController.this.d.size() >= com.google.android.apps.auto.sdk.MenuController.this.b()) {
                com.google.android.apps.auto.sdk.CarToast.makeText(com.google.android.apps.auto.sdk.MenuController.this.e, java.lang.String.format("Cannot have more than %s levels of submenu", java.lang.Long.valueOf(com.google.android.apps.auto.sdk.MenuController.this.b())), 1).show();
                return;
            }
            if (this.a.a(i) == null) {
                com.google.android.apps.auto.sdk.MenuAdapter menuAdapterOnLoadSubmenu = this.a.onLoadSubmenu(i);
                if (menuAdapterOnLoadSubmenu == null) {
                    java.lang.String strValueOf = java.lang.String.valueOf(this.a);
                    android.util.Log.w("CSL.MenuController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 52).append(strValueOf).append(" onLoadSubmenu returns null for position ").append(i).toString());
                    return;
                }
                this.a.a(i, menuAdapterOnLoadSubmenu);
            }
            com.google.android.apps.auto.sdk.MenuAdapter menuAdapterA = this.a.a(i);
            menuAdapterA.a(this.a);
            com.google.android.apps.auto.sdk.MenuController.this.d.add(java.lang.Integer.valueOf(i));
            a(menuAdapterA);
        }

        @Override // com.google.android.apps.auto.sdk.k
        public final int a() {
            return this.a.getMenuItemCount();
        }

        @Override // com.google.android.apps.auto.sdk.k
        public final com.google.android.apps.auto.sdk.MenuItem a(int i) {
            com.google.android.apps.auto.sdk.MenuItem menuItem = this.a.getMenuItem(i);
            menuItem.a(i);
            return menuItem;
        }

        @Override // com.google.android.apps.auto.sdk.k
        public final void a(android.os.Bundle bundle) {
            com.google.android.apps.auto.sdk.MenuController.this.c = bundle;
            this.a.a(com.google.android.apps.auto.sdk.MenuController.this.c);
        }

        @Override // com.google.android.apps.auto.sdk.k
        public final void a(com.google.android.apps.auto.sdk.MenuItem menuItem) {
            java.lang.String strValueOf = java.lang.String.valueOf(menuItem);
            android.util.Log.d("CSL.MenuController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 14).append("onItemClicked ").append(strValueOf).toString());
            int iA = menuItem.a();
            if (menuItem.getType() == 2) {
                b(iA);
                return;
            }
            if (menuItem.getType() == 1) {
                a(iA).a(menuItem.isChecked());
            }
            this.a.onMenuItemClicked(iA);
        }

        @Override // com.google.android.apps.auto.sdk.k
        public final boolean b() {
            android.util.Log.d("CSL.MenuController", "hasParent");
            return this.a.a() != null;
        }

        @Override // com.google.android.apps.auto.sdk.k
        public final void c() {
            java.lang.String strValueOf = java.lang.String.valueOf(this.a.a());
            android.util.Log.d("CSL.MenuController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 21).append("onBackClicked parent=").append(strValueOf).toString());
            if (this.a.a() == null) {
                throw new java.lang.IllegalStateException("onBackClicked when there is no parent submenu");
            }
            com.google.android.apps.auto.sdk.MenuController.this.d.pop();
            a(this.a.a());
        }

        @Override // com.google.android.apps.auto.sdk.k
        public final void d() {
        }

        @Override // com.google.android.apps.auto.sdk.k
        public final void e() {
        }

        @Override // com.google.android.apps.auto.sdk.k
        public final java.lang.String f() {
            return this.a.getTitle();
        }
    }

    public MenuController(android.content.Context context, com.google.android.apps.auto.sdk.m mVar) {
        this(context, mVar, true);
    }

    private MenuController(android.content.Context context, com.google.android.apps.auto.sdk.m mVar, boolean z) {
        this.c = null;
        this.d = new java.util.Stack<>();
        this.e = context;
        this.f = mVar;
        byte b2 = 0;
        this.b = new com.google.android.apps.auto.sdk.MenuController.b(b2);
        this.g = new com.google.android.apps.auto.sdk.MenuController.c(this, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long b() {
        android.os.Bundle bundle = this.c;
        if (bundle != null) {
            return bundle.getLong("max_submenu_levels", 1000L);
        }
        return 1000L;
    }

    public final void a() {
        android.util.Log.d("CSL.MenuController", "onDrawerOpening");
        this.d.clear();
        com.google.android.apps.auto.sdk.MenuController.d dVar = this.a;
        if (dVar != null) {
            dVar.a(this.h);
        }
    }

    final void a(android.os.Bundle bundle) {
        android.util.Log.d("CSL.MenuController", "onRestoreInstanceState");
        if (this.a == null) {
            android.util.Log.w("CSL.MenuController", "Root MenuAdapter is null after day/night mode Activity recreate.");
            return;
        }
        if (bundle.containsKey("com.google.android.apps.auto.sdk.MenuController.KEY_SUBMENU_PATH")) {
            for (int i : bundle.getIntArray("com.google.android.apps.auto.sdk.MenuController.KEY_SUBMENU_PATH")) {
                this.a.b(i);
            }
        }
        this.g.notifyDataSetChanged(this.a.a);
    }

    public void hideMenuButton() {
        try {
            this.f.c();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.MenuController", "Error hide menu button", e);
        }
    }

    public void setRootMenuAdapter(com.google.android.apps.auto.sdk.MenuAdapter menuAdapter) {
        java.lang.String strValueOf = java.lang.String.valueOf(menuAdapter);
        android.util.Log.d("CSL.MenuController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 19).append("setRootMenuAdapter ").append(strValueOf).toString());
        if (menuAdapter == null) {
            menuAdapter = this.b;
        } else {
            menuAdapter.a((com.google.android.apps.auto.sdk.MenuAdapter) null);
        }
        this.h = menuAdapter;
        android.os.Bundle bundle = this.c;
        if (bundle != null) {
            this.h.a(bundle);
        }
        if (this.a == null) {
            com.google.android.apps.auto.sdk.MenuController.d dVar = new com.google.android.apps.auto.sdk.MenuController.d(this.b);
            this.a = dVar;
            try {
                this.f.a(dVar);
            } catch (android.os.RemoteException e) {
                android.util.Log.e("CSL.MenuController", "Error setting menu callbacks", e);
            }
        }
    }

    public void showMenuButton() {
        try {
            this.f.b();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.MenuController", "Error showing menu button", e);
        }
    }
}
