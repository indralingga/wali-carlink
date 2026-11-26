package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public class StatusBarController {
    private com.google.android.apps.auto.sdk.t a;
    private final com.google.android.gms.car.CarInfoManager.CarInfo b;

    StatusBarController(com.google.android.apps.auto.sdk.t tVar, com.google.android.gms.car.CarInfoManager.CarInfo carInfo) {
        this.a = tVar;
        this.b = carInfo;
        if (carInfo != null) {
            if (carInfo.isHideProjectedClock()) {
                hideClock();
            }
            if (carInfo.isHideBatteryLevel()) {
                hideBatteryLevel();
            }
            if (carInfo.isHidePhoneSignal()) {
                hideConnectivityLevel();
            }
        }
    }

    public void hideAppHeader() {
        android.util.Log.d("CSL.StatusBarController", "hideAppHeader");
        hideTitle();
        hideConnectivityLevel();
        hideBatteryLevel();
        hideClock();
        hideMicButton();
    }

    public void hideBatteryLevel() {
        android.util.Log.d("CSL.StatusBarController", "hideBatteryLevel");
        try {
            this.a.g();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error hiding battery level", e);
        }
    }

    public void hideClock() {
        android.util.Log.d("CSL.StatusBarController", "hideClock");
        try {
            this.a.i();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error hiding clock", e);
        }
    }

    public void hideConnectivityLevel() {
        android.util.Log.d("CSL.StatusBarController", "hideConnectivityLevel");
        try {
            this.a.e();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error hiding connectivity level", e);
        }
    }

    public void hideMicButton() {
        android.util.Log.d("CSL.StatusBarController", "hideMicButton");
        try {
            this.a.k();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error hiding mic button", e);
        }
    }

    public void hideTitle() {
        android.util.Log.d("CSL.StatusBarController", "hideTitle");
        try {
            this.a.c();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error hiding title", e);
        }
    }

    public boolean isTitleVisible() {
        android.util.Log.d("CSL.StatusBarController", "isTitleVisible");
        try {
            return this.a.a();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error querying title visibility", e);
            return false;
        }
    }

    public void setAppBarAlpha(float f) {
        android.util.Log.d("CSL.StatusBarController", "setAppBarAlpha");
        try {
            this.a.a(f);
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error setting app bar alpha", e);
        }
    }

    public void setAppBarBackgroundColor(int i) {
        android.util.Log.d("CSL.StatusBarController", "setAppBarBackgroundColor");
        try {
            this.a.b(i);
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error setting app bar background color", e);
        }
    }

    public void setDayNightStyle(int i) {
        android.util.Log.d("CSL.StatusBarController", new java.lang.StringBuilder(28).append("setDayNightStyle ").append(i).toString());
        try {
            this.a.a(i);
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error setting day style", e);
        }
    }

    public void setTitle(java.lang.CharSequence charSequence) {
        java.lang.String strValueOf = java.lang.String.valueOf(charSequence);
        android.util.Log.d("CSL.StatusBarController", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf).length() + 9).append("setTitle ").append(strValueOf).toString());
        try {
            this.a.a(charSequence);
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error setting title", e);
        }
    }

    public void showAppHeader() {
        android.util.Log.d("CSL.StatusBarController", "showAppHeader");
        showTitle();
        showConnectivityLevel();
        showBatteryLevel();
        showClock();
        showMicButton();
    }

    public void showBatteryLevel() {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.b;
        if (carInfo != null && carInfo.isHideBatteryLevel()) {
            android.util.Log.d("CSL.StatusBarController", "Battery level is forced to be hidden.");
            return;
        }
        android.util.Log.d("CSL.StatusBarController", "showBatteryLevel");
        try {
            this.a.f();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error showing battery level", e);
        }
    }

    public void showClock() {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.b;
        if (carInfo != null && carInfo.isHideProjectedClock()) {
            android.util.Log.d("CSL.StatusBarController", "Projected clock is forced to be hidden.");
            return;
        }
        android.util.Log.d("CSL.StatusBarController", "showClock");
        try {
            this.a.h();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error showing clock", e);
        }
    }

    public void showConnectivityLevel() {
        com.google.android.gms.car.CarInfoManager.CarInfo carInfo = this.b;
        if (carInfo != null && carInfo.isHidePhoneSignal()) {
            android.util.Log.d("CSL.StatusBarController", "Phone signal is forced to be hidden.");
            return;
        }
        android.util.Log.d("CSL.StatusBarController", "showConnectivityLevel");
        try {
            this.a.d();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error showing connectivity level", e);
        }
    }

    public void showMicButton() {
        android.util.Log.d("CSL.StatusBarController", "showMicButton");
        try {
            this.a.j();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error showing mic button", e);
        }
    }

    public void showTitle() {
        android.util.Log.d("CSL.StatusBarController", "showTitle");
        try {
            this.a.b();
        } catch (android.os.RemoteException e) {
            android.util.Log.e("CSL.StatusBarController", "Error showing title", e);
        }
    }
}
