package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class Row implements androidx.car.app.model.Item {
    public static final int IMAGE_TYPE_ICON = 4;
    public static final int IMAGE_TYPE_LARGE = 2;
    public static final int IMAGE_TYPE_SMALL = 1;
    public static final int NO_DECORATION = -1;
    private static final java.lang.String YOUR_BOAT = "🚣";
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.model.CarIcon mImage;
    private final boolean mIsBrowsable;
    private final boolean mIsEnabled;
    private final androidx.car.app.model.Metadata mMetadata;
    private final int mNumericDecoration;
    private final androidx.car.app.model.OnClickDelegate mOnClickDelegate;
    private final int mRowImageType;
    private final java.util.List<androidx.car.app.model.CarText> mTexts;
    private final androidx.car.app.model.CarText mTitle;
    private final androidx.car.app.model.Toggle mToggle;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface RowImageType {
    }

    @androidx.car.app.annotations.RequiresCarApi(6)
    public java.util.List<androidx.car.app.model.Action> getActions() {
        return this.mActions;
    }

    public androidx.car.app.model.CarIcon getImage() {
        return this.mImage;
    }

    public androidx.car.app.model.Metadata getMetadata() {
        return this.mMetadata;
    }

    @androidx.car.app.annotations.RequiresCarApi(6)
    public int getNumericDecoration() {
        return this.mNumericDecoration;
    }

    public androidx.car.app.model.OnClickDelegate getOnClickDelegate() {
        return this.mOnClickDelegate;
    }

    public int getRowImageType() {
        return this.mRowImageType;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public androidx.car.app.model.Toggle getToggle() {
        return this.mToggle;
    }

    public boolean isBrowsable() {
        return this.mIsBrowsable;
    }

    @androidx.car.app.annotations.RequiresCarApi(5)
    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public androidx.car.app.model.Row row() {
        return this;
    }

    public java.lang.CharSequence yourBoat() {
        return YOUR_BOAT;
    }

    public java.util.List<androidx.car.app.model.CarText> getTexts() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mTexts);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sbAppend = new java.lang.StringBuilder("[title: ").append(androidx.car.app.model.CarText.toShortString(this.mTitle)).append(", text count: ");
        java.util.List<androidx.car.app.model.CarText> list = this.mTexts;
        return sbAppend.append(list != null ? list.size() : 0).append(", image: ").append(this.mImage).append(", isBrowsable: ").append(this.mIsBrowsable).append(", isEnabled: ").append(this.mIsEnabled).append("]").toString();
    }

    public int hashCode() {
        java.lang.Object[] objArr = new java.lang.Object[9];
        objArr[0] = this.mTitle;
        objArr[1] = this.mTexts;
        objArr[2] = this.mImage;
        objArr[3] = this.mToggle;
        objArr[4] = java.lang.Boolean.valueOf(this.mOnClickDelegate == null);
        objArr[5] = this.mMetadata;
        objArr[6] = java.lang.Boolean.valueOf(this.mIsBrowsable);
        objArr[7] = java.lang.Integer.valueOf(this.mRowImageType);
        objArr[8] = java.lang.Boolean.valueOf(this.mIsEnabled);
        return java.util.Objects.hash(objArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.Row)) {
            return false;
        }
        androidx.car.app.model.Row row = (androidx.car.app.model.Row) obj;
        if (java.util.Objects.equals(this.mTitle, row.mTitle) && java.util.Objects.equals(this.mTexts, row.mTexts) && java.util.Objects.equals(this.mImage, row.mImage) && java.util.Objects.equals(this.mToggle, row.mToggle)) {
            if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mOnClickDelegate == null), java.lang.Boolean.valueOf(row.mOnClickDelegate == null)) && java.util.Objects.equals(this.mMetadata, row.mMetadata) && this.mIsBrowsable == row.mIsBrowsable && this.mRowImageType == row.mRowImageType && this.mIsEnabled == row.isEnabled()) {
                return true;
            }
        }
        return false;
    }

    Row(androidx.car.app.model.Row.Builder builder) {
        this.mTitle = builder.mTitle;
        this.mTexts = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mTexts);
        this.mImage = builder.mImage;
        this.mActions = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActions);
        this.mNumericDecoration = builder.mDecoration;
        this.mToggle = builder.mToggle;
        this.mOnClickDelegate = builder.mOnClickDelegate;
        this.mMetadata = builder.mMetadata;
        this.mIsBrowsable = builder.mIsBrowsable;
        this.mRowImageType = builder.mRowImageType;
        this.mIsEnabled = builder.mIsEnabled;
    }

    private Row() {
        this.mTitle = null;
        this.mTexts = java.util.Collections.emptyList();
        this.mImage = null;
        this.mActions = java.util.Collections.emptyList();
        this.mNumericDecoration = -1;
        this.mToggle = null;
        this.mOnClickDelegate = null;
        this.mMetadata = androidx.car.app.model.Metadata.EMPTY_METADATA;
        this.mIsBrowsable = false;
        this.mRowImageType = 1;
        this.mIsEnabled = true;
    }

    public static final class Builder {
        androidx.car.app.model.CarIcon mImage;
        boolean mIsBrowsable;
        androidx.car.app.model.OnClickDelegate mOnClickDelegate;
        androidx.car.app.model.CarText mTitle;
        androidx.car.app.model.Toggle mToggle;
        boolean mIsEnabled = true;
        final java.util.List<androidx.car.app.model.CarText> mTexts = new java.util.ArrayList();
        final java.util.List<androidx.car.app.model.Action> mActions = new java.util.ArrayList();
        int mDecoration = -1;
        androidx.car.app.model.Metadata mMetadata = androidx.car.app.model.Metadata.EMPTY_METADATA;
        int mRowImageType = 1;

        public androidx.car.app.model.Row.Builder setBrowsable(boolean z) {
            this.mIsBrowsable = z;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(5)
        public androidx.car.app.model.Row.Builder setEnabled(boolean z) {
            this.mIsEnabled = z;
            return this;
        }

        public androidx.car.app.model.Row.Builder setMetadata(androidx.car.app.model.Metadata metadata) {
            this.mMetadata = metadata;
            return this;
        }

        public androidx.car.app.model.Row.Builder setTitle(java.lang.CharSequence charSequence) {
            androidx.car.app.model.CarText carTextCreate = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            if (carTextCreate.isEmpty()) {
                throw new java.lang.IllegalArgumentException("The title cannot be null or empty");
            }
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_AND_ICON.validateOrThrow(carTextCreate);
            this.mTitle = carTextCreate;
            return this;
        }

        public androidx.car.app.model.Row.Builder setTitle(androidx.car.app.model.CarText carText) {
            if (((androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText)).isEmpty()) {
                throw new java.lang.IllegalArgumentException("The title cannot be null or empty");
            }
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_AND_ICON.validateOrThrow(carText);
            this.mTitle = carText;
            return this;
        }

        public androidx.car.app.model.Row.Builder addText(java.lang.CharSequence charSequence) {
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_WITH_COLORS_AND_ICON.validateOrThrow(androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence)));
            this.mTexts.add(androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence)));
            return this;
        }

        public androidx.car.app.model.Row.Builder addText(androidx.car.app.model.CarText carText) {
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_WITH_COLORS_AND_ICON.validateOrThrow((androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText));
            this.mTexts.add(carText);
            return this;
        }

        public androidx.car.app.model.Row.Builder setImage(androidx.car.app.model.CarIcon carIcon) {
            return setImage((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon), 1);
        }

        public androidx.car.app.model.Row.Builder setImage(androidx.car.app.model.CarIcon carIcon, int i) {
            androidx.car.app.model.constraints.CarIconConstraints.UNCONSTRAINED.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mImage = carIcon;
            this.mRowImageType = i;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(6)
        public androidx.car.app.model.Row.Builder addAction(androidx.car.app.model.Action action) {
            java.util.ArrayList arrayList = new java.util.ArrayList(this.mActions);
            arrayList.add((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action));
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_ROW.validateOrThrow(arrayList);
            this.mActions.add(action);
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(6)
        public androidx.car.app.model.Row.Builder setNumericDecoration(int i) {
            if (i < 0 && i != -1) {
                throw new java.lang.IllegalArgumentException(java.lang.String.format("Decoration should be positive, zero, or equal to NO_DECORATION. Instead, was %d", java.lang.Integer.valueOf(i)));
            }
            this.mDecoration = i;
            return this;
        }

        public androidx.car.app.model.Row.Builder setToggle(androidx.car.app.model.Toggle toggle) {
            this.mToggle = (androidx.car.app.model.Toggle) java.util.Objects.requireNonNull(toggle);
            return this;
        }

        public androidx.car.app.model.Row.Builder setOnClickListener(androidx.car.app.model.OnClickListener onClickListener) {
            this.mOnClickDelegate = androidx.car.app.model.OnClickDelegateImpl.create(onClickListener);
            return this;
        }

        public androidx.car.app.model.Row build() {
            if (this.mTitle == null) {
                throw new java.lang.IllegalStateException("A title must be set on the row");
            }
            if (this.mIsBrowsable) {
                if (this.mToggle != null) {
                    throw new java.lang.IllegalStateException("A browsable row must not have a toggle set");
                }
                if (this.mOnClickDelegate == null) {
                    throw new java.lang.IllegalStateException("A browsable row must have its onClickListener set");
                }
                if (!this.mActions.isEmpty()) {
                    throw new java.lang.IllegalStateException("A browsable row must not have a secondary action set");
                }
            }
            if (this.mToggle != null) {
                if (this.mOnClickDelegate != null) {
                    throw new java.lang.IllegalStateException("If a row contains a toggle, it must not have an onClickListener set");
                }
                if (this.mDecoration != -1) {
                    throw new java.lang.IllegalStateException("If a row contains a toggle, it must not have a numeric decoration set");
                }
                if (!this.mActions.isEmpty()) {
                    throw new java.lang.IllegalStateException("If a row contains a toggle, it must not have a secondary action set");
                }
            }
            return new androidx.car.app.model.Row(this);
        }
    }
}
