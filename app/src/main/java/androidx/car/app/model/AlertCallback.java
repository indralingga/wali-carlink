package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(5)
public interface AlertCallback {
    public static final int REASON_NOT_SUPPORTED = 3;
    public static final int REASON_TIMEOUT = 1;
    public static final int REASON_USER_ACTION = 2;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Reason {
    }

    void onCancel(int i);

    void onDismiss();
}
