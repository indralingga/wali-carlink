package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class EnergyLevel {
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mBatteryPercent;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mDistanceDisplayUnit;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Boolean> mEnergyIsLow;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mFuelPercent;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mFuelVolumeDisplayUnit;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mRangeRemainingMeters;

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getBatteryPercent() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mBatteryPercent);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getFuelPercent() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mFuelPercent);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Boolean> getEnergyIsLow() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mEnergyIsLow);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getRangeRemainingMeters() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mRangeRemainingMeters);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getDistanceDisplayUnit() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mDistanceDisplayUnit);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getFuelVolumeDisplayUnit() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mFuelVolumeDisplayUnit);
    }

    public java.lang.String toString() {
        return "[ battery percent: " + this.mBatteryPercent + ", fuel percent: " + this.mFuelPercent + ", energyIsLow: " + this.mEnergyIsLow + ", range remaining: " + getRangeRemainingMeters() + ", distance display unit: " + this.mDistanceDisplayUnit + ", fuel volume display unit: " + this.mFuelVolumeDisplayUnit + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mBatteryPercent, this.mFuelPercent, this.mEnergyIsLow, getRangeRemainingMeters(), this.mDistanceDisplayUnit, this.mFuelVolumeDisplayUnit);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.hardware.info.EnergyLevel)) {
            return false;
        }
        androidx.car.app.hardware.info.EnergyLevel energyLevel = (androidx.car.app.hardware.info.EnergyLevel) obj;
        return java.util.Objects.equals(this.mBatteryPercent, energyLevel.mBatteryPercent) && java.util.Objects.equals(this.mFuelPercent, energyLevel.mFuelPercent) && java.util.Objects.equals(this.mEnergyIsLow, energyLevel.mEnergyIsLow) && java.util.Objects.equals(getRangeRemainingMeters(), energyLevel.getRangeRemainingMeters()) && java.util.Objects.equals(this.mDistanceDisplayUnit, energyLevel.mDistanceDisplayUnit) && java.util.Objects.equals(this.mFuelVolumeDisplayUnit, energyLevel.mFuelVolumeDisplayUnit);
    }

    EnergyLevel(androidx.car.app.hardware.info.EnergyLevel.Builder builder) {
        this.mBatteryPercent = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mBatteryPercent);
        this.mFuelPercent = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mFuelPercent);
        this.mEnergyIsLow = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mEnergyIsLow);
        this.mRangeRemainingMeters = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mRangeRemainingMeters);
        this.mDistanceDisplayUnit = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mDistanceDisplayUnit);
        this.mFuelVolumeDisplayUnit = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mFuelVolumeDisplayUnit);
    }

    private EnergyLevel() {
        this.mBatteryPercent = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        this.mFuelPercent = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        this.mEnergyIsLow = androidx.car.app.hardware.common.CarValue.UNKNOWN_BOOLEAN;
        this.mRangeRemainingMeters = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        this.mDistanceDisplayUnit = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;
        this.mFuelVolumeDisplayUnit = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;
    }

    public static final class Builder {
        androidx.car.app.hardware.common.CarValue<java.lang.Float> mBatteryPercent = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        androidx.car.app.hardware.common.CarValue<java.lang.Float> mFuelPercent = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        androidx.car.app.hardware.common.CarValue<java.lang.Boolean> mEnergyIsLow = androidx.car.app.hardware.common.CarValue.UNKNOWN_BOOLEAN;
        androidx.car.app.hardware.common.CarValue<java.lang.Float> mRangeRemainingMeters = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        androidx.car.app.hardware.common.CarValue<java.lang.Integer> mDistanceDisplayUnit = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;
        androidx.car.app.hardware.common.CarValue<java.lang.Integer> mFuelVolumeDisplayUnit = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;

        public androidx.car.app.hardware.info.EnergyLevel.Builder setBatteryPercent(androidx.car.app.hardware.common.CarValue<java.lang.Float> carValue) {
            this.mBatteryPercent = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EnergyLevel.Builder setFuelPercent(androidx.car.app.hardware.common.CarValue<java.lang.Float> carValue) {
            this.mFuelPercent = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EnergyLevel.Builder setEnergyIsLow(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
            this.mEnergyIsLow = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EnergyLevel.Builder setRangeRemainingMeters(androidx.car.app.hardware.common.CarValue<java.lang.Float> carValue) {
            this.mRangeRemainingMeters = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EnergyLevel.Builder setDistanceDisplayUnit(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
            this.mDistanceDisplayUnit = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EnergyLevel.Builder setFuelVolumeDisplayUnit(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
            this.mFuelVolumeDisplayUnit = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EnergyLevel build() {
            return new androidx.car.app.hardware.info.EnergyLevel(this);
        }
    }
}
