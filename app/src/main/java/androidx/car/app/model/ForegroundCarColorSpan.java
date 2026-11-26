package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class ForegroundCarColorSpan extends androidx.car.app.model.CarSpan {
    private final androidx.car.app.model.CarColor mCarColor;

    public androidx.car.app.model.CarColor getColor() {
        return this.mCarColor;
    }

    public static androidx.car.app.model.ForegroundCarColorSpan create(androidx.car.app.model.CarColor carColor) {
        androidx.car.app.model.constraints.CarColorConstraints.UNCONSTRAINED.validateOrThrow(carColor);
        return new androidx.car.app.model.ForegroundCarColorSpan((androidx.car.app.model.CarColor) java.util.Objects.requireNonNull(carColor));
    }

    public java.lang.String toString() {
        return "[color: " + this.mCarColor + "]";
    }

    public int hashCode() {
        return java.util.Objects.hashCode(this.mCarColor);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.model.ForegroundCarColorSpan) {
            return java.util.Objects.equals(this.mCarColor, ((androidx.car.app.model.ForegroundCarColorSpan) obj).mCarColor);
        }
        return false;
    }

    private ForegroundCarColorSpan(androidx.car.app.model.CarColor carColor) {
        this.mCarColor = carColor;
    }

    private ForegroundCarColorSpan() {
        this.mCarColor = androidx.car.app.model.CarColor.DEFAULT;
    }
}
