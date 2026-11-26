package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class CarIconSpan extends androidx.car.app.model.CarSpan {
    public static final int ALIGN_BASELINE = 1;
    public static final int ALIGN_BOTTOM = 0;
    public static final int ALIGN_CENTER = 2;
    private final int mAlignment;
    private final androidx.car.app.model.CarIcon mIcon;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Alignment {
    }

    private static java.lang.String alignmentToString(int i) {
        if (i == 0) {
            return "bottom";
        }
        if (i != 1) {
            return i != 2 ? androidx.core.os.EnvironmentCompat.MEDIA_UNKNOWN : "center";
        }
        return "baseline";
    }

    public int getAlignment() {
        return this.mAlignment;
    }

    public static androidx.car.app.model.CarIconSpan create(androidx.car.app.model.CarIcon carIcon) {
        return create(carIcon, 1);
    }

    public static androidx.car.app.model.CarIconSpan create(androidx.car.app.model.CarIcon carIcon, int i) {
        androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow(carIcon);
        if (i != 1 && i != 0 && i != 2) {
            throw new java.lang.IllegalStateException("Invalid alignment value: " + i);
        }
        return new androidx.car.app.model.CarIconSpan((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon), i);
    }

    private CarIconSpan(androidx.car.app.model.CarIcon carIcon, int i) {
        this.mIcon = carIcon;
        this.mAlignment = i;
    }

    private CarIconSpan() {
        this.mIcon = null;
        this.mAlignment = 1;
    }

    public androidx.car.app.model.CarIcon getIcon() {
        return (androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(this.mIcon);
    }

    public java.lang.String toString() {
        return "[icon: " + this.mIcon + ", alignment: " + alignmentToString(this.mAlignment) + "]";
    }

    public int hashCode() {
        return java.util.Objects.hashCode(this.mIcon);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.model.CarIconSpan) {
            return java.util.Objects.equals(this.mIcon, ((androidx.car.app.model.CarIconSpan) obj).mIcon);
        }
        return false;
    }
}
