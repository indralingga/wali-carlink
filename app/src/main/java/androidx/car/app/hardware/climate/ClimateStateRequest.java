package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public final class ClimateStateRequest<T> {
    private final java.util.List<androidx.car.app.hardware.common.CarZone> mCarZones;
    private final int mFeature;
    private final T mRequestedValue;

    public java.util.List<androidx.car.app.hardware.common.CarZone> getCarZones() {
        return this.mCarZones;
    }

    public int getRequestedFeature() {
        return this.mFeature;
    }

    public T getRequestedValue() {
        return this.mRequestedValue;
    }

    ClimateStateRequest(androidx.car.app.hardware.climate.ClimateStateRequest.Builder<T> builder) {
        this.mFeature = builder.mRequestedFeature;
        this.mRequestedValue = builder.mRequestedValue;
        if (builder.mCarZones.isEmpty()) {
            this.mCarZones = java.util.Collections.singletonList(androidx.car.app.hardware.common.CarZone.CAR_ZONE_GLOBAL);
        } else {
            this.mCarZones = builder.mCarZones;
        }
    }

    public java.lang.String toString() {
        return "ClimateStateRequest{mFeature='" + this.mFeature + "', mCarZones=" + this.mCarZones + ", mRequestedValue=" + this.mRequestedValue + '}';
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        androidx.car.app.hardware.climate.ClimateStateRequest climateStateRequest = (androidx.car.app.hardware.climate.ClimateStateRequest) obj;
        return java.util.Objects.equals(java.lang.Integer.valueOf(this.mFeature), java.lang.Integer.valueOf(climateStateRequest.mFeature)) && java.util.Objects.equals(this.mCarZones, climateStateRequest.mCarZones) && java.util.Objects.equals(this.mRequestedValue, climateStateRequest.mRequestedValue);
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Integer.valueOf(this.mFeature), this.mCarZones, this.mRequestedValue);
    }

    public static final class Builder<T> {
        java.util.List<androidx.car.app.hardware.common.CarZone> mCarZones = java.util.Collections.emptyList();
        final int mRequestedFeature;
        final T mRequestedValue;

        public Builder(int i, T t) {
            this.mRequestedValue = t;
            this.mRequestedFeature = i;
        }

        public androidx.car.app.hardware.climate.ClimateStateRequest.Builder<T> addCarZones(androidx.car.app.hardware.common.CarZone carZone) {
            this.mCarZones.add(carZone);
            return this;
        }

        public androidx.car.app.hardware.climate.ClimateStateRequest<T> build() {
            return new androidx.car.app.hardware.climate.ClimateStateRequest<>(this);
        }
    }
}
