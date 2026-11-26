package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class Step {
    private final androidx.car.app.model.CarText mCue;
    private final java.util.List<androidx.car.app.navigation.model.Lane> mLanes;
    private final androidx.car.app.model.CarIcon mLanesImage;
    private final androidx.car.app.navigation.model.Maneuver mManeuver;
    private final androidx.car.app.model.CarText mRoad;

    public androidx.car.app.model.CarText getCue() {
        return this.mCue;
    }

    public androidx.car.app.model.CarIcon getLanesImage() {
        return this.mLanesImage;
    }

    public androidx.car.app.navigation.model.Maneuver getManeuver() {
        return this.mManeuver;
    }

    public androidx.car.app.model.CarText getRoad() {
        return this.mRoad;
    }

    public java.util.List<androidx.car.app.navigation.model.Lane> getLanes() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mLanes);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sbAppend = new java.lang.StringBuilder("[maneuver: ").append(this.mManeuver).append(", lane count: ");
        java.util.List<androidx.car.app.navigation.model.Lane> list = this.mLanes;
        return sbAppend.append(list != null ? list.size() : 0).append(", lanes image: ").append(this.mLanesImage).append(", cue: ").append(androidx.car.app.model.CarText.toShortString(this.mCue)).append(", road: ").append(androidx.car.app.model.CarText.toShortString(this.mRoad)).append("]").toString();
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mManeuver, this.mLanes, this.mLanesImage, this.mCue, this.mRoad);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.Step)) {
            return false;
        }
        androidx.car.app.navigation.model.Step step = (androidx.car.app.navigation.model.Step) obj;
        return java.util.Objects.equals(this.mManeuver, step.mManeuver) && java.util.Objects.equals(this.mLanes, step.mLanes) && java.util.Objects.equals(this.mLanesImage, step.mLanesImage) && java.util.Objects.equals(this.mCue, step.mCue) && java.util.Objects.equals(this.mRoad, step.mRoad);
    }

    Step(androidx.car.app.navigation.model.Maneuver maneuver, java.util.List<androidx.car.app.navigation.model.Lane> list, androidx.car.app.model.CarIcon carIcon, androidx.car.app.model.CarText carText, androidx.car.app.model.CarText carText2) {
        this.mManeuver = maneuver;
        this.mLanes = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(list);
        androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow(carIcon);
        this.mLanesImage = carIcon;
        this.mCue = carText;
        this.mRoad = carText2;
    }

    private Step() {
        this.mManeuver = null;
        this.mLanes = java.util.Collections.emptyList();
        this.mLanesImage = null;
        this.mCue = null;
        this.mRoad = null;
    }

    public static final class Builder {
        private androidx.car.app.model.CarText mCue;
        private final java.util.List<androidx.car.app.navigation.model.Lane> mLanes = new java.util.ArrayList();
        private androidx.car.app.model.CarIcon mLanesImage;
        private androidx.car.app.navigation.model.Maneuver mManeuver;
        private androidx.car.app.model.CarText mRoad;

        public Builder() {
        }

        public Builder(java.lang.CharSequence charSequence) {
            this.mCue = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_AND_ICON.validateOrThrow(this.mCue);
        }

        public Builder(androidx.car.app.model.CarText carText) {
            this.mCue = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_AND_ICON.validateOrThrow(this.mCue);
        }

        public androidx.car.app.navigation.model.Step.Builder setManeuver(androidx.car.app.navigation.model.Maneuver maneuver) {
            this.mManeuver = (androidx.car.app.navigation.model.Maneuver) java.util.Objects.requireNonNull(maneuver);
            return this;
        }

        public androidx.car.app.navigation.model.Step.Builder addLane(androidx.car.app.navigation.model.Lane lane) {
            this.mLanes.add((androidx.car.app.navigation.model.Lane) java.util.Objects.requireNonNull(lane));
            return this;
        }

        public androidx.car.app.navigation.model.Step.Builder setLanesImage(androidx.car.app.model.CarIcon carIcon) {
            this.mLanesImage = (androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon);
            return this;
        }

        public androidx.car.app.navigation.model.Step.Builder setCue(java.lang.CharSequence charSequence) {
            this.mCue = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_AND_ICON.validateOrThrow(this.mCue);
            return this;
        }

        public androidx.car.app.navigation.model.Step.Builder setRoad(java.lang.CharSequence charSequence) {
            this.mRoad = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mRoad);
            return this;
        }

        public androidx.car.app.navigation.model.Step build() {
            if (this.mLanesImage != null && this.mLanes.isEmpty()) {
                throw new java.lang.IllegalStateException("A step must have lane data when the lanes image is set");
            }
            return new androidx.car.app.navigation.model.Step(this.mManeuver, this.mLanes, this.mLanesImage, this.mCue, this.mRoad);
        }
    }
}
