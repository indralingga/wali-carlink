package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class SectionedItemList {
    private final androidx.car.app.model.CarText mHeader;
    private final androidx.car.app.model.ItemList mItemList;

    public static androidx.car.app.model.SectionedItemList create(androidx.car.app.model.ItemList itemList, java.lang.CharSequence charSequence) {
        androidx.car.app.model.CarText carTextCreate = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
        androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(carTextCreate);
        return new androidx.car.app.model.SectionedItemList((androidx.car.app.model.ItemList) java.util.Objects.requireNonNull(itemList), carTextCreate);
    }

    public androidx.car.app.model.ItemList getItemList() {
        return (androidx.car.app.model.ItemList) java.util.Objects.requireNonNull(this.mItemList);
    }

    public androidx.car.app.model.CarText getHeader() {
        return (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(this.mHeader);
    }

    public java.lang.String toString() {
        return "[ items: " + this.mItemList + ", has header: " + (this.mHeader != null) + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mItemList, this.mHeader);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.SectionedItemList)) {
            return false;
        }
        androidx.car.app.model.SectionedItemList sectionedItemList = (androidx.car.app.model.SectionedItemList) obj;
        return java.util.Objects.equals(this.mItemList, sectionedItemList.mItemList) && java.util.Objects.equals(this.mHeader, sectionedItemList.mHeader);
    }

    private SectionedItemList(androidx.car.app.model.ItemList itemList, androidx.car.app.model.CarText carText) {
        this.mItemList = itemList;
        this.mHeader = carText;
    }

    private SectionedItemList() {
        this.mItemList = null;
        this.mHeader = null;
    }
}
