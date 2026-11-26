package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class ItemList {
    private final java.util.List<androidx.car.app.model.Item> mItems;
    private final androidx.car.app.model.CarText mNoItemsMessage;
    private final androidx.car.app.model.OnItemVisibilityChangedDelegate mOnItemVisibilityChangedDelegate;
    private final androidx.car.app.model.OnSelectedDelegate mOnSelectedDelegate;
    private final int mSelectedIndex;

    public interface OnItemVisibilityChangedListener {
        void onItemVisibilityChanged(int i, int i2);
    }

    public interface OnSelectedListener {
        void onSelected(int i);
    }

    public androidx.car.app.model.CarText getNoItemsMessage() {
        return this.mNoItemsMessage;
    }

    public androidx.car.app.model.OnItemVisibilityChangedDelegate getOnItemVisibilityChangedDelegate() {
        return this.mOnItemVisibilityChangedDelegate;
    }

    public androidx.car.app.model.OnSelectedDelegate getOnSelectedDelegate() {
        return this.mOnSelectedDelegate;
    }

    public int getSelectedIndex() {
        return this.mSelectedIndex;
    }

    public java.util.List<androidx.car.app.model.Item> getItems() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mItems);
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[ items: ");
        java.util.List<androidx.car.app.model.Item> list = this.mItems;
        return sb.append(list != null ? list.toString() : null).append(", selected: ").append(this.mSelectedIndex).append("]").toString();
    }

    public int hashCode() {
        java.lang.Object[] objArr = new java.lang.Object[5];
        objArr[0] = java.lang.Integer.valueOf(this.mSelectedIndex);
        objArr[1] = this.mItems;
        objArr[2] = java.lang.Boolean.valueOf(this.mOnSelectedDelegate == null);
        objArr[3] = java.lang.Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null);
        objArr[4] = this.mNoItemsMessage;
        return java.util.Objects.hash(objArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.ItemList)) {
            return false;
        }
        androidx.car.app.model.ItemList itemList = (androidx.car.app.model.ItemList) obj;
        if (this.mSelectedIndex == itemList.mSelectedIndex && java.util.Objects.equals(this.mItems, itemList.mItems)) {
            if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mOnSelectedDelegate == null), java.lang.Boolean.valueOf(itemList.mOnSelectedDelegate == null))) {
                if (java.util.Objects.equals(java.lang.Boolean.valueOf(this.mOnItemVisibilityChangedDelegate == null), java.lang.Boolean.valueOf(itemList.mOnItemVisibilityChangedDelegate == null)) && java.util.Objects.equals(this.mNoItemsMessage, itemList.mNoItemsMessage)) {
                    return true;
                }
            }
        }
        return false;
    }

    ItemList(androidx.car.app.model.ItemList.Builder builder) {
        this.mSelectedIndex = builder.mSelectedIndex;
        this.mItems = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mItems);
        this.mNoItemsMessage = builder.mNoItemsMessage;
        this.mOnSelectedDelegate = builder.mOnSelectedDelegate;
        this.mOnItemVisibilityChangedDelegate = builder.mOnItemVisibilityChangedDelegate;
    }

    private ItemList() {
        this.mSelectedIndex = 0;
        this.mItems = java.util.Collections.emptyList();
        this.mNoItemsMessage = null;
        this.mOnSelectedDelegate = null;
        this.mOnItemVisibilityChangedDelegate = null;
    }

    public androidx.car.app.model.ItemList.Builder toBuilder() {
        return new androidx.car.app.model.ItemList.Builder(this);
    }

    static androidx.car.app.model.OnClickDelegate getOnClickDelegate(androidx.car.app.model.Item item) {
        if (item instanceof androidx.car.app.model.Row) {
            return ((androidx.car.app.model.Row) item).getOnClickDelegate();
        }
        if (item instanceof androidx.car.app.model.GridItem) {
            return ((androidx.car.app.model.GridItem) item).getOnClickDelegate();
        }
        return null;
    }

    static androidx.car.app.model.Toggle getToggle(androidx.car.app.model.Item item) {
        if (item instanceof androidx.car.app.model.Row) {
            return ((androidx.car.app.model.Row) item).getToggle();
        }
        return null;
    }

    public static final class Builder {
        final java.util.List<androidx.car.app.model.Item> mItems;
        androidx.car.app.model.CarText mNoItemsMessage;
        androidx.car.app.model.OnItemVisibilityChangedDelegate mOnItemVisibilityChangedDelegate;
        androidx.car.app.model.OnSelectedDelegate mOnSelectedDelegate;
        int mSelectedIndex;

        public androidx.car.app.model.ItemList.Builder setOnItemsVisibilityChangedListener(androidx.car.app.model.ItemList.OnItemVisibilityChangedListener onItemVisibilityChangedListener) {
            this.mOnItemVisibilityChangedDelegate = androidx.car.app.model.OnItemVisibilityChangedDelegateImpl.create(onItemVisibilityChangedListener);
            return this;
        }

        public androidx.car.app.model.ItemList.Builder setOnSelectedListener(androidx.car.app.model.ItemList.OnSelectedListener onSelectedListener) {
            this.mOnSelectedDelegate = androidx.car.app.model.OnSelectedDelegateImpl.create(onSelectedListener);
            return this;
        }

        public androidx.car.app.model.ItemList.Builder setSelectedIndex(int i) {
            if (i < 0) {
                throw new java.lang.IllegalArgumentException("The item index must be larger than or equal to 0");
            }
            this.mSelectedIndex = i;
            return this;
        }

        public androidx.car.app.model.ItemList.Builder setNoItemsMessage(java.lang.CharSequence charSequence) {
            this.mNoItemsMessage = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.model.ItemList.Builder addItem(androidx.car.app.model.Item item) {
            this.mItems.add((androidx.car.app.model.Item) java.util.Objects.requireNonNull(item));
            return this;
        }

        public androidx.car.app.model.ItemList.Builder clearItems() {
            this.mItems.clear();
            return this;
        }

        public androidx.car.app.model.ItemList build() {
            if (this.mOnSelectedDelegate != null) {
                int size = this.mItems.size();
                if (size == 0) {
                    throw new java.lang.IllegalStateException("A selectable list cannot be empty");
                }
                if (this.mSelectedIndex >= size) {
                    throw new java.lang.IllegalStateException("The selected item index (" + this.mSelectedIndex + ") is larger than the size of the list (" + size + ")");
                }
                for (androidx.car.app.model.Item item : this.mItems) {
                    if (androidx.car.app.model.ItemList.getOnClickDelegate(item) != null) {
                        throw new java.lang.IllegalStateException("Items that belong to selectable lists can't have an onClickListener. Use the OnSelectedListener of the list instead");
                    }
                    if (androidx.car.app.model.ItemList.getToggle(item) != null) {
                        throw new java.lang.IllegalStateException("Items that belong to selectable lists can't have a toggle");
                    }
                }
            }
            return new androidx.car.app.model.ItemList(this);
        }

        public Builder() {
            this.mItems = new java.util.ArrayList();
        }

        Builder(androidx.car.app.model.ItemList itemList) {
            this.mSelectedIndex = itemList.getSelectedIndex();
            this.mOnSelectedDelegate = itemList.getOnSelectedDelegate();
            this.mOnItemVisibilityChangedDelegate = itemList.getOnItemVisibilityChangedDelegate();
            this.mNoItemsMessage = itemList.getNoItemsMessage();
            this.mItems = new java.util.ArrayList(itemList.getItems());
        }
    }
}
