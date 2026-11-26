package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
public final class ParkedOnlyOnClickListener implements androidx.car.app.model.OnClickListener {
    private final androidx.car.app.model.OnClickListener mListener;

    @Override // androidx.car.app.model.OnClickListener
    public void onClick() {
        this.mListener.onClick();
    }

    public static androidx.car.app.model.ParkedOnlyOnClickListener create(androidx.car.app.model.OnClickListener onClickListener) {
        return new androidx.car.app.model.ParkedOnlyOnClickListener((androidx.car.app.model.OnClickListener) java.util.Objects.requireNonNull(onClickListener));
    }

    private ParkedOnlyOnClickListener(androidx.car.app.model.OnClickListener onClickListener) {
        this.mListener = onClickListener;
    }
}
