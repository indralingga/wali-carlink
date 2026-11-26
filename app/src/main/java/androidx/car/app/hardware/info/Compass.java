package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class Compass {
    private final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> mOrientations;

    public androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> getOrientations() {
        return this.mOrientations;
    }

    public java.lang.String toString() {
        return "[ orientations: " + this.mOrientations + " ]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mOrientations);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.hardware.info.Compass) {
            return java.util.Objects.equals(this.mOrientations, ((androidx.car.app.hardware.info.Compass) obj).mOrientations);
        }
        return false;
    }

    public Compass(androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Float>> carValue) {
        this.mOrientations = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
    }

    private Compass() {
        this.mOrientations = androidx.car.app.hardware.common.CarValue.UNKNOWN_FLOAT_LIST;
    }
}
