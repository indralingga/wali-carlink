package androidx.car.app.media;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class OpenMicrophoneRequest {
    private final androidx.car.app.media.CarAudioCallbackDelegate mCarAudioCallbackDelegate;

    OpenMicrophoneRequest(androidx.car.app.media.OpenMicrophoneRequest.Builder builder) {
        this.mCarAudioCallbackDelegate = builder.mCarAudioCallbackDelegate;
    }

    private OpenMicrophoneRequest() {
        this.mCarAudioCallbackDelegate = null;
    }

    public androidx.car.app.media.CarAudioCallbackDelegate getCarAudioCallbackDelegate() {
        return (androidx.car.app.media.CarAudioCallbackDelegate) java.util.Objects.requireNonNull(this.mCarAudioCallbackDelegate);
    }

    public static final class Builder {
        final androidx.car.app.media.CarAudioCallbackDelegate mCarAudioCallbackDelegate;

        public Builder(androidx.car.app.media.CarAudioCallback carAudioCallback) {
            this.mCarAudioCallbackDelegate = androidx.car.app.media.CarAudioCallbackDelegate.create((androidx.car.app.media.CarAudioCallback) java.util.Objects.requireNonNull(carAudioCallback));
        }

        public androidx.car.app.media.OpenMicrophoneRequest build() {
            return new androidx.car.app.media.OpenMicrophoneRequest(this);
        }
    }
}
