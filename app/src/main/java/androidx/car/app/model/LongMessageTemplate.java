package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(2)
public final class LongMessageTemplate implements androidx.car.app.model.Template {
    private final java.util.List<androidx.car.app.model.Action> mActionList;
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Action mHeaderAction;
    private final androidx.car.app.model.CarText mMessage;
    private final androidx.car.app.model.CarText mTitle;

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public androidx.car.app.model.Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public java.lang.String toString() {
        return "LongMessageTemplate";
    }

    public androidx.car.app.model.CarText getMessage() {
        return (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(this.mMessage);
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mActionList);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mTitle, this.mMessage, this.mHeaderAction, this.mActionList, this.mActionStrip);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.LongMessageTemplate)) {
            return false;
        }
        androidx.car.app.model.LongMessageTemplate longMessageTemplate = (androidx.car.app.model.LongMessageTemplate) obj;
        return java.util.Objects.equals(this.mTitle, longMessageTemplate.mTitle) && java.util.Objects.equals(this.mMessage, longMessageTemplate.mMessage) && java.util.Objects.equals(this.mHeaderAction, longMessageTemplate.mHeaderAction) && java.util.Objects.equals(this.mActionList, longMessageTemplate.mActionList) && java.util.Objects.equals(this.mActionStrip, longMessageTemplate.mActionStrip);
    }

    LongMessageTemplate(androidx.car.app.model.LongMessageTemplate.Builder builder) {
        this.mTitle = builder.mTitle;
        this.mMessage = builder.mMessage;
        this.mActionStrip = builder.mActionStrip;
        this.mHeaderAction = builder.mHeaderAction;
        this.mActionList = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActionList);
    }

    private LongMessageTemplate() {
        this.mTitle = null;
        this.mMessage = null;
        this.mActionStrip = null;
        this.mHeaderAction = null;
        this.mActionList = java.util.Collections.emptyList();
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    public static final class Builder {
        java.util.List<androidx.car.app.model.Action> mActionList = new java.util.ArrayList();
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.Action mHeaderAction;
        final androidx.car.app.model.CarText mMessage;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.model.LongMessageTemplate.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.model.LongMessageTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.model.LongMessageTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_SIMPLE.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        public androidx.car.app.model.LongMessageTemplate.Builder addAction(androidx.car.app.model.Action action) {
            java.util.Objects.requireNonNull(action);
            if (!((androidx.car.app.model.OnClickDelegate) java.util.Objects.requireNonNull(action.getOnClickDelegate())).isParkedOnly()) {
                throw new java.lang.IllegalArgumentException("The action must use a ParkedOnlyOnClickListener");
            }
            this.mActionList.add(action);
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_BODY_WITH_PRIMARY_ACTION.validateOrThrow(this.mActionList);
            return this;
        }

        public androidx.car.app.model.LongMessageTemplate build() {
            if (this.mMessage.isEmpty()) {
                throw new java.lang.IllegalStateException("Message cannot be empty");
            }
            return new androidx.car.app.model.LongMessageTemplate(this);
        }

        public Builder(java.lang.CharSequence charSequence) {
            this.mMessage = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
        }
    }
}
