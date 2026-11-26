package android.support.car;

/* JADX INFO: loaded from: classes.dex */
public class CarInfoManagerEmbedded extends android.support.car.CarInfoManager {
    private final android.car.CarInfoManager mManager;

    CarInfoManagerEmbedded(java.lang.Object obj) {
        this.mManager = (android.car.CarInfoManager) obj;
    }

    @Override // android.support.car.CarInfoManager
    public int getDriverPosition() throws android.support.car.CarNotConnectedException {
        return 0;
    }

    @Override // android.support.car.CarInfoManager
    public java.lang.String getHeadunitManufacturer() throws android.support.car.CarNotConnectedException {
        return null;
    }

    @Override // android.support.car.CarInfoManager
    public java.lang.String getHeadunitModel() throws android.support.car.CarNotConnectedException {
        return null;
    }

    @Override // android.support.car.CarInfoManager
    public java.lang.String getHeadunitSoftwareBuild() throws android.support.car.CarNotConnectedException {
        return null;
    }

    @Override // android.support.car.CarInfoManager
    public java.lang.String getHeadunitSoftwareVersion() throws android.support.car.CarNotConnectedException {
        return null;
    }

    @Override // android.support.car.CarInfoManager
    public java.lang.String getManufacturer() throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.getManufacturer();
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarInfoManager
    public java.lang.String getModel() throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.getModel();
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarInfoManager
    public java.lang.String getModelYear() throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.getModelYear();
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarInfoManager
    public java.lang.String getVehicleId() throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.getVehicleId();
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarManagerBase
    public void onCarDisconnected() {
    }
}
