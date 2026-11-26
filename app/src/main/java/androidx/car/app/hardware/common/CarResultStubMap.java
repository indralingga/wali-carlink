package androidx.car.app.hardware.common;

/* JADX INFO: loaded from: classes.dex */
public class CarResultStubMap<T, U> {
    private final androidx.car.app.hardware.common.CarHardwareHostDispatcher mHostDispatcher;
    private final int mResultType;
    private final java.util.HashMap<U, androidx.car.app.hardware.common.CarResultStub<T>> mStubMap = new java.util.HashMap<>();
    private final T mUnsupportedValue;

    public CarResultStubMap(int i, T t, androidx.car.app.hardware.common.CarHardwareHostDispatcher carHardwareHostDispatcher) {
        this.mResultType = i;
        this.mUnsupportedValue = (T) java.util.Objects.requireNonNull(t);
        this.mHostDispatcher = (androidx.car.app.hardware.common.CarHardwareHostDispatcher) java.util.Objects.requireNonNull(carHardwareHostDispatcher);
    }

    public void addListener(U u, java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<T> onCarDataAvailableListener) {
        androidx.car.app.serialization.Bundleable bundleableCreate;
        java.util.Objects.requireNonNull(executor);
        java.util.Objects.requireNonNull(onCarDataAvailableListener);
        androidx.car.app.hardware.common.CarResultStub<T> carResultStub = this.mStubMap.get(u);
        if (carResultStub != null) {
            carResultStub.addListener(executor, onCarDataAvailableListener);
            return;
        }
        if (u == null) {
            bundleableCreate = null;
        } else {
            try {
                bundleableCreate = androidx.car.app.serialization.Bundleable.create(u);
            } catch (androidx.car.app.serialization.BundlerException unused) {
                throw new java.lang.IllegalArgumentException("Invalid params");
            }
        }
        androidx.car.app.hardware.common.CarResultStub<T> carResultStub2 = new androidx.car.app.hardware.common.CarResultStub<>(this.mResultType, bundleableCreate, false, this.mUnsupportedValue, this.mHostDispatcher);
        carResultStub2.addListener(executor, onCarDataAvailableListener);
        this.mStubMap.put(u, carResultStub2);
    }

    public void removeListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<T> onCarDataAvailableListener) {
        java.util.Objects.requireNonNull(onCarDataAvailableListener);
        java.util.Iterator<java.util.Map.Entry<U, androidx.car.app.hardware.common.CarResultStub<T>>> it = this.mStubMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().removeListener(onCarDataAvailableListener)) {
                it.remove();
            }
        }
    }
}
