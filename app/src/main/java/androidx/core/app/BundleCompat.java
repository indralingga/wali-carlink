package androidx.core.app;

/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public final class BundleCompat {
    private BundleCompat() {
    }

    public static android.os.IBinder getBinder(android.os.Bundle bundle, java.lang.String str) {
        return androidx.core.os.BundleCompat.getBinder(bundle, str);
    }

    public static void putBinder(android.os.Bundle bundle, java.lang.String str, android.os.IBinder iBinder) {
        androidx.core.os.BundleCompat.putBinder(bundle, str, iBinder);
    }
}
