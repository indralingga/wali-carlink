package androidx.car.app.hardware;

/* JADX INFO: loaded from: classes.dex */
public class ProjectedCarHardwareManager implements androidx.car.app.hardware.CarHardwareManager {
    private final androidx.car.app.hardware.info.ProjectedCarInfo mVehicleInfo;
    private final androidx.car.app.hardware.info.ProjectedCarSensors mVehicleSensors;

    @Override // androidx.car.app.hardware.CarHardwareManager
    public androidx.car.app.hardware.info.CarInfo getCarInfo() {
        return this.mVehicleInfo;
    }

    @Override // androidx.car.app.hardware.CarHardwareManager
    public androidx.car.app.hardware.info.CarSensors getCarSensors() {
        return this.mVehicleSensors;
    }

    public ProjectedCarHardwareManager(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher) {
        androidx.car.app.hardware.common.CarHardwareHostDispatcher carHardwareHostDispatcher = new androidx.car.app.hardware.common.CarHardwareHostDispatcher(hostDispatcher);
        this.mVehicleInfo = new androidx.car.app.hardware.info.ProjectedCarInfo(carHardwareHostDispatcher);
        this.mVehicleSensors = new androidx.car.app.hardware.info.ProjectedCarSensors(carHardwareHostDispatcher);
    }
}
