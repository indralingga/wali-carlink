package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarActivityHost {

    public interface HostedCarActivity {
        void attach(com.google.android.gms.car.CarActivityHost carActivityHost);

        void dump(java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr);

        void onAccessibilityScanRequested(android.os.IBinder iBinder);

        void onConfigurationChanged(android.content.res.Configuration configuration);

        void onCreate(android.os.Bundle bundle);

        void onDestroy();

        void onFrameRateChange(int i);

        boolean onKeyDown(int i, android.view.KeyEvent keyEvent);

        boolean onKeyLongPress(int i, android.view.KeyEvent keyEvent);

        boolean onKeyUp(int i, android.view.KeyEvent keyEvent);

        void onLowMemory();

        void onNewIntent(android.content.Intent intent);

        void onPause();

        void onPostResume();

        void onPowerStateChange(int i);

        void onRestoreInstanceState(android.os.Bundle bundle);

        void onResume();

        java.lang.Object onRetainNonConfigurationInstance();

        void onSaveInstanceState(android.os.Bundle bundle);

        void onStart();

        void onStop();

        void onWindowFocusChanged(boolean z, boolean z2);

        void setContext(android.content.Context context);
    }

    void enableWindowTransparency();

    android.view.View findViewById(int i);

    void finish();

    java.lang.Object getCarActivityService();

    java.lang.Object getCarManager(java.lang.String str) throws com.google.android.gms.car.CarNotSupportedException, com.google.android.gms.car.CarNotConnectedException;

    com.google.android.gms.car.input.InputManager getInputManager();

    android.content.Intent getIntent();

    android.view.LayoutInflater getLayoutInflater();

    int getMaxFrameRate();

    java.lang.Object getNonConfigurationInstance();

    int getPowerState();

    android.view.Window getWindow();

    boolean hasWindowFocus();

    boolean isFinishing();

    boolean isStopped();

    void onRestoreInstanceState(android.os.Bundle bundle);

    void onSaveInstanceState(android.os.Bundle bundle);

    void setContentView(int i);

    void setContentView(android.view.View view);

    void setContentView(android.view.View view, android.view.ViewGroup.LayoutParams layoutParams);

    void setIgnoreConfigChanges(int i);

    void setIntent(android.content.Intent intent);

    void startCarProjectionActivity(android.content.Intent intent) throws com.google.android.gms.car.CarNotConnectedException;
}
