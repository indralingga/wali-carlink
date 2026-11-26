package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class TravelEstimate {
    public static final long REMAINING_TIME_UNKNOWN = -1;
    private final androidx.car.app.model.DateTimeWithZone mArrivalTimeAtDestination;
    private final androidx.car.app.model.Distance mRemainingDistance;
    private final androidx.car.app.model.CarColor mRemainingDistanceColor;
    private final androidx.car.app.model.CarColor mRemainingTimeColor;
    private final long mRemainingTimeSeconds;
    private final androidx.car.app.model.CarIcon mTripIcon;
    private final androidx.car.app.model.CarText mTripText;

    public androidx.car.app.model.DateTimeWithZone getArrivalTimeAtDestination() {
        return this.mArrivalTimeAtDestination;
    }

    public androidx.car.app.model.Distance getRemainingDistance() {
        return this.mRemainingDistance;
    }

    public androidx.car.app.model.CarColor getRemainingDistanceColor() {
        return this.mRemainingDistanceColor;
    }

    public androidx.car.app.model.CarColor getRemainingTimeColor() {
        return this.mRemainingTimeColor;
    }

    public long getRemainingTimeSeconds() {
        long j = this.mRemainingTimeSeconds;
        if (j >= 0) {
            return j;
        }
        return -1L;
    }

    @androidx.car.app.annotations.RequiresCarApi(5)
    public androidx.car.app.model.CarIcon getTripIcon() {
        return this.mTripIcon;
    }

    @androidx.car.app.annotations.RequiresCarApi(5)
    public androidx.car.app.model.CarText getTripText() {
        return this.mTripText;
    }

    public java.lang.String toString() {
        return "[ remaining distance: " + this.mRemainingDistance + ", time (s): " + this.mRemainingTimeSeconds + ", ETA: " + this.mArrivalTimeAtDestination + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mRemainingDistance, java.lang.Long.valueOf(this.mRemainingTimeSeconds), this.mArrivalTimeAtDestination, this.mRemainingTimeColor, this.mRemainingDistanceColor, this.mTripText, this.mTripIcon);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.TravelEstimate)) {
            return false;
        }
        androidx.car.app.navigation.model.TravelEstimate travelEstimate = (androidx.car.app.navigation.model.TravelEstimate) obj;
        return java.util.Objects.equals(this.mRemainingDistance, travelEstimate.mRemainingDistance) && this.mRemainingTimeSeconds == travelEstimate.mRemainingTimeSeconds && java.util.Objects.equals(this.mArrivalTimeAtDestination, travelEstimate.mArrivalTimeAtDestination) && java.util.Objects.equals(this.mRemainingTimeColor, travelEstimate.mRemainingTimeColor) && java.util.Objects.equals(this.mRemainingDistanceColor, travelEstimate.mRemainingDistanceColor) && java.util.Objects.equals(this.mTripText, travelEstimate.mTripText) && java.util.Objects.equals(this.mTripIcon, travelEstimate.mTripIcon);
    }

    private TravelEstimate() {
        this.mRemainingDistance = null;
        this.mRemainingTimeSeconds = 0L;
        this.mArrivalTimeAtDestination = null;
        this.mRemainingTimeColor = androidx.car.app.model.CarColor.DEFAULT;
        this.mRemainingDistanceColor = androidx.car.app.model.CarColor.DEFAULT;
        this.mTripText = null;
        this.mTripIcon = null;
    }

    TravelEstimate(androidx.car.app.navigation.model.TravelEstimate.Builder builder) {
        this.mRemainingDistance = builder.mRemainingDistance;
        this.mRemainingTimeSeconds = builder.mRemainingTimeSeconds;
        this.mArrivalTimeAtDestination = builder.mArrivalTimeAtDestination;
        this.mRemainingTimeColor = builder.mRemainingTimeColor;
        this.mRemainingDistanceColor = builder.mRemainingDistanceColor;
        this.mTripText = builder.mTripText;
        this.mTripIcon = builder.mTripIcon;
    }

    public static final class Builder {
        final androidx.car.app.model.DateTimeWithZone mArrivalTimeAtDestination;
        final androidx.car.app.model.Distance mRemainingDistance;
        androidx.car.app.model.CarIcon mTripIcon;
        androidx.car.app.model.CarText mTripText;
        long mRemainingTimeSeconds = -1;
        androidx.car.app.model.CarColor mRemainingTimeColor = androidx.car.app.model.CarColor.DEFAULT;
        androidx.car.app.model.CarColor mRemainingDistanceColor = androidx.car.app.model.CarColor.DEFAULT;

        public Builder(androidx.car.app.model.Distance distance, androidx.car.app.model.DateTimeWithZone dateTimeWithZone) {
            this.mRemainingDistance = (androidx.car.app.model.Distance) java.util.Objects.requireNonNull(distance);
            this.mArrivalTimeAtDestination = (androidx.car.app.model.DateTimeWithZone) java.util.Objects.requireNonNull(dateTimeWithZone);
        }

        public Builder(androidx.car.app.model.Distance distance, java.time.ZonedDateTime zonedDateTime) {
            this.mRemainingDistance = (androidx.car.app.model.Distance) java.util.Objects.requireNonNull(distance);
            this.mArrivalTimeAtDestination = androidx.car.app.model.DateTimeWithZone.create((java.time.ZonedDateTime) java.util.Objects.requireNonNull(zonedDateTime));
        }

        public androidx.car.app.navigation.model.TravelEstimate.Builder setRemainingTimeSeconds(long j) {
            this.mRemainingTimeSeconds = validateRemainingTime(j);
            return this;
        }

        public androidx.car.app.navigation.model.TravelEstimate.Builder setRemainingTime(java.time.Duration duration) {
            return androidx.car.app.navigation.model.TravelEstimate.Builder.Api26Impl.setRemainingTime(this, duration);
        }

        public androidx.car.app.navigation.model.TravelEstimate.Builder setRemainingTimeColor(androidx.car.app.model.CarColor carColor) {
            androidx.car.app.model.constraints.CarColorConstraints.STANDARD_ONLY.validateOrThrow((androidx.car.app.model.CarColor) java.util.Objects.requireNonNull(carColor));
            this.mRemainingTimeColor = carColor;
            return this;
        }

        public androidx.car.app.navigation.model.TravelEstimate.Builder setRemainingDistanceColor(androidx.car.app.model.CarColor carColor) {
            androidx.car.app.model.constraints.CarColorConstraints.STANDARD_ONLY.validateOrThrow((androidx.car.app.model.CarColor) java.util.Objects.requireNonNull(carColor));
            this.mRemainingDistanceColor = carColor;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(5)
        public androidx.car.app.navigation.model.TravelEstimate.Builder setTripText(androidx.car.app.model.CarText carText) {
            this.mTripText = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_WITH_COLORS.validateOrThrow(this.mTripText);
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(5)
        public androidx.car.app.navigation.model.TravelEstimate.Builder setTripIcon(androidx.car.app.model.CarIcon carIcon) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mTripIcon = carIcon;
            return this;
        }

        public androidx.car.app.navigation.model.TravelEstimate build() {
            return new androidx.car.app.navigation.model.TravelEstimate(this);
        }

        static long validateRemainingTime(long j) {
            if (j >= 0 || j == -1) {
                return j;
            }
            throw new java.lang.IllegalArgumentException("Remaining time must be a larger than or equal to zero, or set to REMAINING_TIME_UNKNOWN");
        }

        private static final class Api26Impl {
            private Api26Impl() {
            }

            public static androidx.car.app.navigation.model.TravelEstimate.Builder setRemainingTime(androidx.car.app.navigation.model.TravelEstimate.Builder builder, java.time.Duration duration) {
                java.util.Objects.requireNonNull(duration);
                builder.mRemainingTimeSeconds = androidx.car.app.navigation.model.TravelEstimate.Builder.validateRemainingTime(duration.getSeconds());
                return builder;
            }
        }
    }
}
