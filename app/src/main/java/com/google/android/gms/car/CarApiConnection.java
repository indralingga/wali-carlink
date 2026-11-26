package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarApiConnection {

    public interface ApiConnectionCallback {
        void onConnected();

        void onConnectionFailed();

        void onConnectionSuspended();
    }

    void connect();

    void disconnect();

    com.google.android.gms.car.CarApi getCarApi();
}
