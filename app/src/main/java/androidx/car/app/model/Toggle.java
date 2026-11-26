package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class Toggle {
    private final boolean mIsChecked;
    private final boolean mIsEnabled;
    private final androidx.car.app.model.OnCheckedChangeDelegate mOnCheckedChangeDelegate;

    public interface OnCheckedChangeListener {
        void onCheckedChange(boolean z);
    }

    public boolean isChecked() {
        return this.mIsChecked;
    }

    @androidx.car.app.annotations.RequiresCarApi(5)
    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public androidx.car.app.model.OnCheckedChangeDelegate getOnCheckedChangeDelegate() {
        return (androidx.car.app.model.OnCheckedChangeDelegate) java.util.Objects.requireNonNull(this.mOnCheckedChangeDelegate);
    }

    public java.lang.String toString() {
        return "[ isChecked: " + this.mIsChecked + ", isEnabled: " + this.mIsEnabled + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Boolean.valueOf(this.mIsChecked), java.lang.Boolean.valueOf(this.mIsEnabled));
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.Toggle)) {
            return false;
        }
        androidx.car.app.model.Toggle toggle = (androidx.car.app.model.Toggle) obj;
        return this.mIsChecked == toggle.mIsChecked && this.mIsEnabled == toggle.mIsEnabled;
    }

    Toggle(androidx.car.app.model.Toggle.Builder builder) {
        this.mIsChecked = builder.mIsChecked;
        this.mIsEnabled = builder.mIsEnabled;
        this.mOnCheckedChangeDelegate = builder.mOnCheckedChangeDelegate;
    }

    private Toggle() {
        this.mOnCheckedChangeDelegate = null;
        this.mIsChecked = false;
        this.mIsEnabled = true;
    }

    public static final class Builder {
        boolean mIsChecked;
        boolean mIsEnabled = true;
        androidx.car.app.model.OnCheckedChangeDelegate mOnCheckedChangeDelegate;

        public androidx.car.app.model.Toggle.Builder setChecked(boolean z) {
            this.mIsChecked = z;
            return this;
        }

        @androidx.car.app.annotations.RequiresCarApi(5)
        public androidx.car.app.model.Toggle.Builder setEnabled(boolean z) {
            this.mIsEnabled = z;
            return this;
        }

        public androidx.car.app.model.Toggle build() {
            return new androidx.car.app.model.Toggle(this);
        }

        public Builder(androidx.car.app.model.Toggle.OnCheckedChangeListener onCheckedChangeListener) {
            this.mOnCheckedChangeDelegate = androidx.car.app.model.OnCheckedChangeDelegateImpl.create(onCheckedChangeListener);
        }
    }
}
