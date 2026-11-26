package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: Custom2GlowSliderView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0014R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/j5evo/carlink/ui/view/Custom2GlowSliderView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "", "max", "getMax", "()F", "setMax", "(F)V", "progress", "getProgress", "setProgress", "progressPaint", "Landroid/graphics/Paint;", "progressRect", "Landroid/graphics/RectF;", "thumbCorePaint", "thumbGlowPaint", "thumbOuterPaint", "trackPaint", "trackRect", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Custom2GlowSliderView extends android.view.View {
    public static final int $stable = 8;
    private float max;
    private float progress;
    private final android.graphics.Paint progressPaint;
    private final android.graphics.RectF progressRect;
    private final android.graphics.Paint thumbCorePaint;
    private final android.graphics.Paint thumbGlowPaint;
    private final android.graphics.Paint thumbOuterPaint;
    private final android.graphics.Paint trackPaint;
    private final android.graphics.RectF trackRect;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Custom2GlowSliderView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Custom2GlowSliderView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getMax() {
        return this.max;
    }

    public final float getProgress() {
        return this.progress;
    }

    public /* synthetic */ Custom2GlowSliderView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Custom2GlowSliderView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.progress = 50.0f;
        this.max = 100.0f;
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        paint.setColor(android.graphics.Color.parseColor("#152238"));
        this.trackPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.FILL);
        this.progressPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.FILL);
        paint3.setColor(android.graphics.Color.parseColor("#4D00E5FF"));
        this.thumbGlowPaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setStyle(android.graphics.Paint.Style.FILL);
        paint4.setColor(android.graphics.Color.parseColor("#00E5FF"));
        this.thumbOuterPaint = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setStyle(android.graphics.Paint.Style.FILL);
        paint5.setColor(android.graphics.Color.parseColor("#FFFFFF"));
        this.thumbCorePaint = paint5;
        this.trackRect = new android.graphics.RectF();
        this.progressRect = new android.graphics.RectF();
    }

    public final void setProgress(float f) {
        this.progress = kotlin.ranges.RangesKt.coerceIn(f, 0.0f, this.max);
        postInvalidateOnAnimation();
    }

    public final void setMax(float f) {
        if (f <= 0.0f) {
            f = 100.0f;
        }
        this.max = f;
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        float f2 = 10.0f * f;
        float f3 = 6.0f * f;
        float f4 = height / 2.0f;
        float f5 = f3 / 2.0f;
        float f6 = f4 - f5;
        float f7 = f4 + f5;
        float f8 = width - f2;
        float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(f8 - f2, 1.0f);
        this.trackRect.set(f2, f6, f8, f7);
        canvas.drawRoundRect(this.trackRect, f5, f5, this.trackPaint);
        float fCoerceIn = f2 + (fCoerceAtLeast * kotlin.ranges.RangesKt.coerceIn(this.progress / this.max, 0.0f, 1.0f));
        this.progressRect.set(f2, f6, kotlin.ranges.RangesKt.coerceAtLeast(fCoerceIn, f3 + f2), f7);
        this.progressPaint.setShader(new android.graphics.LinearGradient(f2, f4, kotlin.ranges.RangesKt.coerceAtLeast(fCoerceIn, 1.0f + f2), f4, android.graphics.Color.parseColor("#0088FF"), android.graphics.Color.parseColor("#00E5FF"), android.graphics.Shader.TileMode.CLAMP));
        canvas.drawRoundRect(this.progressRect, f5, f5, this.progressPaint);
        float fCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(fCoerceIn, f2, f8);
        canvas.drawCircle(fCoerceIn2, f4, 9.0f * f, this.thumbGlowPaint);
        canvas.drawCircle(fCoerceIn2, f4, 5.0f * f, this.thumbOuterPaint);
        canvas.drawCircle(fCoerceIn2, f4, f * 2.2f, this.thumbCorePaint);
    }
}
