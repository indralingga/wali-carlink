package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class CarActivity extends com.google.android.gms.car.e {
    private com.google.android.apps.auto.sdk.CarUiController d;
    private com.google.android.apps.auto.sdk.ad e;
    private com.google.android.apps.auto.sdk.SupportLibViewLoader f;
    private android.view.ViewGroup g;

    @Override // com.google.android.gms.car.c
    public android.view.View findViewById(int i) {
        return super.findViewById(i);
    }

    public com.google.android.apps.auto.sdk.CarUiController getCarUiController() {
        return this.d;
    }

    @Override // com.google.android.gms.car.c
    public android.content.Intent getIntent() {
        return super.getIntent();
    }

    @Override // com.google.android.gms.car.c
    public android.view.LayoutInflater getLayoutInflater() {
        return super.getLayoutInflater();
    }

    @Override // com.google.android.gms.car.e
    public androidx.fragment.app.FragmentManager getSupportFragmentManager() {
        return super.getSupportFragmentManager();
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onAccessibilityScanRequested(android.os.IBinder iBinder) {
        this.d.a(iBinder);
    }

    @Override // com.google.android.gms.car.e, com.google.android.gms.car.c
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.google.android.gms.car.e, com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onConfigurationChanged(android.content.res.Configuration configuration) {
        super.onConfigurationChanged(configuration);
        java.lang.String strValueOf = java.lang.String.valueOf(configuration);
        android.util.Log.d("CSL.CarActivity", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 23).append("onConfigurationChanged ").append(strValueOf).toString());
        getResources().getConfiguration().updateFrom(configuration);
        this.d.a(getResources().getConfiguration());
    }

    @Override // com.google.android.gms.car.e, com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onCreate(android.os.Bundle bundle) {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfoLoadCarInfo;
        super.onCreate(bundle);
        this.e = new com.google.android.apps.auto.sdk.ad(getBaseContext());
        this.f = new com.google.android.apps.auto.sdk.SupportLibViewLoader();
        try {
            carInfoLoadCarInfo = ((com.google.android.gms.car.CarInfoManager) a(android.support.car.Car.INFO_SERVICE)).loadCarInfo();
        } catch (com.google.android.gms.car.CarNotConnectedException | com.google.android.gms.car.CarNotSupportedException e) {
            android.util.Log.w("CSL.CarActivity", "Unable to get car info", e);
            carInfoLoadCarInfo = null;
        }
        com.google.android.apps.auto.sdk.CarUiController carUiController = new com.google.android.apps.auto.sdk.CarUiController(this.e, a(), this.f, carInfoLoadCarInfo);
        this.d = carUiController;
        super.setContentView(carUiController.d());
        this.g = (android.view.ViewGroup) findViewById(this.d.c());
    }

    @Override // com.google.android.gms.car.e, com.google.android.gms.car.c, android.view.LayoutInflater.Factory
    public android.view.View onCreateView(java.lang.String str, android.content.Context context, android.util.AttributeSet attributeSet) {
        android.view.View viewOnCreateView = this.f.onCreateView(str, context, attributeSet);
        return viewOnCreateView != null ? viewOnCreateView : super.onCreateView(str, context, attributeSet);
    }

    @Override // com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onRestoreInstanceState(android.os.Bundle bundle) {
        android.os.Bundle bundle2 = bundle.getBundle("android:viewHierarchyState");
        if (bundle2 != null) {
            bundle2.setClassLoader(this.e.a().getClassLoader());
        }
        super.onRestoreInstanceState(bundle);
        this.d.a(bundle);
    }

    @Override // com.google.android.gms.car.e, com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.d.b(bundle);
    }

    @Override // com.google.android.gms.car.e, com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onStart() {
        super.onStart();
        this.d.a();
    }

    @Override // com.google.android.gms.car.e, com.google.android.gms.car.c, com.google.android.gms.car.CarActivityHost.HostedCarActivity
    public void onStop() {
        super.onStop();
        this.d.b();
    }

    @Override // com.google.android.gms.car.c
    public void setContentView(int i) {
        this.g.removeAllViews();
        getLayoutInflater().inflate(i, this.g, true);
    }

    @Override // com.google.android.gms.car.c
    public void setContentView(android.view.View view) {
        this.g.removeAllViews();
        this.g.addView(view);
    }

    @Override // com.google.android.gms.car.c
    public void setIgnoreConfigChanges(int i) {
        super.setIgnoreConfigChanges(i);
    }

    @Override // com.google.android.gms.car.c
    public void setIntent(android.content.Intent intent) {
        super.setIntent(intent);
    }

    public void startCarActivity(android.content.Intent intent) {
        intent.putExtra("android.intent.extra.PACKAGE_NAME", getBaseContext().getPackageName());
        this.d.a(intent);
    }
}
