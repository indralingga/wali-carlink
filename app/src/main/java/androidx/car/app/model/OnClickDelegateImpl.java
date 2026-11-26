package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public class OnClickDelegateImpl implements androidx.car.app.model.OnClickDelegate {
    private final boolean mIsParkedOnly;
    private final androidx.car.app.model.IOnClickListener mListener;

    @Override // androidx.car.app.model.OnClickDelegate
    public boolean isParkedOnly() {
        return this.mIsParkedOnly;
    }

    @Override // androidx.car.app.model.OnClickDelegate
    public void sendClick(androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.IOnClickListener) java.util.Objects.requireNonNull(this.mListener)).onClick(androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    static androidx.car.app.model.OnClickDelegate create(androidx.car.app.model.OnClickListener onClickListener) {
        return new androidx.car.app.model.OnClickDelegateImpl(onClickListener, onClickListener instanceof androidx.car.app.model.ParkedOnlyOnClickListener);
    }

    private OnClickDelegateImpl(androidx.car.app.model.OnClickListener onClickListener, boolean z) {
        this.mListener = new androidx.car.app.model.OnClickDelegateImpl.OnClickListenerStub(onClickListener);
        this.mIsParkedOnly = z;
    }

    private OnClickDelegateImpl() {
        this.mListener = null;
        this.mIsParkedOnly = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class OnClickListenerStub extends androidx.car.app.model.IOnClickListener.Stub {
        private final androidx.car.app.model.OnClickListener mOnClickListener;

        OnClickListenerStub(androidx.car.app.model.OnClickListener onClickListener) {
            this.mOnClickListener = onClickListener;
        }

        @Override // androidx.car.app.model.IOnClickListener
        public void onClick(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onClick", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.OnClickDelegateImpl$OnClickListenerStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m51xba9c2d94();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onClick$0$androidx-car-app-model-OnClickDelegateImpl$OnClickListenerStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m51xba9c2d94() throws androidx.car.app.serialization.BundlerException {
            this.mOnClickListener.onClick();
            return null;
        }
    }
}
