package androidx.car.app.hardware.common;

/* JADX INFO: loaded from: classes.dex */
public class CarResultStub<T> extends androidx.car.app.hardware.ICarHardwareResult.Stub {
    private final androidx.car.app.serialization.Bundleable mBundle;
    private final androidx.car.app.hardware.common.CarHardwareHostDispatcher mHostDispatcher;
    private final boolean mIsSingleShot;
    private final java.util.Map<androidx.car.app.hardware.common.OnCarDataAvailableListener<T>, java.util.concurrent.Executor> mListeners = new java.util.HashMap();
    private final int mResultType;
    private final T mUnsupportedValue;

    public CarResultStub(int i, androidx.car.app.serialization.Bundleable bundleable, boolean z, T t, androidx.car.app.hardware.common.CarHardwareHostDispatcher carHardwareHostDispatcher) {
        this.mHostDispatcher = (androidx.car.app.hardware.common.CarHardwareHostDispatcher) java.util.Objects.requireNonNull(carHardwareHostDispatcher);
        this.mResultType = i;
        this.mBundle = bundleable;
        this.mIsSingleShot = z;
        this.mUnsupportedValue = (T) java.util.Objects.requireNonNull(t);
    }

    public void addListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<T> onCarDataAvailableListener) {
        boolean z = !this.mListeners.isEmpty();
        this.mListeners.put((androidx.car.app.hardware.common.OnCarDataAvailableListener) java.util.Objects.requireNonNull(onCarDataAvailableListener), executor);
        if (z) {
            return;
        }
        if (this.mIsSingleShot) {
            this.mHostDispatcher.dispatchGetCarHardwareResult(this.mResultType, this.mBundle, this);
        } else {
            this.mHostDispatcher.dispatchSubscribeCarHardwareResult(this.mResultType, this.mBundle, this);
        }
    }

    public boolean removeListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<T> onCarDataAvailableListener) {
        this.mListeners.remove(java.util.Objects.requireNonNull(onCarDataAvailableListener));
        if (!this.mListeners.isEmpty()) {
            return false;
        }
        if (this.mIsSingleShot) {
            return true;
        }
        this.mHostDispatcher.dispatchUnsubscribeCarHardwareResult(this.mResultType, this.mBundle);
        return true;
    }

    @Override // androidx.car.app.hardware.ICarHardwareResult
    public void onCarHardwareResult(int i, final boolean z, final androidx.car.app.serialization.Bundleable bundleable, android.os.IBinder iBinder) throws android.os.RemoteException {
        androidx.car.app.utils.RemoteUtils.dispatchCallFromHost(androidx.car.app.IOnDoneCallback.Stub.asInterface(iBinder), "onCarHardwareResult", new androidx.car.app.utils.RemoteUtils.HostCall() { // from class: androidx.car.app.hardware.common.CarResultStub$$ExternalSyntheticLambda0
            @Override // androidx.car.app.utils.RemoteUtils.HostCall
            public final java.lang.Object dispatch() {
                return this.f$0.m42x728c9e74(z, bundleable);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onCarHardwareResult$0$androidx-car-app-hardware-common-CarResultStub, reason: not valid java name */
    /* synthetic */ java.lang.Object m42x728c9e74(boolean z, androidx.car.app.serialization.Bundleable bundleable) throws androidx.car.app.serialization.BundlerException {
        notifyResults(z, bundleable);
        return null;
    }

    private void notifyResults(boolean z, androidx.car.app.serialization.Bundleable bundleable) throws androidx.car.app.serialization.BundlerException {
        final T tConvertAndRecast = z ? convertAndRecast(bundleable) : this.mUnsupportedValue;
        for (final java.util.Map.Entry<androidx.car.app.hardware.common.OnCarDataAvailableListener<T>, java.util.concurrent.Executor> entry : this.mListeners.entrySet()) {
            entry.getValue().execute(new java.lang.Runnable() { // from class: androidx.car.app.hardware.common.CarResultStub$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ((androidx.car.app.hardware.common.OnCarDataAvailableListener) entry.getKey()).onCarDataAvailable(tConvertAndRecast);
                }
            });
        }
        if (this.mIsSingleShot) {
            this.mListeners.clear();
        }
    }

    private T convertAndRecast(androidx.car.app.serialization.Bundleable bundleable) throws androidx.car.app.serialization.BundlerException {
        return (T) bundleable.get();
    }
}
