package androidx.car.app.hardware;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public interface CarHardwareManager extends androidx.car.app.managers.Manager {
    default androidx.car.app.hardware.info.CarInfo getCarInfo() {
        throw new java.lang.UnsupportedOperationException();
    }

    default androidx.car.app.hardware.info.CarSensors getCarSensors() {
        throw new java.lang.UnsupportedOperationException();
    }

    default androidx.car.app.hardware.climate.CarClimate getCarClimate() {
        throw new java.lang.UnsupportedOperationException();
    }

    static androidx.car.app.hardware.CarHardwareManager create(androidx.car.app.CarContext carContext, androidx.car.app.HostDispatcher hostDispatcher) {
        if (carContext.getCarAppApiLevel() < 3) {
            throw new androidx.car.app.HostException("Create CarHardwareManager failed", new java.lang.IllegalArgumentException("Attempted to retrieve CarHardwareManager service, but the host is less than 3"));
        }
        try {
            android.content.pm.ServiceInfo serviceInfo = androidx.car.app.CarAppMetadataHolderService.getServiceInfo(carContext);
            java.lang.String string = serviceInfo.metaData != null ? serviceInfo.metaData.getString("androidx.car.app.CarAppMetadataHolderService.CAR_HARDWARE_MANAGER") : null;
            if (string == null) {
                throw new java.lang.ClassNotFoundException("CarHardwareManager metadata could not be found");
            }
            return (androidx.car.app.hardware.CarHardwareManager) java.lang.Class.forName(string).getConstructor(androidx.car.app.CarContext.class, androidx.car.app.HostDispatcher.class).newInstance(carContext, hostDispatcher);
        } catch (android.content.pm.PackageManager.NameNotFoundException | java.lang.ReflectiveOperationException unused) {
            throw new java.lang.IllegalStateException("CarHardwareManager not configured. Did you forget to add a dependency on app-automotive or app-projected artifacts?");
        }
    }
}
