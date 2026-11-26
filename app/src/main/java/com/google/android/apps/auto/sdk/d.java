package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends com.google.android.a.bgizmo implements com.google.android.apps.auto.sdk.c {
    public d() {
        attachInterface(this, "com.google.android.apps.auto.sdk.IDrawerCallback");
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
        } else if (i == 3) {
            c();
        } else {
            if (i != 4) {
                return false;
            }
            d();
        }
        parcel2.writeNoException();
        return true;
    }
}
