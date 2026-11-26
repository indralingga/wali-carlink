package androidx.car.app.model.signin;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(2)
public final class InputSignInMethod implements androidx.car.app.model.signin.SignInTemplate.SignInMethod {
    public static final int INPUT_TYPE_DEFAULT = 1;
    public static final int INPUT_TYPE_PASSWORD = 2;
    public static final int KEYBOARD_DEFAULT = 1;
    public static final int KEYBOARD_EMAIL = 2;
    public static final int KEYBOARD_NUMBER = 4;
    public static final int KEYBOARD_PHONE = 3;
    private final androidx.car.app.model.CarText mDefaultValue;
    private final androidx.car.app.model.CarText mErrorMessage;
    private final androidx.car.app.model.CarText mHint;
    private final androidx.car.app.model.InputCallbackDelegate mInputCallbackDelegate;
    private final int mInputType;
    private final int mKeyboardType;
    private final boolean mShowKeyboardByDefault;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface InputType {
    }

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface KeyboardType {
    }

    public androidx.car.app.model.CarText getDefaultValue() {
        return this.mDefaultValue;
    }

    public androidx.car.app.model.CarText getErrorMessage() {
        return this.mErrorMessage;
    }

    public androidx.car.app.model.CarText getHint() {
        return this.mHint;
    }

    public int getInputType() {
        return this.mInputType;
    }

    public int getKeyboardType() {
        return this.mKeyboardType;
    }

    public boolean isShowKeyboardByDefault() {
        return this.mShowKeyboardByDefault;
    }

    public androidx.car.app.model.InputCallbackDelegate getInputCallbackDelegate() {
        return (androidx.car.app.model.InputCallbackDelegate) java.util.Objects.requireNonNull(this.mInputCallbackDelegate);
    }

    public java.lang.String toString() {
        return "[inputType:" + this.mInputType + ", keyboardType: " + this.mKeyboardType + "]";
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.signin.InputSignInMethod)) {
            return false;
        }
        androidx.car.app.model.signin.InputSignInMethod inputSignInMethod = (androidx.car.app.model.signin.InputSignInMethod) obj;
        return this.mInputType == inputSignInMethod.mInputType && this.mKeyboardType == inputSignInMethod.mKeyboardType && this.mShowKeyboardByDefault == inputSignInMethod.mShowKeyboardByDefault && java.util.Objects.equals(this.mHint, inputSignInMethod.mHint) && java.util.Objects.equals(this.mDefaultValue, inputSignInMethod.mDefaultValue) && java.util.Objects.equals(this.mErrorMessage, inputSignInMethod.mErrorMessage);
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mHint, this.mDefaultValue, java.lang.Integer.valueOf(this.mInputType), this.mErrorMessage, java.lang.Integer.valueOf(this.mKeyboardType), java.lang.Boolean.valueOf(this.mShowKeyboardByDefault));
    }

    InputSignInMethod(androidx.car.app.model.signin.InputSignInMethod.Builder builder) {
        this.mHint = builder.mHint;
        this.mDefaultValue = builder.mDefaultValue;
        this.mInputType = builder.mInputType;
        this.mErrorMessage = builder.mErrorMessage;
        this.mKeyboardType = builder.mKeyboardType;
        this.mInputCallbackDelegate = builder.mInputCallbackDelegate;
        this.mShowKeyboardByDefault = builder.mShowKeyboardByDefault;
    }

    private InputSignInMethod() {
        this.mHint = null;
        this.mDefaultValue = null;
        this.mInputType = 1;
        this.mErrorMessage = null;
        this.mKeyboardType = 1;
        this.mInputCallbackDelegate = null;
        this.mShowKeyboardByDefault = false;
    }

    public static final class Builder {
        androidx.car.app.model.CarText mDefaultValue;
        androidx.car.app.model.CarText mErrorMessage;
        androidx.car.app.model.CarText mHint;
        final androidx.car.app.model.InputCallbackDelegate mInputCallbackDelegate;
        int mInputType = 1;
        int mKeyboardType = 1;
        boolean mShowKeyboardByDefault;

        public androidx.car.app.model.signin.InputSignInMethod.Builder setShowKeyboardByDefault(boolean z) {
            this.mShowKeyboardByDefault = z;
            return this;
        }

        public androidx.car.app.model.signin.InputSignInMethod.Builder setHint(java.lang.CharSequence charSequence) {
            this.mHint = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.model.signin.InputSignInMethod.Builder setDefaultValue(java.lang.String str) {
            this.mDefaultValue = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(str));
            return this;
        }

        public androidx.car.app.model.signin.InputSignInMethod.Builder setInputType(int i) {
            this.mInputType = validateInputType(i);
            return this;
        }

        public androidx.car.app.model.signin.InputSignInMethod.Builder setErrorMessage(java.lang.CharSequence charSequence) {
            this.mErrorMessage = androidx.car.app.model.CarText.create((java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence));
            return this;
        }

        public androidx.car.app.model.signin.InputSignInMethod.Builder setKeyboardType(int i) {
            this.mKeyboardType = validateKeyboardType(i);
            return this;
        }

        public androidx.car.app.model.signin.InputSignInMethod build() {
            return new androidx.car.app.model.signin.InputSignInMethod(this);
        }

        public Builder(androidx.car.app.model.InputCallback inputCallback) {
            this.mInputCallbackDelegate = androidx.car.app.model.InputCallbackDelegateImpl.create((androidx.car.app.model.InputCallback) java.util.Objects.requireNonNull(inputCallback));
        }

        private static int validateKeyboardType(int i) {
            if (i == 1 || i == 2 || i == 4 || i == 3) {
                return i;
            }
            throw new java.lang.IllegalArgumentException("Keyboard type is not supported: " + i);
        }

        private static int validateInputType(int i) {
            if (i == 1 || i == 2) {
                return i;
            }
            throw new java.lang.IllegalArgumentException("Invalid input type: " + i);
        }
    }
}
