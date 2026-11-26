package com.google.android.a;

/* JADX INFO: loaded from: classes2.dex */
public class cgizmo {
    static {
        com.google.android.a.cgizmo.class.getClassLoader();
    }

    private cgizmo() {
    }

    public static <T extends android.os.Parcelable> T a(android.os.Parcel parcel, android.os.Parcelable.Creator<T> creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return creator.createFromParcel(parcel);
    }

    public static void a(android.os.Parcel parcel, android.os.IInterface iInterface) {
        parcel.writeStrongBinder(iInterface == null ? null : iInterface.asBinder());
    }

    public static void a(android.os.Parcel parcel, android.os.Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    public static void a(android.os.Parcel parcel, java.lang.CharSequence charSequence) {
        if (charSequence == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            android.text.TextUtils.writeToParcel(charSequence, parcel, 0);
        }
    }

    public static void a(android.os.Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    public static boolean a(android.os.Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static void b(android.os.Parcel parcel, android.os.Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 1);
        }
    }
}
