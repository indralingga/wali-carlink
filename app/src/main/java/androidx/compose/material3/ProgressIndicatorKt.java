package androidx.compose.material3;

/* JADX INFO: compiled from: ProgressIndicator.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u001aR\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a0\u0010%\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001aD\u0010%\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a8\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001aL\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010,\u001a\u00020\u00052\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u00108\u001aH\u00109\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010(2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a0\u00109\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+H\u0007ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a:\u00109\u001a\u00020&2\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010?\u001a8\u00109\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+H\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010A\u001aB\u00109\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u00132\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020/H\u0007ø\u0001\u0000¢\u0006\u0004\b:\u0010B\u001a6\u0010C\u001a\u00020&*\u00020D2\u0006\u0010E\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010G\u001a\u00020HH\u0002ø\u0001\u0000¢\u0006\u0004\bI\u0010J\u001a&\u0010K\u001a\u00020&*\u00020D2\u0006\u0010*\u001a\u00020+2\u0006\u0010G\u001a\u00020HH\u0002ø\u0001\u0000¢\u0006\u0004\bL\u0010M\u001a6\u0010N\u001a\u00020&*\u00020D2\u0006\u0010E\u001a\u00020\u00012\u0006\u0010F\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010G\u001a\u00020HH\u0002ø\u0001\u0000¢\u0006\u0004\bO\u0010J\u001a>\u0010P\u001a\u00020&*\u00020D2\u0006\u0010E\u001a\u00020\u00012\u0006\u0010,\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010G\u001a\u00020HH\u0002ø\u0001\u0000¢\u0006\u0004\bQ\u0010R\u001a>\u0010S\u001a\u00020&*\u00020D2\u0006\u0010T\u001a\u00020\u00012\u0006\u0010U\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010.\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\bV\u0010W\u001a.\u0010X\u001a\u00020&*\u00020D2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010.\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\bY\u0010Z\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0016\u001a\u00020\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0017\u0010\u0007\"\u0016\u0010\u0018\u001a\u00020\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0019\u0010\u0007\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010#\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u000e\u0010$\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006["}, d2 = {"BaseRotationAngle", "", "CircularEasing", "Landroidx/compose/animation/core/CubicBezierEasing;", "CircularIndicatorDiameter", "Landroidx/compose/ui/unit/Dp;", "getCircularIndicatorDiameter", "()F", "F", "FirstLineHeadDelay", "", "FirstLineHeadDuration", "FirstLineHeadEasing", "FirstLineTailDelay", "FirstLineTailDuration", "FirstLineTailEasing", "HeadAndTailAnimationDuration", "HeadAndTailDelayDuration", "IncreaseSemanticsBounds", "Landroidx/compose/ui/Modifier;", "JumpRotationAngle", "LinearAnimationDuration", "LinearIndicatorHeight", "getLinearIndicatorHeight", "LinearIndicatorWidth", "getLinearIndicatorWidth", "RotationAngleOffset", "RotationDuration", "RotationsPerCycle", "SecondLineHeadDelay", "SecondLineHeadDuration", "SecondLineHeadEasing", "SecondLineTailDelay", "SecondLineTailDuration", "SecondLineTailEasing", "SemanticsBoundsPadding", "StartAngleOffset", "CircularProgressIndicator", "", "progress", "Lkotlin/Function0;", "modifier", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "strokeWidth", "trackColor", "strokeCap", "Landroidx/compose/ui/graphics/StrokeCap;", "CircularProgressIndicator-DUhRLBM", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-aM-cp0Q", "(Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-LxG7B9w", "(Landroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "CircularProgressIndicator-MBs18nI", "(FLandroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "(FLandroidx/compose/ui/Modifier;JFJILandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator", "LinearProgressIndicator-_5eSR-E", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-RIQooxk", "(Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-2cYBFYY", "(Landroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "LinearProgressIndicator-eaDK9VM", "(FLandroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "(FLandroidx/compose/ui/Modifier;JJILandroidx/compose/runtime/Composer;II)V", "drawCircularIndicator", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "startAngle", "sweep", "stroke", "Landroidx/compose/ui/graphics/drawscope/Stroke;", "drawCircularIndicator-42QJj7c", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawCircularIndicatorTrack", "drawCircularIndicatorTrack-bw27NRU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawDeterminateCircularIndicator", "drawDeterminateCircularIndicator-42QJj7c", "drawIndeterminateCircularIndicator", "drawIndeterminateCircularIndicator-hrjfTZI", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFJLandroidx/compose/ui/graphics/drawscope/Stroke;)V", "drawLinearIndicator", "startFraction", "endFraction", "drawLinearIndicator-qYKTg0g", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJFI)V", "drawLinearIndicatorTrack", "drawLinearIndicatorTrack-AZGd3zU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFI)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ProgressIndicatorKt {
    private static final float BaseRotationAngle = 286.0f;
    private static final androidx.compose.animation.core.CubicBezierEasing CircularEasing;
    private static final float CircularIndicatorDiameter;
    private static final int FirstLineHeadDelay = 0;
    private static final int FirstLineHeadDuration = 750;
    private static final androidx.compose.animation.core.CubicBezierEasing FirstLineHeadEasing;
    private static final int FirstLineTailDelay = 333;
    private static final int FirstLineTailDuration = 850;
    private static final androidx.compose.animation.core.CubicBezierEasing FirstLineTailEasing;
    private static final int HeadAndTailAnimationDuration = 666;
    private static final int HeadAndTailDelayDuration = 666;
    private static final androidx.compose.ui.Modifier IncreaseSemanticsBounds;
    private static final float JumpRotationAngle = 290.0f;
    private static final int LinearAnimationDuration = 1800;
    private static final float LinearIndicatorHeight;
    private static final float LinearIndicatorWidth;
    private static final float RotationAngleOffset = 216.0f;
    private static final int RotationDuration = 1332;
    private static final int RotationsPerCycle = 5;
    private static final int SecondLineHeadDelay = 1000;
    private static final int SecondLineHeadDuration = 567;
    private static final androidx.compose.animation.core.CubicBezierEasing SecondLineHeadEasing;
    private static final int SecondLineTailDelay = 1267;
    private static final int SecondLineTailDuration = 533;
    private static final androidx.compose.animation.core.CubicBezierEasing SecondLineTailEasing;
    private static final float SemanticsBoundsPadding;
    private static final float StartAngleOffset = -90.0f;

    public static final float getCircularIndicatorDiameter() {
        return CircularIndicatorDiameter;
    }

    public static final float getLinearIndicatorHeight() {
        return LinearIndicatorHeight;
    }

    public static final float getLinearIndicatorWidth() {
        return LinearIndicatorWidth;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0151  */
    /* JADX WARN: Code duplicated, block: B:102:0x0159  */
    /* JADX WARN: Code duplicated, block: B:105:0x0185  */
    /* JADX WARN: Code duplicated, block: B:107:0x018b  */
    /* JADX WARN: Code duplicated, block: B:113:0x019a  */
    /* JADX WARN: Code duplicated, block: B:114:0x019c  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:119:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01be  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:136:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:91:0x0116  */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:95:0x011f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0127  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: LinearProgressIndicator-_5eSR-E, reason: not valid java name */
    public static final void m1815LinearProgressIndicator_5eSRE(final kotlin.jvm.functions.Function0<java.lang.Float> function0, androidx.compose.ui.Modifier modifier, long j, long j2, int i, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.Modifier modifier2;
        long linearColor;
        long j3;
        int i5;
        int i6;
        int i7;
        long linearTrackColor;
        int iM1806getLinearStrokeCapKaPHkGw;
        final long j4;
        boolean z;
        java.lang.Object objRememberedValue;
        final kotlin.jvm.functions.Function0 function1;
        boolean zChanged;
        java.lang.Object objRememberedValue2;
        boolean z2;
        boolean z3;
        int i8;
        java.lang.Object obj;
        final int i9;
        final long j5;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i10;
        int i11;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1796992155);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(LinearProgressIndicator)P(2,1,0:c#ui.graphics.Color,4:c#ui.graphics.Color,3:c#ui.graphics.StrokeCap)81@3829L11,82@3892L16,85@4010L31,89@4162L102,93@4334L196,86@4046L484:ProgressIndicator.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                linearColor = j;
                if ((i3 & 4) == 0 || !composerStartRestartGroup.changed(linearColor)) {
                    i11 = 128;
                } else {
                    i11 = 256;
                }
                i4 |= i11;
            } else {
                linearColor = j;
            }
            if ((i2 & 3072) == 0) {
                j3 = j2;
                if ((i3 & 8) == 0 || !composerStartRestartGroup.changed(j3)) {
                    i10 = 1024;
                } else {
                    i10 = 2048;
                }
                i4 |= i10;
            } else {
                j3 = j2;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    i6 = i;
                    if (composerStartRestartGroup.changed(i6)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i4 |= i7;
                }
                if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if ((i3 & 8) != 0) {
                            linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                            i4 &= -7169;
                        } else {
                            linearTrackColor = j3;
                        }
                        if (i5 != 0) {
                            iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        } else {
                            iM1806getLinearStrokeCapKaPHkGw = i6;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                        }
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                        linearTrackColor = j3;
                    }
                    j4 = linearColor;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1796992155, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:84)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1348540816);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    boolean z4 = true;
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.Modifier modifierThen = modifier2.then(IncreaseSemanticsBounds);
                    composerStartRestartGroup.startReplaceableGroup(-1348540664);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(function1);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.Modifier modifierM677sizeVpY3zN4 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifierThen, true, (kotlin.jvm.functions.Function1) objRememberedValue2), LinearIndicatorWidth, LinearIndicatorHeight);
                    composerStartRestartGroup.startReplaceableGroup(-1348540492);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    boolean z5 = (((i4 & 7168) ^ 3072) <= 2048 && composerStartRestartGroup.changed(linearTrackColor)) || (i4 & 3072) == 2048;
                    if ((57344 & i4) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zChanged2 = z5 | z2 | composerStartRestartGroup.changed(function1);
                    if ((((i4 & 896) ^ 384) > 256 || !composerStartRestartGroup.changed(j4)) && (i4 & 384) != 256) {
                    }
                    z3 = zChanged2 | z4;
                    java.lang.Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!z3 || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        i8 = 0;
                        final long j6 = linearTrackColor;
                        final int i13 = iM1806getLinearStrokeCapKaPHkGw;
                        obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                                androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j6, fM3299getHeightimpl, i13);
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i13);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(obj);
                    } else {
                        obj = objRememberedValue3;
                        i8 = 0;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN4, (kotlin.jvm.functions.Function1) obj, composerStartRestartGroup, i8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    i9 = iM1806getLinearStrokeCapKaPHkGw;
                    j3 = linearTrackColor;
                    j5 = j4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    i9 = i6;
                    j5 = linearColor;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = modifier2;
                    final long j7 = j3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i14) {
                            androidx.compose.material3.ProgressIndicatorKt.m1815LinearProgressIndicator_5eSRE(function0, modifier3, j5, j7, i9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 24576;
            i6 = i;
            if ((i4 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        linearTrackColor = j3;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    } else {
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        linearTrackColor = j3;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    } else {
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                }
                j4 = linearColor;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1796992155, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:84)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1348540816);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                boolean z6 = true;
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierThen2 = modifier2.then(IncreaseSemanticsBounds);
                composerStartRestartGroup.startReplaceableGroup(-1348540664);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierM677sizeVpY3zN5 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifierThen2, true, (kotlin.jvm.functions.Function1) objRememberedValue2), LinearIndicatorWidth, LinearIndicatorHeight);
                composerStartRestartGroup.startReplaceableGroup(-1348540492);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if (((i4 & 7168) ^ 3072) <= 2048) {
                }
                if ((57344 & i4) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zChanged3 = z5 | z2 | composerStartRestartGroup.changed(function1);
                z6 = ((i4 & 896) ^ 384) > 256 ? false : false;
                z3 = zChanged3 | z6;
                java.lang.Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    i8 = 0;
                    final long j8 = linearTrackColor;
                    final int i14 = iM1806getLinearStrokeCapKaPHkGw;
                    obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j8, fM3299getHeightimpl, i14);
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i14);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    i8 = 0;
                    final long j9 = linearTrackColor;
                    final int i15 = iM1806getLinearStrokeCapKaPHkGw;
                    obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j9, fM3299getHeightimpl, i15);
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i15);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN5, (kotlin.jvm.functions.Function1) obj, composerStartRestartGroup, i8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i9 = iM1806getLinearStrokeCapKaPHkGw;
                j3 = linearTrackColor;
                j5 = j4;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        linearTrackColor = j3;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    } else {
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        linearTrackColor = j3;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    } else {
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                }
                j4 = linearColor;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1796992155, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:84)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1348540816);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                boolean z7 = true;
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierThen3 = modifier2.then(IncreaseSemanticsBounds);
                composerStartRestartGroup.startReplaceableGroup(-1348540664);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierM677sizeVpY3zN6 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifierThen3, true, (kotlin.jvm.functions.Function1) objRememberedValue2), LinearIndicatorWidth, LinearIndicatorHeight);
                composerStartRestartGroup.startReplaceableGroup(-1348540492);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if (((i4 & 7168) ^ 3072) <= 2048) {
                }
                if ((57344 & i4) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zChanged4 = z5 | z2 | composerStartRestartGroup.changed(function1);
                if (((i4 & 896) ^ 384) > 256) {
                }
                z3 = zChanged4 | z7;
                java.lang.Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    i8 = 0;
                    final long j10 = linearTrackColor;
                    final int i16 = iM1806getLinearStrokeCapKaPHkGw;
                    obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j10, fM3299getHeightimpl, i16);
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i16);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    i8 = 0;
                    final long j11 = linearTrackColor;
                    final int i17 = iM1806getLinearStrokeCapKaPHkGw;
                    obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j11, fM3299getHeightimpl, i17);
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i17);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN6, (kotlin.jvm.functions.Function1) obj, composerStartRestartGroup, i8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i9 = iM1806getLinearStrokeCapKaPHkGw;
                j3 = linearTrackColor;
                j5 = j4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier4 = modifier2;
                final long j12 = j3;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                        androidx.compose.material3.ProgressIndicatorKt.m1815LinearProgressIndicator_5eSRE(function0, modifier4, j5, j12, i9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 48;
        modifier2 = modifier;
        if ((i2 & 384) == 0) {
            linearColor = j;
            if ((i3 & 4) == 0) {
                i11 = 128;
            } else {
                i11 = 128;
            }
            i4 |= i11;
        } else {
            linearColor = j;
        }
        if ((i2 & 3072) == 0) {
            j3 = j2;
            if ((i3 & 8) == 0) {
                i10 = 1024;
            } else {
                i10 = 1024;
            }
            i4 |= i10;
        } else {
            j3 = j2;
        }
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                i6 = i;
                if (composerStartRestartGroup.changed(i6)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((i4 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        linearTrackColor = j3;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    } else {
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        linearTrackColor = j3;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    } else {
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                }
                j4 = linearColor;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1796992155, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:84)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1348540816);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                boolean z8 = true;
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierThen4 = modifier2.then(IncreaseSemanticsBounds);
                composerStartRestartGroup.startReplaceableGroup(-1348540664);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierM677sizeVpY3zN7 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifierThen4, true, (kotlin.jvm.functions.Function1) objRememberedValue2), LinearIndicatorWidth, LinearIndicatorHeight);
                composerStartRestartGroup.startReplaceableGroup(-1348540492);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if (((i4 & 7168) ^ 3072) <= 2048) {
                }
                if ((57344 & i4) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zChanged5 = z5 | z2 | composerStartRestartGroup.changed(function1);
                if (((i4 & 896) ^ 384) > 256) {
                }
                z3 = zChanged5 | z8;
                java.lang.Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    i8 = 0;
                    final long j13 = linearTrackColor;
                    final int i18 = iM1806getLinearStrokeCapKaPHkGw;
                    obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j13, fM3299getHeightimpl, i18);
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i18);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    i8 = 0;
                    final long j14 = linearTrackColor;
                    final int i19 = iM1806getLinearStrokeCapKaPHkGw;
                    obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j14, fM3299getHeightimpl, i19);
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i19);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN7, (kotlin.jvm.functions.Function1) obj, composerStartRestartGroup, i8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i9 = iM1806getLinearStrokeCapKaPHkGw;
                j3 = linearTrackColor;
                j5 = j4;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        linearTrackColor = j3;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    } else {
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        linearTrackColor = j3;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    } else {
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                }
                j4 = linearColor;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1796992155, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:84)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1348540816);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                boolean z9 = true;
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierThen5 = modifier2.then(IncreaseSemanticsBounds);
                composerStartRestartGroup.startReplaceableGroup(-1348540664);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierM677sizeVpY3zN8 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifierThen5, true, (kotlin.jvm.functions.Function1) objRememberedValue2), LinearIndicatorWidth, LinearIndicatorHeight);
                composerStartRestartGroup.startReplaceableGroup(-1348540492);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if (((i4 & 7168) ^ 3072) <= 2048) {
                }
                if ((57344 & i4) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zChanged6 = z5 | z2 | composerStartRestartGroup.changed(function1);
                if (((i4 & 896) ^ 384) > 256) {
                }
                z3 = zChanged6 | z9;
                java.lang.Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (z3) {
                    i8 = 0;
                    final long j15 = linearTrackColor;
                    final int i110 = iM1806getLinearStrokeCapKaPHkGw;
                    obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j15, fM3299getHeightimpl, i110);
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i110);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    i8 = 0;
                    final long j16 = linearTrackColor;
                    final int i111 = iM1806getLinearStrokeCapKaPHkGw;
                    obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j16, fM3299getHeightimpl, i111);
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i111);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN8, (kotlin.jvm.functions.Function1) obj, composerStartRestartGroup, i8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i9 = iM1806getLinearStrokeCapKaPHkGw;
                j3 = linearTrackColor;
                j5 = j4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = modifier2;
                final long j17 = j3;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i112) {
                        androidx.compose.material3.ProgressIndicatorKt.m1815LinearProgressIndicator_5eSRE(function0, modifier5, j5, j17, i9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 24576;
        i6 = i;
        if ((i4 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                } else {
                    linearTrackColor = j3;
                }
                if (i5 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                } else {
                    iM1806getLinearStrokeCapKaPHkGw = i6;
                }
            } else {
                if (i12 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                } else {
                    linearTrackColor = j3;
                }
                if (i5 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                } else {
                    iM1806getLinearStrokeCapKaPHkGw = i6;
                }
            }
            j4 = linearColor;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1796992155, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:84)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1348540816);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            boolean z10 = true;
            if ((i4 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierThen6 = modifier2.then(IncreaseSemanticsBounds);
            composerStartRestartGroup.startReplaceableGroup(-1348540664);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(function1);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierM677sizeVpY3zN9 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifierThen6, true, (kotlin.jvm.functions.Function1) objRememberedValue2), LinearIndicatorWidth, LinearIndicatorHeight);
            composerStartRestartGroup.startReplaceableGroup(-1348540492);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if (((i4 & 7168) ^ 3072) <= 2048) {
            }
            if ((57344 & i4) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zChanged7 = z5 | z2 | composerStartRestartGroup.changed(function1);
            if (((i4 & 896) ^ 384) > 256) {
            }
            z3 = zChanged7 | z10;
            java.lang.Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (z3) {
                i8 = 0;
                final long j18 = linearTrackColor;
                final int i112 = iM1806getLinearStrokeCapKaPHkGw;
                obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                        androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j18, fM3299getHeightimpl, i112);
                        androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i112);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                i8 = 0;
                final long j19 = linearTrackColor;
                final int i113 = iM1806getLinearStrokeCapKaPHkGw;
                obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                        androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j19, fM3299getHeightimpl, i113);
                        androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i113);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN9, (kotlin.jvm.functions.Function1) obj, composerStartRestartGroup, i8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            i9 = iM1806getLinearStrokeCapKaPHkGw;
            j3 = linearTrackColor;
            j5 = j4;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                } else {
                    linearTrackColor = j3;
                }
                if (i5 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                } else {
                    iM1806getLinearStrokeCapKaPHkGw = i6;
                }
            } else {
                if (i12 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                } else {
                    linearTrackColor = j3;
                }
                if (i5 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                } else {
                    iM1806getLinearStrokeCapKaPHkGw = i6;
                }
            }
            j4 = linearColor;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1796992155, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:84)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1348540816);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            boolean z11 = true;
            if ((i4 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$coercedProgress$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierThen7 = modifier2.then(IncreaseSemanticsBounds);
            composerStartRestartGroup.startReplaceableGroup(-1348540664);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(function1);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierM677sizeVpY3zN10 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifierThen7, true, (kotlin.jvm.functions.Function1) objRememberedValue2), LinearIndicatorWidth, LinearIndicatorHeight);
            composerStartRestartGroup.startReplaceableGroup(-1348540492);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if (((i4 & 7168) ^ 3072) <= 2048) {
            }
            if ((57344 & i4) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zChanged8 = z5 | z2 | composerStartRestartGroup.changed(function1);
            if (((i4 & 896) ^ 384) > 256) {
            }
            z3 = zChanged8 | z11;
            java.lang.Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (z3) {
                i8 = 0;
                final long j110 = linearTrackColor;
                final int i114 = iM1806getLinearStrokeCapKaPHkGw;
                obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                        androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j110, fM3299getHeightimpl, i114);
                        androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i114);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                i8 = 0;
                final long j111 = linearTrackColor;
                final int i115 = iM1806getLinearStrokeCapKaPHkGw;
                obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                        androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j111, fM3299getHeightimpl, i115);
                        androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, function1.invoke().floatValue(), j4, fM3299getHeightimpl, i115);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN10, (kotlin.jvm.functions.Function1) obj, composerStartRestartGroup, i8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            i9 = iM1806getLinearStrokeCapKaPHkGw;
            j3 = linearTrackColor;
            j5 = j4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier6 = modifier2;
            final long j112 = j3;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i116) {
                    androidx.compose.material3.ProgressIndicatorKt.m1815LinearProgressIndicator_5eSRE(function0, modifier6, j5, j112, i9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0256  */
    /* JADX WARN: Code duplicated, block: B:103:0x025e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0288  */
    /* JADX WARN: Code duplicated, block: B:110:0x0294  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x0099  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0 A[PHI: r2 r4 r8 r10
  0x00b0: PHI (r2v7 androidx.compose.ui.Modifier) = (r2v3 androidx.compose.ui.Modifier), (r2v10 androidx.compose.ui.Modifier) binds: [B:72:0x00d7, B:61:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r4v16 int) = (r4v12 int), (r4v18 int) binds: [B:72:0x00d7, B:61:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r8v36 long) = (r8v2 long), (r8v1 long) binds: [B:72:0x00d7, B:61:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r10v17 long) = (r10v2 long), (r10v1 long) binds: [B:72:0x00d7, B:61:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x0203  */
    /* JADX WARN: Code duplicated, block: B:82:0x020c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0212 A[PHI: r10
  0x0212: PHI (r10v15 long) = (r10v13 long), (r10v16 long) binds: [B:84:0x0210, B:80:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0215  */
    /* JADX WARN: Code duplicated, block: B:89:0x021c  */
    /* JADX WARN: Code duplicated, block: B:90:0x021f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0237  */
    /* JADX WARN: Code duplicated, block: B:95:0x023d  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: LinearProgressIndicator-2cYBFYY, reason: not valid java name */
    public static final void m1812LinearProgressIndicator2cYBFYY(androidx.compose.ui.Modifier modifier, long j, long j2, int i, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        androidx.compose.ui.Modifier modifier2;
        int i4;
        long linearColor;
        long linearTrackColor;
        int i5;
        androidx.compose.ui.Modifier.Companion companion;
        int iM1806getLinearStrokeCapKaPHkGw;
        int i6;
        long j3;
        long j4;
        int i7;
        long j5;
        final androidx.compose.runtime.State<java.lang.Float> stateAnimateFloat;
        final androidx.compose.runtime.State<java.lang.Float> stateAnimateFloat2;
        final androidx.compose.runtime.State<java.lang.Float> stateAnimateFloat3;
        final androidx.compose.runtime.State<java.lang.Float> stateAnimateFloat4;
        long j6;
        boolean z;
        boolean z2;
        boolean zChanged;
        java.lang.Object objRememberedValue;
        final int i8;
        final long j7;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-476865359);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(LinearProgressIndicator)P(1,0:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.StrokeCap)118@5518L11,119@5581L16,122@5702L28,126@5984L320,137@6348L320,148@6713L324,159@7082L324,175@7581L660,170@7411L830:ProgressIndicator.kt#uh7d8r");
        int i9 = i3 & 1;
        if (i9 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            linearColor = j;
            i4 |= ((i3 & 2) == 0 && composerStartRestartGroup.changed(linearColor)) ? 32 : 16;
        } else {
            linearColor = j;
        }
        if ((i2 & 384) == 0) {
            linearTrackColor = j2;
            i4 |= ((i3 & 4) == 0 && composerStartRestartGroup.changed(linearTrackColor)) ? 256 : 128;
        } else {
            linearTrackColor = j2;
        }
        int i10 = i3 & 8;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                i5 = i;
                i4 |= composerStartRestartGroup.changed(i5) ? 2048 : 1024;
            }
            if ((i4 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                    }
                    companion = modifier2;
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -113;
                    }
                    if ((i3 & 4) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i10 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        i6 = i4;
                        j3 = linearColor;
                        j4 = linearTrackColor;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-476865359, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:121)");
                    }
                    androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                    boolean z3 = true;
                    i7 = i6;
                    j5 = j4;
                    stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            invoke2(keyframesSpecConfig);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            keyframesSpecConfig.setDurationMillis(1800);
                            keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.FirstLineHeadEasing);
                            keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 750);
                        }
                    }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                    stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            invoke2(keyframesSpecConfig);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            keyframesSpecConfig.setDurationMillis(1800);
                            keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 333), androidx.compose.material3.ProgressIndicatorKt.FirstLineTailEasing);
                            keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1183);
                        }
                    }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                    stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            invoke2(keyframesSpecConfig);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            keyframesSpecConfig.setDurationMillis(1800);
                            keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 1000), androidx.compose.material3.ProgressIndicatorKt.SecondLineHeadEasing);
                            keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1567);
                        }
                    }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                    stateAnimateFloat4 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            invoke2(keyframesSpecConfig);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            keyframesSpecConfig.setDurationMillis(1800);
                            keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 1267), androidx.compose.material3.ProgressIndicatorKt.SecondLineTailEasing);
                            keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1800);
                        }
                    }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                    androidx.compose.ui.Modifier modifierM677sizeVpY3zN4 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion.then(IncreaseSemanticsBounds)), LinearIndicatorWidth, LinearIndicatorHeight);
                    composerStartRestartGroup.startReplaceableGroup(-1348537245);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if (((i7 & 896) ^ 384) > 256) {
                        j6 = j5;
                        if (!composerStartRestartGroup.changed(j6)) {
                            z = true;
                        }
                        if ((i7 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean zChanged2 = z | z2 | composerStartRestartGroup.changed(stateAnimateFloat) | composerStartRestartGroup.changed(stateAnimateFloat2);
                        if ((((i7 & 112) ^ 48) > 32 || !composerStartRestartGroup.changed(j3)) && (i7 & 48) != 32) {
                        }
                        zChanged = zChanged2 | z3 | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat4);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            final long j8 = j6;
                            final int i11 = iM1806getLinearStrokeCapKaPHkGw;
                            final long j9 = j3;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    invoke2(drawScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                                    androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j8, fM3299getHeightimpl, i11);
                                    if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                        androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j9, fM3299getHeightimpl, i11);
                                    }
                                    if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                        androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j9, fM3299getHeightimpl, i11);
                                    }
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN4, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        linearColor = j3;
                        i8 = iM1806getLinearStrokeCapKaPHkGw;
                        j7 = j6;
                    } else {
                        j6 = j5;
                    }
                    if ((i7 & 384) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if ((i7 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zChanged3 = z | z2 | composerStartRestartGroup.changed(stateAnimateFloat) | composerStartRestartGroup.changed(stateAnimateFloat2);
                    z3 = ((i7 & 112) ^ 48) > 32 ? false : false;
                    zChanged = zChanged3 | z3 | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat4);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j10 = j6;
                        final int i12 = iM1806getLinearStrokeCapKaPHkGw;
                        final long j11 = j3;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                                androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j10, fM3299getHeightimpl, i12);
                                if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j11, fM3299getHeightimpl, i12);
                                }
                                if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j11, fM3299getHeightimpl, i12);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j12 = j6;
                        final int i13 = iM1806getLinearStrokeCapKaPHkGw;
                        final long j13 = j3;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                                androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j12, fM3299getHeightimpl, i13);
                                if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j13, fM3299getHeightimpl, i13);
                                }
                                if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j13, fM3299getHeightimpl, i13);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN4, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    linearColor = j3;
                    i8 = iM1806getLinearStrokeCapKaPHkGw;
                    j7 = j6;
                }
                j4 = linearTrackColor;
                iM1806getLinearStrokeCapKaPHkGw = i5;
                i6 = i4;
                j3 = linearColor;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-476865359, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:121)");
                }
                androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition2 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                boolean z4 = true;
                i7 = i6;
                j5 = j4;
                stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1800);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.FirstLineHeadEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 750);
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1800);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 333), androidx.compose.material3.ProgressIndicatorKt.FirstLineTailEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1183);
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1800);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 1000), androidx.compose.material3.ProgressIndicatorKt.SecondLineHeadEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1567);
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat4 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1800);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 1267), androidx.compose.material3.ProgressIndicatorKt.SecondLineTailEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1800);
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                androidx.compose.ui.Modifier modifierM677sizeVpY3zN5 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion.then(IncreaseSemanticsBounds)), LinearIndicatorWidth, LinearIndicatorHeight);
                composerStartRestartGroup.startReplaceableGroup(-1348537245);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if (((i7 & 896) ^ 384) > 256) {
                    j6 = j5;
                    if (!composerStartRestartGroup.changed(j6)) {
                        z = true;
                    }
                    if ((i7 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zChanged4 = z | z2 | composerStartRestartGroup.changed(stateAnimateFloat) | composerStartRestartGroup.changed(stateAnimateFloat2);
                    if (((i7 & 112) ^ 48) > 32) {
                    }
                    zChanged = zChanged4 | z4 | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat4);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j14 = j6;
                        final int i14 = iM1806getLinearStrokeCapKaPHkGw;
                        final long j15 = j3;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                                androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j14, fM3299getHeightimpl, i14);
                                if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j15, fM3299getHeightimpl, i14);
                                }
                                if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j15, fM3299getHeightimpl, i14);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j16 = j6;
                        final int i15 = iM1806getLinearStrokeCapKaPHkGw;
                        final long j17 = j3;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                                androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j16, fM3299getHeightimpl, i15);
                                if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j17, fM3299getHeightimpl, i15);
                                }
                                if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j17, fM3299getHeightimpl, i15);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN5, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    linearColor = j3;
                    i8 = iM1806getLinearStrokeCapKaPHkGw;
                    j7 = j6;
                } else {
                    j6 = j5;
                }
                if ((i7 & 384) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                if ((i7 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zChanged5 = z | z2 | composerStartRestartGroup.changed(stateAnimateFloat) | composerStartRestartGroup.changed(stateAnimateFloat2);
                if (((i7 & 112) ^ 48) > 32) {
                }
                zChanged = zChanged5 | z4 | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat4);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j18 = j6;
                    final int i16 = iM1806getLinearStrokeCapKaPHkGw;
                    final long j19 = j3;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j18, fM3299getHeightimpl, i16);
                            if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j19, fM3299getHeightimpl, i16);
                            }
                            if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j19, fM3299getHeightimpl, i16);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j110 = j6;
                    final int i17 = iM1806getLinearStrokeCapKaPHkGw;
                    final long j111 = j3;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j110, fM3299getHeightimpl, i17);
                            if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j111, fM3299getHeightimpl, i17);
                            }
                            if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j111, fM3299getHeightimpl, i17);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN5, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                linearColor = j3;
                i8 = iM1806getLinearStrokeCapKaPHkGw;
                j7 = j6;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                companion = modifier2;
                j7 = linearTrackColor;
                i8 = i5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier3 = companion;
                final long j20 = linearColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                        androidx.compose.material3.ProgressIndicatorKt.m1812LinearProgressIndicator2cYBFYY(modifier3, j20, j7, i8, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 3072;
        i5 = i;
        if ((i4 & 1171) == 1170) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i3 & 2) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -113;
                }
                if ((i3 & 4) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i10 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    i6 = i4;
                    j3 = linearColor;
                    j4 = linearTrackColor;
                } else {
                    j4 = linearTrackColor;
                    iM1806getLinearStrokeCapKaPHkGw = i5;
                    i6 = i4;
                    j3 = linearColor;
                }
            } else {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i3 & 2) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -113;
                }
                if ((i3 & 4) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i10 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    i6 = i4;
                    j3 = linearColor;
                    j4 = linearTrackColor;
                } else {
                    j4 = linearTrackColor;
                    iM1806getLinearStrokeCapKaPHkGw = i5;
                    i6 = i4;
                    j3 = linearColor;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-476865359, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:121)");
            }
            androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition3 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
            boolean z5 = true;
            i7 = i6;
            j5 = j4;
            stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition3, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1800);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.FirstLineHeadEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 750);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition3, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1800);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 333), androidx.compose.material3.ProgressIndicatorKt.FirstLineTailEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1183);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition3, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1800);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 1000), androidx.compose.material3.ProgressIndicatorKt.SecondLineHeadEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1567);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat4 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition3, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1800);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 1267), androidx.compose.material3.ProgressIndicatorKt.SecondLineTailEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1800);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            androidx.compose.ui.Modifier modifierM677sizeVpY3zN6 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion.then(IncreaseSemanticsBounds)), LinearIndicatorWidth, LinearIndicatorHeight);
            composerStartRestartGroup.startReplaceableGroup(-1348537245);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if (((i7 & 896) ^ 384) > 256) {
                j6 = j5;
                if (!composerStartRestartGroup.changed(j6)) {
                    z = true;
                }
                if ((i7 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zChanged6 = z | z2 | composerStartRestartGroup.changed(stateAnimateFloat) | composerStartRestartGroup.changed(stateAnimateFloat2);
                if (((i7 & 112) ^ 48) > 32) {
                }
                zChanged = zChanged6 | z5 | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat4);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j112 = j6;
                    final int i18 = iM1806getLinearStrokeCapKaPHkGw;
                    final long j113 = j3;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j112, fM3299getHeightimpl, i18);
                            if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j113, fM3299getHeightimpl, i18);
                            }
                            if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j113, fM3299getHeightimpl, i18);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j114 = j6;
                    final int i19 = iM1806getLinearStrokeCapKaPHkGw;
                    final long j115 = j3;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j114, fM3299getHeightimpl, i19);
                            if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j115, fM3299getHeightimpl, i19);
                            }
                            if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j115, fM3299getHeightimpl, i19);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN6, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                linearColor = j3;
                i8 = iM1806getLinearStrokeCapKaPHkGw;
                j7 = j6;
            } else {
                j6 = j5;
            }
            if ((i7 & 384) == 256) {
                z = true;
            } else {
                z = false;
            }
            if ((i7 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zChanged7 = z | z2 | composerStartRestartGroup.changed(stateAnimateFloat) | composerStartRestartGroup.changed(stateAnimateFloat2);
            if (((i7 & 112) ^ 48) > 32) {
            }
            zChanged = zChanged7 | z5 | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat4);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                final long j116 = j6;
                final int i110 = iM1806getLinearStrokeCapKaPHkGw;
                final long j117 = j3;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                        androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j116, fM3299getHeightimpl, i110);
                        if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j117, fM3299getHeightimpl, i110);
                        }
                        if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j117, fM3299getHeightimpl, i110);
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                final long j118 = j6;
                final int i111 = iM1806getLinearStrokeCapKaPHkGw;
                final long j119 = j3;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                        androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j118, fM3299getHeightimpl, i111);
                        if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j119, fM3299getHeightimpl, i111);
                        }
                        if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j119, fM3299getHeightimpl, i111);
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN6, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            linearColor = j3;
            i8 = iM1806getLinearStrokeCapKaPHkGw;
            j7 = j6;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i3 & 2) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -113;
                }
                if ((i3 & 4) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i10 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    i6 = i4;
                    j3 = linearColor;
                    j4 = linearTrackColor;
                } else {
                    j4 = linearTrackColor;
                    iM1806getLinearStrokeCapKaPHkGw = i5;
                    i6 = i4;
                    j3 = linearColor;
                }
            } else {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i3 & 2) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -113;
                }
                if ((i3 & 4) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i10 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    i6 = i4;
                    j3 = linearColor;
                    j4 = linearTrackColor;
                } else {
                    j4 = linearTrackColor;
                    iM1806getLinearStrokeCapKaPHkGw = i5;
                    i6 = i4;
                    j3 = linearColor;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-476865359, i6, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:121)");
            }
            androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition4 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
            boolean z6 = true;
            i7 = i6;
            j5 = j4;
            stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition4, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineHead$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1800);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.FirstLineHeadEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 750);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition4, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$firstLineTail$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1800);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 333), androidx.compose.material3.ProgressIndicatorKt.FirstLineTailEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1183);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition4, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineHead$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1800);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 1000), androidx.compose.material3.ProgressIndicatorKt.SecondLineHeadEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1567);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat4 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition4, 0.0f, 1.0f, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$secondLineTail$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1800);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 1267), androidx.compose.material3.ProgressIndicatorKt.SecondLineTailEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(1.0f), 1800);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            androidx.compose.ui.Modifier modifierM677sizeVpY3zN7 = androidx.compose.foundation.layout.SizeKt.m677sizeVpY3zN4(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion.then(IncreaseSemanticsBounds)), LinearIndicatorWidth, LinearIndicatorHeight);
            composerStartRestartGroup.startReplaceableGroup(-1348537245);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if (((i7 & 896) ^ 384) > 256) {
                j6 = j5;
                if (!composerStartRestartGroup.changed(j6)) {
                    z = true;
                }
                if ((i7 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean zChanged8 = z | z2 | composerStartRestartGroup.changed(stateAnimateFloat) | composerStartRestartGroup.changed(stateAnimateFloat2);
                if (((i7 & 112) ^ 48) > 32) {
                }
                zChanged = zChanged8 | z6 | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat4);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j1110 = j6;
                    final int i112 = iM1806getLinearStrokeCapKaPHkGw;
                    final long j1111 = j3;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j1110, fM3299getHeightimpl, i112);
                            if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j1111, fM3299getHeightimpl, i112);
                            }
                            if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j1111, fM3299getHeightimpl, i112);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j1112 = j6;
                    final int i113 = iM1806getLinearStrokeCapKaPHkGw;
                    final long j1113 = j3;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                            androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j1112, fM3299getHeightimpl, i113);
                            if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j1113, fM3299getHeightimpl, i113);
                            }
                            if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                                androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j1113, fM3299getHeightimpl, i113);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN7, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                linearColor = j3;
                i8 = iM1806getLinearStrokeCapKaPHkGw;
                j7 = j6;
            } else {
                j6 = j5;
            }
            if ((i7 & 384) == 256) {
                z = true;
            } else {
                z = false;
            }
            if ((i7 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean zChanged9 = z | z2 | composerStartRestartGroup.changed(stateAnimateFloat) | composerStartRestartGroup.changed(stateAnimateFloat2);
            if (((i7 & 112) ^ 48) > 32) {
            }
            zChanged = zChanged9 | z6 | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat4);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                final long j1114 = j6;
                final int i114 = iM1806getLinearStrokeCapKaPHkGw;
                final long j1115 = j3;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                        androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j1114, fM3299getHeightimpl, i114);
                        if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j1115, fM3299getHeightimpl, i114);
                        }
                        if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j1115, fM3299getHeightimpl, i114);
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                final long j1116 = j6;
                final int i115 = iM1806getLinearStrokeCapKaPHkGw;
                final long j1117 = j3;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
                        androidx.compose.material3.ProgressIndicatorKt.m1827drawLinearIndicatorTrackAZGd3zU(drawScope, j1116, fM3299getHeightimpl, i115);
                        if (stateAnimateFloat.getValue().floatValue() - stateAnimateFloat2.getValue().floatValue() > 0.0f) {
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat.getValue().floatValue(), stateAnimateFloat2.getValue().floatValue(), j1117, fM3299getHeightimpl, i115);
                        }
                        if (stateAnimateFloat3.getValue().floatValue() - stateAnimateFloat4.getValue().floatValue() > 0.0f) {
                            androidx.compose.material3.ProgressIndicatorKt.m1826drawLinearIndicatorqYKTg0g(drawScope, stateAnimateFloat3.getValue().floatValue(), stateAnimateFloat4.getValue().floatValue(), j1117, fM3299getHeightimpl, i115);
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM677sizeVpY3zN7, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            linearColor = j3;
            i8 = iM1806getLinearStrokeCapKaPHkGw;
            j7 = j6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier4 = companion;
            final long j21 = linearColor;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i116) {
                    androidx.compose.material3.ProgressIndicatorKt.m1812LinearProgressIndicator2cYBFYY(modifier4, j21, j7, i8, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0166  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5 A[PHI: r3 r6 r9 r11
  0x00c5: PHI (r3v23 int) = (r3v17 int), (r3v24 int), (r3v25 int) binds: [B:81:0x00eb, B:70:0x00c1, B:71:0x00c3] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r6v6 androidx.compose.ui.Modifier) = (r6v3 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:81:0x00eb, B:70:0x00c1, B:71:0x00c3] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r9v7 long) = (r9v2 long), (r9v1 long), (r9v1 long) binds: [B:81:0x00eb, B:70:0x00c1, B:71:0x00c3] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r11v6 long) = (r11v2 long), (r11v1 long), (r11v1 long) binds: [B:81:0x00eb, B:70:0x00c1, B:71:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x0100  */
    /* JADX WARN: Code duplicated, block: B:88:0x0115  */
    /* JADX WARN: Code duplicated, block: B:89:0x0117  */
    /* JADX WARN: Code duplicated, block: B:92:0x011e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0126  */
    /* JADX WARN: Code duplicated, block: B:97:0x0158  */
    @kotlin.Deprecated(message = "Use the overload that takes `progress` as a lambda", replaceWith = @kotlin.ReplaceWith(expression = "LinearProgressIndicator(\nprogress = { progress },\nmodifier = modifier,\ncolor = color,\ntrackColor = trackColor,\nstrokeCap = strokeCap,\n)", imports = {}))
    /* JADX INFO: renamed from: LinearProgressIndicator-_5eSR-E, reason: not valid java name */
    public static final void m1814LinearProgressIndicator_5eSRE(final float f, androidx.compose.ui.Modifier modifier, long j, long j2, int i, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.Modifier modifier2;
        long linearColor;
        long linearTrackColor;
        int i5;
        int i6;
        int i7;
        int iM1806getLinearStrokeCapKaPHkGw;
        long j3;
        long j4;
        boolean z;
        java.lang.Object objRememberedValue;
        final int i8;
        final long j5;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i9;
        int i10;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(905419617);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(LinearProgressIndicator)P(2,1,0:c#ui.graphics.Color,4:c#ui.graphics.Color,3:c#ui.graphics.StrokeCap)213@8723L11,214@8786L16,217@8918L12,216@8878L155:ProgressIndicator.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                linearColor = j;
                if ((i3 & 4) == 0 || !composerStartRestartGroup.changed(linearColor)) {
                    i10 = 128;
                } else {
                    i10 = 256;
                }
                i4 |= i10;
            } else {
                linearColor = j;
            }
            if ((i2 & 3072) == 0) {
                linearTrackColor = j2;
                if ((i3 & 8) == 0 || !composerStartRestartGroup.changed(linearTrackColor)) {
                    i9 = 1024;
                } else {
                    i9 = 2048;
                }
                i4 |= i9;
            } else {
                linearTrackColor = j2;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    i6 = i;
                    if (composerStartRestartGroup.changed(i6)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i4 |= i7;
                }
                if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if ((i3 & 8) != 0) {
                            linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                            i4 &= -7169;
                        }
                        if (i5 != 0) {
                            iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                            j3 = linearColor;
                            j4 = linearTrackColor;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(905419617, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:216)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(-1348535908);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (z || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final java.lang.Float invoke() {
                                    return java.lang.Float.valueOf(f);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        m1815LinearProgressIndicator_5eSRE((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, j3, j4, iM1806getLinearStrokeCapKaPHkGw, composerStartRestartGroup, (i4 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        i8 = iM1806getLinearStrokeCapKaPHkGw;
                        j5 = j3;
                        linearTrackColor = j4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                        }
                    }
                    j3 = linearColor;
                    j4 = linearTrackColor;
                    iM1806getLinearStrokeCapKaPHkGw = i6;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(905419617, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:216)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1348535908);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    m1815LinearProgressIndicator_5eSRE((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, j3, j4, iM1806getLinearStrokeCapKaPHkGw, composerStartRestartGroup, (i4 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    i8 = iM1806getLinearStrokeCapKaPHkGw;
                    j5 = j3;
                    linearTrackColor = j4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    j5 = linearColor;
                    i8 = i6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = modifier2;
                    final long j6 = linearTrackColor;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                            androidx.compose.material3.ProgressIndicatorKt.m1814LinearProgressIndicator_5eSRE(f, modifier3, j5, j6, i8, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 24576;
            i6 = i;
            if ((i4 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        j3 = linearColor;
                        j4 = linearTrackColor;
                    } else {
                        j3 = linearColor;
                        j4 = linearTrackColor;
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        j3 = linearColor;
                        j4 = linearTrackColor;
                    } else {
                        j3 = linearColor;
                        j4 = linearTrackColor;
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(905419617, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:216)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1348535908);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1815LinearProgressIndicator_5eSRE((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, j3, j4, iM1806getLinearStrokeCapKaPHkGw, composerStartRestartGroup, (i4 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i8 = iM1806getLinearStrokeCapKaPHkGw;
                j5 = j3;
                linearTrackColor = j4;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        j3 = linearColor;
                        j4 = linearTrackColor;
                    } else {
                        j3 = linearColor;
                        j4 = linearTrackColor;
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        j3 = linearColor;
                        j4 = linearTrackColor;
                    } else {
                        j3 = linearColor;
                        j4 = linearTrackColor;
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(905419617, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:216)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1348535908);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1815LinearProgressIndicator_5eSRE((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, j3, j4, iM1806getLinearStrokeCapKaPHkGw, composerStartRestartGroup, (i4 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i8 = iM1806getLinearStrokeCapKaPHkGw;
                j5 = j3;
                linearTrackColor = j4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier4 = modifier2;
                final long j7 = linearTrackColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                        androidx.compose.material3.ProgressIndicatorKt.m1814LinearProgressIndicator_5eSRE(f, modifier4, j5, j7, i8, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 48;
        modifier2 = modifier;
        if ((i2 & 384) == 0) {
            linearColor = j;
            if ((i3 & 4) == 0) {
                i10 = 128;
            } else {
                i10 = 128;
            }
            i4 |= i10;
        } else {
            linearColor = j;
        }
        if ((i2 & 3072) == 0) {
            linearTrackColor = j2;
            if ((i3 & 8) == 0) {
                i9 = 1024;
            } else {
                i9 = 1024;
            }
            i4 |= i9;
        } else {
            linearTrackColor = j2;
        }
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                i6 = i;
                if (composerStartRestartGroup.changed(i6)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((i4 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        j3 = linearColor;
                        j4 = linearTrackColor;
                    } else {
                        j3 = linearColor;
                        j4 = linearTrackColor;
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        j3 = linearColor;
                        j4 = linearTrackColor;
                    } else {
                        j3 = linearColor;
                        j4 = linearTrackColor;
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(905419617, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:216)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1348535908);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1815LinearProgressIndicator_5eSRE((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, j3, j4, iM1806getLinearStrokeCapKaPHkGw, composerStartRestartGroup, (i4 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i8 = iM1806getLinearStrokeCapKaPHkGw;
                j5 = j3;
                linearTrackColor = j4;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        j3 = linearColor;
                        j4 = linearTrackColor;
                    } else {
                        j3 = linearColor;
                        j4 = linearTrackColor;
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    }
                    if (i5 != 0) {
                        iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                        j3 = linearColor;
                        j4 = linearTrackColor;
                    } else {
                        j3 = linearColor;
                        j4 = linearTrackColor;
                        iM1806getLinearStrokeCapKaPHkGw = i6;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(905419617, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:216)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1348535908);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1815LinearProgressIndicator_5eSRE((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, j3, j4, iM1806getLinearStrokeCapKaPHkGw, composerStartRestartGroup, (i4 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i8 = iM1806getLinearStrokeCapKaPHkGw;
                j5 = j3;
                linearTrackColor = j4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = modifier2;
                final long j8 = linearTrackColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                        androidx.compose.material3.ProgressIndicatorKt.m1814LinearProgressIndicator_5eSRE(f, modifier5, j5, j8, i8, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 24576;
        i6 = i;
        if ((i4 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                }
                if (i5 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    j3 = linearColor;
                    j4 = linearTrackColor;
                } else {
                    j3 = linearColor;
                    j4 = linearTrackColor;
                    iM1806getLinearStrokeCapKaPHkGw = i6;
                }
            } else {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                }
                if (i5 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    j3 = linearColor;
                    j4 = linearTrackColor;
                } else {
                    j3 = linearColor;
                    j4 = linearTrackColor;
                    iM1806getLinearStrokeCapKaPHkGw = i6;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(905419617, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:216)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1348535908);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if ((i4 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            m1815LinearProgressIndicator_5eSRE((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, j3, j4, iM1806getLinearStrokeCapKaPHkGw, composerStartRestartGroup, (i4 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            i8 = iM1806getLinearStrokeCapKaPHkGw;
            j5 = j3;
            linearTrackColor = j4;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                }
                if (i5 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    j3 = linearColor;
                    j4 = linearTrackColor;
                } else {
                    j3 = linearColor;
                    j4 = linearTrackColor;
                    iM1806getLinearStrokeCapKaPHkGw = i6;
                }
            } else {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                }
                if (i5 != 0) {
                    iM1806getLinearStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw();
                    j3 = linearColor;
                    j4 = linearTrackColor;
                } else {
                    j3 = linearColor;
                    j4 = linearTrackColor;
                    iM1806getLinearStrokeCapKaPHkGw = i6;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(905419617, i4, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:216)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1348535908);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if ((i4 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            m1815LinearProgressIndicator_5eSRE((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, j3, j4, iM1806getLinearStrokeCapKaPHkGw, composerStartRestartGroup, (i4 & 112) | (i4 & 896) | (i4 & 7168) | (i4 & 57344), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            i8 = iM1806getLinearStrokeCapKaPHkGw;
            j5 = j3;
            linearTrackColor = j4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier6 = modifier2;
            final long j9 = linearTrackColor;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                    androidx.compose.material3.ProgressIndicatorKt.m1814LinearProgressIndicator_5eSRE(f, modifier6, j5, j9, i8, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4 A[PHI: r3 r4 r8
  0x00d4: PHI (r3v16 int) = (r3v11 int), (r3v18 int) binds: [B:69:0x00c6, B:61:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00d4: PHI (r4v6 androidx.compose.ui.Modifier) = (r4v2 androidx.compose.ui.Modifier), (r4v9 androidx.compose.ui.Modifier) binds: [B:69:0x00c6, B:61:0x00ad] A[DONT_GENERATE, DONT_INLINE]
  0x00d4: PHI (r8v10 long) = (r8v2 long), (r8v1 long) binds: [B:69:0x00c6, B:61:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x010c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0118  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: LinearProgressIndicator-eaDK9VM, reason: not valid java name */
    public static final /* synthetic */ void m1816LinearProgressIndicatoreaDK9VM(final float f, androidx.compose.ui.Modifier modifier, long j, long j2, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        long linearColor;
        long j3;
        androidx.compose.ui.Modifier.Companion companion;
        long linearTrackColor;
        long j4;
        final long j5;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i4;
        int i5;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-372717133);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(LinearProgressIndicator)P(2,1,0:c#ui.graphics.Color,3:c#ui.graphics.Color)230@9286L11,231@9349L16,232@9371L140:ProgressIndicator.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                linearColor = j;
                if ((i2 & 4) == 0 || !composerStartRestartGroup.changed(linearColor)) {
                    i5 = 128;
                } else {
                    i5 = 256;
                }
                i3 |= i5;
            } else {
                linearColor = j;
            }
            if ((i & 3072) == 0) {
                j3 = j2;
                if ((i2 & 8) == 0 || !composerStartRestartGroup.changed(j3)) {
                    i4 = 1024;
                } else {
                    i4 = 2048;
                }
                i3 |= i4;
            } else {
                j3 = j2;
            }
            if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                        j4 = linearColor;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-372717133, i3, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:232)");
                    }
                    m1814LinearProgressIndicator_5eSRE(f, companion, j4, linearTrackColor, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    linearColor = j4;
                    j5 = linearTrackColor;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    companion = modifier2;
                }
                j4 = linearColor;
                linearTrackColor = j3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-372717133, i3, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:232)");
                }
                m1814LinearProgressIndicator_5eSRE(f, companion, j4, linearTrackColor, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                linearColor = j4;
                j5 = linearTrackColor;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                companion = modifier2;
                j5 = j3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier3 = companion;
                final long j6 = linearColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                        androidx.compose.material3.ProgressIndicatorKt.m1816LinearProgressIndicatoreaDK9VM(f, modifier3, j6, j5, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            linearColor = j;
            if ((i2 & 4) == 0) {
                i5 = 128;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        } else {
            linearColor = j;
        }
        if ((i & 3072) == 0) {
            j3 = j2;
            if ((i2 & 8) == 0) {
                i4 = 1024;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        } else {
            j3 = j2;
        }
        if ((i3 & 1171) == 1170) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    j4 = linearColor;
                } else {
                    j4 = linearColor;
                    linearTrackColor = j3;
                }
            } else {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    j4 = linearColor;
                } else {
                    j4 = linearColor;
                    linearTrackColor = j3;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-372717133, i3, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:232)");
            }
            m1814LinearProgressIndicator_5eSRE(f, companion, j4, linearTrackColor, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            linearColor = j4;
            j5 = linearTrackColor;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    j4 = linearColor;
                } else {
                    j4 = linearColor;
                    linearTrackColor = j3;
                }
            } else {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    j4 = linearColor;
                } else {
                    j4 = linearColor;
                    linearTrackColor = j3;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-372717133, i3, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:232)");
            }
            m1814LinearProgressIndicator_5eSRE(f, companion, j4, linearTrackColor, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | 24576 | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            linearColor = j4;
            j5 = linearTrackColor;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier4 = companion;
            final long j7 = linearColor;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i7) {
                    androidx.compose.material3.ProgressIndicatorKt.m1816LinearProgressIndicatoreaDK9VM(f, modifier4, j7, j5, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: LinearProgressIndicator-RIQooxk, reason: not valid java name */
    public static final /* synthetic */ void m1813LinearProgressIndicatorRIQooxk(androidx.compose.ui.Modifier modifier, long j, long j2, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        androidx.compose.ui.Modifier modifier2;
        int i3;
        long linearColor;
        long linearTrackColor;
        androidx.compose.ui.Modifier.Companion companion;
        long j3;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(585576195);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(LinearProgressIndicator)P(1,0:c#ui.graphics.Color,2:c#ui.graphics.Color)244@9718L11,245@9781L16,246@9803L126:ProgressIndicator.kt#uh7d8r");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            linearColor = j;
            i3 |= ((i2 & 2) == 0 && composerStartRestartGroup.changed(linearColor)) ? 32 : 16;
        } else {
            linearColor = j;
        }
        if ((i & 384) == 0) {
            linearTrackColor = j2;
            i3 |= ((i2 & 4) == 0 && composerStartRestartGroup.changed(linearTrackColor)) ? 256 : 128;
        } else {
            linearTrackColor = j2;
        }
        if ((i3 & 147) == 146 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            companion = modifier2;
            j3 = linearColor;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                companion = i4 != 0 ? androidx.compose.ui.Modifier.INSTANCE : modifier2;
                if ((i2 & 2) != 0) {
                    linearColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    linearTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getLinearTrackColor(composerStartRestartGroup, 6);
                    i3 &= -897;
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                companion = modifier2;
            }
            int i5 = i3;
            j3 = linearColor;
            long j4 = linearTrackColor;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(585576195, i5, -1, "androidx.compose.material3.LinearProgressIndicator (ProgressIndicator.kt:246)");
            }
            m1812LinearProgressIndicator2cYBFYY(companion, j3, j4, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1806getLinearStrokeCapKaPHkGw(), composerStartRestartGroup, (i5 & 14) | 3072 | (i5 & 112) | (i5 & 896), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            linearTrackColor = j4;
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier3 = companion;
            final long j5 = j3;
            final long j6 = linearTrackColor;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$LinearProgressIndicator$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i6) {
                    androidx.compose.material3.ProgressIndicatorKt.m1813LinearProgressIndicatorRIQooxk(modifier3, j5, j6, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawLinearIndicator-qYKTg0g, reason: not valid java name */
    public static final void m1826drawLinearIndicatorqYKTg0g(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, float f, float f2, long j, float f3, int i) {
        float fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc());
        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
        float f4 = 2;
        float f5 = fM3299getHeightimpl / f4;
        boolean z = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Ltr;
        float f6 = (z ? f : 1.0f - f2) * fM3302getWidthimpl;
        float f7 = (z ? f2 : 1.0f - f) * fM3302getWidthimpl;
        if (androidx.compose.ui.graphics.StrokeCap.m3822equalsimpl0(i, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3826getButtKaPHkGw()) || fM3299getHeightimpl > fM3302getWidthimpl) {
            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, j, androidx.compose.ui.geometry.OffsetKt.Offset(f6, f5), androidx.compose.ui.geometry.OffsetKt.Offset(f7, f5), f3, 0, null, 0.0f, null, 0, 496, null);
            return;
        }
        float f8 = f3 / f4;
        kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> closedFloatingPointRangeRangeTo = kotlin.ranges.RangesKt.rangeTo(f8, fM3302getWidthimpl - f8);
        float fFloatValue = ((java.lang.Number) kotlin.ranges.RangesKt.coerceIn(java.lang.Float.valueOf(f6), closedFloatingPointRangeRangeTo)).floatValue();
        float fFloatValue2 = ((java.lang.Number) kotlin.ranges.RangesKt.coerceIn(java.lang.Float.valueOf(f7), closedFloatingPointRangeRangeTo)).floatValue();
        if (java.lang.Math.abs(f2 - f) > 0.0f) {
            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, j, androidx.compose.ui.geometry.OffsetKt.Offset(fFloatValue, f5), androidx.compose.ui.geometry.OffsetKt.Offset(fFloatValue2, f5), f3, i, null, 0.0f, null, 0, 480, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawLinearIndicatorTrack-AZGd3zU, reason: not valid java name */
    public static final void m1827drawLinearIndicatorTrackAZGd3zU(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, long j, float f, int i) {
        m1826drawLinearIndicatorqYKTg0g(drawScope, 0.0f, 1.0f, j, f, i);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0140  */
    /* JADX WARN: Code duplicated, block: B:104:0x0147  */
    /* JADX WARN: Code duplicated, block: B:106:0x014f  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:114:0x01db  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:124:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:130:0x020a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0212  */
    /* JADX WARN: Code duplicated, block: B:135:0x0236  */
    /* JADX WARN: Code duplicated, block: B:138:0x0241  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:92:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0115  */
    /* JADX WARN: Code duplicated, block: B:97:0x0125  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: CircularProgressIndicator-DUhRLBM, reason: not valid java name */
    public static final void m1808CircularProgressIndicatorDUhRLBM(final kotlin.jvm.functions.Function0<java.lang.Float> function0, androidx.compose.ui.Modifier modifier, long j, float f, long j2, int i, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.Modifier modifier2;
        long circularColor;
        int i5;
        float fM1805getCircularStrokeWidthD9Ej5fM;
        int i6;
        long circularTrackColor;
        int i7;
        final int iM1803getCircularDeterminateStrokeCapKaPHkGw;
        int i8;
        boolean z;
        java.lang.Object objRememberedValue;
        final kotlin.jvm.functions.Function0 function1;
        final androidx.compose.ui.graphics.drawscope.Stroke stroke;
        boolean zChanged;
        java.lang.Object objRememberedValue2;
        boolean zChanged2;
        java.lang.Object objRememberedValue3;
        final long j3;
        final float f2;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i9;
        int i10;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-761680467);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircularProgressIndicator)P(2,1,0:c#ui.graphics.Color,4:c#ui.unit.Dp,5:c#ui.graphics.Color,3:c#ui.graphics.StrokeCap)348@14143L13,350@14277L18,353@14410L31,*354@14477L7,359@14631L102,363@14785L243,357@14558L470:ProgressIndicator.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                circularColor = j;
                if ((i3 & 4) == 0 || !composerStartRestartGroup.changed(circularColor)) {
                    i10 = 128;
                } else {
                    i10 = 256;
                }
                i4 |= i10;
            } else {
                circularColor = j;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = f;
                    if (composerStartRestartGroup.changed(fM1805getCircularStrokeWidthD9Ej5fM)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & 24576) == 0) {
                    circularTrackColor = j2;
                    if ((i3 & 16) == 0 || !composerStartRestartGroup.changed(circularTrackColor)) {
                        i9 = 8192;
                    } else {
                        i9 = 16384;
                    }
                    i4 |= i9;
                } else {
                    circularTrackColor = j2;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = i;
                } else {
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = i;
                    if ((i2 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(iM1803getCircularDeterminateStrokeCapKaPHkGw)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                }
                if ((i4 & 74899) == 74898 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-761680467, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:352)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(821866314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume = composerStartRestartGroup.consume(localDensity);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume).mo377toPx0680j_4(fM1805getCircularStrokeWidthD9Ej5fM), 0.0f, iM1803getCircularDeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                    composerStartRestartGroup.startReplaceableGroup(821866535);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(function1);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifier2, true, (kotlin.jvm.functions.Function1) objRememberedValue2), CircularIndicatorDiameter);
                    composerStartRestartGroup.startReplaceableGroup(821866689);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(function1) | ((((57344 & i4) ^ 24576) <= 16384 && composerStartRestartGroup.changed(circularTrackColor)) || (i4 & 24576) == 16384) | composerStartRestartGroup.changedInstance(stroke) | ((((i4 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(circularColor)) || (i4 & 384) == 256);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        final long j4 = circularTrackColor;
                        final long j5 = circularColor;
                        objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float fFloatValue = 360.0f * function1.invoke().floatValue();
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j4, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j5, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue3, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                j3 = circularColor;
                f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = modifier2;
                    final long j6 = circularTrackColor;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                            androidx.compose.material3.ProgressIndicatorKt.m1808CircularProgressIndicatorDUhRLBM(function0, modifier3, j3, f2, j6, iM1803getCircularDeterminateStrokeCapKaPHkGw, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 3072;
            fM1805getCircularStrokeWidthD9Ej5fM = f;
            if ((i2 & 24576) == 0) {
                circularTrackColor = j2;
                if ((i3 & 16) == 0) {
                    i9 = 8192;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            } else {
                circularTrackColor = j2;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                iM1803getCircularDeterminateStrokeCapKaPHkGw = i;
            } else {
                iM1803getCircularDeterminateStrokeCapKaPHkGw = i;
                if ((i2 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(iM1803getCircularDeterminateStrokeCapKaPHkGw)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
            }
            if ((i4 & 74899) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-761680467, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:352)");
                }
                composerStartRestartGroup.startReplaceableGroup(821866314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume2).mo377toPx0680j_4(fM1805getCircularStrokeWidthD9Ej5fM), 0.0f, iM1803getCircularDeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                composerStartRestartGroup.startReplaceableGroup(821866535);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierM675size3ABfNKs2 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifier2, true, (kotlin.jvm.functions.Function1) objRememberedValue2), CircularIndicatorDiameter);
                composerStartRestartGroup.startReplaceableGroup(821866689);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(function1) | ((((57344 & i4) ^ 24576) <= 16384 && composerStartRestartGroup.changed(circularTrackColor)) || (i4 & 24576) == 16384) | composerStartRestartGroup.changedInstance(stroke) | ((((i4 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(circularColor)) || (i4 & 384) == 256);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    final long j7 = circularTrackColor;
                    final long j8 = circularColor;
                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fFloatValue = 360.0f * function1.invoke().floatValue();
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j7, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j8, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    final long j9 = circularTrackColor;
                    final long j10 = circularColor;
                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fFloatValue = 360.0f * function1.invoke().floatValue();
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j9, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j10, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs2, (kotlin.jvm.functions.Function1) objRememberedValue3, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-761680467, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:352)");
                }
                composerStartRestartGroup.startReplaceableGroup(821866314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume3).mo377toPx0680j_4(fM1805getCircularStrokeWidthD9Ej5fM), 0.0f, iM1803getCircularDeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                composerStartRestartGroup.startReplaceableGroup(821866535);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierM675size3ABfNKs3 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifier2, true, (kotlin.jvm.functions.Function1) objRememberedValue2), CircularIndicatorDiameter);
                composerStartRestartGroup.startReplaceableGroup(821866689);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(function1) | ((((57344 & i4) ^ 24576) <= 16384 && composerStartRestartGroup.changed(circularTrackColor)) || (i4 & 24576) == 16384) | composerStartRestartGroup.changedInstance(stroke) | ((((i4 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(circularColor)) || (i4 & 384) == 256);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    final long j11 = circularTrackColor;
                    final long j12 = circularColor;
                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fFloatValue = 360.0f * function1.invoke().floatValue();
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j11, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j12, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    final long j13 = circularTrackColor;
                    final long j14 = circularColor;
                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fFloatValue = 360.0f * function1.invoke().floatValue();
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j13, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j14, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs3, (kotlin.jvm.functions.Function1) objRememberedValue3, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            j3 = circularColor;
            f2 = fM1805getCircularStrokeWidthD9Ej5fM;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier4 = modifier2;
                final long j15 = circularTrackColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                        androidx.compose.material3.ProgressIndicatorKt.m1808CircularProgressIndicatorDUhRLBM(function0, modifier4, j3, f2, j15, iM1803getCircularDeterminateStrokeCapKaPHkGw, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 48;
        modifier2 = modifier;
        if ((i2 & 384) == 0) {
            circularColor = j;
            if ((i3 & 4) == 0) {
                i10 = 128;
            } else {
                i10 = 128;
            }
            i4 |= i10;
        } else {
            circularColor = j;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                fM1805getCircularStrokeWidthD9Ej5fM = f;
                if (composerStartRestartGroup.changed(fM1805getCircularStrokeWidthD9Ej5fM)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                circularTrackColor = j2;
                if ((i3 & 16) == 0) {
                    i9 = 8192;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            } else {
                circularTrackColor = j2;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                iM1803getCircularDeterminateStrokeCapKaPHkGw = i;
            } else {
                iM1803getCircularDeterminateStrokeCapKaPHkGw = i;
                if ((i2 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(iM1803getCircularDeterminateStrokeCapKaPHkGw)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
            }
            if ((i4 & 74899) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-761680467, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:352)");
                }
                composerStartRestartGroup.startReplaceableGroup(821866314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume4).mo377toPx0680j_4(fM1805getCircularStrokeWidthD9Ej5fM), 0.0f, iM1803getCircularDeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                composerStartRestartGroup.startReplaceableGroup(821866535);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierM675size3ABfNKs4 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifier2, true, (kotlin.jvm.functions.Function1) objRememberedValue2), CircularIndicatorDiameter);
                composerStartRestartGroup.startReplaceableGroup(821866689);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(function1) | ((((57344 & i4) ^ 24576) <= 16384 && composerStartRestartGroup.changed(circularTrackColor)) || (i4 & 24576) == 16384) | composerStartRestartGroup.changedInstance(stroke) | ((((i4 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(circularColor)) || (i4 & 384) == 256);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    final long j16 = circularTrackColor;
                    final long j17 = circularColor;
                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fFloatValue = 360.0f * function1.invoke().floatValue();
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j16, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j17, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    final long j18 = circularTrackColor;
                    final long j19 = circularColor;
                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fFloatValue = 360.0f * function1.invoke().floatValue();
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j18, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j19, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs4, (kotlin.jvm.functions.Function1) objRememberedValue3, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-761680467, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:352)");
                }
                composerStartRestartGroup.startReplaceableGroup(821866314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume5 = composerStartRestartGroup.consume(localDensity5);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume5).mo377toPx0680j_4(fM1805getCircularStrokeWidthD9Ej5fM), 0.0f, iM1803getCircularDeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                composerStartRestartGroup.startReplaceableGroup(821866535);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(function1);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            invoke2(semanticsPropertyReceiver);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierM675size3ABfNKs5 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifier2, true, (kotlin.jvm.functions.Function1) objRememberedValue2), CircularIndicatorDiameter);
                composerStartRestartGroup.startReplaceableGroup(821866689);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(function1) | ((((57344 & i4) ^ 24576) <= 16384 && composerStartRestartGroup.changed(circularTrackColor)) || (i4 & 24576) == 16384) | composerStartRestartGroup.changedInstance(stroke) | ((((i4 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(circularColor)) || (i4 & 384) == 256);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    final long j110 = circularTrackColor;
                    final long j111 = circularColor;
                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fFloatValue = 360.0f * function1.invoke().floatValue();
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j110, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j111, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    final long j112 = circularTrackColor;
                    final long j113 = circularColor;
                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float fFloatValue = 360.0f * function1.invoke().floatValue();
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j112, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j113, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs5, (kotlin.jvm.functions.Function1) objRememberedValue3, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            j3 = circularColor;
            f2 = fM1805getCircularStrokeWidthD9Ej5fM;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = modifier2;
                final long j114 = circularTrackColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                        androidx.compose.material3.ProgressIndicatorKt.m1808CircularProgressIndicatorDUhRLBM(function0, modifier5, j3, f2, j114, iM1803getCircularDeterminateStrokeCapKaPHkGw, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 3072;
        fM1805getCircularStrokeWidthD9Ej5fM = f;
        if ((i2 & 24576) == 0) {
            circularTrackColor = j2;
            if ((i3 & 16) == 0) {
                i9 = 8192;
            } else {
                i9 = 8192;
            }
            i4 |= i9;
        } else {
            circularTrackColor = j2;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            iM1803getCircularDeterminateStrokeCapKaPHkGw = i;
        } else {
            iM1803getCircularDeterminateStrokeCapKaPHkGw = i;
            if ((i2 & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(iM1803getCircularDeterminateStrokeCapKaPHkGw)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
        }
        if ((i4 & 74899) == 74898) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i5 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 16) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                }
            } else {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i5 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 16) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-761680467, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:352)");
            }
            composerStartRestartGroup.startReplaceableGroup(821866314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if ((i4 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume6 = composerStartRestartGroup.consume(localDensity6);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume6).mo377toPx0680j_4(fM1805getCircularStrokeWidthD9Ej5fM), 0.0f, iM1803getCircularDeterminateStrokeCapKaPHkGw, 0, null, 26, null);
            composerStartRestartGroup.startReplaceableGroup(821866535);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(function1);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierM675size3ABfNKs6 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifier2, true, (kotlin.jvm.functions.Function1) objRememberedValue2), CircularIndicatorDiameter);
            composerStartRestartGroup.startReplaceableGroup(821866689);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(function1) | ((((57344 & i4) ^ 24576) <= 16384 && composerStartRestartGroup.changed(circularTrackColor)) || (i4 & 24576) == 16384) | composerStartRestartGroup.changedInstance(stroke) | ((((i4 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(circularColor)) || (i4 & 384) == 256);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                final long j115 = circularTrackColor;
                final long j116 = circularColor;
                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fFloatValue = 360.0f * function1.invoke().floatValue();
                        androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j115, stroke);
                        androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j116, stroke);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                final long j117 = circularTrackColor;
                final long j118 = circularColor;
                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fFloatValue = 360.0f * function1.invoke().floatValue();
                        androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j117, stroke);
                        androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j118, stroke);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs6, (kotlin.jvm.functions.Function1) objRememberedValue3, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i5 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 16) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                }
            } else {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i5 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 16) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-761680467, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:352)");
            }
            composerStartRestartGroup.startReplaceableGroup(821866314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if ((i4 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$coercedProgress$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(kotlin.ranges.RangesKt.coerceIn(function0.invoke().floatValue(), 0.0f, 1.0f));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            function1 = (kotlin.jvm.functions.Function0) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume7 = composerStartRestartGroup.consume(localDensity7);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume7).mo377toPx0680j_4(fM1805getCircularStrokeWidthD9Ej5fM), 0.0f, iM1803getCircularDeterminateStrokeCapKaPHkGw, 0, null, 26, null);
            composerStartRestartGroup.startReplaceableGroup(821866535);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(function1);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        invoke2(semanticsPropertyReceiver);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function1.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0, 4, null));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierM675size3ABfNKs7 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(modifier2, true, (kotlin.jvm.functions.Function1) objRememberedValue2), CircularIndicatorDiameter);
            composerStartRestartGroup.startReplaceableGroup(821866689);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(function1) | ((((57344 & i4) ^ 24576) <= 16384 && composerStartRestartGroup.changed(circularTrackColor)) || (i4 & 24576) == 16384) | composerStartRestartGroup.changedInstance(stroke) | ((((i4 & 896) ^ 384) <= 256 && composerStartRestartGroup.changed(circularColor)) || (i4 & 384) == 256);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                final long j119 = circularTrackColor;
                final long j1110 = circularColor;
                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fFloatValue = 360.0f * function1.invoke().floatValue();
                        androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j119, stroke);
                        androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j1110, stroke);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                final long j1111 = circularTrackColor;
                final long j1112 = circularColor;
                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float fFloatValue = 360.0f * function1.invoke().floatValue();
                        androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1111, stroke);
                        androidx.compose.material3.ProgressIndicatorKt.m1824drawDeterminateCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j1112, stroke);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs7, (kotlin.jvm.functions.Function1) objRememberedValue3, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        j3 = circularColor;
        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier6 = modifier2;
            final long j1113 = circularTrackColor;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                    androidx.compose.material3.ProgressIndicatorKt.m1808CircularProgressIndicatorDUhRLBM(function0, modifier6, j3, f2, j1113, iM1803getCircularDeterminateStrokeCapKaPHkGw, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b3 A[PHI: r14 r35
  0x02b3: PHI (r14v11 long) = (r14v9 long), (r14v12 long) binds: [B:101:0x02b1, B:98:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x02b3: PHI (r35v9 androidx.compose.ui.Modifier) = (r35v7 androidx.compose.ui.Modifier), (r35v10 androidx.compose.ui.Modifier) binds: [B:101:0x02b1, B:98:0x02a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:103:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:112:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:118:0x0303  */
    /* JADX WARN: Code duplicated, block: B:120:0x030b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0337  */
    /* JADX WARN: Code duplicated, block: B:127:0x0346  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x0102  */
    /* JADX WARN: Code duplicated, block: B:88:0x0105  */
    /* JADX WARN: Code duplicated, block: B:89:0x0110  */
    /* JADX WARN: Code duplicated, block: B:92:0x0121  */
    /* JADX WARN: Code duplicated, block: B:95:0x029d  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a9  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: CircularProgressIndicator-LxG7B9w, reason: not valid java name */
    public static final void m1809CircularProgressIndicatorLxG7B9w(androidx.compose.ui.Modifier modifier, long j, float f, long j2, int i, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        androidx.compose.ui.Modifier modifier2;
        int i4;
        long circularColor;
        float fM1805getCircularStrokeWidthD9Ej5fM;
        long j3;
        int i5;
        int i6;
        int i7;
        androidx.compose.ui.Modifier.Companion companion;
        long circularTrackColor;
        int i8;
        long j4;
        float f2;
        int iM1804getCircularIndeterminateStrokeCapKaPHkGw;
        long j5;
        final androidx.compose.ui.graphics.drawscope.Stroke stroke;
        int i9;
        long j6;
        final androidx.compose.runtime.State stateAnimateValue;
        final androidx.compose.runtime.State<java.lang.Float> stateAnimateFloat;
        final androidx.compose.runtime.State<java.lang.Float> stateAnimateFloat2;
        final androidx.compose.runtime.State<java.lang.Float> stateAnimateFloat3;
        long j7;
        androidx.compose.ui.Modifier modifier3;
        boolean z;
        boolean z2;
        boolean z3;
        java.lang.Object objRememberedValue;
        final int i10;
        final long j8;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-115871647);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircularProgressIndicator)P(1,0:c#ui.graphics.Color,3:c#ui.unit.Dp,4:c#ui.graphics.Color,2:c#ui.graphics.StrokeCap)391@16088L13,393@16222L18,*396@16366L7,400@16465L28,402@16622L278,414@17014L230,425@17361L346,436@17740L355,451@18209L628,447@18100L737:ProgressIndicator.kt#uh7d8r");
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            circularColor = j;
            i4 |= ((i3 & 2) == 0 && composerStartRestartGroup.changed(circularColor)) ? 32 : 16;
        } else {
            circularColor = j;
        }
        int i12 = i3 & 4;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                fM1805getCircularStrokeWidthD9Ej5fM = f;
                i4 |= composerStartRestartGroup.changed(fM1805getCircularStrokeWidthD9Ej5fM) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    j3 = j2;
                    int i13 = composerStartRestartGroup.changed(j3) ? 2048 : 1024;
                    i4 |= i13;
                } else {
                    j3 = j2;
                }
                i4 |= i13;
            } else {
                j3 = j2;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    i6 = i;
                    if (composerStartRestartGroup.changed(i6)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i4 |= i7;
                }
                if ((i4 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                        }
                        companion = modifier2;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                        j5 = j3;
                        i8 = i4;
                    } else {
                        if (i11 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i3 & 2) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -113;
                        }
                        if (i12 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 8) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -7169;
                        } else {
                            circularTrackColor = j3;
                        }
                        if (i5 != 0) {
                            i8 = i4;
                            j5 = circularTrackColor;
                            f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                            iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                        } else {
                            i8 = i4;
                            j4 = circularColor;
                            long j9 = circularTrackColor;
                            f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                            iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                            j5 = j9;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-115871647, i8, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:395)");
                        }
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume = composerStartRestartGroup.consume(localDensity);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume).mo377toPx0680j_4(f2), 0.0f, iM1804getCircularIndeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                        androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                        boolean z4 = true;
                        i9 = i8;
                        j6 = j5;
                        stateAnimateValue = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(infiniteTransitionRememberInfiniteTransition, 0, 5, androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.IntCompanionObject.INSTANCE), androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(6660, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 12), 16);
                        stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition, 0.0f, BaseRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(RotationDuration, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                        stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                                invoke2(keyframesSpecConfig);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                                keyframesSpecConfig.setDurationMillis(1332);
                                keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                                keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), 666);
                            }
                        }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                        stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                                invoke2(keyframesSpecConfig);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                                keyframesSpecConfig.setDurationMillis(1332);
                                keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 666), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                                keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                            }
                        }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                        androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion), CircularIndicatorDiameter);
                        composerStartRestartGroup.startReplaceableGroup(821870113);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                        if (((i9 & 7168) ^ 3072) > 2048) {
                            j7 = j6;
                            if (!composerStartRestartGroup.changed(j7)) {
                                modifier3 = companion;
                            }
                            z = true;
                            boolean zChangedInstance = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                            int i14 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                            if ((i9 & 896) == 256) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            boolean z5 = zChangedInstance | z2;
                            if ((((i9 & 112) ^ 48) > 32 || !composerStartRestartGroup.changed(j4)) && (i9 & 48) != 32) {
                            }
                            z3 = z5 | z4;
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z3 || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                final long j10 = j7;
                                final float f3 = f2;
                                final long j11 = j4;
                                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                        invoke2(drawScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                        androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j10, stroke);
                                        androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f3, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j11, stroke);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            i10 = i14;
                            j8 = j4;
                            j3 = j7;
                            modifier2 = modifier3;
                        } else {
                            j7 = j6;
                        }
                        modifier3 = companion;
                        if ((i9 & 3072) == 2048) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean zChangedInstance2 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                        int i15 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                        if ((i9 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z6 = zChangedInstance2 | z2;
                        z4 = ((i9 & 112) ^ 48) > 32 ? false : false;
                        z3 = z6 | z4;
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z3) {
                            final long j12 = j7;
                            final float f4 = f2;
                            final long j13 = j4;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    invoke2(drawScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j12, stroke);
                                    androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f4, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j13, stroke);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j14 = j7;
                            final float f5 = f2;
                            final long j15 = j4;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    invoke2(drawScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j14, stroke);
                                    androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f5, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j15, stroke);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        i10 = i15;
                        j8 = j4;
                        j3 = j7;
                        modifier2 = modifier3;
                    }
                    j4 = circularColor;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-115871647, i8, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:395)");
                    }
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume2).mo377toPx0680j_4(f2), 0.0f, iM1804getCircularIndeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                    androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition2 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                    boolean z7 = true;
                    i9 = i8;
                    j6 = j5;
                    stateAnimateValue = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(infiniteTransitionRememberInfiniteTransition2, 0, 5, androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.IntCompanionObject.INSTANCE), androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(6660, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 12), 16);
                    stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, 0.0f, BaseRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(RotationDuration, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                    stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            invoke2(keyframesSpecConfig);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            keyframesSpecConfig.setDurationMillis(1332);
                            keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                            keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), 666);
                        }
                    }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                    stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition2, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            invoke2(keyframesSpecConfig);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                            keyframesSpecConfig.setDurationMillis(1332);
                            keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 666), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                            keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                        }
                    }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                    androidx.compose.ui.Modifier modifierM675size3ABfNKs2 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion), CircularIndicatorDiameter);
                    composerStartRestartGroup.startReplaceableGroup(821870113);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if (((i9 & 7168) ^ 3072) > 2048) {
                        j7 = j6;
                        if (!composerStartRestartGroup.changed(j7)) {
                            modifier3 = companion;
                        }
                        z = true;
                        boolean zChangedInstance3 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                        int i16 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                        if ((i9 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z8 = zChangedInstance3 | z2;
                        if (((i9 & 112) ^ 48) > 32) {
                        }
                        z3 = z8 | z7;
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z3) {
                            final long j16 = j7;
                            final float f6 = f2;
                            final long j17 = j4;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    invoke2(drawScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j16, stroke);
                                    androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f6, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j17, stroke);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j18 = j7;
                            final float f7 = f2;
                            final long j19 = j4;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    invoke2(drawScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j18, stroke);
                                    androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f7, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j19, stroke);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs2, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        i10 = i16;
                        j8 = j4;
                        j3 = j7;
                        modifier2 = modifier3;
                    } else {
                        j7 = j6;
                    }
                    modifier3 = companion;
                    if ((i9 & 3072) == 2048) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zChangedInstance4 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                    int i17 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                    if ((i9 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z9 = zChangedInstance4 | z2;
                    if (((i9 & 112) ^ 48) > 32) {
                    }
                    z3 = z9 | z7;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        final long j110 = j7;
                        final float f8 = f2;
                        final long j111 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j110, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f8, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j111, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j112 = j7;
                        final float f9 = f2;
                        final long j113 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j112, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f9, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j113, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs2, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    i10 = i17;
                    j8 = j4;
                    j3 = j7;
                    modifier2 = modifier3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    j8 = circularColor;
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                    i10 = i6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier4 = modifier2;
                    final float f10 = f2;
                    final long j20 = j3;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                            androidx.compose.material3.ProgressIndicatorKt.m1809CircularProgressIndicatorLxG7B9w(modifier4, j8, f10, j20, i10, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 24576;
            i6 = i;
            if ((i4 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -113;
                    }
                    if (i12 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 8) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        circularTrackColor = j3;
                    }
                    if (i5 != 0) {
                        i8 = i4;
                        j5 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                        j4 = circularColor;
                    } else {
                        i8 = i4;
                        j4 = circularColor;
                        long j21 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                        j5 = j21;
                    }
                } else {
                    if (i11 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -113;
                    }
                    if (i12 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 8) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        circularTrackColor = j3;
                    }
                    if (i5 != 0) {
                        i8 = i4;
                        j5 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                        j4 = circularColor;
                    } else {
                        i8 = i4;
                        j4 = circularColor;
                        long j22 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                        j5 = j22;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-115871647, i8, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:395)");
                }
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume3).mo377toPx0680j_4(f2), 0.0f, iM1804getCircularIndeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition3 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                boolean z10 = true;
                i9 = i8;
                j6 = j5;
                stateAnimateValue = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(infiniteTransitionRememberInfiniteTransition3, 0, 5, androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.IntCompanionObject.INSTANCE), androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(6660, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 12), 16);
                stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition3, 0.0f, BaseRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(RotationDuration, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition3, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1332);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), 666);
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition3, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1332);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 666), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                androidx.compose.ui.Modifier modifierM675size3ABfNKs3 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion), CircularIndicatorDiameter);
                composerStartRestartGroup.startReplaceableGroup(821870113);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if (((i9 & 7168) ^ 3072) > 2048) {
                    j7 = j6;
                    if (!composerStartRestartGroup.changed(j7)) {
                        modifier3 = companion;
                    }
                    z = true;
                    boolean zChangedInstance5 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                    int i18 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                    if ((i9 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z11 = zChangedInstance5 | z2;
                    if (((i9 & 112) ^ 48) > 32) {
                    }
                    z3 = z11 | z10;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        final long j114 = j7;
                        final float f11 = f2;
                        final long j115 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j114, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f11, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j115, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j116 = j7;
                        final float f12 = f2;
                        final long j117 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j116, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f12, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j117, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs3, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    i10 = i18;
                    j8 = j4;
                    j3 = j7;
                    modifier2 = modifier3;
                } else {
                    j7 = j6;
                }
                modifier3 = companion;
                if ((i9 & 3072) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zChangedInstance6 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                int i19 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                if ((i9 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z12 = zChangedInstance6 | z2;
                if (((i9 & 112) ^ 48) > 32) {
                }
                z3 = z12 | z10;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    final long j118 = j7;
                    final float f13 = f2;
                    final long j119 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j118, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f13, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j119, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j1110 = j7;
                    final float f14 = f2;
                    final long j1111 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1110, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f14, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1111, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs3, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i10 = i19;
                j8 = j4;
                j3 = j7;
                modifier2 = modifier3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -113;
                    }
                    if (i12 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 8) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        circularTrackColor = j3;
                    }
                    if (i5 != 0) {
                        i8 = i4;
                        j5 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                        j4 = circularColor;
                    } else {
                        i8 = i4;
                        j4 = circularColor;
                        long j23 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                        j5 = j23;
                    }
                } else {
                    if (i11 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -113;
                    }
                    if (i12 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 8) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        circularTrackColor = j3;
                    }
                    if (i5 != 0) {
                        i8 = i4;
                        j5 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                        j4 = circularColor;
                    } else {
                        i8 = i4;
                        j4 = circularColor;
                        long j24 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                        j5 = j24;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-115871647, i8, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:395)");
                }
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume4).mo377toPx0680j_4(f2), 0.0f, iM1804getCircularIndeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition4 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                boolean z13 = true;
                i9 = i8;
                j6 = j5;
                stateAnimateValue = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(infiniteTransitionRememberInfiniteTransition4, 0, 5, androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.IntCompanionObject.INSTANCE), androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(6660, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 12), 16);
                stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition4, 0.0f, BaseRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(RotationDuration, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition4, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1332);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), 666);
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition4, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1332);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 666), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                androidx.compose.ui.Modifier modifierM675size3ABfNKs4 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion), CircularIndicatorDiameter);
                composerStartRestartGroup.startReplaceableGroup(821870113);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if (((i9 & 7168) ^ 3072) > 2048) {
                    j7 = j6;
                    if (!composerStartRestartGroup.changed(j7)) {
                        modifier3 = companion;
                    }
                    z = true;
                    boolean zChangedInstance7 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                    int i110 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                    if ((i9 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z14 = zChangedInstance7 | z2;
                    if (((i9 & 112) ^ 48) > 32) {
                    }
                    z3 = z14 | z13;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        final long j1112 = j7;
                        final float f15 = f2;
                        final long j1113 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1112, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f15, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1113, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j1114 = j7;
                        final float f16 = f2;
                        final long j1115 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1114, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f16, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1115, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs4, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    i10 = i110;
                    j8 = j4;
                    j3 = j7;
                    modifier2 = modifier3;
                } else {
                    j7 = j6;
                }
                modifier3 = companion;
                if ((i9 & 3072) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zChangedInstance8 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                int i111 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                if ((i9 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z15 = zChangedInstance8 | z2;
                if (((i9 & 112) ^ 48) > 32) {
                }
                z3 = z15 | z13;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    final long j1116 = j7;
                    final float f17 = f2;
                    final long j1117 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1116, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f17, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1117, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j1118 = j7;
                    final float f18 = f2;
                    final long j1119 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1118, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f18, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1119, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs4, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i10 = i111;
                j8 = j4;
                j3 = j7;
                modifier2 = modifier3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = modifier2;
                final float f19 = f2;
                final long j25 = j3;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i112) {
                        androidx.compose.material3.ProgressIndicatorKt.m1809CircularProgressIndicatorLxG7B9w(modifier5, j8, f19, j25, i10, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 384;
        fM1805getCircularStrokeWidthD9Ej5fM = f;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                j3 = j2;
                if (composerStartRestartGroup.changed(j3)) {
                }
                i4 |= i13;
            } else {
                j3 = j2;
            }
            i4 |= i13;
        } else {
            j3 = j2;
        }
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                i6 = i;
                if (composerStartRestartGroup.changed(i6)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((i4 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -113;
                    }
                    if (i12 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 8) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        circularTrackColor = j3;
                    }
                    if (i5 != 0) {
                        i8 = i4;
                        j5 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                        j4 = circularColor;
                    } else {
                        i8 = i4;
                        j4 = circularColor;
                        long j26 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                        j5 = j26;
                    }
                } else {
                    if (i11 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -113;
                    }
                    if (i12 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 8) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        circularTrackColor = j3;
                    }
                    if (i5 != 0) {
                        i8 = i4;
                        j5 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                        j4 = circularColor;
                    } else {
                        i8 = i4;
                        j4 = circularColor;
                        long j27 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                        j5 = j27;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-115871647, i8, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:395)");
                }
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume5 = composerStartRestartGroup.consume(localDensity5);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume5).mo377toPx0680j_4(f2), 0.0f, iM1804getCircularIndeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition5 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                boolean z16 = true;
                i9 = i8;
                j6 = j5;
                stateAnimateValue = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(infiniteTransitionRememberInfiniteTransition5, 0, 5, androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.IntCompanionObject.INSTANCE), androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(6660, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 12), 16);
                stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition5, 0.0f, BaseRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(RotationDuration, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition5, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1332);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), 666);
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition5, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1332);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 666), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                androidx.compose.ui.Modifier modifierM675size3ABfNKs5 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion), CircularIndicatorDiameter);
                composerStartRestartGroup.startReplaceableGroup(821870113);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if (((i9 & 7168) ^ 3072) > 2048) {
                    j7 = j6;
                    if (!composerStartRestartGroup.changed(j7)) {
                        modifier3 = companion;
                    }
                    z = true;
                    boolean zChangedInstance9 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                    int i112 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                    if ((i9 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z17 = zChangedInstance9 | z2;
                    if (((i9 & 112) ^ 48) > 32) {
                    }
                    z3 = z17 | z16;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        final long j11110 = j7;
                        final float f110 = f2;
                        final long j11111 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j11110, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f110, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j11111, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j11112 = j7;
                        final float f111 = f2;
                        final long j11113 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j11112, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f111, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j11113, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs5, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    i10 = i112;
                    j8 = j4;
                    j3 = j7;
                    modifier2 = modifier3;
                } else {
                    j7 = j6;
                }
                modifier3 = companion;
                if ((i9 & 3072) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zChangedInstance10 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                int i113 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                if ((i9 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z18 = zChangedInstance10 | z2;
                if (((i9 & 112) ^ 48) > 32) {
                }
                z3 = z18 | z16;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    final long j11114 = j7;
                    final float f112 = f2;
                    final long j11115 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j11114, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f112, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j11115, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j11116 = j7;
                    final float f113 = f2;
                    final long j11117 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j11116, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f113, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j11117, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs5, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i10 = i113;
                j8 = j4;
                j3 = j7;
                modifier2 = modifier3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) == 0) {
                    if (i11 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -113;
                    }
                    if (i12 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 8) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        circularTrackColor = j3;
                    }
                    if (i5 != 0) {
                        i8 = i4;
                        j5 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                        j4 = circularColor;
                    } else {
                        i8 = i4;
                        j4 = circularColor;
                        long j28 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                        j5 = j28;
                    }
                } else {
                    if (i11 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i3 & 2) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -113;
                    }
                    if (i12 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 8) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -7169;
                    } else {
                        circularTrackColor = j3;
                    }
                    if (i5 != 0) {
                        i8 = i4;
                        j5 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                        j4 = circularColor;
                    } else {
                        i8 = i4;
                        j4 = circularColor;
                        long j29 = circularTrackColor;
                        f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                        iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                        j5 = j29;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-115871647, i8, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:395)");
                }
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume6 = composerStartRestartGroup.consume(localDensity6);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume6).mo377toPx0680j_4(f2), 0.0f, iM1804getCircularIndeterminateStrokeCapKaPHkGw, 0, null, 26, null);
                androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition6 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
                boolean z19 = true;
                i9 = i8;
                j6 = j5;
                stateAnimateValue = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(infiniteTransitionRememberInfiniteTransition6, 0, 5, androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.IntCompanionObject.INSTANCE), androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(6660, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 12), 16);
                stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition6, 0.0f, BaseRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(RotationDuration, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition6, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1332);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), 666);
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition6, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        invoke2(keyframesSpecConfig);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                        keyframesSpecConfig.setDurationMillis(1332);
                        keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 666), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                        keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                    }
                }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
                androidx.compose.ui.Modifier modifierM675size3ABfNKs6 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion), CircularIndicatorDiameter);
                composerStartRestartGroup.startReplaceableGroup(821870113);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if (((i9 & 7168) ^ 3072) > 2048) {
                    j7 = j6;
                    if (!composerStartRestartGroup.changed(j7)) {
                        modifier3 = companion;
                    }
                    z = true;
                    boolean zChangedInstance11 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                    int i114 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                    if ((i9 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z110 = zChangedInstance11 | z2;
                    if (((i9 & 112) ^ 48) > 32) {
                    }
                    z3 = z110 | z19;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        final long j11118 = j7;
                        final float f114 = f2;
                        final long j11119 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j11118, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f114, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j11119, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j111110 = j7;
                        final float f115 = f2;
                        final long j111111 = j4;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j111110, stroke);
                                androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f115, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j111111, stroke);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs6, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    i10 = i114;
                    j8 = j4;
                    j3 = j7;
                    modifier2 = modifier3;
                } else {
                    j7 = j6;
                }
                modifier3 = companion;
                if ((i9 & 3072) == 2048) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zChangedInstance12 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                int i115 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                if ((i9 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z111 = zChangedInstance12 | z2;
                if (((i9 & 112) ^ 48) > 32) {
                }
                z3 = z111 | z19;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    final long j111112 = j7;
                    final float f116 = f2;
                    final long j111113 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j111112, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f116, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j111113, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j111114 = j7;
                    final float f117 = f2;
                    final long j111115 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j111114, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f117, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j111115, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs6, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i10 = i115;
                j8 = j4;
                j3 = j7;
                modifier2 = modifier3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier6 = modifier2;
                final float f118 = f2;
                final long j210 = j3;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i116) {
                        androidx.compose.material3.ProgressIndicatorKt.m1809CircularProgressIndicatorLxG7B9w(modifier6, j8, f118, j210, i10, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 24576;
        i6 = i;
        if ((i4 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i11 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i3 & 2) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -113;
                }
                if (i12 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 8) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                } else {
                    circularTrackColor = j3;
                }
                if (i5 != 0) {
                    i8 = i4;
                    j5 = circularTrackColor;
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                    iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                    j4 = circularColor;
                } else {
                    i8 = i4;
                    j4 = circularColor;
                    long j211 = circularTrackColor;
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                    iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                    j5 = j211;
                }
            } else {
                if (i11 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i3 & 2) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -113;
                }
                if (i12 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 8) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                } else {
                    circularTrackColor = j3;
                }
                if (i5 != 0) {
                    i8 = i4;
                    j5 = circularTrackColor;
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                    iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                    j4 = circularColor;
                } else {
                    i8 = i4;
                    j4 = circularColor;
                    long j212 = circularTrackColor;
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                    iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                    j5 = j212;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-115871647, i8, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:395)");
            }
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume7 = composerStartRestartGroup.consume(localDensity7);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume7).mo377toPx0680j_4(f2), 0.0f, iM1804getCircularIndeterminateStrokeCapKaPHkGw, 0, null, 26, null);
            androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition7 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
            boolean z112 = true;
            i9 = i8;
            j6 = j5;
            stateAnimateValue = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(infiniteTransitionRememberInfiniteTransition7, 0, 5, androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.IntCompanionObject.INSTANCE), androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(6660, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 12), 16);
            stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition7, 0.0f, BaseRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(RotationDuration, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition7, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1332);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), 666);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition7, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1332);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 666), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            androidx.compose.ui.Modifier modifierM675size3ABfNKs7 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion), CircularIndicatorDiameter);
            composerStartRestartGroup.startReplaceableGroup(821870113);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if (((i9 & 7168) ^ 3072) > 2048) {
                j7 = j6;
                if (!composerStartRestartGroup.changed(j7)) {
                    modifier3 = companion;
                }
                z = true;
                boolean zChangedInstance13 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                int i116 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                if ((i9 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z113 = zChangedInstance13 | z2;
                if (((i9 & 112) ^ 48) > 32) {
                }
                z3 = z113 | z112;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    final long j111116 = j7;
                    final float f119 = f2;
                    final long j111117 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j111116, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f119, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j111117, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j111118 = j7;
                    final float f1110 = f2;
                    final long j111119 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j111118, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f1110, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j111119, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs7, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i10 = i116;
                j8 = j4;
                j3 = j7;
                modifier2 = modifier3;
            } else {
                j7 = j6;
            }
            modifier3 = companion;
            if ((i9 & 3072) == 2048) {
                z = true;
            } else {
                z = false;
            }
            boolean zChangedInstance14 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
            int i117 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
            if ((i9 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z114 = zChangedInstance14 | z2;
            if (((i9 & 112) ^ 48) > 32) {
            }
            z3 = z114 | z112;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                final long j1111110 = j7;
                final float f1111 = f2;
                final long j1111111 = j4;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1111110, stroke);
                        androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f1111, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1111111, stroke);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                final long j1111112 = j7;
                final float f1112 = f2;
                final long j1111113 = j4;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1111112, stroke);
                        androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f1112, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1111113, stroke);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs7, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            i10 = i117;
            j8 = j4;
            j3 = j7;
            modifier2 = modifier3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) == 0) {
                if (i11 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i3 & 2) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -113;
                }
                if (i12 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 8) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                } else {
                    circularTrackColor = j3;
                }
                if (i5 != 0) {
                    i8 = i4;
                    j5 = circularTrackColor;
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                    iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                    j4 = circularColor;
                } else {
                    i8 = i4;
                    j4 = circularColor;
                    long j213 = circularTrackColor;
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                    iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                    j5 = j213;
                }
            } else {
                if (i11 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i3 & 2) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -113;
                }
                if (i12 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 8) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -7169;
                } else {
                    circularTrackColor = j3;
                }
                if (i5 != 0) {
                    i8 = i4;
                    j5 = circularTrackColor;
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                    iM1804getCircularIndeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw();
                    j4 = circularColor;
                } else {
                    i8 = i4;
                    j4 = circularColor;
                    long j214 = circularTrackColor;
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                    iM1804getCircularIndeterminateStrokeCapKaPHkGw = i6;
                    j5 = j214;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-115871647, i8, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:395)");
            }
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume8 = composerStartRestartGroup.consume(localDensity8);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stroke = new androidx.compose.ui.graphics.drawscope.Stroke(((androidx.compose.ui.unit.Density) objConsume8).mo377toPx0680j_4(f2), 0.0f, iM1804getCircularIndeterminateStrokeCapKaPHkGw, 0, null, 26, null);
            androidx.compose.animation.core.InfiniteTransition infiniteTransitionRememberInfiniteTransition8 = androidx.compose.animation.core.InfiniteTransitionKt.rememberInfiniteTransition(null, composerStartRestartGroup, 0, 1);
            boolean z115 = true;
            i9 = i8;
            j6 = j5;
            stateAnimateValue = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(infiniteTransitionRememberInfiniteTransition8, 0, 5, androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.IntCompanionObject.INSTANCE), androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(6660, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 12), 16);
            stateAnimateFloat = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition8, 0.0f, BaseRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(RotationDuration, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat2 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition8, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$endAngle$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1332);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 0), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), 666);
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            stateAnimateFloat3 = androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(infiniteTransitionRememberInfiniteTransition8, 0.0f, JumpRotationAngle, androidx.compose.animation.core.AnimationSpecKt.m188infiniteRepeatable9IiC70o$default(androidx.compose.animation.core.AnimationSpecKt.keyframes(new kotlin.jvm.functions.Function1<androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float>, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$startAngle$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    invoke2(keyframesSpecConfig);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.KeyframesSpec.KeyframesSpecConfig<java.lang.Float> keyframesSpecConfig) {
                    keyframesSpecConfig.setDurationMillis(1332);
                    keyframesSpecConfig.using(keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(0.0f), 666), androidx.compose.material3.ProgressIndicatorKt.CircularEasing);
                    keyframesSpecConfig.at((java.lang.Object) java.lang.Float.valueOf(290.0f), keyframesSpecConfig.getDurationMillis());
                }
            }), null, 0L, 6, null), null, composerStartRestartGroup, androidx.compose.animation.core.InfiniteTransition.$stable | 432 | (androidx.compose.animation.core.InfiniteRepeatableSpec.$stable << 9), 8);
            androidx.compose.ui.Modifier modifierM675size3ABfNKs8 = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.foundation.ProgressSemanticsKt.progressSemantics(companion), CircularIndicatorDiameter);
            composerStartRestartGroup.startReplaceableGroup(821870113);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if (((i9 & 7168) ^ 3072) > 2048) {
                j7 = j6;
                if (!composerStartRestartGroup.changed(j7)) {
                    modifier3 = companion;
                }
                z = true;
                boolean zChangedInstance15 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
                int i118 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
                if ((i9 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z116 = zChangedInstance15 | z2;
                if (((i9 & 112) ^ 48) > 32) {
                }
                z3 = z116 | z115;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z3) {
                    final long j1111114 = j7;
                    final float f1113 = f2;
                    final long j1111115 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1111114, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f1113, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1111115, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j1111116 = j7;
                    final float f1114 = f2;
                    final long j1111117 = j4;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1111116, stroke);
                            androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f1114, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1111117, stroke);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs8, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                i10 = i118;
                j8 = j4;
                j3 = j7;
                modifier2 = modifier3;
            } else {
                j7 = j6;
            }
            modifier3 = companion;
            if ((i9 & 3072) == 2048) {
                z = true;
            } else {
                z = false;
            }
            boolean zChangedInstance16 = z | composerStartRestartGroup.changedInstance(r29) | composerStartRestartGroup.changed(stateAnimateValue) | composerStartRestartGroup.changed(stateAnimateFloat2) | composerStartRestartGroup.changed(stateAnimateFloat3) | composerStartRestartGroup.changed(stateAnimateFloat);
            int i119 = iM1804getCircularIndeterminateStrokeCapKaPHkGw;
            if ((i9 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z117 = zChangedInstance16 | z2;
            if (((i9 & 112) ^ 48) > 32) {
            }
            z3 = z117 | z115;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z3) {
                final long j1111118 = j7;
                final float f1115 = f2;
                final long j1111119 = j4;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j1111118, stroke);
                        androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f1115, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j1111119, stroke);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                final long j11111110 = j7;
                final float f1116 = f2;
                final long j11111111 = j4;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.ProgressIndicatorKt.m1823drawCircularIndicatorTrackbw27NRU(drawScope, j11111110, stroke);
                        androidx.compose.material3.ProgressIndicatorKt.m1825drawIndeterminateCircularIndicatorhrjfTZI(drawScope, stateAnimateFloat3.getValue().floatValue() + (((stateAnimateValue.getValue().floatValue() * 216.0f) % 360.0f) - 90.0f) + stateAnimateFloat.getValue().floatValue(), f1116, java.lang.Math.abs(stateAnimateFloat2.getValue().floatValue() - stateAnimateFloat3.getValue().floatValue()), j11111111, stroke);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs8, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            i10 = i119;
            j8 = j4;
            j3 = j7;
            modifier2 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier7 = modifier2;
            final float f1117 = f2;
            final long j215 = j3;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i1110) {
                    androidx.compose.material3.ProgressIndicatorKt.m1809CircularProgressIndicatorLxG7B9w(modifier7, j8, f1117, j215, i10, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0130  */
    /* JADX WARN: Code duplicated, block: B:103:0x0149  */
    /* JADX WARN: Code duplicated, block: B:104:0x014b  */
    /* JADX WARN: Code duplicated, block: B:107:0x0152  */
    /* JADX WARN: Code duplicated, block: B:109:0x015a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0191  */
    /* JADX WARN: Code duplicated, block: B:116:0x019e  */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec A[PHI: r3 r6 r7 r11 r12
  0x00ec: PHI (r3v25 int) = (r3v19 int), (r3v27 int), (r3v28 int) binds: [B:96:0x011b, B:83:0x00e9, B:84:0x00eb] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r6v6 androidx.compose.ui.Modifier) = (r6v3 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier), (r6v2 androidx.compose.ui.Modifier) binds: [B:96:0x011b, B:83:0x00e9, B:84:0x00eb] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r7v10 long) = (r7v7 long), (r7v6 long), (r7v6 long) binds: [B:96:0x011b, B:83:0x00e9, B:84:0x00eb] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r11v19 float) = (r11v3 float), (r11v2 float), (r11v2 float) binds: [B:96:0x011b, B:83:0x00e9, B:84:0x00eb] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r12v21 long) = (r12v7 long), (r12v6 long), (r12v6 long) binds: [B:96:0x011b, B:83:0x00e9, B:84:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x0112  */
    /* JADX WARN: Code duplicated, block: B:97:0x011d  */
    @kotlin.Deprecated(message = "Use the overload that takes `progress` as a lambda", replaceWith = @kotlin.ReplaceWith(expression = "CircularProgressIndicator(\nprogress = { progress },\nmodifier = modifier,\ncolor = color,\nstrokeWidth = strokeWidth,\ntrackColor = trackColor,\nstrokeCap = strokeCap,\n)", imports = {}))
    /* JADX INFO: renamed from: CircularProgressIndicator-DUhRLBM, reason: not valid java name */
    public static final void m1807CircularProgressIndicatorDUhRLBM(final float f, androidx.compose.ui.Modifier modifier, long j, float f2, long j2, int i, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.Modifier modifier2;
        long circularColor;
        int i5;
        float fM1805getCircularStrokeWidthD9Ej5fM;
        int i6;
        long circularTrackColor;
        int i7;
        int i8;
        int i9;
        int iM1803getCircularDeterminateStrokeCapKaPHkGw;
        int i10;
        float f3;
        long j3;
        boolean z;
        java.lang.Object objRememberedValue;
        final long j4;
        final int i11;
        final float f4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1472321743);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircularProgressIndicator)P(2,1,0:c#ui.graphics.Color,4:c#ui.unit.Dp,5:c#ui.graphics.Color,3:c#ui.graphics.StrokeCap)487@19401L13,489@19535L18,492@19684L12,491@19642L188:ProgressIndicator.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if ((i3 & 4) == 0) {
                    circularColor = j;
                    int i13 = composerStartRestartGroup.changed(circularColor) ? 256 : 128;
                    i4 |= i13;
                } else {
                    circularColor = j;
                }
                i4 |= i13;
            } else {
                circularColor = j;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = f2;
                    if (composerStartRestartGroup.changed(fM1805getCircularStrokeWidthD9Ej5fM)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        circularTrackColor = j2;
                        int i14 = composerStartRestartGroup.changed(circularTrackColor) ? 16384 : 8192;
                        i4 |= i14;
                    } else {
                        circularTrackColor = j2;
                    }
                    i4 |= i14;
                } else {
                    circularTrackColor = j2;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    if ((196608 & i2) == 0) {
                        i8 = i;
                        if (composerStartRestartGroup.changed(i8)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i4 |= i9;
                    }
                    if ((i4 & 74899) == 74898 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i12 != 0) {
                                modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                            }
                            if ((i3 & 4) != 0) {
                                circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                                i4 &= -897;
                            }
                            if (i5 != 0) {
                                fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                            }
                            if ((i3 & 16) != 0) {
                                circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                                i4 &= -57345;
                            }
                            if (i7 != 0) {
                                iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                                i10 = i4;
                                f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                                j3 = circularTrackColor;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                            }
                            composerStartRestartGroup.startReplaceableGroup(821871588);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                            if ((i10 & 14) == 4) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (z || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final java.lang.Float invoke() {
                                        return java.lang.Float.valueOf(f);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            circularTrackColor = j3;
                            j4 = circularColor;
                            i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                            f4 = f3;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                            }
                        }
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(821871588);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                        if ((i10 & 14) == 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (z) {
                            objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final java.lang.Float invoke() {
                                    return java.lang.Float.valueOf(f);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final java.lang.Float invoke() {
                                    return java.lang.Float.valueOf(f);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        circularTrackColor = j3;
                        j4 = circularColor;
                        i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                        f4 = f3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        j4 = circularColor;
                        f4 = fM1805getCircularStrokeWidthD9Ej5fM;
                        i11 = i8;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier3 = modifier2;
                        final long j5 = circularTrackColor;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                                androidx.compose.material3.ProgressIndicatorKt.m1807CircularProgressIndicatorDUhRLBM(f, modifier3, j4, f4, j5, i11, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i8 = i;
                if ((i4 & 74899) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(821871588);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if ((i10 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    circularTrackColor = j3;
                    j4 = circularColor;
                    i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                    f4 = f3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(821871588);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if ((i10 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    circularTrackColor = j3;
                    j4 = circularColor;
                    i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                    f4 = f3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier4 = modifier2;
                    final long j6 = circularTrackColor;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.material3.ProgressIndicatorKt.m1807CircularProgressIndicatorDUhRLBM(f, modifier4, j4, f4, j6, i11, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 3072;
            fM1805getCircularStrokeWidthD9Ej5fM = f2;
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    circularTrackColor = j2;
                    if (composerStartRestartGroup.changed(circularTrackColor)) {
                    }
                    i4 |= i14;
                } else {
                    circularTrackColor = j2;
                }
                i4 |= i14;
            } else {
                circularTrackColor = j2;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    i8 = i;
                    if (composerStartRestartGroup.changed(i8)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                if ((i4 & 74899) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(821871588);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if ((i10 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    circularTrackColor = j3;
                    j4 = circularColor;
                    i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                    f4 = f3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(821871588);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if ((i10 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    circularTrackColor = j3;
                    j4 = circularColor;
                    i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                    f4 = f3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier5 = modifier2;
                    final long j7 = circularTrackColor;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.material3.ProgressIndicatorKt.m1807CircularProgressIndicatorDUhRLBM(f, modifier5, j4, f4, j7, i11, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i8 = i;
            if ((i4 & 74899) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                }
                composerStartRestartGroup.startReplaceableGroup(821871588);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i10 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                circularTrackColor = j3;
                j4 = circularColor;
                i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                f4 = f3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                }
                composerStartRestartGroup.startReplaceableGroup(821871588);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i10 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                circularTrackColor = j3;
                j4 = circularColor;
                i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                f4 = f3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier6 = modifier2;
                final long j8 = circularTrackColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.material3.ProgressIndicatorKt.m1807CircularProgressIndicatorDUhRLBM(f, modifier6, j4, f4, j8, i11, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 48;
        modifier2 = modifier;
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                circularColor = j;
                if (composerStartRestartGroup.changed(circularColor)) {
                }
                i4 |= i13;
            } else {
                circularColor = j;
            }
            i4 |= i13;
        } else {
            circularColor = j;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                fM1805getCircularStrokeWidthD9Ej5fM = f2;
                if (composerStartRestartGroup.changed(fM1805getCircularStrokeWidthD9Ej5fM)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    circularTrackColor = j2;
                    if (composerStartRestartGroup.changed(circularTrackColor)) {
                    }
                    i4 |= i14;
                } else {
                    circularTrackColor = j2;
                }
                i4 |= i14;
            } else {
                circularTrackColor = j2;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    i8 = i;
                    if (composerStartRestartGroup.changed(i8)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                if ((i4 & 74899) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(821871588);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if ((i10 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    circularTrackColor = j3;
                    j4 = circularColor;
                    i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                    f4 = f3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    } else {
                        if (i12 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i3 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i4 &= -897;
                        }
                        if (i5 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        }
                        if ((i3 & 16) != 0) {
                            circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                            i4 &= -57345;
                        }
                        if (i7 != 0) {
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                        } else {
                            i10 = i4;
                            f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                            j3 = circularTrackColor;
                            iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(821871588);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                    if ((i10 & 14) == 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (z) {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return java.lang.Float.valueOf(f);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    circularTrackColor = j3;
                    j4 = circularColor;
                    i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                    f4 = f3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier7 = modifier2;
                    final long j9 = circularTrackColor;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.material3.ProgressIndicatorKt.m1807CircularProgressIndicatorDUhRLBM(f, modifier7, j4, f4, j9, i11, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i8 = i;
            if ((i4 & 74899) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                }
                composerStartRestartGroup.startReplaceableGroup(821871588);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i10 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                circularTrackColor = j3;
                j4 = circularColor;
                i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                f4 = f3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                }
                composerStartRestartGroup.startReplaceableGroup(821871588);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i10 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                circularTrackColor = j3;
                j4 = circularColor;
                i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                f4 = f3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier8 = modifier2;
                final long j10 = circularTrackColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.material3.ProgressIndicatorKt.m1807CircularProgressIndicatorDUhRLBM(f, modifier8, j4, f4, j10, i11, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 3072;
        fM1805getCircularStrokeWidthD9Ej5fM = f2;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                circularTrackColor = j2;
                if (composerStartRestartGroup.changed(circularTrackColor)) {
                }
                i4 |= i14;
            } else {
                circularTrackColor = j2;
            }
            i4 |= i14;
        } else {
            circularTrackColor = j2;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                i8 = i;
                if (composerStartRestartGroup.changed(i8)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
            if ((i4 & 74899) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                }
                composerStartRestartGroup.startReplaceableGroup(821871588);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i10 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                circularTrackColor = j3;
                j4 = circularColor;
                i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                f4 = f3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                } else {
                    if (i12 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i3 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i4 &= -897;
                    }
                    if (i5 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    if ((i3 & 16) != 0) {
                        circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                        i4 &= -57345;
                    }
                    if (i7 != 0) {
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                    } else {
                        i10 = i4;
                        f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                        j3 = circularTrackColor;
                        iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
                }
                composerStartRestartGroup.startReplaceableGroup(821871588);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
                if ((i10 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z) {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return java.lang.Float.valueOf(f);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                circularTrackColor = j3;
                j4 = circularColor;
                i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
                f4 = f3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier9 = modifier2;
                final long j11 = circularTrackColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.material3.ProgressIndicatorKt.m1807CircularProgressIndicatorDUhRLBM(f, modifier9, j4, f4, j11, i11, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i8 = i;
        if ((i4 & 74899) == 74898) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i5 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 16) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    i10 = i4;
                    f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                    j3 = circularTrackColor;
                } else {
                    i10 = i4;
                    f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                    j3 = circularTrackColor;
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                }
            } else {
                if (i12 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i5 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 16) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    i10 = i4;
                    f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                    j3 = circularTrackColor;
                } else {
                    i10 = i4;
                    f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                    j3 = circularTrackColor;
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
            }
            composerStartRestartGroup.startReplaceableGroup(821871588);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if ((i10 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            circularTrackColor = j3;
            j4 = circularColor;
            i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
            f4 = f3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i5 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 16) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    i10 = i4;
                    f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                    j3 = circularTrackColor;
                } else {
                    i10 = i4;
                    f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                    j3 = circularTrackColor;
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                }
            } else {
                if (i12 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i3 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i4 &= -897;
                }
                if (i5 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                }
                if ((i3 & 16) != 0) {
                    circularTrackColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6);
                    i4 &= -57345;
                }
                if (i7 != 0) {
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw();
                    i10 = i4;
                    f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                    j3 = circularTrackColor;
                } else {
                    i10 = i4;
                    f3 = fM1805getCircularStrokeWidthD9Ej5fM;
                    j3 = circularTrackColor;
                    iM1803getCircularDeterminateStrokeCapKaPHkGw = i8;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1472321743, i10, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:491)");
            }
            composerStartRestartGroup.startReplaceableGroup(821871588);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ProgressIndicator.kt#9igjgp");
            if ((i10 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z) {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$6$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(f);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            m1808CircularProgressIndicatorDUhRLBM((kotlin.jvm.functions.Function0<java.lang.Float>) objRememberedValue, modifier2, circularColor, f3, j3, iM1803getCircularDeterminateStrokeCapKaPHkGw, composerStartRestartGroup, (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (i10 & 458752), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            circularTrackColor = j3;
            j4 = circularColor;
            i11 = iM1803getCircularDeterminateStrokeCapKaPHkGw;
            f4 = f3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier10 = modifier2;
            final long j12 = circularTrackColor;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                    androidx.compose.material3.ProgressIndicatorKt.m1807CircularProgressIndicatorDUhRLBM(f, modifier10, j4, f4, j12, i11, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0 A[PHI: r3 r4 r7
  0x00b0: PHI (r3v16 int) = (r3v12 int), (r3v17 int) binds: [B:68:0x00c8, B:60:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r4v6 androidx.compose.ui.Modifier) = (r4v2 androidx.compose.ui.Modifier), (r4v8 androidx.compose.ui.Modifier) binds: [B:68:0x00c8, B:60:0x00af] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r7v15 long) = (r7v7 long), (r7v6 long) binds: [B:68:0x00c8, B:60:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x010e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0117  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: CircularProgressIndicator-MBs18nI, reason: not valid java name */
    public static final /* synthetic */ void m1810CircularProgressIndicatorMBs18nI(final float f, androidx.compose.ui.Modifier modifier, long j, float f2, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        long circularColor;
        int i4;
        float f3;
        int i5;
        androidx.compose.ui.Modifier.Companion companion;
        final float fM1805getCircularStrokeWidthD9Ej5fM;
        long j2;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(402841196);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircularProgressIndicator)P(2,1,0:c#ui.graphics.Color,3:c#ui.unit.Dp)506@20085L13,513@20298L18,508@20172L219:ProgressIndicator.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    circularColor = j;
                    int i7 = composerStartRestartGroup.changed(circularColor) ? 256 : 128;
                    i3 |= i7;
                } else {
                    circularColor = j;
                }
                i3 |= i7;
            } else {
                circularColor = j;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    f3 = f2;
                    if (composerStartRestartGroup.changed(f3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i6 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                            i3 &= -897;
                        }
                        if (i4 != 0) {
                            fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                            j2 = circularColor;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(402841196, i3, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:508)");
                        }
                        m1807CircularProgressIndicatorDUhRLBM(f, companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        companion = modifier2;
                    }
                    j2 = circularColor;
                    fM1805getCircularStrokeWidthD9Ej5fM = f3;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(402841196, i3, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:508)");
                    }
                    m1807CircularProgressIndicatorDUhRLBM(f, companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    companion = modifier2;
                    j2 = circularColor;
                    fM1805getCircularStrokeWidthD9Ej5fM = f3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = companion;
                    final long j3 = j2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.material3.ProgressIndicatorKt.m1810CircularProgressIndicatorMBs18nI(f, modifier3, j3, fM1805getCircularStrokeWidthD9Ej5fM, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            f3 = f2;
            if ((i3 & 1171) == 1170) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        j2 = circularColor;
                    } else {
                        j2 = circularColor;
                        fM1805getCircularStrokeWidthD9Ej5fM = f3;
                    }
                } else {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        j2 = circularColor;
                    } else {
                        j2 = circularColor;
                        fM1805getCircularStrokeWidthD9Ej5fM = f3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(402841196, i3, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:508)");
                }
                m1807CircularProgressIndicatorDUhRLBM(f, companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        j2 = circularColor;
                    } else {
                        j2 = circularColor;
                        fM1805getCircularStrokeWidthD9Ej5fM = f3;
                    }
                } else {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        j2 = circularColor;
                    } else {
                        j2 = circularColor;
                        fM1805getCircularStrokeWidthD9Ej5fM = f3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(402841196, i3, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:508)");
                }
                m1807CircularProgressIndicatorDUhRLBM(f, companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier4 = companion;
                final long j4 = j2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                        androidx.compose.material3.ProgressIndicatorKt.m1810CircularProgressIndicatorMBs18nI(f, modifier4, j4, fM1805getCircularStrokeWidthD9Ej5fM, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                circularColor = j;
                if (composerStartRestartGroup.changed(circularColor)) {
                }
                i3 |= i7;
            } else {
                circularColor = j;
            }
            i3 |= i7;
        } else {
            circularColor = j;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                f3 = f2;
                if (composerStartRestartGroup.changed(f3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) == 1170) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        j2 = circularColor;
                    } else {
                        j2 = circularColor;
                        fM1805getCircularStrokeWidthD9Ej5fM = f3;
                    }
                } else {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        j2 = circularColor;
                    } else {
                        j2 = circularColor;
                        fM1805getCircularStrokeWidthD9Ej5fM = f3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(402841196, i3, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:508)");
                }
                m1807CircularProgressIndicatorDUhRLBM(f, companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        j2 = circularColor;
                    } else {
                        j2 = circularColor;
                        fM1805getCircularStrokeWidthD9Ej5fM = f3;
                    }
                } else {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                        j2 = circularColor;
                    } else {
                        j2 = circularColor;
                        fM1805getCircularStrokeWidthD9Ej5fM = f3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(402841196, i3, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:508)");
                }
                m1807CircularProgressIndicatorDUhRLBM(f, companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = companion;
                final long j5 = j2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                        androidx.compose.material3.ProgressIndicatorKt.m1810CircularProgressIndicatorMBs18nI(f, modifier5, j5, fM1805getCircularStrokeWidthD9Ej5fM, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        f3 = f2;
        if ((i3 & 1171) == 1170) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i3 &= -897;
                }
                if (i4 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    j2 = circularColor;
                } else {
                    j2 = circularColor;
                    fM1805getCircularStrokeWidthD9Ej5fM = f3;
                }
            } else {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i3 &= -897;
                }
                if (i4 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    j2 = circularColor;
                } else {
                    j2 = circularColor;
                    fM1805getCircularStrokeWidthD9Ej5fM = f3;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(402841196, i3, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:508)");
            }
            m1807CircularProgressIndicatorDUhRLBM(f, companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i3 &= -897;
                }
                if (i4 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    j2 = circularColor;
                } else {
                    j2 = circularColor;
                    fM1805getCircularStrokeWidthD9Ej5fM = f3;
                }
            } else {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i3 &= -897;
                }
                if (i4 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    j2 = circularColor;
                } else {
                    j2 = circularColor;
                    fM1805getCircularStrokeWidthD9Ej5fM = f3;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(402841196, i3, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:508)");
            }
            m1807CircularProgressIndicatorDUhRLBM(f, companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1803getCircularDeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (i3 & 112) | (i3 & 896) | (i3 & 7168), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier6 = companion;
            final long j6 = j2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                    androidx.compose.material3.ProgressIndicatorKt.m1810CircularProgressIndicatorMBs18nI(f, modifier6, j6, fM1805getCircularStrokeWidthD9Ej5fM, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092 A[PHI: r2 r4 r6
  0x0092: PHI (r2v7 androidx.compose.ui.Modifier) = (r2v3 androidx.compose.ui.Modifier), (r2v9 androidx.compose.ui.Modifier) binds: [B:58:0x00ae, B:49:0x0091] A[DONT_GENERATE, DONT_INLINE]
  0x0092: PHI (r4v13 int) = (r4v10 int), (r4v14 int) binds: [B:58:0x00ae, B:49:0x0091] A[DONT_GENERATE, DONT_INLINE]
  0x0092: PHI (r6v9 long) = (r6v3 long), (r6v2 long) binds: [B:58:0x00ae, B:49:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: CircularProgressIndicator-aM-cp0Q, reason: not valid java name */
    public static final /* synthetic */ void m1811CircularProgressIndicatoraMcp0Q(androidx.compose.ui.Modifier modifier, long j, float f, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        androidx.compose.ui.Modifier modifier2;
        int i3;
        long circularColor;
        float f2;
        androidx.compose.ui.Modifier.Companion companion;
        float fM1805getCircularStrokeWidthD9Ej5fM;
        int i4;
        long j2;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(947193756);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircularProgressIndicator)P(1,0:c#ui.graphics.Color,2:c#ui.unit.Dp)521@20600L13,527@20799L18,523@20687L207:ProgressIndicator.kt#uh7d8r");
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                circularColor = j;
                int i6 = composerStartRestartGroup.changed(circularColor) ? 32 : 16;
                i3 |= i6;
            } else {
                circularColor = j;
            }
            i3 |= i6;
        } else {
            circularColor = j;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                f2 = f;
                i3 |= composerStartRestartGroup.changed(f2) ? 256 : 128;
            }
            if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i5 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if (i7 != 0) {
                        fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                    }
                    long j3 = circularColor;
                    i4 = i3;
                    j2 = j3;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(947193756, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:523)");
                    }
                    m1809CircularProgressIndicatorLxG7B9w(companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    f2 = fM1805getCircularStrokeWidthD9Ej5fM;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    companion = modifier2;
                }
                fM1805getCircularStrokeWidthD9Ej5fM = f2;
                long j4 = circularColor;
                i4 = i3;
                j2 = j4;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(947193756, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:523)");
                }
                m1809CircularProgressIndicatorLxG7B9w(companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                f2 = fM1805getCircularStrokeWidthD9Ej5fM;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                companion = modifier2;
                j2 = circularColor;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier3 = companion;
                final long j5 = j2;
                final float f3 = f2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                        androidx.compose.material3.ProgressIndicatorKt.m1811CircularProgressIndicatoraMcp0Q(modifier3, j5, f3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        f2 = f;
        if ((i3 & 147) == 146) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if (i7 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                } else {
                    fM1805getCircularStrokeWidthD9Ej5fM = f2;
                }
            } else {
                if (i5 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if (i7 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                } else {
                    fM1805getCircularStrokeWidthD9Ej5fM = f2;
                }
            }
            long j6 = circularColor;
            i4 = i3;
            j2 = j6;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(947193756, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:523)");
            }
            m1809CircularProgressIndicatorLxG7B9w(companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            f2 = fM1805getCircularStrokeWidthD9Ej5fM;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if (i7 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                } else {
                    fM1805getCircularStrokeWidthD9Ej5fM = f2;
                }
            } else {
                if (i5 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    circularColor = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if (i7 != 0) {
                    fM1805getCircularStrokeWidthD9Ej5fM = androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1805getCircularStrokeWidthD9Ej5fM();
                } else {
                    fM1805getCircularStrokeWidthD9Ej5fM = f2;
                }
            }
            long j7 = circularColor;
            i4 = i3;
            j2 = j7;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(947193756, i4, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:523)");
            }
            m1809CircularProgressIndicatorLxG7B9w(companion, j2, fM1805getCircularStrokeWidthD9Ej5fM, androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.getCircularTrackColor(composerStartRestartGroup, 6), androidx.compose.material3.ProgressIndicatorDefaults.INSTANCE.m1804getCircularIndeterminateStrokeCapKaPHkGw(), composerStartRestartGroup, (i4 & 14) | 24576 | (i4 & 112) | (i4 & 896), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            f2 = fM1805getCircularStrokeWidthD9Ej5fM;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier4 = companion;
            final long j8 = j2;
            final float f4 = f2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$CircularProgressIndicator$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                    androidx.compose.material3.ProgressIndicatorKt.m1811CircularProgressIndicatoraMcp0Q(modifier4, j8, f4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: drawCircularIndicator-42QJj7c, reason: not valid java name */
    private static final void m1822drawCircularIndicator42QJj7c(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, float f, float f2, long j, androidx.compose.ui.graphics.drawscope.Stroke stroke) {
        float f3 = 2;
        float width = stroke.getWidth() / f3;
        float fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()) - (f3 * width);
        androidx.compose.ui.graphics.drawscope.DrawScope.m4003drawArcyD3GUKo$default(drawScope, j, f, f2, false, androidx.compose.ui.geometry.OffsetKt.Offset(width, width), androidx.compose.ui.geometry.SizeKt.Size(fM3302getWidthimpl, fM3302getWidthimpl), 0.0f, stroke, null, 0, 832, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawCircularIndicatorTrack-bw27NRU, reason: not valid java name */
    public static final void m1823drawCircularIndicatorTrackbw27NRU(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, long j, androidx.compose.ui.graphics.drawscope.Stroke stroke) {
        m1822drawCircularIndicator42QJj7c(drawScope, 0.0f, 360.0f, j, stroke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawDeterminateCircularIndicator-42QJj7c, reason: not valid java name */
    public static final void m1824drawDeterminateCircularIndicator42QJj7c(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, float f, float f2, long j, androidx.compose.ui.graphics.drawscope.Stroke stroke) {
        m1822drawCircularIndicator42QJj7c(drawScope, f, f2, j, stroke);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawIndeterminateCircularIndicator-hrjfTZI, reason: not valid java name */
    public static final void m1825drawIndeterminateCircularIndicatorhrjfTZI(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, float f, float f2, float f3, long j, androidx.compose.ui.graphics.drawscope.Stroke stroke) {
        m1822drawCircularIndicator42QJj7c(drawScope, f + (androidx.compose.ui.graphics.StrokeCap.m3822equalsimpl0(stroke.getCap(), androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3826getButtKaPHkGw()) ? 0.0f : ((f2 / androidx.compose.ui.unit.Dp.m5795constructorimpl(CircularIndicatorDiameter / 2)) * 57.29578f) / 2.0f), java.lang.Math.max(f3, 0.1f), j, stroke);
    }

    static {
        float fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(10);
        SemanticsBoundsPadding = fM5795constructorimpl;
        IncreaseSemanticsBounds = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(androidx.compose.ui.layout.LayoutModifierKt.layout(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function3<androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, androidx.compose.ui.unit.Constraints constraints) {
                return m1828invoke3p2s80s(measureScope, measurable, constraints.getValue());
            }

            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
            public final androidx.compose.ui.layout.MeasureResult m1828invoke3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
                final int i = measureScope.mo371roundToPx0680j_4(androidx.compose.material3.ProgressIndicatorKt.SemanticsBoundsPadding);
                int i2 = i * 2;
                final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(androidx.compose.ui.unit.ConstraintsKt.m5767offsetNN6EwU(j, 0, i2));
                return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, placeableMo4744measureBRTryo0.getWidth(), placeableMo4744measureBRTryo0.getHeight() - i2, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                        invoke2(placementScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                        androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placementScope, placeableMo4744measureBRTryo0, 0, -i, 0.0f, 4, null);
                    }
                }, 4, null);
            }
        }), true, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ProgressIndicatorKt$IncreaseSemanticsBounds$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                invoke2(semanticsPropertyReceiver);
                return kotlin.Unit.INSTANCE;
            }
        }), 0.0f, fM5795constructorimpl, 1, null);
        LinearIndicatorWidth = androidx.compose.ui.unit.Dp.m5795constructorimpl(240);
        LinearIndicatorHeight = androidx.compose.material3.tokens.LinearProgressIndicatorTokens.INSTANCE.m2668getTrackHeightD9Ej5fM();
        CircularIndicatorDiameter = androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.CircularProgressIndicatorTokens.INSTANCE.m2402getSizeD9Ej5fM() - androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.CircularProgressIndicatorTokens.INSTANCE.m2401getActiveIndicatorWidthD9Ej5fM() * 2));
        FirstLineHeadEasing = new androidx.compose.animation.core.CubicBezierEasing(0.2f, 0.0f, 0.8f, 1.0f);
        FirstLineTailEasing = new androidx.compose.animation.core.CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);
        SecondLineHeadEasing = new androidx.compose.animation.core.CubicBezierEasing(0.0f, 0.0f, 0.65f, 1.0f);
        SecondLineTailEasing = new androidx.compose.animation.core.CubicBezierEasing(0.1f, 0.0f, 0.45f, 1.0f);
        CircularEasing = new androidx.compose.animation.core.CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);
    }
}
