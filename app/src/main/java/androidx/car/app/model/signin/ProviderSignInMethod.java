package androidx.car.app.model.signin;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(2)
public final class ProviderSignInMethod implements androidx.car.app.model.signin.SignInTemplate.SignInMethod {
    private final androidx.car.app.model.Action mAction;

    public ProviderSignInMethod(androidx.car.app.model.Action action) {
        if (((androidx.car.app.model.Action) java.util.Objects.requireNonNull(action)).getType() != 1) {
            throw new java.lang.IllegalArgumentException("The action must not be a standard action");
        }
        if (!((androidx.car.app.model.OnClickDelegate) java.util.Objects.requireNonNull(action.getOnClickDelegate())).isParkedOnly()) {
            throw new java.lang.IllegalArgumentException("The action must use a ParkedOnlyOnClickListener");
        }
        this.mAction = action;
    }

    public androidx.car.app.model.Action getAction() {
        return (androidx.car.app.model.Action) java.util.Objects.requireNonNull(this.mAction);
    }

    public java.lang.String toString() {
        return "[action:" + this.mAction + "]";
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.model.signin.ProviderSignInMethod) {
            return java.util.Objects.equals(this.mAction, ((androidx.car.app.model.signin.ProviderSignInMethod) obj).mAction);
        }
        return false;
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mAction);
    }

    private ProviderSignInMethod() {
        this.mAction = null;
    }
}
