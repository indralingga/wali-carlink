package com.google.android.material.carousel;

/* JADX INFO: loaded from: classes2.dex */
interface Maskable {
    android.graphics.RectF getMaskRectF();

    @java.lang.Deprecated
    float getMaskXPercentage();

    void setMaskRectF(android.graphics.RectF rectF);

    @java.lang.Deprecated
    void setMaskXPercentage(float f);

    void setOnMaskChangedListener(com.google.android.material.carousel.OnMaskChangedListener onMaskChangedListener);
}
