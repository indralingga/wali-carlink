package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class Pane {
    private final java.util.List<androidx.car.app.model.Action> mActionList;
    private final androidx.car.app.model.CarIcon mImage;
    private final boolean mIsLoading;
    private final java.util.List<androidx.car.app.model.Row> mRows;

    @androidx.car.app.annotations.RequiresCarApi(4)
    public androidx.car.app.model.CarIcon getImage() {
        return this.mImage;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mActionList);
    }

    public java.util.List<androidx.car.app.model.Row> getRows() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mRows);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[ rows: ");
        java.util.List<androidx.car.app.model.Row> list = this.mRows;
        return sb.append(list != null ? list.toString() : null).append(", action list: ").append(this.mActionList).append("]").toString();
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mRows, this.mActionList, java.lang.Boolean.valueOf(this.mIsLoading), this.mImage);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.Pane)) {
            return false;
        }
        androidx.car.app.model.Pane pane = (androidx.car.app.model.Pane) obj;
        return this.mIsLoading == pane.mIsLoading && java.util.Objects.equals(this.mActionList, pane.mActionList) && java.util.Objects.equals(this.mRows, pane.mRows) && java.util.Objects.equals(this.mImage, pane.mImage);
    }

    Pane(androidx.car.app.model.Pane.Builder builder) {
        this.mRows = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mRows);
        this.mActionList = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mActionList);
        this.mImage = builder.mImage;
        this.mIsLoading = builder.mIsLoading;
    }

    private Pane() {
        this.mRows = java.util.Collections.emptyList();
        this.mActionList = java.util.Collections.emptyList();
        this.mIsLoading = false;
        this.mImage = null;
    }

    public static final class Builder {
        androidx.car.app.model.CarIcon mImage;
        boolean mIsLoading;
        final java.util.List<androidx.car.app.model.Row> mRows = new java.util.ArrayList();
        java.util.List<androidx.car.app.model.Action> mActionList = new java.util.ArrayList();

        public androidx.car.app.model.Pane.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.model.Pane.Builder addRow(androidx.car.app.model.Row row) {
            this.mRows.add((androidx.car.app.model.Row) java.util.Objects.requireNonNull(row));
            return this;
        }

        public androidx.car.app.model.Pane.Builder addAction(androidx.car.app.model.Action action) {
            java.util.Objects.requireNonNull(action);
            this.mActionList.add(action);
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(4)
        public androidx.car.app.model.Pane.Builder setImage(androidx.car.app.model.CarIcon carIcon) {
            this.mImage = (androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon);
            return this;
        }

        public androidx.car.app.model.Pane build() {
            if ((size() > 0) == this.mIsLoading) {
                throw new java.lang.IllegalStateException("The pane is set to loading but is not empty, or vice versa");
            }
            return new androidx.car.app.model.Pane(this);
        }

        private int size() {
            return this.mRows.size();
        }
    }
}
