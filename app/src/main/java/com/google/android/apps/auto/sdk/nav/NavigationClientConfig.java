package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationClientConfig extends com.google.android.apps.auto.sdk.a {
    public static final android.os.Parcelable.Creator<com.google.android.apps.auto.sdk.nav.NavigationClientConfig> CREATOR = new com.google.android.apps.auto.sdk.b(com.google.android.apps.auto.sdk.nav.NavigationClientConfig.class);
    private int a;

    public NavigationClientConfig() {
    }

    public NavigationClientConfig(int i) throws java.lang.IllegalArgumentException {
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(51).append("Invalid version. Must be > 0. Version = ").append(i).toString());
        }
        this.a = i;
    }

    public int getClientVersion() {
        return this.a;
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void readFromBundle(android.os.Bundle bundle) {
        this.a = bundle.getInt("version");
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void writeToBundle(android.os.Bundle bundle) {
        bundle.putInt("version", this.a);
    }
}
