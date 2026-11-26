package com.google.android.apps.auto.sdk.nav.suggestion;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends com.google.android.a.bgizmo implements com.google.android.apps.auto.sdk.nav.suggestion.c {
    public d() {
        attachInterface(this, "com.google.android.apps.auto.sdk.nav.suggestion.INavigationSuggestionManager");
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, android.os.Parcel parcel, android.os.Parcel parcel2, int i2) throws android.os.RemoteException {
        com.google.android.apps.auto.sdk.nav.suggestion.a bVar;
        if (a(i, parcel, parcel2, i2)) {
            return true;
        }
        if (i == 1) {
            android.os.IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                bVar = null;
            } else {
                android.os.IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.apps.auto.sdk.nav.suggestion.INavigationSuggestionCallback");
                bVar = iInterfaceQueryLocalInterface instanceof com.google.android.apps.auto.sdk.nav.suggestion.a ? (com.google.android.apps.auto.sdk.nav.suggestion.a) iInterfaceQueryLocalInterface : new com.google.android.apps.auto.sdk.nav.suggestion.b(strongBinder);
            }
            a(bVar);
        } else if (i == 2) {
            a((com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion) com.google.android.a.cgizmo.a(parcel, com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.CREATOR));
        } else if (i == 3) {
            a();
        } else if (i == 4) {
            b();
        } else {
            if (i != 5) {
                return false;
            }
            b((com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion) com.google.android.a.cgizmo.a(parcel, com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.CREATOR));
        }
        return true;
    }
}
