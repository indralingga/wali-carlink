package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public final class HostDispatcher {
    private androidx.car.app.IAppHost mAppHost;
    private androidx.car.app.ICarHost mCarHost;
    private androidx.car.app.constraints.IConstraintHost mConstraintHost;
    private androidx.car.app.navigation.INavigationHost mNavigationHost;
    private androidx.car.app.media.IMediaPlaybackHost mPlaybackMediaHost;
    private androidx.car.app.suggestion.ISuggestionHost mSuggestionHost;

    public <ServiceT, ReturnT> ReturnT dispatchForResult(final java.lang.String str, final java.lang.String str2, final androidx.car.app.HostCall<ServiceT, ReturnT> hostCall) throws android.os.RemoteException {
        return (ReturnT) androidx.car.app.utils.RemoteUtils.dispatchCallToHostForResult(str2, new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.HostDispatcher$$ExternalSyntheticLambda0
            @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
            public final java.lang.Object call() {
                return this.f$0.m32lambda$dispatchForResult$0$androidxcarappHostDispatcher(str, str2, hostCall);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$dispatchForResult$0$androidx-car-app-HostDispatcher, reason: not valid java name */
    /* synthetic */ java.lang.Object m32lambda$dispatchForResult$0$androidxcarappHostDispatcher(java.lang.String str, java.lang.String str2, androidx.car.app.HostCall hostCall) throws android.os.RemoteException {
        android.os.IInterface host = getHost(str);
        if (host == null) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG_DISPATCH, "Could not retrieve host while dispatching call " + str2);
            return null;
        }
        return hostCall.dispatch(host);
    }

    public <ServiceT, ReturnT> void dispatch(final java.lang.String str, final java.lang.String str2, final androidx.car.app.HostCall<ServiceT, ReturnT> hostCall) {
        androidx.car.app.utils.RemoteUtils.dispatchCallToHost(str2, new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.HostDispatcher$$ExternalSyntheticLambda1
            @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
            public final java.lang.Object call() {
                return this.f$0.m31lambda$dispatch$1$androidxcarappHostDispatcher(str, str2, hostCall);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$dispatch$1$androidx-car-app-HostDispatcher, reason: not valid java name */
    /* synthetic */ java.lang.Object m31lambda$dispatch$1$androidxcarappHostDispatcher(java.lang.String str, java.lang.String str2, androidx.car.app.HostCall hostCall) throws android.os.RemoteException {
        android.os.IInterface host = getHost(str);
        if (host == null) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG_DISPATCH, "Could not retrieve host while dispatching call " + str2);
            return null;
        }
        hostCall.dispatch(host);
        return null;
    }

    public void setCarHost(androidx.car.app.ICarHost iCarHost) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        resetHosts();
        this.mCarHost = iCarHost;
    }

    void resetHosts() {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        this.mCarHost = null;
        this.mAppHost = null;
        this.mNavigationHost = null;
    }

    android.os.IInterface getHost(java.lang.String str) throws android.os.RemoteException {
        if (this.mCarHost == null) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG_DISPATCH, "Host is not bound when attempting to retrieve host service");
            return null;
        }
        str.hashCode();
        switch (str) {
            case "constraints":
                if (this.mConstraintHost == null) {
                    this.mConstraintHost = (androidx.car.app.constraints.IConstraintHost) androidx.car.app.utils.RemoteUtils.dispatchCallToHostForResult("getHost(Constraints)", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.HostDispatcher$$ExternalSyntheticLambda3
                        @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
                        public final java.lang.Object call() {
                            return this.f$0.m34lambda$getHost$3$androidxcarappHostDispatcher();
                        }
                    });
                }
                return this.mConstraintHost;
            case "app":
                if (this.mAppHost == null) {
                    this.mAppHost = (androidx.car.app.IAppHost) androidx.car.app.utils.RemoteUtils.dispatchCallToHostForResult("getHost(App)", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.HostDispatcher$$ExternalSyntheticLambda2
                        @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
                        public final java.lang.Object call() {
                            return this.f$0.m33lambda$getHost$2$androidxcarappHostDispatcher();
                        }
                    });
                }
                return this.mAppHost;
            case "car":
                return this.mCarHost;
            case "suggestion":
                if (this.mSuggestionHost == null) {
                    this.mSuggestionHost = (androidx.car.app.suggestion.ISuggestionHost) androidx.car.app.utils.RemoteUtils.dispatchCallToHostForResult("getHost(Suggestion)", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.HostDispatcher$$ExternalSyntheticLambda4
                        @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
                        public final java.lang.Object call() {
                            return this.f$0.m35lambda$getHost$4$androidxcarappHostDispatcher();
                        }
                    });
                }
                return this.mSuggestionHost;
            case "media_playback":
                if (this.mPlaybackMediaHost == null) {
                    this.mPlaybackMediaHost = (androidx.car.app.media.IMediaPlaybackHost) androidx.car.app.utils.RemoteUtils.dispatchCallToHostForResult("getHost(Media)", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.HostDispatcher$$ExternalSyntheticLambda5
                        @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
                        public final java.lang.Object call() {
                            return this.f$0.m36lambda$getHost$5$androidxcarappHostDispatcher();
                        }
                    });
                }
                return this.mPlaybackMediaHost;
            case "navigation":
                if (this.mNavigationHost == null) {
                    this.mNavigationHost = (androidx.car.app.navigation.INavigationHost) androidx.car.app.utils.RemoteUtils.dispatchCallToHostForResult("getHost(Navigation)", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.HostDispatcher$$ExternalSyntheticLambda6
                        @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
                        public final java.lang.Object call() {
                            return this.f$0.m37lambda$getHost$6$androidxcarappHostDispatcher();
                        }
                    });
                }
                return this.mNavigationHost;
            default:
                throw new java.security.InvalidParameterException("Invalid host type: " + str);
        }
    }

    /* JADX INFO: renamed from: lambda$getHost$2$androidx-car-app-HostDispatcher, reason: not valid java name */
    /* synthetic */ androidx.car.app.IAppHost m33lambda$getHost$2$androidxcarappHostDispatcher() throws android.os.RemoteException {
        return androidx.car.app.IAppHost.Stub.asInterface(((androidx.car.app.ICarHost) java.util.Objects.requireNonNull(this.mCarHost)).getHost(androidx.car.app.CarContext.APP_SERVICE));
    }

    /* JADX INFO: renamed from: lambda$getHost$3$androidx-car-app-HostDispatcher, reason: not valid java name */
    /* synthetic */ androidx.car.app.constraints.IConstraintHost m34lambda$getHost$3$androidxcarappHostDispatcher() throws android.os.RemoteException {
        return androidx.car.app.constraints.IConstraintHost.Stub.asInterface(((androidx.car.app.ICarHost) java.util.Objects.requireNonNull(this.mCarHost)).getHost(androidx.car.app.CarContext.CONSTRAINT_SERVICE));
    }

    /* JADX INFO: renamed from: lambda$getHost$4$androidx-car-app-HostDispatcher, reason: not valid java name */
    /* synthetic */ androidx.car.app.suggestion.ISuggestionHost m35lambda$getHost$4$androidxcarappHostDispatcher() throws android.os.RemoteException {
        return androidx.car.app.suggestion.ISuggestionHost.Stub.asInterface(((androidx.car.app.ICarHost) java.util.Objects.requireNonNull(this.mCarHost)).getHost(androidx.car.app.CarContext.SUGGESTION_SERVICE));
    }

    /* JADX INFO: renamed from: lambda$getHost$5$androidx-car-app-HostDispatcher, reason: not valid java name */
    /* synthetic */ androidx.car.app.media.IMediaPlaybackHost m36lambda$getHost$5$androidxcarappHostDispatcher() throws android.os.RemoteException {
        return androidx.car.app.media.IMediaPlaybackHost.Stub.asInterface(((androidx.car.app.ICarHost) java.util.Objects.requireNonNull(this.mCarHost)).getHost(androidx.car.app.CarContext.MEDIA_PLAYBACK_SERVICE));
    }

    /* JADX INFO: renamed from: lambda$getHost$6$androidx-car-app-HostDispatcher, reason: not valid java name */
    /* synthetic */ androidx.car.app.navigation.INavigationHost m37lambda$getHost$6$androidxcarappHostDispatcher() throws android.os.RemoteException {
        return androidx.car.app.navigation.INavigationHost.Stub.asInterface(((androidx.car.app.ICarHost) java.util.Objects.requireNonNull(this.mCarHost)).getHost("navigation"));
    }
}
