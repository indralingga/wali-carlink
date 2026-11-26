package com.google.android.apps.auto.sdk.vanagon;

/* JADX INFO: loaded from: classes2.dex */
final class a implements java.lang.reflect.InvocationHandler {
    final /* synthetic */ com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient a;
    private /* synthetic */ com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.ScreenshotProvider b;

    a(com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient phoneSysUiClient, com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.ScreenshotProvider screenshotProvider) {
        this.a = phoneSysUiClient;
        this.b = screenshotProvider;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) throws java.lang.Throwable {
        java.lang.Class<?>[] parameterTypes = method.getParameterTypes();
        if (method.getName().equals("getScreenshot") && parameterTypes.length == 1 && parameterTypes[0] == this.a.d) {
            this.b.getScreenshot(new com.google.android.apps.auto.sdk.vanagon.b(this, objArr));
            return null;
        }
        java.lang.String strValueOf = java.lang.String.valueOf(method.getName());
        android.util.Log.e("GH.PhoneSysUiClient", strValueOf.length() != 0 ? "Could not invoke this method in screenshotProvider: ".concat(strValueOf) : new java.lang.String("Could not invoke this method in screenshotProvider: "));
        return null;
    }
}
