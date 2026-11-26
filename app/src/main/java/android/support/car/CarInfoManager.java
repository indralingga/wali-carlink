package android.support.car;

/* JADX INFO: loaded from: classes.dex */
public abstract class CarInfoManager implements android.support.car.CarManagerBase {
    public static final int DRIVER_SIDE_CENTER = 3;
    public static final int DRIVER_SIDE_LEFT = 1;
    public static final int DRIVER_SIDE_RIGHT = 2;
    public static final int DRIVER_SIDE_UNKNOWN = 0;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface DriverSide {
    }

    public abstract int getDriverPosition() throws android.support.car.CarNotConnectedException;

    public abstract java.lang.String getHeadunitManufacturer() throws android.support.car.CarNotConnectedException;

    public abstract java.lang.String getHeadunitModel() throws android.support.car.CarNotConnectedException;

    public abstract java.lang.String getHeadunitSoftwareBuild() throws android.support.car.CarNotConnectedException;

    public abstract java.lang.String getHeadunitSoftwareVersion() throws android.support.car.CarNotConnectedException;

    public abstract java.lang.String getManufacturer() throws android.support.car.CarNotConnectedException;

    public abstract java.lang.String getModel() throws android.support.car.CarNotConnectedException;

    public abstract java.lang.String getModelYear() throws android.support.car.CarNotConnectedException;

    public abstract java.lang.String getVehicleId() throws android.support.car.CarNotConnectedException;
}
