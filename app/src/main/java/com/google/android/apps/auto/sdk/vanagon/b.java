package com.google.android.apps.auto.sdk.vanagon;

/* JADX INFO: loaded from: classes2.dex */
final class b implements com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.ScreenshotProvider.OnCompleteListener {
    private /* synthetic */ java.lang.Object[] a;
    private /* synthetic */ com.google.android.apps.auto.sdk.vanagon.a b;

    b(com.google.android.apps.auto.sdk.vanagon.a aVar, java.lang.Object[] objArr) {
        this.b = aVar;
        this.a = objArr;
    }

    @Override // com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.ScreenshotProvider.OnCompleteListener
    public final void onScreenshotComplete(android.graphics.Bitmap bitmap) {
        try {
            this.a[0].getClass().getMethod("onScreenshotComplete", android.graphics.Bitmap.class).invoke(this.a[0], bitmap);
        } catch (java.lang.IllegalAccessException e) {
            e = e;
            com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient phoneSysUiClient = this.b.a;
            com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.a(e);
        } catch (java.lang.IllegalArgumentException e2) {
            e = e2;
            com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient phoneSysUiClient2 = this.b.a;
            com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.a(e);
        } catch (java.lang.NoSuchMethodException unused) {
            android.util.Log.d("GH.PhoneSysUiClient", "Method is not loaded.");
        } catch (java.lang.reflect.InvocationTargetException e3) {
            e = e3;
            com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient phoneSysUiClient3 = this.b.a;
            com.google.android.apps.auto.sdk.vanagon.PhoneSysUiClient.a(e);
        }
    }
}
