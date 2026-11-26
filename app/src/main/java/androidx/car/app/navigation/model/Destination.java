package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class Destination {
    private final androidx.car.app.model.CarText mAddress;
    private final androidx.car.app.model.CarIcon mImage;
    private final androidx.car.app.model.CarText mName;

    public androidx.car.app.model.CarText getAddress() {
        return this.mAddress;
    }

    public androidx.car.app.model.CarIcon getImage() {
        return this.mImage;
    }

    public androidx.car.app.model.CarText getName() {
        return this.mName;
    }

    public java.lang.String toString() {
        return "[name: " + androidx.car.app.model.CarText.toShortString(this.mName) + ", address: " + androidx.car.app.model.CarText.toShortString(this.mAddress) + ", image: " + this.mImage + "]";
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.Destination)) {
            return false;
        }
        androidx.car.app.navigation.model.Destination destination = (androidx.car.app.navigation.model.Destination) obj;
        return java.util.Objects.equals(this.mName, destination.mName) && java.util.Objects.equals(this.mAddress, destination.mAddress) && java.util.Objects.equals(this.mImage, destination.mImage);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mName, this.mAddress, this.mImage);
    }

    Destination(androidx.car.app.navigation.model.Destination.Builder builder) {
        this.mName = builder.mName;
        this.mAddress = builder.mAddress;
        this.mImage = builder.mImage;
    }

    private Destination() {
        this.mName = null;
        this.mAddress = null;
        this.mImage = null;
    }

    public static final class Builder {
        androidx.car.app.model.CarText mAddress;
        androidx.car.app.model.CarIcon mImage;
        androidx.car.app.model.CarText mName;

        public androidx.car.app.navigation.model.Destination.Builder setName(java.lang.CharSequence charSequence) {
            this.mName = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.navigation.model.Destination.Builder setAddress(java.lang.CharSequence charSequence) {
            this.mAddress = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.navigation.model.Destination.Builder setImage(androidx.car.app.model.CarIcon carIcon) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mImage = carIcon;
            return this;
        }

        public androidx.car.app.navigation.model.Destination build() {
            androidx.car.app.model.CarText carText;
            androidx.car.app.model.CarText carText2 = this.mName;
            if ((carText2 == null || carText2.isEmpty()) && ((carText = this.mAddress) == null || carText.isEmpty())) {
                throw new java.lang.IllegalStateException("Both name and address cannot be null or empty");
            }
            return new androidx.car.app.navigation.model.Destination(this);
        }
    }
}
