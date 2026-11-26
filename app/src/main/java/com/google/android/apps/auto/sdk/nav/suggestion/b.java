package com.google.android.apps.auto.sdk.nav.suggestion;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.google.android.a.agizmo implements com.google.android.apps.auto.sdk.nav.suggestion.a {
    b(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.apps.auto.sdk.nav.suggestion.INavigationSuggestionCallback");
    }

    @Override // com.google.android.apps.auto.sdk.nav.suggestion.a
    public final void a(com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion[] navigationSuggestionArr) throws android.os.RemoteException {
        android.os.Parcel parcelA_ = a_();
        parcelA_.writeTypedArray(navigationSuggestionArr, 0);
        c(1, parcelA_);
    }
}
