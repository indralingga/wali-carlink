package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements android.os.Parcelable {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    protected abstract void readFromBundle(android.os.Bundle bundle);

    public java.lang.String toString() {
        android.os.Bundle bundle = new android.os.Bundle();
        writeToBundle(bundle);
        return bundle.toString();
    }

    protected abstract void writeToBundle(android.os.Bundle bundle);

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i) {
        android.os.Bundle bundle = new android.os.Bundle();
        writeToBundle(bundle);
        parcel.writeBundle(bundle);
    }
}
