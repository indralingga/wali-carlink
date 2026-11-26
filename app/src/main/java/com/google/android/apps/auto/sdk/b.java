package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class b<T extends com.google.android.apps.auto.sdk.a> implements android.os.Parcelable.Creator<T> {
    private java.lang.Class<T> a;

    public b(java.lang.Class<T> cls) {
        this.a = cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.Parcelable.Creator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public T createFromParcel(android.os.Parcel parcel) {
        T tNewInstance;
        try {
            tNewInstance = this.a.newInstance();
            try {
                tNewInstance.readFromBundle(parcel.readBundle(this.a.getClassLoader()));
                return tNewInstance;
            } catch (java.lang.Exception e) {
                e = e;
                java.lang.String strValueOf = java.lang.String.valueOf(this.a.getSimpleName());
                android.util.Log.e("CSL.AbstractBundleable", strValueOf.length() != 0 ? "Failed to instantiate ".concat(strValueOf) : new java.lang.String("Failed to instantiate "), e);
                return tNewInstance;
            }
        } catch (java.lang.Exception e2) {
            e = e2;
            tNewInstance = null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ java.lang.Object[] newArray(int i) {
        return (com.google.android.apps.auto.sdk.a[]) java.lang.reflect.Array.newInstance((java.lang.Class<?>) this.a, i);
    }
}
