package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public class c extends android.content.ContextWrapper implements android.view.LayoutInflater.Factory, com.google.android.gms.car.CarActivityHost.HostedCarActivity {
    private com.google.android.gms.car.CarActivityHost a;
    private boolean b;

    public c() {
        super(null);
    }

    public final com.google.android.gms.car.input.InputManager a() {
        return this.a.getInputManager();
    }

    public final java.lang.Object a(java.lang.String str) throws com.google.android.gms.car.CarNotSupportedException, com.google.android.gms.car.CarNotConnectedException {
        return this.a.getCarManager(str);
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void attach(com.google.android.gms.car.CarActivityHost carActivityHost) {
        if (android.util.Log.isLoggable("CAR.PROJECTION", 2)) {
            android.util.Log.v("CAR.PROJECTION", new java.lang.StringBuilder(24).append("Context DPI: ").append(getResources().getConfiguration().densityDpi).toString());
        }
        this.a = carActivityHost;
    }

    public final boolean b() {
        com.google.android.gms.car.CarActivityHost carActivityHost = this.a;
        if (carActivityHost != null) {
            return carActivityHost.isFinishing();
        }
        return true;
    }

    public final android.view.Window c() {
        return this.a.getWindow();
    }

    public final java.lang.Object d() {
        return this.a.getNonConfigurationInstance();
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void dump(java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
    }

    public android.view.View findViewById(int i) {
        return this.a.findViewById(i);
    }

    public android.content.Intent getIntent() {
        return this.a.getIntent();
    }

    public android.view.LayoutInflater getLayoutInflater() {
        return this.a.getLayoutInflater();
    }

    public void onAccessibilityScanRequested(android.os.IBinder iBinder) {
    }

    public void onBackPressed() {
        this.b = false;
    }

    public void onConfigurationChanged(android.content.res.Configuration configuration) {
    }

    public void onCreate(android.os.Bundle bundle) {
    }

    public android.view.View onCreateView(java.lang.String str, android.content.Context context, android.util.AttributeSet attributeSet) {
        return null;
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onDestroy() {
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onFrameRateChange(int i) {
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public boolean onKeyDown(int i, android.view.KeyEvent keyEvent) {
        return false;
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public boolean onKeyLongPress(int i, android.view.KeyEvent keyEvent) {
        return false;
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public boolean onKeyUp(int i, android.view.KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        this.b = true;
        onBackPressed();
        return this.b;
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onLowMemory() {
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onNewIntent(android.content.Intent intent) {
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onPause() {
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onPostResume() {
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onPowerStateChange(int i) {
    }

    public void onRestoreInstanceState(android.os.Bundle bundle) {
        this.a.onRestoreInstanceState(bundle);
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onResume() {
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public java.lang.Object onRetainNonConfigurationInstance() {
        return null;
    }

    public void onSaveInstanceState(android.os.Bundle bundle) {
        this.a.onSaveInstanceState(bundle);
    }

    public void onStart() {
    }

    public void onStop() {
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onWindowFocusChanged(boolean z, boolean z2) {
    }

    public void setContentView(int i) {
        this.a.setContentView(i);
    }

    public void setContentView(android.view.View view) {
        this.a.setContentView(view);
    }

    @Override // com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void setContext(android.content.Context context) {
        attachBaseContext(context);
    }

    @java.lang.Deprecated
    public void setIgnoreConfigChanges(int i) {
        this.a.setIgnoreConfigChanges(i);
    }

    public void setIntent(android.content.Intent intent) {
        this.a.setIntent(intent);
    }
}
