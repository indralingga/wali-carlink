package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class Header {
    private final java.util.List<androidx.car.app.model.Action> mEndHeaderActions;
    private final androidx.car.app.model.Action mStartHeaderAction;
    private final androidx.car.app.model.CarText mTitle;

    public java.util.List<androidx.car.app.model.Action> getEndHeaderActions() {
        return this.mEndHeaderActions;
    }

    public androidx.car.app.model.Action getStartHeaderAction() {
        return this.mStartHeaderAction;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    Header(androidx.car.app.model.Header.Builder builder) {
        this.mTitle = builder.mTitle;
        this.mStartHeaderAction = builder.mStartHeaderAction;
        this.mEndHeaderActions = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mEndHeaderActions);
    }

    private Header() {
        this.mTitle = null;
        this.mStartHeaderAction = null;
        this.mEndHeaderActions = new java.util.ArrayList();
    }

    public java.lang.String toString() {
        return "Header: " + this.mTitle;
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mTitle, this.mEndHeaderActions, this.mStartHeaderAction);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.Header)) {
            return false;
        }
        androidx.car.app.model.Header header = (androidx.car.app.model.Header) obj;
        return java.util.Objects.equals(this.mTitle, header.mTitle) && java.util.Objects.equals(this.mEndHeaderActions, header.mEndHeaderActions) && java.util.Objects.equals(this.mStartHeaderAction, header.mStartHeaderAction);
    }

    public static final class Builder {
        final java.util.List<androidx.car.app.model.Action> mEndHeaderActions = new java.util.ArrayList();
        androidx.car.app.model.Action mStartHeaderAction;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.model.Header.Builder addEndHeaderAction(androidx.car.app.model.Action action) {
            this.mEndHeaderActions.add((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action));
            return this;
        }

        public androidx.car.app.model.Header.Builder setStartHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mStartHeaderAction = action;
            return this;
        }

        public androidx.car.app.model.Header.Builder setTitle(java.lang.CharSequence charSequence) {
            return setTitle(androidx.car.app.model.CarText.create(charSequence));
        }

        public androidx.car.app.model.Header.Builder setTitle(androidx.car.app.model.CarText carText) {
            this.mTitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.model.Header build() {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_MULTI_HEADER.validateOrThrow(this.mEndHeaderActions);
            if (androidx.car.app.model.CarText.isNullOrEmpty(this.mTitle) && this.mStartHeaderAction == null) {
                throw new java.lang.IllegalStateException("Either the title or start header action must be set");
            }
            return new androidx.car.app.model.Header(this);
        }
    }
}
