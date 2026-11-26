package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(6)
public class TabCallbackDelegateImpl implements androidx.car.app.model.TabCallbackDelegate {
    private final androidx.car.app.model.ITabCallback mStubCallback;

    @Override // androidx.car.app.model.TabCallbackDelegate
    public void sendTabSelected(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.ITabCallback) java.util.Objects.requireNonNull(this.mStubCallback)).onTabSelected(str, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    private TabCallbackDelegateImpl(androidx.car.app.model.TabTemplate.TabCallback tabCallback) {
        this.mStubCallback = new androidx.car.app.model.TabCallbackDelegateImpl.TabCallbackStub(tabCallback);
    }

    private TabCallbackDelegateImpl() {
        this.mStubCallback = null;
    }

    static androidx.car.app.model.TabCallbackDelegate create(androidx.car.app.model.TabTemplate.TabCallback tabCallback) {
        return new androidx.car.app.model.TabCallbackDelegateImpl(tabCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class TabCallbackStub extends androidx.car.app.model.ITabCallback.Stub {
        private final androidx.car.app.model.TabTemplate.TabCallback mCallback;

        TabCallbackStub(androidx.car.app.model.TabTemplate.TabCallback tabCallback) {
            this.mCallback = tabCallback;
        }

        @Override // androidx.car.app.model.ITabCallback
        public void onTabSelected(final java.lang.String str, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onTabSelected", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.TabCallbackDelegateImpl$TabCallbackStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m57x7d0e011a(str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onTabSelected$0$androidx-car-app-model-TabCallbackDelegateImpl$TabCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m57x7d0e011a(java.lang.String str) throws androidx.car.app.serialization.BundlerException {
            this.mCallback.onTabSelected(str);
            return null;
        }
    }
}
