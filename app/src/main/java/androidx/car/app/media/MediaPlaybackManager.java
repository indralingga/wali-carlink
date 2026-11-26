package androidx.car.app.media;

/* JADX INFO: loaded from: classes.dex */
public class MediaPlaybackManager implements androidx.car.app.managers.Manager {
    private final androidx.car.app.HostDispatcher mHostDispatcher;

    public void registerMediaPlaybackToken(android.support.v4.media.session.MediaSessionCompat.Token token) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        try {
            final androidx.car.app.serialization.Bundleable bundleableCreate = androidx.car.app.serialization.Bundleable.create(token);
            this.mHostDispatcher.dispatch(androidx.car.app.CarContext.MEDIA_PLAYBACK_SERVICE, "registerMediaSessionToken", new androidx.car.app.HostCall() { // from class: androidx.car.app.media.MediaPlaybackManager$$ExternalSyntheticLambda0
                @Override // androidx.car.app.HostCall
                public final java.lang.Object dispatch(java.lang.Object obj) {
                    return androidx.car.app.media.MediaPlaybackManager.lambda$registerMediaPlaybackToken$0(bundleableCreate, (androidx.car.app.media.IMediaPlaybackHost) obj);
                }
            });
        } catch (androidx.car.app.serialization.BundlerException e) {
            throw new java.lang.IllegalArgumentException("Serialization failure", e);
        }
    }

    static /* synthetic */ java.lang.Object lambda$registerMediaPlaybackToken$0(androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.media.IMediaPlaybackHost iMediaPlaybackHost) throws android.os.RemoteException {
        iMediaPlaybackHost.registerMediaSessionToken(bundleable);
        return null;
    }

    public static androidx.car.app.media.MediaPlaybackManager create(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher, androidx.lifecycle.Lifecycle lifecycle) {
        java.util.Objects.requireNonNull(carContext);
        java.util.Objects.requireNonNull(hostDispatcher);
        java.util.Objects.requireNonNull(lifecycle);
        return new androidx.car.app.media.MediaPlaybackManager(carContext, hostDispatcher, lifecycle);
    }

    protected MediaPlaybackManager(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher, final androidx.lifecycle.Lifecycle lifecycle) {
        java.util.Objects.requireNonNull(carContext);
        this.mHostDispatcher = (androidx.car.app.HostDispatcher) java.util.Objects.requireNonNull(hostDispatcher);
        lifecycle.addObserver(new androidx.lifecycle.DefaultLifecycleObserver() { // from class: androidx.car.app.media.MediaPlaybackManager.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
                lifecycle.removeObserver(this);
            }
        });
    }
}
