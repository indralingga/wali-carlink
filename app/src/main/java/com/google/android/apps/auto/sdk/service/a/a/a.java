package com.google.android.apps.auto.sdk.service.a.a;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends android.support.car.media.CarAudioManager {
    private static final android.media.AudioFormat c = new android.media.AudioFormat.Builder().setEncoding(2).setChannelMask(16).setSampleRate(androidx.car.app.media.CarAudioRecord.AUDIO_CONTENT_SAMPLING_RATE).build();
    private final android.media.AudioManager a;
    private final com.google.android.gms.car.CarAudioManager b;

    public a(android.media.AudioManager audioManager, com.google.android.gms.car.CarAudioManager carAudioManager) {
        this.a = audioManager;
        this.b = carAudioManager;
    }

    private static android.media.AudioAttributes a(int i, int i2) {
        return new android.media.AudioAttributes.Builder().setContentType(i).setUsage(i2).build();
    }

    @Override // android.support.car.media.CarAudioManager
    public final void abandonAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.media.AudioAttributes audioAttributes) {
        this.a.abandonAudioFocus(onAudioFocusChangeListener);
    }

    @Override // android.support.car.media.CarAudioManager
    public final android.support.car.media.CarAudioRecord createCarAudioRecord(int i) throws java.lang.SecurityException, android.support.car.CarNotConnectedException {
        try {
            return new com.google.android.apps.auto.sdk.service.a.a.b(this.b.createCarAudioRecord(0, 0, i));
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        } catch (com.google.android.gms.car.CarNotSupportedException e2) {
            throw new java.lang.UnsupportedOperationException(e2);
        }
    }

    @Override // android.support.car.media.CarAudioManager
    public final android.media.AudioAttributes getAudioAttributesForCarUsage(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
                return a(2, 1);
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return a(1, 12);
            case 8:
            case 9:
                return a(4, 13);
            default:
                android.util.Log.i("CarAudioManagerGms", new java.lang.StringBuilder(64).append("An unknown audio usage was passed in.  Audio usage = ").append(i).toString());
                return a(0, 0);
        }
    }

    @Override // android.support.car.media.CarAudioManager
    public final android.media.AudioFormat getAudioRecordAudioFormat() {
        return c;
    }

    @Override // android.support.car.media.CarAudioManager
    public final int getAudioRecordMaxBufferSize() {
        return 524288;
    }

    @Override // android.support.car.media.CarAudioManager
    public final int getAudioRecordMinBufferSize() throws android.support.car.CarNotConnectedException {
        try {
            return this.b.getAudioRecordMinBufferSize(0, 0);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        } catch (com.google.android.gms.car.CarNotSupportedException e2) {
            throw new java.lang.UnsupportedOperationException(e2);
        }
    }

    @Override // android.support.car.media.CarAudioManager
    public final boolean isAudioRecordSupported() throws android.support.car.CarNotConnectedException {
        try {
            return this.b.isAudioRecordStreamSupported(0);
        } catch (com.google.android.gms.car.CarNotConnectedException e) {
            throw new android.support.car.CarNotConnectedException(e);
        }
    }

    @Override // android.support.car.media.CarAudioManager
    public final boolean isMediaMuted() throws android.support.car.CarNotConnectedException {
        return false;
    }

    @Override // android.support.car.CarManagerBase
    public final void onCarDisconnected() {
    }

    @Override // android.support.car.media.CarAudioManager
    public final int requestAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.media.AudioAttributes audioAttributes, int i) throws java.lang.IllegalArgumentException {
        return requestAudioFocus(onAudioFocusChangeListener, audioAttributes, i, 0);
    }

    @Override // android.support.car.media.CarAudioManager
    public final int requestAudioFocus(android.media.AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, android.media.AudioAttributes audioAttributes, int i, int i2) throws java.lang.IllegalArgumentException {
        try {
            return ((java.lang.Integer) this.a.getClass().getMethod("requestAudioFocus", android.media.AudioManager.OnAudioFocusChangeListener.class, android.media.AudioAttributes.class, java.lang.Integer.TYPE, java.lang.Integer.TYPE).invoke(this.a, onAudioFocusChangeListener, audioAttributes, java.lang.Integer.valueOf(i), java.lang.Integer.valueOf(i2))).intValue();
        } catch (java.lang.IllegalAccessException | java.lang.NoSuchMethodException | java.lang.reflect.InvocationTargetException e) {
            android.util.Log.w("CarAudioManagerGms", "Audio focus request failed", e);
            return 0;
        }
    }

    @Override // android.support.car.media.CarAudioManager
    public final boolean setMediaMute(boolean z) throws android.support.car.CarNotConnectedException {
        return false;
    }
}
