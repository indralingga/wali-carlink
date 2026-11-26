package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class GridItem implements androidx.car.app.model.Item {
    public static final int IMAGE_TYPE_ICON = 1;
    public static final int IMAGE_TYPE_LARGE = 2;
    private final androidx.car.app.model.Badge mBadge;
    private final androidx.car.app.model.CarIcon mImage;
    private final int mImageType;
    private final boolean mIsLoading;
    private final androidx.car.app.model.OnClickDelegate mOnClickDelegate;
    private final androidx.car.app.model.CarText mText;
    private final androidx.car.app.model.CarText mTitle;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface GridItemImageType {
    }

    @androidx.car.app.annotations.RequiresCarApi(7)
    public androidx.car.app.model.Badge getBadge() {
        return this.mBadge;
    }

    public androidx.car.app.model.CarIcon getImage() {
        return this.mImage;
    }

    public int getImageType() {
        return this.mImageType;
    }

    public androidx.car.app.model.OnClickDelegate getOnClickDelegate() {
        return this.mOnClickDelegate;
    }

    public androidx.car.app.model.CarText getText() {
        return this.mText;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.lang.String toString() {
        return "[title: " + androidx.car.app.model.CarText.toShortString(this.mTitle) + ", text: " + androidx.car.app.model.CarText.toShortString(this.mText) + ", image: " + this.mImage + ", isLoading: " + this.mIsLoading + ", badge: " + this.mBadge + "]";
    }

    public int hashCode() {
        java.lang.Object[] objArr = new java.lang.Object[6];
        objArr[0] = java.lang.Boolean.valueOf(this.mIsLoading);
        objArr[1] = this.mTitle;
        objArr[2] = this.mImage;
        objArr[3] = java.lang.Integer.valueOf(this.mImageType);
        objArr[4] = java.lang.Boolean.valueOf(this.mOnClickDelegate == null);
        objArr[5] = this.mBadge;
        return java.util.Objects.hash(objArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.GridItem)) {
            return false;
        }
        androidx.car.app.model.GridItem gridItem = (androidx.car.app.model.GridItem) obj;
        if (this.mIsLoading == gridItem.mIsLoading && java.util.Objects.equals(this.mTitle, gridItem.mTitle) && java.util.Objects.equals(this.mText, gridItem.mText) && java.util.Objects.equals(this.mImage, gridItem.mImage)) {
            if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mOnClickDelegate == null), java.lang.Boolean.valueOf(gridItem.mOnClickDelegate == null)) && java.util.Objects.equals(this.mBadge, gridItem.mBadge) && this.mImageType == gridItem.mImageType) {
                return true;
            }
        }
        return false;
    }

    GridItem(androidx.car.app.model.GridItem.Builder builder) {
        this.mIsLoading = builder.mIsLoading;
        this.mTitle = builder.mTitle;
        this.mText = builder.mText;
        this.mImage = builder.mImage;
        this.mImageType = builder.mImageType;
        this.mOnClickDelegate = builder.mOnClickDelegate;
        this.mBadge = builder.mBadge;
    }

    private GridItem() {
        this.mIsLoading = false;
        this.mTitle = null;
        this.mText = null;
        this.mImage = null;
        this.mImageType = 2;
        this.mOnClickDelegate = null;
        this.mBadge = null;
    }

    public static final class Builder {
        androidx.car.app.model.Badge mBadge;
        androidx.car.app.model.CarIcon mImage;
        int mImageType = 2;
        boolean mIsLoading;
        androidx.car.app.model.OnClickDelegate mOnClickDelegate;
        androidx.car.app.model.CarText mText;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.model.GridItem.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.model.GridItem.Builder setTitle(java.lang.CharSequence charSequence) {
            androidx.car.app.model.CarText carTextCreate = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            if (carTextCreate.isEmpty()) {
                throw new java.lang.IllegalArgumentException("The title cannot be null or empty");
            }
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(carTextCreate);
            this.mTitle = carTextCreate;
            return this;
        }

        public androidx.car.app.model.GridItem.Builder setTitle(androidx.car.app.model.CarText carText) {
            if (androidx.car.app.model.CarText.isNullOrEmpty(carText)) {
                throw new java.lang.IllegalArgumentException("The title cannot be null or empty");
            }
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(carText);
            this.mTitle = carText;
            return this;
        }

        public androidx.car.app.model.GridItem.Builder setText(java.lang.CharSequence charSequence) {
            this.mText = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_WITH_COLORS.validateOrThrow(this.mText);
            return this;
        }

        public androidx.car.app.model.GridItem.Builder setText(androidx.car.app.model.CarText carText) {
            this.mText = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_WITH_COLORS.validateOrThrow(this.mText);
            return this;
        }

        public androidx.car.app.model.GridItem.Builder setImage(androidx.car.app.model.CarIcon carIcon) {
            return setImage((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon), 2);
        }

        @androidx.car.app.annotations.RequiresCarApi(7)
        public androidx.car.app.model.GridItem.Builder setImage(androidx.car.app.model.CarIcon carIcon, androidx.car.app.model.Badge badge) {
            java.util.Objects.requireNonNull(badge);
            this.mBadge = badge;
            return setImage((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
        }

        @androidx.car.app.annotations.RequiresCarApi(7)
        public androidx.car.app.model.GridItem.Builder setImage(androidx.car.app.model.CarIcon carIcon, int i, androidx.car.app.model.Badge badge) {
            java.util.Objects.requireNonNull(badge);
            this.mBadge = badge;
            return setImage((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon), i);
        }

        public androidx.car.app.model.GridItem.Builder setImage(androidx.car.app.model.CarIcon carIcon, int i) {
            androidx.car.app.model.constraints.CarIconConstraints.UNCONSTRAINED.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mImage = carIcon;
            this.mImageType = i;
            return this;
        }

        public androidx.car.app.model.GridItem.Builder setOnClickListener(androidx.car.app.model.OnClickListener onClickListener) {
            this.mOnClickDelegate = androidx.car.app.model.OnClickDelegateImpl.create(onClickListener);
            return this;
        }

        public androidx.car.app.model.GridItem build() {
            if (this.mTitle == null) {
                throw new java.lang.IllegalStateException("A title must be set on the grid item");
            }
            boolean z = this.mIsLoading;
            androidx.car.app.model.CarIcon carIcon = this.mImage;
            if (z == (carIcon != null)) {
                throw new java.lang.IllegalStateException("When a grid item is loading, the image must not be set and vice versa");
            }
            if (z && this.mOnClickDelegate != null) {
                throw new java.lang.IllegalStateException("The click listener must not be set on the grid item when it is loading");
            }
            if (carIcon == null && this.mBadge != null) {
                throw new java.lang.IllegalStateException("A badge can only be set when a grid item image is also provided");
            }
            return new androidx.car.app.model.GridItem(this);
        }
    }
}
