package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class CarClimateFeature {
    private final java.util.List<androidx.car.app.hardware.common.CarZone> mCarZones;
    private final int mFeature;

    public java.util.List<androidx.car.app.hardware.common.CarZone> getCarZones() {
        return this.mCarZones;
    }

    public int getFeature() {
        return this.mFeature;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        androidx.car.app.hardware.climate.CarClimateFeature carClimateFeature = (androidx.car.app.hardware.climate.CarClimateFeature) obj;
        return java.util.Objects.equals(java.lang.Integer.valueOf(this.mFeature), java.lang.Integer.valueOf(carClimateFeature.mFeature)) && java.util.Objects.equals(this.mCarZones, carClimateFeature.mCarZones);
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Integer.valueOf(this.mFeature), this.mCarZones);
    }

    public java.lang.String toString() {
        return "ClimateProfileFeature{mFeature='" + this.mFeature + "', mCarZones=" + this.mCarZones + '}';
    }

    CarClimateFeature(androidx.car.app.hardware.climate.CarClimateFeature.Builder builder) {
        this.mCarZones = java.util.Collections.unmodifiableList(builder.mCarZones);
        this.mFeature = builder.mFeature;
    }

    public static final class Builder {
        java.util.List<androidx.car.app.hardware.common.CarZone> mCarZones = new java.util.ArrayList();
        final int mFeature;

        public Builder(int i) {
            this.mFeature = i;
        }

        public androidx.car.app.hardware.climate.CarClimateFeature.Builder addCarZones(androidx.car.app.hardware.common.CarZone... carZoneArr) {
            this.mCarZones.addAll(java.util.Arrays.asList(carZoneArr));
            return this;
        }

        public androidx.car.app.hardware.climate.CarClimateFeature build() {
            return new androidx.car.app.hardware.climate.CarClimateFeature(this);
        }
    }
}
