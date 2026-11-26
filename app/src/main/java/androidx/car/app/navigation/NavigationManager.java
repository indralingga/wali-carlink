package androidx.car.app.navigation;

/* JADX INFO: loaded from: classes.dex */
public class NavigationManager implements androidx.car.app.managers.Manager {
    private final androidx.car.app.CarContext mCarContext;
    private final androidx.car.app.HostDispatcher mHostDispatcher;
    private boolean mIsAutoDriveEnabled;
    private boolean mIsNavigating;
    private final androidx.car.app.navigation.INavigationManager.Stub mNavigationManager;
    private androidx.car.app.navigation.NavigationManagerCallback mNavigationManagerCallback;
    private java.util.concurrent.Executor mNavigationManagerCallbackExecutor;

    public androidx.car.app.navigation.INavigationManager.Stub getIInterface() {
        return this.mNavigationManager;
    }

    public void updateTrip(androidx.car.app.navigation.model.Trip trip) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (!this.mIsNavigating) {
            throw new java.lang.IllegalStateException("Navigation is not started");
        }
        try {
            final androidx.car.app.serialization.Bundleable bundleableCreate = androidx.car.app.serialization.Bundleable.create(trip);
            this.mHostDispatcher.dispatch("navigation", "updateTrip", new androidx.car.app.HostCall() { // from class: androidx.car.app.navigation.NavigationManager$$ExternalSyntheticLambda1
                @Override // androidx.car.app.HostCall
                public final java.lang.Object dispatch(java.lang.Object obj) {
                    return androidx.car.app.navigation.NavigationManager.lambda$updateTrip$0(bundleableCreate, (androidx.car.app.navigation.INavigationHost) obj);
                }
            });
        } catch (androidx.car.app.serialization.BundlerException e) {
            throw new java.lang.IllegalArgumentException("Serialization failure", e);
        }
    }

    static /* synthetic */ java.lang.Object lambda$updateTrip$0(androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.navigation.INavigationHost iNavigationHost) throws android.os.RemoteException {
        iNavigationHost.updateTrip(bundleable);
        return null;
    }

    public void setNavigationManagerCallback(androidx.car.app.navigation.NavigationManagerCallback navigationManagerCallback) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        setNavigationManagerCallback(androidx.core.content.ContextCompat.getMainExecutor(this.mCarContext), navigationManagerCallback);
    }

    public void setNavigationManagerCallback(java.util.concurrent.Executor executor, androidx.car.app.navigation.NavigationManagerCallback navigationManagerCallback) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        this.mNavigationManagerCallbackExecutor = executor;
        this.mNavigationManagerCallback = navigationManagerCallback;
        if (this.mIsAutoDriveEnabled) {
            onAutoDriveEnabled();
        }
    }

    public void clearNavigationManagerCallback() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (this.mIsNavigating) {
            throw new java.lang.IllegalStateException("Removing callback while navigating");
        }
        this.mNavigationManagerCallbackExecutor = null;
        this.mNavigationManagerCallback = null;
    }

    public void navigationStarted() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (this.mIsNavigating) {
            return;
        }
        if (this.mNavigationManagerCallback == null) {
            throw new java.lang.IllegalStateException("No callback has been set");
        }
        this.mIsNavigating = true;
        this.mHostDispatcher.dispatch("navigation", "navigationStarted", new androidx.car.app.HostCall() { // from class: androidx.car.app.navigation.NavigationManager$$ExternalSyntheticLambda4
            @Override // androidx.car.app.HostCall
            public final java.lang.Object dispatch(java.lang.Object obj) {
                return androidx.car.app.navigation.NavigationManager.lambda$navigationStarted$1((androidx.car.app.navigation.INavigationHost) obj);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$navigationStarted$1(androidx.car.app.navigation.INavigationHost iNavigationHost) throws android.os.RemoteException {
        iNavigationHost.navigationStarted();
        return null;
    }

    public void navigationEnded() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (this.mIsNavigating) {
            this.mIsNavigating = false;
            this.mHostDispatcher.dispatch("navigation", "navigationEnded", new androidx.car.app.HostCall() { // from class: androidx.car.app.navigation.NavigationManager$$ExternalSyntheticLambda2
                @Override // androidx.car.app.HostCall
                public final java.lang.Object dispatch(java.lang.Object obj) {
                    return androidx.car.app.navigation.NavigationManager.lambda$navigationEnded$2((androidx.car.app.navigation.INavigationHost) obj);
                }
            });
        }
    }

    static /* synthetic */ java.lang.Object lambda$navigationEnded$2(androidx.car.app.navigation.INavigationHost iNavigationHost) throws android.os.RemoteException {
        iNavigationHost.navigationEnded();
        return null;
    }

    public static androidx.car.app.navigation.NavigationManager create(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher, androidx.lifecycle.Lifecycle lifecycle) {
        java.util.Objects.requireNonNull(carContext);
        java.util.Objects.requireNonNull(hostDispatcher);
        java.util.Objects.requireNonNull(lifecycle);
        return new androidx.car.app.navigation.NavigationManager(carContext, hostDispatcher, lifecycle);
    }

    public void onStopNavigation() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (this.mIsNavigating) {
            this.mIsNavigating = false;
            java.util.concurrent.Executor executor = this.mNavigationManagerCallbackExecutor;
            if (executor == null) {
                return;
            }
            executor.execute(new java.lang.Runnable() { // from class: androidx.car.app.navigation.NavigationManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m58xcc80dd26();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$onStopNavigation$3$androidx-car-app-navigation-NavigationManager, reason: not valid java name */
    /* synthetic */ void m58xcc80dd26() {
        androidx.car.app.navigation.NavigationManagerCallback navigationManagerCallback = this.mNavigationManagerCallback;
        if (navigationManagerCallback != null) {
            navigationManagerCallback.onStopNavigation();
        }
    }

    public void onAutoDriveEnabled() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG_NAVIGATION_MANAGER, 3)) {
            android.util.Log.d(androidx.car.app.utils.LogTags.TAG_NAVIGATION_MANAGER, "Executing onAutoDriveEnabled");
        }
        this.mIsAutoDriveEnabled = true;
        final androidx.car.app.navigation.NavigationManagerCallback navigationManagerCallback = this.mNavigationManagerCallback;
        java.util.concurrent.Executor executor = this.mNavigationManagerCallbackExecutor;
        if (navigationManagerCallback == null || executor == null) {
            android.util.Log.w(androidx.car.app.utils.LogTags.TAG_NAVIGATION_MANAGER, "NavigationManagerCallback not set, skipping onAutoDriveEnabled");
        } else {
            java.util.Objects.requireNonNull(navigationManagerCallback);
            executor.execute(new java.lang.Runnable() { // from class: androidx.car.app.navigation.NavigationManager$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    navigationManagerCallback.onAutoDriveEnabled();
                }
            });
        }
    }

    protected NavigationManager(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher, final androidx.lifecycle.Lifecycle lifecycle) {
        this.mCarContext = (androidx.car.app.CarContext) java.util.Objects.requireNonNull(carContext);
        this.mHostDispatcher = (androidx.car.app.HostDispatcher) java.util.Objects.requireNonNull(hostDispatcher);
        this.mNavigationManager = new androidx.car.app.navigation.NavigationManager.AnonymousClass1(lifecycle);
        lifecycle.addObserver(new androidx.lifecycle.DefaultLifecycleObserver() { // from class: androidx.car.app.navigation.NavigationManager.2
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
                androidx.car.app.navigation.NavigationManager.this.onStopNavigation();
                lifecycle.removeObserver(this);
            }
        });
    }

    /* JADX INFO: renamed from: androidx.car.app.navigation.NavigationManager$1, reason: invalid class name */
    class AnonymousClass1 extends androidx.car.app.navigation.INavigationManager.Stub {
        final /* synthetic */ androidx.lifecycle.Lifecycle val$lifecycle;

        AnonymousClass1(androidx.lifecycle.Lifecycle lifecycle) {
            this.val$lifecycle = lifecycle;
        }

        @Override // androidx.car.app.navigation.INavigationManager
        public void onStopNavigation(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(this.val$lifecycle, iOnDoneCallback, "onStopNavigation", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.navigation.NavigationManager$1$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m59xb1216230();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onStopNavigation$0$androidx-car-app-navigation-NavigationManager$1, reason: not valid java name */
        /* synthetic */ java.lang.Object m59xb1216230() throws androidx.car.app.serialization.BundlerException {
            androidx.car.app.navigation.NavigationManager.this.onStopNavigation();
            return null;
        }
    }
}
