package android.support.car.media;

/* JADX INFO: loaded from: classes.dex */
public class CarAudioManagerEmbedded extends android.support.car.media.CarAudioManager {
    private static final android.media.AudioFormat AUDIO_RECORD_FORMAT = new android.media.AudioFormat.Builder().setEncoding(2).setChannelMask(16).setSampleRate(16000).build();
    private static final int MAX_BUFFER_SIZE_BYTE = 524288;
    private static final int SAMPLING_RATE = 16000;
    private final android.car.media.CarAudioManager mManager;

    public CarAudioManagerEmbedded(java.lang.Object obj) {
        this.mManager = (android.car.media.CarAudioManager) obj;
    }

    @Override // android.support.car.media.CarAudioManager
    public void abandonAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.media.AudioAttributes audioAttributes) {
        this.mManager.abandonAudioFocus(onAudioFocusChangeListener, audioAttributes);
    }

    @Override // android.support.car.media.CarAudioManager
    public android.support.car.media.CarAudioRecord createCarAudioRecord(int i) throws java.lang.SecurityException, android.support.car.CarNotConnectedException {
        if (i < getAudioRecordMinBufferSize() || i > getAudioRecordMaxBufferSize()) {
            throw new java.lang.IllegalArgumentException("Bad bufferSize value");
        }
        return new android.support.car.media.CarAudioRecordEmbedded(AUDIO_RECORD_FORMAT, i);
    }

    @Override // android.support.car.media.CarAudioManager
    public android.media.AudioAttributes getAudioAttributesForCarUsage(int i) throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.getAudioAttributesForCarUsage(i);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.media.CarAudioManager
    public android.media.AudioFormat getAudioRecordAudioFormat() throws android.support.car.CarNotConnectedException {
        return AUDIO_RECORD_FORMAT;
    }

    @Override // android.support.car.media.CarAudioManager
    public int getAudioRecordMaxBufferSize() throws android.support.car.CarNotConnectedException {
        return java.lang.Math.max(getAudioRecordMinBufferSize(), 524288);
    }

    @Override // android.support.car.media.CarAudioManager
    public int getAudioRecordMinBufferSize() throws android.support.car.CarNotConnectedException {
        android.media.AudioFormat audioFormat = AUDIO_RECORD_FORMAT;
        return android.media.AudioRecord.getMinBufferSize(16000, audioFormat.getChannelMask(), audioFormat.getEncoding());
    }

    @Override // android.support.car.media.CarAudioManager
    public boolean isAudioRecordSupported() throws android.support.car.CarNotConnectedException {
        return true;
    }

    @Override // android.support.car.media.CarAudioManager
    public boolean isMediaMuted() throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.isMediaMuted();
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.CarManagerBase
    public void onCarDisconnected() {
    }

    @Override // android.support.car.media.CarAudioManager
    public int requestAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.media.AudioAttributes audioAttributes, int i) throws android.support.car.CarNotConnectedException, java.lang.IllegalArgumentException {
        try {
            return this.mManager.requestAudioFocus(onAudioFocusChangeListener, audioAttributes, i, 0);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.media.CarAudioManager
    public int requestAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.media.AudioAttributes audioAttributes, int i, int i2) throws android.support.car.CarNotConnectedException, java.lang.IllegalArgumentException {
        try {
            return this.mManager.requestAudioFocus(onAudioFocusChangeListener, audioAttributes, i, i2);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.media.CarAudioManager
    public boolean setMediaMute(boolean z) throws android.support.car.CarNotConnectedException {
        try {
            return this.mManager.setMediaMute(z);
        } catch (android.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }
}
