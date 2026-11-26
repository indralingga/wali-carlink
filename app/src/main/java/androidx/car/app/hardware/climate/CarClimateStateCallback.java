package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public interface CarClimateStateCallback {
    default void onCabinTemperatureStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Float> carValue) {
    }

    default void onDefrosterStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onElectricDefrosterStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onFanDirectionStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
    }

    default void onFanSpeedLevelStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
    }

    default void onHvacAcStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onHvacAutoModeStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onHvacAutoRecirculationStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onHvacDualModeStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onHvacMaxAcModeStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onHvacPowerStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onHvacRecirculationStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onMaxDefrosterStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }

    default void onSeatTemperatureLevelStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
    }

    default void onSeatVentilationLevelStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
    }

    default void onSteeringWheelHeatStateAvailable(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
    }
}
