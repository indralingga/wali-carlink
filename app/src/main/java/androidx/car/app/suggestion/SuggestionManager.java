package androidx.car.app.suggestion;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public class SuggestionManager implements androidx.car.app.managers.Manager {
    private final androidx.car.app.HostDispatcher mHostDispatcher;

    public void updateSuggestions(java.util.List<androidx.car.app.suggestion.model.Suggestion> list) {
        androidx.car.app.utils.ThreadUtils.checkMainThread();
        try {
            final androidx.car.app.serialization.Bundleable bundleableCreate = androidx.car.app.serialization.Bundleable.create(list);
            this.mHostDispatcher.dispatch(androidx.car.app.CarContext.SUGGESTION_SERVICE, "updateSuggestions", new androidx.car.app.HostCall() { // from class: androidx.car.app.suggestion.SuggestionManager$$ExternalSyntheticLambda0
                @Override // androidx.car.app.HostCall
                public final java.lang.Object dispatch(java.lang.Object obj) {
                    return androidx.car.app.suggestion.SuggestionManager.lambda$updateSuggestions$0(bundleableCreate, (androidx.car.app.suggestion.ISuggestionHost) obj);
                }
            });
        } catch (androidx.car.app.serialization.BundlerException e) {
            throw new java.lang.IllegalArgumentException("Serialization failure", e);
        }
    }

    static /* synthetic */ java.lang.Object lambda$updateSuggestions$0(androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.suggestion.ISuggestionHost iSuggestionHost) throws android.os.RemoteException {
        iSuggestionHost.updateSuggestions(bundleable);
        return null;
    }

    public static androidx.car.app.suggestion.SuggestionManager create(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher, androidx.lifecycle.Lifecycle lifecycle) {
        java.util.Objects.requireNonNull(carContext);
        java.util.Objects.requireNonNull(hostDispatcher);
        java.util.Objects.requireNonNull(lifecycle);
        return new androidx.car.app.suggestion.SuggestionManager(carContext, hostDispatcher, lifecycle);
    }

    protected SuggestionManager(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher, final androidx.lifecycle.Lifecycle lifecycle) {
        java.util.Objects.requireNonNull(carContext);
        this.mHostDispatcher = (androidx.car.app.HostDispatcher) java.util.Objects.requireNonNull(hostDispatcher);
        lifecycle.addObserver(new androidx.lifecycle.DefaultLifecycleObserver() { // from class: androidx.car.app.suggestion.SuggestionManager.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
                lifecycle.removeObserver(this);
            }
        });
    }
}
