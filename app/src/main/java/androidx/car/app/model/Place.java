package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class Place {
    private final androidx.car.app.model.CarLocation mLocation;
    private final androidx.car.app.model.PlaceMarker mMarker;

    public androidx.car.app.model.PlaceMarker getMarker() {
        return this.mMarker;
    }

    public androidx.car.app.model.CarLocation getLocation() {
        return (androidx.car.app.model.CarLocation) java.util.Objects.requireNonNull(this.mLocation);
    }

    public java.lang.String toString() {
        return "[ location: " + this.mLocation + ", marker: " + this.mMarker + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mLocation, this.mMarker);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.Place)) {
            return false;
        }
        androidx.car.app.model.Place place = (androidx.car.app.model.Place) obj;
        return java.util.Objects.equals(this.mLocation, place.mLocation) && java.util.Objects.equals(this.mMarker, place.mMarker);
    }

    Place(androidx.car.app.model.Place.Builder builder) {
        this.mLocation = builder.mLocation;
        this.mMarker = builder.mMarker;
    }

    private Place() {
        this.mLocation = null;
        this.mMarker = null;
    }

    public static final class Builder {
        androidx.car.app.model.CarLocation mLocation;
        androidx.car.app.model.PlaceMarker mMarker;

        public Builder(androidx.car.app.model.CarLocation carLocation) {
            this.mLocation = (androidx.car.app.model.CarLocation) java.util.Objects.requireNonNull(carLocation);
        }

        public androidx.car.app.model.Place.Builder setMarker(androidx.car.app.model.PlaceMarker placeMarker) {
            this.mMarker = (androidx.car.app.model.PlaceMarker) java.util.Objects.requireNonNull(placeMarker);
            return this;
        }

        public Builder(androidx.car.app.model.Place place) {
            java.util.Objects.requireNonNull(place);
            this.mLocation = place.getLocation();
            this.mMarker = place.getMarker();
        }

        public androidx.car.app.model.Place build() {
            return new androidx.car.app.model.Place(this);
        }
    }
}
