package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarFirstPartyManager {

    public interface CarActivityStartListener {
        void onActivityStarted(android.content.Intent intent);

        void onNewActivityRequest(android.content.Intent intent);
    }

    public interface ScreenshotResultCallback {
        void onScreeshotResult(android.graphics.Bitmap bitmap);
    }

    void captureScreenshot(com.google.android.gms.car.CarFirstPartyManager.ScreenshotResultCallback screenshotResultCallback) throws com.google.android.gms.car.CarNotConnectedException;

    boolean getBooleanCarServiceSetting(java.lang.String str, boolean z) throws com.google.android.gms.car.CarNotConnectedException;

    java.lang.String getStringCarServiceSetting(java.lang.String str, java.lang.String str2) throws com.google.android.gms.car.CarNotConnectedException;

    java.util.Set<java.lang.String> getStringSetCarServiceSetting(java.lang.String str, java.util.Set<java.lang.String> set) throws com.google.android.gms.car.CarNotConnectedException;

    void logFacetChange(int i, java.lang.String str) throws com.google.android.gms.car.CarNotConnectedException;

    java.util.List<android.content.pm.ResolveInfo> queryAllowedProjectionServices(android.content.Intent intent);

    void registerCarActivityStartListener(com.google.android.gms.car.CarFirstPartyManager.CarActivityStartListener carActivityStartListener) throws com.google.android.gms.car.CarNotConnectedException;

    void setBooleanCarServiceSetting(java.lang.String str, boolean z) throws com.google.android.gms.car.CarNotConnectedException;

    void setStringCarServiceSetting(java.lang.String str, java.lang.String str2) throws com.google.android.gms.car.CarNotConnectedException;

    void setStringSetCarServiceSetting(java.lang.String str, java.util.Set<java.lang.String> set) throws com.google.android.gms.car.CarNotConnectedException;

    void startCarActivity(android.content.Intent intent) throws com.google.android.gms.car.CarNotConnectedException;

    void unregisterCarActivityStartListener(com.google.android.gms.car.CarFirstPartyManager.CarActivityStartListener carActivityStartListener);
}
