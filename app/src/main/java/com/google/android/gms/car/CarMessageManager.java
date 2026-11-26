package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarMessageManager {

    public interface CarMessageListener {
        void onIntegerMessage(int i, int i2, int i3);

        void onOwnershipLost(int i);
    }

    boolean acquireCategory(int i) throws com.google.android.gms.car.CarNotConnectedException;

    java.lang.Integer getLastIntegerMessage(int i, int i2) throws com.google.android.gms.car.CarNotConnectedException;

    void registerMessageListener(com.google.android.gms.car.CarMessageManager.CarMessageListener carMessageListener);

    void releaseAllCategories();

    void releaseCategory(int i);

    void sendIntegerMessage(int i, int i2, int i3) throws com.google.android.gms.car.CarNotConnectedException;

    void unregisterMessageListener();
}
