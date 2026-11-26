package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
public final class HvacDualModeProfile {
    private final java.util.List<java.util.Set<androidx.car.app.hardware.common.CarZone>> mSupportedCarZoneSets;

    public java.util.List<java.util.Set<androidx.car.app.hardware.common.CarZone>> getSupportedCarZoneSets() {
        return this.mSupportedCarZoneSets;
    }

    HvacDualModeProfile(androidx.car.app.hardware.climate.HvacDualModeProfile.Builder builder) {
        this.mSupportedCarZoneSets = builder.mSupportedCarZoneSets;
    }

    public static final class Builder {
        final java.util.List<java.util.Set<androidx.car.app.hardware.common.CarZone>> mSupportedCarZoneSets;

        public Builder(java.util.List<java.util.Set<androidx.car.app.hardware.common.CarZone>> list) {
            this.mSupportedCarZoneSets = list;
        }

        public androidx.car.app.hardware.climate.HvacDualModeProfile build() {
            return new androidx.car.app.hardware.climate.HvacDualModeProfile(this);
        }
    }
}
