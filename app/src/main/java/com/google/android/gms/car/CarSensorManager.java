package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarSensorManager {

    public interface CarSensorEventListener {
        void onSensorChanged(int i, long j, float[] fArr, byte[] bArr);
    }

    public static class RawEventData {
        public final byte[] byteValues;
        public final float[] floatValues;
        public final int sensorType;
        public final long timeStamp;

        public RawEventData(int i, long j, float[] fArr, byte[] bArr) {
            this.sensorType = i;
            this.timeStamp = j;
            this.floatValues = fArr;
            this.byteValues = bArr;
        }
    }

    int[] getEvConnectorTypes() throws com.google.android.gms.car.CarNotConnectedException;

    int[] getFuelTypes() throws com.google.android.gms.car.CarNotConnectedException;

    com.google.android.gms.car.CarSensorManager.RawEventData getLatestSensorEvent(int i) throws com.google.android.gms.car.CarNotConnectedException;

    int getLocationCharacterization() throws com.google.android.gms.car.CarNotConnectedException;

    int[] getSupportedSensors() throws com.google.android.gms.car.CarNotConnectedException;

    boolean isSensorSupported(int i) throws com.google.android.gms.car.CarNotConnectedException;

    boolean registerListener(com.google.android.gms.car.CarSensorManager.CarSensorEventListener carSensorEventListener, int i, int i2) throws com.google.android.gms.car.CarNotConnectedException;

    void unregisterListener(com.google.android.gms.car.CarSensorManager.CarSensorEventListener carSensorEventListener);

    void unregisterListener(com.google.android.gms.car.CarSensorManager.CarSensorEventListener carSensorEventListener, int i);
}
