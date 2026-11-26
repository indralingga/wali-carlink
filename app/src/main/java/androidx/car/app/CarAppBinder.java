package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
final class CarAppBinder extends androidx.car.app.ICarApp.Stub {
    private androidx.car.app.Session mCurrentSession;
    private final androidx.car.app.SessionInfo mCurrentSessionInfo;
    private androidx.car.app.HandshakeInfo mHandshakeInfo;
    private androidx.car.app.validation.HostValidator mHostValidator;
    private androidx.car.app.CarAppService mService;

    androidx.car.app.Session getCurrentSession() {
        return this.mCurrentSession;
    }

    androidx.car.app.SessionInfo getCurrentSessionInfo() {
        return this.mCurrentSessionInfo;
    }

    androidx.car.app.HandshakeInfo getHandshakeInfo() {
        return this.mHandshakeInfo;
    }

    CarAppBinder(androidx.car.app.CarAppService carAppService, androidx.car.app.SessionInfo sessionInfo) {
        this.mService = carAppService;
        this.mCurrentSessionInfo = sessionInfo;
    }

    void destroy() {
        onDestroyLifecycle();
        this.mCurrentSession = null;
        this.mHostValidator = null;
        this.mHandshakeInfo = null;
        this.mService = null;
    }

    void onDestroyLifecycle() {
        androidx.car.app.Session session = this.mCurrentSession;
        if (session != null) {
            session.handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_DESTROY);
        }
        this.mCurrentSession = null;
    }

    @Override // androidx.car.app.ICarApp
    public void onAppCreate(final androidx.car.app.ICarHost iCarHost, final android.content.Intent intent, final android.content.res.Configuration configuration, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "onAppCreate intent: " + intent);
        }
        androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onAppCreate", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.CarAppBinder$$ExternalSyntheticLambda1
            @Override // androidx.car.app.utils.RemoteUtils.HostCall
            public final java.lang.Object dispatch() {
                return this.f$0.m12lambda$onAppCreate$0$androidxcarappCarAppBinder(iCarHost, configuration, intent);
            }
        });
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "onAppCreate completed");
        }
    }

    /* JADX INFO: renamed from: lambda$onAppCreate$0$androidx-car-app-CarAppBinder, reason: not valid java name */
    /* synthetic */ java.lang.Object m12lambda$onAppCreate$0$androidxcarappCarAppBinder(androidx.car.app.ICarHost iCarHost, android.content.res.Configuration configuration, android.content.Intent intent) throws androidx.car.app.serialization.BundlerException {
        androidx.car.app.CarAppService carAppService = (androidx.car.app.CarAppService) java.util.Objects.requireNonNull(this.mService);
        androidx.car.app.Session sessionOnCreateSession = this.mCurrentSession;
        if (sessionOnCreateSession == null || sessionOnCreateSession.getLifecycle().getState() == androidx.lifecycle.Lifecycle.State.DESTROYED) {
            sessionOnCreateSession = carAppService.onCreateSession((androidx.car.app.SessionInfo) java.util.Objects.requireNonNull(this.mCurrentSessionInfo));
            this.mCurrentSession = sessionOnCreateSession;
        }
        sessionOnCreateSession.configure(carAppService, (androidx.car.app.HandshakeInfo) java.util.Objects.requireNonNull(getHandshakeInfo()), (androidx.car.app.HostInfo) java.util.Objects.requireNonNull(carAppService.getHostInfo()), iCarHost, configuration);
        androidx.lifecycle.LifecycleRegistry lifecycleRegistry = (androidx.lifecycle.LifecycleRegistry) sessionOnCreateSession.getLifecycle();
        androidx.lifecycle.Lifecycle.State state = lifecycleRegistry.getState();
        int size = ((androidx.car.app.ScreenManager) sessionOnCreateSession.getCarContext().getCarService(androidx.car.app.ScreenManager.class)).getScreenStackInternal().size();
        if (state.isAtLeast(androidx.lifecycle.Lifecycle.State.CREATED) && size >= 1) {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "onAppCreate the app was already created");
            }
            onNewIntentInternal(sessionOnCreateSession, intent);
            return null;
        }
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "onAppCreate the app was not yet created or the screen stack was empty state: " + lifecycleRegistry.getState() + ", stack size: " + size);
        }
        sessionOnCreateSession.handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_CREATE);
        ((androidx.car.app.ScreenManager) sessionOnCreateSession.getCarContext().getCarService(androidx.car.app.ScreenManager.class)).push(sessionOnCreateSession.onCreateScreen(intent));
        return null;
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStart(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(getCurrentLifecycle(), iOnDoneCallback, "onAppStart", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.CarAppBinder$$ExternalSyntheticLambda3
            @Override // androidx.car.app.utils.RemoteUtils.HostCall
            public final java.lang.Object dispatch() {
                return this.f$0.m15lambda$onAppStart$1$androidxcarappCarAppBinder();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onAppStart$1$androidx-car-app-CarAppBinder, reason: not valid java name */
    /* synthetic */ java.lang.Object m15lambda$onAppStart$1$androidxcarappCarAppBinder() throws androidx.car.app.serialization.BundlerException {
        ((androidx.car.app.Session) java.util.Objects.requireNonNull(this.mCurrentSession)).handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_START);
        return null;
    }

    @Override // androidx.car.app.ICarApp
    public void onAppResume(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(getCurrentLifecycle(), iOnDoneCallback, "onAppResume", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.CarAppBinder$$ExternalSyntheticLambda0
            @Override // androidx.car.app.utils.RemoteUtils.HostCall
            public final java.lang.Object dispatch() {
                return this.f$0.m14lambda$onAppResume$2$androidxcarappCarAppBinder();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onAppResume$2$androidx-car-app-CarAppBinder, reason: not valid java name */
    /* synthetic */ java.lang.Object m14lambda$onAppResume$2$androidxcarappCarAppBinder() throws androidx.car.app.serialization.BundlerException {
        ((androidx.car.app.Session) java.util.Objects.requireNonNull(this.mCurrentSession)).handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME);
        return null;
    }

    @Override // androidx.car.app.ICarApp
    public void onAppPause(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(getCurrentLifecycle(), iOnDoneCallback, "onAppPause", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.CarAppBinder$$ExternalSyntheticLambda5
            @Override // androidx.car.app.utils.RemoteUtils.HostCall
            public final java.lang.Object dispatch() {
                return this.f$0.m13lambda$onAppPause$3$androidxcarappCarAppBinder();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onAppPause$3$androidx-car-app-CarAppBinder, reason: not valid java name */
    /* synthetic */ java.lang.Object m13lambda$onAppPause$3$androidxcarappCarAppBinder() throws androidx.car.app.serialization.BundlerException {
        ((androidx.car.app.Session) java.util.Objects.requireNonNull(this.mCurrentSession)).handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_PAUSE);
        return null;
    }

    @Override // androidx.car.app.ICarApp
    public void onAppStop(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(getCurrentLifecycle(), iOnDoneCallback, "onAppStop", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.CarAppBinder$$ExternalSyntheticLambda2
            @Override // androidx.car.app.utils.RemoteUtils.HostCall
            public final java.lang.Object dispatch() {
                return this.f$0.m16lambda$onAppStop$4$androidxcarappCarAppBinder();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onAppStop$4$androidx-car-app-CarAppBinder, reason: not valid java name */
    /* synthetic */ java.lang.Object m16lambda$onAppStop$4$androidxcarappCarAppBinder() throws androidx.car.app.serialization.BundlerException {
        ((androidx.car.app.Session) java.util.Objects.requireNonNull(this.mCurrentSession)).handleLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_STOP);
        return null;
    }

    @Override // androidx.car.app.ICarApp
    public void onNewIntent(final android.content.Intent intent, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(getCurrentLifecycle(), iOnDoneCallback, "onNewIntent", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.CarAppBinder$$ExternalSyntheticLambda4
            @Override // androidx.car.app.utils.RemoteUtils.HostCall
            public final java.lang.Object dispatch() {
                return this.f$0.m18lambda$onNewIntent$5$androidxcarappCarAppBinder(intent);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onNewIntent$5$androidx-car-app-CarAppBinder, reason: not valid java name */
    /* synthetic */ java.lang.Object m18lambda$onNewIntent$5$androidxcarappCarAppBinder(android.content.Intent intent) throws androidx.car.app.serialization.BundlerException {
        onNewIntentInternal((androidx.car.app.Session) java.util.Objects.requireNonNull(this.mCurrentSession), intent);
        return null;
    }

    @Override // androidx.car.app.ICarApp
    public void onConfigurationChanged(final android.content.res.Configuration configuration, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(getCurrentLifecycle(), iOnDoneCallback, "onConfigurationChanged", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.CarAppBinder$$ExternalSyntheticLambda6
            @Override // androidx.car.app.utils.RemoteUtils.HostCall
            public final java.lang.Object dispatch() {
                return this.f$0.m17lambda$onConfigurationChanged$6$androidxcarappCarAppBinder(configuration);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onConfigurationChanged$6$androidx-car-app-CarAppBinder, reason: not valid java name */
    /* synthetic */ java.lang.Object m17lambda$onConfigurationChanged$6$androidxcarappCarAppBinder(android.content.res.Configuration configuration) throws androidx.car.app.serialization.BundlerException {
        onConfigurationChangedInternal((androidx.car.app.Session) java.util.Objects.requireNonNull(this.mCurrentSession), configuration);
        return null;
    }

    @Override // androidx.car.app.ICarApp
    public void getManager(final java.lang.String str, final androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.utils.ThreadUtils.runOnMain(new java.lang.Runnable() { // from class: androidx.car.app.CarAppBinder$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m11lambda$getManager$7$androidxcarappCarAppBinder(str, iOnDoneCallback);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$getManager$7$androidx-car-app-CarAppBinder, reason: not valid java name */
    /* synthetic */ void m11lambda$getManager$7$androidxcarappCarAppBinder(java.lang.String str, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.Session session = (androidx.car.app.Session) java.util.Objects.requireNonNull(this.mCurrentSession);
        str.hashCode();
        if (str.equals(androidx.car.app.CarContext.APP_SERVICE)) {
            androidx.car.app.utils.RemoteUtils.sendSuccessResponseToHost(iOnDoneCallback, "getManager", ((androidx.car.app.AppManager) session.getCarContext().getCarService(androidx.car.app.AppManager.class)).getIInterface());
        } else if (str.equals("navigation")) {
            androidx.car.app.utils.RemoteUtils.sendSuccessResponseToHost(iOnDoneCallback, "getManager", ((androidx.car.app.navigation.NavigationManager) session.getCarContext().getCarService(androidx.car.app.navigation.NavigationManager.class)).getIInterface());
        } else {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG, str + "%s is not a valid manager");
            androidx.car.app.utils.RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, "getManager", new java.security.InvalidParameterException(str + " is not a valid manager type"));
        }
    }

    @Override // androidx.car.app.ICarApp
    public void getAppInfo(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        try {
            androidx.car.app.utils.RemoteUtils.sendSuccessResponseToHost(iOnDoneCallback, "getAppInfo", ((androidx.car.app.CarAppService) java.util.Objects.requireNonNull(this.mService)).getAppInfo());
        } catch (java.lang.IllegalArgumentException e) {
            androidx.car.app.utils.RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, "getAppInfo", e);
        }
    }

    @Override // androidx.car.app.ICarApp
    public void onHandshakeCompleted(androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
        androidx.car.app.CarAppService carAppService = (androidx.car.app.CarAppService) java.util.Objects.requireNonNull(this.mService);
        try {
            androidx.car.app.HandshakeInfo handshakeInfo = (androidx.car.app.HandshakeInfo) bundleable.get();
            java.lang.String hostPackageName = handshakeInfo.getHostPackageName();
            int callingUid = android.os.Binder.getCallingUid();
            androidx.car.app.HostInfo hostInfo = new androidx.car.app.HostInfo(hostPackageName, callingUid);
            if (!getHostValidator().isValidHost(hostInfo)) {
                androidx.car.app.utils.RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, "onHandshakeCompleted", new java.lang.IllegalArgumentException("Unknown host '" + hostPackageName + "', uid:" + callingUid));
                return;
            }
            androidx.car.app.AppInfo appInfo = carAppService.getAppInfo();
            int minCarAppApiLevel = appInfo.getMinCarAppApiLevel();
            int latestCarAppApiLevel = appInfo.getLatestCarAppApiLevel();
            int hostCarAppApiLevel = handshakeInfo.getHostCarAppApiLevel();
            if (minCarAppApiLevel > hostCarAppApiLevel) {
                androidx.car.app.utils.RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, "onHandshakeCompleted", new java.lang.IllegalArgumentException("Host API level (" + hostCarAppApiLevel + ") is less than the app's min API level (" + minCarAppApiLevel + ")"));
            } else {
                if (latestCarAppApiLevel < hostCarAppApiLevel) {
                    androidx.car.app.utils.RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, "onHandshakeCompleted", new java.lang.IllegalArgumentException("Host API level (" + hostCarAppApiLevel + ") is greater than the app's max API level (" + latestCarAppApiLevel + ")"));
                    return;
                }
                carAppService.setHostInfo(hostInfo);
                this.mHandshakeInfo = handshakeInfo;
                androidx.car.app.utils.RemoteUtils.sendSuccessResponseToHost(iOnDoneCallback, "onHandshakeCompleted", null);
            }
        } catch (androidx.car.app.serialization.BundlerException | java.lang.IllegalArgumentException e) {
            carAppService.setHostInfo(null);
            androidx.car.app.utils.RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, "onHandshakeCompleted", e);
        }
    }

    private androidx.lifecycle.Lifecycle getCurrentLifecycle() {
        androidx.car.app.Session session = this.mCurrentSession;
        if (session == null) {
            return null;
        }
        return session.getLifecycle();
    }

    private androidx.car.app.validation.HostValidator getHostValidator() {
        if (this.mHostValidator == null) {
            this.mHostValidator = ((androidx.car.app.CarAppService) java.util.Objects.requireNonNull(this.mService)).createHostValidator();
        }
        return this.mHostValidator;
    }

    private void onNewIntentInternal(androidx.car.app.Session session, android.content.Intent intent) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        session.onNewIntent(intent);
    }

    private void onConfigurationChangedInternal(androidx.car.app.Session session, android.content.res.Configuration configuration) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "onCarConfigurationChanged configuration: " + configuration);
        }
        session.onCarConfigurationChangedInternal(configuration);
    }

    void onAutoDriveEnabled() {
        androidx.car.app.Session session = this.mCurrentSession;
        if (session != null) {
            ((androidx.car.app.navigation.NavigationManager) session.getCarContext().getCarService(androidx.car.app.navigation.NavigationManager.class)).onAutoDriveEnabled();
        }
    }

    void setHandshakeInfo(androidx.car.app.HandshakeInfo handshakeInfo) {
        int hostCarAppApiLevel = handshakeInfo.getHostCarAppApiLevel();
        if (!androidx.car.app.versioning.CarAppApiLevels.isValid(hostCarAppApiLevel)) {
            throw new java.lang.IllegalArgumentException("Invalid Car App API level received: " + hostCarAppApiLevel);
        }
        this.mHandshakeInfo = handshakeInfo;
    }
}
