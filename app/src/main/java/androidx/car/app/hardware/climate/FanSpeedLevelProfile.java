package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
public final class FanSpeedLevelProfile {
    private final java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> mCarZoneSetsToFanSpeedLevelRanges;

    public java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> getCarZoneSetsToFanSpeedLevelRanges() {
        return this.mCarZoneSetsToFanSpeedLevelRanges;
    }

    FanSpeedLevelProfile(androidx.car.app.hardware.climate.FanSpeedLevelProfile.Builder builder) {
        this.mCarZoneSetsToFanSpeedLevelRanges = java.util.Collections.unmodifiableMap(builder.mCarZoneSetsToFanSpeedLevelRanges);
    }

    public static final class Builder {
        java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> mCarZoneSetsToFanSpeedLevelRanges;

        public Builder(java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Integer, java.lang.Integer>> map) {
            this.mCarZoneSetsToFanSpeedLevelRanges = java.util.Collections.unmodifiableMap(map);
        }

        public androidx.car.app.hardware.climate.FanSpeedLevelProfile build() {
            return new androidx.car.app.hardware.climate.FanSpeedLevelProfile(this);
        }
    }
}
