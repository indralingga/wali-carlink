package com.google.android.apps.auto.sdk;

public abstract class CarActivityService extends android.app.Service {
    public abstract Class<? extends CarActivity> getCarActivity();

    @Override
    public android.os.IBinder onBind(android.content.Intent intent) {
        return null;
    }
}
