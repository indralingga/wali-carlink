package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h extends com.google.android.a.bgizmo implements com.google.android.apps.auto.sdk.g {
    public h() {
        attachInterface(this, "com.google.android.apps.auto.sdk.IImeCallback");
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, android.os.Parcel parcel, android.os.Parcel parcel2, int i2) throws android.os.RemoteException {
        if (a(i, parcel, parcel2, i2)) {
            return true;
        }
        if (i == 1) {
            boolean zA = a();
            parcel2.writeNoException();
            com.google.android.a.cgizmo.a(parcel2, zA);
            return true;
        }
        if (i == 2) {
            b();
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return false;
        }
        c();
        parcel2.writeNoException();
        return true;
    }
}
