package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: CardBorderVisualizerFrameLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020%H\u0014J\u000e\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0013J\u0016\u0010(\u001a\u00020 2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u0013J\u000e\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020-R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/j5evo/carlink/ui/view/CardBorderVisualizerFrameLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "beatEnergy", "", "bloomPaint", "Landroid/graphics/Paint;", "cardRect", "Landroid/graphics/RectF;", "glassBevelPaint", "glassInnerRect", "idlePhase", "isLightMode", "", "value", "isOemLuxuryTheme", "()Z", "setOemLuxuryTheme", "(Z)V", "isPlaying", "softGlowEdgePaint", "strobeIntensity", "strobePaint", "targetBeatEnergy", "themePrimaryColor", "applyTheme", "", "theme", "Lcom/j5evo/carlink/theme/DashboardTheme;", "dispatchDraw", "canvas", "Landroid/graphics/Canvas;", "setPlaying", "playing", "triggerRhythmPulse", "baseEnergy", "isBassHit", "updateFft", "data", "", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CardBorderVisualizerFrameLayout extends android.widget.FrameLayout {
    public static final int $stable = 8;
    private float beatEnergy;
    private final android.graphics.Paint bloomPaint;
    private final android.graphics.RectF cardRect;
    private final android.graphics.Paint glassBevelPaint;
    private final android.graphics.RectF glassInnerRect;
    private float idlePhase;
    private boolean isLightMode;
    private boolean isOemLuxuryTheme;
    private boolean isPlaying;
    private final android.graphics.Paint softGlowEdgePaint;
    private float strobeIntensity;
    private final android.graphics.Paint strobePaint;
    private float targetBeatEnergy;
    private int themePrimaryColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardBorderVisualizerFrameLayout(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardBorderVisualizerFrameLayout(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: isOemLuxuryTheme, reason: from getter */
    public final boolean getIsOemLuxuryTheme() {
        return this.isOemLuxuryTheme;
    }

    public /* synthetic */ CardBorderVisualizerFrameLayout(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardBorderVisualizerFrameLayout(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.beatEnergy = 0.12f;
        this.targetBeatEnergy = 0.12f;
        this.themePrimaryColor = android.graphics.Color.parseColor("#00E5FF");
        this.cardRect = new android.graphics.RectF();
        this.glassInnerRect = new android.graphics.RectF();
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        this.bloomPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.STROKE);
        paint2.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.softGlowEdgePaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        this.glassBevelPaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setStyle(android.graphics.Paint.Style.STROKE);
        this.strobePaint = paint4;
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final void applyTheme(com.j5evo.carlink.theme.DashboardTheme theme) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(theme, "theme");
        this.themePrimaryColor = theme.getPrimaryColor();
        this.isLightMode = theme.getIsLightMode();
        postInvalidateOnAnimation();
    }

    public final void setOemLuxuryTheme(boolean z) {
        this.isOemLuxuryTheme = z;
        postInvalidateOnAnimation();
    }

    public final void setPlaying(boolean playing) {
        if (this.isPlaying != playing) {
            this.isPlaying = playing;
            if (!playing) {
                this.targetBeatEnergy = 0.1f;
                this.strobeIntensity = 0.0f;
            }
            postInvalidateOnAnimation();
        }
    }

    public final void updateFft(float[] data) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        if (!this.isPlaying || data.length == 0) {
            return;
        }
        int iMin = java.lang.Math.min(data.length, 10);
        float f = 0.0f;
        for (int i = 0; i < iMin; i++) {
            f += data[i];
        }
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(f / iMin, 0.1f, 1.0f);
        this.targetBeatEnergy = fCoerceIn;
        if (fCoerceIn > 0.65f && this.strobeIntensity < 0.5f) {
            this.strobeIntensity = kotlin.ranges.RangesKt.coerceAtMost(fCoerceIn * 0.7f, 1.0f);
        }
        postInvalidateOnAnimation();
    }

    public final void triggerRhythmPulse(float baseEnergy, boolean isBassHit) {
        if (this.isPlaying) {
            this.targetBeatEnergy = kotlin.ranges.RangesKt.coerceIn(baseEnergy, 0.18f, 1.0f);
            if (isBassHit) {
                this.strobeIntensity = 0.8f;
            } else if (this.strobeIntensity < 0.25f) {
                this.strobeIntensity = 0.25f;
            }
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getChildCount() == 0) {
            super.dispatchDraw(canvas);
            return;
        }
        android.view.View childAt = getChildAt(0);
        float f = getResources().getDisplayMetrics().density;
        float f2 = f * 28.0f;
        this.cardRect.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
        float fWidth = this.cardRect.width();
        float fHeight = this.cardRect.height();
        if (fWidth <= 0.0f || fHeight <= 0.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        if (this.isPlaying) {
            float f3 = this.targetBeatEnergy;
            float f4 = this.beatEnergy;
            if (f3 > f4) {
                this.beatEnergy = f4 + ((f3 - f4) * 0.4f);
            } else {
                this.beatEnergy = f4 + ((f3 - f4) * 0.1f);
            }
            this.strobeIntensity = kotlin.ranges.RangesKt.coerceAtLeast(this.strobeIntensity * 0.88f, 0.0f);
        } else {
            this.beatEnergy = kotlin.ranges.RangesKt.coerceAtLeast(this.beatEnergy - 0.03f, 0.08f);
            this.strobeIntensity = kotlin.ranges.RangesKt.coerceAtLeast(this.strobeIntensity - 0.08f, 0.0f);
            this.idlePhase = (this.idlePhase + 0.03f) % 6.2831855f;
        }
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn((!this.isPlaying ? ((float) java.lang.Math.sin(this.idlePhase)) * 0.05f : 0.0f) + 0.85f + ((this.isPlaying ? this.beatEnergy : 0.1f) * 0.25f) + (this.strobeIntensity * 0.35f), 0.65f, 1.35f);
        float f5 = this.cardRect.left + (0.54f * fWidth);
        float f6 = this.beatEnergy;
        float f7 = (0.3f * fWidth) + (0.03f * f6 * fWidth);
        float f8 = ((f6 * 4.0f) + 16.0f + (this.strobeIntensity * 6.0f)) * f;
        int iCoerceIn = this.isLightMode ? 0 : kotlin.ranges.RangesKt.coerceIn((int) (110 * fCoerceIn), 40, 160);
        int iRed = android.graphics.Color.red(this.themePrimaryColor);
        int iGreen = android.graphics.Color.green(this.themePrimaryColor);
        int iBlue = android.graphics.Color.blue(this.themePrimaryColor);
        int iArgb = android.graphics.Color.argb(iCoerceIn, iRed, iGreen, iBlue);
        float f9 = iCoerceIn;
        this.bloomPaint.setShader(new android.graphics.RadialGradient(0.0f, 0.0f, f7, new int[]{iArgb, android.graphics.Color.argb((int) (0.65f * f9), iRed, iGreen, iBlue), android.graphics.Color.argb((int) (f9 * 0.28f), iRed, iGreen, iBlue), 0}, new float[]{0.0f, 0.3f, 0.65f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        canvas.save();
        canvas.translate(f5, this.cardRect.top);
        float f10 = f8 / f7;
        canvas.scale(1.0f, f10);
        canvas.drawCircle(0.0f, 0.0f, f7, this.bloomPaint);
        canvas.restore();
        canvas.save();
        canvas.translate(f5, this.cardRect.bottom);
        canvas.scale(1.0f, f10);
        canvas.drawCircle(0.0f, 0.0f, f7, this.bloomPaint);
        canvas.restore();
        super.dispatchDraw(canvas);
        float f11 = 1.0f * f;
        this.glassInnerRect.set(this.cardRect.left + f11, this.cardRect.top + f11, this.cardRect.right - f11, this.cardRect.bottom - f11);
        float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(f2 - f11, 0.0f);
        this.glassBevelPaint.setShader(new android.graphics.LinearGradient(0.0f, this.glassInnerRect.top, 0.0f, this.glassInnerRect.bottom, new int[]{android.graphics.Color.argb(70, 255, 255, 255), android.graphics.Color.argb(20, 255, 255, 255), 0, android.graphics.Color.argb(25, iRed, iGreen, iBlue)}, new float[]{0.0f, 0.18f, 0.7f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        this.glassBevelPaint.setStrokeWidth(f11);
        canvas.drawRoundRect(this.glassInnerRect, fCoerceAtLeast, fCoerceAtLeast, this.glassBevelPaint);
        float f12 = f7 * 0.85f;
        int iCoerceIn2 = this.isLightMode ? 0 : kotlin.ranges.RangesKt.coerceIn((int) (130 * fCoerceIn), 60, com.j5evo.carlink.ui.view.Custom2ClusterGaugeView.MAX_SPEED);
        float f13 = f5 - f12;
        float f14 = f5 + f12;
        int i = (int) (iCoerceIn2 * 0.5f);
        this.softGlowEdgePaint.setShader(new android.graphics.LinearGradient(f13, 0.0f, f14, 0.0f, new int[]{0, android.graphics.Color.argb(i, iRed, iGreen, iBlue), android.graphics.Color.argb(iCoerceIn2, iRed, iGreen, iBlue), android.graphics.Color.argb(i, iRed, iGreen, iBlue), 0}, new float[]{0.0f, 0.22f, 0.5f, 0.78f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        this.softGlowEdgePaint.setStrokeWidth(1.8f * f);
        canvas.drawLine(f13, this.cardRect.top, f14, this.cardRect.top, this.softGlowEdgePaint);
        canvas.drawLine(f13, this.cardRect.bottom, f14, this.cardRect.bottom, this.softGlowEdgePaint);
        float f15 = this.strobeIntensity;
        if (f15 > 0.05f) {
            int iCoerceIn3 = kotlin.ranges.RangesKt.coerceIn((int) (f15 * 90), 0, androidx.compose.material3.MenuKt.InTransitionDuration);
            this.strobePaint.setColor(-1);
            this.strobePaint.setAlpha(iCoerceIn3);
            this.strobePaint.setStrokeWidth(((this.strobeIntensity * 2.0f) + 2.0f) * f);
            canvas.drawRoundRect(this.cardRect, f2, f2, this.strobePaint);
        }
        postInvalidateOnAnimation();
    }
}
