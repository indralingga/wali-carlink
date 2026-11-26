package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public class InputCallbackDelegateImpl implements androidx.car.app.model.InputCallbackDelegate {
    private final androidx.car.app.model.IInputCallback mCallback;

    @Override // androidx.car.app.model.InputCallbackDelegate
    public void sendInputSubmitted(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.IInputCallback) java.util.Objects.requireNonNull(this.mCallback)).onInputSubmitted(str, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    @Override // androidx.car.app.model.InputCallbackDelegate
    public void sendInputTextChanged(java.lang.String str, androidx.car.app.OnDoneCallback onDoneCallback) {
        try {
            ((androidx.car.app.model.IInputCallback) java.util.Objects.requireNonNull(this.mCallback)).onInputTextChanged(str, androidx.car.app.utils.RemoteUtils.createOnDoneCallbackStub(onDoneCallback));
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    public static androidx.car.app.model.InputCallbackDelegate create(androidx.car.app.model.InputCallback inputCallback) {
        return new androidx.car.app.model.InputCallbackDelegateImpl((androidx.car.app.model.InputCallback) java.util.Objects.requireNonNull(inputCallback));
    }

    private InputCallbackDelegateImpl(androidx.car.app.model.InputCallback inputCallback) {
        this.mCallback = new androidx.car.app.model.InputCallbackDelegateImpl.OnInputCallbackStub(inputCallback);
    }

    private InputCallbackDelegateImpl() {
        this.mCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class OnInputCallbackStub extends androidx.car.app.model.IInputCallback.Stub {
        private final androidx.car.app.model.InputCallback mCallback;

        OnInputCallbackStub(androidx.car.app.model.InputCallback inputCallback) {
            this.mCallback = inputCallback;
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputSubmitted(final java.lang.String str, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onInputSubmitted", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.InputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda0
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m48x52ef688c(str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onInputSubmitted$0$androidx-car-app-model-InputCallbackDelegateImpl$OnInputCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m48x52ef688c(java.lang.String str) throws androidx.car.app.serialization.BundlerException {
            this.mCallback.onInputSubmitted(str);
            return null;
        }

        @Override // androidx.car.app.model.IInputCallback
        public void onInputTextChanged(final java.lang.String str, androidx.car.app.IOnDoneCallback iOnDoneCallback) {
            androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(iOnDoneCallback, "onInputTextChanged", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.model.InputCallbackDelegateImpl$OnInputCallbackStub$$ExternalSyntheticLambda1
                @Override // androidx.car.app.utils.RemoteUtils.HostCall
                public final java.lang.Object dispatch() {
                    return this.f$0.m49x16cfd85f(str);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$onInputTextChanged$1$androidx-car-app-model-InputCallbackDelegateImpl$OnInputCallbackStub, reason: not valid java name */
        /* synthetic */ java.lang.Object m49x16cfd85f(java.lang.String str) throws androidx.car.app.serialization.BundlerException {
            this.mCallback.onInputTextChanged(str);
            return null;
        }
    }
}
