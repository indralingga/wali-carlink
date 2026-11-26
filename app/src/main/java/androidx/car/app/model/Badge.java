package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(7)
public class Badge {
    private final androidx.car.app.model.CarColor mBackgroundColor;
    private final boolean mHasDot;
    private final androidx.car.app.model.CarIcon mIcon;

    public androidx.car.app.model.CarColor getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public androidx.car.app.model.CarIcon getIcon() {
        return this.mIcon;
    }

    public boolean hasDot() {
        return this.mHasDot;
    }

    public java.lang.String toString() {
        return "[hasDot: " + this.mHasDot + ", backgroundColor: " + this.mBackgroundColor + ", icon: " + this.mIcon + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Boolean.valueOf(this.mHasDot), this.mBackgroundColor, this.mIcon);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.Badge)) {
            return false;
        }
        androidx.car.app.model.Badge badge = (androidx.car.app.model.Badge) obj;
        return this.mHasDot == badge.mHasDot && java.util.Objects.equals(this.mBackgroundColor, badge.mBackgroundColor) && java.util.Objects.equals(this.mIcon, badge.mIcon);
    }

    Badge(androidx.car.app.model.Badge.Builder builder) {
        this.mHasDot = builder.mHasDot;
        this.mBackgroundColor = builder.mBackgroundColor;
        this.mIcon = builder.mIcon;
    }

    private Badge() {
        this.mHasDot = false;
        this.mBackgroundColor = null;
        this.mIcon = null;
    }

    public static final class Builder {
        androidx.car.app.model.CarColor mBackgroundColor;
        boolean mHasDot;
        androidx.car.app.model.CarIcon mIcon;

        public androidx.car.app.model.Badge.Builder setBackgroundColor(androidx.car.app.model.CarColor carColor) {
            this.mBackgroundColor = carColor;
            return this;
        }

        public androidx.car.app.model.Badge.Builder setHasDot(boolean z) {
            this.mHasDot = z;
            return this;
        }

        public androidx.car.app.model.Badge.Builder setIcon(androidx.car.app.model.CarIcon carIcon) {
            this.mIcon = carIcon;
            return this;
        }

        public androidx.car.app.model.Badge build() {
            boolean z = this.mHasDot;
            if (!z && this.mIcon == null) {
                throw new java.lang.IllegalStateException("A badge must have a dot or an icon set");
            }
            if (!z && this.mBackgroundColor != null) {
                throw new java.lang.IllegalStateException("The dot must be enabled to set the background color.");
            }
            return new androidx.car.app.model.Badge(this);
        }
    }
}
