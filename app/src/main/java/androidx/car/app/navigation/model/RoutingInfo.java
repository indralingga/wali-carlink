package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class RoutingInfo implements androidx.car.app.navigation.model.NavigationTemplate.NavigationInfo {
    private final androidx.car.app.model.Distance mCurrentDistance;
    private final androidx.car.app.navigation.model.Step mCurrentStep;
    private final boolean mIsLoading;
    private final androidx.car.app.model.CarIcon mJunctionImage;
    private final androidx.car.app.navigation.model.Step mNextStep;

    public androidx.car.app.model.Distance getCurrentDistance() {
        return this.mCurrentDistance;
    }

    public androidx.car.app.navigation.model.Step getCurrentStep() {
        return this.mCurrentStep;
    }

    public androidx.car.app.model.CarIcon getJunctionImage() {
        return this.mJunctionImage;
    }

    public androidx.car.app.navigation.model.Step getNextStep() {
        return this.mNextStep;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.lang.String toString() {
        return "RoutingInfo";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mCurrentStep, this.mCurrentDistance, this.mNextStep, this.mJunctionImage, java.lang.Boolean.valueOf(this.mIsLoading));
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.RoutingInfo)) {
            return false;
        }
        androidx.car.app.navigation.model.RoutingInfo routingInfo = (androidx.car.app.navigation.model.RoutingInfo) obj;
        return this.mIsLoading == routingInfo.mIsLoading && java.util.Objects.equals(this.mCurrentStep, routingInfo.mCurrentStep) && java.util.Objects.equals(this.mCurrentDistance, routingInfo.mCurrentDistance) && java.util.Objects.equals(this.mNextStep, routingInfo.mNextStep) && java.util.Objects.equals(this.mJunctionImage, routingInfo.mJunctionImage);
    }

    RoutingInfo(androidx.car.app.navigation.model.RoutingInfo.Builder builder) {
        this.mCurrentStep = builder.mCurrentStep;
        this.mCurrentDistance = builder.mCurrentDistance;
        this.mNextStep = builder.mNextStep;
        this.mJunctionImage = builder.mJunctionImage;
        this.mIsLoading = builder.mIsLoading;
    }

    private RoutingInfo() {
        this.mCurrentStep = null;
        this.mCurrentDistance = null;
        this.mNextStep = null;
        this.mJunctionImage = null;
        this.mIsLoading = false;
    }

    public static final class Builder {
        androidx.car.app.model.Distance mCurrentDistance;
        androidx.car.app.navigation.model.Step mCurrentStep;
        boolean mIsLoading;
        androidx.car.app.model.CarIcon mJunctionImage;
        androidx.car.app.navigation.model.Step mNextStep;

        public androidx.car.app.navigation.model.RoutingInfo.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.navigation.model.RoutingInfo.Builder setCurrentStep(androidx.car.app.navigation.model.Step step, androidx.car.app.model.Distance distance) {
            this.mCurrentStep = (androidx.car.app.navigation.model.Step) java.util.Objects.requireNonNull(step);
            this.mCurrentDistance = (androidx.car.app.model.Distance) java.util.Objects.requireNonNull(distance);
            return this;
        }

        public androidx.car.app.navigation.model.RoutingInfo.Builder setNextStep(androidx.car.app.navigation.model.Step step) {
            this.mNextStep = (androidx.car.app.navigation.model.Step) java.util.Objects.requireNonNull(step);
            return this;
        }

        public androidx.car.app.navigation.model.RoutingInfo.Builder setJunctionImage(androidx.car.app.model.CarIcon carIcon) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mJunctionImage = carIcon;
            return this;
        }

        public androidx.car.app.navigation.model.RoutingInfo build() {
            androidx.car.app.navigation.model.Step step = this.mCurrentStep;
            androidx.car.app.model.Distance distance = this.mCurrentDistance;
            if (this.mIsLoading) {
                if (step != null || distance != null || this.mNextStep != null || this.mJunctionImage != null) {
                    throw new java.lang.IllegalStateException("The routing info is set to loading but is not empty");
                }
            } else {
                if (step == null || distance == null) {
                    throw new java.lang.IllegalStateException("Current step and distance must be set during the navigating state");
                }
                if (!step.getLanes().isEmpty() && step.getLanesImage() == null) {
                    throw new java.lang.IllegalStateException("Current step must have a lanes image if the lane information is set");
                }
            }
            return new androidx.car.app.navigation.model.RoutingInfo(this);
        }
    }
}
