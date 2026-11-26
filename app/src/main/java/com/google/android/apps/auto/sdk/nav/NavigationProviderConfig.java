package com.google.android.apps.auto.sdk.nav;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationProviderConfig extends com.google.android.apps.auto.sdk.a {
    public static final android.os.Parcelable.Creator<com.google.android.apps.auto.sdk.nav.NavigationProviderConfig> CREATOR = new com.google.android.apps.auto.sdk.b(com.google.android.apps.auto.sdk.nav.NavigationProviderConfig.class);
    private int a;
    private int b;

    public NavigationProviderConfig() {
    }

    public NavigationProviderConfig(int i, int i2) throws java.lang.IllegalArgumentException {
        if (i > i2) {
            throw new java.lang.IllegalArgumentException("Min version was greater than max version. Min version must be less than max version");
        }
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("Min version was <= 0. Min version must be > 0");
        }
        this.a = i;
        this.b = i2;
    }

    public int getMaxVersion() {
        return this.b;
    }

    public int getMinVersion() {
        return this.a;
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void readFromBundle(android.os.Bundle bundle) {
        this.a = bundle.getInt("MIN_VERSION");
        this.b = bundle.getInt("MAX_VERSION");
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void writeToBundle(android.os.Bundle bundle) {
        bundle.putInt("MIN_VERSION", this.a);
        bundle.putInt("MAX_VERSION", this.b);
    }
}
