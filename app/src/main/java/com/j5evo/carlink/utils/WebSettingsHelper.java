package com.j5evo.carlink.utils;

/* JADX INFO: compiled from: WebSettingsHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/j5evo/carlink/utils/WebSettingsHelper;", "", "()V", "DESKTOP_USER_AGENT", "", "MOBILE_USER_AGENT", "applyOptimizedSettings", "", "webView", "Landroid/webkit/WebView;", "isDesktop", "", "sanitizeUrl", "input", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WebSettingsHelper {
    public static final int $stable = 0;
    public static final java.lang.String DESKTOP_USER_AGENT = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
    public static final com.j5evo.carlink.utils.WebSettingsHelper INSTANCE = new com.j5evo.carlink.utils.WebSettingsHelper();
    public static final java.lang.String MOBILE_USER_AGENT = "Mozilla/5.0 (Linux; Android 14; Mobile; rv:122.0) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Mobile Safari/537.36";

    private WebSettingsHelper() {
    }

    public static /* synthetic */ void applyOptimizedSettings$default(com.j5evo.carlink.utils.WebSettingsHelper webSettingsHelper, android.webkit.WebView webView, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        webSettingsHelper.applyOptimizedSettings(webView, z);
    }

    public final void applyOptimizedSettings(android.webkit.WebView webView, boolean isDesktop) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webView, "webView");
        android.webkit.WebSettings settings = webView.getSettings();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setCacheMode(-1);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUserAgentString(isDesktop ? DESKTOP_USER_AGENT : MOBILE_USER_AGENT);
        settings.setMixedContentMode(0);
        android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
        cookieManager.setAcceptThirdPartyCookies(webView, true);
        try {
            cookieManager.setCookie("https://www.youtube.com", "PREF=f6=400; domain=.youtube.com; path=/");
            cookieManager.setCookie("https://m.youtube.com", "PREF=f6=400; domain=.youtube.com; path=/");
        } catch (java.lang.Exception unused) {
        }
        webView.setLayerType(2, null);
        webView.setBackgroundColor(android.graphics.Color.parseColor("#101518"));
        webView.setScrollbarFadingEnabled(true);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
    }

    public final java.lang.String sanitizeUrl(java.lang.String input) throws java.io.UnsupportedEncodingException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        java.lang.String string = kotlin.text.StringsKt.trim((java.lang.CharSequence) input).toString();
        java.lang.String str = string;
        if (str.length() == 0) {
            return "https://www.google.com";
        }
        if (kotlin.text.StringsKt.startsWith$default(string, "http://", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(string, "https://", false, 2, (java.lang.Object) null)) {
            return string;
        }
        if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str, (java.lang.CharSequence) ".", false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default((java.lang.CharSequence) str, (java.lang.CharSequence) " ", false, 2, (java.lang.Object) null)) {
            return "https://" + string;
        }
        return "https://www.google.com/search?q=" + java.net.URLEncoder.encode(string, "UTF-8");
    }
}
