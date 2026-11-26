package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public class PanModeDelegateImpl implements androidx.car.app.navigation.model.PanModeDelegate {
    private final androidx.car.app.navigation.model.IPanModeListener mStub;

    @Override // androidx.car.app.navigation.model.PanModeDelegate
    public void sendPanModeChanged(boolean z, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.navigation.model.IPanModeListener) java.util.Objects.requireNonNull(this.mStub)).onPanModeChanged(z, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    private PanModeDelegateImpl(androidx.car.app.navigation.model.PanModeListener panModeListener) {
        this.mStub = new androidx.car.app.navigation.model.PanModeDelegateImpl.PanModeListenerStub(panModeListener);
    }

    private PanModeDelegateImpl() {
        this.mStub = null;
    }

    static androidx.car.app.navigation.model.PanModeDelegate create(androidx.car.app.navigation.model.PanModeListener panModeListener) {
        return new androidx.car.app.navigation.model.PanModeDelegateImpl(panModeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class PanModeListenerStub extends androidx.car.app.navigation.model.IPanModeListener.Stub {
        private final androidx.car.app.navigation.model.PanModeListener mListener;

        PanModeListenerStub(androidx.car.app.navigation.model.PanModeListener panModeListener) {
            this.mListener = panModeListener;
        }

        @Override // androidx.car.app.navigation.model.IPanModeListener
        public void onPanModeChanged(final boolean z, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onPanModeChanged", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.navigation.model.PanModeDelegateImpl$PanModeListenerStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m60xa5766d47(z);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onPanModeChanged$0$androidx-car-app-navigation-model-PanModeDelegateImpl$PanModeListenerStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m60xa5766d47(boolean z) throws androidx.car.app.serialization.BundlerException {
            this.mListener.onPanModeChanged(z);
            return null;
        }
    }
}
