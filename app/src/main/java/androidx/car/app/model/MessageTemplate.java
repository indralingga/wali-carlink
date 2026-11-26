package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class MessageTemplate implements androidx.car.app.model.Template {
    private final java.util.List<androidx.car.app.model.Action> mActionList;
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.CarText mDebugMessage;
    private final androidx.car.app.model.Action mHeaderAction;
    private final androidx.car.app.model.CarIcon mIcon;
    private final boolean mIsLoading;
    private final androidx.car.app.model.CarText mMessage;
    private final androidx.car.app.model.CarText mTitle;

    @androidx.car.app.annotations.RequiresCarApi(2)
    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public androidx.car.app.model.CarText getDebugMessage() {
        return this.mDebugMessage;
    }

    public androidx.car.app.model.Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public androidx.car.app.model.CarIcon getIcon() {
        return this.mIcon;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.lang.String toString() {
        return "MessageTemplate";
    }

    public androidx.car.app.model.CarText getMessage() {
        return (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(this.mMessage);
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mActionList);
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Boolean.valueOf(this.mIsLoading), this.mTitle, this.mMessage, this.mDebugMessage, this.mHeaderAction, this.mActionList, this.mIcon, this.mActionStrip);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.MessageTemplate)) {
            return false;
        }
        androidx.car.app.model.MessageTemplate messageTemplate = (androidx.car.app.model.MessageTemplate) obj;
        return this.mIsLoading == messageTemplate.mIsLoading && java.util.Objects.equals(this.mTitle, messageTemplate.mTitle) && java.util.Objects.equals(this.mMessage, messageTemplate.mMessage) && java.util.Objects.equals(this.mDebugMessage, messageTemplate.mDebugMessage) && java.util.Objects.equals(this.mHeaderAction, messageTemplate.mHeaderAction) && java.util.Objects.equals(this.mActionList, messageTemplate.mActionList) && java.util.Objects.equals(this.mIcon, messageTemplate.mIcon) && java.util.Objects.equals(this.mActionStrip, messageTemplate.mActionStrip);
    }

    MessageTemplate(androidx.car.app.model.MessageTemplate.Builder builder) {
        this.mIsLoading = builder.mIsLoading;
        this.mTitle = builder.mTitle;
        this.mMessage = builder.mMessage;
        this.mDebugMessage = builder.mDebugMessage;
        this.mIcon = builder.mIcon;
        this.mHeaderAction = builder.mHeaderAction;
        this.mActionStrip = builder.mActionStrip;
        this.mActionList = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActionList);
    }

    private MessageTemplate() {
        this.mIsLoading = false;
        this.mTitle = null;
        this.mMessage = null;
        this.mDebugMessage = null;
        this.mIcon = null;
        this.mHeaderAction = null;
        this.mActionStrip = null;
        this.mActionList = java.util.Collections.emptyList();
    }

    public static final class Builder {
        java.util.List<androidx.car.app.model.Action> mActionList = new java.util.ArrayList();
        androidx.car.app.model.ActionStrip mActionStrip;
        java.lang.Throwable mDebugCause;
        androidx.car.app.model.CarText mDebugMessage;
        java.lang.String mDebugString;
        androidx.car.app.model.Action mHeaderAction;
        androidx.car.app.model.CarIcon mIcon;
        boolean mIsLoading;
        androidx.car.app.model.CarText mMessage;
        androidx.car.app.model.CarText mTitle;

        @androidx.car.app.annotations.RequiresCarApi(2)
        public androidx.car.app.model.MessageTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.model.MessageTemplate.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.model.MessageTemplate.Builder setDebugMessage(java.lang.Throwable th) {
            this.mDebugCause = (java.lang.Throwable) java.util.Objects.requireNonNull(th);
            return this;
        }

        public androidx.car.app.model.MessageTemplate.Builder setDebugMessage(java.lang.String str) {
            this.mDebugString = (java.lang.String) java.util.Objects.requireNonNull(str);
            return this;
        }

        public androidx.car.app.model.MessageTemplate.Builder setIcon(androidx.car.app.model.CarIcon carIcon) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mIcon = carIcon;
            return this;
        }

        public androidx.car.app.model.MessageTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(2)
        public androidx.car.app.model.MessageTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_SIMPLE.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        public androidx.car.app.model.MessageTemplate.Builder addAction(androidx.car.app.model.Action action) {
            this.mActionList.add((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action));
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_BODY_WITH_PRIMARY_ACTION.validateOrThrow(this.mActionList);
            return this;
        }

        public androidx.car.app.model.MessageTemplate build() {
            if (this.mIsLoading && this.mIcon != null) {
                throw new java.lang.IllegalStateException("Template in a loading state can not have an icon");
            }
            if (this.mMessage.isEmpty()) {
                throw new java.lang.IllegalStateException("Message cannot be empty");
            }
            java.lang.String str = this.mDebugString;
            if (str == null) {
                str = "";
            }
            if (!str.isEmpty() && this.mDebugCause != null) {
                str = str + "\n";
            }
            java.lang.String str2 = str + android.util.Log.getStackTraceString(this.mDebugCause);
            if (!str2.isEmpty()) {
                this.mDebugMessage = androidx.car.app.model.CarText.create(str2);
            }
            return new androidx.car.app.model.MessageTemplate(this);
        }

        public Builder(java.lang.CharSequence charSequence) {
            this.mMessage = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
        }

        public Builder(androidx.car.app.model.CarText carText) {
            this.mMessage = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
        }
    }
}
