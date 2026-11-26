package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class EnergyProfile {
    public static final int EVCONNECTOR_TYPE_CHADEMO = 3;
    public static final int EVCONNECTOR_TYPE_COMBO_1 = 4;
    public static final int EVCONNECTOR_TYPE_COMBO_2 = 5;
    public static final int EVCONNECTOR_TYPE_GBT = 9;
    public static final int EVCONNECTOR_TYPE_GBT_DC = 10;
    public static final int EVCONNECTOR_TYPE_J1772 = 1;
    public static final int EVCONNECTOR_TYPE_MENNEKES = 2;
    public static final int EVCONNECTOR_TYPE_OTHER = 101;
    public static final int EVCONNECTOR_TYPE_SCAME = 11;
    public static final int EVCONNECTOR_TYPE_TESLA_HPWC = 7;
    public static final int EVCONNECTOR_TYPE_TESLA_ROADSTER = 6;
    public static final int EVCONNECTOR_TYPE_TESLA_SUPERCHARGER = 8;
    public static final int EVCONNECTOR_TYPE_UNKNOWN = 0;
    public static final int FUEL_TYPE_BIODIESEL = 5;
    public static final int FUEL_TYPE_CNG = 8;
    public static final int FUEL_TYPE_DIESEL_1 = 3;
    public static final int FUEL_TYPE_DIESEL_2 = 4;
    public static final int FUEL_TYPE_E85 = 6;
    public static final int FUEL_TYPE_ELECTRIC = 10;
    public static final int FUEL_TYPE_HYDROGEN = 11;
    public static final int FUEL_TYPE_LEADED = 2;
    public static final int FUEL_TYPE_LNG = 9;
    public static final int FUEL_TYPE_LPG = 7;
    public static final int FUEL_TYPE_OTHER = 12;
    public static final int FUEL_TYPE_UNKNOWN = 0;
    public static final int FUEL_TYPE_UNLEADED = 1;
    private final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> mEvConnectorTypes;
    private final androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> mFuelTypes;

    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE_USE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface EvConnectorType {
    }

    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE_USE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface FuelType {
    }

    public androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> getEvConnectorTypes() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mEvConnectorTypes);
    }

    public androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> getFuelTypes() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mFuelTypes);
    }

    public java.lang.String toString() {
        return "[ evConnectorTypes: " + this.mEvConnectorTypes + ", fuelTypes: " + this.mFuelTypes + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mEvConnectorTypes, this.mFuelTypes);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.hardware.info.EnergyProfile)) {
            return false;
        }
        androidx.car.app.hardware.info.EnergyProfile energyProfile = (androidx.car.app.hardware.info.EnergyProfile) obj;
        return java.util.Objects.equals(this.mEvConnectorTypes, energyProfile.mEvConnectorTypes) && java.util.Objects.equals(this.mFuelTypes, energyProfile.mFuelTypes);
    }

    EnergyProfile(androidx.car.app.hardware.info.EnergyProfile.Builder builder) {
        this.mEvConnectorTypes = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mEvConnectorTypes);
        this.mFuelTypes = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mFuelTypes);
    }

    private EnergyProfile() {
        this.mEvConnectorTypes = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER_LIST;
        this.mFuelTypes = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER_LIST;
    }

    public static final class Builder {
        androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> mEvConnectorTypes = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER_LIST;
        androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> mFuelTypes = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER_LIST;

        public androidx.car.app.hardware.info.EnergyProfile.Builder setEvConnectorTypes(androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> carValue) {
            this.mEvConnectorTypes = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EnergyProfile.Builder setFuelTypes(androidx.car.app.hardware.common.CarValue<java.util.List<java.lang.Integer>> carValue) {
            this.mFuelTypes = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EnergyProfile build() {
            return new androidx.car.app.hardware.info.EnergyProfile(this);
        }
    }
}
