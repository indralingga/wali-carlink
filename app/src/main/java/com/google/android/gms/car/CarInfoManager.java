package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarInfoManager {

    public interface CarInfo {
        java.lang.String getDisplayName();

        int getDriverPosition();

        java.lang.String getHeadUnitMake();

        java.lang.String getHeadUnitModel();

        int getHeadUnitProtocolMajorVersionNumber();

        int getHeadUnitProtocolMinorVersionNumber();

        java.lang.String getHeadUnitSoftwareBuild();

        java.lang.String getHeadUnitSoftwareVersion();

        java.lang.String getManufacturer();

        java.lang.String getModel();

        java.lang.String getModelYear();

        java.lang.String getNickname();

        java.lang.String getVehicleId();

        boolean isCanPlayNativeMediaDuringVr();

        boolean isHideBatteryLevel();

        boolean isHidePhoneSignal();

        boolean isHideProjectedClock();
    }

    public interface CarUiInfo {
        int[] getTouchpadDimensions();

        int getTouchscreenType();

        boolean hasDpad();

        boolean hasRotaryController();

        boolean hasSearchButton();

        boolean hasTouchpadForUiNavigation();

        boolean hasTouchscreen();

        boolean isTouchpadUiAbsolute();
    }

    com.google.android.gms.car.CarInfoManager.CarInfo loadCarInfo() throws com.google.android.gms.car.CarNotConnectedException;

    com.google.android.gms.car.CarInfoManager.CarUiInfo loadCarUiInfo() throws com.google.android.gms.car.CarNotConnectedException;
}
