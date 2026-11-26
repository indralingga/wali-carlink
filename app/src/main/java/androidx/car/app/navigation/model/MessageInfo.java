package androidx.car.app.navigation.model;

/* JADX INFO: loaded from: classes.dex */
public final class MessageInfo implements androidx.car.app.navigation.model.NavigationTemplate.NavigationInfo {
    private final androidx.car.app.model.CarIcon mImage;
    private final androidx.car.app.model.CarText mText;
    private final androidx.car.app.model.CarText mTitle;

    public androidx.car.app.model.CarIcon getImage() {
        return this.mImage;
    }

    public androidx.car.app.model.CarText getText() {
        return this.mText;
    }

    public androidx.car.app.model.CarText getTitle() {
        return this.mTitle;
    }

    public java.lang.String toString() {
        return "MessageInfo";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mTitle, this.mText, this.mImage);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.navigation.model.MessageInfo)) {
            return false;
        }
        androidx.car.app.navigation.model.MessageInfo messageInfo = (androidx.car.app.navigation.model.MessageInfo) obj;
        return java.util.Objects.equals(this.mTitle, messageInfo.mTitle) && java.util.Objects.equals(this.mText, messageInfo.mText) && java.util.Objects.equals(this.mImage, messageInfo.mImage);
    }

    MessageInfo(androidx.car.app.navigation.model.MessageInfo.Builder builder) {
        this.mTitle = builder.mTitle;
        this.mText = builder.mText;
        this.mImage = builder.mImage;
    }

    private MessageInfo() {
        this.mTitle = null;
        this.mText = null;
        this.mImage = null;
    }

    public static final class Builder {
        androidx.car.app.model.CarIcon mImage;
        androidx.car.app.model.CarText mText;
        androidx.car.app.model.CarText mTitle;

        public androidx.car.app.navigation.model.MessageInfo.Builder setTitle(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
            return this;
        }

        public androidx.car.app.navigation.model.MessageInfo.Builder setText(java.lang.CharSequence charSequence) {
            this.mText = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mText);
            return this;
        }

        public androidx.car.app.navigation.model.MessageInfo.Builder setText(androidx.car.app.model.CarText carText) {
            this.mText = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mText);
            return this;
        }

        public androidx.car.app.navigation.model.MessageInfo.Builder setImage(androidx.car.app.model.CarIcon carIcon) {
            androidx.car.app.model.constraints.CarIconConstraints.DEFAULT.validateOrThrow((androidx.car.app.model.CarIcon) java.util.Objects.requireNonNull(carIcon));
            this.mImage = carIcon;
            return this;
        }

        public androidx.car.app.navigation.model.MessageInfo build() {
            return new androidx.car.app.navigation.model.MessageInfo(this);
        }

        public Builder(java.lang.CharSequence charSequence) {
            this.mTitle = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            androidx.car.app.model.constraints.CarTextConstraints.TEXT_ONLY.validateOrThrow(this.mTitle);
        }

        public Builder(androidx.car.app.model.CarText carText) {
            this.mTitle = (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(carText);
        }
    }
}
