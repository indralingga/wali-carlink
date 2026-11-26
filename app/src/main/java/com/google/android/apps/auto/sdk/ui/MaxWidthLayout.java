package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
public class MaxWidthLayout extends android.widget.FrameLayout {
    private int a;

    public MaxWidthLayout(android.content.Context context) {
        super(context);
        a(context.obtainStyledAttributes(com.google.android.apps.auto.sdk.ui.R.styleable.MaxWidthLayout));
    }

    public MaxWidthLayout(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context.obtainStyledAttributes(attributeSet, com.google.android.apps.auto.sdk.ui.R.styleable.MaxWidthLayout));
    }

    public MaxWidthLayout(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context.obtainStyledAttributes(attributeSet, com.google.android.apps.auto.sdk.ui.R.styleable.MaxWidthLayout, i, 0));
    }

    private final void a(android.content.res.TypedArray typedArray) {
        this.a = typedArray.getDimensionPixelSize(com.google.android.apps.auto.sdk.ui.R.styleable.MaxWidthLayout_carMaxWidth, 0);
        typedArray.recycle();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.a == 0) {
            return;
        }
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return;
            }
            android.view.View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                android.widget.FrameLayout.LayoutParams layoutParams = (android.widget.FrameLayout.LayoutParams) childAt.getLayoutParams();
                if (layoutParams.width == -1) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int i3 = this.a;
                    if (measuredWidth > i3) {
                        childAt.measure(android.view.View.MeasureSpec.makeMeasureSpec((i3 - layoutParams.leftMargin) - layoutParams.rightMargin, 1073741824), android.view.View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                    }
                }
            }
        }
    }
}
