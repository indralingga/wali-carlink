package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.google.android.a.bgizmo implements com.google.android.apps.auto.sdk.nav.c {
    final /* synthetic */ com.google.android.apps.auto.sdk.nav.NavigationProviderService a;

    public d() {
        attachInterface(this, "com.google.android.apps.auto.sdk.nav.INavigationProvider");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    d(com.google.android.apps.auto.sdk.nav.NavigationProviderService navigationProviderService) {
        this();
        this.a = navigationProviderService;
    }

    private <T> T a(com.google.android.apps.auto.sdk.nav.e<T> eVar) {
        if (eVar != null && e()) {
            return eVar.a();
        }
        return null;
    }

    private boolean e() {
        synchronized (this.a) {
            if (this.a.a != null) {
                return true;
            }
            if (android.util.Log.isLoggable("GH.NavProviderService", 5)) {
                android.util.Log.w("GH.NavProviderService", "Navigation client is not yet registered. Call registerClient() first");
            }
            return false;
        }
    }

    @Override // com.google.android.apps.auto.sdk.nav.c
    public com.google.android.apps.auto.sdk.nav.NavigationProviderConfig a() throws android.os.RemoteException {
        return new com.google.android.apps.auto.sdk.nav.NavigationProviderConfig(this.a.getMinSupportedVersion(), this.a.getMaxSupportedVersion());
    }

    @Override // com.google.android.apps.auto.sdk.nav.c
    public void a(com.google.android.apps.auto.sdk.nav.ClientMode clientMode) throws android.os.RemoteException {
        if (e()) {
            this.a.b.a(new com.google.android.apps.auto.sdk.nav.f(this, clientMode));
        }
    }

    @Override // com.google.android.apps.auto.sdk.nav.c
    public void a(com.google.android.apps.auto.sdk.nav.NavigationClientConfig navigationClientConfig) throws android.os.RemoteException {
        synchronized (this.a) {
            this.a.a = navigationClientConfig;
            java.util.ArrayList arrayList = new java.util.ArrayList();
            arrayList.add(this.a.getNavigationStateManager());
            arrayList.add(this.a.getNavigationSuggestionManager());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                java.lang.Object obj = arrayList.get(i);
                i++;
                com.google.android.apps.auto.sdk.nav.e eVar = (com.google.android.apps.auto.sdk.nav.e) obj;
                if (eVar != null) {
                    eVar.a(navigationClientConfig);
                }
            }
        }
    }

    @Override // com.google.android.apps.auto.sdk.nav.c
    public void b() throws android.os.RemoteException {
        if (e()) {
            this.a.b.a(new com.google.android.apps.auto.sdk.nav.g(this));
        }
    }

    @Override // com.google.android.apps.auto.sdk.nav.c
    public com.google.android.apps.auto.sdk.nav.state.c c() throws android.os.RemoteException {
        return (com.google.android.apps.auto.sdk.nav.state.c) a(this.a.getNavigationStateManager());
    }

    @Override // com.google.android.apps.auto.sdk.nav.c
    public com.google.android.apps.auto.sdk.nav.suggestion.c d() throws android.os.RemoteException {
        return (com.google.android.apps.auto.sdk.nav.suggestion.c) a(this.a.getNavigationSuggestionManager());
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, android.os.Parcel parcel, android.os.Parcel parcel2, int i2) throws android.os.RemoteException {
        android.os.IInterface iInterfaceC;
        if (a(i, parcel, parcel2, i2)) {
            return true;
        }
        switch (i) {
            case 1:
                com.google.android.apps.auto.sdk.nav.NavigationProviderConfig navigationProviderConfigA = a();
                parcel2.writeNoException();
                com.google.android.a.cgizmo.b(parcel2, navigationProviderConfigA);
                return true;
            case 2:
                a((com.google.android.apps.auto.sdk.nav.NavigationClientConfig) com.google.android.a.cgizmo.a(parcel, com.google.android.apps.auto.sdk.nav.NavigationClientConfig.CREATOR));
                parcel2.writeNoException();
                return true;
            case 3:
                a((com.google.android.apps.auto.sdk.nav.ClientMode) com.google.android.a.cgizmo.a(parcel, com.google.android.apps.auto.sdk.nav.ClientMode.CREATOR));
                return true;
            case 4:
                b();
                parcel2.writeNoException();
                return true;
            case 5:
                iInterfaceC = c();
                parcel2.writeNoException();
                com.google.android.a.cgizmo.a(parcel2, iInterfaceC);
                return true;
            case 6:
                iInterfaceC = d();
                parcel2.writeNoException();
                com.google.android.a.cgizmo.a(parcel2, iInterfaceC);
                return true;
            default:
                return false;
        }
    }
}
