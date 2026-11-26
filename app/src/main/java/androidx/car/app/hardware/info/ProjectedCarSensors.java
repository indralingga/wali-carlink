package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
public class ProjectedCarSensors implements androidx.car.app.hardware.info.CarSensors {
    private static final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> UNIMPLEMENTED_FLOAT_LIST = new androidx.car.app.hardware.common.CarValue<>(null, 0, 2);
    private final androidx.car.app.hardware.common.CarResultStubMap<androidx.car.app.hardware.info.Accelerometer, java.lang.Integer> mAccelerometerCarResultStubMap;
    final androidx.car.app.hardware.common.CarHardwareHostDispatcher mCarHardwareHostDispatcher;
    private final androidx.car.app.hardware.common.CarResultStubMap<androidx.car.app.hardware.info.CarHardwareLocation, java.lang.Integer> mCarHardwareLocationCarResultStubMap;
    private final androidx.car.app.hardware.common.CarResultStubMap<androidx.car.app.hardware.info.Compass, java.lang.Integer> mCompassCarResultStubMap;
    private final androidx.car.app.hardware.common.CarResultStubMap<androidx.car.app.hardware.info.Gyroscope, java.lang.Integer> mGyroscopeCarResultStubMap;

    public ProjectedCarSensors(androidx.car.app.hardware.common.CarHardwareHostDispatcher carHardwareHostDispatcher) {
        this.mCarHardwareHostDispatcher = (androidx.car.app.hardware.common.CarHardwareHostDispatcher) java.util.Objects.requireNonNull(carHardwareHostDispatcher);
        androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> carValue = UNIMPLEMENTED_FLOAT_LIST;
        this.mAccelerometerCarResultStubMap = new androidx.car.app.hardware.common.CarResultStubMap<>(20, new androidx.car.app.hardware.info.Accelerometer(carValue), carHardwareHostDispatcher);
        this.mGyroscopeCarResultStubMap = new androidx.car.app.hardware.common.CarResultStubMap<>(22, new androidx.car.app.hardware.info.Gyroscope(carValue), carHardwareHostDispatcher);
        this.mCompassCarResultStubMap = new androidx.car.app.hardware.common.CarResultStubMap<>(21, new androidx.car.app.hardware.info.Compass(carValue), carHardwareHostDispatcher);
        this.mCarHardwareLocationCarResultStubMap = new androidx.car.app.hardware.common.CarResultStubMap<>(23, new androidx.car.app.hardware.info.CarHardwareLocation(new androidx.car.app.hardware.common.CarValue(null, 0L, 2)), carHardwareHostDispatcher);
    }

    @Override // androidx.car.app.hardware.info.CarSensors
    public void addAccelerometerListener(int i, java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Accelerometer> onCarDataAvailableListener) {
        this.mAccelerometerCarResultStubMap.addListener(java.lang.Integer.valueOf(i), (java.util.concurrent.Executor) java.util.Objects.requireNonNull(executor), (androidx.car.app.hardware.common.OnCarDataAvailableListener) java.util.Objects.requireNonNull(onCarDataAvailableListener));
    }

    @Override // androidx.car.app.hardware.info.CarSensors
    public void removeAccelerometerListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Accelerometer> onCarDataAvailableListener) {
        this.mAccelerometerCarResultStubMap.removeListener((androidx.car.app.hardware.common.OnCarDataAvailableListener) java.util.Objects.requireNonNull(onCarDataAvailableListener));
    }

    @Override // androidx.car.app.hardware.info.CarSensors
    public void addGyroscopeListener(int i, java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Gyroscope> onCarDataAvailableListener) {
        this.mGyroscopeCarResultStubMap.addListener(java.lang.Integer.valueOf(i), (java.util.concurrent.Executor) java.util.Objects.requireNonNull(executor), (androidx.car.app.hardware.common.OnCarDataAvailableListener) java.util.Objects.requireNonNull(onCarDataAvailableListener));
    }

    @Override // androidx.car.app.hardware.info.CarSensors
    public void removeGyroscopeListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Gyroscope> onCarDataAvailableListener) {
        this.mGyroscopeCarResultStubMap.removeListener((androidx.car.app.hardware.common.OnCarDataAvailableListener) java.util.Objects.requireNonNull(onCarDataAvailableListener));
    }

    @Override // androidx.car.app.hardware.info.CarSensors
    public void addCompassListener(int i, java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Compass> onCarDataAvailableListener) {
        this.mCompassCarResultStubMap.addListener(java.lang.Integer.valueOf(i), (java.util.concurrent.Executor) java.util.Objects.requireNonNull(executor), (androidx.car.app.hardware.common.OnCarDataAvailableListener) java.util.Objects.requireNonNull(onCarDataAvailableListener));
    }

    @Override // androidx.car.app.hardware.info.CarSensors
    public void removeCompassListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Compass> onCarDataAvailableListener) {
        this.mCompassCarResultStubMap.removeListener((androidx.car.app.hardware.common.OnCarDataAvailableListener) java.util.Objects.requireNonNull(onCarDataAvailableListener));
    }

    @Override // androidx.car.app.hardware.info.CarSensors
    public void addCarHardwareLocationListener(int i, java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.CarHardwareLocation> onCarDataAvailableListener) {
        this.mCarHardwareLocationCarResultStubMap.addListener(java.lang.Integer.valueOf(i), (java.util.concurrent.Executor) java.util.Objects.requireNonNull(executor), (androidx.car.app.hardware.common.OnCarDataAvailableListener) java.util.Objects.requireNonNull(onCarDataAvailableListener));
    }

    @Override // androidx.car.app.hardware.info.CarSensors
    public void removeCarHardwareLocationListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.CarHardwareLocation> onCarDataAvailableListener) {
        this.mCarHardwareLocationCarResultStubMap.removeListener((androidx.car.app.hardware.common.OnCarDataAvailableListener) java.util.Objects.requireNonNull(onCarDataAvailableListener));
    }
}
