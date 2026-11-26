package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class PlaceListMapTemplate implements androidx.car.app.model.Template {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Place mAnchor;
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final androidx.car.app.model.ItemList mItemList;
    private final androidx.car.app.model.OnContentRefreshDelegate mOnContentRefreshDelegate;
    private final boolean mShowCurrentLocation;
    private final androidx.car.app.model.CarText mTitle;

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public androidx.car.app.model.Place getAnchor() {
        return this.mAnchor;
    }

    public androidx.car.app.model.Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public androidx.car.app.model.ItemList getItemList() {
        return this.mItemList;
    }

    @androidx.car.app.annotations.RequiresCarApi(5)
    public androidx.car.app.model.OnContentRefreshDelegate getOnContentRefreshDelegate() {
        return this.mOnContentRefreshDelegate;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public boolean isCurrentLocationEnabled() {
        return this.mShowCurrentLocation;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.lang.String toString() {
        return "PlaceListMapTemplate";
    }

    public int hashCode() {
        java.lang.Object[] objArr = new java.lang.Object[8];
        objArr[0] = java.lang.Boolean.valueOf(this.mShowCurrentLocation);
        objArr[1] = java.lang.Boolean.valueOf(this.mIsLoading);
        objArr[2] = this.mTitle;
        objArr[3] = this.mItemList;
        objArr[4] = this.mHeaderAction;
        objArr[5] = this.mActionStrip;
        objArr[6] = this.mAnchor;
        objArr[7] = java.lang.Boolean.valueOf(this.mOnContentRefreshDelegate == null);
        return java.util.Objects.hash(objArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.PlaceListMapTemplate)) {
            return false;
        }
        androidx.car.app.model.PlaceListMapTemplate placeListMapTemplate = (androidx.car.app.model.PlaceListMapTemplate) obj;
        if (this.mShowCurrentLocation == placeListMapTemplate.mShowCurrentLocation && this.mIsLoading == placeListMapTemplate.mIsLoading && java.util.Objects.equals(this.mTitle, placeListMapTemplate.mTitle) && java.util.Objects.equals(this.mItemList, placeListMapTemplate.mItemList) && java.util.Objects.equals(this.mHeaderAction, placeListMapTemplate.mHeaderAction) && java.util.Objects.equals(this.mActionStrip, placeListMapTemplate.mActionStrip) && java.util.Objects.equals(this.mAnchor, placeListMapTemplate.mAnchor)) {
            if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mOnContentRefreshDelegate == null), java.lang.Boolean.valueOf(placeListMapTemplate.mOnContentRefreshDelegate == null))) {
                return true;
            }
        }
        return false;
    }

    PlaceListMapTemplate(androidx.car.app.model.PlaceListMapTemplate.Builder builder) {
        this.mShowCurrentLocation = builder.mShowCurrentLocation;
        this.mIsLoading = builder.mIsLoading;
        this.mTitle = builder.mTitle;
        this.mItemList = builder.mItemList;
        this.mHeaderAction = builder.mHeaderAction;
        this.mActionStrip = builder.mActionStrip;
        this.mAnchor = builder.mAnchor;
        this.mOnContentRefreshDelegate = builder.mOnContentRefreshDelegate;
    }

    private PlaceListMapTemplate() {
        this.mShowCurrentLocation = false;
        this.mIsLoading = false;
        this.mTitle = null;
        this.mItemList = null;
        this.mHeaderAction = null;
        this.mActionStrip = null;
        this.mAnchor = null;
        this.mOnContentRefreshDelegate = null;
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.Place mAnchor;
        androidx.car.app.model.Action mHeaderAction;
        boolean mIsLoading;
        androidx.car.app.model.ItemList mItemList;

        @androidx.car.app.annotations.RequiresCarApi(5)
        androidx.car.app.model.OnContentRefreshDelegate mOnContentRefreshDelegate;
        boolean mShowCurrentLocation;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.model.PlaceListMapTemplate.Builder setCurrentLocationEnabled(boolean z) {
            this.mShowCurrentLocation = z;
            return this;
        }

        public androidx.car.app.model.PlaceListMapTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.model.PlaceListMapTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.model.PlaceListMapTemplate.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.model.PlaceListMapTemplate.Builder setTitle(androidx.car.app.model.CarText carText) {
            this.mTitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.model.PlaceListMapTemplate.Builder setItemList(androidx.car.app.model.ItemList itemList) {
            java.util.List<androidx.car.app.model.Item> items = ((androidx.car.app.model.ItemList) java.util.Objects.requireNonNull(itemList)).getItems();
            androidx.car.app.model.constraints.RowListConstraints.ROW_LIST_CONSTRAINTS_SIMPLE.validateOrThrow(itemList);
            androidx.car.app.model.ModelUtils.validateAllNonBrowsableRowsHaveDistance(items);
            androidx.car.app.model.ModelUtils.validateAllRowsHaveOnlySmallImages(items);
            androidx.car.app.model.ModelUtils.validateNoRowsHaveBothMarkersAndImages(items);
            this.mItemList = itemList;
            return this;
        }

        public androidx.car.app.model.PlaceListMapTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_NAVIGATION.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        public androidx.car.app.model.PlaceListMapTemplate.Builder setAnchor(androidx.car.app.model.Place place) {
            this.mAnchor = (androidx.car.app.model.Place) java.util.Objects.requireNonNull(place);
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(5)
        public androidx.car.app.model.PlaceListMapTemplate.Builder setOnContentRefreshListener(androidx.car.app.model.OnContentRefreshListener onContentRefreshListener) {
            this.mOnContentRefreshDelegate = androidx.car.app.model.OnContentRefreshDelegateImpl.create(onContentRefreshListener);
            return this;
        }

        public androidx.car.app.model.PlaceListMapTemplate build() {
            if (this.mIsLoading == (this.mItemList != null)) {
                throw new java.lang.IllegalArgumentException("Template is in a loading state but a list is set, or vice versa");
            }
            return new androidx.car.app.model.PlaceListMapTemplate(this);
        }
    }
}
