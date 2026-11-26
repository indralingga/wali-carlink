package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class Speed {
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mDisplaySpeedMetersPerSecond;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Float> mRawSpeedMetersPerSecond;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mSpeedDisplayUnit;

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getRawSpeedMetersPerSecond() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mRawSpeedMetersPerSecond);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Float> getDisplaySpeedMetersPerSecond() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mDisplaySpeedMetersPerSecond);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getSpeedDisplayUnit() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mSpeedDisplayUnit);
    }

    public java.lang.String toString() {
        return "[ raw speed: " + getRawSpeedMetersPerSecond() + ", display speed: " + getDisplaySpeedMetersPerSecond() + ", speed display unit: " + this.mSpeedDisplayUnit + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(getRawSpeedMetersPerSecond(), getDisplaySpeedMetersPerSecond(), this.mSpeedDisplayUnit);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.hardware.info.Speed)) {
            return false;
        }
        androidx.car.app.hardware.info.Speed speed = (androidx.car.app.hardware.info.Speed) obj;
        return java.util.Objects.equals(getRawSpeedMetersPerSecond(), speed.getRawSpeedMetersPerSecond()) && java.util.Objects.equals(getDisplaySpeedMetersPerSecond(), speed.getDisplaySpeedMetersPerSecond()) && java.util.Objects.equals(this.mSpeedDisplayUnit, speed.mSpeedDisplayUnit);
    }

    Speed(androidx.car.app.hardware.info.Speed.Builder builder) {
        this.mRawSpeedMetersPerSecond = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mRawSpeedMetersPerSecond);
        this.mDisplaySpeedMetersPerSecond = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mDisplaySpeedMetersPerSecond);
        this.mSpeedDisplayUnit = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mSpeedDisplayUnit);
    }

    private Speed() {
        this.mRawSpeedMetersPerSecond = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        this.mDisplaySpeedMetersPerSecond = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        this.mSpeedDisplayUnit = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;
    }

    public static final class Builder {
        androidx.car.app.hardware.common.CarValue<java.lang.Float> mRawSpeedMetersPerSecond = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        androidx.car.app.hardware.common.CarValue<java.lang.Float> mDisplaySpeedMetersPerSecond = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT;
        androidx.car.app.hardware.common.CarValue<java.lang.Integer> mSpeedDisplayUnit = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;

        public androidx.car.app.hardware.info.Speed.Builder setRawSpeedMetersPerSecond(androidx.car.app.hardware.common.CarValue<java.lang.Float> carValue) {
            this.mRawSpeedMetersPerSecond = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.Speed.Builder setDisplaySpeedMetersPerSecond(androidx.car.app.hardware.common.CarValue<java.lang.Float> carValue) {
            this.mDisplaySpeedMetersPerSecond = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.Speed.Builder setSpeedDisplayUnit(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
            this.mSpeedDisplayUnit = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.Speed build() {
            return new androidx.car.app.hardware.info.Speed(this);
        }
    }
}
