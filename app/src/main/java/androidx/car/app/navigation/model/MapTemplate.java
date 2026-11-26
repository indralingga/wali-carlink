package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class MapTemplate implements androidx.car.app.model.Template {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Header mHeader;
    private final androidx.car.app.model.ItemList mItemList;
    private final androidx.car.app.navigation.model.MapController mMapController;
    private final androidx.car.app.model.Pane mPane;

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public androidx.car.app.model.Header getHeader() {
        return this.mHeader;
    }

    public androidx.car.app.model.ItemList getItemList() {
        return this.mItemList;
    }

    public androidx.car.app.navigation.model.MapController getMapController() {
        return this.mMapController;
    }

    public androidx.car.app.model.Pane getPane() {
        return this.mPane;
    }

    MapTemplate(androidx.car.app.navigation.model.MapTemplate.Builder builder) {
        this.mMapController = builder.mMapController;
        this.mPane = builder.mPane;
        this.mItemList = builder.mItemList;
        this.mHeader = builder.mHeader;
        this.mActionStrip = builder.mActionStrip;
    }

    private MapTemplate() {
        this.mMapController = null;
        this.mPane = null;
        this.mItemList = null;
        this.mHeader = null;
        this.mActionStrip = null;
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mMapController, this.mPane, this.mItemList, this.mHeader, this.mActionStrip);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.MapTemplate)) {
            return false;
        }
        androidx.car.app.navigation.model.MapTemplate mapTemplate = (androidx.car.app.navigation.model.MapTemplate) obj;
        return java.util.Objects.equals(this.mPane, mapTemplate.mPane) && java.util.Objects.equals(this.mItemList, mapTemplate.mItemList) && java.util.Objects.equals(this.mHeader, mapTemplate.mHeader) && java.util.Objects.equals(this.mMapController, mapTemplate.mMapController) && java.util.Objects.equals(this.mActionStrip, mapTemplate.mActionStrip);
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.Header mHeader;
        androidx.car.app.model.ItemList mItemList;
        androidx.car.app.navigation.model.MapController mMapController;
        androidx.car.app.model.Pane mPane;

        public androidx.car.app.navigation.model.MapTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_NAVIGATION.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        public androidx.car.app.navigation.model.MapTemplate.Builder setPane(androidx.car.app.model.Pane pane) {
            java.util.List<androidx.car.app.model.Action> actions = ((androidx.car.app.model.Pane) java.util.Objects.requireNonNull(pane)).getActions();
            androidx.car.app.model.constraints.RowListConstraints.ROW_LIST_CONSTRAINTS_PANE.validateOrThrow(pane);
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_BODY_WITH_PRIMARY_ACTION.validateOrThrow(actions);
            this.mPane = pane;
            return this;
        }

        public androidx.car.app.navigation.model.MapTemplate.Builder setItemList(androidx.car.app.model.ItemList itemList) {
            java.util.List<androidx.car.app.model.Item> items = ((androidx.car.app.model.ItemList) java.util.Objects.requireNonNull(itemList)).getItems();
            androidx.car.app.model.constraints.RowListConstraints.MAP_ROW_LIST_CONSTRAINTS_ALLOW_SELECTABLE.validateOrThrow(itemList);
            androidx.car.app.model.ModelUtils.validateAllRowsHaveOnlySmallImages(items);
            androidx.car.app.model.ModelUtils.validateNoRowsHaveBothMarkersAndImages(items);
            this.mItemList = itemList;
            return this;
        }

        public androidx.car.app.navigation.model.MapTemplate.Builder setHeader(androidx.car.app.model.Header header) {
            this.mHeader = (androidx.car.app.model.Header) java.util.Objects.requireNonNull(header);
            return this;
        }

        public androidx.car.app.navigation.model.MapTemplate.Builder setMapController(androidx.car.app.navigation.model.MapController mapController) {
            this.mMapController = (androidx.car.app.navigation.model.MapController) java.util.Objects.requireNonNull(mapController);
            return this;
        }

        public androidx.car.app.navigation.model.MapTemplate build() {
            if ((this.mPane == null) == (this.mItemList == null)) {
                throw new java.lang.IllegalStateException("Either Pane or Item List must be set but not both");
            }
            return new androidx.car.app.navigation.model.MapTemplate(this);
        }
    }
}
