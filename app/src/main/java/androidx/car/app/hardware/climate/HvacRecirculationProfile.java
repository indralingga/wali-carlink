package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
public final class HvacRecirculationProfile {
    private final java.util.List<java.util.Set<androidx.car.app.hardware.common.CarZone>> mSupportedCarZones;

    public java.util.List<java.util.Set<androidx.car.app.hardware.common.CarZone>> getSupportedCarZones() {
        return this.mSupportedCarZones;
    }

    HvacRecirculationProfile(androidx.car.app.hardware.climate.HvacRecirculationProfile.Builder builder) {
        this.mSupportedCarZones = builder.mSupportedCarZones;
    }

    public static final class Builder {
        final java.util.List<java.util.Set<androidx.car.app.hardware.common.CarZone>> mSupportedCarZones;

        public Builder(java.util.List<java.util.Set<androidx.car.app.hardware.common.CarZone>> list) {
            this.mSupportedCarZones = list;
        }

        public androidx.car.app.hardware.climate.HvacRecirculationProfile build() {
            return new androidx.car.app.hardware.climate.HvacRecirculationProfile(this);
        }
    }
}
