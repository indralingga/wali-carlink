package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: Custom2PerspectiveMapView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u001dH\u0014J\u0010\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0014J(\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0014J\b\u0010'\u001a\u00020\u001dH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/j5evo/carlink/ui/view/Custom2PerspectiveMapView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "dp", "", "floorPaint", "Landroid/graphics/Paint;", "gridPaint", "mountainPaint", "mountainPath", "Landroid/graphics/Path;", "pointerCorePaint", "pointerPaint", "pointerPath", "pulseAnimator", "Landroid/animation/ValueAnimator;", "pulseFraction", "pulsePaint", "routeCorePaint", "routeGlowPaint", "routePath", "skyPaint", "onAttachedToWindow", "", "onDetachedFromWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", "h", "oldw", "oldh", "startPulseAnimation", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Custom2PerspectiveMapView extends android.view.View {
    public static final int $stable = 8;
    private final float dp;
    private final android.graphics.Paint floorPaint;
    private final android.graphics.Paint gridPaint;
    private final android.graphics.Paint mountainPaint;
    private final android.graphics.Path mountainPath;
    private final android.graphics.Paint pointerCorePaint;
    private final android.graphics.Paint pointerPaint;
    private final android.graphics.Path pointerPath;
    private android.animation.ValueAnimator pulseAnimator;
    private float pulseFraction;
    private final android.graphics.Paint pulsePaint;
    private final android.graphics.Paint routeCorePaint;
    private final android.graphics.Paint routeGlowPaint;
    private final android.graphics.Path routePath;
    private final android.graphics.Paint skyPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Custom2PerspectiveMapView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Custom2PerspectiveMapView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ Custom2PerspectiveMapView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Custom2PerspectiveMapView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        float f = context.getResources().getDisplayMetrics().density;
        this.dp = f;
        this.skyPaint = new android.graphics.Paint(1);
        this.floorPaint = new android.graphics.Paint(1);
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f * f);
        paint.setColor(android.graphics.Color.parseColor("#241A4068"));
        this.gridPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.FILL);
        paint2.setColor(android.graphics.Color.parseColor("#150A1828"));
        this.mountainPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        paint3.setStrokeWidth(10.0f * f);
        paint3.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint3.setStrokeJoin(android.graphics.Paint.Join.ROUND);
        paint3.setColor(android.graphics.Color.parseColor("#5000E5FF"));
        this.routeGlowPaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setStyle(android.graphics.Paint.Style.STROKE);
        paint4.setStrokeWidth(3.6f * f);
        paint4.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint4.setStrokeJoin(android.graphics.Paint.Join.ROUND);
        paint4.setColor(android.graphics.Color.parseColor("#00E5FF"));
        this.routeCorePaint = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setStyle(android.graphics.Paint.Style.FILL);
        paint5.setColor(android.graphics.Color.parseColor("#00E5FF"));
        this.pointerPaint = paint5;
        android.graphics.Paint paint6 = new android.graphics.Paint(1);
        paint6.setStyle(android.graphics.Paint.Style.FILL);
        paint6.setColor(-1);
        this.pointerCorePaint = paint6;
        android.graphics.Paint paint7 = new android.graphics.Paint(1);
        paint7.setStyle(android.graphics.Paint.Style.STROKE);
        paint7.setStrokeWidth(f * 1.8f);
        paint7.setColor(android.graphics.Color.parseColor("#6000E5FF"));
        this.pulsePaint = paint7;
        this.routePath = new android.graphics.Path();
        this.mountainPath = new android.graphics.Path();
        this.pointerPath = new android.graphics.Path();
        setWillNotDraw(false);
        startPulseAnimation();
    }

    private final void startPulseAnimation() {
        android.animation.ValueAnimator valueAnimator = this.pulseAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        android.animation.ValueAnimator valueAnimatorOfFloat = android.animation.ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2400L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new android.view.animation.LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: com.j5evo.carlink.ui.view.Custom2PerspectiveMapView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator2) {
                com.j5evo.carlink.ui.view.Custom2PerspectiveMapView.startPulseAnimation$lambda$8$lambda$7(this.f$0, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        this.pulseAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPulseAnimation$lambda$8$lambda$7(com.j5evo.carlink.ui.view.Custom2PerspectiveMapView this$0, android.animation.ValueAnimator anim) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(anim, "anim");
        java.lang.Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.pulseFraction = ((java.lang.Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        android.animation.ValueAnimator valueAnimator = this.pulseAnimator;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            startPulseAnimation();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        android.animation.ValueAnimator valueAnimator = this.pulseAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float f = w;
        float f2 = h;
        if (f <= 0.0f || f2 <= 0.0f) {
            return;
        }
        float f3 = 0.28f * f2;
        this.skyPaint.setShader(new android.graphics.LinearGradient(0.0f, 0.0f, 0.0f, f3, android.graphics.Color.parseColor("#060E18"), android.graphics.Color.parseColor("#0D1E30"), android.graphics.Shader.TileMode.CLAMP));
        this.floorPaint.setShader(new android.graphics.LinearGradient(0.0f, f3, 0.0f, f2, android.graphics.Color.parseColor("#081422"), android.graphics.Color.parseColor("#040A12"), android.graphics.Shader.TileMode.CLAMP));
        this.routeCorePaint.setShader(new android.graphics.LinearGradient(0.0f, f2, 0.0f, f3, new int[]{android.graphics.Color.parseColor("#00E5FF"), android.graphics.Color.parseColor("#29B6F6"), android.graphics.Color.parseColor("#0288D1"), android.graphics.Color.parseColor("#00E5FF")}, (float[]) null, android.graphics.Shader.TileMode.CLAMP));
        this.mountainPath.reset();
        this.mountainPath.moveTo(0.0f, f3);
        this.mountainPath.lineTo(0.22f * f, f3 - (this.dp * 14.0f));
        this.mountainPath.lineTo(0.45f * f, f3 - (this.dp * 6.0f));
        this.mountainPath.lineTo(0.68f * f, f3 - (this.dp * 18.0f));
        this.mountainPath.lineTo(0.88f * f, f3 - (this.dp * 8.0f));
        this.mountainPath.lineTo(f, f3 - (this.dp * 12.0f));
        this.mountainPath.lineTo(f, f3);
        this.mountainPath.close();
        this.routePath.reset();
        float f4 = 0.51f * f;
        float f5 = f3 + (this.dp * 2.0f);
        this.routePath.moveTo(f4, 0.95f * f2);
        this.routePath.cubicTo(f4 - (this.dp * 6.0f), f2 * 0.72f, f * 0.46f, f2 * 0.52f, f * 0.6f, f2 * 0.4f);
        this.routePath.quadTo(f * 0.56f, f2 * 0.32f, 0.5f * f, f5);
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
        float f = height * 0.28f;
        float f2 = width * 0.5f;
        canvas.drawRect(0.0f, 0.0f, width, f, this.skyPaint);
        canvas.drawPath(this.mountainPath, this.mountainPaint);
        this.gridPaint.setColor(android.graphics.Color.parseColor("#3340C4FF"));
        this.gridPaint.setStrokeWidth(this.dp * 1.2f);
        canvas.drawLine(0.0f, f, width, f, this.gridPaint);
        canvas.drawRect(0.0f, f, width, height, this.floorPaint);
        this.gridPaint.setColor(android.graphics.Color.parseColor("#1C3868A0"));
        this.gridPaint.setStrokeWidth(this.dp * 0.9f);
        int i = 0;
        while (true) {
            canvas.drawLine(f2, f, ((i - 2) * width) / 10, height, this.gridPaint);
            if (i == 14) {
                break;
            } else {
                i++;
            }
        }
        float[] fArr = {0.04f, 0.09f, 0.16f, 0.25f, 0.37f, 0.52f, 0.7f, 0.9f};
        for (int i2 = 0; i2 < 8; i2++) {
            float f3 = fArr[i2];
            float f4 = f + ((height - f) * f3);
            this.gridPaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceIn((int) (25 + (f3 * 60)), 20, 90), 40, 150, 240));
            canvas.drawLine(0.0f, f4, width, f4, this.gridPaint);
        }
        canvas.drawPath(this.routePath, this.routeGlowPaint);
        canvas.drawPath(this.routePath, this.routeCorePaint);
        float f5 = width * 0.51f;
        float f6 = height * 0.72f;
        float f7 = this.dp;
        float f8 = this.pulseFraction;
        this.pulsePaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceIn((int) ((1.0f - f8) * 160), 0, 255), 0, 229, 255));
        canvas.drawCircle(f5, f6, (f7 * 8.0f) + (((26.0f * f7) - (f7 * 8.0f)) * f8), this.pulsePaint);
        this.pointerPath.reset();
        float f9 = this.dp * 14.0f;
        this.pointerPath.moveTo(f5, f6 - (0.9f * f9));
        float f10 = 0.7f * f9;
        float f11 = f6 + f10;
        this.pointerPath.lineTo(f5 + f10, f11);
        this.pointerPath.lineTo(f5, (f9 * 0.3f) + f6);
        this.pointerPath.lineTo(f5 - f10, f11);
        this.pointerPath.close();
        this.pointerPaint.setColor(android.graphics.Color.parseColor("#00E5FF"));
        canvas.drawPath(this.pointerPath, this.pointerPaint);
        this.pointerPath.reset();
        float f12 = this.dp * 8.0f;
        this.pointerPath.moveTo(f5, f6 - (0.85f * f12));
        float f13 = 0.6f * f12;
        float f14 = f6 + f13;
        this.pointerPath.lineTo(f5 + f13, f14);
        this.pointerPath.lineTo(f5, f6 + (f12 * 0.25f));
        this.pointerPath.lineTo(f5 - f13, f14);
        this.pointerPath.close();
        canvas.drawPath(this.pointerPath, this.pointerCorePaint);
    }
}
