package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends com.google.android.a.agizmo implements com.google.android.apps.auto.sdk.q {
    s(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.apps.auto.sdk.ISearchController");
    }

    @Override // com.google.android.apps.auto.sdk.q
    public final void a() throws android.os.RemoteException {
        b(1, a_());
    }

    @Override // com.google.android.apps.auto.sdk.q
    public final void a(com.google.android.apps.auto.sdk.o oVar) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        com.google.android.a.cgizmo.a(parcelA_, oVar);
        b(5, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.q
    public final void a(java.lang.CharSequence charSequence) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        com.google.android.a.cgizmo.a(parcelA_, charSequence);
        b(4, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.q
    public final void a(java.lang.String str) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        parcelA_.writeString(str);
        b(7, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.q
    public final void a(java.util.List<com.google.android.apps.auto.sdk.SearchItem> list) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        parcelA_.writeTypedList(list);
        b(3, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.q
    public final void b() throws android.os.RemoteException {
        b(2, a_());
    }

    @Override // com.google.android.apps.auto.sdk.q
    public final void c() throws android.os.RemoteException {
        b(6, a_());
    }
}
