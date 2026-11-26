package com.j5evo.carlink.ui.view;

/* JADX INFO: compiled from: CyberSpeedometerView.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 t2\u00020\u0001:\u0001tB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u0015H\u0002J\u000e\u0010E\u001a\u00020C2\u0006\u0010F\u001a\u00020\u0018J@\u0010G\u001a\u00020C2\u0006\u0010H\u001a\u00020\u00102\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010K\u001a\u00020\u00152\u0006\u0010L\u001a\u00020\u00152\u0006\u0010M\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\u0015H\u0002J\b\u0010O\u001a\u00020CH\u0002J(\u0010P\u001a\u00020C2\u0006\u0010Q\u001a\u00020R2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010S\u001a\u00020\u0015H\u0002J0\u0010T\u001a\u00020C2\u0006\u0010Q\u001a\u00020R2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010U\u001a\u00020\u00152\u0006\u0010V\u001a\u00020\u0015H\u0002J(\u0010W\u001a\u00020C2\u0006\u0010Q\u001a\u00020R2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010S\u001a\u00020\u0015H\u0002J(\u0010X\u001a\u00020C2\u0006\u0010Q\u001a\u00020R2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010S\u001a\u00020\u0015H\u0002J(\u0010Y\u001a\u00020C2\u0006\u0010Q\u001a\u00020R2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010S\u001a\u00020\u0015H\u0002J0\u0010Z\u001a\u00020C2\u0006\u0010Q\u001a\u00020R2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010U\u001a\u00020\u00152\u0006\u0010V\u001a\u00020\u0015H\u0002J(\u0010[\u001a\u00020C2\u0006\u0010Q\u001a\u00020R2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010S\u001a\u00020\u0015H\u0002J\u0010\u0010\\\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\u0007H\u0002J\u0010\u0010^\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\u0007H\u0002J\u0010\u0010_\u001a\u00020\u00072\u0006\u0010`\u001a\u00020\u0015H\u0002J \u0010a\u001a\u00020\u00072\u0006\u0010b\u001a\u00020\u00072\u0006\u0010c\u001a\u00020\u00072\u0006\u0010d\u001a\u00020\u0015H\u0002J\u0010\u0010e\u001a\u00020C2\u0006\u0010Q\u001a\u00020RH\u0014J(\u0010f\u001a\u00020C2\u0006\u0010g\u001a\u00020\u00072\u0006\u0010h\u001a\u00020\u00072\u0006\u0010i\u001a\u00020\u00072\u0006\u0010j\u001a\u00020\u0007H\u0014J\u0010\u0010k\u001a\u00020*2\u0006\u0010l\u001a\u00020mH\u0016J\u0010\u0010n\u001a\u00020C2\b\b\u0002\u0010o\u001a\u00020*J\b\u0010p\u001a\u00020CH\u0002J\u000e\u0010q\u001a\u00020C2\u0006\u0010r\u001a\u00020\u0007J \u0010s\u001a\u00020C2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010J\u001a\u00020\u00152\u0006\u0010S\u001a\u00020\u0015H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020$0#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020*@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/j5evo/carlink/ui/view/CyberSpeedometerView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "accentArcPaint", "Landroid/graphics/Paint;", "arcBounds", "Landroid/graphics/RectF;", "blockFillPaint", "blockGlowPaint", "blockPath", "Landroid/graphics/Path;", "blockStrokePaint", "bottomStepPath", "coreGlassPaint", "currentScale", "", "currentSpeed", "dashboardTheme", "Lcom/j5evo/carlink/theme/DashboardTheme;", "demoAnimator", "Landroid/animation/ValueAnimator;", "dialBezelPaint", "displaySpeed", "downRawX", "downRawY", "dp", "flarePaint", "hudLabels", "", "Lkotlin/Pair;", "", "hudTextPaint", "inactiveDotPaint", "initialTranslationX", "initialTranslationY", "value", "", "isDraggable", "()Z", "setDraggable", "(Z)V", "isDragging", "isLongPressTriggered", "lastTapTime", "", "longPressRunnable", "Ljava/lang/Runnable;", "matrixDotPaint", "neonBounds", "neonCorePaint", "neonGlowPaint", "neonWhiteCorePaint", "rectInner", "rectOuter", "scaleDetector", "Landroid/view/ScaleGestureDetector;", "speedAnimator", "thinRingPaint", "ticksPaint", "touchSlop", "animateToSpeed", "", androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_TARGET, "applyTheme", "theme", "buildBlockPath", "path", "cx", "cy", "innerR", "outerR", "startAngle", "sweepAngle", "cycleScalePreset", "drawBlockGauge", "canvas", "Landroid/graphics/Canvas;", "maxR", "drawCrosshairTick", "r", "angleDeg", "drawDotMatrixSector", "drawInnerCrosshairs", "drawInnerScaleAndHud", "drawNeonTerminalSpark", "drawOuterAccentsAndFlares", "getDeepShadow", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "getLuminousHighlight", "getSpeedColor", "ratio", "interpolateColor", "c1", "c2", "f", "onDraw", "onSizeChanged", "w", "h", "oldw", "oldh", "onTouchEvent", androidx.core.app.NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "resetPosition", "forceFactory", "runDemoAnimation", "setSpeed", "kmh", "setupCoreGlassShader", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CyberSpeedometerView extends android.widget.FrameLayout {
    public static final int BLOCK_COUNT = 32;
    public static final float MAX_SPEED = 175.0f;
    public static final float START_ANGLE = 135.0f;
    public static final float SWEEP_TOTAL = 270.0f;
    private final android.graphics.Paint accentArcPaint;
    private final android.graphics.RectF arcBounds;
    private final android.graphics.Paint blockFillPaint;
    private final android.graphics.Paint blockGlowPaint;
    private final android.graphics.Path blockPath;
    private final android.graphics.Paint blockStrokePaint;
    private final android.graphics.Path bottomStepPath;
    private final android.graphics.Paint coreGlassPaint;
    private float currentScale;
    private float currentSpeed;
    private com.j5evo.carlink.theme.DashboardTheme dashboardTheme;
    private android.animation.ValueAnimator demoAnimator;
    private final android.graphics.Paint dialBezelPaint;
    private float displaySpeed;
    private float downRawX;
    private float downRawY;
    private final float dp;
    private final android.graphics.Paint flarePaint;
    private final java.util.List<kotlin.Pair<java.lang.Float, java.lang.String>> hudLabels;
    private final android.graphics.Paint hudTextPaint;
    private final android.graphics.Paint inactiveDotPaint;
    private float initialTranslationX;
    private float initialTranslationY;
    private boolean isDraggable;
    private boolean isDragging;
    private boolean isLongPressTriggered;
    private long lastTapTime;
    private final java.lang.Runnable longPressRunnable;
    private final android.graphics.Paint matrixDotPaint;
    private final android.graphics.RectF neonBounds;
    private final android.graphics.Paint neonCorePaint;
    private final android.graphics.Paint neonGlowPaint;
    private final android.graphics.Paint neonWhiteCorePaint;
    private final android.graphics.RectF rectInner;
    private final android.graphics.RectF rectOuter;
    private final android.view.ScaleGestureDetector scaleDetector;
    private android.animation.ValueAnimator speedAnimator;
    private final android.graphics.Paint thinRingPaint;
    private final android.graphics.Paint ticksPaint;
    private final int touchSlop;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CyberSpeedometerView(android.content.Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CyberSpeedometerView(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: renamed from: isDraggable, reason: from getter */
    public final boolean getIsDraggable() {
        return this.isDraggable;
    }

    public /* synthetic */ CyberSpeedometerView(android.content.Context context, android.util.AttributeSet attributeSet, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CyberSpeedometerView(final android.content.Context context, android.util.AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.dashboardTheme = com.j5evo.carlink.theme.DashboardTheme.CYBER_CYAN;
        float f = getResources().getDisplayMetrics().density;
        this.dp = f;
        this.blockPath = new android.graphics.Path();
        this.rectOuter = new android.graphics.RectF();
        this.rectInner = new android.graphics.RectF();
        this.arcBounds = new android.graphics.RectF();
        android.graphics.Paint paint = new android.graphics.Paint(1);
        paint.setStyle(android.graphics.Paint.Style.FILL);
        this.coreGlassPaint = paint;
        android.graphics.Paint paint2 = new android.graphics.Paint(1);
        paint2.setStyle(android.graphics.Paint.Style.FILL);
        this.blockFillPaint = paint2;
        android.graphics.Paint paint3 = new android.graphics.Paint(1);
        paint3.setStyle(android.graphics.Paint.Style.STROKE);
        paint3.setStrokeWidth(f * 1.0f);
        this.blockStrokePaint = paint3;
        android.graphics.Paint paint4 = new android.graphics.Paint(1);
        paint4.setStyle(android.graphics.Paint.Style.STROKE);
        paint4.setStrokeWidth(4.0f * f);
        paint4.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.blockGlowPaint = paint4;
        android.graphics.Paint paint5 = new android.graphics.Paint(1);
        paint5.setStyle(android.graphics.Paint.Style.FILL);
        paint5.setColor(android.graphics.Color.parseColor("#44264663"));
        this.inactiveDotPaint = paint5;
        android.graphics.Paint paint6 = new android.graphics.Paint(1);
        paint6.setStyle(android.graphics.Paint.Style.FILL);
        paint6.setColor(android.graphics.Color.parseColor("#6600E5FF"));
        this.matrixDotPaint = paint6;
        android.graphics.Paint paint7 = new android.graphics.Paint(1);
        paint7.setStyle(android.graphics.Paint.Style.STROKE);
        paint7.setStrokeWidth(f * 1.0f);
        paint7.setColor(android.graphics.Color.parseColor("#4000E5FF"));
        this.thinRingPaint = paint7;
        android.graphics.Paint paint8 = new android.graphics.Paint(1);
        paint8.setStyle(android.graphics.Paint.Style.STROKE);
        paint8.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.ticksPaint = paint8;
        android.graphics.Paint paint9 = new android.graphics.Paint(1);
        paint9.setColor(android.graphics.Color.parseColor("#808ED2F0"));
        paint9.setTextSize(f * 7.5f);
        paint9.setTextAlign(android.graphics.Paint.Align.CENTER);
        this.hudTextPaint = paint9;
        android.graphics.Paint paint10 = new android.graphics.Paint(1);
        paint10.setStyle(android.graphics.Paint.Style.FILL);
        this.flarePaint = paint10;
        android.graphics.Paint paint11 = new android.graphics.Paint(1);
        paint11.setStyle(android.graphics.Paint.Style.STROKE);
        paint11.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.accentArcPaint = paint11;
        this.isDraggable = true;
        android.graphics.Paint paint12 = new android.graphics.Paint(1);
        paint12.setStyle(android.graphics.Paint.Style.STROKE);
        paint12.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.neonGlowPaint = paint12;
        android.graphics.Paint paint13 = new android.graphics.Paint(1);
        paint13.setStyle(android.graphics.Paint.Style.STROKE);
        paint13.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        this.neonCorePaint = paint13;
        android.graphics.Paint paint14 = new android.graphics.Paint(1);
        paint14.setStyle(android.graphics.Paint.Style.STROKE);
        paint14.setStrokeCap(android.graphics.Paint.Cap.ROUND);
        paint14.setColor(android.graphics.Color.parseColor("#EEFFFFFF"));
        this.neonWhiteCorePaint = paint14;
        android.graphics.Paint paint15 = new android.graphics.Paint(1);
        paint15.setStyle(android.graphics.Paint.Style.STROKE);
        paint15.setColor(android.graphics.Color.parseColor("#2500E5FF"));
        this.dialBezelPaint = paint15;
        this.neonBounds = new android.graphics.RectF();
        this.bottomStepPath = new android.graphics.Path();
        this.hudLabels = kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new kotlin.Pair[]{new kotlin.Pair(java.lang.Float.valueOf(145.0f), "0"), new kotlin.Pair(java.lang.Float.valueOf(170.0f), "1600"), new kotlin.Pair(java.lang.Float.valueOf(195.0f), "2000"), new kotlin.Pair(java.lang.Float.valueOf(220.0f), "1800"), new kotlin.Pair(java.lang.Float.valueOf(250.0f), "1300"), new kotlin.Pair(java.lang.Float.valueOf(275.0f), "1500"), new kotlin.Pair(java.lang.Float.valueOf(300.0f), "900"), new kotlin.Pair(java.lang.Float.valueOf(325.0f), "600"), new kotlin.Pair(java.lang.Float.valueOf(350.0f), "1800"), new kotlin.Pair(java.lang.Float.valueOf(15.0f), "12000"), new kotlin.Pair(java.lang.Float.valueOf(40.0f), "500")});
        this.touchSlop = android.view.ViewConfiguration.get(context).getScaledTouchSlop();
        this.currentScale = 1.0f;
        this.scaleDetector = new android.view.ScaleGestureDetector(context, new android.view.ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.j5evo.carlink.ui.view.CyberSpeedometerView$scaleDetector$1
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(android.view.ScaleGestureDetector detector) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(detector, "detector");
                float scaleFactor = detector.getScaleFactor();
                com.j5evo.carlink.ui.view.CyberSpeedometerView cyberSpeedometerView = this.this$0;
                cyberSpeedometerView.currentScale = kotlin.ranges.RangesKt.coerceIn(cyberSpeedometerView.currentScale * scaleFactor, 0.55f, 2.2f);
                com.j5evo.carlink.ui.view.CyberSpeedometerView cyberSpeedometerView2 = this.this$0;
                cyberSpeedometerView2.setScaleX(cyberSpeedometerView2.currentScale);
                com.j5evo.carlink.ui.view.CyberSpeedometerView cyberSpeedometerView3 = this.this$0;
                cyberSpeedometerView3.setScaleY(cyberSpeedometerView3.currentScale);
                return true;
            }
        });
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        post(new java.lang.Runnable() { // from class: com.j5evo.carlink.ui.view.CyberSpeedometerView$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ui.view.CyberSpeedometerView._init_$lambda$15(this.f$0, context);
            }
        });
        this.longPressRunnable = new java.lang.Runnable() { // from class: com.j5evo.carlink.ui.view.CyberSpeedometerView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ui.view.CyberSpeedometerView.longPressRunnable$lambda$16(this.f$0);
            }
        };
    }

    public final void applyTheme(com.j5evo.carlink.theme.DashboardTheme theme) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(theme, "theme");
        this.dashboardTheme = theme;
        int primaryColor = theme.getPrimaryColor();
        boolean isLightMode = theme.getIsLightMode();
        int i = 16777215 & primaryColor;
        this.matrixDotPaint.setColor(1711276032 | i);
        this.thinRingPaint.setColor(1073741824 | i);
        this.dialBezelPaint.setColor(i | 805306368);
        this.accentArcPaint.setColor(primaryColor);
        if (isLightMode) {
            this.inactiveDotPaint.setColor(android.graphics.Color.parseColor("#3094A3B8"));
            this.hudTextPaint.setColor(android.graphics.Color.parseColor("#80475569"));
        } else {
            this.inactiveDotPaint.setColor(android.graphics.Color.parseColor("#44264663"));
            this.hudTextPaint.setColor(android.graphics.Color.parseColor("#808ED2F0"));
        }
        if (getWidth() > 0 && getHeight() > 0) {
            setupCoreGlassShader(getWidth() / 2.0f, getHeight() / 2.0f, java.lang.Math.min(getWidth() / 2.0f, getHeight() / 2.0f));
        }
        invalidate();
    }

    public final void setDraggable(boolean z) {
        this.isDraggable = z;
        if (z) {
            return;
        }
        setTranslationX(0.0f);
        setTranslationY(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$15(com.j5evo.carlink.ui.view.CyberSpeedometerView this$0, android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "$context");
        if (this$0.isDraggable) {
            this$0.setTranslationX(com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getSpeedoPosX(context));
            this$0.setTranslationY(com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getSpeedoPosY(context));
            float speedoScale = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getSpeedoScale(context);
            this$0.currentScale = speedoScale;
            this$0.setScaleX(speedoScale);
            this$0.setScaleY(this$0.currentScale);
            float speedoZ = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getSpeedoZ(context);
            if (speedoZ > 0.0f) {
                this$0.setZ(speedoZ);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void longPressRunnable$lambda$16(com.j5evo.carlink.ui.view.CyberSpeedometerView this$0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isDragging || this$0.scaleDetector.isInProgress()) {
            return;
        }
        this$0.isLongPressTriggered = true;
        this$0.cycleScalePreset();
    }

    private final void cycleScalePreset() {
        float[] fArr = {1.0f, 1.3f, 1.6f, 0.8f};
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (java.lang.Math.abs(this.currentScale - fArr[i2]) < 0.12f) {
                i = (i2 + 1) % 4;
                break;
            }
        }
        final float f = fArr[i];
        this.currentScale = f;
        animate().scaleX(f).scaleY(f).setDuration(280L).withEndAction(new java.lang.Runnable() { // from class: com.j5evo.carlink.ui.view.CyberSpeedometerView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ui.view.CyberSpeedometerView.cycleScalePreset$lambda$17(this.f$0, f);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cycleScalePreset$lambda$17(com.j5evo.carlink.ui.view.CyberSpeedometerView this$0, float f) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.j5evo.carlink.utils.CarSettingsManager carSettingsManager = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
        android.content.Context context = this$0.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        carSettingsManager.setSpeedoScale(context, f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (!this.isDraggable) {
            if (event.getActionMasked() == 1) {
                runDemoAnimation();
            }
            return true;
        }
        if (event.getActionMasked() == 0) {
            bringToFront();
            com.j5evo.carlink.utils.CarSettingsManager carSettingsManager = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
            carSettingsManager.setTopWidgetZ(carSettingsManager.getTopWidgetZ() + 1.0f);
            setZ(com.j5evo.carlink.utils.CarSettingsManager.INSTANCE.getTopWidgetZ());
            com.j5evo.carlink.utils.CarSettingsManager carSettingsManager2 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
            android.content.Context context = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            carSettingsManager2.setSpeedoZ(context, getZ());
        }
        this.scaleDetector.onTouchEvent(event);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.downRawX = event.getRawX();
            this.downRawY = event.getRawY();
            this.initialTranslationX = getTranslationX();
            this.initialTranslationY = getTranslationY();
            this.isDragging = false;
            this.isLongPressTriggered = false;
            removeCallbacks(this.longPressRunnable);
            postDelayed(this.longPressRunnable, 600L);
            animate().scaleX(this.currentScale * 1.03f).scaleY(this.currentScale * 1.03f).setDuration(120L).start();
            return true;
        }
        if (actionMasked == 1) {
            removeCallbacks(this.longPressRunnable);
            animate().scaleX(this.currentScale).scaleY(this.currentScale).setDuration(150L).start();
            com.j5evo.carlink.utils.CarSettingsManager carSettingsManager3 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
            android.content.Context context2 = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            carSettingsManager3.setSpeedoScale(context2, this.currentScale);
            if (this.isDragging) {
                com.j5evo.carlink.utils.CarSettingsManager carSettingsManager4 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
                android.content.Context context3 = getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                carSettingsManager4.setSpeedoPosX(context3, getTranslationX());
                com.j5evo.carlink.utils.CarSettingsManager carSettingsManager5 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
                android.content.Context context4 = getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                carSettingsManager5.setSpeedoPosY(context4, getTranslationY());
            } else if (!this.isLongPressTriggered) {
                long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastTapTime < 320) {
                    resetPosition$default(this, false, 1, null);
                    this.lastTapTime = 0L;
                } else {
                    this.lastTapTime = jCurrentTimeMillis;
                    runDemoAnimation();
                }
            }
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                removeCallbacks(this.longPressRunnable);
                animate().scaleX(this.currentScale).scaleY(this.currentScale).setDuration(150L).start();
                com.j5evo.carlink.utils.CarSettingsManager carSettingsManager6 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
                android.content.Context context5 = getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                carSettingsManager6.setSpeedoScale(context5, this.currentScale);
                if (this.isDragging) {
                    com.j5evo.carlink.utils.CarSettingsManager carSettingsManager7 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
                    android.content.Context context6 = getContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    carSettingsManager7.setSpeedoPosX(context6, getTranslationX());
                    com.j5evo.carlink.utils.CarSettingsManager carSettingsManager8 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
                    android.content.Context context7 = getContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    carSettingsManager8.setSpeedoPosY(context7, getTranslationY());
                }
                return true;
            }
            return super.onTouchEvent(event);
        }
        if (this.scaleDetector.isInProgress() || event.getPointerCount() > 1) {
            removeCallbacks(this.longPressRunnable);
            this.isDragging = false;
            return true;
        }
        float rawX = event.getRawX() - this.downRawX;
        float rawY = event.getRawY() - this.downRawY;
        if (!this.isDragging && java.lang.Math.hypot(rawX, rawY) > this.touchSlop) {
            this.isDragging = true;
            removeCallbacks(this.longPressRunnable);
            android.view.ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
        if (this.isDragging) {
            float fCoerceIn = this.initialTranslationX + rawX;
            float fCoerceIn2 = this.initialTranslationY + rawY;
            java.lang.Object parent2 = getParent();
            android.view.View view = parent2 instanceof android.view.View ? (android.view.View) parent2 : null;
            if (view != null && view.getWidth() > 0 && view.getHeight() > 0) {
                float f = -getLeft();
                float width = view.getWidth() - getRight();
                float f2 = -getTop();
                float height = view.getHeight() - getBottom();
                fCoerceIn = kotlin.ranges.RangesKt.coerceIn(fCoerceIn, f, width);
                fCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(fCoerceIn2, f2, height);
            }
            setTranslationX(fCoerceIn);
            setTranslationY(fCoerceIn2);
        }
        return true;
    }

    public static /* synthetic */ void resetPosition$default(com.j5evo.carlink.ui.view.CyberSpeedometerView cyberSpeedometerView, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        cyberSpeedometerView.resetPosition(z);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x003b  */
    public final void resetPosition(boolean forceFactory) {
        final float defaultSpeedoPosX;
        final float defaultSpeedoPosY;
        final float defaultSpeedoScale;
        if (forceFactory) {
            defaultSpeedoPosX = 118.0f;
            defaultSpeedoPosY = 19.0f;
            defaultSpeedoScale = 1.0f;
        } else {
            com.j5evo.carlink.utils.CarSettingsManager carSettingsManager = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
            android.content.Context context = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (carSettingsManager.hasCustomDefaultLayout(context)) {
                com.j5evo.carlink.utils.CarSettingsManager carSettingsManager2 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
                android.content.Context context2 = getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                defaultSpeedoPosX = carSettingsManager2.getDefaultSpeedoPosX(context2);
                com.j5evo.carlink.utils.CarSettingsManager carSettingsManager3 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
                android.content.Context context3 = getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                defaultSpeedoPosY = carSettingsManager3.getDefaultSpeedoPosY(context3);
                com.j5evo.carlink.utils.CarSettingsManager carSettingsManager4 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
                android.content.Context context4 = getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                defaultSpeedoScale = carSettingsManager4.getDefaultSpeedoScale(context4);
            } else {
                defaultSpeedoPosX = 118.0f;
                defaultSpeedoPosY = 19.0f;
                defaultSpeedoScale = 1.0f;
            }
        }
        this.currentScale = defaultSpeedoScale;
        animate().translationX(defaultSpeedoPosX).translationY(defaultSpeedoPosY).scaleX(defaultSpeedoScale).scaleY(defaultSpeedoScale).setDuration(350L).withEndAction(new java.lang.Runnable() { // from class: com.j5evo.carlink.ui.view.CyberSpeedometerView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.j5evo.carlink.ui.view.CyberSpeedometerView.resetPosition$lambda$18(this.f$0, defaultSpeedoPosX, defaultSpeedoPosY, defaultSpeedoScale);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resetPosition$lambda$18(com.j5evo.carlink.ui.view.CyberSpeedometerView this$0, float f, float f2, float f3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        com.j5evo.carlink.utils.CarSettingsManager carSettingsManager = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
        android.content.Context context = this$0.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        carSettingsManager.setSpeedoPosX(context, f);
        com.j5evo.carlink.utils.CarSettingsManager carSettingsManager2 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
        android.content.Context context2 = this$0.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        carSettingsManager2.setSpeedoPosY(context2, f2);
        com.j5evo.carlink.utils.CarSettingsManager carSettingsManager3 = com.j5evo.carlink.utils.CarSettingsManager.INSTANCE;
        android.content.Context context3 = this$0.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        carSettingsManager3.setSpeedoScale(context3, f3);
    }

    public final void setSpeed(int kmh) {
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(kmh, 0, 175);
        if (this.currentSpeed == fCoerceIn) {
            return;
        }
        this.currentSpeed = fCoerceIn;
        animateToSpeed(fCoerceIn);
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
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.setInterpolator(new android.view.animation.DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: com.j5evo.carlink.ui.view.CyberSpeedometerView$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator3) {
                com.j5evo.carlink.ui.view.CyberSpeedometerView.animateToSpeed$lambda$20$lambda$19(this.f$0, valueAnimator3);
            }
        });
        valueAnimatorOfFloat.start();
        this.speedAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateToSpeed$lambda$20$lambda$19(com.j5evo.carlink.ui.view.CyberSpeedometerView this$0, android.animation.ValueAnimator anim) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(anim, "anim");
        java.lang.Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.displaySpeed = ((java.lang.Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    private final void runDemoAnimation() {
        android.animation.ValueAnimator valueAnimator = this.speedAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        android.animation.ValueAnimator valueAnimator2 = this.demoAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        final android.widget.TextView textView = (android.widget.TextView) findViewById(com.j5evo.carlink.R.id.tv_speed_value);
        android.animation.ValueAnimator valueAnimatorOfFloat = android.animation.ValueAnimator.ofFloat(this.displaySpeed, 95.0f, 175.0f, 40.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(3200L);
        valueAnimatorOfFloat.setInterpolator(new android.view.animation.DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() { // from class: com.j5evo.carlink.ui.view.CyberSpeedometerView$$ExternalSyntheticLambda5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(android.animation.ValueAnimator valueAnimator3) {
                com.j5evo.carlink.ui.view.CyberSpeedometerView.runDemoAnimation$lambda$22$lambda$21(this.f$0, textView, valueAnimator3);
            }
        });
        valueAnimatorOfFloat.start();
        this.demoAnimator = valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runDemoAnimation$lambda$22$lambda$21(com.j5evo.carlink.ui.view.CyberSpeedometerView this$0, android.widget.TextView textView, android.animation.ValueAnimator anim) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(this$0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(anim, "anim");
        java.lang.Object animatedValue = anim.getAnimatedValue();
        kotlin.jvm.internal.Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((java.lang.Float) animatedValue).floatValue();
        this$0.displaySpeed = fFloatValue;
        if (textView != null) {
            textView.setText(java.lang.String.valueOf((int) fFloatValue));
        }
        this$0.invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float f = w / 2.0f;
        float f2 = h / 2.0f;
        setupCoreGlassShader(f, f2, java.lang.Math.min(f, f2));
    }

    private final void setupCoreGlassShader(float cx, float cy, float maxR) {
        int[] iArr;
        if (this.dashboardTheme.getIsLightMode()) {
            iArr = new int[]{android.graphics.Color.parseColor("#30CBD5E1"), android.graphics.Color.parseColor("#18E2E8F0"), 0};
        } else {
            iArr = new int[]{android.graphics.Color.parseColor("#440C1A29"), android.graphics.Color.parseColor("#26060F1A"), android.graphics.Color.parseColor("#12020810")};
        }
        this.coreGlassPaint.setShader(new android.graphics.RadialGradient(cx, cy, maxR * 0.76f, iArr, new float[]{0.0f, 0.7f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
    }

    @Override // android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f = width / 2.0f;
        float f2 = height / 2.0f;
        float fMin = java.lang.Math.min(f, f2) * 0.96f;
        canvas.drawCircle(f, f2, 0.75f * fMin, this.coreGlassPaint);
        drawBlockGauge(canvas, f, f2, fMin);
        drawDotMatrixSector(canvas, f, f2, fMin);
        drawInnerScaleAndHud(canvas, f, f2, fMin);
        drawInnerCrosshairs(canvas, f, f2, fMin);
        drawOuterAccentsAndFlares(canvas, f, f2, fMin);
        super.onDraw(canvas);
    }

    private final void drawBlockGauge(android.graphics.Canvas canvas, float cx, float cy, float maxR) {
        float f = maxR * 0.9f;
        float f2 = maxR * 0.77f;
        float f3 = 32;
        float f4 = 270.0f / f3;
        float f5 = f4 - 1.35f;
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(this.displaySpeed / 175.0f, 0.0f, 1.0f) * f3;
        int i = 0;
        for (int i2 = 32; i < i2; i2 = 32) {
            float f6 = i;
            float f7 = (f6 * f4) + 135.0f;
            double radians = java.lang.Math.toRadians(f7 + (f5 / 2.0f));
            float fCos = (float) java.lang.Math.cos(radians);
            float fSin = (float) java.lang.Math.sin(radians);
            float f8 = (f6 + 0.5f) / f3;
            boolean z = this.displaySpeed > 0.5f && f6 < fCoerceIn;
            int i3 = i;
            float f9 = f3;
            float f10 = fCoerceIn;
            float f11 = f4;
            buildBlockPath(this.blockPath, cx, cy, f2, f, f7, f5);
            if (z) {
                int speedColor = getSpeedColor(f8);
                int luminousHighlight = getLuminousHighlight(speedColor);
                this.blockFillPaint.setShader(new android.graphics.LinearGradient(cx + (f * fCos), cy + (f * fSin), cx + (f2 * fCos), cy + (f2 * fSin), new int[]{luminousHighlight, speedColor, getDeepShadow(speedColor)}, new float[]{0.0f, 0.45f, 1.0f}, android.graphics.Shader.TileMode.CLAMP));
                canvas.drawPath(this.blockPath, this.blockFillPaint);
                this.blockFillPaint.setShader(null);
                this.blockStrokePaint.setColor(luminousHighlight);
                this.blockStrokePaint.setAlpha(230);
                canvas.drawPath(this.blockPath, this.blockStrokePaint);
                if (i3 == kotlin.ranges.RangesKt.coerceAtMost((int) f10, 31)) {
                    this.blockGlowPaint.setColor(speedColor);
                    this.blockGlowPaint.setAlpha(110);
                    canvas.drawPath(this.blockPath, this.blockGlowPaint);
                }
            } else {
                if (this.dashboardTheme.getIsLightMode()) {
                    this.blockFillPaint.setColor(android.graphics.Color.parseColor("#E2E8F0"));
                    canvas.drawPath(this.blockPath, this.blockFillPaint);
                    this.blockStrokePaint.setColor(android.graphics.Color.parseColor("#CBD5E1"));
                    this.blockStrokePaint.setAlpha(200);
                    canvas.drawPath(this.blockPath, this.blockStrokePaint);
                } else {
                    this.blockFillPaint.setColor(android.graphics.Color.parseColor("#121F2D"));
                    canvas.drawPath(this.blockPath, this.blockFillPaint);
                    this.blockStrokePaint.setColor(android.graphics.Color.parseColor("#223B52"));
                    this.blockStrokePaint.setAlpha(160);
                    canvas.drawPath(this.blockPath, this.blockStrokePaint);
                }
                float f12 = f - f2;
                float f13 = (0.35f * f12) + f2;
                float f14 = (f12 * 0.65f) + f2;
                canvas.drawCircle(cx + (f13 * fCos), cy + (f13 * fSin), this.dp * 1.0f, this.inactiveDotPaint);
                canvas.drawCircle(cx + (f14 * fCos), cy + (f14 * fSin), this.dp * 1.0f, this.inactiveDotPaint);
            }
            i = i3 + 1;
            fCoerceIn = f10;
            f4 = f11;
            f3 = f9;
        }
    }

    private final void drawDotMatrixSector(android.graphics.Canvas canvas, float cx, float cy, float maxR) {
        float f = 0.77f * maxR;
        float f2 = ((0.9f * maxR) - f) / 3;
        float f3 = 40.0f / 8;
        for (int i = 0; i < 9; i++) {
            double radians = java.lang.Math.toRadians(48.0f + (i * f3));
            float fCos = (float) java.lang.Math.cos(radians);
            float fSin = (float) java.lang.Math.sin(radians);
            for (int i2 = 0; i2 < 4; i2++) {
                float f4 = i2;
                float f5 = (f4 * f2) + f;
                this.matrixDotPaint.setAlpha((int) ((((f4 / 4) * 0.5f) + 0.35f) * 255));
                canvas.drawCircle(cx + (f5 * fCos), cy + (f5 * fSin), this.dp * 1.35f, this.matrixDotPaint);
            }
        }
    }

    private final void drawInnerScaleAndHud(android.graphics.Canvas canvas, float cx, float cy, float maxR) {
        int i;
        int i2;
        float f = maxR * 0.71f;
        canvas.drawCircle(cx, cy, f, this.thinRingPaint);
        float f2 = this.dp;
        float f3 = f - (f2 * 2.5f);
        float f4 = f + (f2 * 2.5f);
        float f5 = f + (f2 * 4.5f);
        float f6 = 135.0f;
        float f7 = 135.0f;
        while (f7 <= 405.0f) {
            double radians = java.lang.Math.toRadians(f7);
            float fCos = (float) java.lang.Math.cos(radians);
            float fSin = (float) java.lang.Math.sin(radians);
            boolean z = (f7 - f6) % 20.0f < 2.0f;
            float f8 = z ? f5 : f4;
            int primaryColor = this.dashboardTheme.getPrimaryColor();
            this.ticksPaint.setStrokeWidth(z ? this.dp * 1.5f : 0.9f * this.dp);
            android.graphics.Paint paint = this.ticksPaint;
            if (z) {
                i = primaryColor & androidx.core.view.ViewCompat.MEASURED_SIZE_MASK;
                i2 = -1728053248;
            } else {
                i = primaryColor & androidx.core.view.ViewCompat.MEASURED_SIZE_MASK;
                i2 = 1140850688;
            }
            paint.setColor(i | i2);
            canvas.drawLine((f3 * fCos) + cx, (f3 * fSin) + cy, cx + (fCos * f8), cy + (f8 * fSin), this.ticksPaint);
            f7 += 5.0f;
            f6 = 135.0f;
        }
        float f9 = f - (this.dp * 7.0f);
        for (kotlin.Pair<java.lang.Float, java.lang.String> pair : this.hudLabels) {
            float fFloatValue = pair.component1().floatValue();
            java.lang.String strComponent2 = pair.component2();
            double radians2 = java.lang.Math.toRadians(fFloatValue);
            float fCos2 = (((float) java.lang.Math.cos(radians2)) * f9) + cx;
            float fSin2 = (((float) java.lang.Math.sin(radians2)) * f9) + cy;
            canvas.save();
            canvas.rotate(fFloatValue + 90.0f, fCos2, fSin2);
            canvas.drawText(strComponent2, fCos2, fSin2 + (this.dp * 2.5f), this.hudTextPaint);
            canvas.restore();
        }
    }

    private final void drawInnerCrosshairs(android.graphics.Canvas canvas, float cx, float cy, float maxR) {
        float f = maxR * 0.54f;
        this.arcBounds.set(cx - f, cy - f, cx + f, cy + f);
        int primaryColor = this.dashboardTheme.getPrimaryColor();
        this.thinRingPaint.setStrokeWidth(this.dp * 1.1f);
        this.thinRingPaint.setColor((primaryColor & androidx.core.view.ViewCompat.MEASURED_SIZE_MASK) | 1426063360);
        canvas.drawArc(this.arcBounds, 140.0f, 120.0f, false, this.thinRingPaint);
        canvas.drawArc(this.arcBounds, 290.0f, 95.0f, false, this.thinRingPaint);
        drawCrosshairTick(canvas, cx, cy, f, 90.0f);
        drawCrosshairTick(canvas, cx, cy, f, 180.0f);
    }

    private final void drawCrosshairTick(android.graphics.Canvas canvas, float cx, float cy, float r, float angleDeg) {
        double radians = java.lang.Math.toRadians(angleDeg);
        float fCos = (float) java.lang.Math.cos(radians);
        float fSin = (float) java.lang.Math.sin(radians);
        this.accentArcPaint.setStrokeWidth(this.dp * 2.0f);
        this.accentArcPaint.setColor(this.dashboardTheme.getPrimaryColor());
        float f = this.dp;
        canvas.drawLine(cx + ((r - (f * 4.0f)) * fCos), cy + ((r - (f * 4.0f)) * fSin), cx + (((f * 4.0f) + r) * fCos), cy + ((r + (f * 4.0f)) * fSin), this.accentArcPaint);
    }

    private final void drawOuterAccentsAndFlares(android.graphics.Canvas canvas, float cx, float cy, float maxR) {
        float f = 0.925f * maxR;
        int primaryColor = this.dashboardTheme.getPrimaryColor();
        this.dialBezelPaint.setStrokeWidth(this.dp * 1.4f);
        int i = 16777215 & primaryColor;
        this.dialBezelPaint.setColor(889192448 | i);
        canvas.drawCircle(cx, cy, f, this.dialBezelPaint);
        double radians = java.lang.Math.toRadians(42.0d);
        double radians2 = java.lang.Math.toRadians(138.0d);
        float fCos = (((float) java.lang.Math.cos(radians)) * f) + cx;
        float fSin = (((float) java.lang.Math.sin(radians)) * f) + cy;
        float fCos2 = (((float) java.lang.Math.cos(radians2)) * f) + cx;
        float fSin2 = (f * ((float) java.lang.Math.sin(radians2))) + cy;
        float f2 = (0.94f * maxR) + cy;
        this.bottomStepPath.reset();
        this.bottomStepPath.moveTo(fCos2, fSin2);
        float f3 = 0.38f * maxR;
        this.bottomStepPath.lineTo(cx - f3, f2);
        this.bottomStepPath.lineTo(f3 + cx, f2);
        this.bottomStepPath.lineTo(fCos, fSin);
        this.accentArcPaint.setStrokeWidth(this.dp * 1.6f);
        this.accentArcPaint.setColor(1426063360 | i);
        canvas.drawPath(this.bottomStepPath, this.accentArcPaint);
        float f4 = maxR * 0.985f;
        this.neonBounds.set(cx - f4, cy - f4, cx + f4, cy + f4);
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(this.displaySpeed / 175.0f, 0.0f, 1.0f);
        if (fCoerceIn > 0.85f) {
            primaryColor = android.graphics.Color.parseColor("#FF3366");
        } else if (fCoerceIn > 0.65f) {
            primaryColor = android.graphics.Color.parseColor("#FFD600");
        }
        int i2 = primaryColor;
        this.neonGlowPaint.setColor(i2);
        this.neonGlowPaint.setAlpha(45);
        this.neonGlowPaint.setStrokeWidth(this.dp * 8.5f);
        canvas.drawArc(this.neonBounds, 140.0f, 260.0f, false, this.neonGlowPaint);
        this.neonGlowPaint.setAlpha(135);
        this.neonGlowPaint.setStrokeWidth(this.dp * 4.8f);
        canvas.drawArc(this.neonBounds, 140.0f, 260.0f, false, this.neonGlowPaint);
        this.neonCorePaint.setColor(i2);
        this.neonCorePaint.setAlpha(255);
        this.neonCorePaint.setStrokeWidth(this.dp * 2.8f);
        canvas.drawArc(this.neonBounds, 140.0f, 260.0f, false, this.neonCorePaint);
        this.neonWhiteCorePaint.setStrokeWidth(this.dp * 1.1f);
        this.neonWhiteCorePaint.setAlpha(230);
        canvas.drawArc(this.neonBounds, 140.0f, 260.0f, false, this.neonWhiteCorePaint);
        drawNeonTerminalSpark(canvas, cx, cy, f4, 140.0f);
        drawNeonTerminalSpark(canvas, cx, cy, f4, 40.0f);
    }

    private final void drawNeonTerminalSpark(android.graphics.Canvas canvas, float cx, float cy, float r, float angleDeg) {
        double radians = java.lang.Math.toRadians(angleDeg);
        float fCos = cx + (((float) java.lang.Math.cos(radians)) * r);
        float fSin = cy + (r * ((float) java.lang.Math.sin(radians)));
        this.flarePaint.setColor(-1);
        this.flarePaint.setAlpha(220);
        canvas.drawCircle(fCos, fSin, this.dp * 1.5f, this.flarePaint);
    }

    private final void buildBlockPath(android.graphics.Path path, float cx, float cy, float innerR, float outerR, float startAngle, float sweepAngle) {
        path.reset();
        this.rectOuter.set(cx - outerR, cy - outerR, cx + outerR, outerR + cy);
        this.rectInner.set(cx - innerR, cy - innerR, cx + innerR, cy + innerR);
        path.arcTo(this.rectOuter, startAngle, sweepAngle);
        path.arcTo(this.rectInner, startAngle + sweepAngle, -sweepAngle);
        path.close();
    }

    private final int getSpeedColor(float ratio) {
        int[] iArr;
        float[] fArr = {0.0f, 0.25f, 0.5f, 0.75f, 1.0f};
        if (this.dashboardTheme.getIsLightMode()) {
            iArr = new int[]{this.dashboardTheme.getPrimaryColor(), android.graphics.Color.parseColor("#00C7BE"), android.graphics.Color.parseColor("#34C759"), android.graphics.Color.parseColor("#FF9500"), android.graphics.Color.parseColor("#FF3B30")};
        } else {
            iArr = new int[]{this.dashboardTheme.getPrimaryColor(), interpolateColor(this.dashboardTheme.getPrimaryColor(), android.graphics.Color.parseColor("#00FFC4"), 0.5f), android.graphics.Color.parseColor("#00FFC4"), android.graphics.Color.parseColor("#FFE500"), android.graphics.Color.parseColor("#FF0055")};
        }
        int i = 0;
        while (i < 4) {
            int i2 = i + 1;
            float f = fArr[i2];
            if (ratio <= f) {
                float f2 = fArr[i];
                return interpolateColor(iArr[i], iArr[i2], (ratio - f2) / (f - f2));
            }
            i = i2;
        }
        return kotlin.collections.ArraysKt.last(iArr);
    }

    private final int getLuminousHighlight(int color) {
        return android.graphics.Color.rgb(kotlin.ranges.RangesKt.coerceIn((int) ((android.graphics.Color.red(color) * 0.7f) + 76.5f), 0, 255), kotlin.ranges.RangesKt.coerceIn((int) ((android.graphics.Color.green(color) * 0.7f) + 76.5f), 0, 255), kotlin.ranges.RangesKt.coerceIn((int) ((android.graphics.Color.blue(color) * 0.7f) + 76.5f), 0, 255));
    }

    private final int getDeepShadow(int color) {
        return android.graphics.Color.rgb((int) (android.graphics.Color.red(color) * 0.5f), (int) (android.graphics.Color.green(color) * 0.5f), (int) (android.graphics.Color.blue(color) * 0.5f));
    }

    private final int interpolateColor(int c1, int c2, float f) {
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(f, 0.0f, 1.0f);
        return android.graphics.Color.argb((int) (android.graphics.Color.alpha(c1) + ((android.graphics.Color.alpha(c2) - android.graphics.Color.alpha(c1)) * fCoerceIn)), (int) (android.graphics.Color.red(c1) + ((android.graphics.Color.red(c2) - android.graphics.Color.red(c1)) * fCoerceIn)), (int) (android.graphics.Color.green(c1) + ((android.graphics.Color.green(c2) - android.graphics.Color.green(c1)) * fCoerceIn)), (int) (android.graphics.Color.blue(c1) + (fCoerceIn * (android.graphics.Color.blue(c2) - android.graphics.Color.blue(c1)))));
    }
}
