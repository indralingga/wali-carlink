package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class DrawerController {
    private final com.google.android.apps.auto.sdk.e a;
    private com.google.android.apps.auto.sdk.MenuController b;
    private com.google.android.apps.auto.sdk.DrawerCallback c;

    final class a extends com.google.android.apps.auto.sdk.d {
        private a() {
        }

        /* synthetic */ a(com.google.android.apps.auto.sdk.DrawerController drawerController, byte b) {
            this();
        }

        @Override // com.google.android.apps.auto.sdk.c
        public final void a() {
            if (com.google.android.apps.auto.sdk.DrawerController.this.c != null) {
                com.google.android.apps.auto.sdk.DrawerController.this.c.onDrawerOpened();
            }
        }

        @Override // com.google.android.apps.auto.sdk.c
        public final void b() {
            com.google.android.apps.auto.sdk.DrawerController.this.b.a();
            if (com.google.android.apps.auto.sdk.DrawerController.this.c != null) {
                com.google.android.apps.auto.sdk.DrawerController.this.c.onDrawerOpening();
            }
        }

        @Override // com.google.android.apps.auto.sdk.c
        public final void c() {
            com.google.android.apps.auto.sdk.MenuController menuController = com.google.android.apps.auto.sdk.DrawerController.this.b;
            android.util.Log.d("CSL.MenuController", "onDrawerClosed");
            menuController.d.clear();
            if (menuController.a != null) {
                menuController.a.a(menuController.b);
            }
            if (com.google.android.apps.auto.sdk.DrawerController.this.c != null) {
                com.google.android.apps.auto.sdk.DrawerController.this.c.onDrawerClosed();
            }
        }

        @Override // com.google.android.apps.auto.sdk.c
        public final void d() {
            if (com.google.android.apps.auto.sdk.DrawerController.this.c != null) {
                com.google.android.apps.auto.sdk.DrawerController.this.c.onDrawerClosing();
            }
        }
    }

    DrawerController(com.google.android.apps.auto.sdk.e eVar, com.google.android.apps.auto.sdk.MenuController menuController) {
        this.a = eVar;
        this.b = menuController;
        try {
            eVar.a(new com.google.android.apps.auto.sdk.DrawerController.a(this, (byte) 0));
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.DrawerController", "Error setting DrawerCallbacks", e);
        }
    }

    public void closeDrawer() {
        android.util.Log.d("CSL.DrawerController", "closeDrawer");
        try {
            this.a.d();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.DrawerController", "Error closing title", e);
        }
    }

    public boolean isDrawerOpen() {
        android.util.Log.d("CSL.DrawerController", "isDrawerOpen");
        try {
            return this.a.a();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.DrawerController", "Error querying drawer visibility", e);
            return false;
        }
    }

    public boolean isDrawerVisible() {
        android.util.Log.d("CSL.DrawerController", "isDrawerVisible");
        try {
            return this.a.b();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.DrawerController", "Error querying drawer visibility state", e);
            return false;
        }
    }

    public void openDrawer() {
        android.util.Log.d("CSL.DrawerController", "openDrawer");
        try {
            this.a.c();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.DrawerController", "Error opening drawer", e);
        }
    }

    public void setDrawerCallback(com.google.android.apps.auto.sdk.DrawerCallback drawerCallback) {
        this.c = drawerCallback;
    }

    public void setScrimColor(int i) {
        android.util.Log.d("CSL.DrawerController", new java.lang.StringBuilder(25).append("setScrimColor ").append(i).toString());
        try {
            this.a.a(i);
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.DrawerController", "Error setting scrim color", e);
        }
    }
}
