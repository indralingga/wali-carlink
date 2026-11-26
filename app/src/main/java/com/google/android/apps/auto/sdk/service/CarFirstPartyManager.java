package com.google.android.apps.auto.sdk.service;

/* JADX INFO: loaded from: classes2.dex */
public interface CarFirstPartyManager {
    public static final java.lang.String SERVICE_NAME = "car_1p";

    public interface ScreenshotResultCallback {
        void onScreenshotResult(android.graphics.Bitmap bitmap);
    }

    void captureScreenshot(com.google.android.apps.auto.sdk.service.CarFirstPartyManager.ScreenshotResultCallback screenshotResultCallback) throws android.support.car.CarNotConnectedException;

    void startCarActivity(android.content.Intent intent) throws android.support.car.CarNotConnectedException;
}
