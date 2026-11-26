package com.google.android.apps.auto.sdk;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends com.google.android.a.agizmo implements com.google.android.apps.auto.sdk.i {
    j(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.apps.auto.sdk.IImeController");
    }

    @Override // com.google.android.apps.auto.sdk.i
    public final void a(com.google.android.apps.auto.sdk.g gVar) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        com.google.android.a.cgizmo.a(parcelA_, gVar);
        b(1, parcelA_);
    }
}
