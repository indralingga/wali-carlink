package androidx.car.app.model;

/* JADX INFO: loaded from: classes.dex */
@androidx.car.app.annotations.RequiresCarApi(2)
public final class ClickableSpan extends androidx.car.app.model.CarSpan {
    private final androidx.car.app.model.OnClickDelegate mOnClickDelegate;

    public java.lang.String toString() {
        return "[clickable]";
    }

    public static androidx.car.app.model.ClickableSpan create(androidx.car.app.model.OnClickListener onClickListener) {
        return new androidx.car.app.model.ClickableSpan((androidx.car.app.model.OnClickListener) java.util.Objects.requireNonNull(onClickListener));
    }

    public androidx.car.app.model.OnClickDelegate getOnClickDelegate() {
        return (androidx.car.app.model.OnClickDelegate) java.util.Objects.requireNonNull(this.mOnClickDelegate);
    }

    public int hashCode() {
        java.lang.Object[] objArr = new java.lang.Object[1];
        objArr[0] = java.lang.Boolean.valueOf(this.mOnClickDelegate == null);
        return java.util.Objects.hash(objArr);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof androidx.car.app.model.ClickableSpan)) {
            return false;
        }
        return java.util.Objects.equals(java.lang.Boolean.valueOf(this.mOnClickDelegate == null), java.lang.Boolean.valueOf(((androidx.car.app.model.ClickableSpan) obj).mOnClickDelegate == null));
    }

    private ClickableSpan(androidx.car.app.model.OnClickListener onClickListener) {
        this.mOnClickDelegate = androidx.car.app.model.OnClickDelegateImpl.create(onClickListener);
    }

    private ClickableSpan() {
        this.mOnClickDelegate = null;
    }
}
