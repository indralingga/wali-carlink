package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class Mileage {
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mDistanceDisplayUnit;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mOdometerMeters;

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getOdometerMeters() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mOdometerMeters);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getDistanceDisplayUnit() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mDistanceDisplayUnit);
    }

    public java.lang.String toString() {
        return "[ odometer: " + getOdometerMeters() + ", distance display unit: " + this.mDistanceDisplayUnit + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(getOdometerMeters(), this.mDistanceDisplayUnit);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.hardware.info.Mileage)) {
            return false;
        }
        androidx.car.app.hardware.info.Mileage mileage = (androidx.car.app.hardware.info.Mileage) obj;
        return java.util.Objects.equals(getOdometerMeters(), mileage.getOdometerMeters()) && java.util.Objects.equals(this.mDistanceDisplayUnit, mileage.mDistanceDisplayUnit);
    }

    Mileage(androidx.car.app.hardware.info.Mileage.Builder builder) {
        this.mOdometerMeters = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mOdometerMeters);
        this.mDistanceDisplayUnit = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mDistanceDisplayUnit);
    }

    private Mileage() {
        this.mOdometerMeters = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        this.mDistanceDisplayUnit = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;
    }

    public static final class Builder {
        androidx.car.app.hardware.common.CarValue<java.lang.Float> mOdometerMeters = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        androidx.car.app.hardware.common.CarValue<java.lang.Integer> mDistanceDisplayUnit = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;

        public androidx.car.app.hardware.info.Mileage.Builder setOdometerMeters(androidx.car.app.hardware.common.CarValue<java.lang.Float> carValue) {
            this.mOdometerMeters = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.Mileage.Builder setDistanceDisplayUnit(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
            this.mDistanceDisplayUnit = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.Mileage build() {
            return new androidx.car.app.hardware.info.Mileage(this);
        }
    }
}
