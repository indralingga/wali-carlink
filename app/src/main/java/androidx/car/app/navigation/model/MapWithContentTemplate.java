package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(7)
public final class MapWithContentTemplate implements androidx.car.app.model.Template {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Template mContentTemplate;
    private final boolean mIsLoading;
    private final androidx.car.app.navigation.model.MapController mMapController;

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public androidx.car.app.model.Template getContentTemplate() {
        return this.mContentTemplate;
    }

    public androidx.car.app.navigation.model.MapController getMapController() {
        return this.mMapController;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    MapWithContentTemplate(androidx.car.app.navigation.model.MapWithContentTemplate.Builder builder) {
        this.mIsLoading = builder.mIsLoading;
        this.mMapController = builder.mMapController;
        this.mContentTemplate = builder.mContentTemplate;
        this.mActionStrip = builder.mActionStrip;
    }

    private MapWithContentTemplate() {
        this.mIsLoading = false;
        this.mMapController = null;
        this.mContentTemplate = null;
        this.mActionStrip = null;
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Boolean.valueOf(this.mIsLoading), this.mMapController, this.mContentTemplate, this.mActionStrip);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.MapWithContentTemplate)) {
            return false;
        }
        androidx.car.app.navigation.model.MapWithContentTemplate mapWithContentTemplate = (androidx.car.app.navigation.model.MapWithContentTemplate) obj;
        return this.mIsLoading == mapWithContentTemplate.mIsLoading && java.util.Objects.equals(this.mContentTemplate, mapWithContentTemplate.mContentTemplate) && java.util.Objects.equals(this.mMapController, mapWithContentTemplate.mMapController) && java.util.Objects.equals(this.mActionStrip, mapWithContentTemplate.mActionStrip);
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.Template mContentTemplate;
        boolean mIsLoading;
        androidx.car.app.navigation.model.MapController mMapController;

        public androidx.car.app.navigation.model.MapWithContentTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.navigation.model.MapWithContentTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_NAVIGATION.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        public androidx.car.app.navigation.model.MapWithContentTemplate.Builder setContentTemplate(androidx.car.app.model.Template template) {
            this.mContentTemplate = (androidx.car.app.model.Template) java.util.Objects.requireNonNull(template);
            return this;
        }

        public androidx.car.app.navigation.model.MapWithContentTemplate.Builder setMapController(androidx.car.app.navigation.model.MapController mapController) {
            this.mMapController = (androidx.car.app.navigation.model.MapController) java.util.Objects.requireNonNull(mapController);
            return this;
        }

        public androidx.car.app.navigation.model.MapWithContentTemplate build() {
            androidx.car.app.model.Template template = this.mContentTemplate;
            boolean z = template != null;
            boolean z2 = this.mIsLoading;
            if (z2 == z) {
                throw new java.lang.IllegalStateException("Template is in a loading state but content is set, or vice versa");
            }
            if (!z2) {
                if (template == null) {
                    throw new java.lang.IllegalStateException("The content template cannot be null when the template is not in a loading state");
                }
                androidx.car.app.navigation.model.constraints.ContentTemplateConstraints.MAP_WITH_CONTENT_TEMPLATE_CONSTRAINTS.validateOrThrow(this.mContentTemplate);
            }
            return new androidx.car.app.navigation.model.MapWithContentTemplate(this);
        }
    }
}
