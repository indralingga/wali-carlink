package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public abstract class CarAppService extends android.app.Service {
    private static final java.lang.String AUTO_DRIVE = "AUTO_DRIVE";
    public static final java.lang.String CATEGORY_CALLING_APP = "androidx.car.app.category.CALLING";

    @java.lang.Deprecated
    public static final java.lang.String CATEGORY_CHARGING_APP = "androidx.car.app.category.CHARGING";

    @androidx.car.app.annotations.RequiresCarApi(6)
    public static final java.lang.String CATEGORY_FEATURE_CLUSTER = "androidx.car.app.category.FEATURE_CLUSTER";
    public static final java.lang.String CATEGORY_IOT_APP = "androidx.car.app.category.IOT";
    public static final java.lang.String CATEGORY_MESSAGING_APP = "androidx.car.app.category.MESSAGING";
    public static final java.lang.String CATEGORY_NAVIGATION_APP = "androidx.car.app.category.NAVIGATION";

    @java.lang.Deprecated
    public static final java.lang.String CATEGORY_PARKING_APP = "androidx.car.app.category.PARKING";
    public static final java.lang.String CATEGORY_POI_APP = "androidx.car.app.category.POI";
    public static final java.lang.String CATEGORY_SETTINGS_APP = "androidx.car.app.category.SETTINGS";
    public static final java.lang.String CATEGORY_WEATHER_APP = "androidx.car.app.category.WEATHER";
    public static final java.lang.String SERVICE_INTERFACE = "androidx.car.app.CarAppService";
    private androidx.car.app.AppInfo mAppInfo;
    private final java.util.Map<androidx.car.app.SessionInfo, androidx.car.app.CarAppBinder> mBinders = new java.util.HashMap();
    private androidx.car.app.HostInfo mHostInfo;

    public abstract androidx.car.app.validation.HostValidator createHostValidator();

    public final androidx.car.app.HostInfo getHostInfo() {
        return this.mHostInfo;
    }

    void setAppInfo(androidx.car.app.AppInfo appInfo) {
        this.mAppInfo = appInfo;
    }

    void setHostInfo(androidx.car.app.HostInfo hostInfo) {
        this.mHostInfo = hostInfo;
    }

    @Override // android.app.Service
    public void onDestroy() {
        synchronized (this.mBinders) {
            java.util.Iterator<androidx.car.app.CarAppBinder> it = this.mBinders.values().iterator();
            while (it.hasNext()) {
                it.next().destroy();
            }
            this.mBinders.clear();
        }
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent intent) {
        androidx.car.app.SessionInfo sessionInfoDecode;
        android.os.IBinder iBinder;
        if (androidx.car.app.SessionInfoIntentEncoder.containsSessionInfo(intent)) {
            sessionInfoDecode = androidx.car.app.SessionInfoIntentEncoder.decode(intent);
        } else {
            sessionInfoDecode = androidx.car.app.SessionInfo.DEFAULT_SESSION_INFO;
        }
        synchronized (this.mBinders) {
            if (!this.mBinders.containsKey(sessionInfoDecode)) {
                this.mBinders.put(sessionInfoDecode, new androidx.car.app.CarAppBinder(this, sessionInfoDecode));
            }
            iBinder = (android.os.IBinder) java.util.Objects.requireNonNull(this.mBinders.get(sessionInfoDecode));
        }
        return iBinder;
    }

    @Override // android.app.Service
    public final boolean onUnbind(android.content.Intent intent) {
        final androidx.car.app.SessionInfo sessionInfoDecode;
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "onUnbind intent: " + intent);
        }
        if (androidx.car.app.SessionInfoIntentEncoder.containsSessionInfo(intent)) {
            sessionInfoDecode = androidx.car.app.SessionInfoIntentEncoder.decode(intent);
        } else {
            sessionInfoDecode = androidx.car.app.SessionInfo.DEFAULT_SESSION_INFO;
        }
        androidx.car.app.utils.ThreadUtils.runOnMain(new java.lang.Runnable() { // from class: androidx.car.app.CarAppService$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m21lambda$onUnbind$0$androidxcarappCarAppService(sessionInfoDecode);
            }
        });
        if (!android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
            return true;
        }
        android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "onUnbind completed");
        return true;
    }

    /* JADX INFO: renamed from: lambda$onUnbind$0$androidx-car-app-CarAppService, reason: not valid java name */
    /* synthetic */ void m21lambda$onUnbind$0$androidxcarappCarAppService(androidx.car.app.SessionInfo sessionInfo) {
        synchronized (this.mBinders) {
            androidx.car.app.CarAppBinder carAppBinderRemove = this.mBinders.remove(sessionInfo);
            if (carAppBinderRemove != null) {
                carAppBinderRemove.onDestroyLifecycle();
            }
        }
    }

    public androidx.car.app.Session onCreateSession() {
        throw new java.lang.RuntimeException("Please override and implement CarAppService#onCreateSession(SessionInfo).");
    }

    @androidx.car.app.annotations.RequiresCarApi(6)
    public androidx.car.app.Session onCreateSession(androidx.car.app.SessionInfo sessionInfo) {
        return onCreateSession();
    }

    @Override // android.app.Service
    public final void dump(java.io.FileDescriptor fileDescriptor, java.io.PrintWriter printWriter, java.lang.String[] strArr) {
        super.dump(fileDescriptor, printWriter, strArr);
        for (java.lang.String str : strArr) {
            if (AUTO_DRIVE.equals(str)) {
                androidx.car.app.utils.ThreadUtils.runOnMain(new java.lang.Runnable() { // from class: androidx.car.app.CarAppService$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m20lambda$dump$1$androidxcarappCarAppService();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: lambda$dump$1$androidx-car-app-CarAppService, reason: not valid java name */
    /* synthetic */ void m20lambda$dump$1$androidxcarappCarAppService() {
        synchronized (this.mBinders) {
            for (androidx.car.app.CarAppBinder carAppBinder : this.mBinders.values()) {
                if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                    android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Executing onAutoDriveEnabled for " + carAppBinder.getCurrentSessionInfo());
                }
                carAppBinder.onAutoDriveEnabled();
            }
        }
    }

    @java.lang.Deprecated
    public final androidx.car.app.Session getCurrentSession() {
        synchronized (this.mBinders) {
            for (java.util.Map.Entry<androidx.car.app.SessionInfo, androidx.car.app.CarAppBinder> entry : this.mBinders.entrySet()) {
                if (entry.getKey().getDisplayType() == 0) {
                    return entry.getValue().getCurrentSession();
                }
            }
            return null;
        }
    }

    public final androidx.car.app.Session getSession(androidx.car.app.SessionInfo sessionInfo) {
        synchronized (this.mBinders) {
            androidx.car.app.CarAppBinder carAppBinder = this.mBinders.get(sessionInfo);
            if (carAppBinder == null) {
                return null;
            }
            return carAppBinder.getCurrentSession();
        }
    }

    androidx.car.app.AppInfo getAppInfo() {
        if (this.mAppInfo == null) {
            this.mAppInfo = androidx.car.app.AppInfo.create(this);
        }
        return this.mAppInfo;
    }

    void setBinder(androidx.car.app.SessionInfo sessionInfo, androidx.car.app.CarAppBinder carAppBinder) {
        if (carAppBinder == null) {
            this.mBinders.remove(sessionInfo);
        } else {
            this.mBinders.put(sessionInfo, carAppBinder);
        }
    }
}
