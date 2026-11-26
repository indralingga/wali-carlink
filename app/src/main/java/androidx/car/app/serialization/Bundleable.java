package androidx.car.app.serialization;

/* JADX INFO: loaded from: classes.dex */
public final class Bundleable implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<androidx.car.app.serialization.Bundleable> CREATOR = new android.os.Parcelable.Creator<androidx.car.app.serialization.Bundleable>() { // from class: androidx.car.app.serialization.Bundleable.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public androidx.car.app.serialization.Bundleable createFromParcel(android.os.Parcel parcel) {
            return new androidx.car.app.serialization.Bundleable((android.os.Bundle) java.util.Objects.requireNonNull(parcel.readBundle(getClass().getClassLoader())));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public androidx.car.app.serialization.Bundleable[] newArray(int i) {
            return new androidx.car.app.serialization.Bundleable[i];
        }
    };
    private final android.os.Bundle mBundle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static androidx.car.app.serialization.Bundleable create(java.lang.Object obj) throws androidx.car.app.serialization.BundlerException {
        return new androidx.car.app.serialization.Bundleable(obj);
    }

    public java.lang.Object get() throws androidx.car.app.serialization.BundlerException {
        return androidx.car.app.serialization.Bundler.fromBundle(this.mBundle);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i) {
        parcel.writeBundle(this.mBundle);
    }

    private Bundleable(java.lang.Object obj) throws androidx.car.app.serialization.BundlerException {
        this.mBundle = androidx.car.app.serialization.Bundler.toBundle(obj);
    }

    Bundleable(android.os.Bundle bundle) {
        this.mBundle = bundle;
    }
}
