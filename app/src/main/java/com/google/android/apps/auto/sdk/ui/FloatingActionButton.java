package com.google.android.apps.auto.sdk.ui;

/* JADX INFO: loaded from: classes2.dex */
public class FloatingActionButton extends android.widget.ImageButton implements android.widget.Checkable {
    private static final int[] h = {android.R.attr.state_checked};
    private android.view.animation.Animation a;
    private android.view.animation.Animation b;
    private android.graphics.drawable.Drawable c;
    private com.google.android.apps.auto.sdk.ui.FloatingActionButton.b d;
    private boolean e;
    private boolean f;
    private com.google.android.apps.auto.sdk.ui.FloatingActionButton.OnCheckedChangeListener g;

    public interface OnCheckedChangeListener {
        void onCheckedChanged(com.google.android.apps.auto.sdk.ui.FloatingActionButton floatingActionButton, boolean z);
    }

    static final class a extends android.view.View.BaseSavedState {
        public static final android.os.Parcelable.Creator<com.google.android.apps.auto.sdk.ui.FloatingActionButton.a> CREATOR = new com.google.android.apps.auto.sdk.ui.d();
        boolean a;

        private a(android.os.Parcel parcel) {
            super(parcel);
            this.a = ((java.lang.Boolean) parcel.readValue(null)).booleanValue();
        }

        /* synthetic */ a(android.os.Parcel parcel, byte b) {
            this(parcel);
        }

        a(android.os.Parcelable parcelable) {
            super(parcelable);
        }

        public final java.lang.String toString() {
            java.lang.String hexString = java.lang.Integer.toHexString(java.lang.System.identityHashCode(this));
            return new java.lang.StringBuilder(java.lang.String.valueOf(hexString).length() + 47).append("FloatingActionButton.SavedState{").append(hexString).append(" checked=").append(this.a).append("}").toString();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeValue(java.lang.Boolean.valueOf(this.a));
        }
    }

    enum b {
        Custom(0, 0),
        Oval(1, com.google.android.apps.auto.sdk.ui.R.drawable.car_oval_button_ripple),
        Rectangular(2, com.google.android.apps.auto.sdk.ui.R.drawable.car_rectangular_button_ripple),
        Toggle(3, com.google.android.apps.auto.sdk.ui.R.drawable.car_toggle_button_ripple);

        final int b;

        b(int i, int i2) {
            this.b = i2;
        }
    }

    public FloatingActionButton(android.content.Context context) {
        this(context, null, com.google.android.apps.auto.sdk.ui.R.attr.carButtonStyle, 0);
    }

    public FloatingActionButton(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.apps.auto.sdk.ui.R.attr.carButtonStyle, 0);
    }

    public FloatingActionButton(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public FloatingActionButton(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        android.content.res.TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.google.android.apps.auto.sdk.ui.R.styleable.FloatingActionButton, i, i2);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.google.android.apps.auto.sdk.ui.R.styleable.FloatingActionButton_focusGainedAnimation, 0);
            if (resourceId != 0) {
                this.a = android.view.animation.AnimationUtils.loadAnimation(getContext(), resourceId);
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(com.google.android.apps.auto.sdk.ui.R.styleable.FloatingActionButton_focusLostAnimation, 0);
            if (resourceId2 != 0) {
                this.b = android.view.animation.AnimationUtils.loadAnimation(getContext(), resourceId2);
            }
            com.google.android.apps.auto.sdk.ui.FloatingActionButton.b bVar = com.google.android.apps.auto.sdk.ui.FloatingActionButton.b.values()[typedArrayObtainStyledAttributes.getInt(com.google.android.apps.auto.sdk.ui.R.styleable.FloatingActionButton_buttonType, 0)];
            this.d = bVar;
            this.c = bVar.b == 0 ? null : getContext().getDrawable(bVar.b);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArr = h;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(iArr.length + i);
        if (isChecked()) {
            mergeDrawableStates(iArrOnCreateDrawableState, iArr);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, android.graphics.Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            android.view.animation.Animation animation = this.a;
            if (animation != null) {
                startAnimation(animation);
                return;
            }
            return;
        }
        android.view.animation.Animation animation2 = this.b;
        if (animation2 != null) {
            startAnimation(animation2);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(android.os.Parcelable parcelable) {
        com.google.android.apps.auto.sdk.ui.FloatingActionButton.a aVar = (com.google.android.apps.auto.sdk.ui.FloatingActionButton.a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        setChecked(aVar.a);
        requestLayout();
    }

    @Override // android.view.View
    public android.os.Parcelable onSaveInstanceState() {
        com.google.android.apps.auto.sdk.ui.FloatingActionButton.a aVar = new com.google.android.apps.auto.sdk.ui.FloatingActionButton.a(super.onSaveInstanceState());
        aVar.a = isChecked();
        return aVar;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            android.view.animation.Animation animation = this.b;
            if (animation != null) {
                startAnimation(animation);
            }
            android.graphics.drawable.Drawable drawable = this.c;
            if (drawable != null) {
                setBackground(drawable);
            }
            java.lang.String strValueOf = java.lang.String.valueOf(getResources().getResourceEntryName(getId()));
            android.util.Log.i("FloatingActionButton", strValueOf.length() != 0 ? "id: ".concat(strValueOf) : new java.lang.String("id: "));
            java.lang.String strValueOf2 = java.lang.String.valueOf(this.d);
            android.util.Log.i("FloatingActionButton", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf2).length() + 7).append("mType: ").append(strValueOf2).toString());
            java.lang.String strValueOf3 = java.lang.String.valueOf(this.a);
            android.util.Log.i("FloatingActionButton", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf3).length() + 23).append("mFocusGainedAnimation: ").append(strValueOf3).toString());
            java.lang.String strValueOf4 = java.lang.String.valueOf(this.b);
            android.util.Log.i("FloatingActionButton", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf4).length() + 21).append("mFocusLostAnimation: ").append(strValueOf4).toString());
            java.lang.String strValueOf5 = java.lang.String.valueOf(this.c);
            android.util.Log.i("FloatingActionButton", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf5).length() + 13).append("mBackground: ").append(strValueOf5).toString());
            android.util.Log.i("FloatingActionButton", new java.lang.StringBuilder(17).append("mIsChecked: ").append(this.e).toString());
            android.util.Log.i("FloatingActionButton", new java.lang.StringBuilder(22).append("mIsBroadcasting: ").append(this.f).toString());
            java.lang.String strValueOf6 = java.lang.String.valueOf(this.g);
            android.util.Log.i("FloatingActionButton", new java.lang.StringBuilder(java.lang.String.valueOf(strValueOf6).length() + 26).append("mOnCheckedChangeListener: ").append(strValueOf6).toString());
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        refreshDrawableState();
        if (this.f) {
            return;
        }
        this.f = true;
        com.google.android.apps.auto.sdk.ui.FloatingActionButton.OnCheckedChangeListener onCheckedChangeListener = this.g;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(this, this.e);
        }
        this.f = false;
    }

    public void setOnCheckedChangeListener(com.google.android.apps.auto.sdk.ui.FloatingActionButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.g = onCheckedChangeListener;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (this.d == com.google.android.apps.auto.sdk.ui.FloatingActionButton.b.Toggle) {
            setChecked(!this.e);
        }
    }
}
