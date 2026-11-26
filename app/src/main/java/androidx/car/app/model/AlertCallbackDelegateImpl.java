package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public class AlertCallbackDelegateImpl implements androidx.car.app.model.AlertCallbackDelegate {
    private final androidx.car.app.model.IAlertCallback mCallback;

    static androidx.car.app.model.AlertCallbackDelegate create(androidx.car.app.model.AlertCallback alertCallback) {
        return new androidx.car.app.model.AlertCallbackDelegateImpl(alertCallback);
    }

    private AlertCallbackDelegateImpl(androidx.car.app.model.AlertCallback alertCallback) {
        this.mCallback = new androidx.car.app.model.AlertCallbackDelegateImpl.AlertCallbackStub(alertCallback);
    }

    private AlertCallbackDelegateImpl() {
        this.mCallback = null;
    }

    @Override // androidx.car.app.model.AlertCallbackDelegate
    public void sendCancel(int i, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.IAlertCallback) java.util.Objects.requireNonNull(this.mCallback)).onAlertCancelled(i, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    @Override // androidx.car.app.model.AlertCallbackDelegate
    public void sendDismiss(androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.IAlertCallback) java.util.Objects.requireNonNull(this.mCallback)).onAlertDismissed(androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class AlertCallbackStub extends androidx.car.app.model.IAlertCallback.Stub {
        private final androidx.car.app.model.AlertCallback mCallback;

        AlertCallbackStub(androidx.car.app.model.AlertCallback alertCallback) {
            this.mCallback = alertCallback;
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertCancelled(final int i, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onCancel", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.AlertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda1
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m46x74881a4b(i);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onAlertCancelled$0$androidx-car-app-model-AlertCallbackDelegateImpl$AlertCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m46x74881a4b(int i) throws androidx.car.app.serialization.BundlerException {
            this.mCallback.onCancel(i);
            return null;
        }

        @Override // androidx.car.app.model.IAlertCallback
        public void onAlertDismissed(androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onDismiss", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.AlertCallbackDelegateImpl$AlertCallbackStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m47xeacf1252();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onAlertDismissed$1$androidx-car-app-model-AlertCallbackDelegateImpl$AlertCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m47xeacf1252() throws androidx.car.app.serialization.BundlerException {
            this.mCallback.onDismiss();
            return null;
        }
    }
}
