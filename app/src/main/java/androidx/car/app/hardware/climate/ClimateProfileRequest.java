package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class ClimateProfileRequest {
    static final java.util.Set<java.lang.Integer> ALL_FEATURES = java.util.Collections.unmodifiableSet(new java.util.HashSet(java.util.Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17)));
    public static final int FEATURE_CABIN_TEMPERATURE = 4;
    public static final int FEATURE_CAR_ZONE_MAPPING = 17;
    public static final int FEATURE_FAN_DIRECTION = 6;
    public static final int FEATURE_FAN_SPEED = 5;
    public static final int FEATURE_HVAC_AC = 2;
    public static final int FEATURE_HVAC_AUTO_MODE = 12;
    public static final int FEATURE_HVAC_AUTO_RECIRCULATION = 11;
    public static final int FEATURE_HVAC_DEFROSTER = 14;
    public static final int FEATURE_HVAC_DUAL_MODE = 13;
    public static final int FEATURE_HVAC_ELECTRIC_DEFROSTER = 16;
    public static final int FEATURE_HVAC_MAX_AC = 3;
    public static final int FEATURE_HVAC_MAX_DEFROSTER = 15;
    public static final int FEATURE_HVAC_POWER = 1;
    public static final int FEATURE_HVAC_RECIRCULATION = 10;
    public static final int FEATURE_SEAT_TEMPERATURE_LEVEL = 7;
    public static final int FEATURE_SEAT_VENTILATION_LEVEL = 8;
    public static final int FEATURE_STEERING_WHEEL_HEAT = 9;
    private final java.util.List<androidx.car.app.hardware.climate.CarClimateFeature> mRequestFeatures;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ClimateProfileFeature {
    }

    public java.util.Set<java.lang.Integer> getAllClimateProfiles() {
        return ALL_FEATURES;
    }

    public java.util.List<androidx.car.app.hardware.climate.CarClimateFeature> getClimateProfileFeatures() {
        return this.mRequestFeatures;
    }

    ClimateProfileRequest(androidx.car.app.hardware.climate.ClimateProfileRequest.Builder builder) {
        if (builder.mAllProfiles) {
            this.mRequestFeatures = java.util.Collections.unmodifiableList(constructAllFeatures());
        } else {
            this.mRequestFeatures = java.util.Collections.unmodifiableList(builder.mFeatures);
        }
    }

    public java.lang.String toString() {
        return "ClimateProfileRequest{mRequestFeatures=" + this.mRequestFeatures + '}';
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return java.util.Objects.equals(this.mRequestFeatures, ((androidx.car.app.hardware.climate.ClimateProfileRequest) obj).mRequestFeatures);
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
        boolean mAllProfiles = false;
        java.util.List<androidx.car.app.hardware.climate.CarClimateFeature> mFeatures = new java.util.ArrayList();

        public androidx.car.app.hardware.climate.ClimateProfileRequest.Builder setAllClimateProfiles() {
            this.mAllProfiles = true;
            return this;
        }

        public androidx.car.app.hardware.climate.ClimateProfileRequest.Builder addClimateProfileFeatures(androidx.car.app.hardware.climate.CarClimateFeature... carClimateFeatureArr) {
            for (androidx.car.app.hardware.climate.CarClimateFeature carClimateFeature : carClimateFeatureArr) {
                int feature = carClimateFeature.getFeature();
                if (!androidx.car.app.hardware.climate.ClimateProfileRequest.ALL_FEATURES.contains(java.lang.Integer.valueOf(feature))) {
                    throw new java.lang.IllegalArgumentException("Invalid flag for climate profile request: " + feature);
                }
                if (this.mFeatures.contains(carClimateFeature)) {
                    throw new java.lang.IllegalArgumentException("Flag already registered in climate profile request: " + feature);
                }
                this.mFeatures.add(carClimateFeature);
            }
            return this;
        }

        public androidx.car.app.hardware.climate.ClimateProfileRequest build() {
            return new androidx.car.app.hardware.climate.ClimateProfileRequest(this);
        }
    }
}
