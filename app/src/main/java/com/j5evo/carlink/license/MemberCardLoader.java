package com.j5evo.carlink.license;

/* JADX INFO: compiled from: MemberCardLoader.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JP\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u0016H\u0003J\u0016\u0010\u0019\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0012J\u0081\u0001\u0010\u001b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\f0\u00162!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\f0\u00162!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\f0\u0016H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\""}, d2 = {"Lcom/j5evo/carlink/license/MemberCardLoader;", "", "()V", "mainHandler", "Landroid/os/Handler;", "okHttpClient", "Lokhttp3/OkHttpClient;", "getOkHttpClient", "()Lokhttp3/OkHttpClient;", "okHttpClient$delegate", "Lkotlin/Lazy;", "generateViaBackgroundWebView", "", "context", "Landroid/content/Context;", "container", "Landroid/view/ViewGroup;", "lookupQuery", "", "cacheFile", "Ljava/io/File;", "onReady", "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "onError", "getCachedCardFile", "memberId", "loadCard", "onLoading", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, androidx.core.app.NotificationCompat.CATEGORY_STATUS, "bitmap", "message", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MemberCardLoader {
    public static final com.j5evo.carlink.license.MemberCardLoader INSTANCE = new com.j5evo.carlink.license.MemberCardLoader();
    private static final android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());

    /* JADX INFO: renamed from: okHttpClient$delegate, reason: from kotlin metadata */
    private static final kotlin.Lazy okHttpClient = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0<okhttp3.OkHttpClient>() { // from class: com.j5evo.carlink.license.MemberCardLoader$okHttpClient$2
        @Override // kotlin.jvm.functions.Function0
        public final okhttp3.OkHttpClient invoke() {
            return new okhttp3.OkHttpClient();
        }
    });
    public static final int $stable = 8;

    private MemberCardLoader() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final okhttp3.OkHttpClient getOkHttpClient() {
        return (okhttp3.OkHttpClient) okHttpClient.getValue();
    }

    public final java.io.File getCachedCardFile(android.content.Context context, java.lang.String memberId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(memberId, "memberId");
        java.io.File file = new java.io.File(context.getFilesDir(), "member_cards");
        if (!file.exists()) {
            file.mkdirs();
        }
        return new java.io.File(file, "card_" + memberId + ".png");
    }

    public final void loadCard(android.content.Context context, android.view.ViewGroup container, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onLoading, kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> onReady, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onError) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onLoading, "onLoading");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onReady, "onReady");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onError, "onError");
        java.lang.String string = kotlin.text.StringsKt.trim((java.lang.CharSequence) com.j5evo.carlink.license.LicenseManager.INSTANCE.getUserPhone(context)).toString();
        if (string.length() == 0) {
            onError.invoke("Belum ada lisensi aktif.");
            return;
        }
        java.lang.String strReplace = new kotlin.text.Regex("[^0-9]").replace(string, "");
        if (kotlin.text.StringsKt.startsWith$default(strReplace, "62", false, 2, (java.lang.Object) null)) {
            java.lang.String strSubstring = strReplace.substring(2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strReplace = "0" + strSubstring;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strReplace, com.j5evo.carlink.license.LicenseManager.ADMIN_PHONE)) {
            try {
                android.graphics.Bitmap bitmapDecodeResource = android.graphics.BitmapFactory.decodeResource(context.getResources(), com.j5evo.carlink.R.drawable.img_member_card_ghany);
                if (bitmapDecodeResource != null) {
                    onReady.invoke(bitmapDecodeResource);
                    return;
                }
            } catch (java.lang.Exception unused) {
            }
        }
        onLoading.invoke("Memeriksa profil anggota...");
        com.j5evo.carlink.license.LicenseManager.INSTANCE.fetchMemberProfile(strReplace, new com.j5evo.carlink.license.MemberCardLoader.AnonymousClass1(onError, context, onReady, onLoading, container, strReplace));
    }

    /* JADX INFO: renamed from: com.j5evo.carlink.license.MemberCardLoader$loadCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: MemberCardLoader.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "", "success", "", "memberJson", "Lorg/json/JSONObject;", "error", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    static final class AnonymousClass1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3<java.lang.Boolean, org.json.JSONObject, java.lang.String, kotlin.Unit> {
        final /* synthetic */ android.view.ViewGroup $container;
        final /* synthetic */ android.content.Context $context;
        final /* synthetic */ java.lang.String $normPhone;
        final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> $onError;
        final /* synthetic */ kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> $onLoading;
        final /* synthetic */ kotlin.jvm.functions.Function1<android.graphics.Bitmap, kotlin.Unit> $onReady;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, android.content.Context context, kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> function2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function3, android.view.ViewGroup viewGroup, java.lang.String str) {
            super(3);
            this.$onError = function1;
            this.$context = context;
            this.$onReady = function2;
            this.$onLoading = function3;
            this.$container = viewGroup;
            this.$normPhone = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, org.json.JSONObject jSONObject, java.lang.String str) {
            invoke(bool.booleanValue(), jSONObject, str);
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(boolean z, org.json.JSONObject jSONObject, java.lang.String str) {
            android.graphics.Bitmap bitmapDecodeResource;
            if (!z || jSONObject == null) {
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.$onError;
                if (str == null) {
                    str = "Nomor HP belum terdaftar di carlink.almazindonesia.id";
                }
                function1.invoke(str);
                return;
            }
            java.lang.String strOptString = jSONObject.optString("id", "");
            java.lang.String strOptString2 = jSONObject.optString("plateNumber", "");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            final java.lang.String string = kotlin.text.StringsKt.trim((java.lang.CharSequence) strOptString2).toString();
            if (kotlin.jvm.internal.Intrinsics.areEqual(strOptString, "J5EVO-202606-0002") && (bitmapDecodeResource = android.graphics.BitmapFactory.decodeResource(this.$context.getResources(), com.j5evo.carlink.R.drawable.img_member_card_ghany)) != null) {
                this.$onReady.invoke(bitmapDecodeResource);
                return;
            }
            com.j5evo.carlink.license.MemberCardLoader memberCardLoader = com.j5evo.carlink.license.MemberCardLoader.INSTANCE;
            android.content.Context context = this.$context;
            kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
            final java.io.File cachedCardFile = memberCardLoader.getCachedCardFile(context, strOptString);
            if (cachedCardFile.exists() && cachedCardFile.length() > android.support.v4.media.session.PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) {
                try {
                    android.graphics.Bitmap bitmapDecodeFile = android.graphics.BitmapFactory.decodeFile(cachedCardFile.getAbsolutePath());
                    if (bitmapDecodeFile != null) {
                        this.$onReady.invoke(bitmapDecodeFile);
                        return;
                    }
                } catch (java.lang.Exception unused) {
                }
            }
            this.$onLoading.invoke("Menghubungi carlink.almazindonesia.id...");
            final java.lang.String str2 = "https://carlink.almazindonesia.id/cards/" + strOptString + ".png";
            final kotlin.jvm.functions.Function1<android.graphics.Bitmap, kotlin.Unit> function2 = this.$onReady;
            final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function3 = this.$onLoading;
            final android.content.Context context2 = this.$context;
            final android.view.ViewGroup viewGroup = this.$container;
            final java.lang.String str3 = this.$normPhone;
            final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function4 = this.$onError;
            new java.lang.Thread(new java.lang.Runnable() { // from class: com.j5evo.carlink.license.MemberCardLoader$loadCard$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.license.MemberCardLoader.AnonymousClass1.invoke$lambda$2(str2, cachedCardFile, function2, function3, context2, viewGroup, string, str3, function4);
                }
            }).start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(java.lang.String serverCardUrl, final java.io.File cacheFile, final kotlin.jvm.functions.Function1 onReady, final kotlin.jvm.functions.Function1 onLoading, final android.content.Context context, final android.view.ViewGroup container, final java.lang.String plateNumber, final java.lang.String normPhone, final kotlin.jvm.functions.Function1 onError) {
            final android.graphics.Bitmap bitmapDecodeByteArray;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serverCardUrl, "$serverCardUrl");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cacheFile, "$cacheFile");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onReady, "$onReady");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onLoading, "$onLoading");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "$context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "$container");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(plateNumber, "$plateNumber");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(normPhone, "$normPhone");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onError, "$onError");
            try {
                okhttp3.Response responseExecute = com.j5evo.carlink.license.MemberCardLoader.INSTANCE.getOkHttpClient().newCall(new okhttp3.Request.Builder().url(serverCardUrl).build()).execute();
                if (responseExecute.isSuccessful()) {
                    okhttp3.ResponseBody responseBodyBody = responseExecute.body();
                    byte[] bArrBytes = responseBodyBody != null ? responseBodyBody.bytes() : null;
                    if (bArrBytes != null && bArrBytes.length > 2048 && (bitmapDecodeByteArray = android.graphics.BitmapFactory.decodeByteArray(bArrBytes, 0, bArrBytes.length)) != null) {
                        kotlin.io.FilesKt.writeBytes(cacheFile, bArrBytes);
                        com.j5evo.carlink.license.MemberCardLoader.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.license.MemberCardLoader$loadCard$1$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.j5evo.carlink.license.MemberCardLoader.AnonymousClass1.invoke$lambda$2$lambda$0(onReady, bitmapDecodeByteArray);
                            }
                        });
                        return;
                    }
                }
            } catch (java.lang.Exception unused) {
            }
            com.j5evo.carlink.license.MemberCardLoader.mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.license.MemberCardLoader$loadCard$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.license.MemberCardLoader.AnonymousClass1.invoke$lambda$2$lambda$1(onLoading, context, container, plateNumber, normPhone, cacheFile, onReady, onError);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2$lambda$0(kotlin.jvm.functions.Function1 onReady, android.graphics.Bitmap bitmap) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onReady, "$onReady");
            kotlin.jvm.internal.Intrinsics.checkNotNull(bitmap);
            onReady.invoke(bitmap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2$lambda$1(kotlin.jvm.functions.Function1 onLoading, android.content.Context context, android.view.ViewGroup container, java.lang.String plateNumber, java.lang.String normPhone, java.io.File cacheFile, kotlin.jvm.functions.Function1 onReady, kotlin.jvm.functions.Function1 onError) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onLoading, "$onLoading");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "$context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "$container");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(plateNumber, "$plateNumber");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(normPhone, "$normPhone");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cacheFile, "$cacheFile");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onReady, "$onReady");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onError, "$onError");
            onLoading.invoke("Menyiapkan kartu digital...");
            com.j5evo.carlink.license.MemberCardLoader.INSTANCE.generateViaBackgroundWebView(context, container, plateNumber.length() > 0 ? plateNumber : normPhone, cacheFile, onReady, onError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void generateViaBackgroundWebView(android.content.Context context, final android.view.ViewGroup container, java.lang.String lookupQuery, java.io.File cacheFile, kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> onReady, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onError) {
        final kotlin.jvm.internal.Ref.BooleanRef booleanRef = new kotlin.jvm.internal.Ref.BooleanRef();
        final android.webkit.WebView webView = new android.webkit.WebView(context);
        java.lang.Runnable runnable = new java.lang.Runnable() { // from class: com.j5evo.carlink.license.MemberCardLoader$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.license.MemberCardLoader.generateViaBackgroundWebView$lambda$2(booleanRef, onError, container, webView);
            }
        };
        mainHandler.postDelayed(runnable, 15000L);
        webView.setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, -1));
        webView.setAlpha(0.0f);
        webView.setVisibility(4);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setLoadsImagesAutomatically(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.getSettings().setMixedContentMode(0);
        webView.getSettings().setUserAgentString("Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36 WALICarLink");
        webView.addJavascriptInterface(new com.j5evo.carlink.license.MemberCardLoader$generateViaBackgroundWebView$1$1(booleanRef, runnable, cacheFile, onReady, container, webView, onError), "AndroidCardBridge");
        webView.setWebViewClient(new android.webkit.WebViewClient() { // from class: com.j5evo.carlink.license.MemberCardLoader$generateViaBackgroundWebView$1$2
            @Override // android.webkit.WebViewClient
            public void onPageFinished(android.webkit.WebView view, java.lang.String url) {
                super.onPageFinished(view, url);
                if (booleanRef.element) {
                    return;
                }
                webView.evaluateJavascript("(function() {\n    if (window.__cardBridgeInjected) return;\n    window.__cardBridgeInjected = true;\n\n    var origClick = HTMLAnchorElement.prototype.click;\n    HTMLAnchorElement.prototype.click = function() {\n        try {\n            if (this.href && this.href.startsWith(\"data:image\")) {\n                if (window.AndroidCardBridge && window.AndroidCardBridge.onCardBase64Received) {\n                    window.AndroidCardBridge.onCardBase64Received(this.href);\n                }\n            }\n        } catch(e) {}\n        return origClick.apply(this, arguments);\n    };\n\n    var pollCount = 0;\n    var interval = setInterval(function() {\n        pollCount++;\n        var card = document.getElementById(\"premium-member-card\");\n        var btn = Array.from(document.querySelectorAll(\"button\")).find(function(b) {\n            return b.textContent && b.textContent.includes(\"Unduh Kartu\");\n        });\n\n        if (card && btn) {\n            clearInterval(interval);\n            btn.click();\n        } else if (pollCount > 35) {\n            clearInterval(interval);\n        }\n    }, 350);\n})();", null);
            }
        });
        container.addView(webView);
        webView.loadUrl("https://carlink.almazindonesia.id/profil?lookup=" + android.net.Uri.encode(lookupQuery));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateViaBackgroundWebView$cleanup(final android.view.ViewGroup viewGroup, final android.webkit.WebView webView) {
        try {
            mainHandler.post(new java.lang.Runnable() { // from class: com.j5evo.carlink.license.MemberCardLoader$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    com.j5evo.carlink.license.MemberCardLoader.generateViaBackgroundWebView$cleanup$lambda$1(viewGroup, webView);
                }
            });
        } catch (java.lang.Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateViaBackgroundWebView$cleanup$lambda$1(android.view.ViewGroup container, android.webkit.WebView webView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "$container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webView, "$webView");
        container.removeView(webView);
        webView.stopLoading();
        webView.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void generateViaBackgroundWebView$lambda$2(kotlin.jvm.internal.Ref.BooleanRef isFinished, kotlin.jvm.functions.Function1 onError, android.view.ViewGroup container, android.webkit.WebView webView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isFinished, "$isFinished");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onError, "$onError");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(container, "$container");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webView, "$webView");
        if (isFinished.element) {
            return;
        }
        isFinished.element = true;
        generateViaBackgroundWebView$cleanup(container, webView);
        onError.invoke("Waktu habis saat membuat kartu. Silakan coba lagi.");
    }
}
