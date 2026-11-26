package androidx.car.app.media;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public class CarAudioCallbackDelegate {
    private final androidx.car.app.media.ICarAudioCallback mCallback;

    public void onStopRecording() {
        try {
            ((androidx.car.app.media.ICarAudioCallback) java.util.Objects.requireNonNull(this.mCallback)).onStopRecording();
        } catch (android.os.RemoteException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    static androidx.car.app.media.CarAudioCallbackDelegate create(androidx.car.app.media.CarAudioCallback carAudioCallback) {
        return new androidx.car.app.media.CarAudioCallbackDelegate(carAudioCallback);
    }

    private CarAudioCallbackDelegate(androidx.car.app.media.CarAudioCallback carAudioCallback) {
        this.mCallback = new androidx.car.app.media.CarAudioCallbackDelegate.CarAudioCallbackStub(carAudioCallback);
    }

    private CarAudioCallbackDelegate() {
        this.mCallback = null;
    }

    private static class CarAudioCallbackStub extends androidx.car.app.media.ICarAudioCallback.Stub {
        private final androidx.car.app.media.CarAudioCallback mCarAudioCallback;

        CarAudioCallbackStub(androidx.car.app.media.CarAudioCallback carAudioCallback) {
            this.mCarAudioCallback = carAudioCallback;
        }

        CarAudioCallbackStub() {
            this.mCarAudioCallback = null;
        }

        @Override // androidx.car.app.media.ICarAudioCallback
        public void onStopRecording() {
            ((androidx.car.app.media.CarAudioCallback) java.util.Objects.requireNonNull(this.mCarAudioCallback)).onStopRecording();
        }
    }
}
