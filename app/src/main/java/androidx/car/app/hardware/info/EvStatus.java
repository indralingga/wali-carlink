package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
public class EvStatus {
    private final androidx.car.app.hardware.common.CarValue<java.lang.Boolean> mEvChargePortConnected;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Boolean> mEvChargePortOpen;

    public androidx.car.app.hardware.common.CarValue<java.lang.Boolean> getEvChargePortOpen() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mEvChargePortOpen);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Boolean> getEvChargePortConnected() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mEvChargePortConnected);
    }

    public java.lang.String toString() {
        return "[ EV charge port open: " + this.mEvChargePortOpen + ", EV charge port connected: " + this.mEvChargePortConnected + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mEvChargePortOpen, this.mEvChargePortConnected);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.hardware.info.EvStatus)) {
            return false;
        }
        androidx.car.app.hardware.info.EvStatus evStatus = (androidx.car.app.hardware.info.EvStatus) obj;
        return java.util.Objects.equals(this.mEvChargePortConnected, evStatus.mEvChargePortConnected) && java.util.Objects.equals(this.mEvChargePortOpen, evStatus.mEvChargePortOpen);
    }

    EvStatus(androidx.car.app.hardware.info.EvStatus.Builder builder) {
        this.mEvChargePortConnected = builder.mEvChargePortConnected;
        this.mEvChargePortOpen = builder.mEvChargePortOpen;
    }

    private EvStatus() {
        this.mEvChargePortOpen = androidx.car.app.hardware.common.CarValue.UNKNOWN_BOOLEAN;
        this.mEvChargePortConnected = androidx.car.app.hardware.common.CarValue.UNKNOWN_BOOLEAN;
    }

    public static final class Builder {
        androidx.car.app.hardware.common.CarValue<java.lang.Boolean> mEvChargePortOpen = androidx.car.app.hardware.common.CarValue.UNKNOWN_BOOLEAN;
        androidx.car.app.hardware.common.CarValue<java.lang.Boolean> mEvChargePortConnected = androidx.car.app.hardware.common.CarValue.UNKNOWN_BOOLEAN;

        public androidx.car.app.hardware.info.EvStatus.Builder setEvChargePortOpen(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
            this.mEvChargePortOpen = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EvStatus.Builder setEvChargePortConnected(androidx.car.app.hardware.common.CarValue<java.lang.Boolean> carValue) {
            this.mEvChargePortConnected = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.EvStatus build() {
            return new androidx.car.app.hardware.info.EvStatus(this);
        }
    }
}
