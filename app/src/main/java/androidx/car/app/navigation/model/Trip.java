package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class Trip {
    private final androidx.car.app.model.CarText mCurrentRoad;
    private final java.util.List<androidx.car.app.navigation.model.TravelEstimate> mDestinationTravelEstimates;
    private final java.util.List<androidx.car.app.navigation.model.Destination> mDestinations;
    private final boolean mIsLoading;
    private final java.util.List<androidx.car.app.navigation.model.TravelEstimate> mStepTravelEstimates;
    private final java.util.List<androidx.car.app.navigation.model.Step> mSteps;

    public androidx.car.app.model.CarText getCurrentRoad() {
        return this.mCurrentRoad;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.util.List<androidx.car.app.navigation.model.Destination> getDestinations() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mDestinations);
    }

    public java.util.List<androidx.car.app.navigation.model.Step> getSteps() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mSteps);
    }

    public java.util.List<androidx.car.app.navigation.model.TravelEstimate> getDestinationTravelEstimates() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mDestinationTravelEstimates);
    }

    public java.util.List<androidx.car.app.navigation.model.TravelEstimate> getStepTravelEstimates() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mStepTravelEstimates);
    }

    public java.lang.String toString() {
        return "[ destinations : " + this.mDestinations.toString() + ", steps: " + this.mSteps.toString() + ", dest estimates: " + this.mDestinationTravelEstimates.toString() + ", step estimates: " + this.mStepTravelEstimates.toString() + ", road: " + androidx.car.app.model.CarText.toShortString(this.mCurrentRoad) + ", isLoading: " + this.mIsLoading + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mDestinations, this.mSteps, this.mDestinationTravelEstimates, this.mStepTravelEstimates, this.mCurrentRoad);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.Trip)) {
            return false;
        }
        androidx.car.app.navigation.model.Trip trip = (androidx.car.app.navigation.model.Trip) obj;
        return java.util.Objects.equals(this.mDestinations, trip.mDestinations) && java.util.Objects.equals(this.mSteps, trip.mSteps) && java.util.Objects.equals(this.mDestinationTravelEstimates, trip.mDestinationTravelEstimates) && java.util.Objects.equals(this.mStepTravelEstimates, trip.mStepTravelEstimates) && java.util.Objects.equals(this.mCurrentRoad, trip.mCurrentRoad) && java.util.Objects.equals(java.lang.Boolean.valueOf(this.mIsLoading), java.lang.Boolean.valueOf(trip.mIsLoading));
    }

    Trip(androidx.car.app.navigation.model.Trip.Builder builder) {
        this.mDestinations = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mDestinations);
        this.mSteps = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mSteps);
        this.mDestinationTravelEstimates = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mDestinationTravelEstimates);
        this.mStepTravelEstimates = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mStepTravelEstimates);
        this.mCurrentRoad = builder.mCurrentRoad;
        this.mIsLoading = builder.mIsLoading;
    }

    private Trip() {
        this.mDestinations = java.util.Collections.emptyList();
        this.mSteps = java.util.Collections.emptyList();
        this.mDestinationTravelEstimates = java.util.Collections.emptyList();
        this.mStepTravelEstimates = java.util.Collections.emptyList();
        this.mCurrentRoad = null;
        this.mIsLoading = false;
    }

    public static final class Builder {
        androidx.car.app.model.CarText mCurrentRoad;
        boolean mIsLoading;
        final java.util.List<androidx.car.app.navigation.model.Destination> mDestinations = new java.util.ArrayList();
        final java.util.List<androidx.car.app.navigation.model.Step> mSteps = new java.util.ArrayList();
        final java.util.List<androidx.car.app.navigation.model.TravelEstimate> mDestinationTravelEstimates = new java.util.ArrayList();
        final java.util.List<androidx.car.app.navigation.model.TravelEstimate> mStepTravelEstimates = new java.util.ArrayList();

        public androidx.car.app.navigation.model.Trip.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.navigation.model.Trip.Builder addDestination(androidx.car.app.navigation.model.Destination destination, androidx.car.app.navigation.model.TravelEstimate travelEstimate) {
            this.mDestinations.add((androidx.car.app.navigation.model.Destination) java.util.Objects.requireNonNull(destination));
            this.mDestinationTravelEstimates.add((androidx.car.app.navigation.model.TravelEstimate) java.util.Objects.requireNonNull(travelEstimate));
            return this;
        }

        public androidx.car.app.navigation.model.Trip.Builder addStep(androidx.car.app.navigation.model.Step step, androidx.car.app.navigation.model.TravelEstimate travelEstimate) {
            this.mSteps.add((androidx.car.app.navigation.model.Step) java.util.Objects.requireNonNull(step));
            this.mStepTravelEstimates.add((androidx.car.app.navigation.model.TravelEstimate) java.util.Objects.requireNonNull(travelEstimate));
            return this;
        }

        public androidx.car.app.navigation.model.Trip.Builder setCurrentRoad(java.lang.CharSequence charSequence) {
            this.mCurrentRoad = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.navigation.model.Trip build() {
            if (this.mDestinations.size() != this.mDestinationTravelEstimates.size()) {
                throw new java.lang.IllegalArgumentException("Destinations and destination travel estimates sizes must match");
            }
            if (this.mSteps.size() != this.mStepTravelEstimates.size()) {
                throw new java.lang.IllegalArgumentException("Steps and step travel estimates sizes must match");
            }
            if (this.mIsLoading && !this.mSteps.isEmpty()) {
                throw new java.lang.IllegalArgumentException("Step information may not be set while loading");
            }
            return new androidx.car.app.navigation.model.Trip(this);
        }
    }
}
