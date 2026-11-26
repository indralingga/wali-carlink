package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class RegisterClimateStateRequest {
    static final java.util.Set<java.lang.Integer> ALL_FEATURES = java.util.Collections.unmodifiableSet(new java.util.HashSet(java.util.Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16)));
    private final java.util.List<androidx.car.app.hardware.climate.CarClimateFeature> mRequestFeatures;

    public java.util.List<androidx.car.app.hardware.climate.CarClimateFeature> getClimateRegisterFeatures() {
        return this.mRequestFeatures;
    }

    RegisterClimateStateRequest(androidx.car.app.hardware.climate.RegisterClimateStateRequest.Builder builder) {
        if (builder.mRegisterAllFeatures) {
            this.mRequestFeatures = java.util.Collections.unmodifiableList(constructAllFeatures());
        } else {
            this.mRequestFeatures = java.util.Collections.unmodifiableList(builder.mFeatures);
        }
    }

    public java.lang.String toString() {
        return "RegisterClimateStateRequest{mRequestFeatures=" + this.mRequestFeatures + '}';
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return java.util.Objects.equals(this.mRequestFeatures, ((androidx.car.app.hardware.climate.RegisterClimateStateRequest) obj).mRequestFeatures);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mRequestFeatures);
    }

    private java.util.List<androidx.car.app.hardware.climate.CarClimateFeature> constructAllFeatures() {
        java.util.Set<java.lang.Integer> set = ALL_FEATURES;
        java.util.ArrayList arrayList = new java.util.ArrayList(set.size());
        java.util.Iterator<java.lang.Integer> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(new androidx.car.app.hardware.climate.CarClimateFeature.Builder(it.next().intValue()).build());
        }
        return arrayList;
    }

    public static final class Builder {
        java.util.List<androidx.car.app.hardware.climate.CarClimateFeature> mFeatures = new java.util.ArrayList();
        final boolean mRegisterAllFeatures;

        public Builder(boolean z) {
            this.mRegisterAllFeatures = z;
        }

        public androidx.car.app.hardware.climate.RegisterClimateStateRequest.Builder addClimateRegisterFeatures(androidx.car.app.hardware.climate.CarClimateFeature... carClimateFeatureArr) {
            for (androidx.car.app.hardware.climate.CarClimateFeature carClimateFeature : carClimateFeatureArr) {
                if (!androidx.car.app.hardware.climate.RegisterClimateStateRequest.ALL_FEATURES.contains(java.lang.Integer.valueOf(carClimateFeature.getFeature()))) {
                    throw new java.lang.IllegalArgumentException("Invalid flag for registering climate request: " + carClimateFeature.getFeature());
                }
                this.mFeatures.add(carClimateFeature);
            }
            return this;
        }

        public androidx.car.app.hardware.climate.RegisterClimateStateRequest build() {
            return new androidx.car.app.hardware.climate.RegisterClimateStateRequest(this);
        }
    }
}
