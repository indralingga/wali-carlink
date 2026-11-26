package android.support.car.media;

/* JADX INFO: loaded from: classes.dex */
public class CarAudioRecordEmbedded extends android.support.car.media.CarAudioRecord {
    private final android.media.AudioRecord mAudioRecord;
    private final int mBufferSize;
    private final android.media.AudioFormat mFormat;

    CarAudioRecordEmbedded(android.media.AudioFormat audioFormat, int i) {
        this.mFormat = audioFormat;
        this.mBufferSize = i;
        this.mAudioRecord = new android.media.AudioRecord.Builder().setAudioFormat(audioFormat).setBufferSizeInBytes(i).build();
    }

    @Override // android.support.car.media.CarAudioRecord
    public int getAudioSessionId() throws android.support.car.CarNotConnectedException {
        return this.mAudioRecord.getAudioSessionId();
    }

    @Override // android.support.car.media.CarAudioRecord
    public int getBufferSize() throws android.support.car.CarNotConnectedException {
        return this.mBufferSize;
    }

    @Override // android.support.car.media.CarAudioRecord
    public int getRecordingState() throws android.support.car.CarNotConnectedException {
        return this.mAudioRecord.getRecordingState();
    }

    @Override // android.support.car.media.CarAudioRecord
    public int getState() throws android.support.car.CarNotConnectedException {
        return this.mAudioRecord.getState();
    }

    @Override // android.support.car.media.CarAudioRecord
    public int read(byte[] bArr, int i, int i2) throws java.lang.IllegalStateException, android.support.car.CarNotConnectedException {
        return this.mAudioRecord.read(bArr, i, i2);
    }

    @Override // android.support.car.media.CarAudioRecord
    public void release() {
        this.mAudioRecord.release();
    }

    @Override // android.support.car.media.CarAudioRecord
    public void startRecording() throws android.support.car.CarNotConnectedException {
        this.mAudioRecord.startRecording();
    }

    @Override // android.support.car.media.CarAudioRecord
    public void stop() {
        this.mAudioRecord.stop();
    }
}
