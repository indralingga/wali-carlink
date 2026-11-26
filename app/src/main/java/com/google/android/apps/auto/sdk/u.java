package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends com.google.android.a.agizmo implements com.google.android.apps.auto.sdk.t {
    u(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.apps.auto.sdk.IStatusBarController");
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void a(float f) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        parcelA_.writeFloat(f);
        b(17, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void a(int i) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        parcelA_.writeInt(i);
        b(13, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void a(java.lang.CharSequence charSequence) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        com.google.android.a.cgizmo.a(parcelA_, charSequence);
        b(1, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final boolean a() throws android.os.RemoteException {
        android.os.Parcel parcelA = a(2, a_());
        boolean zA = com.google.android.a.cgizmo.a(parcelA);
        parcelA.recycle();
        return zA;
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void b() throws android.os.RemoteException {
        b(3, a_());
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void b(int i) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        parcelA_.writeInt(i);
        b(16, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void c() throws android.os.RemoteException {
        b(4, a_());
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void d() throws android.os.RemoteException {
        b(5, a_());
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void e() throws android.os.RemoteException {
        b(6, a_());
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void f() throws android.os.RemoteException {
        b(7, a_());
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void g() throws android.os.RemoteException {
        b(8, a_());
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void h() throws android.os.RemoteException {
        b(9, a_());
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void i() throws android.os.RemoteException {
        b(10, a_());
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void j() throws android.os.RemoteException {
        b(11, a_());
    }

    @Override // com.google.android.apps.auto.sdk.t
    public final void k() throws android.os.RemoteException {
        b(12, a_());
    }
}
