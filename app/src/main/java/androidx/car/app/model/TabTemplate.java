package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(6)
public class TabTemplate implements androidx.car.app.model.Template {
    private final java.lang.String mActiveTabContentId;
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final androidx.car.app.model.TabCallbackDelegate mTabCallbackDelegate;
    private final androidx.car.app.model.TabContents mTabContents;
    private final java.util.List<androidx.car.app.model.Tab> mTabs;

    public interface TabCallback {
        default void onTabSelected(java.lang.String str) {
        }
    }

    public boolean isLoading() {
        return this.mIsLoading;
    }

    public java.lang.String toString() {
        return "TabTemplate";
    }

    public androidx.car.app.model.Action getHeaderAction() {
        return (androidx.car.app.model.Action) java.util.Objects.requireNonNull(this.mHeaderAction);
    }

    public java.util.List<androidx.car.app.model.Tab> getTabs() {
        return androidx.car.app.utils.CollectionUtils.emptyIfNull(this.mTabs);
    }

    public androidx.car.app.model.TabContents getTabContents() {
        return (androidx.car.app.model.TabContents) java.util.Objects.requireNonNull(this.mTabContents);
    }

    public androidx.car.app.model.TabCallbackDelegate getTabCallbackDelegate() {
        return (androidx.car.app.model.TabCallbackDelegate) java.util.Objects.requireNonNull(this.mTabCallbackDelegate);
    }

    public java.lang.String getActiveTabContentId() {
        return (java.lang.String) java.util.Objects.requireNonNull(this.mActiveTabContentId);
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Boolean.valueOf(this.mIsLoading), this.mHeaderAction, this.mTabs, this.mTabContents, this.mActiveTabContentId);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.TabTemplate)) {
            return false;
        }
        androidx.car.app.model.TabTemplate tabTemplate = (androidx.car.app.model.TabTemplate) obj;
        return this.mIsLoading == tabTemplate.mIsLoading && java.util.Objects.equals(this.mHeaderAction, tabTemplate.mHeaderAction) && java.util.Objects.equals(this.mTabs, tabTemplate.mTabs) && java.util.Objects.equals(this.mTabContents, tabTemplate.mTabContents) && java.util.Objects.equals(this.mActiveTabContentId, tabTemplate.getActiveTabContentId());
    }

    TabTemplate(androidx.car.app.model.TabTemplate.Builder builder) {
        this.mIsLoading = builder.mIsLoading;
        this.mHeaderAction = builder.mHeaderAction;
        this.mTabs = androidx.car.app.utils.CollectionUtils.unmodifiableCopy(builder.mTabs);
        this.mTabContents = builder.mTabContents;
        this.mTabCallbackDelegate = builder.mTabCallbackDelegate;
        this.mActiveTabContentId = builder.mActiveTabContentId;
    }

    private TabTemplate() {
        this.mIsLoading = false;
        this.mHeaderAction = null;
        this.mTabs = java.util.Collections.emptyList();
        this.mTabContents = null;
        this.mTabCallbackDelegate = null;
        this.mActiveTabContentId = null;
    }

    public static final class Builder {
        java.lang.String mActiveTabContentId;
        androidx.car.app.model.Action mHeaderAction;
        boolean mIsLoading;
        final androidx.car.app.model.TabCallbackDelegate mTabCallbackDelegate;
        androidx.car.app.model.TabContents mTabContents;
        final java.util.List<androidx.car.app.model.Tab> mTabs;

        public androidx.car.app.model.TabTemplate.Builder setLoading(boolean z) {
            this.mIsLoading = z;
            return this;
        }

        public androidx.car.app.model.TabTemplate.Builder setHeaderAction(androidx.car.app.model.Action action) {
            androidx.car.app.model.constraints.ActionsConstraints.ACTIONS_CONSTRAINTS_TABS.validateOrThrow(java.util.Collections.singletonList((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)));
            this.mHeaderAction = action;
            return this;
        }

        public androidx.car.app.model.TabTemplate.Builder setTabContents(androidx.car.app.model.TabContents tabContents) {
            this.mTabContents = (androidx.car.app.model.TabContents) java.util.Objects.requireNonNull(tabContents);
            return this;
        }

        public androidx.car.app.model.TabTemplate.Builder setActiveTabContentId(java.lang.String str) {
            if (((java.lang.String) java.util.Objects.requireNonNull(str)).isEmpty()) {
                throw new java.lang.IllegalArgumentException("The content ID cannot be null or empty");
            }
            this.mActiveTabContentId = str;
            return this;
        }

        public androidx.car.app.model.TabTemplate.Builder addTab(androidx.car.app.model.Tab tab) {
            java.util.Objects.requireNonNull(tab);
            this.mTabs.add(tab);
            return this;
        }

        public androidx.car.app.model.TabTemplate build() {
            boolean z = (this.mTabContents == null || this.mTabs.isEmpty()) ? false : true;
            boolean z2 = this.mIsLoading;
            if (z2 && z) {
                throw new java.lang.IllegalStateException("Template is in a loading state but tabs are added");
            }
            if (!z2 && !z) {
                throw new java.lang.IllegalStateException("Template is not in a loading state but does not contain tabs or tab contents");
            }
            if (z && this.mActiveTabContentId == null) {
                throw new java.lang.IllegalStateException("Template requires setting content ID for the active tab when not in Loading state");
            }
            if (z && this.mActiveTabContentId != null) {
                androidx.car.app.model.constraints.TabsConstraints.DEFAULT.validateOrThrow(this.mTabs, this.mActiveTabContentId);
            }
            if (!this.mIsLoading && this.mHeaderAction == null) {
                throw new java.lang.IllegalArgumentException("Template requires a Header Action of TYPE_APP_ICON when not in Loading state");
            }
            return new androidx.car.app.model.TabTemplate(this);
        }

        public Builder(androidx.car.app.model.TabTemplate.TabCallback tabCallback) {
            this.mTabCallbackDelegate = androidx.car.app.model.TabCallbackDelegateImpl.create((androidx.car.app.model.TabTemplate.TabCallback) java.util.Objects.requireNonNull(tabCallback));
            this.mTabs = new java.util.ArrayList();
        }

        public Builder(androidx.car.app.model.TabTemplate tabTemplate) {
            this.mIsLoading = tabTemplate.isLoading();
            this.mHeaderAction = tabTemplate.getHeaderAction();
            this.mTabs = new java.util.ArrayList(tabTemplate.getTabs());
            this.mTabContents = tabTemplate.getTabContents();
            this.mTabCallbackDelegate = tabTemplate.getTabCallbackDelegate();
            this.mActiveTabContentId = tabTemplate.getActiveTabContentId();
        }
    }
}
