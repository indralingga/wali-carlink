package androidx.car.app.media;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class OpenMicrophoneResponse {
    private final androidx.car.app.media.CarAudioCallbackDelegate mCarAudioCallbackDelegate;
    private final android.os.ParcelFileDescriptor mCarMicrophoneDescriptor;

    OpenMicrophoneResponse(androidx.car.app.media.OpenMicrophoneResponse.Builder builder) {
        this.mCarAudioCallbackDelegate = builder.mCarAudioCallbackDelegate;
        this.mCarMicrophoneDescriptor = builder.mCarMicrophoneDescriptor;
    }

    private OpenMicrophoneResponse() {
        this.mCarMicrophoneDescriptor = null;
        this.mCarAudioCallbackDelegate = null;
    }

    public androidx.car.app.media.CarAudioCallbackDelegate getCarAudioCallback() {
        return (androidx.car.app.media.CarAudioCallbackDelegate) java.util.Objects.requireNonNull(this.mCarAudioCallbackDelegate);
    }

    public java.io.InputStream getCarMicrophoneInputStream() {
        android.os.ParcelFileDescriptor parcelFileDescriptor = this.mCarMicrophoneDescriptor;
        if (parcelFileDescriptor == null) {
            try {
                android.os.ParcelFileDescriptor[] parcelFileDescriptorArrCreateReliablePipe = android.os.ParcelFileDescriptor.createReliablePipe();
                parcelFileDescriptorArrCreateReliablePipe[1].close();
                parcelFileDescriptor = parcelFileDescriptorArrCreateReliablePipe[0];
            } catch (java.io.IOException e) {
                throw new java.lang.IllegalStateException(e);
            }
        }
        return new android.os.ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
    }

    public static final class Builder {
        final androidx.car.app.media.CarAudioCallbackDelegate mCarAudioCallbackDelegate;
        android.os.ParcelFileDescriptor mCarMicrophoneDescriptor;

        public Builder(androidx.car.app.media.CarAudioCallback carAudioCallback) {
            this.mCarAudioCallbackDelegate = androidx.car.app.media.CarAudioCallbackDelegate.create((androidx.car.app.media.CarAudioCallback) java.util.Objects.requireNonNull(carAudioCallback));
        }

        public androidx.car.app.media.OpenMicrophoneResponse.Builder setCarMicrophoneDescriptor(android.os.ParcelFileDescriptor parcelFileDescriptor) {
            this.mCarMicrophoneDescriptor = (android.os.ParcelFileDescriptor) java.util.Objects.requireNonNull(parcelFileDescriptor);
            return this;
        }

        public androidx.car.app.media.OpenMicrophoneResponse build() {
            return new androidx.car.app.media.OpenMicrophoneResponse(this);
        }
    }
}
