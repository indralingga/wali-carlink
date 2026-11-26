package com.google.android.apps.auto.sdk.nav.suggestion;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationSuggestion extends com.google.android.apps.auto.sdk.a {
    public static final android.os.Parcelable.Creator<com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion> CREATOR = new com.google.android.apps.auto.sdk.b(com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.class);
    private android.content.Intent a;
    private java.lang.CharSequence b;
    private java.lang.CharSequence c;
    private java.lang.CharSequence d;
    private java.lang.CharSequence e;
    private int f;
    private double g = Double.MAX_VALUE;
    private double h = Double.MAX_VALUE;
    private int i;
    private com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng[] j;

    public static class Builder {
        private com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion a = new com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion();

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion build() {
            if (this.a.a == null) {
                throw new java.lang.IllegalArgumentException("Failed to provide navigation intent");
            }
            if (this.a.d == null && this.a.b == null) {
                throw new java.lang.IllegalArgumentException("Failed to provide address and destination name. Must provide either  address or name.");
            }
            return this.a;
        }

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.Builder setAddress(java.lang.CharSequence charSequence) {
            this.a.d = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.Builder setFormattedTimeToDestination(java.lang.CharSequence charSequence) {
            this.a.e = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.Builder setLatLng(double d, double d2) throws java.lang.IllegalArgumentException {
            if (d > 90.0d || d < -90.0d) {
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(48).append("Invalid latitude value: ").append(d).toString());
            }
            if (d2 > 180.0d || d2 < -180.0d) {
                throw new java.lang.IllegalArgumentException(new java.lang.StringBuilder(49).append("Invalid longitude value: ").append(d2).toString());
            }
            this.a.g = d;
            this.a.h = d2;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.Builder setName(java.lang.CharSequence charSequence) {
            this.a.b = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.Builder setNavigationIntent(android.content.Intent intent) {
            this.a.a = intent;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.Builder setRoute(java.lang.CharSequence charSequence) {
            this.a.c = charSequence;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.Builder setSecondsToDestination(int i) {
            this.a.f = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.Builder setTraffic(int i) throws java.lang.IllegalArgumentException {
            if (i != 1 && i != 2 && i != 3 && i != 0) {
                throw new java.lang.IllegalArgumentException("Traffic must be one of [Traffic.LIGHT, Traffic.MEDIUM, Traffic.HEAVY, Traffic.UNKNOWN]");
            }
            this.a.i = i;
            return this;
        }

        public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.Builder setWaypoints(com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng[] latLngArr) {
            this.a.j = latLngArr;
            return this;
        }
    }

    public static class LatLng {
        private double a;
        private double b;

        public LatLng(double d, double d2) {
            this.a = d;
            this.b = d2;
        }

        public double getLat() {
            return this.a;
        }

        public double getLng() {
            return this.b;
        }
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Traffic {
        public static final int HEAVY = 3;
        public static final int LIGHT = 1;
        public static final int MEDIUM = 2;
        public static final int UNKNOWN = 0;
    }

    public java.lang.CharSequence getAddress() {
        return this.d;
    }

    public java.lang.CharSequence getFormattedTimeToDestination() {
        return this.e;
    }

    public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng getLatLng() {
        return new com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng(this.g, this.h);
    }

    public java.lang.CharSequence getName() {
        return this.b;
    }

    public android.content.Intent getNavigationIntent() {
        return this.a;
    }

    public java.lang.CharSequence getRoute() {
        return this.c;
    }

    public int getSecondsToDestination() {
        return this.f;
    }

    public int getTraffic() {
        return this.i;
    }

    public com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng[] getWaypoints() {
        return this.j;
    }

    public boolean hasLatLng() {
        return (this.g == Double.MAX_VALUE || this.h == Double.MAX_VALUE) ? false : true;
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void readFromBundle(android.os.Bundle bundle) {
        com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng[] latLngArr;
        this.b = bundle.getCharSequence(androidx.autofill.HintConstants.AUTOFILL_HINT_NAME);
        this.c = bundle.getCharSequence("route");
        this.a = (android.content.Intent) bundle.getParcelable("intent");
        this.d = bundle.getCharSequence("address");
        this.g = bundle.getDouble("lat");
        this.h = bundle.getDouble("lng");
        this.f = bundle.getInt("sec_to_dest");
        this.e = bundle.getCharSequence("formatted_tta");
        double[] doubleArray = bundle.getDoubleArray("waypoints");
        if (doubleArray == null) {
            latLngArr = null;
        } else {
            com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng[] latLngArr2 = new com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng[doubleArray.length / 2];
            for (int i = 0; i < doubleArray.length / 2; i++) {
                int i2 = i * 2;
                latLngArr2[i] = new com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng(doubleArray[i2], doubleArray[i2 + 1]);
            }
            latLngArr = latLngArr2;
        }
        this.j = latLngArr;
        this.i = bundle.getInt("traffic");
    }

    @Override // com.google.android.apps.auto.sdk.a
    protected void writeToBundle(android.os.Bundle bundle) {
        double[] dArr;
        bundle.putCharSequence(androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, this.b);
        bundle.putCharSequence("route", this.c);
        bundle.putParcelable("intent", this.a);
        bundle.putCharSequence("address", this.d);
        bundle.putDouble("lat", this.g);
        bundle.putDouble("lng", this.h);
        bundle.putCharSequence("formatted_tta", this.e);
        bundle.putInt("sec_to_dest", this.f);
        com.google.android.apps.auto.sdk.nav.suggestion.NavigationSuggestion.LatLng[] latLngArr = this.j;
        if (latLngArr == null) {
            dArr = null;
        } else {
            double[] dArr2 = new double[latLngArr.length << 1];
            for (int i = 0; i < latLngArr.length; i++) {
                int i2 = i * 2;
                dArr2[i2] = latLngArr[i].getLat();
                dArr2[i2 + 1] = latLngArr[i].getLng();
            }
            dArr = dArr2;
        }
        bundle.putDoubleArray("waypoints", dArr);
        bundle.putInt("traffic", this.i);
    }
}
