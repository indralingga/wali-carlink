package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
public class ProjectedCarInfo implements androidx.car.app.hardware.info.CarInfo {
    private final androidx.car.app.hardware.common.CarResultStub<androidx.car.app.hardware.info.EnergyLevel> mEnergyLevelCarResultStub;
    private final androidx.car.app.hardware.common.CarResultStub<androidx.car.app.hardware.info.EnergyProfile> mEnergyProfileCarResultStub;
    private final androidx.car.app.hardware.common.CarResultStub<androidx.car.app.hardware.info.EvStatus> mEvStatusCarResultStub;
    private final androidx.car.app.hardware.common.CarResultStub<androidx.car.app.hardware.info.Mileage> mMileageCarResultStub;
    private final androidx.car.app.hardware.common.CarResultStub<androidx.car.app.hardware.info.Model> mModelCarResultStub;
    private final androidx.car.app.hardware.common.CarResultStub<androidx.car.app.hardware.info.Speed> mSpeedCarResultStub;
    private final androidx.car.app.hardware.common.CarResultStub<androidx.car.app.hardware.info.TollCard> mTollCarResultStub;

    public ProjectedCarInfo(androidx.car.app.hardware.common.CarHardwareHostDispatcher carHardwareHostDispatcher) {
        this.mModelCarResultStub = new androidx.car.app.hardware.common.CarResultStub<>(1, null, true, new androidx.car.app.hardware.info.Model.Builder().build(), carHardwareHostDispatcher);
        this.mEnergyProfileCarResultStub = new androidx.car.app.hardware.common.CarResultStub<>(2, null, true, new androidx.car.app.hardware.info.EnergyProfile.Builder().build(), carHardwareHostDispatcher);
        this.mTollCarResultStub = new androidx.car.app.hardware.common.CarResultStub<>(3, null, false, new androidx.car.app.hardware.info.TollCard.Builder().build(), carHardwareHostDispatcher);
        this.mEnergyLevelCarResultStub = new androidx.car.app.hardware.common.CarResultStub<>(4, null, false, new androidx.car.app.hardware.info.EnergyLevel.Builder().build(), carHardwareHostDispatcher);
        this.mSpeedCarResultStub = new androidx.car.app.hardware.common.CarResultStub<>(5, null, false, new androidx.car.app.hardware.info.Speed.Builder().build(), carHardwareHostDispatcher);
        this.mMileageCarResultStub = new androidx.car.app.hardware.common.CarResultStub<>(6, null, false, new androidx.car.app.hardware.info.Mileage.Builder().build(), carHardwareHostDispatcher);
        this.mEvStatusCarResultStub = new androidx.car.app.hardware.common.CarResultStub<>(7, null, false, new androidx.car.app.hardware.info.EvStatus.Builder().build(), carHardwareHostDispatcher);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void fetchModel(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Model> onCarDataAvailableListener) {
        this.mModelCarResultStub.addListener(executor, onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void fetchEnergyProfile(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EnergyProfile> onCarDataAvailableListener) {
        this.mEnergyProfileCarResultStub.addListener(executor, onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void addTollListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.TollCard> onCarDataAvailableListener) {
        this.mTollCarResultStub.addListener(executor, onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void removeTollListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.TollCard> onCarDataAvailableListener) {
        this.mTollCarResultStub.removeListener(onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void addEnergyLevelListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EnergyLevel> onCarDataAvailableListener) {
        this.mEnergyLevelCarResultStub.addListener(executor, onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void removeEnergyLevelListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EnergyLevel> onCarDataAvailableListener) {
        this.mEnergyLevelCarResultStub.removeListener(onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void addSpeedListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Speed> onCarDataAvailableListener) {
        this.mSpeedCarResultStub.addListener(executor, onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void removeSpeedListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Speed> onCarDataAvailableListener) {
        this.mSpeedCarResultStub.removeListener(onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void addMileageListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Mileage> onCarDataAvailableListener) {
        this.mMileageCarResultStub.addListener(executor, onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void removeMileageListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Mileage> onCarDataAvailableListener) {
        this.mMileageCarResultStub.removeListener(onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void addEvStatusListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EvStatus> onCarDataAvailableListener) {
        this.mEvStatusCarResultStub.addListener(executor, onCarDataAvailableListener);
    }

    @Override // androidx.car.app.hardware.info.CarInfo
    public void removeEvStatusListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EvStatus> onCarDataAvailableListener) {
        this.mEvStatusCarResultStub.removeListener(onCarDataAvailableListener);
    }
}
