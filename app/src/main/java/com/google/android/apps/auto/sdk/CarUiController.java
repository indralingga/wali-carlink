package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class CarUiController extends com.google.android.apps.auto.sdk.ac {
    private com.google.android.apps.auto.sdk.StatusBarController b;
    private com.google.android.apps.auto.sdk.DrawerController c;
    private com.google.android.apps.auto.sdk.MenuController d;
    private com.google.android.apps.auto.sdk.SearchController e;
    private int f;
    private java.lang.reflect.Method g;
    private java.lang.reflect.Method h;
    private java.lang.reflect.Method i;
    private java.lang.reflect.Method j;
    private java.lang.reflect.Method k;
    private java.lang.reflect.Method l;
    private java.lang.reflect.Method m;
    private java.lang.reflect.Method n;
    private java.lang.reflect.Method o;
    private java.lang.reflect.Method p;
    private java.lang.reflect.Method q;
    private java.lang.reflect.Method r;
    private java.lang.reflect.Method s;
    private java.lang.reflect.Method t;
    private java.lang.reflect.Method u;

    public CarUiController(com.google.android.apps.auto.sdk.ad adVar, com.google.android.gms.car.input.InputManager inputManager, android.view.LayoutInflater.Factory factory, com.google.android.gms.car.CarInfoManager.CarInfo carInfo) {
        com.google.android.apps.auto.sdk.t uVar;
        com.google.android.apps.auto.sdk.m nVar;
        com.google.android.apps.auto.sdk.e fVar;
        com.google.android.apps.auto.sdk.i jVar;
        super(adVar, "com.google.android.gearhead.appdecor.CarUiEntry", adVar.b(), adVar.a(), factory);
        this.f = ((java.lang.Integer) a(this.m, new java.lang.Object[0])).intValue();
        android.os.IBinder iBinder = (android.os.IBinder) a(this.p, new java.lang.Object[0]);
        com.google.android.apps.auto.sdk.q sVar = null;
        if (iBinder == null) {
            uVar = null;
        } else {
            android.os.IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.auto.sdk.IStatusBarController");
            uVar = iInterfaceQueryLocalInterface instanceof com.google.android.apps.auto.sdk.t ? (com.google.android.apps.auto.sdk.t) iInterfaceQueryLocalInterface : new com.google.android.apps.auto.sdk.u(iBinder);
        }
        this.b = new com.google.android.apps.auto.sdk.StatusBarController(uVar, carInfo);
        android.os.IBinder iBinder2 = (android.os.IBinder) a(this.r, new java.lang.Object[0]);
        if (iBinder2 == null) {
            nVar = null;
        } else {
            android.os.IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.apps.auto.sdk.IMenuController");
            nVar = iInterfaceQueryLocalInterface2 instanceof com.google.android.apps.auto.sdk.m ? (com.google.android.apps.auto.sdk.m) iInterfaceQueryLocalInterface2 : new com.google.android.apps.auto.sdk.n(iBinder2);
        }
        this.d = new com.google.android.apps.auto.sdk.MenuController(adVar.b(), nVar);
        android.os.IBinder iBinder3 = (android.os.IBinder) a(this.q, new java.lang.Object[0]);
        if (iBinder3 == null) {
            fVar = null;
        } else {
            android.os.IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.apps.auto.sdk.IDrawerController");
            fVar = iInterfaceQueryLocalInterface3 instanceof com.google.android.apps.auto.sdk.e ? (com.google.android.apps.auto.sdk.e) iInterfaceQueryLocalInterface3 : new com.google.android.apps.auto.sdk.f(iBinder3);
        }
        this.c = new com.google.android.apps.auto.sdk.DrawerController(fVar, this.d);
        android.os.IBinder iBinder4 = (android.os.IBinder) a(this.s, new java.lang.Object[0]);
        if (iBinder4 == null) {
            jVar = null;
        } else {
            android.os.IInterface iInterfaceQueryLocalInterface4 = iBinder4.queryLocalInterface("com.google.android.apps.auto.sdk.IImeController");
            jVar = iInterfaceQueryLocalInterface4 instanceof com.google.android.apps.auto.sdk.i ? (com.google.android.apps.auto.sdk.i) iInterfaceQueryLocalInterface4 : new com.google.android.apps.auto.sdk.j(iBinder4);
        }
        new com.google.android.apps.auto.sdk.v(jVar, inputManager, this);
        android.os.IBinder iBinder5 = (android.os.IBinder) a(this.t, new java.lang.Object[0]);
        if (iBinder5 != null) {
            android.os.IInterface iInterfaceQueryLocalInterface5 = iBinder5.queryLocalInterface("com.google.android.apps.auto.sdk.ISearchController");
            sVar = iInterfaceQueryLocalInterface5 instanceof com.google.android.apps.auto.sdk.q ? (com.google.android.apps.auto.sdk.q) iInterfaceQueryLocalInterface5 : new com.google.android.apps.auto.sdk.s(iBinder5);
        }
        this.e = new com.google.android.apps.auto.sdk.SearchController(sVar);
    }

    final android.view.inputmethod.InputConnection a(android.view.inputmethod.EditorInfo editorInfo) {
        return (android.view.inputmethod.InputConnection) a(this.u, editorInfo);
    }

    public final void a() {
        a(this.g, new java.lang.Object[0]);
    }

    public final void a(android.content.Intent intent) {
        a(this.o, intent);
    }

    public final void a(android.content.res.Configuration configuration) {
        a(this.l, configuration);
    }

    public final void a(android.os.Bundle bundle) {
        a(this.j, bundle);
        this.d.a(bundle);
    }

    final void a(android.os.IBinder iBinder) {
        a(this.i, iBinder);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.apps.auto.sdk.ac
    protected final void a(java.lang.reflect.Method[] methodArr) {
        android.util.Log.d("CSL.CarUiController", java.lang.String.format("Initializing %s", this.a));
        for (java.lang.reflect.Method method : methodArr) {
            if (java.lang.reflect.Modifier.isPublic(method.getModifiers())) {
                java.lang.String name = method.getName();
                name.hashCode();
                byte b = -1;
                switch (name.hashCode()) {
                    case -2094893759:
                        if (name.equals("startCarActivity")) {
                            b = 0;
                        }
                        break;
                    case -1491459488:
                        if (name.equals("onSaveInstanceState")) {
                            b = 1;
                        }
                        break;
                    case -1336895037:
                        if (name.equals("onStart")) {
                            b = 2;
                        }
                        break;
                    case -1186339443:
                        if (name.equals("onRestoreInstanceState")) {
                            b = 3;
                        }
                        break;
                    case -1012956543:
                        if (name.equals("onStop")) {
                            b = 4;
                        }
                        break;
                    case -369900066:
                        if (name.equals("requestXRayScan")) {
                            b = 5;
                        }
                        break;
                    case 727922513:
                        if (name.equals("getMenuController")) {
                            b = 6;
                        }
                        break;
                    case 808969955:
                        if (name.equals("getDrawerController")) {
                            b = 7;
                        }
                        break;
                    case 852203143:
                        if (name.equals("getImeController")) {
                            b = 8;
                        }
                        break;
                    case 983415097:
                        if (name.equals("getContentContainerId")) {
                            b = 9;
                        }
                        break;
                    case 1272509941:
                        if (name.equals("getAppLayout")) {
                            b = 10;
                        }
                        break;
                    case 1321081562:
                        if (name.equals("getSearchController")) {
                            b = com.google.common.base.Ascii.VT;
                        }
                        break;
                    case 1356972381:
                        if (name.equals("onConfigurationChanged")) {
                            b = com.google.common.base.Ascii.FF;
                        }
                        break;
                    case 1861367303:
                        if (name.equals("getStatusBarController")) {
                            b = com.google.common.base.Ascii.CR;
                        }
                        break;
                    case 2060811692:
                        if (name.equals("createInputConnection")) {
                            b = com.google.common.base.Ascii.SO;
                        }
                        break;
                }
                switch (b) {
                    case 0:
                        this.o = method;
                        break;
                    case 1:
                        this.k = method;
                        break;
                    case 2:
                        this.g = method;
                        break;
                    case 3:
                        this.j = method;
                        break;
                    case 4:
                        this.h = method;
                        break;
                    case 5:
                        this.i = method;
                        break;
                    case 6:
                        this.r = method;
                        break;
                    case 7:
                        this.q = method;
                        break;
                    case 8:
                        this.s = method;
                        break;
                    case 9:
                        this.m = method;
                        break;
                    case 10:
                        this.n = method;
                        break;
                    case 11:
                        this.t = method;
                        break;
                    case 12:
                        this.l = method;
                        break;
                    case 13:
                        this.p = method;
                        break;
                    case 14:
                        this.u = method;
                        break;
                    default:
                        android.util.Log.w("CSL.CarUiController", java.lang.String.format("Unmapped public method %s", method.getName()));
                        android.util.Log.d("CSL.CarUiController", java.lang.String.format("Annotations for %s", method.getName()));
                        for (java.lang.annotation.Annotation annotation : method.getAnnotations()) {
                            android.util.Log.d("CSL.CarUiController", annotation.toString());
                        }
                        break;
                }
            }
        }
    }

    public final void b() {
        a(this.h, new java.lang.Object[0]);
    }

    public final void b(android.os.Bundle bundle) {
        a(this.k, bundle);
        com.google.android.apps.auto.sdk.MenuController menuController = this.d;
        int[] iArr = new int[menuController.d.size()];
        for (int i = 0; i < menuController.d.size(); i++) {
            iArr[i] = menuController.d.get(i).intValue();
        }
        bundle.putIntArray("com.google.android.apps.auto.sdk.MenuController.KEY_SUBMENU_PATH", iArr);
    }

    public final int c() {
        return this.f;
    }

    public final android.view.View d() {
        return (android.view.View) a(this.n, new java.lang.Object[0]);
    }

    public com.google.android.apps.auto.sdk.DrawerController getDrawerController() {
        return this.c;
    }

    public com.google.android.apps.auto.sdk.MenuController getMenuController() {
        return this.d;
    }

    public com.google.android.apps.auto.sdk.SearchController getSearchController() {
        return this.e;
    }

    public com.google.android.apps.auto.sdk.StatusBarController getStatusBarController() {
        return this.b;
    }
}
