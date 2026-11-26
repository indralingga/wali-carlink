package androidx.car.app.model.signin;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(2)
public final class PinSignInMethod implements androidx.car.app.model.signin.SignInTemplate.SignInMethod {
    private static final int MAX_PIN_LENGTH = 12;
    private final androidx.car.app.model.CarText mPinCode;

    public PinSignInMethod(java.lang.CharSequence charSequence) {
        int length = ((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence)).length();
        if (length == 0) {
            throw new java.lang.IllegalArgumentException("PIN must not be empty");
        }
        if (length > 12) {
            throw new java.lang.IllegalArgumentException("PIN must not be longer than 12 characters");
        }
        this.mPinCode = androidx.car.app.model.CarText.create(charSequence);
    }

    public androidx.car.app.model.CarText getPinCode() {
        return (androidx.car.app.model.CarText) java.util.Objects.requireNonNull(this.mPinCode);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.model.signin.PinSignInMethod) {
            return java.util.Objects.equals(this.mPinCode, ((androidx.car.app.model.signin.PinSignInMethod) obj).mPinCode);
        }
        return false;
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mPinCode);
    }

    private PinSignInMethod() {
        this.mPinCode = null;
    }
}
