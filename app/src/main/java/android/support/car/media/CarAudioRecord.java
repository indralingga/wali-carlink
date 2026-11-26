package android.support.car.media;

/* JADX INFO: loaded from: classes.dex */
public abstract class CarAudioRecord {
    public abstract int getAudioSessionId() throws android.support.car.CarNotConnectedException;

    public abstract int getBufferSize() throws android.support.car.CarNotConnectedException;

    public abstract int getRecordingState() throws android.support.car.CarNotConnectedException;

    public abstract int getState() throws android.support.car.CarNotConnectedException;

    public abstract int read(byte[] bArr, int i, int i2) throws java.lang.IllegalStateException, android.support.car.CarNotConnectedException;

    public abstract void release();

    public abstract void startRecording() throws android.support.car.CarNotConnectedException;

    public abstract void stop();
}
