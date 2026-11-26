package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class PlaceListNavigationTemplate implements androidx.car.app.model.Template {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Header mHeader;

    @java.lang.Deprecated
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final androidx.car.app.model.ItemList mItemList;
    private final androidx.car.app.model.ActionStrip mMapActionStrip;
    private final androidx.car.app.model.OnContentRefreshDelegate mOnContentRefreshDelegate;
    private final androidx.car.app.navigation.model.PanModeDelegate mPanModeDelegate;

    @java.lang.Deprecated
    private final androidx.car.app.model.CarText mTitle;

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    @androidx.car.app.annotations.RequiresCarApi(5)
    public androidx.car.app.model.Header getHeader() {
        return this.mHeader;
    }

    @java.lang.Deprecated
    public androidx.car.app.model.Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public androidx.car.app.model.ItemList getItemList() {
        return this.mItemList;
    }

    @androidx.car.app.annotations.RequiresCarApi(4)
    public androidx.car.app.model.ActionStrip getMapActionStrip() {
        return this.mMapActionStrip;
    }

    public androidx.car.app.model.OnContentRefreshDelegate getOnContentRefreshDelegate() {
        return this.mOnContentRefreshDelegate;
    }

    @androidx.car.app.annotations.RequiresCarApi(4)
    public androidx.car.app.navigation.model.PanModeDelegate getPanModeDelegate() {
        return this.mPanModeDelegate;
    }

    @java.lang.Deprecated
    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.lang.String toString() {
        return "PlaceListNavigationTemplate";
    }

    public int hashCode() {
        java.lang.Object[] objArr = new java.lang.Object[9];
        objArr[0] = this.mTitle;
        objArr[1] = java.lang.Boolean.valueOf(this.mIsLoading);
        objArr[2] = this.mItemList;
        objArr[3] = this.mHeaderAction;
        objArr[4] = this.mActionStrip;
        objArr[5] = this.mMapActionStrip;
        objArr[6] = java.lang.Boolean.valueOf(this.mPanModeDelegate == null);
        objArr[7] = java.lang.Boolean.valueOf(this.mOnContentRefreshDelegate == null);
        objArr[8] = this.mHeader;
        return java.util.Objects.hash(objArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.PlaceListNavigationTemplate)) {
            return false;
        }
        androidx.car.app.navigation.model.PlaceListNavigationTemplate placeListNavigationTemplate = (androidx.car.app.navigation.model.PlaceListNavigationTemplate) obj;
        if (this.mIsLoading == placeListNavigationTemplate.mIsLoading && java.util.Objects.equals(this.mTitle, placeListNavigationTemplate.mTitle) && java.util.Objects.equals(this.mItemList, placeListNavigationTemplate.mItemList) && java.util.Objects.equals(this.mHeaderAction, placeListNavigationTemplate.mHeaderAction) && java.util.Objects.equals(this.mActionStrip, placeListNavigationTemplate.mActionStrip) && java.util.Objects.equals(this.mMapActionStrip, placeListNavigationTemplate.mMapActionStrip)) {
            if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mPanModeDelegate == null), java.lang.Boolean.valueOf(placeListNavigationTemplate.mPanModeDelegate == null))) {
                if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mOnContentRefreshDelegate == null), java.lang.Boolean.valueOf(placeListNavigationTemplate.mOnContentRefreshDelegate == null)) && java.util.Objects.equals(this.mHeader, placeListNavigationTemplate.mHeader)) {
                    return true;
                }
            }
        }
        return false;
    }

    PlaceListNavigationTemplate(androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder builder) {
        this.mTitle = builder.mTitle;
        this.mIsLoading = builder.mIsLoading;
        this.mItemList = builder.mItemList;
        this.mHeader = builder.mHeader;
        this.mHeaderAction = builder.mHeaderAction;
        this.mActionStrip = builder.mActionStrip;
        this.mMapActionStrip = builder.mMapActionStrip;
        this.mPanModeDelegate = builder.mPanModeDelegate;
        this.mOnContentRefreshDelegate = builder.mOnContentRefreshDelegate;
    }

    private PlaceListNavigationTemplate() {
        this.mTitle = null;
        this.mIsLoading = false;
        this.mItemList = null;
        this.mHeader = null;
        this.mHeaderAction = null;
        this.mActionStrip = null;
        this.mMapActionStrip = null;
        this.mPanModeDelegate = null;
        this.mOnContentRefreshDelegate = null;
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.Header mHeader;
        androidx.car.app.model.Action mHeaderAction;
        boolean mIsLoading;
        androidx.car.app.model.ItemList mItemList;
        androidx.car.app.model.ActionStrip mMapActionStrip;
        androidx.car.app.model.OnContentRefreshDelegate mOnContentRefreshDelegate;
        androidx.car.app.navigation.model.PanModeDelegate mPanModeDelegate;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        @java.lang.Deprecated
        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        @java.lang.Deprecated
        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setTitle(androidx.car.app.model.CarText carText) {
            this.mTitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        @java.lang.Deprecated
        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setItemList(androidx.car.app.model.ItemList itemList) {
            java.util.List<androidx.car.app.model.Item> items = ((androidx.car.app.model.ItemList) java.util.Objects.requireNonNull(itemList)).getItems();
            androidx.car.app.model.constraints.RowListConstraints.ROW_LIST_CONSTRAINTS_SIMPLE.validateOrThrow(itemList);
            androidx.car.app.model.ModelUtils.validateAllNonBrowsableRowsHaveDistance(items);
            androidx.car.app.model.ModelUtils.validateAllRowsHaveOnlySmallImages(items);
            androidx.car.app.model.ModelUtils.validateNoRowsHaveBothMarkersAndImages(items);
            this.mItemList = itemList;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(5)
        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setHeader(androidx.car.app.model.Header header) {
            this.mHeader = (androidx.car.app.model.Header) java.util.Objects.requireNonNull(header);
            return this;
        }

        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_NAVIGATION.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(4)
        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setMapActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_MAP.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mMapActionStrip = actionStrip;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(4)
        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setPanModeListener(androidx.car.app.navigation.model.PanModeListener panModeListener) {
            java.util.Objects.requireNonNull(panModeListener);
            this.mPanModeDelegate = androidx.car.app.navigation.model.PanModeDelegateImpl.create(panModeListener);
            return this;
        }

        public androidx.car.app.navigation.model.PlaceListNavigationTemplate.Builder setOnContentRefreshListener(androidx.car.app.model.OnContentRefreshListener onContentRefreshListener) {
            this.mOnContentRefreshDelegate = androidx.car.app.model.OnContentRefreshDelegateImpl.create(onContentRefreshListener);
            return this;
        }

        public androidx.car.app.navigation.model.PlaceListNavigationTemplate build() {
            if (this.mIsLoading == (this.mItemList != null)) {
                throw new java.lang.IllegalArgumentException("Template is in a loading state but a list is set, or vice versa");
            }
            return new androidx.car.app.navigation.model.PlaceListNavigationTemplate(this);
        }
    }
}
