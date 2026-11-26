package androidx.car.app.hardware.common;

/* JADX INFO: loaded from: classes.dex */
public class CarHardwareHostDispatcher {
    private final androidx.car.app.HostDispatcher mHostDispatcher;
    private androidx.car.app.hardware.ICarHardwareHost mICarHardwareHost;

    public CarHardwareHostDispatcher(androidx.car.app.HostDispatcher hostDispatcher) {
        this.mHostDispatcher = (androidx.car.app.HostDispatcher) java.util.Objects.requireNonNull(hostDispatcher);
    }

    public void dispatchGetCarHardwareResult(final int i, final androidx.car.app.serialization.Bundleable bundleable, final androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) {
        java.util.Objects.requireNonNull(iCarHardwareResult);
        androidx.car.app.utils.RemoteUtils.dispatchCallToHost("getCarHardwareResult", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.hardware.common.CarHardwareHostDispatcher$$ExternalSyntheticLambda3
            @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
            public final java.lang.Object call() {
                return this.f$0.m39xa6282b03(i, bundleable, iCarHardwareResult);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$dispatchGetCarHardwareResult$0$androidx-car-app-hardware-common-CarHardwareHostDispatcher, reason: not valid java name */
    /* synthetic */ java.lang.Object m39xa6282b03(int i, androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) throws android.os.RemoteException {
        getHost().getCarHardwareResult(i, bundleable, iCarHardwareResult);
        return null;
    }

    public void dispatchSubscribeCarHardwareResult(final int i, final androidx.car.app.serialization.Bundleable bundleable, final androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) {
        java.util.Objects.requireNonNull(iCarHardwareResult);
        androidx.car.app.utils.RemoteUtils.dispatchCallToHost("subscribeCarHardwareResult", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.hardware.common.CarHardwareHostDispatcher$$ExternalSyntheticLambda0
            @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
            public final java.lang.Object call() {
                return this.f$0.m40x3fa73e96(i, bundleable, iCarHardwareResult);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$dispatchSubscribeCarHardwareResult$1$androidx-car-app-hardware-common-CarHardwareHostDispatcher, reason: not valid java name */
    /* synthetic */ java.lang.Object m40x3fa73e96(int i, androidx.car.app.serialization.Bundleable bundleable, androidx.car.app.hardware.ICarHardwareResult iCarHardwareResult) throws android.os.RemoteException {
        getHost().subscribeCarHardwareResult(i, bundleable, iCarHardwareResult);
        return null;
    }

    public void dispatchUnsubscribeCarHardwareResult(final int i, final androidx.car.app.serialization.Bundleable bundleable) {
        androidx.car.app.utils.RemoteUtils.dispatchCallToHost("unsubscribeCarHardwareResult", new androidx.car.app.utils.RemoteUtils.RemoteCall() { // from class: androidx.car.app.hardware.common.CarHardwareHostDispatcher$$ExternalSyntheticLambda1
            @Override // androidx.car.app.utils.RemoteUtils.RemoteCall
            public final java.lang.Object call() {
                return this.f$0.m41x41bbb8fc(i, bundleable);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$dispatchUnsubscribeCarHardwareResult$2$androidx-car-app-hardware-common-CarHardwareHostDispatcher, reason: not valid java name */
    /* synthetic */ java.lang.Object m41x41bbb8fc(int i, androidx.car.app.serialization.Bundleable bundleable) throws android.os.RemoteException {
        getHost().unsubscribeCarHardwareResult(i, bundleable);
        return null;
    }

    private androidx.car.app.hardware.ICarHardwareHost getHost() throws android.os.RemoteException {
        androidx.car.app.hardware.ICarHardwareHost iCarHardwareHost = this.mICarHardwareHost;
        if (iCarHardwareHost != null) {
            return iCarHardwareHost;
        }
        androidx.car.app.hardware.ICarHardwareHost iCarHardwareHost2 = (androidx.car.app.hardware.ICarHardwareHost) java.util.Objects.requireNonNull((androidx.car.app.hardware.ICarHardwareHost) this.mHostDispatcher.dispatchForResult(androidx.car.app.CarContext.CAR_SERVICE, "getHost(CarHardware)", new androidx.car.app.HostCall() { // from class: androidx.car.app.hardware.common.CarHardwareHostDispatcher$$ExternalSyntheticLambda2
            @Override // androidx.car.app.HostCall
            public final java.lang.Object dispatch(java.lang.Object obj) {
                return androidx.car.app.hardware.ICarHardwareHost.Stub.asInterface(((androidx.car.app.ICarHost) obj).getHost(androidx.car.app.CarContext.HARDWARE_SERVICE));
            }
        }));
        this.mICarHardwareHost = iCarHardwareHost2;
        return iCarHardwareHost2;
    }
}
