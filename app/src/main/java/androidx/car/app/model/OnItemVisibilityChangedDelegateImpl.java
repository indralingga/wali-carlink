package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public class OnItemVisibilityChangedDelegateImpl implements androidx.car.app.model.OnItemVisibilityChangedDelegate {
    private final androidx.car.app.model.IOnItemVisibilityChangedListener mStub;

    @Override // androidx.car.app.model.OnItemVisibilityChangedDelegate
    public void sendItemVisibilityChanged(int i, int i2, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.IOnItemVisibilityChangedListener) java.util.Objects.requireNonNull(this.mStub)).onItemVisibilityChanged(i, i2, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    private OnItemVisibilityChangedDelegateImpl(androidx.car.app.model.ItemList.OnItemVisibilityChangedListener onItemVisibilityChangedListener) {
        this.mStub = new androidx.car.app.model.OnItemVisibilityChangedDelegateImpl.OnItemVisibilityChangedListenerStub(onItemVisibilityChangedListener);
    }

    private OnItemVisibilityChangedDelegateImpl() {
        this.mStub = null;
    }

    static androidx.car.app.model.OnItemVisibilityChangedDelegate create(androidx.car.app.model.ItemList.OnItemVisibilityChangedListener onItemVisibilityChangedListener) {
        return new androidx.car.app.model.OnItemVisibilityChangedDelegateImpl(onItemVisibilityChangedListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class OnItemVisibilityChangedListenerStub extends androidx.car.app.model.IOnItemVisibilityChangedListener.Stub {
        private final androidx.car.app.model.ItemList.OnItemVisibilityChangedListener mListener;

        OnItemVisibilityChangedListenerStub(androidx.car.app.model.ItemList.OnItemVisibilityChangedListener onItemVisibilityChangedListener) {
            this.mListener = onItemVisibilityChangedListener;
        }

        @Override // androidx.car.app.model.IOnItemVisibilityChangedListener
        public void onItemVisibilityChanged(final int i, final int i2, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onItemVisibilityChanged", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.OnItemVisibilityChangedDelegateImpl$OnItemVisibilityChangedListenerStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m53xb730acdb(i, i2);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onItemVisibilityChanged$0$androidx-car-app-model-OnItemVisibilityChangedDelegateImpl$OnItemVisibilityChangedListenerStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m53xb730acdb(int i, int i2) throws androidx.car.app.serialization.BundlerException {
            this.mListener.onItemVisibilityChanged(i, i2);
            return null;
        }
    }
}
