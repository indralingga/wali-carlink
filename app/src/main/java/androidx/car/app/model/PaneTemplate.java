package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class PaneTemplate implements androidx.car.app.model.Template {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Action mHeaderAction;
    private final androidx.car.app.model.Pane mPane;
    private final androidx.car.app.model.CarText mTitle;

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public androidx.car.app.model.Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public java.lang.String toString() {
        return "PaneTemplate";
    }

    public androidx.car.app.model.Pane getPane() {
        return (androidx.car.app.model.Pane) java.util.Objects.requireNonNull(this.mPane);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mTitle, this.mPane, this.mHeaderAction, this.mActionStrip);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.PaneTemplate)) {
            return false;
        }
        androidx.car.app.model.PaneTemplate paneTemplate = (androidx.car.app.model.PaneTemplate) obj;
        return java.util.Objects.equals(this.mTitle, paneTemplate.mTitle) && java.util.Objects.equals(this.mPane, paneTemplate.mPane) && java.util.Objects.equals(this.mHeaderAction, paneTemplate.mHeaderAction) && java.util.Objects.equals(this.mActionStrip, paneTemplate.mActionStrip);
    }

    PaneTemplate(androidx.car.app.model.PaneTemplate.Builder builder) {
        this.mTitle = builder.mTitle;
        this.mPane = builder.mPane;
        this.mHeaderAction = builder.mHeaderAction;
        this.mActionStrip = builder.mActionStrip;
    }

    private PaneTemplate() {
        this.mTitle = null;
        this.mPane = null;
        this.mHeaderAction = null;
        this.mActionStrip = null;
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.Action mHeaderAction;
        androidx.car.app.model.Pane mPane;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.model.PaneTemplate.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_AND_ICON.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.model.PaneTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.model.PaneTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_SIMPLE.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        public androidx.car.app.model.PaneTemplate build() {
            androidx.car.app.model.constraints.RowListConstraints.ROW_LIST_CONSTRAINTS_PANE.validateOrThrow(this.mPane);
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_BODY_WITH_PRIMARY_ACTION.validateOrThrow(this.mPane.getActions());
            return new androidx.car.app.model.PaneTemplate(this);
        }

        public Builder(androidx.car.app.model.Pane pane) {
            this.mPane = (androidx.car.app.model.Pane) java.util.Objects.requireNonNull(pane);
        }
    }
}
