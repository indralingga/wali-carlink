package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class PlaceMarker {
    private static final int MAX_LABEL_LENGTH = 3;
    public static final int TYPE_ICON = 0;
    public static final int TYPE_IMAGE = 1;
    private final androidx.car.app.model.CarColor mColor;
    private final androidx.car.app.model.CarIcon mIcon;
    private final int mIconType;
    private final androidx.car.app.model.CarText mLabel;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface MarkerIconType {
    }

    public androidx.car.app.model.CarColor getColor() {
        return this.mColor;
    }

    public androidx.car.app.model.CarIcon getIcon() {
        return this.mIcon;
    }

    public int getIconType() {
        return this.mIconType;
    }

    public androidx.car.app.model.CarText getLabel() {
        return this.mLabel;
    }

    public java.lang.String toString() {
        java.lang.String shortString;
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[");
        androidx.car.app.model.CarIcon carIcon = this.mIcon;
        if (carIcon != null) {
            shortString = carIcon.toString();
        } else {
            androidx.car.app.model.CarText carText = this.mLabel;
            shortString = carText != null ? androidx.car.app.model.CarText.toShortString(carText) : super.toString();
        }
        return sb.append(shortString).append("]").toString();
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mIcon, this.mLabel, this.mColor, java.lang.Integer.valueOf(this.mIconType));
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.PlaceMarker)) {
            return false;
        }
        androidx.car.app.model.PlaceMarker placeMarker = (androidx.car.app.model.PlaceMarker) obj;
        return java.util.Objects.equals(this.mIcon, placeMarker.mIcon) && java.util.Objects.equals(this.mLabel, placeMarker.mLabel) && java.util.Objects.equals(this.mColor, placeMarker.mColor) && this.mIconType == placeMarker.mIconType;
    }

    PlaceMarker(androidx.car.app.model.PlaceMarker.Builder builder) {
        this.mIcon = builder.mIcon;
        this.mIconType = builder.mIconType;
        this.mLabel = builder.mLabel;
        this.mColor = builder.mColor;
    }

    private PlaceMarker() {
        this.mIcon = null;
        this.mIconType = 0;
        this.mLabel = null;
        this.mColor = null;
    }

    public static final class Builder {
        androidx.car.app.model.CarColor mColor;
        androidx.car.app.model.CarIcon mIcon;
        int mIconType = 0;
        androidx.car.app.model.CarText mLabel;

        public androidx.car.app.model.PlaceMarker.Builder setIcon(androidx.car.app.model.CarIcon carIcon, int i) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mIcon = carIcon;
            this.mIconType = i;
            return this;
        }

        public androidx.car.app.model.PlaceMarker.Builder setLabel(java.lang.CharSequence charSequence) {
            if (((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence)).length() > 3) {
                throw new java.lang.IllegalArgumentException("Marker label cannot contain more than 3 characters");
            }
            this.mLabel = androidx.car.app.model.CarText.create(charSequence);
            return this;
        }

        public androidx.car.app.model.PlaceMarker.Builder setColor(androidx.car.app.model.CarColor carColor) {
            androidx.car.app.model.constraints.CarColorConstraints.UNCONSTRAINED.validateOrThrow((androidx.car.app.model.CarColor) java.util.Objects.requireNonNull(carColor));
            this.mColor = carColor;
            return this;
        }

        public androidx.car.app.model.PlaceMarker build() {
            if (this.mColor != null && this.mIcon != null && this.mIconType == 1) {
                throw new java.lang.IllegalStateException("Color cannot be set for icon set with TYPE_IMAGE");
            }
            return new androidx.car.app.model.PlaceMarker(this);
        }
    }
}
