package androidx.car.app.hardware.info;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(3)
public final class TollCard {
    public static final int TOLLCARD_STATE_INVALID = 2;
    public static final int TOLLCARD_STATE_NOT_INSERTED = 3;
    public static final int TOLLCARD_STATE_UNKNOWN = 0;
    public static final int TOLLCARD_STATE_VALID = 1;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mCardState;

    @java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE_USE})
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface TollCardState {
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getCardState() {
        return (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(this.mCardState);
    }

    public java.lang.String toString() {
        return "[ tollcard state: " + this.mCardState + "]";
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mCardState);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.hardware.info.TollCard) {
            return java.util.Objects.equals(this.mCardState, ((androidx.car.app.hardware.info.TollCard) obj).mCardState);
        }
        return false;
    }

    TollCard(androidx.car.app.hardware.info.TollCard.Builder builder) {
        this.mCardState = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(builder.mCardState);
    }

    private TollCard() {
        this.mCardState = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;
    }

    public static final class Builder {
        androidx.car.app.hardware.common.CarValue<java.lang.Integer> mCardState = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER;

        public androidx.car.app.hardware.info.TollCard.Builder setCardState(androidx.car.app.hardware.common.CarValue<java.lang.Integer> carValue) {
            this.mCardState = (androidx.car.app.hardware.common.CarValue) java.util.Objects.requireNonNull(carValue);
            return this;
        }

        public androidx.car.app.hardware.info.TollCard build() {
            return new androidx.car.app.hardware.info.TollCard(this);
        }
    }
}
