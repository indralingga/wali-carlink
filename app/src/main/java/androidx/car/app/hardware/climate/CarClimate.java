package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public interface CarClimate {
    void fetchClimateProfile(java.util.concurrent.Executor executor, androidx.car.app.hardware.climate.ClimateProfileRequest climateProfileRequest, androidx.car.app.hardware.climate.CarClimateProfileCallback carClimateProfileCallback);

    void registerClimateStateCallback(java.util.concurrent.Executor executor, androidx.car.app.hardware.climate.RegisterClimateStateRequest registerClimateStateRequest, androidx.car.app.hardware.climate.CarClimateStateCallback carClimateStateCallback);

    <E> void setClimateState(java.util.concurrent.Executor executor, androidx.car.app.hardware.climate.ClimateStateRequest<E> climateStateRequest, androidx.car.app.hardware.common.CarSetOperationStatusCallback carSetOperationStatusCallback);

    void unregisterClimateStateCallback(androidx.car.app.hardware.climate.CarClimateStateCallback carClimateStateCallback);
}
