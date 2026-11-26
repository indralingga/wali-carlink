package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: Custom2ClusterGaugeView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 b2\u00020\u0001:\u0001bB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u001bH\u0002J\u0010\u0010M\u001a\u00020K2\u0006\u0010N\u001a\u00020OH\u0002J(\u0010P\u001a\u00020K2\u0006\u0010N\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020\u001bH\u0002J(\u0010T\u001a\u00020K2\u0006\u0010N\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020\u001bH\u0002J\u0010\u0010U\u001a\u00020K2\u0006\u0010N\u001a\u00020OH\u0002J(\u0010V\u001a\u00020K2\u0006\u0010N\u001a\u00020O2\u0006\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u001bH\u0002J\u0010\u0010X\u001a\u00020K2\u0006\u0010N\u001a\u00020OH\u0014J(\u0010Y\u001a\u00020K2\u0006\u0010Z\u001a\u00020\u00072\u0006\u0010[\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\u0007H\u0014J\u0010\u0010^\u001a\u00020#2\u0006\u0010_\u001a\u00020`H\u0016J\u0006\u0010a\u001a\u00020KR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\u001d@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020#@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010*\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010\u0013R$\u0010-\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0011\"\u0004\b/\u0010\u0013R$\u00100\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0011\"\u0004\b2\u0010\u0013R\u000e\u00103\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010:\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0011\"\u0004\b<\u0010\u0013R\u000e\u0010=\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/j5evo/carlink/ui/view/Custom2ClusterGaugeView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "batteryArcActivePaint", "Landroid/graphics/Paint;", "batteryArcBounds", "Landroid/graphics/RectF;", "batteryArcTrackPaint", "value", "batterySoc", "getBatterySoc", "()I", "setBatterySoc", "(I)V", "bgGlowPaint", "demoAnimator", "Landroid/animation/ValueAnimator;", "dialBgPaint", "dialBounds", "dialRimPaint", "displaySpeed", "", "dp", "", "gear", "getGear", "()Ljava/lang/String;", "setGear", "(Ljava/lang/String;)V", "", "isReady", "()Z", "setReady", "(Z)V", "leftWingMeterBounds", "leftWingOuterBounds", "powerKw", "getPowerKw", "setPowerKw", "pwrPercent", "getPwrPercent", "setPwrPercent", "rangeKm", "getRangeKm", "setRangeKm", "rightWingMeterBounds", "rightWingOuterBounds", "speedAnimator", "speedArcBounds", "speedArcGlowPaint", "speedArcPaint", "speedArcTrackPaint", "speedKmh", "getSpeedKmh", "setSpeedKmh", "speedTipFlarePaint", "textGearPaint", "textRangePaint", "textReadyPaint", "textSpeedPaint", "textUnitPaint", "textWingHeaderPaint", "textWingUnitPaint", "textWingValPaint", "tickPaint", "wingActivePaint", "wingGuidePaint", "wingTrackPaint", "animateToSpeed", "", androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_TARGET, "drawBatteryArc", "canvas", "Landroid/graphics/Canvas;", "drawLeftWing", "cx", "cy", "dialR", "drawRightWing", "drawSpeedArc", "drawTicks", "tickOuterR", "onDraw", "onSizeChanged", "w", "h", "oldw", "oldh", "onTouchEvent", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "runDemoSequence", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Custom2ClusterGaugeView extends android.view.View {
    public static final int MAX_SPEED = 180;
    public static final float SPEED_START_ANGLE = 135.0f;
    public static final float SPEED_SWEEP_ANGLE = 270.0f;
    private final android.graphics.Paint batteryArcActivePaint;
    private final android.graphics.RectF batteryArcBounds;
    private final android.graphics.Paint batteryArcTrackPaint;
    private int batterySoc;
    private final android.graphics.Paint bgGlowPaint;
    private android.animation.ValueAnimator demoAnimator;
    private final android.graphics.Paint dialBgPaint;
    private final android.graphics.RectF dialBounds;
    private final android.graphics.Paint dialRimPaint;
    private float displaySpeed;
    private final float dp;
    private java.lang.String gear;
    private boolean isReady;
    private final android.graphics.RectF leftWingMeterBounds;
    private final android.graphics.RectF leftWingOuterBounds;
    private int powerKw;
    private int pwrPercent;
    private int rangeKm;
    private final android.graphics.RectF rightWingMeterBounds;
    private final android.graphics.RectF rightWingOuterBounds;
    private android.animation.ValueAnimator speedAnimator;
    private final android.graphics.RectF speedArcBounds;
    private final android.graphics.Paint speedArcGlowPaint;
    private final android.graphics.Paint speedArcPaint;
    private final android.graphics.Paint speedArcTrackPaint;
    private int speedKmh;
    private final android.graphics.Paint speedTipFlarePaint;
    private final android.graphics.Paint textGearPaint;
    private final android.graphics.Paint textRangePaint;
    private final android.graphics.Paint textReadyPaint;
    private final android.graphics.Paint textSpeedPaint;
    private final android.graphics.Paint textUnitPaint;
    private final android.graphics.Paint textWingHeaderPaint;
    private final android.graphics.Paint textWingUnitPaint;
    private final android.graphics.Paint textWingValPaint;
    private final android.graphics.Paint tickPaint;
    private final android.graphics.Paint wingActivePaint;
    private final android.graphics.Paint wingGuidePaint;
    private final android.graphics.Paint wingTrackPaint;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Custom2ClusterGaugeView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Custom2ClusterGaugeView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getBatterySoc() {
        return this.batterySoc;
    }

    public final java.lang.String getGear() {
        return this.gear;
    }

    public final int getPowerKw() {
        return this.powerKw;
    }

    public final int getPwrPercent() {
        return this.pwrPercent;
    }

    public final int getRangeKm() {
        return this.rangeKm;
    }

    public final int getSpeedKmh() {
        return this.speedKmh;
    }

    /* JADX INFO: renamed from: isReady, reason: from getter */
    public final boolean getIsReady() {
        return this.isReady;
    }

    public /* synthetic */ Custom2ClusterGaugeView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Custom2ClusterGaugeView(android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        float f = context.getResources().getDisplayMetrics().density;
        this.dp = f;
        this.gear = "P";
        this.isReady = true;
        this.batterySoc = 59;
        this.rangeKm = 272;
        this.dialBounds = new android.graphics.RectF();
        this.speedArcBounds = new android.graphics.RectF();
        this.batteryArcBounds = new android.graphics.RectF();
        this.leftWingOuterBounds = new android.graphics.RectF();
        this.leftWingMeterBounds = new android.graphics.RectF();
        this.rightWingOuterBounds = new android.graphics.RectF();
        this.rightWingMeterBounds = new android.graphics.RectF();
        this.bgGlowPaint = new android.graphics.Paint(1);
        this.dialBgPaint = new android.graphics.Paint(1);
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.STROKE);
        paint.setStrokeWidth(1.8f * f);
        paint.setColor(android.graphics.Color.parseColor("#4D80D8FF"));
        this.dialRimPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.tickPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        paint3.setStrokeWidth(5.5f * f);
        paint3.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint3.setColor(android.graphics.Color.parseColor("#1A80D8FF"));
        this.speedArcTrackPaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setStyle(android.graphics.Paint.Style.STROKE);
        paint4.setStrokeWidth(12.0f * f);
        paint4.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint4.setColor(android.graphics.Color.parseColor("#4000E5FF"));
        this.speedArcGlowPaint = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setStyle(android.graphics.Paint.Style.STROKE);
        paint5.setStrokeWidth(6.2f * f);
        paint5.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint5.setColor(android.graphics.Color.parseColor("#00E5FF"));
        this.speedArcPaint = paint5;
        android.graphics.Paint paint6 = new android.graphics.Paint(1);
        paint6.setStyle(android.graphics.Paint.Style.FILL);
        paint6.setColor(-1);
        this.speedTipFlarePaint = paint6;
        android.graphics.Paint paint7 = new android.graphics.Paint(1);
        paint7.setStyle(android.graphics.Paint.Style.STROKE);
        paint7.setStrokeWidth(1.2f * f);
        paint7.setColor(android.graphics.Color.parseColor("#3380D8FF"));
        this.wingGuidePaint = paint7;
        android.graphics.Paint paint8 = new android.graphics.Paint(1);
        paint8.setStyle(android.graphics.Paint.Style.STROKE);
        paint8.setStrokeWidth(4.5f * f);
        paint8.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint8.setColor(android.graphics.Color.parseColor("#1A80D8FF"));
        this.wingTrackPaint = paint8;
        android.graphics.Paint paint9 = new android.graphics.Paint(1);
        paint9.setStyle(android.graphics.Paint.Style.STROKE);
        paint9.setStrokeWidth(4.8f * f);
        paint9.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint9.setColor(android.graphics.Color.parseColor("#00E5FF"));
        this.wingActivePaint = paint9;
        android.graphics.Paint paint10 = new android.graphics.Paint(1);
        paint10.setStyle(android.graphics.Paint.Style.STROKE);
        paint10.setStrokeWidth(3.5f * f);
        paint10.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint10.setColor(android.graphics.Color.parseColor("#2680D8FF"));
        this.batteryArcTrackPaint = paint10;
        android.graphics.Paint paint11 = new android.graphics.Paint(1);
        paint11.setStyle(android.graphics.Paint.Style.STROKE);
        paint11.setStrokeWidth(4.0f * f);
        paint11.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint11.setColor(android.graphics.Color.parseColor("#00E5FF"));
        this.batteryArcActivePaint = paint11;
        android.graphics.Paint paint12 = new android.graphics.Paint(1);
        paint12.setColor(-1);
        paint12.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint12.setTextSize(68.0f * f);
        paint12.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, 1));
        this.textSpeedPaint = paint12;
        android.graphics.Paint paint13 = new android.graphics.Paint(1);
        paint13.setColor(android.graphics.Color.parseColor("#90D8FF"));
        paint13.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint13.setTextSize(f * 14.0f);
        paint13.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, 1));
        paint13.setLetterSpacing(0.05f);
        this.textUnitPaint = paint13;
        android.graphics.Paint paint14 = new android.graphics.Paint(1);
        paint14.setColor(-1);
        paint14.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint14.setTextSize(26.0f * f);
        paint14.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, 1));
        this.textGearPaint = paint14;
        android.graphics.Paint paint15 = new android.graphics.Paint(1);
        paint15.setColor(android.graphics.Color.parseColor("#E0F2FE"));
        paint15.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint15.setTextSize(14.0f * f);
        paint15.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, 1));
        this.textRangePaint = paint15;
        android.graphics.Paint paint16 = new android.graphics.Paint(1);
        paint16.setColor(android.graphics.Color.parseColor("#90A4AE"));
        paint16.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint16.setTextSize(f * 11.5f);
        paint16.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, 1));
        paint16.setLetterSpacing(0.08f);
        this.textWingHeaderPaint = paint16;
        android.graphics.Paint paint17 = new android.graphics.Paint(1);
        paint17.setColor(android.graphics.Color.parseColor("#00FFA3"));
        paint17.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint17.setTextSize(11.5f * f);
        paint17.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, 1));
        paint17.setLetterSpacing(0.08f);
        this.textReadyPaint = paint17;
        android.graphics.Paint paint18 = new android.graphics.Paint(1);
        paint18.setColor(-1);
        paint18.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint18.setTextSize(16.0f * f);
        paint18.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, 1));
        this.textWingValPaint = paint18;
        android.graphics.Paint paint19 = new android.graphics.Paint(1);
        paint19.setColor(android.graphics.Color.parseColor("#90D8FF"));
        paint19.setTextAlign(android.graphics.Paint.Align.CENTER);
        paint19.setTextSize(f * 11.0f);
        paint19.setTypeface(android.graphics.Typeface.create(android.graphics.Typeface.SANS_SERIF, 0));
        this.textWingUnitPaint = paint19;
        setWillNotDraw(false);
    }

    public final void setSpeedKmh(int i) {
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(i, 0, MAX_SPEED);
        if (this.speedKmh != iCoerceIn) {
            this.speedKmh = iCoerceIn;
            animateToSpeed(iCoerceIn);
        }
    }

    public final void setGear(java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.gear = value;
        invalidate();
    }

    public final void setReady(boolean z) {
        this.isReady = z;
        invalidate();
    }

    public final void setBatterySoc(int i) {
        this.batterySoc = kotlin.ranges.RangesKt.coerceIn(i, 0, 100);
        invalidate();
    }

    public final void setRangeKm(int i) {
        this.rangeKm = i;
        invalidate();
    }

    public final void setPowerKw(int i) {
        this.powerKw = i;
        invalidate();
    }

    public final void setPwrPercent(int i) {
        this.pwrPercent = kotlin.ranges.RangesKt.coerceIn(i, 0, 100);
        invalidate();
    }

    private final void animateToSpeed(float target) {
        android.animation.ValueAnimator valueAnimator = this.speedAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        android.animation.ValueAnimator valueAnimator2 = this.demoAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        android.animation.ValueAnimator valueAnimatorOfFloat = android.animation.ValueAnimator.ofFloat(this.displaySpeed, target);
        valueAnimatorOfFloat.setDuration(380L);
        valueAnimatorOfFloat.setInterpolator(new android.view.animation.DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: com.j5evo.carlink.ui.view.Custom2ClusterGaugeView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator3) {
                com.j5evo.carlink.ui.view.Custom2ClusterGaugeView.animateToSpeed$lambda$20$lambda$19(this.f$0, valueAnimator3);
            }
        });
        valueAnimatorOfFloat.start();
        this.speedAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateToSpeed$lambda$20$lambda$19(com.j5evo.carlink.ui.view.Custom2ClusterGaugeView this$0, android.animation.ValueAnimator anim) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(anim, "anim");
        java.lang.Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.displaySpeed = ((java.lang.Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    public final void runDemoSequence() {
        android.animation.ValueAnimator valueAnimator = this.speedAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        android.animation.ValueAnimator valueAnimator2 = this.demoAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        android.animation.ValueAnimator valueAnimatorOfFloat = android.animation.ValueAnimator.ofFloat(this.displaySpeed, 120.0f, 160.0f, 40.0f, this.speedKmh);
        valueAnimatorOfFloat.setDuration(2400L);
        valueAnimatorOfFloat.setInterpolator(new android.view.animation.DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: com.j5evo.carlink.ui.view.Custom2ClusterGaugeView$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator3) {
                com.j5evo.carlink.ui.view.Custom2ClusterGaugeView.runDemoSequence$lambda$22$lambda$21(this.f$0, valueAnimator3);
            }
        });
        valueAnimatorOfFloat.start();
        this.demoAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runDemoSequence$lambda$22$lambda$21(com.j5evo.carlink.ui.view.Custom2ClusterGaugeView this$0, android.animation.ValueAnimator anim) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(anim, "anim");
        java.lang.Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.displaySpeed = ((java.lang.Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (event.getActionMasked() == 1) {
            runDemoSequence();
        }
        return true;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float f = w;
        float f2 = f / 2.0f;
        float f3 = h;
        float f4 = (f3 / 2.0f) - (this.dp * 2.0f);
        float fMin = java.lang.Math.min(f * 0.35f, f3 * 0.44f);
        float f5 = f4 - fMin;
        float f6 = f4 + fMin;
        this.dialBounds.set(f2 - fMin, f5, f2 + fMin, f6);
        this.textSpeedPaint.setTextSize(0.56f * fMin);
        float f7 = 0.12f * fMin;
        this.textUnitPaint.setTextSize(f7);
        this.textGearPaint.setTextSize(0.22f * fMin);
        this.textRangePaint.setTextSize(f7);
        this.textWingHeaderPaint.setTextSize(0.095f * fMin);
        float f8 = 0.1f * fMin;
        this.textReadyPaint.setTextSize(f8);
        this.textWingValPaint.setTextSize(0.135f * fMin);
        this.textWingUnitPaint.setTextSize(0.09f * fMin);
        this.dialRimPaint.setStrokeWidth(kotlin.ranges.RangesKt.coerceAtLeast(0.015f * fMin, this.dp * 1.5f));
        this.speedArcTrackPaint.setStrokeWidth(0.048f * fMin);
        this.speedArcGlowPaint.setStrokeWidth(f8);
        this.speedArcPaint.setStrokeWidth(0.052f * fMin);
        this.wingGuidePaint.setStrokeWidth(kotlin.ranges.RangesKt.coerceAtLeast(0.01f * fMin, this.dp * 1.2f));
        this.wingTrackPaint.setStrokeWidth(0.038f * fMin);
        this.wingActivePaint.setStrokeWidth(0.042f * fMin);
        this.batteryArcTrackPaint.setStrokeWidth(0.03f * fMin);
        this.batteryArcActivePaint.setStrokeWidth(0.035f * fMin);
        float f9 = 0.91f * fMin;
        float f10 = f2 - f9;
        float f11 = f4 - f9;
        float f12 = f2 + f9;
        float f13 = f4 + f9;
        this.speedArcBounds.set(f10, f11, f12, f13);
        float f14 = 0.62f * fMin;
        float f15 = 0.25f * fMin;
        this.batteryArcBounds.set(f2 - f14, (f4 - f14) + f15, f2 + f14, f14 + f4 + f15);
        float f16 = 1.35f * fMin;
        float f17 = 1.21f * fMin;
        float f18 = f2 - f16;
        float f19 = f4 - f16;
        float f20 = f2 + f16;
        float f21 = f16 + f4;
        this.leftWingOuterBounds.set(f18, f19, f20, f21);
        float f22 = f2 - f17;
        float f23 = f4 - f17;
        float f24 = f2 + f17;
        float f25 = f17 + f4;
        this.leftWingMeterBounds.set(f22, f23, f24, f25);
        this.rightWingOuterBounds.set(f18, f19, f20, f21);
        this.rightWingMeterBounds.set(f22, f23, f24, f25);
        this.dialBgPaint.setShader(new android.graphics.LinearGradient(f2, f5, f2, f6, new int[]{android.graphics.Color.parseColor("#D9081628"), android.graphics.Color.parseColor("#6606101E"), android.graphics.Color.parseColor("#14040B16"), 0}, new float[]{0.0f, 0.35f, 0.65f, 0.85f}, android.graphics.Shader.TileMode.CLAMP));
        this.dialRimPaint.setShader(new android.graphics.LinearGradient(f2, f5, f2, f6, new int[]{android.graphics.Color.parseColor("#8080D8FF"), android.graphics.Color.parseColor("#4D80D8FF"), android.graphics.Color.parseColor("#1A80D8FF"), 0}, new float[]{0.0f, 0.4f, 0.7f, 0.88f}, android.graphics.Shader.TileMode.CLAMP));
        this.wingGuidePaint.setShader(new android.graphics.LinearGradient(f2, f19, f2, f21, new int[]{android.graphics.Color.parseColor("#8080D8FF"), android.graphics.Color.parseColor("#4080D8FF"), android.graphics.Color.parseColor("#1580D8FF"), 0}, new float[]{0.0f, 0.4f, 0.7f, 0.88f}, android.graphics.Shader.TileMode.CLAMP));
        this.bgGlowPaint.setShader(new android.graphics.RadialGradient(f2, f4, fMin * 0.95f, new int[]{android.graphics.Color.parseColor("#2800E5FF"), android.graphics.Color.parseColor("#0C00B0FF"), 0}, new float[]{0.0f, 0.5f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
        this.speedArcPaint.setShader(new android.graphics.LinearGradient(f10, f11, f12, f13, new int[]{android.graphics.Color.parseColor("#00E5FF"), android.graphics.Color.parseColor("#40C4FF"), android.graphics.Color.parseColor("#80D8FF"), -1}, (float[]) null, android.graphics.Shader.TileMode.CLAMP));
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
        float f = width / 2.0f;
        float f2 = (height / 2.0f) - (this.dp * 2.0f);
        float fWidth = this.dialBounds.width() / 2.0f;
        canvas.drawCircle(f, f2, 0.95f * fWidth, this.bgGlowPaint);
        drawLeftWing(canvas, f, f2, fWidth);
        drawRightWing(canvas, f, f2, fWidth);
        canvas.drawCircle(f, f2, fWidth, this.dialBgPaint);
        canvas.drawCircle(f, f2, fWidth, this.dialRimPaint);
        drawTicks(canvas, f, f2, 0.88f * fWidth);
        drawSpeedArc(canvas);
        canvas.drawText(this.gear, f, f2 - (0.44f * fWidth), this.textGearPaint);
        canvas.drawText(java.lang.String.valueOf((int) this.displaySpeed), f, (0.08f * fWidth) + f2, this.textSpeedPaint);
        canvas.drawText("km/h", f, (0.25f * fWidth) + f2, this.textUnitPaint);
        java.lang.String str = this.rangeKm + " km";
        float fMeasureText = this.textRangePaint.measureText(str);
        float f3 = 0.16f * fWidth;
        float f4 = 0.09f * fWidth;
        float f5 = 0.05f * fWidth;
        float f6 = f - (((f3 + f5) + fMeasureText) / 2.0f);
        float f7 = f2 + (0.5f * fWidth);
        float f8 = f7 - f4;
        float f9 = this.dp;
        float f10 = f6 + f3;
        android.graphics.RectF rectF = new android.graphics.RectF(f6, (f9 * 1.0f) + f8, f10, (f9 * 1.0f) + f7);
        this.dialRimPaint.setColor(android.graphics.Color.parseColor("#90D8FF"));
        this.dialRimPaint.setStrokeWidth(kotlin.ranges.RangesKt.coerceAtLeast(0.012f * fWidth, this.dp * 1.4f));
        float f11 = this.dp;
        canvas.drawRoundRect(rectF, f11 * 3.0f, f11 * 3.0f, this.dialRimPaint);
        android.graphics.RectF rectF2 = new android.graphics.RectF(f10, f7 - (0.72f * f4), (fWidth * 0.02f) + f10, f7 - (f4 * 0.28f));
        float f12 = this.dp;
        canvas.drawRoundRect(rectF2, f12 * 1.5f, f12 * 1.5f, this.dialRimPaint);
        float f13 = (f3 - (this.dp * 4.0f)) * (this.batterySoc / 100.0f);
        this.speedTipFlarePaint.setColor(android.graphics.Color.parseColor("#00E5FF"));
        float f14 = this.dp;
        android.graphics.RectF rectF3 = new android.graphics.RectF((f14 * 2.0f) + f6, f8 + (3.0f * f14), f6 + (f14 * 2.0f) + f13, f7 - (f14 * 1.0f));
        float f15 = this.dp;
        canvas.drawRoundRect(rectF3, f15 * 2.0f, f15 * 2.0f, this.speedTipFlarePaint);
        canvas.drawText(str, f10 + f5 + (fMeasureText / 2.0f), f7, this.textRangePaint);
        drawBatteryArc(canvas);
    }

    private final void drawLeftWing(android.graphics.Canvas canvas, float cx, float cy, float dialR) {
        canvas.drawArc(this.leftWingOuterBounds, 148.0f, 66.0f, false, this.wingGuidePaint);
        canvas.drawArc(this.leftWingMeterBounds, 162.0f, 40.0f, false, this.wingTrackPaint);
        canvas.drawArc(this.leftWingMeterBounds, 162.0f, kotlin.ranges.RangesKt.coerceAtLeast((this.pwrPercent / 100.0f) * 40.0f, 8.0f), false, this.wingActivePaint);
        double radians = java.lang.Math.toRadians(216.0d);
        double d = cx;
        double d2 = 1.44f * dialR;
        double d3 = cy;
        canvas.drawText("PWR", (float) ((java.lang.Math.cos(radians) * d2) + d), (float) ((java.lang.Math.sin(radians) * d2) + d3), this.textWingHeaderPaint);
        double radians2 = java.lang.Math.toRadians(180.0d);
        float fCos = (float) ((java.lang.Math.cos(radians2) * d2) + d);
        float fSin = (float) ((java.lang.Math.sin(radians2) * d2) + d3);
        if (this.isReady) {
            canvas.drawText("READY", fCos, fSin, this.textReadyPaint);
        }
        double radians3 = java.lang.Math.toRadians(146.0d);
        float fCos2 = (float) (d + (java.lang.Math.cos(radians3) * d2));
        float fSin2 = (float) (d3 + (d2 * java.lang.Math.sin(radians3)));
        canvas.drawText(java.lang.String.valueOf(this.pwrPercent), fCos2, fSin2, this.textWingValPaint);
        canvas.drawText("%", fCos2, fSin2 + (0.09f * dialR), this.textWingUnitPaint);
    }

    private final void drawRightWing(android.graphics.Canvas canvas, float cx, float cy, float dialR) {
        canvas.drawArc(this.rightWingOuterBounds, -34.0f, 66.0f, false, this.wingGuidePaint);
        canvas.drawArc(this.rightWingMeterBounds, -20.0f, 40.0f, false, this.wingTrackPaint);
        canvas.drawArc(this.rightWingMeterBounds, -20.0f, kotlin.ranges.RangesKt.coerceIn((this.powerKw / 50.0f) * 40.0f, 6.0f, 40.0f), false, this.wingActivePaint);
        double radians = java.lang.Math.toRadians(-36.0d);
        double d = cx;
        double d2 = 1.44f * dialR;
        double d3 = cy;
        canvas.drawText("CHARGE", (float) ((java.lang.Math.cos(radians) * d2) + d), (float) ((java.lang.Math.sin(radians) * d2) + d3), this.textWingHeaderPaint);
        double radians2 = java.lang.Math.toRadians(34.0d);
        float fCos = (float) (d + (java.lang.Math.cos(radians2) * d2));
        float fSin = (float) (d3 + (d2 * java.lang.Math.sin(radians2)));
        int i = this.powerKw;
        canvas.drawText(i > 0 ? java.lang.String.valueOf(i) : "-", fCos, fSin, this.textWingValPaint);
        canvas.drawText("kW", fCos, fSin + (0.09f * dialR), this.textWingUnitPaint);
    }

    private final void drawTicks(android.graphics.Canvas canvas, float cx, float cy, float tickOuterR) {
        float f;
        float f2;
        float f3 = 270.0f / 36;
        float f4 = tickOuterR / 0.88f;
        int i = 0;
        while (true) {
            double radians = java.lang.Math.toRadians((i * f3) + 135.0f);
            float fCos = (float) java.lang.Math.cos(radians);
            float fSin = (float) java.lang.Math.sin(radians);
            boolean z = i % 6 == 0;
            float f5 = tickOuterR - ((z ? 0.08f : 0.04f) * f4);
            float f6 = cx + (f5 * fCos);
            float f7 = cy + (f5 * fSin);
            float f8 = cx + (fCos * tickOuterR);
            float f9 = cy + (fSin * tickOuterR);
            this.tickPaint.setColor(android.graphics.Color.parseColor(z ? "#B0E5FF" : "#4080D8FF"));
            android.graphics.Paint paint = this.tickPaint;
            if (z) {
                f = 0.015f * f4;
                f2 = 1.8f;
            } else {
                f = 0.009f * f4;
                f2 = 1.0f;
            }
            paint.setStrokeWidth(kotlin.ranges.RangesKt.coerceAtLeast(f, this.dp * f2));
            canvas.drawLine(f6, f7, f8, f9, this.tickPaint);
            if (i == 36) {
                return;
            } else {
                i++;
            }
        }
    }

    private final void drawSpeedArc(android.graphics.Canvas canvas) {
        canvas.drawArc(this.speedArcBounds, 135.0f, 270.0f, false, this.speedArcTrackPaint);
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(this.displaySpeed / MAX_SPEED, 0.02f, 1.0f) * 270.0f;
        canvas.drawArc(this.speedArcBounds, 135.0f, fCoerceIn, false, this.speedArcGlowPaint);
        canvas.drawArc(this.speedArcBounds, 135.0f, fCoerceIn, false, this.speedArcPaint);
        double radians = java.lang.Math.toRadians(fCoerceIn + 135.0f);
        float fWidth = this.speedArcBounds.width() / 2.0f;
        float f = fWidth / 0.91f;
        float fCenterX = this.speedArcBounds.centerX() + (((float) java.lang.Math.cos(radians)) * fWidth);
        float fCenterY = this.speedArcBounds.centerY() + (fWidth * ((float) java.lang.Math.sin(radians)));
        this.speedTipFlarePaint.setColor(-1);
        this.speedTipFlarePaint.setAlpha(240);
        canvas.drawCircle(fCenterX, fCenterY, 0.035f * f, this.speedTipFlarePaint);
        this.speedTipFlarePaint.setColor(android.graphics.Color.parseColor("#80D8FF"));
        this.speedTipFlarePaint.setAlpha(110);
        canvas.drawCircle(fCenterX, fCenterY, f * 0.075f, this.speedTipFlarePaint);
    }

    private final void drawBatteryArc(android.graphics.Canvas canvas) {
        canvas.drawArc(this.batteryArcBounds, 60.0f, 60.0f, false, this.batteryArcTrackPaint);
        canvas.drawArc(this.batteryArcBounds, 60.0f, kotlin.ranges.RangesKt.coerceIn((this.batterySoc / 100.0f) * 60.0f, 4.0f, 60.0f), false, this.batteryArcActivePaint);
    }
}
