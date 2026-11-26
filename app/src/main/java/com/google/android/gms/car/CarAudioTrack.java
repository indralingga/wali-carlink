package com.google.android.gms.car;

/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public abstract class CarAudioTrack {
    protected final com.google.android.gms.car.CarAudioManager mAudioManager;
    protected final int mBufferSize;
    protected final int mConfigurationIndex;
    protected final int mMinBufferSize;
    protected final int mStreamType;

    public interface PlaybackNotificationListener {
        void onPeriodicNotification(com.google.android.gms.car.CarAudioTrack carAudioTrack);

        void onPlayError(com.google.android.gms.car.CarAudioTrack carAudioTrack, int i);
    }

    protected CarAudioTrack(com.google.android.gms.car.CarAudioManager carAudioManager, int i, int i2, int i3, int i4) throws com.google.android.gms.car.CarNotConnectedException, com.google.android.gms.car.CarNotSupportedException {
        this.mAudioManager = carAudioManager;
        this.mStreamType = i;
        this.mConfigurationIndex = i2;
        this.mBufferSize = i3;
        this.mMinBufferSize = i4;
    }

    public abstract void flush();

    public int getBufferSize() {
        return this.mBufferSize;
    }

    public int getConfigurationIndex() {
        return this.mConfigurationIndex;
    }

    public abstract int getPlayState();

    public int getStreamType() {
        return this.mStreamType;
    }

    public abstract void pause() throws com.google.android.gms.car.CarNotConnectedException;

    public abstract void play() throws java.lang.IllegalStateException, com.google.android.gms.car.CarNotConnectedException;

    public abstract void release();

    public abstract void setPlaybackNotificationListener(com.google.android.gms.car.CarAudioTrack.PlaybackNotificationListener playbackNotificationListener);

    public abstract void setPositionNotificationPeriod(int i) throws com.google.android.gms.car.CarNotConnectedException;

    public abstract void stop();

    public abstract int write(byte[] bArr, int i, int i2) throws java.lang.IndexOutOfBoundsException, com.google.android.gms.car.CarNotConnectedException, java.lang.IllegalArgumentException;
}
