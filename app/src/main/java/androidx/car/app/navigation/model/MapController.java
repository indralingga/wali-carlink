package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class MapController {
    private final androidx.car.app.model.ActionStrip mMapActionStrip;
    private final androidx.car.app.navigation.model.PanModeDelegate mPanModeDelegate;

    public androidx.car.app.model.ActionStrip getMapActionStrip() {
        return this.mMapActionStrip;
    }

    public androidx.car.app.navigation.model.PanModeDelegate getPanModeDelegate() {
        return this.mPanModeDelegate;
    }

    MapController(androidx.car.app.navigation.model.MapController.Builder builder) {
        this.mPanModeDelegate = builder.mPanModeDelegate;
        this.mMapActionStrip = builder.mMapActionStrip;
    }

    private MapController() {
        this.mPanModeDelegate = null;
        this.mMapActionStrip = null;
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mPanModeDelegate, this.mMapActionStrip);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.MapController)) {
            return false;
        }
        androidx.car.app.navigation.model.MapController mapController = (androidx.car.app.navigation.model.MapController) obj;
        return java.util.Objects.equals(java.lang.Boolean.valueOf(this.mPanModeDelegate == null), java.lang.Boolean.valueOf(mapController.mPanModeDelegate == null)) && java.util.Objects.equals(this.mMapActionStrip, mapController.mMapActionStrip);
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mMapActionStrip;
        androidx.car.app.navigation.model.PanModeDelegate mPanModeDelegate;

        public androidx.car.app.navigation.model.MapController.Builder setPanModeListener(androidx.car.app.navigation.model.PanModeListener panModeListener) {
            java.util.Objects.requireNonNull(panModeListener);
            this.mPanModeDelegate = androidx.car.app.navigation.model.PanModeDelegateImpl.create(panModeListener);
            return this;
        }

        public androidx.car.app.navigation.model.MapController.Builder setMapActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_MAP.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mMapActionStrip = actionStrip;
            return this;
        }

        public androidx.car.app.navigation.model.MapController build() {
            return new androidx.car.app.navigation.model.MapController(this);
        }
    }
}
