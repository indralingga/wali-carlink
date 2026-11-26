package com.google.android.apps.auto.sdk.nav.state;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.google.android.a.agizmo implements com.google.android.apps.auto.sdk.nav.state.a {
    b(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.apps.auto.sdk.nav.state.INavigationStateCallback");
    }

    @Override // com.google.android.apps.auto.sdk.nav.state.a
    public final com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig a() throws android.os.RemoteException {
        android.os.Parcel parcelA = a(3, a_());
        com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig carInstrumentClusterConfig = (com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig) com.google.android.a.cgizmo.a(parcelA, com.google.android.apps.auto.sdk.nav.state.CarInstrumentClusterConfig.CREATOR);
        parcelA.recycle();
        return carInstrumentClusterConfig;
    }

    @Override // com.google.android.apps.auto.sdk.nav.state.a
    public final void a(com.google.android.apps.auto.sdk.nav.state.NavigationSummary navigationSummary) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        com.google.android.a.cgizmo.a(parcelA_, navigationSummary);
        c(1, parcelA_);
    }

    @Override // com.google.android.apps.auto.sdk.nav.state.a
    public final void a(com.google.android.apps.auto.sdk.nav.state.TurnEvent turnEvent) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        com.google.android.a.cgizmo.a(parcelA_, turnEvent);
        c(2, parcelA_);
    }
}
