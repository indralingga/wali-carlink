package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public class OnContentRefreshDelegateImpl implements androidx.car.app.model.OnContentRefreshDelegate {
    private final androidx.car.app.model.IOnContentRefreshListener mListener;

    @Override // androidx.car.app.model.OnContentRefreshDelegate
    public void sendContentRefreshRequested(androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.IOnContentRefreshListener) java.util.Objects.requireNonNull(this.mListener)).onContentRefreshRequested(androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public static androidx.car.app.model.OnContentRefreshDelegate create(androidx.car.app.model.OnContentRefreshListener onContentRefreshListener) {
        return new androidx.car.app.model.OnContentRefreshDelegateImpl(onContentRefreshListener);
    }

    private OnContentRefreshDelegateImpl(androidx.car.app.model.OnContentRefreshListener onContentRefreshListener) {
        this.mListener = new androidx.car.app.model.OnContentRefreshDelegateImpl.OnContentRefreshListenerStub(onContentRefreshListener);
    }

    private OnContentRefreshDelegateImpl() {
        this.mListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class OnContentRefreshListenerStub extends androidx.car.app.model.IOnContentRefreshListener.Stub {
        private final androidx.car.app.model.OnContentRefreshListener mOnContentRefreshListener;

        OnContentRefreshListenerStub(androidx.car.app.model.OnContentRefreshListener onContentRefreshListener) {
            this.mOnContentRefreshListener = onContentRefreshListener;
        }

        @Override // androidx.car.app.model.IOnContentRefreshListener
        public void onContentRefreshRequested(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onClick", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.OnContentRefreshDelegateImpl$OnContentRefreshListenerStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m52xff9c1a9c();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onContentRefreshRequested$0$androidx-car-app-model-OnContentRefreshDelegateImpl$OnContentRefreshListenerStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m52xff9c1a9c() throws androidx.car.app.serialization.BundlerException {
            this.mOnContentRefreshListener.onContentRefreshRequested();
            return null;
        }
    }
}
