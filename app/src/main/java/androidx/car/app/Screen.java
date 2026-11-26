package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public abstract class Screen implements androidx.lifecycle.LifecycleOwner {
    private final androidx.car.app.CarContext mCarContext;
    private java.lang.String mMarker;
    private java.lang.Object mResult;
    private androidx.car.app.model.TemplateWrapper mTemplateWrapper;
    private boolean mUseLastTemplateId;
    private final androidx.lifecycle.LifecycleRegistry mLifecycleRegistry = new androidx.lifecycle.LifecycleRegistry(this);
    private androidx.car.app.OnScreenResultListener mOnScreenResultListener = new androidx.car.app.OnScreenResultListener() { // from class: androidx.car.app.Screen$$ExternalSyntheticLambda0
        @Override // androidx.car.app.OnScreenResultListener
        public final void onScreenResult(java.lang.Object obj) {
            androidx.car.app.Screen.lambda$new$0(obj);
        }
    };

    static /* synthetic */ void lambda$new$0(java.lang.Object obj) {
    }

    public final androidx.car.app.CarContext getCarContext() {
        return this.mCarContext;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final androidx.lifecycle.Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public java.lang.String getMarker() {
        return this.mMarker;
    }

    public java.lang.Object getResultInternal() {
        return this.mResult;
    }

    public abstract androidx.car.app.model.Template onGetTemplate();

    public void setMarker(java.lang.String str) {
        this.mMarker = str;
    }

    void setOnScreenResultListener(androidx.car.app.OnScreenResultListener onScreenResultListener) {
        this.mOnScreenResultListener = onScreenResultListener;
    }

    public void setResult(java.lang.Object obj) {
        this.mResult = obj;
    }

    void setUseLastTemplateId(boolean z) {
        this.mUseLastTemplateId = z;
    }

    protected Screen(androidx.car.app.CarContext carContext) {
        this.mCarContext = (androidx.car.app.CarContext) java.util.Objects.requireNonNull(carContext);
    }

    public final void invalidate() {
        if (getLifecycle().getState().isAtLeast(androidx.lifecycle.Lifecycle.State.STARTED)) {
            ((androidx.car.app.AppManager) this.mCarContext.getCarService(androidx.car.app.AppManager.class)).invalidate();
        }
    }

    public final void finish() {
        ((androidx.car.app.ScreenManager) this.mCarContext.getCarService(androidx.car.app.ScreenManager.class)).remove(this);
    }

    public final androidx.car.app.ScreenManager getScreenManager() {
        return (androidx.car.app.ScreenManager) this.mCarContext.getCarService(androidx.car.app.ScreenManager.class);
    }

    public void dispatchLifecycleEvent(final androidx.lifecycle.Lifecycle.Event event) {
        androidx.car.app.utils.ThreadUtils.runOnMain(new java.lang.Runnable() { // from class: androidx.car.app.Screen$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m38lambda$dispatchLifecycleEvent$1$androidxcarappScreen(event);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$dispatchLifecycleEvent$1$androidx-car-app-Screen, reason: not valid java name */
    /* synthetic */ void m38lambda$dispatchLifecycleEvent$1$androidxcarappScreen(androidx.lifecycle.Lifecycle.Event event) {
        if (this.mLifecycleRegistry.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.INITIALIZED)) {
            if (event == androidx.lifecycle.Lifecycle.Event.ON_DESTROY) {
                this.mOnScreenResultListener.onScreenResult(this.mResult);
            }
            this.mLifecycleRegistry.handleLifecycleEvent(event);
        }
    }

    androidx.car.app.model.TemplateWrapper getTemplateWrapper() {
        androidx.car.app.model.TemplateWrapper templateWrapperWrap;
        androidx.car.app.model.TemplateWrapper templateWrapper;
        androidx.car.app.model.Template templateOnGetTemplate = onGetTemplate();
        if (this.mUseLastTemplateId && (templateWrapper = this.mTemplateWrapper) != null) {
            templateWrapperWrap = androidx.car.app.model.TemplateWrapper.wrap(templateOnGetTemplate, getLastTemplateInfo(templateWrapper).getTemplateId());
        } else {
            templateWrapperWrap = androidx.car.app.model.TemplateWrapper.wrap(templateOnGetTemplate);
        }
        this.mUseLastTemplateId = false;
        this.mTemplateWrapper = templateWrapperWrap;
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Returning " + templateOnGetTemplate + " from screen " + this);
        }
        return templateWrapperWrap;
    }

    androidx.car.app.model.TemplateInfo getLastTemplateInfo() {
        if (this.mTemplateWrapper == null) {
            this.mTemplateWrapper = androidx.car.app.model.TemplateWrapper.wrap(onGetTemplate());
        }
        return new androidx.car.app.model.TemplateInfo(this.mTemplateWrapper.getTemplate().getClass(), this.mTemplateWrapper.getId());
    }

    private static androidx.car.app.model.TemplateInfo getLastTemplateInfo(androidx.car.app.model.TemplateWrapper templateWrapper) {
        return new androidx.car.app.model.TemplateInfo(templateWrapper.getTemplate().getClass(), templateWrapper.getId());
    }
}
