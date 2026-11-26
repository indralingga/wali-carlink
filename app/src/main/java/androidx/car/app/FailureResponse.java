package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public final class FailureResponse {
    public static final int BUNDLER_EXCEPTION = 1;
    public static final int ILLEGAL_STATE_EXCEPTION = 2;
    public static final int INVALID_PARAMETER_EXCEPTION = 3;
    public static final int REMOTE_EXCEPTION = 6;
    public static final int RUNTIME_EXCEPTION = 5;
    public static final int SECURITY_EXCEPTION = 4;
    public static final int UNKNOWN_ERROR = 0;
    private final int mErrorType;
    private final java.lang.String mStackTrace;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface ErrorType {
    }

    public int getErrorType() {
        return this.mErrorType;
    }

    public FailureResponse(java.lang.Throwable th) {
        this.mStackTrace = android.util.Log.getStackTraceString((java.lang.Throwable) java.util.Objects.requireNonNull(th));
        if (th instanceof androidx.car.app.serialization.BundlerException) {
            this.mErrorType = 1;
            return;
        }
        if (th instanceof java.lang.IllegalStateException) {
            this.mErrorType = 2;
            return;
        }
        if (th instanceof java.security.InvalidParameterException) {
            this.mErrorType = 3;
            return;
        }
        if (th instanceof java.lang.SecurityException) {
            this.mErrorType = 4;
            return;
        }
        if (th instanceof java.lang.RuntimeException) {
            this.mErrorType = 5;
        } else if (th instanceof android.os.RemoteException) {
            this.mErrorType = 6;
        } else {
            this.mErrorType = 0;
        }
    }

    private FailureResponse() {
        this.mStackTrace = null;
        this.mErrorType = 0;
    }

    public java.lang.String getStackTrace() {
        return (java.lang.String) java.util.Objects.requireNonNull(this.mStackTrace);
    }

    public int hashCode() {
        return java.util.Objects.hash(java.lang.Integer.valueOf(this.mErrorType), this.mStackTrace);
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof androidx.car.app.FailureResponse)) {
            return false;
        }
        androidx.car.app.FailureResponse failureResponse = (androidx.car.app.FailureResponse) obj;
        return this.mErrorType == failureResponse.mErrorType && java.util.Objects.equals(this.mStackTrace, failureResponse.mStackTrace);
    }
}
