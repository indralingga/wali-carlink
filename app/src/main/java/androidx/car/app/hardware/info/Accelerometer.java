package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class Accelerometer {
    private final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> mForces;

    public androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> getForces() {
        return this.mForces;
    }

    public java.lang.String toString() {
        return "[ forces: " + this.mForces + " ]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mForces);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.hardware.info.Accelerometer) {
            return java.util.Objects.equals(this.mForces, ((androidx.car.app.hardware.info.Accelerometer) obj).mForces);
        }
        return false;
    }

    public Accelerometer(androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> carValue) {
        this.mForces = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
    }

    private Accelerometer() {
        this.mForces = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT_LIST;
    }
}
