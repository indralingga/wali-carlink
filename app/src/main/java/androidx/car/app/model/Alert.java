package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class Alert {
    private static final int MAX_ACTION_COUNT = 2;
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.model.AlertCallbackDelegate mCallbackDelegate;
    private final long mDuration;
    private final androidx.car.app.model.CarIcon mIcon;
    private final int mId;
    private final androidx.car.app.model.CarText mSubtitle;
    private final androidx.car.app.model.CarText mTitle;

    public java.util.List<androidx.car.app.model.Action> getActions() {
        return this.mActions;
    }

    public androidx.car.app.model.AlertCallbackDelegate getCallbackDelegate() {
        return this.mCallbackDelegate;
    }

    public long getDurationMillis() {
        return this.mDuration;
    }

    public androidx.car.app.model.CarIcon getIcon() {
        return this.mIcon;
    }

    public int getId() {
        return this.mId;
    }

    public androidx.car.app.model.CarText getSubtitle() {
        return this.mSubtitle;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public java.lang.String toString() {
        return "[id: " + this.mId + ", title: " + this.mTitle + ", icon: " + this.mIcon + "]";
    }

    Alert(androidx.car.app.model.Alert.Builder builder) {
        this.mId = builder.mId;
        this.mTitle = builder.mTitle;
        this.mSubtitle = builder.mSubtitle;
        this.mIcon = builder.mIcon;
        this.mActions = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActions);
        this.mDuration = builder.mDuration;
        this.mCallbackDelegate = builder.mCallbackDelegate;
    }

    private Alert() {
        this.mId = 0;
        this.mTitle = androidx.car.app.model.CarText.create("");
        this.mSubtitle = null;
        this.mIcon = null;
        this.mActions = new java.util.ArrayList();
        this.mDuration = 0L;
        this.mCallbackDelegate = null;
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Integer.valueOf(this.mId));
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof androidx.car.app.model.Alert) && this.mId == ((androidx.car.app.model.Alert) obj).mId;
    }

    public static final class Builder {
        java.util.List<androidx.car.app.model.Action> mActions;
        androidx.car.app.model.AlertCallbackDelegate mCallbackDelegate;
        long mDuration;
        androidx.car.app.model.CarIcon mIcon;
        int mId;
        androidx.car.app.model.CarText mSubtitle;
        androidx.car.app.model.CarText mTitle;

        public Builder(int i, androidx.car.app.model.CarText carText, long j) {
            if (j <= 0) {
                throw new java.lang.IllegalArgumentException("Duration should be a positive number.");
            }
            this.mId = i;
            this.mTitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            this.mDuration = j;
            this.mActions = new java.util.ArrayList(2);
        }

        public androidx.car.app.model.Alert.Builder setSubtitle(androidx.car.app.model.CarText carText) {
            this.mSubtitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            return this;
        }

        public androidx.car.app.model.Alert.Builder setIcon(androidx.car.app.model.CarIcon carIcon) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mIcon = carIcon;
            return this;
        }

        public androidx.car.app.model.Alert.Builder addAction(androidx.car.app.model.Action action) {
            if (this.mActions.size() >= 2) {
                throw new java.lang.IllegalStateException("Cannot add more than 2 actions.");
            }
            this.mActions.add(action);
            return this;
        }

        public androidx.car.app.model.Alert.Builder setCallback(androidx.car.app.model.AlertCallback alertCallback) {
            this.mCallbackDelegate = androidx.car.app.model.AlertCallbackDelegateImpl.create((androidx.car.app.model.AlertCallback) java.util.Objects.requireNonNull(alertCallback));
            return this;
        }

        public androidx.car.app.model.Alert build() {
            return new androidx.car.app.model.Alert(this);
        }
    }
}
