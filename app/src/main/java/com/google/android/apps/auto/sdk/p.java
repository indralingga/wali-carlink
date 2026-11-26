package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends com.google.android.a.bgizmo implements com.google.android.apps.auto.sdk.o {
    public p() {
        attachInterface(this, "com.google.android.apps.auto.sdk.ISearchCallback");
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, android.os.Parcel parcel, android.os.Parcel parcel2, int i2) throws android.os.RemoteException {
        if (a(i, parcel, parcel2, i2)) {
            return true;
        }
        if (i == 1) {
            a();
        } else if (i == 2) {
            b();
        } else {
            if (i != 3) {
                if (i == 4) {
                    boolean zB = b(parcel.readString());
                    parcel2.writeNoException();
                    com.google.android.a.cgizmo.a(parcel2, zB);
                } else {
                    if (i != 5) {
                        return false;
                    }
                    a((com.google.android.apps.auto.sdk.SearchItem) com.google.android.a.cgizmo.a(parcel, com.google.android.apps.auto.sdk.SearchItem.CREATOR));
                }
                return true;
            }
            a(parcel.readString());
        }
        parcel2.writeNoException();
        return true;
    }
}
