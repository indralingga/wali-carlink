package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
public final class FanDirectionProfile {
    private final java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, java.util.Set<java.lang.Integer>> mCarZoneSetsToFanDirectionValues;

    public java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, java.util.Set<java.lang.Integer>> getCarZoneSetsToFanDirectionValues() {
        return this.mCarZoneSetsToFanDirectionValues;
    }

    FanDirectionProfile(androidx.car.app.hardware.climate.FanDirectionProfile.Builder builder) {
        this.mCarZoneSetsToFanDirectionValues = java.util.Collections.unmodifiableMap(builder.mCarZoneSetsToFanDirectionValues);
    }

    public static final class Builder {
        java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, java.util.Set<java.lang.Integer>> mCarZoneSetsToFanDirectionValues;

        public Builder(java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, java.util.Set<java.lang.Integer>> map) {
            this.mCarZoneSetsToFanDirectionValues = java.util.Collections.unmodifiableMap(map);
        }

        public androidx.car.app.hardware.climate.FanDirectionProfile build() {
            return new androidx.car.app.hardware.climate.FanDirectionProfile(this);
        }
    }
}
