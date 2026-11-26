package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class RoutePreviewNavigationTemplate implements androidx.car.app.model.Template {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Header mHeader;

    @java.lang.Deprecated
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final androidx.car.app.model.ItemList mItemList;
    private final androidx.car.app.model.ActionStrip mMapActionStrip;
    private final androidx.car.app.model.Action mNavigateAction;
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

    public androidx.car.app.model.Action getNavigateAction() {
        return this.mNavigateAction;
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
        return "RoutePreviewNavigationTemplate";
    }

    public int hashCode() {
        java.lang.Object[] objArr = new java.lang.Object[9];
        objArr[0] = this.mTitle;
        objArr[1] = java.lang.Boolean.valueOf(this.mIsLoading);
        objArr[2] = this.mNavigateAction;
        objArr[3] = this.mItemList;
        objArr[4] = this.mHeaderAction;
        objArr[5] = this.mActionStrip;
        objArr[6] = this.mMapActionStrip;
        objArr[7] = java.lang.Boolean.valueOf(this.mPanModeDelegate == null);
        objArr[8] = this.mHeader;
        return java.util.Objects.hash(objArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.RoutePreviewNavigationTemplate)) {
            return false;
        }
        androidx.car.app.navigation.model.RoutePreviewNavigationTemplate routePreviewNavigationTemplate = (androidx.car.app.navigation.model.RoutePreviewNavigationTemplate) obj;
        if (this.mIsLoading == routePreviewNavigationTemplate.mIsLoading && java.util.Objects.equals(this.mTitle, routePreviewNavigationTemplate.mTitle) && java.util.Objects.equals(this.mNavigateAction, routePreviewNavigationTemplate.mNavigateAction) && java.util.Objects.equals(this.mItemList, routePreviewNavigationTemplate.mItemList) && java.util.Objects.equals(this.mHeaderAction, routePreviewNavigationTemplate.mHeaderAction) && java.util.Objects.equals(this.mActionStrip, routePreviewNavigationTemplate.mActionStrip) && java.util.Objects.equals(this.mMapActionStrip, routePreviewNavigationTemplate.mMapActionStrip)) {
            if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mPanModeDelegate == null), java.lang.Boolean.valueOf(routePreviewNavigationTemplate.mPanModeDelegate == null)) && java.util.Objects.equals(this.mHeader, routePreviewNavigationTemplate.mHeader)) {
                return true;
            }
        }
        return false;
    }

    RoutePreviewNavigationTemplate(androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder builder) {
        this.mTitle = builder.mTitle;
        this.mIsLoading = builder.mIsLoading;
        this.mNavigateAction = builder.mNavigateAction;
        this.mItemList = builder.mItemList;
        this.mHeader = builder.mHeader;
        this.mHeaderAction = builder.mHeaderAction;
        this.mActionStrip = builder.mActionStrip;
        this.mMapActionStrip = builder.mMapActionStrip;
        this.mPanModeDelegate = builder.mPanModeDelegate;
    }

    private RoutePreviewNavigationTemplate() {
        this.mTitle = null;
        this.mIsLoading = false;
        this.mNavigateAction = null;
        this.mItemList = null;
        this.mHeader = null;
        this.mHeaderAction = null;
        this.mActionStrip = null;
        this.mMapActionStrip = null;
        this.mPanModeDelegate = null;
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.Header mHeader;
        androidx.car.app.model.Action mHeaderAction;
        boolean mIsLoading;
        androidx.car.app.model.ItemList mItemList;
        androidx.car.app.model.ActionStrip mMapActionStrip;
        androidx.car.app.model.Action mNavigateAction;
        androidx.car.app.navigation.model.PanModeDelegate mPanModeDelegate;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        @java.lang.Deprecated
        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        @java.lang.Deprecated
        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setTitle(androidx.car.app.model.CarText carText) {
            this.mTitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        @java.lang.Deprecated
        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setNavigateAction(androidx.car.app.model.Action action) {
            if (androidx.car.app.model.CarText.isNullOrEmpty(((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)).getTitle())) {
                throw new java.lang.IllegalArgumentException("The Action's title cannot be null or empty");
            }
            this.mNavigateAction = (androidx.car.app.model.Action) java.util.Objects.requireNonNull(action);
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(5)
        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setHeader(androidx.car.app.model.Header header) {
            this.mHeader = (androidx.car.app.model.Header) java.util.Objects.requireNonNull(header);
            return this;
        }

        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setItemList(androidx.car.app.model.ItemList itemList) {
            androidx.car.app.model.constraints.RowListConstraints.MAP_ROW_LIST_CONSTRAINTS_ALLOW_SELECTABLE.validateOrThrow((androidx.car.app.model.ItemList) java.util.Objects.requireNonNull(itemList));
            androidx.car.app.model.ModelUtils.validateAllRowsHaveDistanceOrDuration(itemList.getItems());
            androidx.car.app.model.ModelUtils.validateAllRowsHaveOnlySmallImages(itemList.getItems());
            if (!itemList.getItems().isEmpty() && itemList.getOnSelectedDelegate() == null) {
                throw new java.lang.IllegalArgumentException("The OnSelectedListener must be set for the route list");
            }
            this.mItemList = itemList;
            return this;
        }

        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_NAVIGATION.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(4)
        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setMapActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_MAP.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mMapActionStrip = actionStrip;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(4)
        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate.Builder setPanModeListener(androidx.car.app.navigation.model.PanModeListener panModeListener) {
            java.util.Objects.requireNonNull(panModeListener);
            this.mPanModeDelegate = androidx.car.app.navigation.model.PanModeDelegateImpl.create(panModeListener);
            return this;
        }

        public androidx.car.app.navigation.model.RoutePreviewNavigationTemplate build() {
            boolean z = this.mItemList != null;
            boolean z2 = this.mIsLoading;
            if (z2 == z) {
                throw new java.lang.IllegalStateException("Template is in a loading state but a list is set, or vice versa");
            }
            if (!z2 && this.mNavigateAction == null) {
                throw new java.lang.IllegalStateException("The navigation action cannot be null when the list is not in a loading state");
            }
            return new androidx.car.app.navigation.model.RoutePreviewNavigationTemplate(this);
        }
    }
}
