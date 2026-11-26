package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public class SearchCallbackDelegateImpl implements androidx.car.app.model.SearchCallbackDelegate {
    private final androidx.car.app.model.ISearchCallback mStubCallback;

    @Override // androidx.car.app.model.SearchCallbackDelegate
    public void sendSearchTextChanged(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.ISearchCallback) java.util.Objects.requireNonNull(this.mStubCallback)).onSearchTextChanged(str, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    @Override // androidx.car.app.model.SearchCallbackDelegate
    public void sendSearchSubmitted(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.ISearchCallback) java.util.Objects.requireNonNull(this.mStubCallback)).onSearchSubmitted(str, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    private SearchCallbackDelegateImpl(androidx.car.app.model.SearchTemplate.SearchCallback searchCallback) {
        this.mStubCallback = new androidx.car.app.model.SearchCallbackDelegateImpl.SearchCallbackStub(searchCallback);
    }

    private SearchCallbackDelegateImpl() {
        this.mStubCallback = null;
    }

    static androidx.car.app.model.SearchCallbackDelegate create(androidx.car.app.model.SearchTemplate.SearchCallback searchCallback) {
        return new androidx.car.app.model.SearchCallbackDelegateImpl(searchCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class SearchCallbackStub extends androidx.car.app.model.ISearchCallback.Stub {
        private final androidx.car.app.model.SearchTemplate.SearchCallback mCallback;

        SearchCallbackStub(androidx.car.app.model.SearchTemplate.SearchCallback searchCallback) {
            this.mCallback = searchCallback;
        }

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchTextChanged(final java.lang.String str, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onSearchTextChanged", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.SearchCallbackDelegateImpl$SearchCallbackStub$$ExternalSyntheticLambda1
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m56xa7c97055(str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onSearchTextChanged$0$androidx-car-app-model-SearchCallbackDelegateImpl$SearchCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m56xa7c97055(java.lang.String str) throws androidx.car.app.serialization.BundlerException {
            this.mCallback.onSearchTextChanged(str);
            return null;
        }

        @Override // androidx.car.app.model.ISearchCallback
        public void onSearchSubmitted(final java.lang.String str, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onSearchSubmitted", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.SearchCallbackDelegateImpl$SearchCallbackStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m55x5bd43f40(str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onSearchSubmitted$1$androidx-car-app-model-SearchCallbackDelegateImpl$SearchCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m55x5bd43f40(java.lang.String str) throws androidx.car.app.serialization.BundlerException {
            this.mCallback.onSearchSubmitted(str);
            return null;
        }
    }
}
