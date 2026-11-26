package com.google.android.apps.auto.sdk.nav.state;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends com.google.android.a.bgizmo implements com.google.android.apps.auto.sdk.nav.state.c {
    public d() {
        attachInterface(this, "com.google.android.apps.auto.sdk.nav.state.INavigationStateManager");
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, android.os.Parcel parcel, android.os.Parcel parcel2, int i2) throws android.os.RemoteException {
        com.google.android.apps.auto.sdk.nav.state.a bVar;
        if (a(i, parcel, parcel2, i2)) {
            return true;
        }
        if (i != 1) {
            return false;
        }
        android.os.IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            bVar = null;
        } else {
            android.os.IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.apps.auto.sdk.nav.state.INavigationStateCallback");
            bVar = iInterfaceQueryLocalInterface instanceof com.google.android.apps.auto.sdk.nav.state.a ? (com.google.android.apps.auto.sdk.nav.state.a) iInterfaceQueryLocalInterface : new com.google.android.apps.auto.sdk.nav.state.b(strongBinder);
        }
        a(bVar);
        return true;
    }
}
