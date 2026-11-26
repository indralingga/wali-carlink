package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public class CarContext extends android.content.ContextWrapper {
    public static final java.lang.String ACTION_NAVIGATE = "androidx.car.app.action.NAVIGATE";
    public static final java.lang.String APP_SERVICE = "app";
    public static final java.lang.String CAR_SERVICE = "car";

    @androidx.car.app.annotations.RequiresCarApi(2)
    public static final java.lang.String CONSTRAINT_SERVICE = "constraints";
    static final java.lang.String EXTRA_ON_REQUEST_PERMISSIONS_RESULT_LISTENER_KEY = "androidx.car.app.action.EXTRA_ON_REQUEST_PERMISSIONS_RESULT_LISTENER_KEY";
    static final java.lang.String EXTRA_PERMISSIONS_KEY = "androidx.car.app.action.EXTRA_PERMISSIONS_KEY";
    public static final java.lang.String EXTRA_START_CAR_APP_BINDER_KEY = "androidx.car.app.extra.START_CAR_APP_BINDER_KEY";

    @androidx.car.app.annotations.RequiresCarApi(3)
    public static final java.lang.String HARDWARE_SERVICE = "hardware";
    public static final java.lang.String MEDIA_PLAYBACK_SERVICE = "media_playback";
    public static final java.lang.String NAVIGATION_SERVICE = "navigation";
    static final java.lang.String REQUEST_PERMISSIONS_ACTION = "androidx.car.app.action.REQUEST_PERMISSIONS";
    public static final java.lang.String SCREEN_SERVICE = "screen";
    public static final java.lang.String SUGGESTION_SERVICE = "suggestion";
    private int mCarAppApiLevel;
    private final androidx.car.app.HostDispatcher mHostDispatcher;
    private androidx.car.app.HostInfo mHostInfo;
    private final androidx.lifecycle.Lifecycle mLifecycle;
    private final androidx.car.app.managers.ManagerCache mManagers;
    private final androidx.activity.OnBackPressedDispatcher mOnBackPressedDispatcher;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface CarServiceType {
    }

    public androidx.car.app.HostInfo getHostInfo() {
        return this.mHostInfo;
    }

    androidx.car.app.managers.ManagerCache getManagers() {
        return this.mManagers;
    }

    public androidx.activity.OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.mOnBackPressedDispatcher;
    }

    void updateHostInfo(androidx.car.app.HostInfo hostInfo) {
        this.mHostInfo = hostInfo;
    }

    public static androidx.car.app.CarContext create(androidx.lifecycle.Lifecycle lifecycle) {
        return new androidx.car.app.CarContext(lifecycle, new androidx.car.app.HostDispatcher());
    }

    public java.lang.Object getCarService(java.lang.String str) {
        java.util.Objects.requireNonNull(str);
        return this.mManagers.getOrCreate(str);
    }

    public <T> T getCarService(java.lang.Class<T> cls) {
        java.util.Objects.requireNonNull(cls);
        return (T) this.mManagers.getOrCreate(cls);
    }

    public java.lang.String getCarServiceName(java.lang.Class<?> cls) {
        java.util.Objects.requireNonNull(cls);
        return this.mManagers.getName(cls);
    }

    public void startCarApp(final android.content.Intent intent) {
        java.util.Objects.requireNonNull(intent);
        this.mHostDispatcher.dispatch(CAR_SERVICE, "startCarApp", new androidx.car.app.HostCall() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda3
            @Override // androidx.car.app.HostCall
            public final java.lang.Object dispatch(java.lang.Object obj) {
                return androidx.car.app.CarContext.lambda$startCarApp$0(intent, (androidx.car.app.ICarHost) obj);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$startCarApp$0(android.content.Intent intent, androidx.car.app.ICarHost iCarHost) throws android.os.RemoteException {
        iCarHost.startCarApp(intent);
        return null;
    }

    @java.lang.Deprecated
    public static void startCarApp(android.content.Intent intent, final android.content.Intent intent2) {
        java.util.Objects.requireNonNull(intent);
        java.util.Objects.requireNonNull(intent2);
        android.os.Bundle extras = intent.getExtras();
        android.os.IBinder binder = extras != null ? extras.getBinder(EXTRA_START_CAR_APP_BINDER_KEY) : null;
        if (binder == null) {
            throw new java.lang.IllegalArgumentException("Notification intent missing expected extra");
        }
        final androidx.car.app.IStartCarApp iStartCarApp = (androidx.car.app.IStartCarApp) java.util.Objects.requireNonNull(androidx.car.app.IStartCarApp.Stub.asInterface(binder));
        androidx.car.app.utils.RemoteUtils.dispatchCallToHost("startCarApp from notification", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda0
            @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
            public final java.lang.Object call() {
                return androidx.car.app.CarContext.lambda$startCarApp$1(iStartCarApp, intent2);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$startCarApp$1(androidx.car.app.IStartCarApp iStartCarApp, android.content.Intent intent) throws android.os.RemoteException {
        iStartCarApp.startCarApp(intent);
        return null;
    }

    public void finishCarApp() {
        this.mHostDispatcher.dispatch(CAR_SERVICE, "finish", new androidx.car.app.HostCall() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda4
            @Override // androidx.car.app.HostCall
            public final java.lang.Object dispatch(java.lang.Object obj) {
                return androidx.car.app.CarContext.lambda$finishCarApp$2((androidx.car.app.ICarHost) obj);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$finishCarApp$2(androidx.car.app.ICarHost iCarHost) throws android.os.RemoteException {
        iCarHost.finish();
        return null;
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    public void setCarAppResult(int i, android.content.Intent intent) {
        ((androidx.car.app.managers.ResultManager) getCarService(androidx.car.app.managers.ResultManager.class)).setCarAppResult(i, intent);
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    public android.content.ComponentName getCallingComponent() {
        try {
            return ((androidx.car.app.managers.ResultManager) getCarService(androidx.car.app.managers.ResultManager.class)).getCallingComponent();
        } catch (java.lang.IllegalStateException unused) {
            return null;
        }
    }

    public boolean isDarkMode() {
        return (getResources().getConfiguration().uiMode & 48) == 32;
    }

    public int getCarAppApiLevel() {
        int i = this.mCarAppApiLevel;
        if (i != 0) {
            return i;
        }
        throw new java.lang.IllegalStateException("Car App API level hasn't been established yet");
    }

    public void requestPermissions(java.util.List<java.lang.String> list, androidx.car.app.OnRequestPermissionsListener onRequestPermissionsListener) {
        requestPermissions(list, androidx.core.content.ContextCompat.getMainExecutor(this), onRequestPermissionsListener);
    }

    public void requestPermissions(java.util.List<java.lang.String> list, java.util.concurrent.Executor executor, androidx.car.app.OnRequestPermissionsListener onRequestPermissionsListener) {
        java.util.Objects.requireNonNull(executor);
        java.util.Objects.requireNonNull(list);
        java.util.Objects.requireNonNull(onRequestPermissionsListener);
        android.content.ComponentName componentName = new android.content.ComponentName(this, (java.lang.Class<?>) androidx.car.app.CarAppPermissionActivity.class);
        androidx.lifecycle.Lifecycle lifecycle = this.mLifecycle;
        android.os.Bundle bundle = new android.os.Bundle(2);
        bundle.putBinder(EXTRA_ON_REQUEST_PERMISSIONS_RESULT_LISTENER_KEY, new androidx.car.app.CarContext.AnonymousClass1(lifecycle, executor, onRequestPermissionsListener).asBinder());
        bundle.putStringArray(EXTRA_PERMISSIONS_KEY, (java.lang.String[]) list.toArray(new java.lang.String[0]));
        startActivity(new android.content.Intent(REQUEST_PERMISSIONS_ACTION).setComponent(componentName).putExtras(bundle).addFlags(268435456));
    }

    /* JADX INFO: renamed from: androidx.car.app.CarContext$1, reason: invalid class name */
    class AnonymousClass1 extends androidx.car.app.IOnRequestPermissionsListener.Stub {
        final /* synthetic */ java.util.concurrent.Executor val$executor;
        final /* synthetic */ androidx.lifecycle.Lifecycle val$lifecycle;
        final /* synthetic */ androidx.car.app.OnRequestPermissionsListener val$listener;

        AnonymousClass1(androidx.lifecycle.Lifecycle lifecycle, java.util.concurrent.Executor executor, androidx.car.app.OnRequestPermissionsListener onRequestPermissionsListener) {
            this.val$lifecycle = lifecycle;
            this.val$executor = executor;
            this.val$listener = onRequestPermissionsListener;
        }

        @Override // androidx.car.app.IOnRequestPermissionsListener
        public void onRequestPermissionsResult(java.lang.String[] strArr, java.lang.String[] strArr2) {
            if (this.val$lifecycle.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.CREATED)) {
                final java.util.List listAsList = java.util.Arrays.asList(strArr);
                final java.util.List listAsList2 = java.util.Arrays.asList(strArr2);
                java.util.concurrent.Executor executor = this.val$executor;
                final androidx.car.app.OnRequestPermissionsListener onRequestPermissionsListener = this.val$listener;
                executor.execute(new java.lang.Runnable() { // from class: androidx.car.app.CarContext$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        onRequestPermissionsListener.onRequestPermissionsResult(listAsList, listAsList2);
                    }
                });
            }
        }
    }

    public void setCarHost(androidx.car.app.ICarHost iCarHost) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        this.mHostDispatcher.setCarHost((androidx.car.app.ICarHost) java.util.Objects.requireNonNull(iCarHost));
    }

    void onCarConfigurationChanged(android.content.res.Configuration configuration) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Car configuration changed, configuration: " + configuration + ", displayMetrics: " + getResources().getDisplayMetrics());
        }
        getResources().updateConfiguration((android.content.res.Configuration) java.util.Objects.requireNonNull(configuration), getResources().getDisplayMetrics());
    }

    public void updateHandshakeInfo(androidx.car.app.HandshakeInfo handshakeInfo) {
        this.mCarAppApiLevel = handshakeInfo.getHostCarAppApiLevel();
    }

    void attachBaseContext(android.content.Context context, android.content.res.Configuration configuration) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (getBaseContext() == null) {
            attachBaseContext(context.createDisplayContext(((android.hardware.display.DisplayManager) java.util.Objects.requireNonNull(context.getSystemService("display"))).createVirtualDisplay("CarAppService", configuration.screenWidthDp, configuration.screenHeightDp, configuration.densityDpi, null, 8).getDisplay()).createConfigurationContext(configuration));
        }
        onCarConfigurationChanged(configuration);
    }

    protected CarContext(final androidx.lifecycle.Lifecycle lifecycle, final androidx.car.app.HostDispatcher hostDispatcher) {
        super(null);
        androidx.car.app.managers.ManagerCache managerCache = new androidx.car.app.managers.ManagerCache();
        this.mManagers = managerCache;
        this.mCarAppApiLevel = 0;
        this.mHostInfo = null;
        this.mHostDispatcher = hostDispatcher;
        managerCache.addFactory(androidx.car.app.AppManager.class, APP_SERVICE, new androidx.car.app.managers.ManagerFactory() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda5
            @Override // androidx.car.app.managers.ManagerFactory
            public final androidx.car.app.managers.Manager create() {
                return this.f$0.m24lambda$new$3$androidxcarappCarContext(hostDispatcher, lifecycle);
            }
        });
        managerCache.addFactory(androidx.car.app.navigation.NavigationManager.class, "navigation", new androidx.car.app.managers.ManagerFactory() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda6
            @Override // androidx.car.app.managers.ManagerFactory
            public final androidx.car.app.managers.Manager create() {
                return this.f$0.m25lambda$new$4$androidxcarappCarContext(hostDispatcher, lifecycle);
            }
        });
        managerCache.addFactory(androidx.car.app.ScreenManager.class, SCREEN_SERVICE, new androidx.car.app.managers.ManagerFactory() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda7
            @Override // androidx.car.app.managers.ManagerFactory
            public final androidx.car.app.managers.Manager create() {
                return this.f$0.m26lambda$new$5$androidxcarappCarContext(lifecycle);
            }
        });
        managerCache.addFactory(androidx.car.app.constraints.ConstraintManager.class, CONSTRAINT_SERVICE, new androidx.car.app.managers.ManagerFactory() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda8
            @Override // androidx.car.app.managers.ManagerFactory
            public final androidx.car.app.managers.Manager create() {
                return this.f$0.m27lambda$new$6$androidxcarappCarContext(hostDispatcher);
            }
        });
        managerCache.addFactory(androidx.car.app.hardware.CarHardwareManager.class, HARDWARE_SERVICE, new androidx.car.app.managers.ManagerFactory() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda9
            @Override // androidx.car.app.managers.ManagerFactory
            public final androidx.car.app.managers.Manager create() {
                return this.f$0.m28lambda$new$7$androidxcarappCarContext(hostDispatcher);
            }
        });
        managerCache.addFactory(androidx.car.app.managers.ResultManager.class, null, new androidx.car.app.managers.ManagerFactory() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda10
            @Override // androidx.car.app.managers.ManagerFactory
            public final androidx.car.app.managers.Manager create() {
                return this.f$0.m29lambda$new$8$androidxcarappCarContext();
            }
        });
        managerCache.addFactory(androidx.car.app.suggestion.SuggestionManager.class, SUGGESTION_SERVICE, new androidx.car.app.managers.ManagerFactory() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda11
            @Override // androidx.car.app.managers.ManagerFactory
            public final androidx.car.app.managers.Manager create() {
                return this.f$0.m30lambda$new$9$androidxcarappCarContext(hostDispatcher, lifecycle);
            }
        });
        managerCache.addFactory(androidx.car.app.media.MediaPlaybackManager.class, MEDIA_PLAYBACK_SERVICE, new androidx.car.app.managers.ManagerFactory() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda1
            @Override // androidx.car.app.managers.ManagerFactory
            public final androidx.car.app.managers.Manager create() {
                return this.f$0.m22lambda$new$10$androidxcarappCarContext(hostDispatcher, lifecycle);
            }
        });
        this.mOnBackPressedDispatcher = new androidx.activity.OnBackPressedDispatcher(new java.lang.Runnable() { // from class: androidx.car.app.CarContext$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m23lambda$new$11$androidxcarappCarContext();
            }
        });
        this.mLifecycle = lifecycle;
        lifecycle.addObserver(new androidx.lifecycle.DefaultLifecycleObserver() { // from class: androidx.car.app.CarContext.2
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
                hostDispatcher.resetHosts();
                lifecycleOwner.getLifecycle().removeObserver(this);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$new$3$androidx-car-app-CarContext, reason: not valid java name */
    /* synthetic */ androidx.car.app.AppManager m24lambda$new$3$androidxcarappCarContext(androidx.car.app.HostDispatcher hostDispatcher, androidx.lifecycle.Lifecycle lifecycle) {
        return androidx.car.app.AppManager.create(this, hostDispatcher, lifecycle);
    }

    /* JADX INFO: renamed from: lambda$new$4$androidx-car-app-CarContext, reason: not valid java name */
    /* synthetic */ androidx.car.app.navigation.NavigationManager m25lambda$new$4$androidxcarappCarContext(androidx.car.app.HostDispatcher hostDispatcher, androidx.lifecycle.Lifecycle lifecycle) {
        return androidx.car.app.navigation.NavigationManager.create(this, hostDispatcher, lifecycle);
    }

    /* JADX INFO: renamed from: lambda$new$5$androidx-car-app-CarContext, reason: not valid java name */
    /* synthetic */ androidx.car.app.ScreenManager m26lambda$new$5$androidxcarappCarContext(androidx.lifecycle.Lifecycle lifecycle) {
        return androidx.car.app.ScreenManager.create(this, lifecycle);
    }

    /* JADX INFO: renamed from: lambda$new$6$androidx-car-app-CarContext, reason: not valid java name */
    /* synthetic */ androidx.car.app.constraints.ConstraintManager m27lambda$new$6$androidxcarappCarContext(androidx.car.app.HostDispatcher hostDispatcher) {
        return androidx.car.app.constraints.ConstraintManager.create(this, hostDispatcher);
    }

    /* JADX INFO: renamed from: lambda$new$7$androidx-car-app-CarContext, reason: not valid java name */
    /* synthetic */ androidx.car.app.hardware.CarHardwareManager m28lambda$new$7$androidxcarappCarContext(androidx.car.app.HostDispatcher hostDispatcher) {
        return androidx.car.app.hardware.CarHardwareManager.create(this, hostDispatcher);
    }

    /* JADX INFO: renamed from: lambda$new$8$androidx-car-app-CarContext, reason: not valid java name */
    /* synthetic */ androidx.car.app.managers.ResultManager m29lambda$new$8$androidxcarappCarContext() {
        return androidx.car.app.managers.ResultManager.create(this);
    }

    /* JADX INFO: renamed from: lambda$new$9$androidx-car-app-CarContext, reason: not valid java name */
    /* synthetic */ androidx.car.app.suggestion.SuggestionManager m30lambda$new$9$androidxcarappCarContext(androidx.car.app.HostDispatcher hostDispatcher, androidx.lifecycle.Lifecycle lifecycle) {
        return androidx.car.app.suggestion.SuggestionManager.create(this, hostDispatcher, lifecycle);
    }

    /* JADX INFO: renamed from: lambda$new$10$androidx-car-app-CarContext, reason: not valid java name */
    /* synthetic */ androidx.car.app.media.MediaPlaybackManager m22lambda$new$10$androidxcarappCarContext(androidx.car.app.HostDispatcher hostDispatcher, androidx.lifecycle.Lifecycle lifecycle) {
        return androidx.car.app.media.MediaPlaybackManager.create(this, hostDispatcher, lifecycle);
    }

    /* JADX INFO: renamed from: lambda$new$11$androidx-car-app-CarContext, reason: not valid java name */
    /* synthetic */ void m23lambda$new$11$androidxcarappCarContext() {
        ((androidx.car.app.ScreenManager) getCarService(androidx.car.app.ScreenManager.class)).pop();
    }
}
