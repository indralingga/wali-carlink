package androidx.car.app.suggestion.model;

/* JADX INFO: loaded from: classes.dex */
public final class Suggestion {
    private final android.app.PendingIntent mAction;
    private final androidx.car.app.model.CarIcon mIcon;
    private final java.lang.String mIdentifier;
    private final androidx.car.app.model.CarText mSubtitle;
    private final androidx.car.app.model.CarText mTitle;

    public android.app.PendingIntent getAction() {
        return this.mAction;
    }

    public androidx.car.app.model.CarIcon getIcon() {
        return this.mIcon;
    }

    public java.lang.String getIdentifier() {
        return this.mIdentifier;
    }

    public androidx.car.app.model.CarText getSubtitle() {
        return this.mSubtitle;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public java.lang.String toString() {
        return "[id: " + this.mIdentifier + ", title: " + androidx.car.app.model.CarText.toShortString(this.mTitle) + ", subtitle: " + androidx.car.app.model.CarText.toShortString(this.mSubtitle) + ", pendingIntent: " + this.mAction + ", icon: " + this.mIcon + "]";
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.suggestion.model.Suggestion)) {
            return false;
        }
        androidx.car.app.suggestion.model.Suggestion suggestion = (androidx.car.app.suggestion.model.Suggestion) obj;
        return java.util.Objects.equals(this.mIdentifier, suggestion.mIdentifier) && java.util.Objects.equals(this.mTitle, suggestion.mTitle) && java.util.Objects.equals(this.mSubtitle, suggestion.mSubtitle) && java.util.Objects.equals(this.mAction, suggestion.mAction) && java.util.Objects.equals(this.mIcon, suggestion.mIcon);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mIdentifier, this.mTitle, this.mSubtitle, this.mIcon, this.mAction);
    }

    Suggestion(androidx.car.app.suggestion.model.Suggestion.Builder builder) {
        this.mIdentifier = (java.lang.String) java.util.Objects.requireNonNull(builder.mId);
        this.mTitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(builder.mTitle);
        this.mSubtitle = builder.mSubtitle;
        this.mIcon = builder.mIcon;
        this.mAction = (android.app.PendingIntent) java.util.Objects.requireNonNull(builder.mAction);
    }

    private Suggestion() {
        this.mIdentifier = "";
        this.mTitle = androidx.car.app.model.CarText.create("");
        this.mSubtitle = null;
        this.mIcon = null;
        this.mAction = null;
    }

    public static final class Builder {
        android.app.PendingIntent mAction;
        androidx.car.app.model.CarIcon mIcon;
        java.lang.String mId;
        androidx.car.app.model.CarText mSubtitle;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.suggestion.model.Suggestion.Builder setIdentifier(java.lang.String str) {
            this.mId = (java.lang.String) java.util.Objects.requireNonNull(str);
            return this;
        }

        public androidx.car.app.suggestion.model.Suggestion.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.suggestion.model.Suggestion.Builder setSubtitle(java.lang.CharSequence charSequence) {
            this.mSubtitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.suggestion.model.Suggestion.Builder setAction(android.app.PendingIntent pendingIntent) {
            this.mAction = (android.app.PendingIntent) java.util.Objects.requireNonNull(pendingIntent);
            return this;
        }

        public androidx.car.app.suggestion.model.Suggestion.Builder setIcon(androidx.car.app.model.CarIcon carIcon) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mIcon = carIcon;
            return this;
        }

        public androidx.car.app.suggestion.model.Suggestion build() {
            if (this.mId == null) {
                throw new java.lang.IllegalStateException("Identifier is a required field");
            }
            androidx.car.app.model.CarText carText = this.mTitle;
            if (carText == null || carText.isEmpty()) {
                throw new java.lang.IllegalStateException("Title is a required field");
            }
            if (this.mAction == null) {
                throw new java.lang.IllegalStateException("Action is a required field");
            }
            return new androidx.car.app.suggestion.model.Suggestion(this);
        }
    }
}
