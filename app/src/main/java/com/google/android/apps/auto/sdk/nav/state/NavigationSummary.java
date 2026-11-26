package com.google.android.apps.auto.sdk.nav.state;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationSummary extends com.google.android.apps.auto.sdk.a {
    public static final android.os.Parcelable.Creator<com.google.android.apps.auto.sdk.nav.state.NavigationSummary> CREATOR = new com.google.android.apps.auto.sdk.b(com.google.android.apps.auto.sdk.nav.state.NavigationSummary.class);
    private int a;
    private int c = -1;
    private java.lang.CharSequence b = "";

    public static class Builder {
        private com.google.android.apps.auto.sdk.nav.state.NavigationSummary a = new com.google.android.apps.auto.sdk.nav.state.NavigationSummary();

        public com.google.android.apps.auto.sdk.nav.state.NavigationSummary build() {
            return this.a;
        }

        public com.google.android.apps.auto.sdk.nav.state.NavigationSummary.Builder setFormattedDestinationEta(java.lang.CharSequence charSequence) {
            this.a.b = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.NavigationSummary.Builder setNavigationStatus(int i) throws java.lang.IllegalArgumentException {
            if (i != 2 && i != 1 && i != 4 && i != 3) {
                throw new java.lang.IllegalArgumentException("Invalid navigation status value");
            }
            this.a.a = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.state.NavigationSummary.Builder setSecondsToDestination(int i) {
            this.a.c = i;
            return this;
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface NavigationStatus {
        public static final int NAVIGATING = 1;
        public static final int PAUSING = 4;
        public static final int RESUMING = 3;
        public static final int STOPPED = 2;
        public static final int UNKNOWN = 0;
    }

    public java.lang.CharSequence getFormattedDestinationEta() {
        return this.b;
    }

    public int getNavigationStatus() {
        return this.a;
    }

    public int getSecondsToDestination() {
        return this.c;
    }

    public boolean hasSecondsToDestination() {
        return this.c != -1;
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void readFromBundle(android.os.Bundle bundle) {
        this.b = bundle.getCharSequence("formatted_eta", "");
        this.c = bundle.getInt("sec_to_dest", -1);
        this.a = bundle.getInt("nav_status");
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void writeToBundle(android.os.Bundle bundle) {
        bundle.putCharSequence("formatted_eta", this.b);
        bundle.putInt("sec_to_dest", this.c);
        bundle.putInt("nav_status", this.a);
    }
}
