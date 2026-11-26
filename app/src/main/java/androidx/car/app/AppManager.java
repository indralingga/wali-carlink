package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public class AppManager implements androidx.car.app.managers.Manager {
    private static final int LOCATION_UPDATE_MIN_DISTANCE_METER = 1;
    private static final int LOCATION_UPDATE_MIN_INTERVAL_MILLIS = 1000;
    private final androidx.car.app.IAppManager.Stub mAppManager;
    private final androidx.car.app.CarContext mCarContext;
    private final androidx.car.app.HostDispatcher mHostDispatcher;
    private final androidx.lifecycle.Lifecycle mLifecycle;
    final android.os.HandlerThread mLocationUpdateHandlerThread = new android.os.HandlerThread("LocationUpdateThread");
    private final androidx.core.location.LocationListenerCompat mLocationListener = new androidx.core.location.LocationListenerCompat() { // from class: androidx.car.app.AppManager$$ExternalSyntheticLambda4
        @Override // android.location.LocationListener
        public final void onLocationChanged(android.location.Location location) {
            this.f$0.m9lambda$new$7$androidxcarappAppManager(location);
        }
    };

    androidx.car.app.IAppManager.Stub getIInterface() {
        return this.mAppManager;
    }

    androidx.lifecycle.Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    public void setSurfaceCallback(final androidx.car.app.SurfaceCallback surfaceCallback) {
        this.mHostDispatcher.dispatch(androidx.car.app.CarContext.APP_SERVICE, "setSurfaceListener", new androidx.car.app.HostCall() { // from class: androidx.car.app.AppManager$$ExternalSyntheticLambda0
            @Override // androidx.car.app.HostCall
            public final java.lang.Object dispatch(java.lang.Object obj) {
                return this.f$0.m10lambda$setSurfaceCallback$0$androidxcarappAppManager(surfaceCallback, (androidx.car.app.IAppHost) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setSurfaceCallback$0$androidx-car-app-AppManager, reason: not valid java name */
    /* synthetic */ java.lang.Object m10lambda$setSurfaceCallback$0$androidxcarappAppManager(androidx.car.app.SurfaceCallback surfaceCallback, androidx.car.app.IAppHost iAppHost) throws android.os.RemoteException {
        iAppHost.setSurfaceCallback(androidx.car.app.utils.RemoteUtils.stubSurfaceCallback(this.mLifecycle, surfaceCallback));
        return null;
    }

    public void invalidate() {
        this.mHostDispatcher.dispatch(androidx.car.app.CarContext.APP_SERVICE, "invalidate", new androidx.car.app.HostCall() { // from class: androidx.car.app.AppManager$$ExternalSyntheticLambda5
            @Override // androidx.car.app.HostCall
            public final java.lang.Object dispatch(java.lang.Object obj) {
                return androidx.car.app.AppManager.lambda$invalidate$1((androidx.car.app.IAppHost) obj);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$invalidate$1(androidx.car.app.IAppHost iAppHost) throws android.os.RemoteException {
        iAppHost.invalidate();
        return null;
    }

    public void showToast(final java.lang.CharSequence charSequence, final int i) {
        java.util.Objects.requireNonNull(charSequence);
        this.mHostDispatcher.dispatch(androidx.car.app.CarContext.APP_SERVICE, "showToast", new androidx.car.app.HostCall() { // from class: androidx.car.app.AppManager$$ExternalSyntheticLambda3
            @Override // androidx.car.app.HostCall
            public final java.lang.Object dispatch(java.lang.Object obj) {
                return androidx.car.app.AppManager.lambda$showToast$2(charSequence, i, (androidx.car.app.IAppHost) obj);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$showToast$2(java.lang.CharSequence charSequence, int i, androidx.car.app.IAppHost iAppHost) throws android.os.RemoteException {
        iAppHost.showToast(charSequence, i);
        return null;
    }

    @androidx.car.app.annotations.RequiresCarApi(5)
    public void showAlert(androidx.car.app.model.Alert alert) {
        java.util.Objects.requireNonNull(alert);
        try {
            final androidx.car.app.serialization.Bundleable bundleableCreate = androidx.car.app.serialization.Bundleable.create(alert);
            this.mHostDispatcher.dispatch(androidx.car.app.CarContext.APP_SERVICE, "showAlert", new androidx.car.app.HostCall() { // from class: androidx.car.app.AppManager$$ExternalSyntheticLambda6
                @Override // androidx.car.app.HostCall
                public final java.lang.Object dispatch(java.lang.Object obj) {
                    return androidx.car.app.AppManager.lambda$showAlert$3(bundleableCreate, (androidx.car.app.IAppHost) obj);
                }
            });
        } catch (androidx.car.app.serialization.BundlerException e) {
            throw new java.lang.IllegalArgumentException("Serialization failure", e);
        }
    }

    static /* synthetic */ java.lang.Object lambda$showAlert$3(androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.IAppHost iAppHost) throws android.os.RemoteException {
        iAppHost.showAlert(bundleable);
        return null;
    }

    @androidx.car.app.annotations.RequiresCarApi(5)
    public void dismissAlert(final int i) {
        this.mHostDispatcher.dispatch(androidx.car.app.CarContext.APP_SERVICE, "dismissAlert", new androidx.car.app.HostCall() { // from class: androidx.car.app.AppManager$$ExternalSyntheticLambda2
            @Override // androidx.car.app.HostCall
            public final java.lang.Object dispatch(java.lang.Object obj) {
                return androidx.car.app.AppManager.lambda$dismissAlert$4(i, (androidx.car.app.IAppHost) obj);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$dismissAlert$4(int i, androidx.car.app.IAppHost iAppHost) throws android.os.RemoteException {
        iAppHost.dismissAlert(i);
        return null;
    }

    public androidx.car.app.media.OpenMicrophoneResponse openMicrophone(final androidx.car.app.media.OpenMicrophoneRequest openMicrophoneRequest) {
        try {
            return (androidx.car.app.media.OpenMicrophoneResponse) this.mHostDispatcher.dispatchForResult(androidx.car.app.CarContext.APP_SERVICE, "openMicrophone", new androidx.car.app.HostCall() { // from class: androidx.car.app.AppManager$$ExternalSyntheticLambda7
                @Override // androidx.car.app.HostCall
                public final java.lang.Object dispatch(java.lang.Object obj) {
                    return androidx.car.app.AppManager.lambda$openMicrophone$5(openMicrophoneRequest, (androidx.car.app.IAppHost) obj);
                }
            });
        } catch (android.os.RemoteException e) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Error getting microphone bytes from host", e);
            return null;
        }
    }

    static /* synthetic */ androidx.car.app.media.OpenMicrophoneResponse lambda$openMicrophone$5(androidx.car.app.media.OpenMicrophoneRequest openMicrophoneRequest, androidx.car.app.IAppHost iAppHost) throws android.os.RemoteException {
        try {
            androidx.car.app.serialization.Bundleable bundleableOpenMicrophone = iAppHost.openMicrophone(androidx.car.app.serialization.Bundleable.create(openMicrophoneRequest));
            if (bundleableOpenMicrophone == null) {
                return null;
            }
            return (androidx.car.app.media.OpenMicrophoneResponse) bundleableOpenMicrophone.get();
        } catch (androidx.car.app.serialization.BundlerException e) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Cannot open microphone", e);
            return null;
        }
    }

    void startLocationUpdates() {
        stopLocationUpdates();
        ((android.location.LocationManager) this.mCarContext.getSystemService("location")).requestLocationUpdates("fused", 1000L, 1.0f, this.mLocationListener, this.mLocationUpdateHandlerThread.getLooper());
    }

    void stopLocationUpdates() {
        ((android.location.LocationManager) this.mCarContext.getSystemService("location")).removeUpdates(this.mLocationListener);
    }

    static androidx.car.app.AppManager create(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher, androidx.lifecycle.Lifecycle lifecycle) {
        java.util.Objects.requireNonNull(carContext);
        java.util.Objects.requireNonNull(hostDispatcher);
        java.util.Objects.requireNonNull(lifecycle);
        return new androidx.car.app.AppManager(carContext, hostDispatcher, lifecycle);
    }

    protected AppManager(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher, androidx.lifecycle.Lifecycle lifecycle) {
        this.mCarContext = carContext;
        this.mHostDispatcher = hostDispatcher;
        this.mLifecycle = lifecycle;
        this.mAppManager = new androidx.car.app.AppManager.AnonymousClass1(carContext);
    }

    /* JADX INFO: renamed from: androidx.car.app.AppManager$1, reason: invalid class name */
    class AnonymousClass1 extends androidx.car.app.IAppManager.Stub {
        final /* synthetic */ androidx.car.app.CarContext val$carContext;

        AnonymousClass1(androidx.car.app.CarContext carContext) {
            this.val$carContext = carContext;
        }

        @Override // androidx.car.app.IAppManager
        public void getTemplate(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.lifecycle.Lifecycle lifecycle = androidx.car.app.AppManager.this.getLifecycle();
            final androidx.car.app.ScreenManager screenManager = (androidx.car.app.ScreenManager) this.val$carContext.getCarService(androidx.car.app.ScreenManager.class);
            java.util.Objects.requireNonNull(screenManager);
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(lifecycle, iOnDoneCallback, "getTemplate", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.AppManager$1$$ExternalSyntheticLambda1
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return screenManager.getTopTemplate();
                }
            });
        }

        @Override // androidx.car.app.IAppManager
        public void onBackPressed(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.lifecycle.Lifecycle lifecycle = androidx.car.app.AppManager.this.getLifecycle();
            final androidx.car.app.CarContext carContext = this.val$carContext;
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(lifecycle, iOnDoneCallback, "onBackPressed", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.AppManager$1$$ExternalSyntheticLambda3
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return androidx.car.app.AppManager.AnonymousClass1.lambda$onBackPressed$0(carContext);
                }
            });
        }

        static /* synthetic */ java.lang.Object lambda$onBackPressed$0(androidx.car.app.CarContext carContext) throws androidx.car.app.serialization.BundlerException {
            carContext.getOnBackPressedDispatcher().onBackPressed();
            return null;
        }

        @Override // androidx.car.app.IAppManager
        public void startLocationUpdates(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            android.content.pm.PackageManager packageManager = this.val$carContext.getPackageManager();
            boolean z = packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", this.val$carContext.getPackageName()) == -1;
            boolean z2 = packageManager.checkPermission("android.permission.ACCESS_COARSE_LOCATION", this.val$carContext.getPackageName()) == -1;
            if (z && z2) {
                androidx.car.app.utils.RemoteUtils.sendFailureResponseToHost(iOnDoneCallback, "startLocationUpdates", new java.lang.SecurityException("Location permission(s) not granted."));
            }
            androidx.lifecycle.Lifecycle lifecycle = androidx.car.app.AppManager.this.getLifecycle();
            final androidx.car.app.CarContext carContext = this.val$carContext;
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(lifecycle, iOnDoneCallback, "startLocationUpdates", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.AppManager$1$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return androidx.car.app.AppManager.AnonymousClass1.lambda$startLocationUpdates$1(carContext);
                }
            });
        }

        static /* synthetic */ java.lang.Object lambda$startLocationUpdates$1(androidx.car.app.CarContext carContext) throws androidx.car.app.serialization.BundlerException {
            ((androidx.car.app.AppManager) carContext.getCarService(androidx.car.app.AppManager.class)).startLocationUpdates();
            return null;
        }

        @Override // androidx.car.app.IAppManager
        public void stopLocationUpdates(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.lifecycle.Lifecycle lifecycle = androidx.car.app.AppManager.this.getLifecycle();
            final androidx.car.app.CarContext carContext = this.val$carContext;
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(lifecycle, iOnDoneCallback, "stopLocationUpdates", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.AppManager$1$$ExternalSyntheticLambda2
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return androidx.car.app.AppManager.AnonymousClass1.lambda$stopLocationUpdates$2(carContext);
                }
            });
        }

        static /* synthetic */ java.lang.Object lambda$stopLocationUpdates$2(androidx.car.app.CarContext carContext) throws androidx.car.app.serialization.BundlerException {
            ((androidx.car.app.AppManager) carContext.getCarService(androidx.car.app.AppManager.class)).stopLocationUpdates();
            return null;
        }
    }

    /* JADX INFO: renamed from: lambda$new$7$androidx-car-app-AppManager, reason: not valid java name */
    /* synthetic */ void m9lambda$new$7$androidxcarappAppManager(final android.location.Location location) {
        this.mHostDispatcher.dispatch(androidx.car.app.CarContext.APP_SERVICE, "sendLocation", new androidx.car.app.HostCall() { // from class: androidx.car.app.AppManager$$ExternalSyntheticLambda1
            @Override // androidx.car.app.HostCall
            public final java.lang.Object dispatch(java.lang.Object obj) {
                return androidx.car.app.AppManager.lambda$new$6(location, (androidx.car.app.IAppHost) obj);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$new$6(android.location.Location location, androidx.car.app.IAppHost iAppHost) throws android.os.RemoteException {
        iAppHost.sendLocation(location);
        return null;
    }
}
