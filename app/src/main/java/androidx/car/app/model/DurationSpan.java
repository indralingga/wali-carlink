package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class DurationSpan extends androidx.car.app.model.CarSpan {
    private final long mDurationSeconds;

    public long getDurationSeconds() {
        return this.mDurationSeconds;
    }

    public int hashCode() {
        long j = this.mDurationSeconds;
        return (int) (j ^ (j >>> 32));
    }

    public static androidx.car.app.model.DurationSpan create(long j) {
        return new androidx.car.app.model.DurationSpan(j);
    }

    public static androidx.car.app.model.DurationSpan create(java.time.Duration duration) {
        return androidx.car.app.model.DurationSpan.Api26Impl.create(duration);
    }

    public java.lang.String toString() {
        return "[seconds: " + this.mDurationSeconds + "]";
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof androidx.car.app.model.DurationSpan) && this.mDurationSeconds == ((androidx.car.app.model.DurationSpan) obj).mDurationSeconds;
    }

    DurationSpan(long j) {
        this.mDurationSeconds = j;
    }

    private DurationSpan() {
        this.mDurationSeconds = 0L;
    }

    private static final class Api26Impl {
        private Api26Impl() {
        }

        public static androidx.car.app.model.DurationSpan create(java.time.Duration duration) {
            return new androidx.car.app.model.DurationSpan(((java.time.Duration) java.util.Objects.requireNonNull(duration)).getSeconds());
        }
    }
}
