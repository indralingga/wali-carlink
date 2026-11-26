package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: CyberGlassCardView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0014J(\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007H\u0014J\b\u00105\u001a\u00020-H\u0002J\b\u00106\u001a\u00020-H\u0002R$\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010!\u001a\u00020 2\u0006\u0010\t\u001a\u00020 @FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u00020 2\u0006\u0010\t\u001a\u00020 @FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R\u000e\u0010)\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/j5evo/carlink/ui/view/CyberGlassCardView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "accentColor", "getAccentColor", "()I", "setAccentColor", "(I)V", "bottomBloomPaint", "Landroid/graphics/Paint;", "bottomGlowPaint", "cardRect", "Landroid/graphics/RectF;", "clipPath", "Landroid/graphics/Path;", "", "cornerRadiusDp", "getCornerRadiusDp", "()F", "setCornerRadiusDp", "(F)V", "dp", "glassBodyPaint", "innerBevelPaint", "outerStrokePaint", "", "showBottomGlow", "getShowBottomGlow", "()Z", "setShowBottomGlow", "(Z)V", "showTopGlow", "getShowTopGlow", "setShowTopGlow", "specularGlarePaint", "strokeRect", "topGlowPaint", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", "h", "oldw", "oldh", "setupBounds", "setupShaders", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CyberGlassCardView extends android.widget.FrameLayout {
    public static final int $stable = 8;
    private int accentColor;
    private final android.graphics.Paint bottomBloomPaint;
    private final android.graphics.Paint bottomGlowPaint;
    private final android.graphics.RectF cardRect;
    private final android.graphics.Path clipPath;
    private float cornerRadiusDp;
    private final float dp;
    private final android.graphics.Paint glassBodyPaint;
    private final android.graphics.Paint innerBevelPaint;
    private final android.graphics.Paint outerStrokePaint;
    private boolean showBottomGlow;
    private boolean showTopGlow;
    private final android.graphics.Paint specularGlarePaint;
    private final android.graphics.RectF strokeRect;
    private final android.graphics.Paint topGlowPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CyberGlassCardView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CyberGlassCardView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getAccentColor() {
        return this.accentColor;
    }

    public final float getCornerRadiusDp() {
        return this.cornerRadiusDp;
    }

    public final boolean getShowBottomGlow() {
        return this.showBottomGlow;
    }

    public final boolean getShowTopGlow() {
        return this.showTopGlow;
    }

    public /* synthetic */ CyberGlassCardView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CyberGlassCardView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        float f = context.getResources().getDisplayMetrics().density;
        this.dp = f;
        this.accentColor = android.graphics.Color.parseColor("#00E5FF");
        this.cornerRadiusDp = 18.0f;
        this.showBottomGlow = true;
        this.showTopGlow = true;
        this.cardRect = new android.graphics.RectF();
        this.strokeRect = new android.graphics.RectF();
        this.clipPath = new android.graphics.Path();
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        this.glassBodyPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.FILL);
        this.specularGlarePaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        paint3.setStrokeWidth(1.0f * f);
        this.innerBevelPaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setStyle(android.graphics.Paint.Style.STROKE);
        paint4.setStrokeWidth(1.2f * f);
        this.outerStrokePaint = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setStyle(android.graphics.Paint.Style.STROKE);
        paint5.setStrokeWidth(2.0f * f);
        paint5.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.topGlowPaint = paint5;
        android.graphics.Paint paint6 = new android.graphics.Paint(1);
        paint6.setStyle(android.graphics.Paint.Style.STROKE);
        paint6.setStrokeWidth(2.2f * f);
        paint6.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.bottomGlowPaint = paint6;
        android.graphics.Paint paint7 = new android.graphics.Paint(1);
        paint7.setStyle(android.graphics.Paint.Style.STROKE);
        paint7.setStrokeWidth(f * 6.0f);
        paint7.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.bottomBloomPaint = paint7;
        setWillNotDraw(false);
    }

    public final void setAccentColor(int i) {
        this.accentColor = i;
        setupShaders();
        invalidate();
    }

    public final void setCornerRadiusDp(float f) {
        this.cornerRadiusDp = f;
        setupBounds();
        invalidate();
    }

    public final void setShowBottomGlow(boolean z) {
        this.showBottomGlow = z;
        invalidate();
    }

    public final void setShowTopGlow(boolean z) {
        this.showTopGlow = z;
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        setupBounds();
        setupShaders();
    }

    private final void setupBounds() {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        this.cardRect.set(0.0f, 0.0f, width, height);
        float strokeWidth = this.outerStrokePaint.getStrokeWidth() / 2.0f;
        this.strokeRect.set(strokeWidth, strokeWidth, width - strokeWidth, height - strokeWidth);
        float f = this.cornerRadiusDp * this.dp;
        this.clipPath.reset();
        this.clipPath.addRoundRect(this.cardRect, f, f, android.graphics.Path.Direction.CW);
    }

    private final void setupShaders() {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        this.glassBodyPaint.setShader(new android.graphics.RadialGradient(width * 0.82f, 0.05f * (-height), width * 1.15f, new int[]{android.graphics.Color.argb(72, 28, 55, 88), android.graphics.Color.argb(48, 14, 28, 46), android.graphics.Color.argb(34, 8, 18, 30), android.graphics.Color.argb(26, 6, 12, 22)}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        this.specularGlarePaint.setShader(new android.graphics.LinearGradient(width * 0.42f, 0.0f, width * 1.02f, height * 0.6f, new int[]{android.graphics.Color.argb(0, 255, 255, 255), android.graphics.Color.argb(14, com.j5evo.carlink.ui.view.Custom2ClusterGaugeView.MAX_SPEED, 220, 255), android.graphics.Color.argb(28, 255, 255, 255), android.graphics.Color.argb(12, com.j5evo.carlink.ui.view.Custom2ClusterGaugeView.MAX_SPEED, 220, 255), android.graphics.Color.argb(0, 255, 255, 255)}, new float[]{0.0f, 0.45f, 0.55f, 0.65f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        this.innerBevelPaint.setShader(new android.graphics.LinearGradient(0.0f, 0.0f, width, 0.0f, new int[]{android.graphics.Color.argb(15, 255, 255, 255), android.graphics.Color.argb(45, 255, 255, 255), android.graphics.Color.argb(95, 255, 255, 255), android.graphics.Color.argb(35, 255, 255, 255)}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        this.outerStrokePaint.setShader(new android.graphics.LinearGradient(0.0f, 0.0f, width, height, new int[]{android.graphics.Color.argb(105, 255, 255, 255), android.graphics.Color.argb(45, 90, 150, 200), android.graphics.Color.argb(60, 60, 110, 160), android.graphics.Color.argb(30, 140, 190, 230)}, new float[]{0.0f, 0.35f, 0.7f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        int iRed = android.graphics.Color.red(this.accentColor);
        int iGreen = android.graphics.Color.green(this.accentColor);
        int iBlue = android.graphics.Color.blue(this.accentColor);
        this.topGlowPaint.setShader(new android.graphics.LinearGradient(0.0f, 0.0f, width, 0.0f, new int[]{android.graphics.Color.argb(0, iRed, iGreen, iBlue), android.graphics.Color.argb(140, iRed, iGreen, iBlue), android.graphics.Color.argb(255, iRed, iGreen, iBlue), android.graphics.Color.argb(140, iRed, iGreen, iBlue), android.graphics.Color.argb(0, iRed, iGreen, iBlue)}, new float[]{0.08f, 0.3f, 0.5f, 0.7f, 0.92f}, android.graphics.Shader.TileMode.CLAMP));
        this.bottomGlowPaint.setShader(new android.graphics.LinearGradient(0.0f, height, width, height, new int[]{android.graphics.Color.argb(0, iRed, iGreen, iBlue), android.graphics.Color.argb(160, iRed, iGreen, iBlue), android.graphics.Color.argb(255, iRed, iGreen, iBlue), android.graphics.Color.argb(160, iRed, iGreen, iBlue), android.graphics.Color.argb(0, iRed, iGreen, iBlue)}, new float[]{0.12f, 0.35f, 0.5f, 0.65f, 0.88f}, android.graphics.Shader.TileMode.CLAMP));
        this.bottomBloomPaint.setShader(new android.graphics.LinearGradient(0.0f, height, width, height, new int[]{android.graphics.Color.argb(0, iRed, iGreen, iBlue), android.graphics.Color.argb(60, iRed, iGreen, iBlue), android.graphics.Color.argb(130, iRed, iGreen, iBlue), android.graphics.Color.argb(60, iRed, iGreen, iBlue), android.graphics.Color.argb(0, iRed, iGreen, iBlue)}, new float[]{0.15f, 0.35f, 0.5f, 0.65f, 0.85f}, android.graphics.Shader.TileMode.CLAMP));
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.cornerRadiusDp * this.dp;
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.clipPath);
        canvas.drawRoundRect(this.cardRect, f, f, this.glassBodyPaint);
        canvas.drawRect(this.cardRect, this.specularGlarePaint);
        float f2 = this.strokeRect.left;
        float f3 = f * 1.1f;
        float f4 = this.dp;
        float f5 = width - f3;
        canvas.drawLine(f3, (f4 * 0.8f) + f2, f5, f2 + (f4 * 0.8f), this.innerBevelPaint);
        canvas.restoreToCount(iSave);
        canvas.drawRoundRect(this.strokeRect, f, f, this.outerStrokePaint);
        if (this.showTopGlow) {
            canvas.drawLine(f3, f2, f5, f2, this.topGlowPaint);
        }
        if (this.showBottomGlow) {
            float f6 = this.strokeRect.bottom;
            float f7 = f * 1.2f;
            float f8 = width - f7;
            canvas.drawLine(f7, f6, f8, f6, this.bottomBloomPaint);
            canvas.drawLine(f7, f6, f8, f6, this.bottomGlowPaint);
        }
        super.onDraw(canvas);
    }
}
