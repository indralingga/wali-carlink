package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public interface CarInfo {
    void addEnergyLevelListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EnergyLevel> onCarDataAvailableListener);

    void addEvStatusListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EvStatus> onCarDataAvailableListener);

    void addMileageListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Mileage> onCarDataAvailableListener);

    void addSpeedListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Speed> onCarDataAvailableListener);

    void addTollListener(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.TollCard> onCarDataAvailableListener);

    void fetchEnergyProfile(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EnergyProfile> onCarDataAvailableListener);

    void fetchModel(java.util.concurrent.Executor executor, androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Model> onCarDataAvailableListener);

    void removeEnergyLevelListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EnergyLevel> onCarDataAvailableListener);

    void removeEvStatusListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.EvStatus> onCarDataAvailableListener);

    void removeMileageListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Mileage> onCarDataAvailableListener);

    void removeSpeedListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.Speed> onCarDataAvailableListener);

    void removeTollListener(androidx.car.app.hardware.common.OnCarDataAvailableListener<androidx.car.app.hardware.info.TollCard> onCarDataAvailableListener);
}
