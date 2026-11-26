package androidx.car.app;

/* JADX INFO: loaded from: classes.dex */
public final class CarToast {
    public static final int LENGTH_LONG = 1;
    public static final int LENGTH_SHORT = 0;
    private final androidx.car.app.CarContext mCarContext;
    private int mDuration;
    private java.lang.CharSequence mText;

    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface Duration {
    }

    public void setDuration(int i) {
        this.mDuration = i;
    }

    CarToast(androidx.car.app.CarContext carContext) {
        this.mCarContext = (androidx.car.app.CarContext) java.util.Objects.requireNonNull(carContext);
    }

    public static androidx.car.app.CarToast makeText(androidx.car.app.CarContext carContext, int i, int i2) {
        return makeText((androidx.car.app.CarContext) java.util.Objects.requireNonNull(carContext), i == 0 ? "" : carContext.getString(i), i2);
    }

    public static androidx.car.app.CarToast makeText(androidx.car.app.CarContext carContext, java.lang.CharSequence charSequence, int i) {
        androidx.car.app.CarToast carToast = new androidx.car.app.CarToast((androidx.car.app.CarContext) java.util.Objects.requireNonNull(carContext));
        carToast.mText = (java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence);
        carToast.mDuration = i;
        return carToast;
    }

    public void setText(int i) {
        this.mText = i == 0 ? "" : this.mCarContext.getString(i);
    }

    public void setText(java.lang.CharSequence charSequence) {
        this.mText = (java.lang.CharSequence) java.util.Objects.requireNonNull(charSequence);
    }

    public void show() {
        java.lang.CharSequence charSequence = this.mText;
        if (charSequence == null) {
            throw new java.lang.IllegalStateException("setText must have been called");
        }
        ((androidx.car.app.AppManager) this.mCarContext.getCarService(androidx.car.app.AppManager.class)).showToast(charSequence, this.mDuration);
    }
}
