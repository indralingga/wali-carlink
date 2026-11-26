package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
public class CarRecyclerView extends androidx.recyclerview.widget.RecyclerView {
    private boolean a;
    private java.lang.reflect.Constructor<?> b;
    private boolean c;

    public CarRecyclerView(android.content.Context context) {
        this(context, null);
    }

    public CarRecyclerView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CarRecyclerView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setFocusableInTouchMode(false);
        setFocusable(false);
    }

    private final void a(android.view.View view, float f) {
        if (!(view instanceof android.view.ViewGroup)) {
            view.setAlpha(f);
            return;
        }
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            a(viewGroup.getChildAt(i), f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean drawChild(android.graphics.Canvas canvas, android.view.View view, long j) {
        float height;
        int bottom;
        int top;
        if (this.a) {
            if (view.getTop() >= getBottom() || view.getBottom() <= getBottom()) {
                if (view.getTop() >= getTop() || view.getBottom() <= getTop()) {
                    height = 1.0f;
                } else {
                    bottom = view.getBottom();
                    top = getTop();
                }
                float f = 1.0f - height;
                a(view, 1.0f - (f * f));
            } else {
                bottom = getBottom();
                top = view.getTop();
            }
            height = (bottom - top) / view.getHeight();
            float f2 = 1.0f - height;
            a(view, 1.0f - (f2 * f2));
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i, int i2) {
        this.c = true;
        return ((com.google.android.apps.auto.sdk.ui.CarLayoutManager) getLayoutManager()).settleScrollForFling(this, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onRestoreInstanceState(android.os.Parcelable parcelable) {
        java.lang.Class<?> cls;
        if (parcelable.getClass().getClassLoader() == getClass().getClassLoader()) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        if (this.b == null) {
            java.lang.Class<?>[] declaredClasses = androidx.recyclerview.widget.RecyclerView.class.getDeclaredClasses();
            int length = declaredClasses.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    cls = null;
                    break;
                }
                cls = declaredClasses[i];
                if (cls.getCanonicalName().equals("androidx.recyclerview.widget.RecyclerView.SavedState")) {
                    break;
                } else {
                    i++;
                }
            }
            if (cls == null) {
                throw new java.lang.RuntimeException("RecyclerView$SavedState not found!");
            }
            for (java.lang.reflect.Constructor<?> constructor : cls.getDeclaredConstructors()) {
                java.lang.Class<?>[] parameterTypes = constructor.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].getCanonicalName().equals("android.os.Parcel")) {
                    this.b = constructor;
                    constructor.setAccessible(true);
                    break;
                }
            }
            java.lang.reflect.Constructor<?> constructor2 = this.b;
            if (constructor2 == null) {
                throw new java.lang.RuntimeException("RecyclerView$SavedState constructor not found!");
            }
            this.b = constructor2;
        }
        android.os.Parcel parcelObtain = android.os.Parcel.obtain();
        parcelable.writeToParcel(parcelObtain, 0);
        try {
            super.onRestoreInstanceState((android.os.Parcelable) this.b.newInstance(parcelObtain));
        } catch (java.lang.IllegalAccessException | java.lang.IllegalArgumentException | java.lang.InstantiationException | java.lang.reflect.InvocationTargetException e) {
            throw new java.lang.RuntimeException(e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(android.view.MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1) {
            if (!this.c) {
                ((com.google.android.apps.auto.sdk.ui.CarLayoutManager) getLayoutManager()).settleScrollForFling(this, 0);
            }
            this.c = false;
        }
        return zOnTouchEvent;
    }

    public void pageDown() {
        int pageDownPosition = ((com.google.android.apps.auto.sdk.ui.CarLayoutManager) getLayoutManager()).getPageDownPosition();
        if (pageDownPosition == -1) {
            return;
        }
        smoothScrollToPosition(pageDownPosition);
    }

    public void pageUp() {
        int pageUpPosition = ((com.google.android.apps.auto.sdk.ui.CarLayoutManager) getLayoutManager()).getPageUpPosition();
        if (pageUpPosition == -1) {
            return;
        }
        smoothScrollToPosition(pageUpPosition);
    }

    public void setFadeLastItem(boolean z) {
        this.a = z;
    }
}
