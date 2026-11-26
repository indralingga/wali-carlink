package androidx.car.app.model.constraints;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(6)
public class TabsConstraints {
    public static final androidx.car.app.model.constraints.TabsConstraints DEFAULT = new androidx.car.app.model.constraints.TabsConstraints.Builder().setMaxTabs(4).setMinTabs(2).build();
    private static final int MAXIMUM_ALLOWED_TABS = 4;
    private static final int MINIMUM_REQUIRED_TABS = 2;
    private final int mMaxTabs;
    private final int mMinTabs;

    public void validateOrThrow(java.util.List<androidx.car.app.model.Tab> list, java.lang.String str) {
        if (list.size() < this.mMinTabs) {
            throw new java.lang.IllegalArgumentException("There must be at least " + this.mMinTabs + " tab(s) added, but only found " + list.size());
        }
        if (list.size() > this.mMaxTabs) {
            throw new java.lang.IllegalArgumentException("There cannot be more than " + this.mMaxTabs + " tabs added, found " + list.size());
        }
        java.util.HashSet hashSet = new java.util.HashSet();
        boolean z = false;
        for (androidx.car.app.model.Tab tab : list) {
            if (str.equals(tab.getContentId())) {
                z = true;
            }
            if (!hashSet.add(tab.getContentId())) {
                throw new java.lang.IllegalArgumentException("Found duplicate tab ID: " + tab.getContentId() + ". Each tab must have a unique ID.");
            }
        }
        if (!z) {
            throw new java.lang.IllegalArgumentException("There is no tab with content ID matching the active tab content ID set on the template");
        }
    }

    TabsConstraints(androidx.car.app.model.constraints.TabsConstraints.Builder builder) {
        this.mMaxTabs = builder.mMaxTabs;
        this.mMinTabs = builder.mMinTabs;
    }

    public static final class Builder {
        int mMaxTabs = Integer.MAX_VALUE;
        int mMinTabs = 0;

        public androidx.car.app.model.constraints.TabsConstraints.Builder setMaxTabs(int i) {
            this.mMaxTabs = i;
            return this;
        }

        public androidx.car.app.model.constraints.TabsConstraints.Builder setMinTabs(int i) {
            this.mMinTabs = i;
            return this;
        }

        public androidx.car.app.model.constraints.TabsConstraints build() {
            return new androidx.car.app.model.constraints.TabsConstraints(this);
        }
    }
}
