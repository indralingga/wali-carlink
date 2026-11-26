package androidx.car.app.hardware.climate;

/* JADX INFO: loaded from: classes.dex */
public final class CabinTemperatureProfile {
    static final java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Float, java.lang.Float>> DEFAULT_CELSIUS_TEMPERATURE_MAP;
    static final float DEFAULT_TEMPERATURE_INCREMENT = -1.0f;
    static final android.util.Pair<java.lang.Float, java.lang.Float> DEFAULT_TEMPERATURE_RANGE;
    private final java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Float, java.lang.Float>> mCarZoneSetsToCabinCelsiusTemperatureRanges;
    private final float mCelsiusSupportedIncrement;
    private final float mFahrenheitSupportedIncrement;
    private final android.util.Pair<java.lang.Float, java.lang.Float> mSupportedMinMaxCelsiusRange;
    private final android.util.Pair<java.lang.Float, java.lang.Float> mSupportedMinMaxFahrenheitRange;

    public boolean hasCarZoneSetsToCabinCelsiusTemperatureRanges() {
        return this.mCarZoneSetsToCabinCelsiusTemperatureRanges != DEFAULT_CELSIUS_TEMPERATURE_MAP;
    }

    public boolean hasCelsiusSupportedIncrement() {
        return this.mCelsiusSupportedIncrement != DEFAULT_TEMPERATURE_INCREMENT;
    }

    public boolean hasFahrenheitSupportedIncrement() {
        return this.mFahrenheitSupportedIncrement != DEFAULT_TEMPERATURE_INCREMENT;
    }

    static {
        java.lang.Float fValueOf = java.lang.Float.valueOf(DEFAULT_TEMPERATURE_INCREMENT);
        DEFAULT_TEMPERATURE_RANGE = new android.util.Pair<>(fValueOf, fValueOf);
        DEFAULT_CELSIUS_TEMPERATURE_MAP = com.google.common.collect.ImmutableMap.builder().put(java.util.Collections.singleton(androidx.car.app.hardware.common.CarZone.CAR_ZONE_GLOBAL), new android.util.Pair(fValueOf, fValueOf)).buildKeepingLast();
    }

    public boolean hasSupportedMinMaxCelsiusRange() {
        return !this.mSupportedMinMaxCelsiusRange.equals(DEFAULT_TEMPERATURE_RANGE);
    }

    public boolean hasSupportedMinMaxFahrenheitRange() {
        return !this.mSupportedMinMaxFahrenheitRange.equals(DEFAULT_TEMPERATURE_RANGE);
    }

    public android.util.Pair<java.lang.Float, java.lang.Float> getSupportedMinMaxCelsiusRange() {
        if (hasSupportedMinMaxCelsiusRange()) {
            return this.mSupportedMinMaxCelsiusRange;
        }
        throw new java.lang.IllegalStateException("Celsius min/max range is not available.");
    }

    public android.util.Pair<java.lang.Float, java.lang.Float> getSupportedMinMaxFahrenheitRange() {
        if (hasSupportedMinMaxFahrenheitRange()) {
            return this.mSupportedMinMaxFahrenheitRange;
        }
        throw new java.lang.IllegalStateException("Fahrenheit min/max range is not available.");
    }

    public java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Float, java.lang.Float>> getCarZoneSetsToCabinCelsiusTemperatureRanges() {
        if (hasCarZoneSetsToCabinCelsiusTemperatureRanges()) {
            return this.mCarZoneSetsToCabinCelsiusTemperatureRanges;
        }
        throw new java.lang.IllegalStateException("Celsius min/max range corresponding to car zones is not available.");
    }

    public float getCelsiusSupportedIncrement() {
        if (hasCelsiusSupportedIncrement()) {
            return this.mCelsiusSupportedIncrement;
        }
        throw new java.lang.IllegalStateException("Celsius increment value is not available.");
    }

    public float getFahrenheitSupportedIncrement() {
        if (hasFahrenheitSupportedIncrement()) {
            return this.mFahrenheitSupportedIncrement;
        }
        throw new java.lang.IllegalStateException("Fahrenheit increment value is not available.");
    }

    CabinTemperatureProfile(androidx.car.app.hardware.climate.CabinTemperatureProfile.Builder builder) {
        this.mSupportedMinMaxCelsiusRange = builder.mSupportedMinMaxCelsiusRange;
        this.mSupportedMinMaxFahrenheitRange = builder.mSupportedMinMaxFahrenheitRange;
        this.mCarZoneSetsToCabinCelsiusTemperatureRanges = builder.mCarZoneSetsToCabinCelsiusTemperatureRanges;
        this.mCelsiusSupportedIncrement = builder.mCelsiusSupportedIncrement;
        this.mFahrenheitSupportedIncrement = builder.mFahrenheitSupportedIncrement;
    }

    public static final class Builder {
        android.util.Pair<java.lang.Float, java.lang.Float> mSupportedMinMaxCelsiusRange = androidx.car.app.hardware.climate.CabinTemperatureProfile.DEFAULT_TEMPERATURE_RANGE;
        android.util.Pair<java.lang.Float, java.lang.Float> mSupportedMinMaxFahrenheitRange = androidx.car.app.hardware.climate.CabinTemperatureProfile.DEFAULT_TEMPERATURE_RANGE;
        java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Float, java.lang.Float>> mCarZoneSetsToCabinCelsiusTemperatureRanges = androidx.car.app.hardware.climate.CabinTemperatureProfile.DEFAULT_CELSIUS_TEMPERATURE_MAP;
        float mCelsiusSupportedIncrement = androidx.car.app.hardware.climate.CabinTemperatureProfile.DEFAULT_TEMPERATURE_INCREMENT;
        float mFahrenheitSupportedIncrement = androidx.car.app.hardware.climate.CabinTemperatureProfile.DEFAULT_TEMPERATURE_INCREMENT;

        public androidx.car.app.hardware.climate.CabinTemperatureProfile.Builder setCarZoneSetsToCabinCelsiusTemperatureRanges(java.util.Map<java.util.Set<androidx.car.app.hardware.common.CarZone>, android.util.Pair<java.lang.Float, java.lang.Float>> map) {
            this.mCarZoneSetsToCabinCelsiusTemperatureRanges = map;
            return this;
        }

        public androidx.car.app.hardware.climate.CabinTemperatureProfile.Builder setCelsiusSupportedIncrement(float f) {
            this.mCelsiusSupportedIncrement = f;
            return this;
        }

        public androidx.car.app.hardware.climate.CabinTemperatureProfile.Builder setFahrenheitSupportedIncrement(float f) {
            this.mFahrenheitSupportedIncrement = f;
            return this;
        }

        public androidx.car.app.hardware.climate.CabinTemperatureProfile.Builder setSupportedMinMaxCelsiusRange(android.util.Pair<java.lang.Float, java.lang.Float> pair) {
            this.mSupportedMinMaxCelsiusRange = pair;
            return this;
        }

        public androidx.car.app.hardware.climate.CabinTemperatureProfile.Builder setSupportedMinMaxFahrenheitRange(android.util.Pair<java.lang.Float, java.lang.Float> pair) {
            this.mSupportedMinMaxFahrenheitRange = pair;
            return this;
        }

        public androidx.car.app.hardware.climate.CabinTemperatureProfile build() {
            return new androidx.car.app.hardware.climate.CabinTemperatureProfile(this);
        }
    }
}
