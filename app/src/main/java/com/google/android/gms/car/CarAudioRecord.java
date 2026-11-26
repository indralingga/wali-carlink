package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarAudioRecord {
    int getBufferSize();

    int getConfigurationIndex();

    int getRecordingState();

    int getState();

    int getStreamType();

    int read(byte[] bArr, int i, int i2) throws com.google.android.gms.car.CarNotConnectedException;

    void release();

    void startRecording() throws com.google.android.gms.car.CarNotConnectedException;

    void stop();
}
