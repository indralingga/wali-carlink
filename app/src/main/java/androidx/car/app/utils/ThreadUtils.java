package androidx.car.app.utils;

/* JADX INFO: loaded from: classes.dex */
public final class ThreadUtils {
    private static final android.os.Handler HANDLER = new android.os.Handler(android.os.Looper.getMainLooper());

    public static void runOnMain(java.lang.Runnable runnable) {
        if (android.os.Looper.getMainLooper() == android.os.Looper.myLooper()) {
            runnable.run();
        } else {
            HANDLER.post(runnable);
        }
    }

    public static void checkMainThread() {
        if (android.os.Looper.getMainLooper() != android.os.Looper.myLooper()) {
            throw new java.lang.IllegalStateException("Not running on main thread when it is required to");
        }
    }

    private ThreadUtils() {
    }
}
