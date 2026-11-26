package com.google.android.a;

/* JADX INFO: loaded from: classes2.dex */
public class bgizmo extends android.os.Binder implements android.os.IInterface {
    protected final boolean a(int i, android.os.Parcel parcel, android.os.Parcel parcel2, int i2) throws android.os.RemoteException {
        if (i > 16777215) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        parcel.enforceInterface(getInterfaceDescriptor());
        return false;
    }

    @Override // android.os.IInterface
    public android.os.IBinder asBinder() {
        return this;
    }
}
