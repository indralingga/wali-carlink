package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class Model {
    private final androidx.car.app.hardware.common.CarValue<java.lang.String> mManufacturer;
    private final androidx.car.app.hardware.common.CarValue<java.lang.String> mName;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mYear;

    public androidx.car.app.hardware.common.CarValue<java.lang.String> getName() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mName);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getYear() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mYear);
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.String> getManufacturer() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mManufacturer);
    }

    public java.lang.String toString() {
        return "[ name: " + this.mName + ", year: " + this.mYear + ", manufacturer: " + this.mManufacturer + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mName, this.mYear, this.mManufacturer);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.hardware.info.Model)) {
            return false;
        }
        androidx.car.app.hardware.info.Model model = (androidx.car.app.hardware.info.Model) obj;
        return java.util.Objects.equals(this.mName, model.mName) && java.util.Objects.equals(this.mYear, model.mYear) && java.util.Objects.equals(this.mManufacturer, model.mManufacturer);
    }

    Model(androidx.car.app.hardware.info.Model.Builder builder) {
        this.mName = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mName);
        this.mManufacturer = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mManufacturer);
        this.mYear = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mYear);
    }

    private Model() {
        this.mName = androidx.car.app.hardware.common.CarValue.UNKNOWN_STRING;
        this.mManufacturer = androidx.car.app.hardware.common.CarValue.UNKNOWN_STRING;
        this.mYear = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;
    }

    public static final class Builder {
        androidx.car.app.hardware.common.CarValue<java.lang.String> mName = androidx.car.app.hardware.common.CarValue.UNKNOWN_STRING;
        androidx.car.app.hardware.common.CarValue<java.lang.Integer> mYear = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;
        androidx.car.app.hardware.common.CarValue<java.lang.String> mManufacturer = androidx.car.app.hardware.common.CarValue.UNKNOWN_STRING;

        public androidx.car.app.hardware.info.Model.Builder setName(androidx.car.app.hardware.common.CarValue<java.lang.String> carValue) {
            this.mName = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.Model.Builder setYear(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
            this.mYear = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.Model.Builder setManufacturer(androidx.car.app.hardware.common.CarValue<java.lang.String> carValue) {
            this.mManufacturer = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.Model build() {
            return new androidx.car.app.hardware.info.Model(this);
        }
    }
}
