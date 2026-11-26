package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class DistanceSpan extends androidx.car.app.model.CarSpan {
    private final androidx.car.app.model.Distance mDistance;

    public static androidx.car.app.model.DistanceSpan create(androidx.car.app.model.Distance distance) {
        return new androidx.car.app.model.DistanceSpan((androidx.car.app.model.Distance) java.util.Objects.requireNonNull(distance));
    }

    public androidx.car.app.model.Distance getDistance() {
        return (androidx.car.app.model.Distance) java.util.Objects.requireNonNull(this.mDistance);
    }

    public java.lang.String toString() {
        return "[distance: " + this.mDistance + "]";
    }

    public int hashCode() {
        return java.util.Objects.hashCode(this.mDistance);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.model.DistanceSpan) {
            return java.util.Objects.equals(this.mDistance, ((androidx.car.app.model.DistanceSpan) obj).mDistance);
        }
        return false;
    }

    private DistanceSpan(androidx.car.app.model.Distance distance) {
        this.mDistance = distance;
    }

    private DistanceSpan() {
        this.mDistance = null;
    }
}
