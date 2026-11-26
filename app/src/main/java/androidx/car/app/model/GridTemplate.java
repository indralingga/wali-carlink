package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class GridTemplate implements androidx.car.app.model.Template {

    @androidx.car.app.annotations.RequiresCarApi(7)
    public static final int ITEM_IMAGE_SHAPE_CIRCLE = 2;

    @androidx.car.app.annotations.RequiresCarApi(7)
    public static final int ITEM_IMAGE_SHAPE_UNSET = 1;

    @androidx.car.app.annotations.RequiresCarApi(7)
    public static final int ITEM_SIZE_LARGE = 4;

    @androidx.car.app.annotations.RequiresCarApi(7)
    public static final int ITEM_SIZE_MEDIUM = 2;

    @androidx.car.app.annotations.RequiresCarApi(7)
    public static final int ITEM_SIZE_SMALL = 1;
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final int mItemImageShape;
    private final int mItemSize;
    private final androidx.car.app.model.ItemList mSingleList;
    private final androidx.car.app.model.CarText mTitle;

    @androidx.car.app.annotations.RequiresCarApi(7)
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ItemImageShape {
    }

    @androidx.car.app.annotations.RequiresCarApi(7)
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ItemSize {
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    @androidx.car.app.annotations.RequiresCarApi(7)
    public java.util.List<androidx.car.app.model.Action> getActions() {
        return this.mActions;
    }

    public androidx.car.app.model.Action getHeaderAction() {
        return this.mHeaderAction;
    }

    @androidx.car.app.annotations.RequiresCarApi(7)
    public int getItemImageShape() {
        return this.mItemImageShape;
    }

    @androidx.car.app.annotations.RequiresCarApi(7)
    public int getItemSize() {
        return this.mItemSize;
    }

    public androidx.car.app.model.ItemList getSingleList() {
        return this.mSingleList;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.lang.String toString() {
        return "GridTemplate";
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Boolean.valueOf(this.mIsLoading), this.mTitle, this.mHeaderAction, this.mSingleList, this.mActionStrip, java.lang.Integer.valueOf(this.mItemSize), java.lang.Integer.valueOf(this.mItemImageShape));
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.GridTemplate)) {
            return false;
        }
        androidx.car.app.model.GridTemplate gridTemplate = (androidx.car.app.model.GridTemplate) obj;
        return this.mIsLoading == gridTemplate.mIsLoading && java.util.Objects.equals(this.mTitle, gridTemplate.mTitle) && java.util.Objects.equals(this.mHeaderAction, gridTemplate.mHeaderAction) && java.util.Objects.equals(this.mSingleList, gridTemplate.mSingleList) && java.util.Objects.equals(this.mActionStrip, gridTemplate.mActionStrip) && java.util.Objects.equals(this.mActions, gridTemplate.mActions) && this.mItemSize == gridTemplate.mItemSize && this.mItemImageShape == gridTemplate.mItemImageShape;
    }

    GridTemplate(androidx.car.app.model.GridTemplate.Builder builder) {
        this.mIsLoading = builder.mIsLoading;
        this.mTitle = builder.mTitle;
        this.mHeaderAction = builder.mHeaderAction;
        this.mSingleList = builder.mSingleList;
        this.mActionStrip = builder.mActionStrip;
        this.mActions = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActions);
        this.mItemSize = builder.mItemSize;
        this.mItemImageShape = builder.mItemImageShape;
    }

    private GridTemplate() {
        this.mIsLoading = false;
        this.mTitle = null;
        this.mHeaderAction = null;
        this.mSingleList = null;
        this.mActionStrip = null;
        this.mActions = java.util.Collections.emptyList();
        this.mItemSize = 1;
        this.mItemImageShape = 1;
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.Action mHeaderAction;
        boolean mIsLoading;
        androidx.car.app.model.ItemList mSingleList;
        androidx.car.app.model.CarText mTitle;
        final java.util.List<androidx.car.app.model.Action> mActions = new java.util.ArrayList();
        int mItemSize = 1;
        int mItemImageShape = 1;

        @androidx.car.app.annotations.RequiresCarApi(7)
        public androidx.car.app.model.GridTemplate.Builder setItemImageShape(int i) {
            this.mItemImageShape = i;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(7)
        public androidx.car.app.model.GridTemplate.Builder setItemSize(int i) {
            this.mItemSize = i;
            return this;
        }

        public androidx.car.app.model.GridTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.model.GridTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList(action));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.model.GridTemplate.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.model.GridTemplate.Builder setSingleList(androidx.car.app.model.ItemList itemList) {
            this.mSingleList = (androidx.car.app.model.ItemList) java.util.Objects.requireNonNull(itemList);
            return this;
        }

        public androidx.car.app.model.GridTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_SIMPLE.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(7)
        public androidx.car.app.model.GridTemplate.Builder addAction(androidx.car.app.model.Action action) {
            java.util.ArrayList arrayList = new java.util.ArrayList(this.mActions);
            arrayList.add((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action));
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_FAB.validateOrThrow(arrayList);
            this.mActions.add(action);
            return this;
        }

        public androidx.car.app.model.GridTemplate build() {
            androidx.car.app.model.ItemList itemList = this.mSingleList;
            if (this.mIsLoading == (itemList != null)) {
                throw new java.lang.IllegalStateException("Template is in a loading state but lists are added, or vice versa");
            }
            if (itemList != null) {
                java.util.Iterator<androidx.car.app.model.Item> it = itemList.getItems().iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof androidx.car.app.model.GridItem)) {
                        throw new java.lang.IllegalArgumentException("All the items in grid template's item list must be grid items");
                    }
                }
            }
            return new androidx.car.app.model.GridTemplate(this);
        }
    }
}
