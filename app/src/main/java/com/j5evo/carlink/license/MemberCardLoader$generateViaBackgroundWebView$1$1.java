package com.j5evo.carlink.license;

/* JADX INFO: compiled from: MemberCardLoader.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"com/j5evo/carlink/license/MemberCardLoader$generateViaBackgroundWebView$1$1", "", "onCardBase64Received", "", "dataUrl", "", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MemberCardLoader$generateViaBackgroundWebView$1$1 {
    final /* synthetic */ java.io.File $cacheFile;
    final /* synthetic */ android.view.ViewGroup $container;
    final /* synthetic */ kotlin.jvm.internal.Ref.BooleanRef $isFinished;
    final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> $onError;
    final /* synthetic */ kotlin.jvm.functions.Function1<android.graphics.Bitmap, kotlin.Unit> $onReady;
    final /* synthetic */ java.lang.Runnable $timeoutRunnable;
    final /* synthetic */ android.webkit.WebView $webView;

    /* JADX WARN: Multi-variable type inference failed */
    MemberCardLoader$generateViaBackgroundWebView$1$1(kotlin.jvm.internal.Ref.BooleanRef booleanRef, java.lang.Runnable runnable, java.io.File file, kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> function1, android.view.ViewGroup viewGroup, android.webkit.WebView webView, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function2) {
        this.$isFinished = booleanRef;
        this.$timeoutRunnable = runnable;
        this.$cacheFile = file;
        this.$onReady = function1;
        this.$container = viewGroup;
        this.$webView = webView;
        this.$onError = function2;
    }

    @android.webkit.JavascriptInterface
    public final void onCardBase64Received(java.lang.String dataUrl) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dataUrl, "dataUrl");
        if (this.$isFinished.element) {
            return;
        }
        this.$isFinished.element = true;
        com.j5evo.carlink.license.MemberCardLoader.mainHandler.removeCallbacks(this.$timeoutRunnable);
        try {
            byte[] bArrDecode = android.util.Base64.decode(kotlin.text.StringsKt.substringAfter$default(dataUrl, "base64,", (java.lang.String) null, 2, (java.lang.Object) null), 0);
            final android.graphics.Bitmap bitmapDecodeByteArray = android.graphics.BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            if (bitmapDecodeByteArray != null) {
                try {
                    java.io.File file = this.$cacheFile;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDecode);
                    kotlin.io.FilesKt.writeBytes(file, bArrDecode);
                } catch (java.lang.Exception unused) {
                }
                android.os.Handler handler = com.j5evo.carlink.license.MemberCardLoader.mainHandler;
                final kotlin.jvm.functions.Function1<android.graphics.Bitmap, kotlin.Unit> function1 = this.$onReady;
                final android.view.ViewGroup viewGroup = this.$container;
                final android.webkit.WebView webView = this.$webView;
                handler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.license.MemberCardLoader$generateViaBackgroundWebView$1$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.j5evo.carlink.license.MemberCardLoader$generateViaBackgroundWebView$1$1.onCardBase64Received$lambda$0(function1, bitmapDecodeByteArray, viewGroup, webView);
                    }
                });
                return;
            }
        } catch (java.lang.Exception unused2) {
        }
        android.os.Handler handler2 = com.j5evo.carlink.license.MemberCardLoader.mainHandler;
        final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function2 = this.$onError;
        final android.view.ViewGroup viewGroup2 = this.$container;
        final android.webkit.WebView webView2 = this.$webView;
        handler2.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.license.MemberCardLoader$generateViaBackgroundWebView$1$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.license.MemberCardLoader$generateViaBackgroundWebView$1$1.onCardBase64Received$lambda$1(function2, viewGroup2, webView2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCardBase64Received$lambda$0(kotlin.jvm.functions.Function1 onReady, android.graphics.Bitmap bitmap, android.view.ViewGroup container, android.webkit.WebView webView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onReady, "$onReady");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "$container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webView, "$webView");
        kotlin.jvm.internal.Intrinsics.checkNotNull(bitmap);
        onReady.invoke(bitmap);
        com.j5evo.carlink.license.MemberCardLoader.generateViaBackgroundWebView$cleanup(container, webView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCardBase64Received$lambda$1(kotlin.jvm.functions.Function1 onError, android.view.ViewGroup container, android.webkit.WebView webView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onError, "$onError");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "$container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webView, "$webView");
        com.j5evo.carlink.license.MemberCardLoader.generateViaBackgroundWebView$cleanup(container, webView);
        onError.invoke("Gagal memproses gambar kartu anggota.");
    }
}
