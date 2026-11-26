package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
public final class SeatVentilationProfile {
    private final java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> mCarZoneSetsToSeatVentilationValues;

    public java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> getCarZoneSetsToSeatVentilationValues() {
        return this.mCarZoneSetsToSeatVentilationValues;
    }

    SeatVentilationProfile(androidx.car.app.hardware.climate.SeatVentilationProfile.Builder builder) {
        this.mCarZoneSetsToSeatVentilationValues = java.util.Collections.unmodifiableMap(builder.mCarZoneSetsToSeatVentilationValues);
    }

    public static final class Builder {
        java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> mCarZoneSetsToSeatVentilationValues;

        public Builder(java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> map) {
            this.mCarZoneSetsToSeatVentilationValues = java.util.Collections.unmodifiableMap(map);
        }

        public androidx.car.app.hardware.climate.SeatVentilationProfile build() {
            return new androidx.car.app.hardware.climate.SeatVentilationProfile(this);
        }
    }
}
