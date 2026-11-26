package android.support.car.content.pm;

/* JADX INFO: loaded from: classes.dex */
public class CarPackageManagerEmbedded extends android.support.car.content.pm.CarPackageManager {
    private final android.car.content.pm.CarPackageManager mManager;

    public CarPackageManagerEmbedded(java.lang.Object obj) {
        this.mManager = (android.car.content.pm.CarPackageManager) obj;
    }

    public android.car.content.pm.CarPackageManager getManager() {
        return this.mManager;
    }

    @Override // android.support.car.content.pm.CarPackageManager
    public boolean isActivityAllowedWhileDriving(java.lang.String str, java.lang.String str2) throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.isActivityAllowedWhileDriving(str, str2);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.content.pm.CarPackageManager
    public boolean isServiceAllowedWhileDriving(java.lang.String str, java.lang.String str2) throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.isServiceAllowedWhileDriving(str, str2);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarManagerBase
    public void onCarDisconnected() {
    }
}
