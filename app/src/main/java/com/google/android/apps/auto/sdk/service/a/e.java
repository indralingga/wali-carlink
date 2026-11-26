package com.google.android.apps.auto.sdk.service.a;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends android.support.car.CarInfoManager {
    private com.google.android.gms.car.CarInfoManager.CarInfo a;

    public e(com.google.android.gms.car.CarInfoManager carInfoManager) throws android.support.car.CarNotConnectedException {
        if (carInfoManager == null) {
            throw new java.lang.IllegalArgumentException("carInfoManager must be non-null.");
        }
        try {
            this.a = carInfoManager.loadCarInfo();
            carInfoManager.loadCarUiInfo();
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarInfoManager
    public final int getDriverPosition() throws android.support.car.CarNotConnectedException {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.a;
        if (carInfo == null) {
            throw new android.support.car.CarNotConnectedException();
        }
        int driverPosition = carInfo.getDriverPosition();
        if (driverPosition == 0) {
            return 1;
        }
        if (driverPosition != 1) {
            return driverPosition != 2 ? 0 : 3;
        }
        return 2;
    }

    @Override // android.support.car.CarInfoManager
    public final java.lang.String getHeadunitManufacturer() throws android.support.car.CarNotConnectedException {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.a;
        if (carInfo != null) {
            return carInfo.getManufacturer();
        }
        throw new android.support.car.CarNotConnectedException();
    }

    @Override // android.support.car.CarInfoManager
    public final java.lang.String getHeadunitModel() throws android.support.car.CarNotConnectedException {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.a;
        if (carInfo != null) {
            return carInfo.getHeadUnitModel();
        }
        throw new android.support.car.CarNotConnectedException();
    }

    @Override // android.support.car.CarInfoManager
    public final java.lang.String getHeadunitSoftwareBuild() throws android.support.car.CarNotConnectedException {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.a;
        if (carInfo != null) {
            return carInfo.getHeadUnitSoftwareBuild();
        }
        throw new android.support.car.CarNotConnectedException();
    }

    @Override // android.support.car.CarInfoManager
    public final java.lang.String getHeadunitSoftwareVersion() throws android.support.car.CarNotConnectedException {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.a;
        if (carInfo != null) {
            return carInfo.getHeadUnitSoftwareVersion();
        }
        throw new android.support.car.CarNotConnectedException();
    }

    @Override // android.support.car.CarInfoManager
    public final java.lang.String getManufacturer() throws android.support.car.CarNotConnectedException {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.a;
        if (carInfo != null) {
            return carInfo.getManufacturer();
        }
        throw new android.support.car.CarNotConnectedException();
    }

    @Override // android.support.car.CarInfoManager
    public final java.lang.String getModel() throws android.support.car.CarNotConnectedException {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.a;
        if (carInfo != null) {
            return carInfo.getModel();
        }
        throw new android.support.car.CarNotConnectedException();
    }

    @Override // android.support.car.CarInfoManager
    public final java.lang.String getModelYear() throws android.support.car.CarNotConnectedException {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.a;
        if (carInfo != null) {
            return carInfo.getModelYear();
        }
        throw new android.support.car.CarNotConnectedException();
    }

    @Override // android.support.car.CarInfoManager
    public final java.lang.String getVehicleId() throws android.support.car.CarNotConnectedException {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.a;
        if (carInfo != null) {
            return carInfo.getVehicleId();
        }
        throw new android.support.car.CarNotConnectedException();
    }

    @Override // android.support.car.CarManagerBase
    public final void onCarDisconnected() {
        this.a = null;
    }
}
