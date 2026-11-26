package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class NavigationTemplate implements androidx.car.app.model.Template {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.CarColor mBackgroundColor;
    private final androidx.car.app.navigation.model.TravelEstimate mDestinationTravelEstimate;
    private final androidx.car.app.model.ActionStrip mMapActionStrip;
    private final androidx.car.app.navigation.model.NavigationTemplate.NavigationInfo mNavigationInfo;
    private final androidx.car.app.navigation.model.PanModeDelegate mPanModeDelegate;
    private final androidx.car.app.model.Toggle mPanModeToggle;

    public interface NavigationInfo {
    }

    public androidx.car.app.model.CarColor getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public androidx.car.app.navigation.model.TravelEstimate getDestinationTravelEstimate() {
        return this.mDestinationTravelEstimate;
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    public androidx.car.app.model.ActionStrip getMapActionStrip() {
        return this.mMapActionStrip;
    }

    public androidx.car.app.navigation.model.NavigationTemplate.NavigationInfo getNavigationInfo() {
        return this.mNavigationInfo;
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    public androidx.car.app.navigation.model.PanModeDelegate getPanModeDelegate() {
        return this.mPanModeDelegate;
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    @java.lang.Deprecated
    public androidx.car.app.model.Toggle getPanModeToggle() {
        return this.mPanModeToggle;
    }

    public java.lang.String toString() {
        return "NavigationTemplate";
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return (androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(this.mActionStrip);
    }

    public int hashCode() {
        java.lang.Object[] objArr = new java.lang.Object[7];
        objArr[0] = this.mNavigationInfo;
        objArr[1] = this.mBackgroundColor;
        objArr[2] = this.mDestinationTravelEstimate;
        objArr[3] = this.mActionStrip;
        objArr[4] = this.mMapActionStrip;
        objArr[5] = this.mPanModeToggle;
        objArr[6] = java.lang.Boolean.valueOf(this.mPanModeDelegate == null);
        return java.util.Objects.hash(objArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.NavigationTemplate)) {
            return false;
        }
        androidx.car.app.navigation.model.NavigationTemplate navigationTemplate = (androidx.car.app.navigation.model.NavigationTemplate) obj;
        if (java.util.Objects.equals(this.mNavigationInfo, navigationTemplate.mNavigationInfo) && java.util.Objects.equals(this.mBackgroundColor, navigationTemplate.mBackgroundColor) && java.util.Objects.equals(this.mDestinationTravelEstimate, navigationTemplate.mDestinationTravelEstimate) && java.util.Objects.equals(this.mActionStrip, navigationTemplate.mActionStrip) && java.util.Objects.equals(this.mMapActionStrip, navigationTemplate.mMapActionStrip) && java.util.Objects.equals(this.mPanModeToggle, navigationTemplate.mPanModeToggle)) {
            if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mPanModeDelegate == null), java.lang.Boolean.valueOf(navigationTemplate.mPanModeDelegate == null))) {
                return true;
            }
        }
        return false;
    }

    NavigationTemplate(androidx.car.app.navigation.model.NavigationTemplate.Builder builder) {
        this.mNavigationInfo = builder.mNavigationInfo;
        this.mBackgroundColor = builder.mBackgroundColor;
        this.mDestinationTravelEstimate = builder.mDestinationTravelEstimate;
        this.mActionStrip = builder.mActionStrip;
        this.mMapActionStrip = builder.mMapActionStrip;
        this.mPanModeToggle = builder.mPanModeToggle;
        this.mPanModeDelegate = builder.mPanModeDelegate;
    }

    private NavigationTemplate() {
        this.mNavigationInfo = null;
        this.mBackgroundColor = null;
        this.mDestinationTravelEstimate = null;
        this.mActionStrip = null;
        this.mMapActionStrip = null;
        this.mPanModeToggle = null;
        this.mPanModeDelegate = null;
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.CarColor mBackgroundColor;
        androidx.car.app.navigation.model.TravelEstimate mDestinationTravelEstimate;
        androidx.car.app.model.ActionStrip mMapActionStrip;
        androidx.car.app.navigation.model.NavigationTemplate.NavigationInfo mNavigationInfo;
        androidx.car.app.navigation.model.PanModeDelegate mPanModeDelegate;
        androidx.car.app.model.Toggle mPanModeToggle;

        public androidx.car.app.navigation.model.NavigationTemplate.Builder setNavigationInfo(androidx.car.app.navigation.model.NavigationTemplate.NavigationInfo navigationInfo) {
            this.mNavigationInfo = (androidx.car.app.navigation.model.NavigationTemplate.NavigationInfo) java.util.Objects.requireNonNull(navigationInfo);
            return this;
        }

        public androidx.car.app.navigation.model.NavigationTemplate.Builder setBackgroundColor(androidx.car.app.model.CarColor carColor) {
            androidx.car.app.model.constraints.CarColorConstraints.UNCONSTRAINED.validateOrThrow((androidx.car.app.model.CarColor) java.util.Objects.requireNonNull(carColor));
            this.mBackgroundColor = carColor;
            return this;
        }

        public androidx.car.app.navigation.model.NavigationTemplate.Builder setDestinationTravelEstimate(androidx.car.app.navigation.model.TravelEstimate travelEstimate) {
            if (((androidx.car.app.navigation.model.TravelEstimate) java.util.Objects.requireNonNull(travelEstimate)).getRemainingTimeSeconds() < 0 && ((androidx.car.app.navigation.model.TravelEstimate) java.util.Objects.requireNonNull(travelEstimate)).getRemainingTimeSeconds() != -1) {
                throw new java.lang.IllegalArgumentException("The destination travel estimate's remaining time must be greater or equal to zero");
            }
            this.mDestinationTravelEstimate = travelEstimate;
            return this;
        }

        public androidx.car.app.navigation.model.NavigationTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_NAVIGATION.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(2)
        public androidx.car.app.navigation.model.NavigationTemplate.Builder setMapActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_MAP.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mMapActionStrip = actionStrip;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(2)
        public androidx.car.app.navigation.model.NavigationTemplate.Builder setPanModeListener(final androidx.car.app.navigation.model.PanModeListener panModeListener) {
            java.util.Objects.requireNonNull(panModeListener);
            this.mPanModeToggle = new androidx.car.app.model.Toggle.Builder(new androidx.car.app.model.Toggle.OnCheckedChangeListener() { // from class: androidx.car.app.navigation.model.NavigationTemplate$Builder$$ExternalSyntheticLambda0
                @Override // androidx.car.app.model.Toggle.OnCheckedChangeListener
                public final void onCheckedChange(boolean z) {
                    panModeListener.onPanModeChanged(z);
                }
            }).build();
            this.mPanModeDelegate = androidx.car.app.navigation.model.PanModeDelegateImpl.create(panModeListener);
            return this;
        }

        public androidx.car.app.navigation.model.NavigationTemplate build() {
            if (this.mActionStrip == null) {
                throw new java.lang.IllegalStateException("Action strip for this template must be set");
            }
            return new androidx.car.app.navigation.model.NavigationTemplate(this);
        }
    }
}
