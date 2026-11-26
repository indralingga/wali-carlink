package android.support.car.media;

/* JADX INFO: loaded from: classes.dex */
public abstract class CarAudioManager implements android.support.car.CarManagerBase {
    public static final int CAR_AUDIO_USAGE_ALARM = 6;
    public static final int CAR_AUDIO_USAGE_DEFAULT = 0;
    public static final int CAR_AUDIO_USAGE_MAX = 9;
    public static final int CAR_AUDIO_USAGE_MUSIC = 1;
    public static final int CAR_AUDIO_USAGE_NAVIGATION_GUIDANCE = 3;
    public static final int CAR_AUDIO_USAGE_NOTIFICATION = 7;
    public static final int CAR_AUDIO_USAGE_RADIO = 2;
    public static final int CAR_AUDIO_USAGE_SYSTEM_SAFETY_ALERT = 9;
    public static final int CAR_AUDIO_USAGE_SYSTEM_SOUND = 8;
    public static final int CAR_AUDIO_USAGE_VOICE_CALL = 4;
    public static final int CAR_AUDIO_USAGE_VOICE_COMMAND = 5;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface CarAudioUsage {
    }

    public abstract void abandonAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.media.AudioAttributes audioAttributes);

    public abstract android.support.car.media.CarAudioRecord createCarAudioRecord(int i) throws java.lang.SecurityException, android.support.car.CarNotConnectedException;

    public abstract android.media.AudioAttributes getAudioAttributesForCarUsage(int i) throws android.support.car.CarNotConnectedException;

    public abstract android.media.AudioFormat getAudioRecordAudioFormat() throws android.support.car.CarNotConnectedException;

    public abstract int getAudioRecordMaxBufferSize() throws android.support.car.CarNotConnectedException;

    public abstract int getAudioRecordMinBufferSize() throws android.support.car.CarNotConnectedException;

    public abstract boolean isAudioRecordSupported() throws android.support.car.CarNotConnectedException;

    public abstract boolean isMediaMuted() throws android.support.car.CarNotConnectedException;

    public abstract int requestAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.media.AudioAttributes audioAttributes, int i) throws android.support.car.CarNotConnectedException, java.lang.IllegalArgumentException;

    public abstract int requestAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.media.AudioAttributes audioAttributes, int i, int i2) throws android.support.car.CarNotConnectedException, java.lang.IllegalArgumentException;

    public abstract boolean setMediaMute(boolean z) throws android.support.car.CarNotConnectedException;
}
