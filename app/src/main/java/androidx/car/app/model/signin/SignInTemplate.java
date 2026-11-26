package androidx.car.app.model.signin;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(2)
public final class SignInTemplate implements androidx.car.app.model.Template {
    private final java.util.List<androidx.car.app.model.Action> mActionList;
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.CarText mAdditionalText;
    private final androidx.car.app.model.Action mHeaderAction;
    private final androidx.car.app.model.CarText mInstructions;
    private final boolean mIsLoading;
    private final androidx.car.app.model.signin.SignInTemplate.SignInMethod mSignInMethod;
    private final androidx.car.app.model.CarText mTitle;

    public interface SignInMethod {
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public androidx.car.app.model.CarText getAdditionalText() {
        return this.mAdditionalText;
    }

    public androidx.car.app.model.Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public androidx.car.app.model.CarText getInstructions() {
        return this.mInstructions;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.lang.String toString() {
        return "SignInTemplate";
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mActionList);
    }

    public androidx.car.app.model.signin.SignInTemplate.SignInMethod getSignInMethod() {
        return (androidx.car.app.model.signin.SignInTemplate.SignInMethod) java.util.Objects.requireNonNull(this.mSignInMethod);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.signin.SignInTemplate)) {
            return false;
        }
        androidx.car.app.model.signin.SignInTemplate signInTemplate = (androidx.car.app.model.signin.SignInTemplate) obj;
        return this.mIsLoading == signInTemplate.mIsLoading && java.util.Objects.equals(this.mHeaderAction, signInTemplate.mHeaderAction) && java.util.Objects.equals(this.mTitle, signInTemplate.mTitle) && java.util.Objects.equals(this.mInstructions, signInTemplate.mInstructions) && java.util.Objects.equals(this.mAdditionalText, signInTemplate.mAdditionalText) && java.util.Objects.equals(this.mActionStrip, signInTemplate.mActionStrip) && java.util.Objects.equals(this.mActionList, signInTemplate.mActionList) && java.util.Objects.equals(this.mSignInMethod, signInTemplate.mSignInMethod);
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Boolean.valueOf(this.mIsLoading), this.mHeaderAction, this.mTitle, this.mInstructions, this.mAdditionalText, this.mActionStrip, this.mActionList, this.mSignInMethod);
    }

    SignInTemplate(androidx.car.app.model.signin.SignInTemplate.Builder builder) {
        this.mIsLoading = builder.mIsLoading;
        this.mHeaderAction = builder.mHeaderAction;
        this.mTitle = builder.mTitle;
        this.mInstructions = builder.mInstructions;
        this.mAdditionalText = builder.mAdditionalText;
        this.mActionStrip = builder.mActionStrip;
        this.mActionList = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActionList);
        this.mSignInMethod = builder.mSignInMethod;
    }

    private SignInTemplate() {
        this.mIsLoading = false;
        this.mHeaderAction = null;
        this.mTitle = null;
        this.mInstructions = null;
        this.mAdditionalText = null;
        this.mActionStrip = null;
        this.mActionList = java.util.Collections.emptyList();
        this.mSignInMethod = null;
    }

    @androidx.car.app.annotations.RequiresCarApi(2)
    public static final class Builder {
        java.util.List<androidx.car.app.model.Action> mActionList = new java.util.ArrayList();
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.CarText mAdditionalText;
        androidx.car.app.model.Action mHeaderAction;
        androidx.car.app.model.CarText mInstructions;
        boolean mIsLoading;
        final androidx.car.app.model.signin.SignInTemplate.SignInMethod mSignInMethod;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.model.signin.SignInTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.model.signin.SignInTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.model.signin.SignInTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_SIMPLE.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        public androidx.car.app.model.signin.SignInTemplate.Builder addAction(androidx.car.app.model.Action action) {
            java.util.Objects.requireNonNull(action);
            if (!((androidx.car.app.model.OnClickDelegate) java.util.Objects.requireNonNull(action.getOnClickDelegate())).isParkedOnly()) {
                throw new java.lang.IllegalArgumentException("The action must use a ParkedOnlyOnClickListener");
            }
            this.mActionList.add(action);
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_BODY.validateOrThrow(this.mActionList);
            return this;
        }

        public androidx.car.app.model.signin.SignInTemplate.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.model.signin.SignInTemplate.Builder setInstructions(java.lang.CharSequence charSequence) {
            this.mInstructions = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_WITH_COLORS.validateOrThrow(this.mInstructions);
            return this;
        }

        public androidx.car.app.model.signin.SignInTemplate.Builder setAdditionalText(java.lang.CharSequence charSequence) {
            this.mAdditionalText = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.CLICKABLE_TEXT_ONLY.validateOrThrow(this.mAdditionalText);
            return this;
        }

        public androidx.car.app.model.signin.SignInTemplate build() {
            return new androidx.car.app.model.signin.SignInTemplate(this);
        }

        public Builder(androidx.car.app.model.signin.SignInTemplate.SignInMethod signInMethod) {
            this.mSignInMethod = (androidx.car.app.model.signin.SignInTemplate.SignInMethod) java.util.Objects.requireNonNull(signInMethod);
        }
    }
}
