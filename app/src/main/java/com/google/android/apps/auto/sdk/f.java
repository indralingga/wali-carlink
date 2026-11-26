package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends com.google.android.a.agizmo implements com.google.android.apps.auto.sdk.e {
    f(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.apps.auto.sdk.IDrawerController");
    }

    @Override // com.google.android.apps.auto.sdk.e
    public final void a(int i) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        parcelA_.writeInt(i);
        b(6, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.e
    public final void a(com.google.android.apps.auto.sdk.c cVar) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        com.google.android.a.cgizmo.a(parcelA_, cVar);
        b(5, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.e
    public final boolean a() throws android.os.RemoteException {
        android.os.Parcel parcelA = a(1, a_());
        boolean zA = com.google.android.a.cgizmo.a(parcelA);
        parcelA.recycle();
        return zA;
    }

    @Override // com.google.android.apps.auto.sdk.e
    public final boolean b() throws android.os.RemoteException {
        android.os.Parcel parcelA = a(2, a_());
        boolean zA = com.google.android.a.cgizmo.a(parcelA);
        parcelA.recycle();
        return zA;
    }

    @Override // com.google.android.apps.auto.sdk.e
    public final void c() throws android.os.RemoteException {
        b(3, a_());
    }

    @Override // com.google.android.apps.auto.sdk.e
    public final void d() throws android.os.RemoteException {
        b(4, a_());
    }
}
