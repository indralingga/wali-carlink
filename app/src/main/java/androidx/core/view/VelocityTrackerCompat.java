package androidx.core.view;

/* JADX INFO: loaded from: classes2.dex */
public final class VelocityTrackerCompat {

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface VelocityTrackableMotionEventAxis {
    }

    @java.lang.Deprecated
    public static float getXVelocity(android.view.VelocityTracker velocityTracker, int i) {
        return velocityTracker.getXVelocity(i);
    }

    @java.lang.Deprecated
    public static float getYVelocity(android.view.VelocityTracker velocityTracker, int i) {
        return velocityTracker.getYVelocity(i);
    }

    public static boolean isAxisSupported(android.view.VelocityTracker velocityTracker, int i) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return androidx.core.view.VelocityTrackerCompat.Api34Impl.isAxisSupported(velocityTracker, i);
        }
        return i == 0 || i == 1;
    }

    public static float getAxisVelocity(android.view.VelocityTracker velocityTracker, int i) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return androidx.core.view.VelocityTrackerCompat.Api34Impl.getAxisVelocity(velocityTracker, i);
        }
        if (i == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i == 1) {
            return velocityTracker.getYVelocity();
        }
        return 0.0f;
    }

    public static float getAxisVelocity(android.view.VelocityTracker velocityTracker, int i, int i2) {
        if (android.os.Build.VERSION.SDK_INT >= 34) {
            return androidx.core.view.VelocityTrackerCompat.Api34Impl.getAxisVelocity(velocityTracker, i, i2);
        }
        if (i == 0) {
            return velocityTracker.getXVelocity(i2);
        }
        if (i == 1) {
            return velocityTracker.getYVelocity(i2);
        }
        return 0.0f;
    }

    private static class Api34Impl {
        private Api34Impl() {
        }

        static boolean isAxisSupported(android.view.VelocityTracker velocityTracker, int i) {
            return velocityTracker.isAxisSupported(i);
        }

        static float getAxisVelocity(android.view.VelocityTracker velocityTracker, int i, int i2) {
            return velocityTracker.getAxisVelocity(i, i2);
        }

        static float getAxisVelocity(android.view.VelocityTracker velocityTracker, int i) {
            return velocityTracker.getAxisVelocity(i);
        }
    }

    private VelocityTrackerCompat() {
    }
}
