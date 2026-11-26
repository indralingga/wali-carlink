package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends android.app.Service implements com.google.android.gms.car.CarActivityServiceProxy.ServiceCallbacks {
    private com.google.android.gms.car.CarActivityServiceProxy a;

    @Override // android.app.Service
    protected void dump(java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        this.a.dump(fileDescriptor, printWriter, strArr);
    }

    public abstract java.lang.Class<? extends com.google.android.gms.car.c> getCarActivity();

    @Override // com.google.android.gms.car.CarActivityServiceProxy.ServiceCallbacks
    public int getHandledConfigChanges() {
        return 0;
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return this.a.onBind(intent);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.a.onConfigurationChanged(configuration);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (this.a == null) {
            try {
                this.a = new com.google.android.gms.car.a().a(this);
            } catch (com.google.android.gms.car.b e) {
                android.util.Log.e("CAR.PROJECTION", "Error loading car activity host", e);
                throw new java.lang.RuntimeException(e);
            }
        }
        this.a.onCreate(this, this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.a.onDestroy();
        super.onDestroy();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onLowMemory() {
        this.a.onLowMemory();
    }

    @Override // android.app.Service
    public boolean onUnbind(android.content.Intent intent) {
        return this.a.onUnbind(intent);
    }
}
