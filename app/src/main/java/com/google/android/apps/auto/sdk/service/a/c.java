package com.google.android.apps.auto.sdk.service.a;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements com.google.android.apps.auto.sdk.service.CarFirstPartyManager {
    private final com.google.android.gms.car.CarFirstPartyManager a;

    public c(com.google.android.gms.car.CarFirstPartyManager carFirstPartyManager) {
        this.a = carFirstPartyManager;
    }

    @Override // com.google.android.apps.auto.sdk.service.CarFirstPartyManager
    public final void captureScreenshot(com.google.android.apps.auto.sdk.service.CarFirstPartyManager.ScreenshotResultCallback screenshotResultCallback) throws android.support.car.CarNotConnectedException {
        if (screenshotResultCallback == null) {
            return;
        }
        try {
            this.a.captureScreenshot(new com.google.android.apps.auto.sdk.service.a.d(screenshotResultCallback));
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // com.google.android.apps.auto.sdk.service.CarFirstPartyManager
    public final void startCarActivity(android.content.Intent intent) throws android.support.car.CarNotConnectedException {
        try {
            this.a.startCarActivity(intent);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }
}
