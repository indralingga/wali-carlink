package com.google.android.apps.auto.sdk.vanagon;

/* JADX INFO: loaded from: classes2.dex */
public class PhoneSysUiClient {
    public static final int FACET_HOME = 1;
    public static final int FACET_MAPS = 4;
    public static final int FACET_MEDIA = 2;
    public static final int FACET_OTHER = 5;
    public static final int FACET_PHONE = 3;
    public static final int FACET_UNKNOWN = 0;
    public static java.lang.String sTestOnlyPackageNameOverride = null;
    public static java.lang.String sTestOnlySystemUIClassName = null;
    public static boolean sTestOnlyUseThreadClassLoader = false;
    private android.app.Activity a;
    private java.lang.Object b;
    private java.lang.Class<?> c;
    private java.lang.Class<?> d;
    private java.lang.reflect.Method e;
    private java.lang.reflect.Method f;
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
    private java.lang.reflect.Method v;
    private java.lang.reflect.Method w;
    private com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.AndroidAutoStateCallback x;
    private final android.content.BroadcastReceiver y = new com.google.android.apps.auto.sdk.vanagon.c(this);

    public interface AndroidAutoStateCallback {
        void onEnterPhoneMode();

        void onExitPhoneMode();
    }

    public interface ScreenshotProvider {

        public interface OnCompleteListener {
            void onScreenshotComplete(android.graphics.Bitmap bitmap);
        }

        void getScreenshot(com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.ScreenshotProvider.OnCompleteListener onCompleteListener);
    }

    public PhoneSysUiClient(android.app.Activity activity) {
        this.a = activity;
    }

    private final android.view.ViewGroup a() {
        android.view.ViewGroup activityRootView = getActivityRootView();
        if (this.b != null) {
            throw new java.lang.IllegalStateException("Install can only be called once.");
        }
        java.lang.Object objB = b();
        this.b = objB;
        if (objB == null) {
            a("CarModeSysUI could not be created. fallback to regular Android system UI");
            return activityRootView;
        }
        a(this.e, true);
        return (android.view.ViewGroup) a(this.o, new java.lang.Object[0]);
    }

    private final java.lang.Object a(java.lang.reflect.Method method, java.lang.Object... objArr) {
        if (method == null) {
            android.util.Log.d("GH.PhoneSysUiClient", "Method is not loaded. no op and return null.");
            return null;
        }
        if (c()) {
            try {
                return method.invoke(this.b, objArr);
            } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.reflect.InvocationTargetException e) {
                a(e);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static java.lang.RuntimeException a(java.lang.Exception exc) {
        java.lang.String strValueOf = java.lang.String.valueOf(exc.toString());
        android.util.Log.e("GH.PhoneSysUiClient", strValueOf.length() != 0 ? "PhoneSysUiClient failure: ".concat(strValueOf) : new java.lang.String("PhoneSysUiClient failure: "));
        if (exc instanceof java.lang.reflect.InvocationTargetException) {
            java.lang.String strValueOf2 = java.lang.String.valueOf(((java.lang.reflect.InvocationTargetException) exc).getCause());
            android.util.Log.e("GH.PhoneSysUiClient", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 32).append("Invocation exception caused by: ").append(strValueOf2).toString());
        }
        java.lang.String strValueOf3 = java.lang.String.valueOf(exc.toString());
        throw new java.lang.IllegalStateException(strValueOf3.length() != 0 ? "Fatal failure interacting with VnClient: ".concat(strValueOf3) : new java.lang.String("Fatal failure interacting with VnClient: "));
    }

    private static java.lang.String a(android.content.Context context) {
        java.lang.String str = sTestOnlyPackageNameOverride;
        return str != null ? str : com.google.android.gms.car.g.a(context);
    }

    private static void a(java.lang.String str) {
        if (android.util.Log.isLoggable("GH.PhoneSysUiClient", 2)) {
            android.util.Log.v("GH.PhoneSysUiClient", str);
        }
    }

    private final java.lang.Object b() {
        try {
            android.content.Context contextCreatePackageContext = this.a.createPackageContext(a(this.a), 3);
            java.lang.ClassLoader classLoader = contextCreatePackageContext.getClassLoader();
            if (sTestOnlyUseThreadClassLoader) {
                classLoader = java.lang.Thread.currentThread().getContextClassLoader();
            }
            try {
                java.lang.String str = sTestOnlySystemUIClassName;
                if (str == null) {
                    str = "com.google.android.gearhead.vanagon.thirdparty.CarModeSysUI";
                }
                java.lang.Class<?> clsLoadClass = classLoader.loadClass(str);
                try {
                    this.e = clsLoadClass.getMethod("onCreate", java.lang.Boolean.TYPE);
                    this.f = clsLoadClass.getMethod("onDestroy", new java.lang.Class[0]);
                    this.g = clsLoadClass.getMethod("onStart", new java.lang.Class[0]);
                    this.h = clsLoadClass.getMethod("onStop", new java.lang.Class[0]);
                    this.i = clsLoadClass.getMethod("onResume", new java.lang.Class[0]);
                    this.l = clsLoadClass.getMethod("onWindowFocusChanged", java.lang.Boolean.TYPE);
                    this.k = clsLoadClass.getMethod("onConfigurationChanged", android.content.res.Configuration.class);
                    this.j = clsLoadClass.getMethod("onPause", new java.lang.Class[0]);
                    this.n = clsLoadClass.getMethod("getSystemUIView", new java.lang.Class[0]);
                    this.o = clsLoadClass.getMethod("getAppRootViewGroup", new java.lang.Class[0]);
                    this.m = clsLoadClass.getMethod("setEnabled", java.lang.Boolean.TYPE);
                    this.p = clsLoadClass.getMethod("setSystemUiVisibility", java.lang.Integer.TYPE);
                    this.q = clsLoadClass.getMethod("showDownButton", java.lang.Boolean.TYPE);
                    this.s = clsLoadClass.getMethod("showFacetNavigation", java.lang.Boolean.TYPE);
                    this.t = clsLoadClass.getMethod("showFacetNavigation", java.lang.Boolean.TYPE, java.lang.Integer.TYPE, java.lang.Integer.TYPE);
                    this.r = clsLoadClass.getMethod("setSystemUiFlagLightStatusBar", java.lang.Boolean.TYPE);
                    this.u = clsLoadClass.getMethod("setPrettyImmersiveStickyTransitions", java.lang.Boolean.TYPE);
                    try {
                        this.v = clsLoadClass.getMethod("suppressHomeButtonExit", java.lang.Boolean.TYPE);
                        this.c = classLoader.loadClass("com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient$ScreenshotProvider");
                        this.d = classLoader.loadClass("com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient$ScreenshotProvider$OnCompleteListener");
                        this.w = clsLoadClass.getMethod("setScreenshotProvider", this.c);
                    } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException e) {
                        android.util.Log.w("GH.PhoneSysUiClient", "Optional method is not loaded.", e);
                    }
                    try {
                        return clsLoadClass.getDeclaredConstructor(android.content.Context.class, android.content.Context.class).newInstance(this.a, contextCreatePackageContext);
                    } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.InstantiationException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException e2) {
                        android.util.Log.e("GH.PhoneSysUiClient", "Could not construct control.");
                        throw a(e2);
                    }
                } catch (java.lang.Exception e3) {
                    android.util.Log.e("GH.PhoneSysUiClient", "Could not retrieve all required methods.");
                    throw a(e3);
                }
            } catch (java.lang.ClassNotFoundException unused) {
                android.util.Log.e("GH.PhoneSysUiClient", "Could not find CarModeSysUI. Extremely old Android Auto?");
                return null;
            }
        } catch (android.content.pm.PackageManager.NameNotFoundException | java.lang.IllegalStateException unused2) {
            a("Android Auto package not found.");
            return null;
        }
    }

    private static void b(java.lang.String str) {
        if (android.util.Log.isLoggable("GH.PhoneSysUiClient", 3)) {
            android.util.Log.d("GH.PhoneSysUiClient", str);
        }
    }

    private final boolean c() {
        if (this.b == null) {
            a("SystemUI not installed");
        }
        return this.b != null;
    }

    public static boolean isAndroidAutoRunning(android.content.Context context) {
        java.lang.String str;
        if (((android.app.UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 3) {
            android.content.pm.ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(new android.content.Intent("android.intent.action.MAIN").addCategory("android.intent.category.CAR_DOCK"), 0);
            if (resolveInfoResolveActivity == null || resolveInfoResolveActivity.activityInfo == null) {
                str = "No car dock app installed.";
            } else {
                java.lang.String strValueOf = java.lang.String.valueOf(resolveInfoResolveActivity.activityInfo.toString());
                b(strValueOf.length() != 0 ? "activityInfo: ".concat(strValueOf) : new java.lang.String("activityInfo: "));
                java.lang.String strValueOf2 = java.lang.String.valueOf(resolveInfoResolveActivity.activityInfo.packageName);
                b(strValueOf2.length() != 0 ? "packageName: ".concat(strValueOf2) : new java.lang.String("packageName: "));
                if (a(context).equals(resolveInfoResolveActivity.activityInfo.packageName)) {
                    return true;
                }
                str = "Non-vanagon car dock app installed.";
            }
            b(str);
        }
        return false;
    }

    public android.view.ViewGroup getActivityRootView() {
        return (android.view.ViewGroup) this.a.findViewById(android.R.id.content);
    }

    public android.view.View getSystemRoot() {
        a("getSystemRoot()");
        return (android.view.View) a(this.n, new java.lang.Object[0]);
    }

    public void onConfigurationChanged(android.content.res.Configuration configuration) {
        a("onConfigurationChanged");
        a(this.k, configuration);
    }

    public android.view.ViewGroup onCreate(boolean z) {
        a("onCreate");
        return !z ? getActivityRootView() : a();
    }

    public void onDestroy() {
        a("onDestroy");
        a(this.f, new java.lang.Object[0]);
    }

    public void onPause() {
        a("onPause");
        a(this.j, new java.lang.Object[0]);
    }

    public void onResume() {
        a("onResume");
        a(this.i, new java.lang.Object[0]);
    }

    public void onStart() {
        a("onStart");
        a(this.g, new java.lang.Object[0]);
    }

    public void onStop() {
        a("onStop");
        a(this.h, new java.lang.Object[0]);
    }

    public void onWindowFocusChanged(boolean z) {
        a(new java.lang.StringBuilder(27).append("onWindowFocusChanged: ").append(z).toString());
        a(this.l, java.lang.Boolean.valueOf(z));
    }

    public void setAndroidAutoStateListener(com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.AndroidAutoStateCallback androidAutoStateCallback) {
        if (this.x == null && androidAutoStateCallback != null) {
            android.content.IntentFilter intentFilter = new android.content.IntentFilter();
            intentFilter.addAction(android.app.UiModeManager.ACTION_ENTER_CAR_MODE);
            intentFilter.addAction(android.app.UiModeManager.ACTION_EXIT_CAR_MODE);
            this.a.registerReceiver(this.y, intentFilter);
        }
        if (this.x != null && androidAutoStateCallback == null) {
            this.a.unregisterReceiver(this.y);
        }
        this.x = androidAutoStateCallback;
    }

    public void setEnabled(boolean z) {
        a(new java.lang.StringBuilder(17).append("setEnabled: ").append(z).toString());
        if (!c() && z) {
            a();
        }
        if (c()) {
            a(this.m, java.lang.Boolean.valueOf(z));
        }
    }

    public void setPrettyImmersiveStickyTransitions(boolean z) {
        a(new java.lang.StringBuilder(42).append("setPrettyImmersiveStickyTransitions: ").append(z).toString());
        a(this.u, java.lang.Boolean.valueOf(z));
    }

    public void setScreenshotProvider(com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.ScreenshotProvider screenshotProvider) {
        java.lang.String strValueOf = java.lang.String.valueOf(screenshotProvider);
        a(new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 23).append("setScreenshotProvider: ").append(strValueOf).toString());
        java.lang.Class<?> cls = this.c;
        if (cls == null || this.d == null) {
            android.util.Log.d("GH.PhoneSysUiClient", "Method is not loaded. no op and return.");
            return;
        }
        java.lang.reflect.Method method = this.w;
        java.lang.ClassLoader classLoader = cls.getClassLoader();
        java.lang.Class<?> cls2 = this.c;
        a(method, java.lang.reflect.Proxy.newProxyInstance(classLoader, new java.lang.Class[]{cls2}, new com.google.android.apps.auto.sdk.vanagon.a(this, screenshotProvider)));
    }

    public void setSystemUiVisibility(int i) {
        a(new java.lang.StringBuilder(34).append("setSystemUiVisibility: ").append(i).toString());
        a(this.p, java.lang.Integer.valueOf(i));
    }

    public void setTintStatusBarIcons(boolean z) {
        a(new java.lang.StringBuilder(28).append("setTintStatusBarIcons: ").append(z).toString());
        a(this.r, java.lang.Boolean.valueOf(z));
    }

    @java.lang.Deprecated
    public void showDownButton(boolean z) {
        a("showDownButton()");
        a(this.q, java.lang.Boolean.valueOf(z));
    }

    @java.lang.Deprecated
    public void showFacetNavigation(boolean z) {
        a("showFacetNavigation()");
        a(this.s, java.lang.Boolean.valueOf(z));
    }

    @java.lang.Deprecated
    public void showFacetNavigation(boolean z, int i, int i2) {
        a("showFacetNavigation()");
        a(this.t, java.lang.Boolean.valueOf(z), java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(i2));
    }

    public void suppressHomeButtonExit(boolean z) {
        a(new java.lang.StringBuilder(29).append("suppressHomeButtonExit: ").append(z).toString());
        a(this.v, java.lang.Boolean.valueOf(z));
    }
}
