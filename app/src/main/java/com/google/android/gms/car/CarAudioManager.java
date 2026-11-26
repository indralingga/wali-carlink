package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
public interface CarAudioManager {
    com.google.android.gms.car.CarAudioRecord createCarAudioRecord(int i, int i2, int i3) throws com.google.android.gms.car.CarNotConnectedException, com.google.android.gms.car.CarNotSupportedException, java.lang.SecurityException;

    com.google.android.gms.car.CarAudioConfig[] getAudioRecordConfigurations(int i) throws com.google.android.gms.car.CarNotConnectedException, com.google.android.gms.car.CarNotSupportedException;

    int getAudioRecordMinBufferSize(int i, int i2) throws com.google.android.gms.car.CarNotConnectedException, com.google.android.gms.car.CarNotSupportedException;

    int[] getAudioRecordStreams() throws com.google.android.gms.car.CarNotConnectedException;

    com.google.android.gms.car.CarAudioConfig[] getAudioTrackConfigurations(int i) throws com.google.android.gms.car.CarNotConnectedException, com.google.android.gms.car.CarNotSupportedException;

    int getAudioTrackMinBufferSize(int i, int i2) throws com.google.android.gms.car.CarNotConnectedException, com.google.android.gms.car.CarNotSupportedException;

    int[] getAudioTrackStreams() throws com.google.android.gms.car.CarNotConnectedException;

    @java.lang.Deprecated
    com.google.android.gms.car.CarAudioTrack getCarAudioTrack(int i, int i2, int i3) throws com.google.android.gms.car.CarNotConnectedException, com.google.android.gms.car.CarNotSupportedException;

    boolean isAudioRecordStreamSupported(int i) throws com.google.android.gms.car.CarNotConnectedException;

    boolean isAudioTrackStreamSupported(int i) throws com.google.android.gms.car.CarNotConnectedException;

    boolean waitForPlayback(long j) throws com.google.android.gms.car.CarNotConnectedException;

    boolean waitForSilence(long j) throws com.google.android.gms.car.CarNotConnectedException;
}
