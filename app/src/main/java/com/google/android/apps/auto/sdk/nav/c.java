package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
public interface c extends android.os.IInterface {
    com.google.android.apps.auto.sdk.nav.NavigationProviderConfig a() throws android.os.RemoteException;

    void a(com.google.android.apps.auto.sdk.nav.ClientMode clientMode) throws android.os.RemoteException;

    void a(com.google.android.apps.auto.sdk.nav.NavigationClientConfig navigationClientConfig) throws android.os.RemoteException;

    void b() throws android.os.RemoteException;

    com.google.android.apps.auto.sdk.nav.state.c c() throws android.os.RemoteException;

    com.google.android.apps.auto.sdk.nav.suggestion.c d() throws android.os.RemoteException;
}
