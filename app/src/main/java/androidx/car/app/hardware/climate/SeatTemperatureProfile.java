package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
public final class SeatTemperatureProfile {
    private final java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> mCarZoneSetsToSeatTemperatureValues;

    public java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> getCarZoneSetsToSeatTemperatureValues() {
        return this.mCarZoneSetsToSeatTemperatureValues;
    }

    SeatTemperatureProfile(androidx.car.app.hardware.climate.SeatTemperatureProfile.Builder builder) {
        this.mCarZoneSetsToSeatTemperatureValues = java.util.Collections.unmodifiableMap(builder.mCarZoneSetsToSeatTemperatureValues);
    }

    public static final class Builder {
        java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> mCarZoneSetsToSeatTemperatureValues;

        public Builder(java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> map) {
            this.mCarZoneSetsToSeatTemperatureValues = java.util.Collections.unmodifiableMap(map);
        }

        public androidx.car.app.hardware.climate.SeatTemperatureProfile build() {
            return new androidx.car.app.hardware.climate.SeatTemperatureProfile(this);
        }
    }
}
