package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public class OnCheckedChangeDelegateImpl implements androidx.car.app.model.OnCheckedChangeDelegate {
    private final androidx.car.app.model.IOnCheckedChangeListener mStub;

    @Override // androidx.car.app.model.OnCheckedChangeDelegate
    public void sendCheckedChange(boolean z, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.IOnCheckedChangeListener) java.util.Objects.requireNonNull(this.mStub)).onCheckedChange(z, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    private OnCheckedChangeDelegateImpl(androidx.car.app.model.Toggle.OnCheckedChangeListener onCheckedChangeListener) {
        this.mStub = new androidx.car.app.model.OnCheckedChangeDelegateImpl.OnCheckedChangeListenerStub(onCheckedChangeListener);
    }

    private OnCheckedChangeDelegateImpl() {
        this.mStub = null;
    }

    static androidx.car.app.model.OnCheckedChangeDelegate create(androidx.car.app.model.Toggle.OnCheckedChangeListener onCheckedChangeListener) {
        return new androidx.car.app.model.OnCheckedChangeDelegateImpl(onCheckedChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class OnCheckedChangeListenerStub extends androidx.car.app.model.IOnCheckedChangeListener.Stub {
        private final androidx.car.app.model.Toggle.OnCheckedChangeListener mListener;

        OnCheckedChangeListenerStub(androidx.car.app.model.Toggle.OnCheckedChangeListener onCheckedChangeListener) {
            this.mListener = onCheckedChangeListener;
        }

        @Override // androidx.car.app.model.IOnCheckedChangeListener
        public void onCheckedChange(final boolean z, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onCheckedChange", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.OnCheckedChangeDelegateImpl$OnCheckedChangeListenerStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m50xd37d5aa3(z);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onCheckedChange$0$androidx-car-app-model-OnCheckedChangeDelegateImpl$OnCheckedChangeListenerStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m50xd37d5aa3(boolean z) throws androidx.car.app.serialization.BundlerException {
            this.mListener.onCheckedChange(z);
            return null;
        }
    }
}
