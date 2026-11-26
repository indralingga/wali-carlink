package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends com.google.android.a.bgizmo implements com.google.android.apps.auto.sdk.k {
    public l() {
        attachInterface(this, "com.google.android.apps.auto.sdk.IMenuAdapter");
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, android.os.Parcel parcel, android.os.Parcel parcel2, int i2) throws android.os.RemoteException {
        if (a(i, parcel, parcel2, i2)) {
            return true;
        }
        switch (i) {
            case 1:
                int iA = a();
                parcel2.writeNoException();
                parcel2.writeInt(iA);
                return true;
            case 2:
                com.google.android.apps.auto.sdk.MenuItem menuItemA = a(parcel.readInt());
                parcel2.writeNoException();
                com.google.android.a.cgizmo.b(parcel2, menuItemA);
                return true;
            case 3:
                a((com.google.android.apps.auto.sdk.MenuItem) com.google.android.a.cgizmo.a(parcel, com.google.android.apps.auto.sdk.MenuItem.CREATOR));
                parcel2.writeNoException();
                return true;
            case 4:
                boolean zB = b();
                parcel2.writeNoException();
                com.google.android.a.cgizmo.a(parcel2, zB);
                return true;
            case 5:
                c();
                parcel2.writeNoException();
                return true;
            case 6:
                d();
                parcel2.writeNoException();
                return true;
            case 7:
                e();
                parcel2.writeNoException();
                return true;
            case 8:
                java.lang.String strF = f();
                parcel2.writeNoException();
                parcel2.writeString(strF);
                return true;
            case 9:
                a((android.os.Bundle) com.google.android.a.cgizmo.a(parcel, android.os.Bundle.CREATOR));
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
