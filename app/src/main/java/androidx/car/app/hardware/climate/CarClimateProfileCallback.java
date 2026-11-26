package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public interface CarClimateProfileCallback {
    default void onCabinTemperatureProfileAvailable(androidx.car.app.hardware.climate.CabinTemperatureProfile cabinTemperatureProfile) {
    }

    default void onCarZoneMappingInfoProfileAvailable(androidx.car.app.hardware.climate.CarZoneMappingInfoProfile carZoneMappingInfoProfile) {
    }

    default void onDefrosterProfileAvailable(androidx.car.app.hardware.climate.DefrosterProfile defrosterProfile) {
    }

    default void onElectricDefrosterProfileAvailable(androidx.car.app.hardware.climate.ElectricDefrosterProfile electricDefrosterProfile) {
    }

    default void onFanDirectionProfileAvailable(androidx.car.app.hardware.climate.FanDirectionProfile fanDirectionProfile) {
    }

    default void onFanSpeedLevelProfileAvailable(androidx.car.app.hardware.climate.FanSpeedLevelProfile fanSpeedLevelProfile) {
    }

    default void onHvacAcProfileAvailable(androidx.car.app.hardware.climate.HvacAcProfile hvacAcProfile) {
    }

    default void onHvacAutoModeProfileAvailable(androidx.car.app.hardware.climate.HvacAutoModeProfile hvacAutoModeProfile) {
    }

    default void onHvacAutoRecirculationProfileAvailable(androidx.car.app.hardware.climate.HvacAutoRecirculationProfile hvacAutoRecirculationProfile) {
    }

    default void onHvacDualModeProfileAvailable(androidx.car.app.hardware.climate.HvacDualModeProfile hvacDualModeProfile) {
    }

    default void onHvacMaxAcModeProfileAvailable(androidx.car.app.hardware.climate.HvacMaxAcModeProfile hvacMaxAcModeProfile) {
    }

    default void onHvacPowerProfileAvailable(androidx.car.app.hardware.climate.HvacPowerProfile hvacPowerProfile) {
    }

    default void onHvacRecirculationProfileAvailable(androidx.car.app.hardware.climate.HvacRecirculationProfile hvacRecirculationProfile) {
    }

    default void onMaxDefrosterProfileAvailable(androidx.car.app.hardware.climate.MaxDefrosterProfile maxDefrosterProfile) {
    }

    default void onSeatTemperatureLevelProfileAvailable(androidx.car.app.hardware.climate.SeatTemperatureProfile seatTemperatureProfile) {
    }

    default void onSeatVentilationLevelProfileAvailable(androidx.car.app.hardware.climate.SeatVentilationProfile seatVentilationProfile) {
    }

    default void onSteeringWheelHeatProfileAvailable(androidx.car.app.hardware.climate.SteeringWheelHeatProfile steeringWheelHeatProfile) {
    }
}
