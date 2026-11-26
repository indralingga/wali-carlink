package com.j5evo.carlink.car;

/* JADX INFO: compiled from: VideoEnabledWebChromeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0017\u001a\u00020\rJ\b\u0010\u0018\u001a\u00020\u0012H\u0016J\u001a\u0010\u0019\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001c\u0010\u001e\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/j5evo/carlink/car/VideoEnabledWebChromeClient;", "Landroid/webkit/WebChromeClient;", "activityContentView", "Landroid/view/View;", "videoFullscreenContainer", "Landroid/widget/FrameLayout;", "progressBar", "Landroid/widget/ProgressBar;", "(Landroid/view/View;Landroid/widget/FrameLayout;Landroid/widget/ProgressBar;)V", "customView", "customViewCallback", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "<set-?>", "", "isVideoFullscreen", "()Z", "onFullscreenToggled", "Lkotlin/Function1;", "", "getOnFullscreenToggled", "()Lkotlin/jvm/functions/Function1;", "setOnFullscreenToggled", "(Lkotlin/jvm/functions/Function1;)V", "onBackPressed", "onHideCustomView", "onProgressChanged", "view", "Landroid/webkit/WebView;", "newProgress", "", "onShowCustomView", "callback", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VideoEnabledWebChromeClient extends android.webkit.WebChromeClient {
    public static final int $stable = 8;
    private final android.view.View activityContentView;
    private android.view.View customView;
    private android.webkit.WebChromeClient.CustomViewCallback customViewCallback;
    private boolean isVideoFullscreen;
    private kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onFullscreenToggled;
    private final android.widget.ProgressBar progressBar;
    private final android.widget.FrameLayout videoFullscreenContainer;

    public final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> getOnFullscreenToggled() {
        return this.onFullscreenToggled;
    }

    /* JADX INFO: renamed from: isVideoFullscreen, reason: from getter */
    public final boolean getIsVideoFullscreen() {
        return this.isVideoFullscreen;
    }

    public final void setOnFullscreenToggled(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1) {
        this.onFullscreenToggled = function1;
    }

    public /* synthetic */ VideoEnabledWebChromeClient(android.view.View view, android.widget.FrameLayout frameLayout, android.widget.ProgressBar progressBar, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(view, frameLayout, (i & 4) != 0 ? null : progressBar);
    }

    public VideoEnabledWebChromeClient(android.view.View activityContentView, android.widget.FrameLayout videoFullscreenContainer, android.widget.ProgressBar progressBar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activityContentView, "activityContentView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(videoFullscreenContainer, "videoFullscreenContainer");
        this.activityContentView = activityContentView;
        this.videoFullscreenContainer = videoFullscreenContainer;
        this.progressBar = progressBar;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(android.webkit.WebView view, int newProgress) {
        super.onProgressChanged(view, newProgress);
        android.widget.ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            if (newProgress < 100) {
                progressBar.setVisibility(0);
                progressBar.setProgress(newProgress);
            } else {
                progressBar.setVisibility(8);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(android.view.View view, android.webkit.WebChromeClient.CustomViewCallback callback) {
        if (this.customView != null) {
            if (callback != null) {
                callback.onCustomViewHidden();
                return;
            }
            return;
        }
        this.customView = view;
        this.customViewCallback = callback;
        this.isVideoFullscreen = true;
        this.videoFullscreenContainer.removeAllViews();
        this.videoFullscreenContainer.setBackgroundColor(androidx.core.view.ViewCompat.MEASURED_STATE_MASK);
        this.videoFullscreenContainer.setElevation(200.0f);
        this.videoFullscreenContainer.bringToFront();
        if (view != null) {
            view.setBackgroundColor(androidx.core.view.ViewCompat.MEASURED_STATE_MASK);
            this.videoFullscreenContainer.addView(view, new android.view.ViewGroup.LayoutParams(-1, -1));
        }
        this.videoFullscreenContainer.setVisibility(0);
        kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1 = this.onFullscreenToggled;
        if (function1 != null) {
            function1.invoke(true);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        android.view.View view = this.customView;
        if (view == null) {
            return;
        }
        this.videoFullscreenContainer.removeView(view);
        this.videoFullscreenContainer.setVisibility(8);
        this.customView = null;
        android.webkit.WebChromeClient.CustomViewCallback customViewCallback = this.customViewCallback;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        this.customViewCallback = null;
        this.isVideoFullscreen = false;
        kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1 = this.onFullscreenToggled;
        if (function1 != null) {
            function1.invoke(false);
        }
    }

    public final boolean onBackPressed() {
        if (!this.isVideoFullscreen) {
            return false;
        }
        onHideCustomView();
        return true;
    }
}
