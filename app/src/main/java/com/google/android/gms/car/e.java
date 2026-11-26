package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.google.android.gms.car.c {
    final android.os.Handler a = new com.google.android.gms.car.h(this);
    androidx.fragment.app.FragmentController b;
    boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;

    static {
        androidx.fragment.app.FragmentManager.enableDebugLogging(android.util.Log.isLoggable("CAR.PROJECTION", 2));
    }

    private static java.lang.String a(android.view.View view) {
        java.lang.String resourcePackageName;
        char c;
        java.lang.StringBuilder sb = new java.lang.StringBuilder(128);
        sb.append(view.getClass().getName());
        sb.append('{');
        sb.append(java.lang.Integer.toHexString(java.lang.System.identityHashCode(view)));
        sb.append(' ');
        int visibility = view.getVisibility();
        if (visibility != 0) {
            if (visibility == 4) {
                c = 'I';
            } else if (visibility != 8) {
                sb.append('.');
            } else {
                c = 'G';
            }
            sb.append(c);
        } else {
            sb.append('V');
        }
        sb.append(view.isFocusable() ? 'F' : '.');
        sb.append(view.isEnabled() ? 'E' : '.');
        sb.append(view.willNotDraw() ? '.' : 'D');
        sb.append(view.isHorizontalScrollBarEnabled() ? 'H' : '.');
        sb.append(view.isVerticalScrollBarEnabled() ? 'V' : '.');
        sb.append(view.isClickable() ? 'C' : '.');
        sb.append(view.isLongClickable() ? 'L' : '.');
        sb.append(' ');
        sb.append(view.isFocused() ? 'F' : '.');
        sb.append(view.isSelected() ? 'S' : '.');
        sb.append(view.isPressed() ? 'P' : '.');
        sb.append(' ');
        sb.append(view.getLeft());
        sb.append(',');
        sb.append(view.getTop());
        sb.append('-');
        sb.append(view.getRight());
        sb.append(',');
        sb.append(view.getBottom());
        int id = view.getId();
        if (id != -1) {
            sb.append(" #");
            sb.append(java.lang.Integer.toHexString(id));
            android.content.res.Resources resources = view.getResources();
            if (id != 0 && resources != null) {
                int i = (-16777216) & id;
                if (i == 16777216) {
                    resourcePackageName = "android";
                } else if (i != 2130706432) {
                    try {
                        resourcePackageName = resources.getResourcePackageName(id);
                    } catch (android.content.res.Resources.NotFoundException unused) {
                    }
                } else {
                    resourcePackageName = androidx.car.app.CarContext.APP_SERVICE;
                }
                java.lang.String resourceTypeName = resources.getResourceTypeName(id);
                java.lang.String resourceEntryName = resources.getResourceEntryName(id);
                sb.append(" ");
                sb.append(resourcePackageName);
                sb.append(":");
                sb.append(resourceTypeName);
                sb.append("/");
                sb.append(resourceEntryName);
            }
        }
        sb.append("}");
        return sb.toString();
    }

    private final void a(java.lang.String str, java.io.PrintWriter printWriter, android.view.View view) {
        android.view.ViewGroup viewGroup;
        int childCount;
        printWriter.print(str);
        if (view == null) {
            printWriter.println("null");
            return;
        }
        printWriter.println(a(view));
        if (!(view instanceof android.view.ViewGroup) || (childCount = (viewGroup = (android.view.ViewGroup) view).getChildCount()) <= 0) {
            return;
        }
        java.lang.String strConcat = java.lang.String.valueOf(str).concat("  ");
        for (int i = 0; i < childCount; i++) {
            a(strConcat, printWriter, viewGroup.getChildAt(i));
        }
    }

    public final void a(java.lang.String str, java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(java.lang.Integer.toHexString(java.lang.System.identityHashCode(this)));
        printWriter.println(" State:");
        java.lang.String strConcat = java.lang.String.valueOf(str).concat("  ");
        printWriter.print(strConcat);
        printWriter.print("mCreated=");
        printWriter.print(this.d);
        printWriter.print(" mResumed=");
        printWriter.print(this.e);
        printWriter.print(" mStopped=");
        printWriter.print(this.c);
        printWriter.print(" mReallyStopped=");
        printWriter.println(this.f);
        this.b.dumpLoaders(strConcat, fileDescriptor, printWriter, strArr);
        this.b.getSupportFragmentManager().dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.println("View Hierarchy:");
        a(java.lang.String.valueOf(str).concat("  "), printWriter, c().getDecorView());
    }

    final void a(boolean z) {
        if (this.f) {
            return;
        }
        this.f = true;
        this.g = z;
        this.a.removeMessages(1);
        this.b.doLoaderStop(this.g);
        this.b.dispatchReallyStop();
    }

    public androidx.fragment.app.FragmentManager getSupportFragmentManager() {
        return this.b.getSupportFragmentManager();
    }

    @Override // com.google.android.gms.car.c
    public void onBackPressed() {
        if (this.b.getSupportFragmentManager().popBackStackImmediate()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onConfigurationChanged(android.content.res.Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.b.dispatchConfigurationChanged(configuration);
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onCreate(android.os.Bundle bundle) {
        if (getBaseContext() == null) {
            throw new java.lang.IllegalStateException("Context not attached to CarActivity");
        }
        this.b.attachHost(null);
        if (getLayoutInflater().getFactory() == null) {
            getLayoutInflater().setFactory(this);
        }
        super.onCreate(bundle);
        com.google.android.gms.car.i iVar = (com.google.android.gms.car.i) d();
        if (iVar != null) {
            this.b.restoreLoaderNonConfig(iVar.b);
        }
        if (bundle != null) {
            this.b.restoreAllState(bundle.getParcelable("android:support:fragments"), iVar != null ? iVar.a : null);
        }
        this.b.dispatchCreate();
    }

    @Override // com.google.android.gms.car.c, android.view.LayoutInflater.Factory
    public android.view.View onCreateView(java.lang.String str, android.content.Context context, android.util.AttributeSet attributeSet) {
        android.view.View viewOnCreateView;
        if ("fragment".equals(str) && (viewOnCreateView = this.b.onCreateView(null, str, context, attributeSet)) != null) {
            return viewOnCreateView;
        }
        return super.onCreateView(str, context, attributeSet);
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onDestroy() {
        super.onDestroy();
        a(false);
        this.b.dispatchDestroy();
        this.b.doLoaderDestroy();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onLowMemory() {
        super.onLowMemory();
        this.b.dispatchLowMemory();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
        this.b.noteStateNotSaved();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onPause() {
        super.onPause();
        this.e = false;
        if (this.a.hasMessages(2)) {
            this.a.removeMessages(2);
            this.b.dispatchResume();
        }
        this.b.dispatchPause();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onPostResume() {
        super.onPostResume();
        this.a.removeMessages(2);
        this.b.dispatchResume();
        this.b.execPendingActions();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onResume() {
        super.onResume();
        this.a.sendEmptyMessage(2);
        this.e = true;
        this.b.execPendingActions();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public final java.lang.Object onRetainNonConfigurationInstance() {
        if (this.c) {
            a(true);
        }
        java.util.List<androidx.fragment.app.Fragment> listRetainNonConfig = this.b.retainNonConfig();
        androidx.collection.SimpleArrayMap<java.lang.String, androidx.loader.app.LoaderManager> simpleArrayMapRetainLoaderNonConfig = this.b.retainLoaderNonConfig();
        if (listRetainNonConfig == null && simpleArrayMapRetainLoaderNonConfig == null) {
            return null;
        }
        com.google.android.gms.car.i iVar = new com.google.android.gms.car.i();
        iVar.a = listRetainNonConfig;
        iVar.b = simpleArrayMapRetainLoaderNonConfig;
        return iVar;
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        android.os.Parcelable parcelableSaveAllState = this.b.saveAllState();
        if (parcelableSaveAllState != null) {
            bundle.putParcelable("android:support:fragments", parcelableSaveAllState);
        }
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onStart() {
        super.onStart();
        this.c = false;
        this.f = false;
        this.a.removeMessages(1);
        if (!this.d) {
            this.d = true;
            this.b.dispatchActivityCreated();
        }
        this.b.noteStateNotSaved();
        this.b.execPendingActions();
        this.b.doLoaderStart();
        this.b.dispatchStart();
        this.b.reportLoaderStart();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onStop() {
        super.onStop();
        this.c = true;
        this.a.sendEmptyMessage(1);
        this.b.dispatchStop();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void setContext(android.content.Context context) {
        super.setContext(context);
        this.b = androidx.fragment.app.FragmentController.createController(new com.google.android.gms.car.f(this, this));
    }
}
