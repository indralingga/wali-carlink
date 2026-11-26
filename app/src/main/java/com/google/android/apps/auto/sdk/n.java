package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends com.google.android.a.agizmo implements com.google.android.apps.auto.sdk.m {
    n(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.apps.auto.sdk.IMenuController");
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void a() throws android.os.RemoteException {
        b(2, a_());
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void a(int i) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        parcelA_.writeInt(i);
        b(3, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void a(com.google.android.apps.auto.sdk.k kVar) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        com.google.android.a.cgizmo.a(parcelA_, kVar);
        b(1, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void a(java.util.List<com.google.android.apps.auto.sdk.AlphaJumpKeyItem> list) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        parcelA_.writeTypedList(list);
        b(10, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void b() throws android.os.RemoteException {
        b(4, a_());
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void c() throws android.os.RemoteException {
        b(5, a_());
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void d() throws android.os.RemoteException {
        b(6, a_());
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void e() throws android.os.RemoteException {
        b(7, a_());
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void f() throws android.os.RemoteException {
        b(8, a_());
    }

    @Override // com.google.android.apps.auto.sdk.m
    public final void g() throws android.os.RemoteException {
        b(9, a_());
    }
}
