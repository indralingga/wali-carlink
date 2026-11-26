package androidx.car.app.media;

/* JADX INFO: loaded from: classes.dex */
public class ProjectedCarAudioRecord extends androidx.car.app.media.CarAudioRecord {
    private java.io.InputStream mInputStream;

    public ProjectedCarAudioRecord(androidx.car.app.CarContext carContext) {
        super(carContext);
    }

    @Override // androidx.car.app.media.CarAudioRecord
    protected void startRecordingInternal(androidx.car.app.media.OpenMicrophoneResponse openMicrophoneResponse) {
        this.mInputStream = openMicrophoneResponse.getCarMicrophoneInputStream();
    }

    @Override // androidx.car.app.media.CarAudioRecord
    protected void stopRecordingInternal() {
        try {
            java.io.InputStream inputStream = this.mInputStream;
            if (inputStream != null) {
                inputStream.close();
                this.mInputStream = null;
            }
        } catch (java.io.IOException e) {
            android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Exception closing microphone pipe", e);
        }
    }

    @Override // androidx.car.app.media.CarAudioRecord
    protected int readInternal(byte[] bArr, int i, int i2) {
        java.io.InputStream inputStream = this.mInputStream;
        if (inputStream == null) {
            return -1;
        }
        try {
            return inputStream.read(bArr, i, i2);
        } catch (java.io.IOException unused) {
            stopRecording();
            return -1;
        }
    }
}
