package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarActivityServiceProxy {

    public interface ServiceCallbacks {
        java.lang.Class<? extends com.google.android.gms.car.CarActivityHost.HostedCarActivity> getCarActivity();

        int getHandledConfigChanges();
    }

    void dump(java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr);

    java.lang.Object getActivityInstance();

    android.os.IBinder onBind(android.content.Intent intent);

    void onConfigurationChanged(android.content.res.Configuration configuration);

    void onCreate(android.app.Service service, com.google.android.gms.car.CarActivityServiceProxy.ServiceCallbacks serviceCallbacks);

    void onDestroy();

    void onLowMemory();

    boolean onUnbind(android.content.Intent intent);

    void relinquishVideoFocus();

    void requestVideoFocus();

    void setCrashReportingEnabled(boolean z);
}
