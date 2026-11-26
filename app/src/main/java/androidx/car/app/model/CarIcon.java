package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class CarIcon {
    public static final int TYPE_ALERT = 4;
    public static final int TYPE_APP_ICON = 5;
    public static final int TYPE_BACK = 3;
    public static final int TYPE_COMPOSE_MESSAGE = 8;
    public static final int TYPE_CUSTOM = 1;
    public static final int TYPE_ERROR = 6;
    public static final int TYPE_PAN = 7;
    private static final int TYPE_RESOURCE = 2;
    private static final int TYPE_URI = 4;
    private final androidx.core.graphics.drawable.IconCompat mIcon;
    private final androidx.car.app.model.CarColor mTint;
    private final int mType;
    public static final androidx.car.app.model.CarIcon APP_ICON = forStandardType(5);
    public static final androidx.car.app.model.CarIcon BACK = forStandardType(3);
    public static final androidx.car.app.model.CarIcon ALERT = forStandardType(4);
    public static final androidx.car.app.model.CarIcon ERROR = forStandardType(6);

    @androidx.car.app.annotations.RequiresCarApi(2)
    public static final androidx.car.app.model.CarIcon PAN = forStandardType(7);

    @androidx.car.app.annotations.RequiresCarApi(7)
    public static final androidx.car.app.model.CarIcon COMPOSE_MESSAGE = forStandardType(8);

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface CarIconType {
    }

    private static java.lang.String typeToString(int i) {
        switch (i) {
            case 1:
                return "CUSTOM";
            case 2:
            default:
                return "<unknown>";
            case 3:
                return "BACK";
            case 4:
                return "ALERT";
            case 5:
                return "APP";
            case 6:
                return "ERROR";
            case 7:
                return "PAN";
            case 8:
                return "COMPOSE_MESSAGE";
        }
    }

    public androidx.core.graphics.drawable.IconCompat getIcon() {
        return this.mIcon;
    }

    public androidx.car.app.model.CarColor getTint() {
        return this.mTint;
    }

    public int getType() {
        return this.mType;
    }

    public java.lang.String toString() {
        return "[type: " + typeToString(this.mType) + ", tint: " + this.mTint + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Integer.valueOf(this.mType), this.mTint, iconCompatHash());
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.CarIcon)) {
            return false;
        }
        androidx.car.app.model.CarIcon carIcon = (androidx.car.app.model.CarIcon) obj;
        return this.mType == carIcon.mType && java.util.Objects.equals(this.mTint, carIcon.mTint) && iconCompatEquals(carIcon.mIcon);
    }

    private java.lang.Object iconCompatHash() {
        androidx.core.graphics.drawable.IconCompat iconCompat = this.mIcon;
        if (iconCompat == null) {
            return null;
        }
        int type = iconCompat.getType();
        if (type == 2) {
            return this.mIcon.getResPackage() + this.mIcon.getResId();
        }
        if (type == 4) {
            return this.mIcon.getUri();
        }
        return java.lang.Integer.valueOf(type);
    }

    private boolean iconCompatEquals(androidx.core.graphics.drawable.IconCompat iconCompat) {
        int type;
        androidx.core.graphics.drawable.IconCompat iconCompat2 = this.mIcon;
        if (iconCompat2 == null) {
            return iconCompat == null;
        }
        if (iconCompat == null || (type = iconCompat2.getType()) != iconCompat.getType()) {
            return false;
        }
        if (type == 2) {
            return java.util.Objects.equals(this.mIcon.getResPackage(), iconCompat.getResPackage()) && this.mIcon.getResId() == iconCompat.getResId();
        }
        if (type == 4) {
            return java.util.Objects.equals(this.mIcon.getUri(), iconCompat.getUri());
        }
        return true;
    }

    private static androidx.car.app.model.CarIcon forStandardType(int i) {
        return forStandardType(i, androidx.car.app.model.CarColor.DEFAULT);
    }

    private static androidx.car.app.model.CarIcon forStandardType(int i, androidx.car.app.model.CarColor carColor) {
        return new androidx.car.app.model.CarIcon(null, carColor, i);
    }

    CarIcon(androidx.core.graphics.drawable.IconCompat iconCompat, androidx.car.app.model.CarColor carColor, int i) {
        this.mType = i;
        this.mIcon = iconCompat;
        this.mTint = carColor;
    }

    private CarIcon() {
        this.mType = 1;
        this.mIcon = null;
        this.mTint = null;
    }

    public static final class Builder {
        private final androidx.core.graphics.drawable.IconCompat mIcon;
        private androidx.car.app.model.CarColor mTint;
        private final int mType;

        public androidx.car.app.model.CarIcon.Builder setTint(androidx.car.app.model.CarColor carColor) {
            androidx.car.app.model.constraints.CarColorConstraints.UNCONSTRAINED.validateOrThrow((androidx.car.app.model.CarColor) java.util.Objects.requireNonNull(carColor));
            this.mTint = carColor;
            return this;
        }

        public androidx.car.app.model.CarIcon build() {
            return new androidx.car.app.model.CarIcon(this.mIcon, this.mTint, this.mType);
        }

        public Builder(androidx.core.graphics.drawable.IconCompat iconCompat) {
            androidx.car.app.model.constraints.CarIconConstraints.UNCONSTRAINED.checkSupportedIcon((androidx.core.graphics.drawable.IconCompat) java.util.Objects.requireNonNull(iconCompat));
            this.mType = 1;
            this.mIcon = iconCompat;
            this.mTint = null;
        }

        public Builder(androidx.car.app.model.CarIcon carIcon) {
            java.util.Objects.requireNonNull(carIcon);
            this.mType = carIcon.getType();
            this.mIcon = carIcon.getIcon();
            this.mTint = carIcon.getTint();
        }
    }
}
