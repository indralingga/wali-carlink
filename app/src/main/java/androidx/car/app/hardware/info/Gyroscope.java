package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class Gyroscope {
    private final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> mRotations;

    public androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> getRotations() {
        return this.mRotations;
    }

    public java.lang.String toString() {
        return "[ rotations: " + this.mRotations + " ]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mRotations);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.hardware.info.Gyroscope) {
            return java.util.Objects.equals(this.mRotations, ((androidx.car.app.hardware.info.Gyroscope) obj).mRotations);
        }
        return false;
    }

    public Gyroscope(androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> carValue) {
        this.mRotations = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
    }

    private Gyroscope() {
        this.mRotations = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT_LIST;
    }
}
