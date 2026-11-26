package com.google.android.apps.auto.sdk.service.a;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends android.support.car.hardware.CarSensorManager {
    private final com.google.android.gms.car.CarSensorManager a;
    private java.util.ArrayList<java.lang.Integer> b;
    private int[] c;
    private com.google.android.apps.auto.sdk.service.a.c.b<android.support.car.hardware.CarSensorManager.OnSensorChangedListener, com.google.android.apps.auto.sdk.service.a.h> d = new com.google.android.apps.auto.sdk.service.a.c.b<>(new com.google.android.apps.auto.sdk.service.a.g(this));

    public f(com.google.android.gms.car.CarSensorManager carSensorManager) {
        this.a = carSensorManager;
    }

    private final java.util.List<java.lang.Integer> a() throws android.support.car.CarNotConnectedException {
        java.util.ArrayList<java.lang.Integer> arrayList = this.b;
        if (arrayList != null) {
            return arrayList;
        }
        this.b = new java.util.ArrayList<>();
        try {
            int[] supportedSensors = this.a.getSupportedSensors();
            if (supportedSensors != null) {
                for (int i : supportedSensors) {
                    this.b.add(java.lang.Integer.valueOf(i));
                }
            }
            return this.b;
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            android.util.Log.e("CSL.CarSensorManagerGms", "Car Not Connected", e);
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.hardware.CarSensorManager
    public final boolean addListener(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener, int i, int i2) throws android.support.car.CarNotConnectedException, java.lang.IllegalArgumentException {
        if (!isSensorSupported(i)) {
            return false;
        }
        try {
            return this.a.registerListener((com.google.android.apps.auto.sdk.service.a.h) this.d.a(java.lang.Integer.valueOf(i), onSensorChangedListener), i, i2);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            this.d.b(java.lang.Integer.valueOf(i), onSensorChangedListener);
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.hardware.CarSensorManager
    public final android.support.car.hardware.CarSensorEvent getLatestSensorEvent(int i) throws android.support.car.CarNotConnectedException {
        try {
            com.google.android.gms.car.CarSensorManager.RawEventData latestSensorEvent = this.a.getLatestSensorEvent(i);
            return new android.support.car.hardware.CarSensorEvent(latestSensorEvent.sensorType, latestSensorEvent.timeStamp, latestSensorEvent.floatValues, latestSensorEvent.byteValues, (long[]) null);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            android.util.Log.e("CSL.CarSensorManagerGms", "Car Not Connected", e);
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.hardware.CarSensorManager
    public final android.support.car.hardware.CarSensorConfig getSensorConfig(int i) throws android.support.car.CarNotConnectedException {
        throw new java.lang.UnsupportedOperationException("getSensorConfig not supported in projection");
    }

    @Override // android.support.car.hardware.CarSensorManager
    public final int[] getSupportedSensors() throws android.support.car.CarNotConnectedException {
        if (this.c == null) {
            java.util.List<java.lang.Integer> listA = a();
            this.c = new int[listA.size()];
            for (int i = 0; i < listA.size(); i++) {
                this.c[i] = listA.get(i).intValue();
            }
        }
        return this.c;
    }

    @Override // android.support.car.hardware.CarSensorManager
    public final boolean isSensorSupported(int i) throws android.support.car.CarNotConnectedException {
        return a().contains(java.lang.Integer.valueOf(i));
    }

    @Override // android.support.car.CarManagerBase
    public final void onCarDisconnected() {
        com.google.android.apps.auto.sdk.service.a.c.b<android.support.car.hardware.CarSensorManager.OnSensorChangedListener, com.google.android.apps.auto.sdk.service.a.h> bVar = this.d;
        synchronized (bVar.b) {
            bVar.b.clear();
            bVar.a.clear();
        }
    }

    @Override // android.support.car.hardware.CarSensorManager
    public final void removeListener(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener) {
        this.a.unregisterListener((com.google.android.apps.auto.sdk.service.a.h) this.d.a(onSensorChangedListener));
    }

    @Override // android.support.car.hardware.CarSensorManager
    public final void removeListener(android.support.car.hardware.CarSensorManager.OnSensorChangedListener onSensorChangedListener, int i) {
        this.a.unregisterListener((com.google.android.apps.auto.sdk.service.a.h) this.d.b(java.lang.Integer.valueOf(i), onSensorChangedListener), i);
    }
}
