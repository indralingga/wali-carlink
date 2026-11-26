package android.support.car.content.pm;

/* JADX INFO: loaded from: classes.dex */
public abstract class CarPackageManager implements android.support.car.CarManagerBase {
    public abstract boolean isActivityAllowedWhileDriving(java.lang.String str, java.lang.String str2) throws android.support.car.CarNotConnectedException;

    public abstract boolean isServiceAllowedWhileDriving(java.lang.String str, java.lang.String str2) throws android.support.car.CarNotConnectedException;
}
