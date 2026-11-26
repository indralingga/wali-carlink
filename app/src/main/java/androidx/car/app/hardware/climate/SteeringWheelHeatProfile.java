package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
public final class SteeringWheelHeatProfile {
    private final java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> mCarZoneSetsToSteeringWheelHeatValues;

    public java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> getCarZoneSetsToSteeringWheelHeatValues() {
        return this.mCarZoneSetsToSteeringWheelHeatValues;
    }

    SteeringWheelHeatProfile(androidx.car.app.hardware.climate.SteeringWheelHeatProfile.Builder builder) {
        this.mCarZoneSetsToSteeringWheelHeatValues = java.util.Collections.unmodifiableMap(builder.mCarZoneSetsToSteeringWheelHeatValues);
    }

    public static final class Builder {
        java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> mCarZoneSetsToSteeringWheelHeatValues;

        public Builder(java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> map) {
            this.mCarZoneSetsToSteeringWheelHeatValues = java.util.Collections.unmodifiableMap(map);
        }

        public androidx.car.app.hardware.climate.SteeringWheelHeatProfile build() {
            return new androidx.car.app.hardware.climate.SteeringWheelHeatProfile(this);
        }
    }
}
