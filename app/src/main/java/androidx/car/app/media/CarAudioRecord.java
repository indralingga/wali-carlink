package androidx.car.app.media;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public abstract class CarAudioRecord {
    public static final int AUDIO_CONTENT_BUFFER_SIZE = 512;
    public static final java.lang.String AUDIO_CONTENT_MIME = "audio/l16";
    public static final int AUDIO_CONTENT_SAMPLING_RATE = 16000;
    private static final int RECORDSTATE_RECORDING = 1;
    private static final int RECORDSTATE_REMOTE_CLOSED = 2;
    private static final int RECORDSTATE_STOPPED = 0;
    private final androidx.car.app.CarContext mCarContext;
    private androidx.car.app.media.OpenMicrophoneResponse mOpenMicrophoneResponse;
    private int mRecordingState = 0;
    private final java.lang.Object mRecordingStateLock = new java.lang.Object();

    static /* synthetic */ void lambda$startRecording$1() {
    }

    protected abstract int readInternal(byte[] bArr, int i, int i2);

    protected abstract void startRecordingInternal(androidx.car.app.media.OpenMicrophoneResponse openMicrophoneResponse);

    protected abstract void stopRecordingInternal();

    public static androidx.car.app.media.CarAudioRecord create(androidx.car.app.CarContext carContext) {
        return createCarAudioRecord(carContext, androidx.car.app.utils.CommonUtils.isAutomotiveOS((android.content.Context) java.util.Objects.requireNonNull(carContext)) ? "androidx.car.app.media.AutomotiveCarAudioRecord" : "androidx.car.app.media.ProjectedCarAudioRecord");
    }

    private static androidx.car.app.media.CarAudioRecord createCarAudioRecord(androidx.car.app.CarContext carContext, java.lang.String str) {
        try {
            return (androidx.car.app.media.CarAudioRecord) java.lang.Class.forName(str).getConstructor(androidx.car.app.CarContext.class).newInstance(carContext);
        } catch (java.lang.ReflectiveOperationException unused) {
            throw new java.lang.IllegalStateException("CarAudioRecord not configured. Did you forget to add a dependency on app-automotive or app-projected artifacts?");
        }
    }

    protected CarAudioRecord(androidx.car.app.CarContext carContext) {
        this.mCarContext = carContext;
    }

    public void startRecording() {
        synchronized (this.mRecordingStateLock) {
            if (this.mRecordingState != 0) {
                throw new java.lang.IllegalStateException("Cannot start recording if it has started and not been stopped");
            }
            androidx.car.app.media.OpenMicrophoneResponse openMicrophoneResponseOpenMicrophone = ((androidx.car.app.AppManager) this.mCarContext.getCarService(androidx.car.app.AppManager.class)).openMicrophone(new androidx.car.app.media.OpenMicrophoneRequest.Builder(new androidx.car.app.media.CarAudioCallback() { // from class: androidx.car.app.media.CarAudioRecord$$ExternalSyntheticLambda0
                @Override // androidx.car.app.media.CarAudioCallback
                public final void onStopRecording() {
                    this.f$0.m43lambda$startRecording$0$androidxcarappmediaCarAudioRecord();
                }
            }).build());
            this.mOpenMicrophoneResponse = openMicrophoneResponseOpenMicrophone;
            if (openMicrophoneResponseOpenMicrophone == null) {
                android.util.Log.e(androidx.car.app.utils.LogTags.TAG, "Did not get microphone input from host");
                this.mOpenMicrophoneResponse = new androidx.car.app.media.OpenMicrophoneResponse.Builder(new androidx.car.app.media.CarAudioCallback() { // from class: androidx.car.app.media.CarAudioRecord$$ExternalSyntheticLambda1
                    @Override // androidx.car.app.media.CarAudioCallback
                    public final void onStopRecording() {
                        androidx.car.app.media.CarAudioRecord.lambda$startRecording$1();
                    }
                }).build();
            }
            startRecordingInternal(this.mOpenMicrophoneResponse);
            this.mRecordingState = 1;
        }
    }

    /* JADX INFO: renamed from: lambda$startRecording$0$androidx-car-app-media-CarAudioRecord, reason: not valid java name */
    /* synthetic */ void m43lambda$startRecording$0$androidxcarappmediaCarAudioRecord() {
        synchronized (this.mRecordingStateLock) {
            this.mRecordingState = 2;
        }
    }

    public void stopRecording() {
        synchronized (this.mRecordingStateLock) {
            androidx.car.app.media.OpenMicrophoneResponse openMicrophoneResponse = this.mOpenMicrophoneResponse;
            if (openMicrophoneResponse != null) {
                if (this.mRecordingState != 2) {
                    openMicrophoneResponse.getCarAudioCallback().onStopRecording();
                }
                this.mOpenMicrophoneResponse = null;
            }
            stopRecordingInternal();
            this.mRecordingState = 0;
        }
    }

    public int read(byte[] bArr, int i, int i2) {
        synchronized (this.mRecordingStateLock) {
            int i3 = this.mRecordingState;
            if (i3 == 0) {
                throw new java.lang.IllegalStateException("Called read before calling startRecording or after calling stopRecording");
            }
            if (i3 != 2) {
                return readInternal(bArr, i, i2);
            }
            return -1;
        }
    }
}
