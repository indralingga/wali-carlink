package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public class OnSelectedDelegateImpl implements androidx.car.app.model.OnSelectedDelegate {
    private final androidx.car.app.model.IOnSelectedListener mStub;

    @Override // androidx.car.app.model.OnSelectedDelegate
    public void sendSelected(int i, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.IOnSelectedListener) java.util.Objects.requireNonNull(this.mStub)).onSelected(i, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    private OnSelectedDelegateImpl(androidx.car.app.model.ItemList.OnSelectedListener onSelectedListener) {
        this.mStub = new androidx.car.app.model.OnSelectedDelegateImpl.OnSelectedListenerStub(onSelectedListener);
    }

    private OnSelectedDelegateImpl() {
        this.mStub = null;
    }

    static androidx.car.app.model.OnSelectedDelegate create(androidx.car.app.model.ItemList.OnSelectedListener onSelectedListener) {
        return new androidx.car.app.model.OnSelectedDelegateImpl(onSelectedListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class OnSelectedListenerStub extends androidx.car.app.model.IOnSelectedListener.Stub {
        private final androidx.car.app.model.ItemList.OnSelectedListener mListener;

        OnSelectedListenerStub(androidx.car.app.model.ItemList.OnSelectedListener onSelectedListener) {
            this.mListener = onSelectedListener;
        }

        @Override // androidx.car.app.model.IOnSelectedListener
        public void onSelected(final int i, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onSelectedListener", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.OnSelectedDelegateImpl$OnSelectedListenerStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m54x5a7f46f5(i);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onSelected$0$androidx-car-app-model-OnSelectedDelegateImpl$OnSelectedListenerStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m54x5a7f46f5(int i) throws androidx.car.app.serialization.BundlerException {
            this.mListener.onSelected(i);
            return null;
        }
    }
}
