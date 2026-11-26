package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(6)
public final class Tab implements androidx.car.app.model.Content {
    private static final java.lang.String EMPTY_TAB_CONTENT_ID = "EMPTY_TAB_CONTENT_ID";
    private final java.lang.String mContentId;
    private final androidx.car.app.model.CarIcon mIcon;
    private final androidx.car.app.model.CarText mTitle;

    public androidx.car.app.model.CarText getTitle() {
        return (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(this.mTitle);
    }

    @Override // androidx.car.app.model.Content
    public java.lang.String getContentId() {
        return (java.lang.String) java.util.Objects.requireNonNull(this.mContentId);
    }

    public androidx.car.app.model.CarIcon getIcon() {
        return (androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(this.mIcon);
    }

    public java.lang.String toString() {
        return "[title: " + androidx.car.app.model.CarText.toShortString(this.mTitle) + ", contentId: " + this.mContentId + ", icon: " + this.mIcon + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mTitle, this.mContentId, this.mIcon);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.Tab)) {
            return false;
        }
        androidx.car.app.model.Tab tab = (androidx.car.app.model.Tab) obj;
        return java.util.Objects.equals(this.mTitle, tab.mTitle) && java.util.Objects.equals(this.mContentId, tab.mContentId) && java.util.Objects.equals(this.mIcon, tab.mIcon);
    }

    Tab(androidx.car.app.model.Tab.Builder builder) {
        this.mTitle = builder.mTitle;
        this.mIcon = builder.mIcon;
        if (builder.mContentId != null) {
            this.mContentId = builder.mContentId;
        } else {
            this.mContentId = EMPTY_TAB_CONTENT_ID;
        }
    }

    private Tab() {
        this.mTitle = null;
        this.mContentId = EMPTY_TAB_CONTENT_ID;
        this.mIcon = null;
    }

    public static final class Builder {
        java.lang.String mContentId;
        androidx.car.app.model.CarIcon mIcon;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.model.Tab.Builder setTitle(java.lang.CharSequence charSequence) {
            androidx.car.app.model.CarText carTextCreate = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            if (carTextCreate.isEmpty()) {
                throw new java.lang.IllegalArgumentException("The title cannot be null or empty");
            }
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_AND_ICON.validateOrThrow(carTextCreate);
            this.mTitle = carTextCreate;
            return this;
        }

        public androidx.car.app.model.Tab.Builder setContentId(java.lang.String str) {
            if (((java.lang.String) java.util.Objects.requireNonNull(str)).isEmpty()) {
                throw new java.lang.IllegalArgumentException("The content ID cannot be null or empty");
            }
            this.mContentId = str;
            return this;
        }

        public androidx.car.app.model.Tab.Builder setIcon(androidx.car.app.model.CarIcon carIcon) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mIcon = carIcon;
            return this;
        }

        public androidx.car.app.model.Tab build() {
            if (this.mTitle == null) {
                throw new java.lang.IllegalStateException("A title must be set for the tab");
            }
            if (this.mIcon == null) {
                throw new java.lang.IllegalStateException("A icon must be set for the tab");
            }
            if (this.mContentId == null) {
                throw new java.lang.IllegalStateException("A content ID must be set for the tab");
            }
            return new androidx.car.app.model.Tab(this);
        }

        public Builder() {
        }

        public Builder(androidx.car.app.model.Tab tab) {
            java.util.Objects.requireNonNull(tab);
            this.mContentId = tab.getContentId();
            this.mIcon = tab.getIcon();
            this.mTitle = tab.getTitle();
        }
    }
}
