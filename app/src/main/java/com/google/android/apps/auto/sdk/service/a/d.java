package com.google.android.apps.auto.sdk.service.a;

/* JADX INFO: loaded from: classes2.dex */
final class d implements com.google.android.gms.car.CarFirstPartyManager.ScreenshotResultCallback {
    private /* synthetic */ com.google.android.apps.auto.sdk.service.CarFirstPartyManager.ScreenshotResultCallback a;

    d(com.google.android.apps.auto.sdk.service.CarFirstPartyManager.ScreenshotResultCallback screenshotResultCallback) {
        this.a = screenshotResultCallback;
    }

    @Override // com.google.android.gms.car.CarFirstPartyManager.ScreenshotResultCallback
    public final void onScreeshotResult(android.graphics.Bitmap bitmap) {
        this.a.onScreenshotResult(bitmap);
    }
}
