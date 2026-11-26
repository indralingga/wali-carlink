package androidx.car.app.model.signin;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(4)
public final class QRCodeSignInMethod implements androidx.car.app.model.signin.SignInTemplate.SignInMethod {
    private final android.net.Uri mUri;

    public QRCodeSignInMethod(android.net.Uri uri) {
        this.mUri = (android.net.Uri) java.util.Objects.requireNonNull(uri);
    }

    public android.net.Uri getUri() {
        return (android.net.Uri) java.util.Objects.requireNonNull(this.mUri);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof androidx.car.app.model.signin.QRCodeSignInMethod) {
            return java.util.Objects.equals(this.mUri, ((androidx.car.app.model.signin.QRCodeSignInMethod) obj).mUri);
        }
        return false;
    }

    public int hashCode() {
        return java.util.Objects.hash(this.mUri);
    }

    private QRCodeSignInMethod() {
        this.mUri = null;
    }
}
