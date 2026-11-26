package androidx.car.app.model.constraints;

/* JADX INFO: loaded from: classes.dex */
public final class RowListConstraints {
    public static final androidx.car.app.model.constraints.RowListConstraints MAP_ROW_LIST_CONSTRAINTS_ALLOW_SELECTABLE;
    public static final androidx.car.app.model.constraints.RowListConstraints ROW_LIST_CONSTRAINTS_CONSERVATIVE;
    public static final androidx.car.app.model.constraints.RowListConstraints ROW_LIST_CONSTRAINTS_FULL_LIST;
    public static final androidx.car.app.model.constraints.RowListConstraints ROW_LIST_CONSTRAINTS_PANE;

    @java.lang.Deprecated
    public static final androidx.car.app.model.constraints.RowListConstraints ROW_LIST_CONSTRAINTS_ROUTE_PREVIEW;
    public static final androidx.car.app.model.constraints.RowListConstraints ROW_LIST_CONSTRAINTS_SIMPLE;
    private final boolean mAllowSelectableLists;
    private final int mMaxActions;
    private final androidx.car.app.model.constraints.RowConstraints mRowConstraints;

    public int getMaxActions() {
        return this.mMaxActions;
    }

    public androidx.car.app.model.constraints.RowConstraints getRowConstraints() {
        return this.mRowConstraints;
    }

    public boolean isAllowSelectableLists() {
        return this.mAllowSelectableLists;
    }

    static {
        androidx.car.app.model.constraints.RowListConstraints rowListConstraintsBuild = new androidx.car.app.model.constraints.RowListConstraints.Builder().setMaxActions(0).setRowConstraints(androidx.car.app.model.constraints.RowConstraints.ROW_CONSTRAINTS_CONSERVATIVE).setAllowSelectableLists(false).build();
        ROW_LIST_CONSTRAINTS_CONSERVATIVE = rowListConstraintsBuild;
        ROW_LIST_CONSTRAINTS_PANE = new androidx.car.app.model.constraints.RowListConstraints.Builder(rowListConstraintsBuild).setMaxActions(2).setRowConstraints(androidx.car.app.model.constraints.RowConstraints.ROW_CONSTRAINTS_PANE).setAllowSelectableLists(false).build();
        ROW_LIST_CONSTRAINTS_SIMPLE = new androidx.car.app.model.constraints.RowListConstraints.Builder(rowListConstraintsBuild).setRowConstraints(androidx.car.app.model.constraints.RowConstraints.ROW_CONSTRAINTS_SIMPLE).build();
        ROW_LIST_CONSTRAINTS_ROUTE_PREVIEW = new androidx.car.app.model.constraints.RowListConstraints.Builder(rowListConstraintsBuild).setRowConstraints(androidx.car.app.model.constraints.RowConstraints.ROW_CONSTRAINTS_SIMPLE).setAllowSelectableLists(true).build();
        MAP_ROW_LIST_CONSTRAINTS_ALLOW_SELECTABLE = new androidx.car.app.model.constraints.RowListConstraints.Builder(rowListConstraintsBuild).setRowConstraints(androidx.car.app.model.constraints.RowConstraints.ROW_CONSTRAINTS_SIMPLE).setAllowSelectableLists(true).build();
        ROW_LIST_CONSTRAINTS_FULL_LIST = new androidx.car.app.model.constraints.RowListConstraints.Builder(rowListConstraintsBuild).setRowConstraints(androidx.car.app.model.constraints.RowConstraints.ROW_CONSTRAINTS_FULL_LIST).setAllowSelectableLists(true).build();
    }

    public void validateOrThrow(androidx.car.app.model.ItemList itemList) {
        if (itemList.getOnSelectedDelegate() != null && !this.mAllowSelectableLists) {
            throw new java.lang.IllegalArgumentException("Selectable lists are not allowed");
        }
        validateRows(itemList.getItems());
    }

    public void validateOrThrow(java.util.List<androidx.car.app.model.SectionedItemList> list) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<androidx.car.app.model.SectionedItemList> it = list.iterator();
        while (it.hasNext()) {
            androidx.car.app.model.ItemList itemList = it.next().getItemList();
            if (itemList.getOnSelectedDelegate() != null && !this.mAllowSelectableLists) {
                throw new java.lang.IllegalArgumentException("Selectable lists are not allowed");
            }
            arrayList.addAll(itemList.getItems());
        }
        validateRows(arrayList);
    }

    public void validateOrThrow(androidx.car.app.model.Pane pane) {
        if (pane.getActions().size() > this.mMaxActions) {
            throw new java.lang.IllegalArgumentException("The number of actions on the pane exceeded the supported max of " + this.mMaxActions);
        }
        validateRows(pane.getRows());
    }

    private void validateRows(java.util.List<? extends androidx.car.app.model.Item> list) {
        for (androidx.car.app.model.Item item : list) {
            if (item instanceof androidx.car.app.model.Row) {
                this.mRowConstraints.validateOrThrow((androidx.car.app.model.Row) item);
            } else if (!(item instanceof androidx.car.app.messaging.model.ConversationItem)) {
                throw new java.lang.IllegalArgumentException(java.lang.String.format("Unsupported item type: %s", item.getClass().getSimpleName()));
            }
        }
    }

    RowListConstraints(androidx.car.app.model.constraints.RowListConstraints.Builder builder) {
        this.mMaxActions = builder.mMaxActions;
        this.mRowConstraints = builder.mRowConstraints;
        this.mAllowSelectableLists = builder.mAllowSelectableLists;
    }

    public static final class Builder {
        boolean mAllowSelectableLists;
        int mMaxActions;
        androidx.car.app.model.constraints.RowConstraints mRowConstraints;

        public androidx.car.app.model.constraints.RowListConstraints.Builder setAllowSelectableLists(boolean z) {
            this.mAllowSelectableLists = z;
            return this;
        }

        public androidx.car.app.model.constraints.RowListConstraints.Builder setMaxActions(int i) {
            this.mMaxActions = i;
            return this;
        }

        public androidx.car.app.model.constraints.RowListConstraints.Builder setRowConstraints(androidx.car.app.model.constraints.RowConstraints rowConstraints) {
            this.mRowConstraints = rowConstraints;
            return this;
        }

        public androidx.car.app.model.constraints.RowListConstraints build() {
            return new androidx.car.app.model.constraints.RowListConstraints(this);
        }

        public Builder() {
            this.mRowConstraints = androidx.car.app.model.constraints.RowConstraints.UNCONSTRAINED;
        }

        public Builder(androidx.car.app.model.constraints.RowListConstraints rowListConstraints) {
            this.mRowConstraints = androidx.car.app.model.constraints.RowConstraints.UNCONSTRAINED;
            java.util.Objects.requireNonNull(rowListConstraints);
            this.mMaxActions = rowListConstraints.getMaxActions();
            this.mRowConstraints = rowListConstraints.getRowConstraints();
            this.mAllowSelectableLists = rowListConstraints.isAllowSelectableLists();
        }
    }
}
