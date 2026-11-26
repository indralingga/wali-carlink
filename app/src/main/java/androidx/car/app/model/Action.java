package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class Action {

    @androidx.car.app.annotations.RequiresCarApi(5)
    public static final int FLAG_DEFAULT = 4;

    @androidx.car.app.annotations.RequiresCarApi(5)
    public static final int FLAG_IS_PERSISTENT = 2;

    @androidx.car.app.annotations.RequiresCarApi(4)
    public static final int FLAG_PRIMARY = 1;
    public static final int TYPE_CUSTOM = 1;
    public static final int TYPE_PAN = 65540;
    static final int TYPE_STANDARD = 65536;
    private final androidx.car.app.model.CarColor mBackgroundColor;
    private final int mFlags;
    private final androidx.car.app.model.CarIcon mIcon;
    private final boolean mIsEnabled;
    private final androidx.car.app.model.OnClickDelegate mOnClickDelegate;
    private final androidx.car.app.model.CarText mTitle;
    private final int mType;
    public static final int TYPE_APP_ICON = 65538;
    public static final androidx.car.app.model.Action APP_ICON = new androidx.car.app.model.Action(TYPE_APP_ICON);

    @androidx.car.app.annotations.RequiresCarApi(7)
    public static final int TYPE_COMPOSE_MESSAGE = 65541;

    @androidx.car.app.annotations.RequiresCarApi(7)
    public static final androidx.car.app.model.Action COMPOSE_MESSAGE = new androidx.car.app.model.Action(TYPE_COMPOSE_MESSAGE);
    public static final int TYPE_BACK = 65539;
    public static final androidx.car.app.model.Action BACK = new androidx.car.app.model.Action(TYPE_BACK);
    public static final androidx.car.app.model.Action PAN = new androidx.car.app.model.Action(65540);

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ActionFlag {
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ActionType {
    }

    static boolean isStandardActionType(int i) {
        return (i & 65536) != 0;
    }

    public static java.lang.String typeToString(int i) {
        if (i == 1) {
            return "CUSTOM";
        }
        switch (i) {
            case TYPE_APP_ICON /* 65538 */:
                return "APP_ICON";
            case TYPE_BACK /* 65539 */:
                return "BACK";
            case 65540:
                return "PAN";
            case TYPE_COMPOSE_MESSAGE /* 65541 */:
                return "COMPOSE_MESSAGE";
            default:
                return "<unknown>";
        }
    }

    public androidx.car.app.model.CarColor getBackgroundColor() {
        return this.mBackgroundColor;
    }

    @androidx.car.app.annotations.RequiresCarApi(4)
    public int getFlags() {
        return this.mFlags;
    }

    public androidx.car.app.model.CarIcon getIcon() {
        return this.mIcon;
    }

    public androidx.car.app.model.OnClickDelegate getOnClickDelegate() {
        return this.mOnClickDelegate;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public int getType() {
        return this.mType;
    }

    @androidx.car.app.annotations.RequiresCarApi(5)
    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public boolean isStandard() {
        return isStandardActionType(this.mType);
    }

    public java.lang.String toString() {
        return "[type: " + typeToString(this.mType) + ", icon: " + this.mIcon + ", bkg: " + this.mBackgroundColor + ", isEnabled: " + this.mIsEnabled + "]";
    }

    private Action(int i) {
        if (i == 1) {
            throw new java.lang.IllegalArgumentException("Standard action constructor used with non standard type");
        }
        this.mTitle = null;
        this.mIcon = null;
        this.mBackgroundColor = androidx.car.app.model.CarColor.DEFAULT;
        this.mOnClickDelegate = null;
        this.mType = i;
        this.mFlags = 0;
        this.mIsEnabled = true;
    }

    Action(androidx.car.app.model.Action.Builder builder) {
        this.mTitle = builder.mTitle;
        this.mIcon = builder.mIcon;
        this.mBackgroundColor = builder.mBackgroundColor;
        this.mOnClickDelegate = builder.mOnClickDelegate;
        this.mType = builder.mType;
        this.mFlags = builder.mFlags;
        this.mIsEnabled = builder.mIsEnabled;
    }

    private Action() {
        this.mTitle = null;
        this.mIcon = null;
        this.mBackgroundColor = androidx.car.app.model.CarColor.DEFAULT;
        this.mOnClickDelegate = null;
        this.mType = 1;
        this.mFlags = 0;
        this.mIsEnabled = true;
    }

    public int hashCode() {
        java.lang.Object[] objArr = new java.lang.Object[5];
        objArr[0] = this.mTitle;
        objArr[1] = java.lang.Integer.valueOf(this.mType);
        objArr[2] = java.lang.Boolean.valueOf(this.mOnClickDelegate == null);
        objArr[3] = java.lang.Boolean.valueOf(this.mIcon == null);
        objArr[4] = java.lang.Boolean.valueOf(this.mIsEnabled);
        return java.util.Objects.hash(objArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.Action)) {
            return false;
        }
        androidx.car.app.model.Action action = (androidx.car.app.model.Action) obj;
        if (java.util.Objects.equals(this.mTitle, action.mTitle) && this.mType == action.mType && java.util.Objects.equals(this.mIcon, action.mIcon)) {
            if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mOnClickDelegate == null), java.lang.Boolean.valueOf(action.mOnClickDelegate == null)) && java.util.Objects.equals(java.lang.Integer.valueOf(this.mFlags), java.lang.Integer.valueOf(action.mFlags)) && this.mIsEnabled == action.mIsEnabled) {
                return true;
            }
        }
        return false;
    }

    public static final class Builder {
        androidx.car.app.model.CarColor mBackgroundColor;
        int mFlags;
        androidx.car.app.model.CarIcon mIcon;
        boolean mIsEnabled;
        androidx.car.app.model.OnClickDelegate mOnClickDelegate;
        androidx.car.app.model.CarText mTitle;
        int mType;

        @androidx.car.app.annotations.RequiresCarApi(5)
        public androidx.car.app.model.Action.Builder setEnabled(boolean z) {
            this.mIsEnabled = z;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(4)
        public androidx.car.app.model.Action.Builder setFlags(int i) {
            this.mFlags = i | this.mFlags;
            return this;
        }

        public androidx.car.app.model.Action.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.model.Action.Builder setTitle(androidx.car.app.model.CarText carText) {
            this.mTitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            return this;
        }

        public androidx.car.app.model.Action.Builder setIcon(androidx.car.app.model.CarIcon carIcon) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mIcon = carIcon;
            return this;
        }

        public androidx.car.app.model.Action.Builder setOnClickListener(androidx.car.app.model.OnClickListener onClickListener) {
            this.mOnClickDelegate = androidx.car.app.model.OnClickDelegateImpl.create(onClickListener);
            return this;
        }

        public androidx.car.app.model.Action.Builder setBackgroundColor(androidx.car.app.model.CarColor carColor) {
            androidx.car.app.model.constraints.CarColorConstraints.UNCONSTRAINED.validateOrThrow((androidx.car.app.model.CarColor) java.util.Objects.requireNonNull(carColor));
            this.mBackgroundColor = carColor;
            return this;
        }

        public androidx.car.app.model.Action build() {
            androidx.car.app.model.CarText carText;
            androidx.car.app.model.CarText carText2;
            if (!androidx.car.app.model.Action.isStandardActionType(this.mType) && this.mIcon == null && ((carText2 = this.mTitle) == null || android.text.TextUtils.isEmpty(carText2.toString()))) {
                throw new java.lang.IllegalStateException("An action must have either an icon or a title");
            }
            int i = this.mType;
            if (i == 65538 || i == 65539) {
                if (this.mOnClickDelegate != null) {
                    throw new java.lang.IllegalStateException(java.lang.String.format("An on-click listener can't be set on an action of type %s", java.lang.Integer.valueOf(this.mType)));
                }
                if (this.mIcon != null || ((carText = this.mTitle) != null && !android.text.TextUtils.isEmpty(carText.toString()))) {
                    throw new java.lang.IllegalStateException("An icon or title can't be set on the standard back or app-icon action");
                }
            }
            int i2 = this.mType;
            if (i2 == 65540 && this.mOnClickDelegate != null) {
                throw new java.lang.IllegalStateException("An on-click listener can't be set on the pan mode action");
            }
            if (i2 == 65541) {
                if (this.mOnClickDelegate != null) {
                    throw new java.lang.IllegalStateException("An on-click listener can't be set on the compose action");
                }
                androidx.car.app.model.CarText carText3 = this.mTitle;
                if (carText3 != null && !android.text.TextUtils.isEmpty(carText3.toString())) {
                    throw new java.lang.IllegalStateException("A title can't be set on the standard compose action");
                }
            }
            return new androidx.car.app.model.Action(this);
        }

        public Builder() {
            this.mIsEnabled = true;
            this.mBackgroundColor = androidx.car.app.model.CarColor.DEFAULT;
            this.mType = 1;
            this.mFlags = 0;
        }

        @androidx.car.app.annotations.RequiresCarApi(2)
        public Builder(androidx.car.app.model.Action action) {
            this.mIsEnabled = true;
            this.mBackgroundColor = androidx.car.app.model.CarColor.DEFAULT;
            this.mType = 1;
            this.mFlags = 0;
            java.util.Objects.requireNonNull(action);
            this.mType = action.getType();
            this.mIcon = action.getIcon();
            this.mTitle = action.getTitle();
            this.mOnClickDelegate = action.getOnClickDelegate();
            androidx.car.app.model.CarColor backgroundColor = action.getBackgroundColor();
            this.mBackgroundColor = backgroundColor == null ? androidx.car.app.model.CarColor.DEFAULT : backgroundColor;
            this.mFlags = action.getFlags();
            this.mIsEnabled = action.isEnabled();
        }
    }
}
