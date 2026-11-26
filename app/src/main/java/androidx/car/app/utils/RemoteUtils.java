package androidx.car.app.utils;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteUtils {

    public interface HostCall {
        java.lang.Object dispatch() throws androidx.car.app.serialization.BundlerException;
    }

    public interface RemoteCall<ReturnT> {
        ReturnT call() throws android.os.RemoteException;
    }

    public static <ReturnT> ReturnT dispatchCallToHostForResult(java.lang.String str, androidx.car.app.utils.RemoteUtils.RemoteCall<ReturnT> remoteCall) throws android.os.RemoteException {
        try {
            if (android.util.Log.isLoggable(androidx.car.app.utils.LogTags.TAG, 3)) {
                android.util.Log.d(androidx.car.app.utils.LogTags.TAG, "Dispatching call " + str + " to host");
            }
            return remoteCall.call();
        } catch (java.lang.SecurityException e) {
            throw e;
        } catch (java.lang.RuntimeException e2) {
            throw new androidx.car.app.HostException("Remote " + str + " call failed", e2);
        }
    }

    public static void dispatchCallToHost(java.lang.String str, androidx.car.app.utils.RemoteUtils.RemoteCall<?> remoteCall) {
        try {
            dispatchCallToHostForResult(str, remoteCall);
        } catch (android.os.RemoteException e) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG_DISPATCH, "Host unresponsive when dispatching call " + str, e);
        }
    }

    public static androidx.car.app.ISurfaceCallback stubSurfaceCallback(androidx.lifecycle.Lifecycle lifecycle, androidx.car.app.SurfaceCallback surfaceCallback) {
        if (surfaceCallback == null) {
            return null;
        }
        return new androidx.car.app.utils.RemoteUtils.SurfaceCallbackStub(lifecycle, surfaceCallback);
    }

    public static void dispatchCallFromHost(final androidx.car.app.IOnDoneCallback iOnDoneCallback, final java.lang.String str, final androidx.car.app.utils.RemoteUtils.HostCall hostCall) {
        androidx.car.app.utils.ThreadUtils.runOnMain(new java.lang.Runnable() { // from class: androidx.car.app.utils.RemoteUtils$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                androidx.car.app.utils.RemoteUtils.lambda$dispatchCallFromHost$0(iOnDoneCallback, str, hostCall);
            }
        });
    }

    static /* synthetic */ void lambda$dispatchCallFromHost$0(androidx.car.app.IOnDoneCallback iOnDoneCallback, java.lang.String str, androidx.car.app.utils.RemoteUtils.HostCall hostCall) {
        try {
            sendSuccessResponseToHost(iOnDoneCallback, str, hostCall.dispatch());
        } catch (androidx.car.app.serialization.BundlerException e) {
            sendFailureResponseToHost(iOnDoneCallback, str, e);
        } catch (java.lang.RuntimeException e2) {
            sendFailureResponseToHost(iOnDoneCallback, str, e2);
            throw new java.lang.RuntimeException(e2);
        }
    }

    public static void dispatchCallFromHost(final androidx.lifecycle.Lifecycle lifecycle, final androidx.car.app.IOnDoneCallback iOnDoneCallback, final java.lang.String str, final androidx.car.app.utils.RemoteUtils.HostCall hostCall) {
        androidx.car.app.utils.ThreadUtils.runOnMain(new java.lang.Runnable() { // from class: androidx.car.app.utils.RemoteUtils$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                androidx.car.app.utils.RemoteUtils.lambda$dispatchCallFromHost$1(lifecycle, iOnDoneCallback, str, hostCall);
            }
        });
    }

    static /* synthetic */ void lambda$dispatchCallFromHost$1(androidx.lifecycle.Lifecycle lifecycle, androidx.car.app.IOnDoneCallback iOnDoneCallback, java.lang.String str, androidx.car.app.utils.RemoteUtils.HostCall hostCall) {
        if (lifecycle == null || !lifecycle.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.CREATED)) {
            sendFailureResponseToHost(iOnDoneCallback, str, new java.lang.IllegalStateException("Lifecycle is not at least created when dispatching " + hostCall));
        } else {
            dispatchCallFromHost(iOnDoneCallback, str, hostCall);
        }
    }

    public static void dispatchCallFromHost(final androidx.lifecycle.Lifecycle lifecycle, final java.lang.String str, final androidx.car.app.utils.RemoteUtils.HostCall hostCall) {
        androidx.car.app.utils.ThreadUtils.runOnMain(new java.lang.Runnable() { // from class: androidx.car.app.utils.RemoteUtils$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                androidx.car.app.utils.RemoteUtils.lambda$dispatchCallFromHost$2(lifecycle, hostCall, str);
            }
        });
    }

    static /* synthetic */ void lambda$dispatchCallFromHost$2(androidx.lifecycle.Lifecycle lifecycle, androidx.car.app.utils.RemoteUtils.HostCall hostCall, java.lang.String str) {
        if (lifecycle != null) {
            try {
                if (lifecycle.getState().isAtLeast(androidx.lifecycle.Lifecycle.State.CREATED)) {
                    hostCall.dispatch();
                    return;
                }
            } catch (androidx.car.app.serialization.BundlerException e) {
                android.util.Log.e(androidx.car.app.utils.LogTags.TAG_DISPATCH, "Serialization failure in " + str, e);
                return;
            }
        }
        android.util.Log.w(androidx.car.app.utils.LogTags.TAG_DISPATCH, "Lifecycle is not at least created when dispatching " + hostCall);
    }

    public static void sendSuccessResponseToHost(final androidx.car.app.IOnDoneCallback iOnDoneCallback, final java.lang.String str, final java.lang.Object obj) {
        dispatchCallToHost(str + " onSuccess", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.utils.RemoteUtils$$ExternalSyntheticLambda0
            @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
            public final java.lang.Object call() {
                return androidx.car.app.utils.RemoteUtils.lambda$sendSuccessResponseToHost$3(iOnDoneCallback, obj, str);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$sendSuccessResponseToHost$3(androidx.car.app.IOnDoneCallback iOnDoneCallback, java.lang.Object obj, java.lang.String str) throws android.os.RemoteException {
        androidx.car.app.serialization.Bundleable bundleableCreate;
        if (obj == null) {
            bundleableCreate = null;
        } else {
            try {
                bundleableCreate = androidx.car.app.serialization.Bundleable.create(obj);
            } catch (androidx.car.app.serialization.BundlerException e) {
                sendFailureResponseToHost(iOnDoneCallback, str, e);
            }
        }
        iOnDoneCallback.onSuccess(bundleableCreate);
        return null;
    }

    public static void sendFailureResponseToHost(final androidx.car.app.IOnDoneCallback iOnDoneCallback, final java.lang.String str, final java.lang.Throwable th) {
        dispatchCallToHost(str + " onFailure", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.utils.RemoteUtils$$ExternalSyntheticLambda3
            @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
            public final java.lang.Object call() {
                return androidx.car.app.utils.RemoteUtils.lambda$sendFailureResponseToHost$4(iOnDoneCallback, th, str);
            }
        });
    }

    static /* synthetic */ java.lang.Object lambda$sendFailureResponseToHost$4(androidx.car.app.IOnDoneCallback iOnDoneCallback, java.lang.Throwable th, java.lang.String str) throws android.os.RemoteException {
        try {
            iOnDoneCallback.onFailure(androidx.car.app.serialization.Bundleable.create(new androidx.car.app.FailureResponse(th)));
            return null;
        } catch (androidx.car.app.serialization.BundlerException e) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG_DISPATCH, "Serialization failure in " + str, e);
            return null;
        }
    }

    public static androidx.car.app.IOnDoneCallback createOnDoneCallbackStub(final androidx.car.app.OnDoneCallback onDoneCallback) {
        return new androidx.car.app.IOnDoneCallback.Stub() { // from class: androidx.car.app.utils.RemoteUtils.1
            @Override // androidx.car.app.IOnDoneCallback
            public void onSuccess(androidx.car.app.serialization.Bundleable bundleable) {
                onDoneCallback.onSuccess(bundleable);
            }

            @Override // androidx.car.app.IOnDoneCallback
            public void onFailure(androidx.car.app.serialization.Bundleable bundleable) {
                onDoneCallback.onFailure(bundleable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class SurfaceCallbackStub extends androidx.car.app.ISurfaceCallback.Stub {
        private final androidx.lifecycle.Lifecycle mLifecycle;
        private final androidx.car.app.SurfaceCallback mSurfaceCallback;

        SurfaceCallbackStub(androidx.lifecycle.Lifecycle lifecycle, androidx.car.app.SurfaceCallback surfaceCallback) {
            this.mLifecycle = lifecycle;
            this.mSurfaceCallback = surfaceCallback;
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceAvailable(final androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(this.mLifecycle, iOnDoneCallback, "onSurfaceAvailable", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.utils.RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda7
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m66x37c861a2(bundleable);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onSurfaceAvailable$0$androidx-car-app-utils-RemoteUtils$SurfaceCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m66x37c861a2(androidx.car.app.serialization.Bundleable bundleable) throws androidx.car.app.serialization.BundlerException {
            this.mSurfaceCallback.onSurfaceAvailable((androidx.car.app.SurfaceContainer) bundleable.get());
            return null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onVisibleAreaChanged(final android.graphics.Rect rect, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(this.mLifecycle, iOnDoneCallback, "onVisibleAreaChanged", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.utils.RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m68xaf1354a8(rect);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onVisibleAreaChanged$1$androidx-car-app-utils-RemoteUtils$SurfaceCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m68xaf1354a8(android.graphics.Rect rect) throws androidx.car.app.serialization.BundlerException {
            this.mSurfaceCallback.onVisibleAreaChanged(rect);
            return null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onStableAreaChanged(final android.graphics.Rect rect, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(this.mLifecycle, iOnDoneCallback, "onStableAreaChanged", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.utils.RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda2
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m65x93973048(rect);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onStableAreaChanged$2$androidx-car-app-utils-RemoteUtils$SurfaceCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m65x93973048(android.graphics.Rect rect) throws androidx.car.app.serialization.BundlerException {
            this.mSurfaceCallback.onStableAreaChanged(rect);
            return null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        public void onSurfaceDestroyed(final androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(this.mLifecycle, iOnDoneCallback, "onSurfaceDestroyed", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.utils.RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda1
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m67xde96e8ef(bundleable);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onSurfaceDestroyed$3$androidx-car-app-utils-RemoteUtils$SurfaceCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m67xde96e8ef(androidx.car.app.serialization.Bundleable bundleable) throws androidx.car.app.serialization.BundlerException {
            this.mSurfaceCallback.onSurfaceDestroyed((androidx.car.app.SurfaceContainer) bundleable.get());
            return null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        @androidx.car.app.annotations.RequiresCarApi(2)
        public void onScroll(final float f, final float f2) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(this.mLifecycle, "onScroll", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.utils.RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda3
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m64x3d2f790d(f, f2);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onScroll$4$androidx-car-app-utils-RemoteUtils$SurfaceCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m64x3d2f790d(float f, float f2) throws androidx.car.app.serialization.BundlerException {
            this.mSurfaceCallback.onScroll(f, f2);
            return null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        @androidx.car.app.annotations.RequiresCarApi(2)
        public void onFling(final float f, final float f2) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(this.mLifecycle, "onFling", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.utils.RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda5
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m62xdfc586b5(f, f2);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onFling$5$androidx-car-app-utils-RemoteUtils$SurfaceCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m62xdfc586b5(float f, float f2) throws androidx.car.app.serialization.BundlerException {
            this.mSurfaceCallback.onFling(f, f2);
            return null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        @androidx.car.app.annotations.RequiresCarApi(2)
        public void onScale(final float f, final float f2, final float f3) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(this.mLifecycle, "onScale", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.utils.RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda4
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m63x6ea0bd66(f, f2, f3);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onScale$6$androidx-car-app-utils-RemoteUtils$SurfaceCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m63x6ea0bd66(float f, float f2, float f3) throws androidx.car.app.serialization.BundlerException {
            this.mSurfaceCallback.onScale(f, f2, f3);
            return null;
        }

        @Override // androidx.car.app.ISurfaceCallback
        @androidx.car.app.annotations.RequiresCarApi(5)
        public void onClick(final float f, final float f2) throws android.os.RemoteException {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(this.mLifecycle, "onClick", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.utils.RemoteUtils$SurfaceCallbackStub$$ExternalSyntheticLambda6
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m61xa15b6dc7(f, f2);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onClick$7$androidx-car-app-utils-RemoteUtils$SurfaceCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m61xa15b6dc7(float f, float f2) throws androidx.car.app.serialization.BundlerException {
            this.mSurfaceCallback.onClick(f, f2);
            return null;
        }
    }

    private RemoteUtils() {
    }
}
