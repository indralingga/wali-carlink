package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class Metadata {
    public static final androidx.car.app.model.Metadata EMPTY_METADATA = new androidx.car.app.model.Metadata.Builder().build();
    private final androidx.car.app.model.Place mPlace;

    public androidx.car.app.model.Place getPlace() {
        return this.mPlace;
    }

    public int hashCode() {
        return java.util.Objects.hashCode(this.mPlace);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.model.Metadata) {
            return java.util.Objects.equals(this.mPlace, ((androidx.car.app.model.Metadata) obj).mPlace);
        }
        return false;
    }

    Metadata(androidx.car.app.model.Metadata.Builder builder) {
        this.mPlace = builder.mPlace;
    }

    private Metadata() {
        this.mPlace = null;
    }

    public static final class Builder {
        androidx.car.app.model.Place mPlace;

        public androidx.car.app.model.Metadata.Builder setPlace(androidx.car.app.model.Place place) {
            this.mPlace = (androidx.car.app.model.Place) java.util.Objects.requireNonNull(place);
            return this;
        }

        public androidx.car.app.model.Metadata build() {
            return new androidx.car.app.model.Metadata(this);
        }

        public Builder() {
        }

        public Builder(androidx.car.app.model.Metadata metadata) {
            this.mPlace = ((androidx.car.app.model.Metadata) java.util.Objects.requireNonNull(metadata)).getPlace();
        }
    }
}
