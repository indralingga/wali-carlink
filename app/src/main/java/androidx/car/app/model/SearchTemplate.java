package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class SearchTemplate implements androidx.car.app.model.Template {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Action mHeaderAction;
    private final java.lang.String mInitialSearchText;
    private final boolean mIsLoading;
    private final androidx.car.app.model.ItemList mItemList;
    private final androidx.car.app.model.SearchCallbackDelegate mSearchCallbackDelegate;
    private final java.lang.String mSearchHint;
    private final boolean mShowKeyboardByDefault;

    public interface SearchCallback {
        default void onSearchSubmitted(java.lang.String str) {
        }

        default void onSearchTextChanged(java.lang.String str) {
        }
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
        return this.mActionStrip;
    }

    public androidx.car.app.model.Action getHeaderAction() {
        return this.mHeaderAction;
    }

    public java.lang.String getInitialSearchText() {
        return this.mInitialSearchText;
    }

    public androidx.car.app.model.ItemList getItemList() {
        return this.mItemList;
    }

    public java.lang.String getSearchHint() {
        return this.mSearchHint;
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public boolean isShowKeyboardByDefault() {
        return this.mShowKeyboardByDefault;
    }

    public java.lang.String toString() {
        return "SearchTemplate";
    }

    public androidx.car.app.model.SearchCallbackDelegate getSearchCallbackDelegate() {
        return (androidx.car.app.model.SearchCallbackDelegate) java.util.Objects.requireNonNull(this.mSearchCallbackDelegate);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mInitialSearchText, java.lang.Boolean.valueOf(this.mIsLoading), this.mSearchHint, this.mItemList, java.lang.Boolean.valueOf(this.mShowKeyboardByDefault), this.mHeaderAction, this.mActionStrip);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.SearchTemplate)) {
            return false;
        }
        androidx.car.app.model.SearchTemplate searchTemplate = (androidx.car.app.model.SearchTemplate) obj;
        return this.mIsLoading == searchTemplate.mIsLoading && java.util.Objects.equals(this.mInitialSearchText, searchTemplate.mInitialSearchText) && java.util.Objects.equals(this.mSearchHint, searchTemplate.mSearchHint) && java.util.Objects.equals(this.mItemList, searchTemplate.mItemList) && java.util.Objects.equals(this.mHeaderAction, searchTemplate.mHeaderAction) && java.util.Objects.equals(this.mActionStrip, searchTemplate.mActionStrip) && this.mShowKeyboardByDefault == searchTemplate.mShowKeyboardByDefault;
    }

    SearchTemplate(androidx.car.app.model.SearchTemplate.Builder builder) {
        this.mInitialSearchText = builder.mInitialSearchText;
        this.mSearchHint = builder.mSearchHint;
        this.mIsLoading = builder.mIsLoading;
        this.mItemList = builder.mItemList;
        this.mSearchCallbackDelegate = builder.mSearchCallbackDelegate;
        this.mShowKeyboardByDefault = builder.mShowKeyboardByDefault;
        this.mHeaderAction = builder.mHeaderAction;
        this.mActionStrip = builder.mActionStrip;
    }

    private SearchTemplate() {
        this.mInitialSearchText = null;
        this.mSearchHint = null;
        this.mIsLoading = false;
        this.mItemList = null;
        this.mHeaderAction = null;
        this.mActionStrip = null;
        this.mSearchCallbackDelegate = null;
        this.mShowKeyboardByDefault = true;
    }

    public static final class Builder {
        androidx.car.app.model.ActionStrip mActionStrip;
        androidx.car.app.model.Action mHeaderAction;
        java.lang.String mInitialSearchText;
        boolean mIsLoading;
        androidx.car.app.model.ItemList mItemList;
        final androidx.car.app.model.SearchCallbackDelegate mSearchCallbackDelegate;
        java.lang.String mSearchHint;
        boolean mShowKeyboardByDefault = true;

        public androidx.car.app.model.SearchTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.model.SearchTemplate.Builder setShowKeyboardByDefault(boolean z) {
            this.mShowKeyboardByDefault = z;
            return this;
        }

        public androidx.car.app.model.SearchTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_HEADER.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.model.SearchTemplate.Builder setActionStrip(androidx.car.app.model.ActionStrip actionStrip) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_SIMPLE.validateOrThrow(((androidx.car.app.model.ActionStrip) java.util.Objects.requireNonNull(actionStrip)).getActions());
            this.mActionStrip = actionStrip;
            return this;
        }

        public androidx.car.app.model.SearchTemplate.Builder setInitialSearchText(java.lang.String str) {
            this.mInitialSearchText = (java.lang.String) java.util.Objects.requireNonNull(str);
            return this;
        }

        public androidx.car.app.model.SearchTemplate.Builder setSearchHint(java.lang.String str) {
            this.mSearchHint = (java.lang.String) java.util.Objects.requireNonNull(str);
            return this;
        }

        public androidx.car.app.model.SearchTemplate.Builder setItemList(androidx.car.app.model.ItemList itemList) {
            androidx.car.app.model.constraints.RowListConstraints.ROW_LIST_CONSTRAINTS_SIMPLE.validateOrThrow((androidx.car.app.model.ItemList) java.util.Objects.requireNonNull(itemList));
            this.mItemList = itemList;
            return this;
        }

        public androidx.car.app.model.SearchTemplate build() {
            if (this.mIsLoading && this.mItemList != null) {
                throw new java.lang.IllegalArgumentException("Template is in a loading state but a list is set");
            }
            return new androidx.car.app.model.SearchTemplate(this);
        }

        public Builder(androidx.car.app.model.SearchTemplate.SearchCallback searchCallback) {
            this.mSearchCallbackDelegate = androidx.car.app.model.SearchCallbackDelegateImpl.create(searchCallback);
        }
    }
}
