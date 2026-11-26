package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: CyberHudGaugeView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u00106\u001a\u000207H\u0002J\b\u00108\u001a\u000207H\u0014J\u0010\u00109\u001a\u0002072\u0006\u0010:\u001a\u00020;H\u0014J(\u0010<\u001a\u0002072\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u0007H\u0014J\u0010\u0010A\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020\u001aH\u0016J\u0006\u0010E\u001a\u000207R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n %*\u0004\u0018\u00010$0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010'\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u000e\u00101\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/j5evo/carlink/ui/view/CyberHudGaugeView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "activeCyanGlowPaint", "Landroid/graphics/Paint;", "activeCyanPaint", "activeRedGlowPaint", "activeRedPaint", "bitmapPaint", "dX", "", "dY", "dialBitmap", "Landroid/graphics/Bitmap;", "dialDstRect", "Landroid/graphics/RectF;", "dialSrcRect", "Landroid/graphics/Rect;", "dp", "isDragging", "", "leftMeterRect", "value", "powerLevel", "getPowerLevel", "()F", "setPowerLevel", "(F)V", "pulse", "pulseAnimator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "rightMeterRect", "showDigitalSpeed", "getShowDigitalSpeed", "()Z", "setShowDigitalSpeed", "(Z)V", "speedKmh", "getSpeedKmh", "()I", "setSpeedKmh", "(I)V", "startRawX", "startRawY", "textModePaint", "textSpeedPaint", "textUnitPaint", "loadDialBitmap", "", "onDetachedFromWindow", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", "h", "oldw", "oldh", "onTouchEvent", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "performClick", "triggerDemoSweep", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CyberHudGaugeView extends android.view.View {
    public static final int $stable = 8;
    private final android.graphics.Paint activeCyanGlowPaint;
    private final android.graphics.Paint activeCyanPaint;
    private final android.graphics.Paint activeRedGlowPaint;
    private final android.graphics.Paint activeRedPaint;
    private final android.graphics.Paint bitmapPaint;
    private float dX;
    private float dY;
    private android.graphics.Bitmap dialBitmap;
    private final android.graphics.RectF dialDstRect;
    private final android.graphics.Rect dialSrcRect;
    private final float dp;
    private boolean isDragging;
    private final android.graphics.RectF leftMeterRect;
    private float powerLevel;
    private float pulse;
    private final android.animation.ValueAnimator pulseAnimator;
    private final android.graphics.RectF rightMeterRect;
    private boolean showDigitalSpeed;
    private int speedKmh;
    private float startRawX;
    private float startRawY;
    private final android.graphics.Paint textModePaint;
    private final android.graphics.Paint textSpeedPaint;
    private final android.graphics.Paint textUnitPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CyberHudGaugeView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CyberHudGaugeView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getPowerLevel() {
        return this.powerLevel;
    }

    public final boolean getShowDigitalSpeed() {
        return this.showDigitalSpeed;
    }

    public final int getSpeedKmh() {
        return this.speedKmh;
    }

    public /* synthetic */ CyberHudGaugeView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CyberHudGaugeView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        float f = context.getResources().getDisplayMetrics().density;
        this.dp = f;
        this.speedKmh = androidx.compose.material3.MenuKt.InTransitionDuration;
        this.powerLevel = 0.75f;
        this.showDigitalSpeed = true;
        this.dialSrcRect = new android.graphics.Rect();
        this.dialDstRect = new android.graphics.RectF();
        this.leftMeterRect = new android.graphics.RectF();
        this.rightMeterRect = new android.graphics.RectF();
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        this.bitmapPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        paint2.setStrokeCap(android.graphics.Paint.Cap.BUTT);
        paint2.setColor(android.graphics.Color.argb(220, 0, 235, 255));
        this.activeCyanPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        paint3.setStrokeCap(android.graphics.Paint.Cap.BUTT);
        paint3.setColor(android.graphics.Color.argb(90, 0, 215, 255));
        this.activeCyanGlowPaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setStyle(android.graphics.Paint.Style.STROKE);
        paint4.setStrokeCap(android.graphics.Paint.Cap.BUTT);
        paint4.setColor(android.graphics.Color.argb(230, 255, 20, 60));
        this.activeRedPaint = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setStyle(android.graphics.Paint.Style.STROKE);
        paint5.setStrokeCap(android.graphics.Paint.Cap.BUTT);
        paint5.setColor(android.graphics.Color.argb(85, 255, 10, 50));
        this.activeRedGlowPaint = paint5;
        android.graphics.Paint paint6 = new android.graphics.Paint(1);
        paint6.setColor(android.graphics.Color.parseColor("#FF3B5C"));
        paint6.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint6.setTextSize(10.0f * f);
        paint6.setFakeBoldText(true);
        paint6.setLetterSpacing(0.18f);
        this.textModePaint = paint6;
        android.graphics.Paint paint7 = new android.graphics.Paint(1);
        paint7.setColor(-1);
        paint7.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint7.setTextSize(36.0f * f);
        paint7.setFakeBoldText(true);
        this.textSpeedPaint = paint7;
        android.graphics.Paint paint8 = new android.graphics.Paint(1);
        paint8.setColor(android.graphics.Color.parseColor("#40C4FF"));
        paint8.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint8.setTextSize(f * 12.0f);
        paint8.setLetterSpacing(0.1f);
        this.textUnitPaint = paint8;
        this.pulse = 1.0f;
        android.animation.ValueAnimator valueAnimatorOfFloat = android.animation.ValueAnimator.ofFloat(0.92f, 1.08f);
        valueAnimatorOfFloat.setDuration(1800L);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new android.view.animation.DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: com.j5evo.carlink.ui.view.CyberHudGaugeView$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                com.j5evo.carlink.ui.view.CyberHudGaugeView.pulseAnimator$lambda$9$lambda$8(this.f$0, valueAnimator);
            }
        });
        this.pulseAnimator = valueAnimatorOfFloat;
        loadDialBitmap();
        valueAnimatorOfFloat.start();
    }

    public final void setSpeedKmh(int i) {
        this.speedKmh = kotlin.ranges.RangesKt.coerceIn(i, 0, 240);
        postInvalidateOnAnimation();
    }

    public final void setPowerLevel(float f) {
        this.powerLevel = kotlin.ranges.RangesKt.coerceIn(f, 0.0f, 1.0f);
        postInvalidateOnAnimation();
    }

    public final void setShowDigitalSpeed(boolean z) {
        this.showDigitalSpeed = z;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pulseAnimator$lambda$9$lambda$8(com.j5evo.carlink.ui.view.CyberHudGaugeView this$0, android.animation.ValueAnimator it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        java.lang.Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.pulse = ((java.lang.Float) animatedValue).floatValue();
        this$0.postInvalidateOnAnimation();
    }

    private final void loadDialBitmap() {
        try {
            android.graphics.Bitmap bitmapDecodeResource = android.graphics.BitmapFactory.decodeResource(getResources(), com.j5evo.carlink.R.drawable.bg_cyber_hud_dial);
            this.dialBitmap = bitmapDecodeResource;
            if (bitmapDecodeResource != null) {
                this.dialSrcRect.set(0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight());
            }
        } catch (java.lang.Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.pulseAnimator.cancel();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float fMin = java.lang.Math.min(w, h);
        float f = w / 2.0f;
        float f2 = h / 2.0f;
        float f3 = fMin / 2.0f;
        this.dialDstRect.set(f - f3, f2 - f3, f + f3, f2 + f3);
        float f4 = f3 * 0.725f;
        float f5 = f - f4;
        float f6 = f2 - f4;
        float f7 = f + f4;
        float f8 = f2 + f4;
        this.leftMeterRect.set(f5, f6, f7, f8);
        this.rightMeterRect.set(f5, f6, f7, f8);
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float f = width / 2.0f;
        float f2 = height / 2.0f;
        if (java.lang.Math.min(width, height) / 2.0f <= 0.0f) {
            return;
        }
        android.graphics.Bitmap bitmap = this.dialBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.dialSrcRect, this.dialDstRect, this.bitmapPaint);
        }
        float f3 = this.dp * 6.0f;
        float f4 = this.pulse;
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(this.speedKmh / 220.0f, 0.0f, 1.0f) * 92.0f;
        if (fCoerceIn > 2.0f) {
            this.activeCyanGlowPaint.setStrokeWidth((this.dp * 4.0f) + f3);
            this.activeCyanGlowPaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceIn((int) (70 * f4), 30, 110), 0, 225, 255));
            canvas.drawArc(this.leftMeterRect, 120.0f, fCoerceIn, false, this.activeCyanGlowPaint);
            this.activeCyanPaint.setStrokeWidth(f3);
            canvas.drawArc(this.leftMeterRect, 120.0f, fCoerceIn, false, this.activeCyanPaint);
        }
        float f5 = this.powerLevel * 95.0f;
        if (f5 > 2.0f) {
            this.activeRedGlowPaint.setStrokeWidth((this.dp * 4.0f) + f3);
            this.activeRedGlowPaint.setColor(android.graphics.Color.argb(kotlin.ranges.RangesKt.coerceIn((int) (65 * f4), 30, 105), 255, 20, 60));
            canvas.drawArc(this.rightMeterRect, -30.0f, f5, false, this.activeRedGlowPaint);
            this.activeRedPaint.setStrokeWidth(f3);
            canvas.drawArc(this.rightMeterRect, -30.0f, f5, false, this.activeRedPaint);
        }
        if (this.showDigitalSpeed) {
            canvas.drawText("SPORT", f, f2 - (this.dp * 20.0f), this.textModePaint);
            canvas.drawText(java.lang.String.valueOf(this.speedKmh), f, (this.dp * 12.0f) + f2, this.textSpeedPaint);
            canvas.drawText("km/h", f, f2 + (this.dp * 28.0f), this.textUnitPaint);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.dX = getX() - event.getRawX();
            this.dY = getY() - event.getRawY();
            this.startRawX = event.getRawX();
            this.startRawY = event.getRawY();
            this.isDragging = false;
            android.view.ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            return true;
        }
        if (actionMasked == 1) {
            if (!this.isDragging) {
                performClick();
                triggerDemoSweep();
            }
            this.isDragging = false;
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return super.onTouchEvent(event);
            }
            this.isDragging = false;
            return true;
        }
        if (java.lang.Math.hypot(event.getRawX() - this.startRawX, event.getRawY() - this.startRawY) > this.dp * 6.0f) {
            this.isDragging = true;
        }
        if (this.isDragging) {
            float rawX = event.getRawX() + this.dX;
            float rawY = event.getRawY() + this.dY;
            android.view.ViewParent parent2 = getParent();
            android.view.ViewGroup viewGroup = parent2 instanceof android.view.ViewGroup ? (android.view.ViewGroup) parent2 : null;
            if (viewGroup != null && viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
                float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(viewGroup.getWidth() - getWidth(), 0.0f);
                float fCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(viewGroup.getHeight() - getHeight(), 0.0f);
                setX(kotlin.ranges.RangesKt.coerceIn(rawX, 0.0f, fCoerceAtLeast));
                setY(kotlin.ranges.RangesKt.coerceIn(rawY, 0.0f, fCoerceAtLeast2));
            } else {
                setX(rawX);
                setY(rawY);
            }
        }
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    public final void triggerDemoSweep() {
        android.animation.ValueAnimator valueAnimatorOfInt = android.animation.ValueAnimator.ofInt(this.speedKmh, 210, 45, androidx.compose.material3.MenuKt.InTransitionDuration);
        valueAnimatorOfInt.setDuration(1500L);
        valueAnimatorOfInt.setInterpolator(new android.view.animation.DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: com.j5evo.carlink.ui.view.CyberHudGaugeView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                com.j5evo.carlink.ui.view.CyberHudGaugeView.triggerDemoSweep$lambda$13$lambda$12(this.f$0, valueAnimator);
            }
        });
        android.animation.ValueAnimator valueAnimatorOfFloat = android.animation.ValueAnimator.ofFloat(this.powerLevel, 1.0f, 0.2f, 0.75f);
        valueAnimatorOfFloat.setDuration(1500L);
        valueAnimatorOfFloat.setInterpolator(new android.view.animation.DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: com.j5evo.carlink.ui.view.CyberHudGaugeView$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator) {
                com.j5evo.carlink.ui.view.CyberHudGaugeView.triggerDemoSweep$lambda$15$lambda$14(this.f$0, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void triggerDemoSweep$lambda$13$lambda$12(com.j5evo.carlink.ui.view.CyberHudGaugeView this$0, android.animation.ValueAnimator it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        java.lang.Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        this$0.setSpeedKmh(((java.lang.Integer) animatedValue).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void triggerDemoSweep$lambda$15$lambda$14(com.j5evo.carlink.ui.view.CyberHudGaugeView this$0, android.animation.ValueAnimator it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        java.lang.Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.setPowerLevel(((java.lang.Float) animatedValue).floatValue());
    }
}
