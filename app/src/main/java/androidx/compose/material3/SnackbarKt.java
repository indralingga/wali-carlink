package androidx.compose.material3;

/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001ae\u0010\n\u001a\u00020\u000b2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000e2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000e2\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001ag\u0010\u0018\u001a\u00020\u000b2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000e2\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0017\u001aj\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00142\b\b\u0002\u0010&\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a\u0099\u0001\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020 2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00142\b\b\u0002\u0010&\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0011\u0010*\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, d2 = {"ContainerMaxWidth", "Landroidx/compose/ui/unit/Dp;", "F", "HeightToFirstLine", "HorizontalSpacing", "HorizontalSpacingButtonSide", "LongButtonVerticalOffset", "SeparateButtonExtraY", "SnackbarVerticalPadding", "TextEndExtraSpacing", "NewLineButtonSnackbar", "", "text", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "action", "dismissAction", "actionTextStyle", "Landroidx/compose/ui/text/TextStyle;", "actionContentColor", "Landroidx/compose/ui/graphics/Color;", "dismissActionContentColor", "NewLineButtonSnackbar-kKq0p4A", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;JJLandroidx/compose/runtime/Composer;I)V", "OneRowSnackbar", "actionTextColor", "dismissActionColor", "OneRowSnackbar-kKq0p4A", "Snackbar", "snackbarData", "Landroidx/compose/material3/SnackbarData;", "modifier", "Landroidx/compose/ui/Modifier;", "actionOnNewLine", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "contentColor", "actionColor", "Snackbar-sDKtq54", "(Landroidx/compose/material3/SnackbarData;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJJJJLandroidx/compose/runtime/Composer;II)V", "content", "Snackbar-eQBnUkQ", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/Shape;JJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SnackbarKt {
    private static final float HorizontalSpacingButtonSide;
    private static final float TextEndExtraSpacing;
    private static final float ContainerMaxWidth = androidx.compose.ui.unit.Dp.m5795constructorimpl(600);
    private static final float HeightToFirstLine = androidx.compose.ui.unit.Dp.m5795constructorimpl(30);
    private static final float HorizontalSpacing = androidx.compose.ui.unit.Dp.m5795constructorimpl(16);
    private static final float SeparateButtonExtraY = androidx.compose.ui.unit.Dp.m5795constructorimpl(2);
    private static final float SnackbarVerticalPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(6);
    private static final float LongButtonVerticalOffset = androidx.compose.ui.unit.Dp.m5795constructorimpl(12);

    /* JADX WARN: Code duplicated, block: B:100:0x0113  */
    /* JADX WARN: Code duplicated, block: B:101:0x0116  */
    /* JADX WARN: Code duplicated, block: B:103:0x011a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0122  */
    /* JADX WARN: Code duplicated, block: B:106:0x0125  */
    /* JADX WARN: Code duplicated, block: B:111:0x0136  */
    /* JADX WARN: Code duplicated, block: B:115:0x014f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0165  */
    /* JADX WARN: Code duplicated, block: B:136:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x019b  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:141:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:147:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:150:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:151:0x01be  */
    /* JADX WARN: Code duplicated, block: B:154:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:161:0x01df  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:165:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:168:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:171:0x0260  */
    /* JADX WARN: Code duplicated, block: B:175:0x0274  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x0107  */
    /* JADX WARN: Code duplicated, block: B:97:0x010b  */
    /* JADX INFO: renamed from: Snackbar-eQBnUkQ, reason: not valid java name */
    public static final void m1958SnackbareQBnUkQ(androidx.compose.ui.Modifier modifier, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, boolean z, androidx.compose.ui.graphics.Shape shape, long j, long j2, long j3, long j4, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5;
        int i4;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function6;
        int i5;
        int i6;
        int i7;
        long color;
        long dismissActionContentColor;
        int i8;
        androidx.compose.ui.Modifier.Companion companion;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7;
        boolean z2;
        androidx.compose.ui.graphics.Shape shape2;
        long contentColor;
        long actionContentColor;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function8;
        androidx.compose.ui.Modifier modifier2;
        final boolean z3;
        final androidx.compose.ui.graphics.Shape shape3;
        long j5;
        final long j6;
        final long j7;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i9;
        int i10;
        int i11;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1235788955);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Snackbar)P(8!1,6,2,9,3:c#ui.graphics.Color,5:c#ui.graphics.Color,1:c#ui.graphics.Color,7:c#ui.graphics.Color)101@4932L5,102@4984L5,103@5034L12,104@5097L18,105@5173L25,108@5244L1420:Snackbar.kt#uh7d8r");
        int i12 = i2 & 1;
        if (i12 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 == 0) {
            if ((i & 48) == 0) {
                function5 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function5) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function6 = function3;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        if (composerStartRestartGroup.changed(z)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i & 24576) != 0) {
                        i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((196608 & i) == 0) {
                        if ((i2 & 32) == 0) {
                            color = j;
                            int i14 = composerStartRestartGroup.changed(color) ? 131072 : 65536;
                            i3 |= i14;
                        } else {
                            color = j;
                        }
                        i3 |= i14;
                    } else {
                        color = j;
                    }
                    if ((i & 1572864) != 0) {
                        if ((i2 & 64) == 0 || !composerStartRestartGroup.changed(j2)) {
                            i11 = 524288;
                        } else {
                            i11 = 1048576;
                        }
                        i3 |= i11;
                    }
                    if ((i & 12582912) != 0) {
                        if ((i2 & 128) == 0 || !composerStartRestartGroup.changed(j3)) {
                            i10 = 4194304;
                        } else {
                            i10 = 8388608;
                        }
                        i3 |= i10;
                    }
                    if ((100663296 & i) == 0) {
                        dismissActionContentColor = j4;
                        if ((i2 & 256) == 0 || !composerStartRestartGroup.changed(dismissActionContentColor)) {
                            i9 = 33554432;
                        } else {
                            i9 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        }
                        i3 |= i9;
                    } else {
                        dismissActionContentColor = j4;
                    }
                    if ((i2 & 512) != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function4)) {
                                i8 = 536870912;
                            } else {
                                i8 = 268435456;
                            }
                            i3 |= i8;
                        }
                        if ((i3 & 306783379) == 306783378 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i12 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i13 != 0) {
                                    function5 = null;
                                }
                                function7 = i4 == 0 ? function6 : null;
                                if (i6 != 0) {
                                    z2 = false;
                                } else {
                                    z2 = z;
                                }
                                if ((i2 & 16) != 0) {
                                    shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i3 &= -57345;
                                } else {
                                    shape2 = shape;
                                }
                                if ((i2 & 32) != 0) {
                                    color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                    i3 &= -458753;
                                }
                                if ((i2 & 64) != 0) {
                                    contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    contentColor = j2;
                                }
                                if ((i2 & 128) != 0) {
                                    actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                    i3 &= -29360129;
                                } else {
                                    actionContentColor = j3;
                                }
                                if ((i2 & 256) != 0) {
                                    i3 &= -234881025;
                                    dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                                }
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i2 & 16) != 0) {
                                    i3 &= -57345;
                                }
                                if ((i2 & 32) != 0) {
                                    i3 &= -458753;
                                }
                                if ((i2 & 64) != 0) {
                                    i3 &= -3670017;
                                }
                                if ((i2 & 128) != 0) {
                                    i3 &= -29360129;
                                }
                                if ((i2 & 256) != 0) {
                                    i3 &= -234881025;
                                }
                                companion = modifier;
                                z2 = z;
                                shape2 = shape;
                                contentColor = j2;
                                actionContentColor = j3;
                                function7 = function6;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                            }
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function9 = function5;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function10 = function7;
                            final long j8 = actionContentColor;
                            final long j9 = dismissActionContentColor;
                            final boolean z4 = z2;
                            kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11 = function7;
                            int i15 = (i3 & 14) | 12779520;
                            int i16 = i3 >> 9;
                            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                    invoke(composer2, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                                    if ((i17 & 3) != 2 || !composer2.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i17, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                        }
                                        androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                        final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                        androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                        final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function12 = function9;
                                        final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function13 = function4;
                                        final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function14 = function10;
                                        final long j10 = j8;
                                        final long j11 = j9;
                                        final boolean z5 = z4;
                                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                                invoke(composer3, num.intValue());
                                                return kotlin.Unit.INSTANCE;
                                            }

                                            public final void invoke(androidx.compose.runtime.Composer composer3, int i18) {
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                                if ((i18 & 3) != 2 || !composer3.getSkipping()) {
                                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                        androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i18, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                                    }
                                                    if (function12 == null) {
                                                        composer3.startReplaceableGroup(-2104362406);
                                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                        androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function13, null, function14, textStyleFromToken2, j10, j11, composer3, 48);
                                                        composer3.endReplaceableGroup();
                                                    } else if (z5) {
                                                        composer3.startReplaceableGroup(-2104362092);
                                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                        androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function13, function12, function14, textStyleFromToken2, j10, j11, composer3, 0);
                                                        composer3.endReplaceableGroup();
                                                    } else {
                                                        composer3.startReplaceableGroup(-2104361812);
                                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                        androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function13, function12, function14, textStyleFromToken2, j10, j11, composer3, 0);
                                                        composer3.endReplaceableGroup();
                                                    }
                                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                        return;
                                                    }
                                                    return;
                                                }
                                                composer3.skipToGroupEnd();
                                            }
                                        }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), composerStartRestartGroup, i15 | (i16 & 112) | (i16 & 896) | (i16 & 7168), 80);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            function8 = function11;
                            modifier2 = companion;
                            z3 = z2;
                            shape3 = shape2;
                            j5 = dismissActionContentColor;
                            j6 = contentColor;
                            j7 = actionContentColor;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier2 = modifier;
                            z3 = z;
                            shape3 = shape;
                            function8 = function6;
                            j5 = dismissActionContentColor;
                            j6 = j2;
                            j7 = j3;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final androidx.compose.ui.Modifier modifier3 = modifier2;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function12 = function5;
                            final long j10 = color;
                            final long j11 = j5;
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                    invoke(composer2, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                    androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier3, function12, function8, z3, shape3, j10, j6, j7, j11, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= 805306368;
                    if ((i3 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        } else {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                        }
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function13 = function5;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function14 = function7;
                        final long j12 = actionContentColor;
                        final long j13 = dismissActionContentColor;
                        final boolean z5 = z2;
                        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function15 = function7;
                        int i17 = (i3 & 14) | 12779520;
                        int i18 = i3 >> 9;
                        androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i19) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                                if ((i19 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i19, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                    }
                                    androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                    final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                    androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function16 = function13;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function17 = function4;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function18 = function14;
                                    final long j14 = j12;
                                    final long j15 = j13;
                                    final boolean z6 = z5;
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                            invoke(composer3, num.intValue());
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.runtime.Composer composer3, int i110) {
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                            if ((i110 & 3) != 2 || !composer3.getSkipping()) {
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i110, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                                }
                                                if (function16 == null) {
                                                    composer3.startReplaceableGroup(-2104362406);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function17, null, function18, textStyleFromToken2, j14, j15, composer3, 48);
                                                    composer3.endReplaceableGroup();
                                                } else if (z6) {
                                                    composer3.startReplaceableGroup(-2104362092);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                    androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function17, function16, function18, textStyleFromToken2, j14, j15, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-2104361812);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function17, function16, function18, textStyleFromToken2, j14, j15, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                }
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, i17 | (i18 & 112) | (i18 & 896) | (i18 & 7168), 80);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        function8 = function15;
                        modifier2 = companion;
                        z3 = z2;
                        shape3 = shape2;
                        j5 = dismissActionContentColor;
                        j6 = contentColor;
                        j7 = actionContentColor;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        } else {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                        }
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function16 = function5;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function17 = function7;
                        final long j14 = actionContentColor;
                        final long j15 = dismissActionContentColor;
                        final boolean z6 = z2;
                        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function18 = function7;
                        int i19 = (i3 & 14) | 12779520;
                        int i110 = i3 >> 9;
                        androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i111) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                                if ((i111 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                    }
                                    androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                    final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                    androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function19 = function16;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function110 = function4;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111 = function17;
                                    final long j16 = j14;
                                    final long j17 = j15;
                                    final boolean z7 = z6;
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                            invoke(composer3, num.intValue());
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.runtime.Composer composer3, int i112) {
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                            if ((i112 & 3) != 2 || !composer3.getSkipping()) {
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i112, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                                }
                                                if (function19 == null) {
                                                    composer3.startReplaceableGroup(-2104362406);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function110, null, function111, textStyleFromToken2, j16, j17, composer3, 48);
                                                    composer3.endReplaceableGroup();
                                                } else if (z7) {
                                                    composer3.startReplaceableGroup(-2104362092);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                    androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function110, function19, function111, textStyleFromToken2, j16, j17, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-2104361812);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function110, function19, function111, textStyleFromToken2, j16, j17, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                }
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, i19 | (i110 & 112) | (i110 & 896) | (i110 & 7168), 80);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        function8 = function18;
                        modifier2 = companion;
                        z3 = z2;
                        shape3 = shape2;
                        j5 = dismissActionContentColor;
                        j6 = contentColor;
                        j7 = actionContentColor;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier4 = modifier2;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function19 = function5;
                        final long j16 = color;
                        final long j17 = j5;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i111) {
                                androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier4, function19, function8, z3, shape3, j16, j6, j7, j17, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 3072;
                if ((i & 24576) != 0) {
                    i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        color = j;
                        if (composerStartRestartGroup.changed(color)) {
                        }
                        i3 |= i14;
                    } else {
                        color = j;
                    }
                    i3 |= i14;
                } else {
                    color = j;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i11 = 524288;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0) {
                        i10 = 4194304;
                    } else {
                        i10 = 4194304;
                    }
                    i3 |= i10;
                }
                if ((100663296 & i) == 0) {
                    dismissActionContentColor = j4;
                    if ((i2 & 256) == 0) {
                        i9 = 33554432;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                } else {
                    dismissActionContentColor = j4;
                }
                if ((i2 & 512) != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i8 = 536870912;
                        } else {
                            i8 = 268435456;
                        }
                        i3 |= i8;
                    }
                    if ((i3 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        } else {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                        }
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function110 = function5;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111 = function7;
                        final long j18 = actionContentColor;
                        final long j19 = dismissActionContentColor;
                        final boolean z7 = z2;
                        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function112 = function7;
                        int i111 = (i3 & 14) | 12779520;
                        int i112 = i3 >> 9;
                        androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i113) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                                if ((i113 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                    }
                                    androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                    final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                    androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function113 = function110;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function114 = function4;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function115 = function111;
                                    final long j110 = j18;
                                    final long j111 = j19;
                                    final boolean z8 = z7;
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                            invoke(composer3, num.intValue());
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.runtime.Composer composer3, int i114) {
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                            if ((i114 & 3) != 2 || !composer3.getSkipping()) {
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i114, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                                }
                                                if (function113 == null) {
                                                    composer3.startReplaceableGroup(-2104362406);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function114, null, function115, textStyleFromToken2, j110, j111, composer3, 48);
                                                    composer3.endReplaceableGroup();
                                                } else if (z8) {
                                                    composer3.startReplaceableGroup(-2104362092);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                    androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function114, function113, function115, textStyleFromToken2, j110, j111, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-2104361812);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function114, function113, function115, textStyleFromToken2, j110, j111, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                }
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, i111 | (i112 & 112) | (i112 & 896) | (i112 & 7168), 80);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        function8 = function112;
                        modifier2 = companion;
                        z3 = z2;
                        shape3 = shape2;
                        j5 = dismissActionContentColor;
                        j6 = contentColor;
                        j7 = actionContentColor;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        } else {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                        }
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function113 = function5;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function114 = function7;
                        final long j110 = actionContentColor;
                        final long j111 = dismissActionContentColor;
                        final boolean z8 = z2;
                        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function115 = function7;
                        int i113 = (i3 & 14) | 12779520;
                        int i114 = i3 >> 9;
                        androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i115) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                                if ((i115 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                    }
                                    androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                    final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                    androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function116 = function113;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function117 = function4;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function118 = function114;
                                    final long j112 = j110;
                                    final long j113 = j111;
                                    final boolean z9 = z8;
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                            invoke(composer3, num.intValue());
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.runtime.Composer composer3, int i116) {
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                            if ((i116 & 3) != 2 || !composer3.getSkipping()) {
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i116, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                                }
                                                if (function116 == null) {
                                                    composer3.startReplaceableGroup(-2104362406);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function117, null, function118, textStyleFromToken2, j112, j113, composer3, 48);
                                                    composer3.endReplaceableGroup();
                                                } else if (z9) {
                                                    composer3.startReplaceableGroup(-2104362092);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                    androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function117, function116, function118, textStyleFromToken2, j112, j113, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-2104361812);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function117, function116, function118, textStyleFromToken2, j112, j113, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                }
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, i113 | (i114 & 112) | (i114 & 896) | (i114 & 7168), 80);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        function8 = function115;
                        modifier2 = companion;
                        z3 = z2;
                        shape3 = shape2;
                        j5 = dismissActionContentColor;
                        j6 = contentColor;
                        j7 = actionContentColor;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier5 = modifier2;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function116 = function5;
                        final long j112 = color;
                        final long j113 = j5;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i115) {
                                androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier5, function116, function8, z3, shape3, j112, j6, j7, j113, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 805306368;
                if ((i3 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function117 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function118 = function7;
                    final long j114 = actionContentColor;
                    final long j115 = dismissActionContentColor;
                    final boolean z9 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function119 = function7;
                    int i115 = (i3 & 14) | 12779520;
                    int i116 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i117) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i117 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1110 = function117;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1112 = function118;
                                final long j116 = j114;
                                final long j117 = j115;
                                final boolean z10 = z9;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i118) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i118 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i118, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function1110 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111, null, function1112, textStyleFromToken2, j116, j117, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z10) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function1111, function1110, function1112, textStyleFromToken2, j116, j117, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111, function1110, function1112, textStyleFromToken2, j116, j117, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i115 | (i116 & 112) | (i116 & 896) | (i116 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function119;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1110 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111 = function7;
                    final long j116 = actionContentColor;
                    final long j117 = dismissActionContentColor;
                    final boolean z10 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1112 = function7;
                    int i117 = (i3 & 14) | 12779520;
                    int i118 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i119) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i119 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1113 = function1110;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1114 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1115 = function1111;
                                final long j118 = j116;
                                final long j119 = j117;
                                final boolean z11 = z10;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i1110) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i1110 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1110, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function1113 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1114, null, function1115, textStyleFromToken2, j118, j119, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z11) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function1114, function1113, function1115, textStyleFromToken2, j118, j119, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1114, function1113, function1115, textStyleFromToken2, j118, j119, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i117 | (i118 & 112) | (i118 & 896) | (i118 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function1112;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier6 = modifier2;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1113 = function5;
                    final long j118 = color;
                    final long j119 = j5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i119) {
                            androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier6, function1113, function8, z3, shape3, j118, j6, j7, j119, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            function6 = function3;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) != 0) {
                    i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        color = j;
                        if (composerStartRestartGroup.changed(color)) {
                        }
                        i3 |= i14;
                    } else {
                        color = j;
                    }
                    i3 |= i14;
                } else {
                    color = j;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i11 = 524288;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0) {
                        i10 = 4194304;
                    } else {
                        i10 = 4194304;
                    }
                    i3 |= i10;
                }
                if ((100663296 & i) == 0) {
                    dismissActionContentColor = j4;
                    if ((i2 & 256) == 0) {
                        i9 = 33554432;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                } else {
                    dismissActionContentColor = j4;
                }
                if ((i2 & 512) != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i8 = 536870912;
                        } else {
                            i8 = 268435456;
                        }
                        i3 |= i8;
                    }
                    if ((i3 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        } else {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                        }
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1114 = function5;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1115 = function7;
                        final long j1110 = actionContentColor;
                        final long j1111 = dismissActionContentColor;
                        final boolean z11 = z2;
                        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1116 = function7;
                        int i119 = (i3 & 14) | 12779520;
                        int i1110 = i3 >> 9;
                        androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i1111) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                                if ((i1111 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                    }
                                    androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                    final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                    androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1117 = function1114;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1118 = function4;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1119 = function1115;
                                    final long j1112 = j1110;
                                    final long j1113 = j1111;
                                    final boolean z12 = z11;
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                            invoke(composer3, num.intValue());
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1112) {
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                            if ((i1112 & 3) != 2 || !composer3.getSkipping()) {
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1112, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                                }
                                                if (function1117 == null) {
                                                    composer3.startReplaceableGroup(-2104362406);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1118, null, function1119, textStyleFromToken2, j1112, j1113, composer3, 48);
                                                    composer3.endReplaceableGroup();
                                                } else if (z12) {
                                                    composer3.startReplaceableGroup(-2104362092);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                    androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function1118, function1117, function1119, textStyleFromToken2, j1112, j1113, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-2104361812);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1118, function1117, function1119, textStyleFromToken2, j1112, j1113, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                }
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, i119 | (i1110 & 112) | (i1110 & 896) | (i1110 & 7168), 80);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        function8 = function1116;
                        modifier2 = companion;
                        z3 = z2;
                        shape3 = shape2;
                        j5 = dismissActionContentColor;
                        j6 = contentColor;
                        j7 = actionContentColor;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        } else {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                        }
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1117 = function5;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1118 = function7;
                        final long j1112 = actionContentColor;
                        final long j1113 = dismissActionContentColor;
                        final boolean z12 = z2;
                        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1119 = function7;
                        int i1111 = (i3 & 14) | 12779520;
                        int i1112 = i3 >> 9;
                        androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i1113) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                                if ((i1113 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                    }
                                    androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                    final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                    androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11110 = function1117;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111 = function4;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11112 = function1118;
                                    final long j1114 = j1112;
                                    final long j1115 = j1113;
                                    final boolean z13 = z12;
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                            invoke(composer3, num.intValue());
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.runtime.Composer composer3, int i1114) {
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                            if ((i1114 & 3) != 2 || !composer3.getSkipping()) {
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1114, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                                }
                                                if (function11110 == null) {
                                                    composer3.startReplaceableGroup(-2104362406);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111, null, function11112, textStyleFromToken2, j1114, j1115, composer3, 48);
                                                    composer3.endReplaceableGroup();
                                                } else if (z13) {
                                                    composer3.startReplaceableGroup(-2104362092);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                    androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function11111, function11110, function11112, textStyleFromToken2, j1114, j1115, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-2104361812);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111, function11110, function11112, textStyleFromToken2, j1114, j1115, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                }
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, i1111 | (i1112 & 112) | (i1112 & 896) | (i1112 & 7168), 80);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        function8 = function1119;
                        modifier2 = companion;
                        z3 = z2;
                        shape3 = shape2;
                        j5 = dismissActionContentColor;
                        j6 = contentColor;
                        j7 = actionContentColor;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier7 = modifier2;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11110 = function5;
                        final long j1114 = color;
                        final long j1115 = j5;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i1113) {
                                androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier7, function11110, function8, z3, shape3, j1114, j6, j7, j1115, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 805306368;
                if ((i3 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11112 = function7;
                    final long j1116 = actionContentColor;
                    final long j1117 = dismissActionContentColor;
                    final boolean z13 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11113 = function7;
                    int i1113 = (i3 & 14) | 12779520;
                    int i1114 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1115) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i1115 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11114 = function11111;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11115 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11116 = function11112;
                                final long j1118 = j1116;
                                final long j1119 = j1117;
                                final boolean z14 = z13;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i1116) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i1116 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1116, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function11114 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11115, null, function11116, textStyleFromToken2, j1118, j1119, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z14) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function11115, function11114, function11116, textStyleFromToken2, j1118, j1119, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11115, function11114, function11116, textStyleFromToken2, j1118, j1119, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i1113 | (i1114 & 112) | (i1114 & 896) | (i1114 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function11113;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11114 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11115 = function7;
                    final long j1118 = actionContentColor;
                    final long j1119 = dismissActionContentColor;
                    final boolean z14 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11116 = function7;
                    int i1115 = (i3 & 14) | 12779520;
                    int i1116 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1117) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i1117 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11117 = function11114;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11118 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11119 = function11115;
                                final long j11110 = j1118;
                                final long j11111 = j1119;
                                final boolean z15 = z14;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i1118) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i1118 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1118, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function11117 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11118, null, function11119, textStyleFromToken2, j11110, j11111, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z15) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function11118, function11117, function11119, textStyleFromToken2, j11110, j11111, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11118, function11117, function11119, textStyleFromToken2, j11110, j11111, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i1115 | (i1116 & 112) | (i1116 & 896) | (i1116 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function11116;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier8 = modifier2;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11117 = function5;
                    final long j11110 = color;
                    final long j11111 = j5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1117) {
                            androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier8, function11117, function8, z3, shape3, j11110, j6, j7, j11111, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            if ((i & 24576) != 0) {
                i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    color = j;
                    if (composerStartRestartGroup.changed(color)) {
                    }
                    i3 |= i14;
                } else {
                    color = j;
                }
                i3 |= i14;
            } else {
                color = j;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i11 = 524288;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i10 = 4194304;
                } else {
                    i10 = 4194304;
                }
                i3 |= i10;
            }
            if ((100663296 & i) == 0) {
                dismissActionContentColor = j4;
                if ((i2 & 256) == 0) {
                    i9 = 33554432;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            } else {
                dismissActionContentColor = j4;
            }
            if ((i2 & 512) != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i8 = 536870912;
                    } else {
                        i8 = 268435456;
                    }
                    i3 |= i8;
                }
                if ((i3 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11118 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11119 = function7;
                    final long j11112 = actionContentColor;
                    final long j11113 = dismissActionContentColor;
                    final boolean z15 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111110 = function7;
                    int i1117 = (i3 & 14) | 12779520;
                    int i1118 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1119) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i1119 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111 = function11118;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111112 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111113 = function11119;
                                final long j11114 = j11112;
                                final long j11115 = j11113;
                                final boolean z16 = z15;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i11110) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i11110 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11110, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function111111 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111112, null, function111113, textStyleFromToken2, j11114, j11115, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z16) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function111112, function111111, function111113, textStyleFromToken2, j11114, j11115, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111112, function111111, function111113, textStyleFromToken2, j11114, j11115, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i1117 | (i1118 & 112) | (i1118 & 896) | (i1118 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function111110;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111112 = function7;
                    final long j11114 = actionContentColor;
                    final long j11115 = dismissActionContentColor;
                    final boolean z16 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111113 = function7;
                    int i1119 = (i3 & 14) | 12779520;
                    int i11110 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11111) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i11111 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i11111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111114 = function111111;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111115 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111116 = function111112;
                                final long j11116 = j11114;
                                final long j11117 = j11115;
                                final boolean z17 = z16;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i11112) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i11112 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11112, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function111114 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111115, null, function111116, textStyleFromToken2, j11116, j11117, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z17) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function111115, function111114, function111116, textStyleFromToken2, j11116, j11117, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111115, function111114, function111116, textStyleFromToken2, j11116, j11117, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i1119 | (i11110 & 112) | (i11110 & 896) | (i11110 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function111113;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier9 = modifier2;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111114 = function5;
                    final long j11116 = color;
                    final long j11117 = j5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11111) {
                            androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier9, function111114, function8, z3, shape3, j11116, j6, j7, j11117, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 805306368;
            if ((i3 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111115 = function5;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111116 = function7;
                final long j11118 = actionContentColor;
                final long j11119 = dismissActionContentColor;
                final boolean z17 = z2;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111117 = function7;
                int i11111 = (i3 & 14) | 12779520;
                int i11112 = i3 >> 9;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11113) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                        if ((i11113 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i11113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                            final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111118 = function111115;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111119 = function4;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111110 = function111116;
                            final long j111110 = j11118;
                            final long j111111 = j11119;
                            final boolean z18 = z17;
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i11114) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                    if ((i11114 & 3) != 2 || !composer3.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11114, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                        }
                                        if (function111118 == null) {
                                            composer3.startReplaceableGroup(-2104362406);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111119, null, function1111110, textStyleFromToken2, j111110, j111111, composer3, 48);
                                            composer3.endReplaceableGroup();
                                        } else if (z18) {
                                            composer3.startReplaceableGroup(-2104362092);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                            androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function111119, function111118, function1111110, textStyleFromToken2, j111110, j111111, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-2104361812);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111119, function111118, function1111110, textStyleFromToken2, j111110, j111111, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, i11111 | (i11112 & 112) | (i11112 & 896) | (i11112 & 7168), 80);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function111117;
                modifier2 = companion;
                z3 = z2;
                shape3 = shape2;
                j5 = dismissActionContentColor;
                j6 = contentColor;
                j7 = actionContentColor;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111118 = function5;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111119 = function7;
                final long j111110 = actionContentColor;
                final long j111111 = dismissActionContentColor;
                final boolean z18 = z2;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111110 = function7;
                int i11113 = (i3 & 14) | 12779520;
                int i11114 = i3 >> 9;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11115) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                        if ((i11115 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i11115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                            final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111 = function111118;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111112 = function4;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111113 = function111119;
                            final long j111112 = j111110;
                            final long j111113 = j111111;
                            final boolean z19 = z18;
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i11116) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                    if ((i11116 & 3) != 2 || !composer3.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11116, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                        }
                                        if (function1111111 == null) {
                                            composer3.startReplaceableGroup(-2104362406);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111112, null, function1111113, textStyleFromToken2, j111112, j111113, composer3, 48);
                                            composer3.endReplaceableGroup();
                                        } else if (z19) {
                                            composer3.startReplaceableGroup(-2104362092);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                            androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function1111112, function1111111, function1111113, textStyleFromToken2, j111112, j111113, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-2104361812);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111112, function1111111, function1111113, textStyleFromToken2, j111112, j111113, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, i11113 | (i11114 & 112) | (i11114 & 896) | (i11114 & 7168), 80);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function1111110;
                modifier2 = companion;
                z3 = z2;
                shape3 = shape2;
                j5 = dismissActionContentColor;
                j6 = contentColor;
                j7 = actionContentColor;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier10 = modifier2;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111 = function5;
                final long j111112 = color;
                final long j111113 = j5;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11115) {
                        androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier10, function1111111, function8, z3, shape3, j111112, j6, j7, j111113, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        function5 = function2;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function6 = function3;
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changed(z)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) != 0) {
                    i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        color = j;
                        if (composerStartRestartGroup.changed(color)) {
                        }
                        i3 |= i14;
                    } else {
                        color = j;
                    }
                    i3 |= i14;
                } else {
                    color = j;
                }
                if ((i & 1572864) != 0) {
                    if ((i2 & 64) == 0) {
                        i11 = 524288;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0) {
                        i10 = 4194304;
                    } else {
                        i10 = 4194304;
                    }
                    i3 |= i10;
                }
                if ((100663296 & i) == 0) {
                    dismissActionContentColor = j4;
                    if ((i2 & 256) == 0) {
                        i9 = 33554432;
                    } else {
                        i9 = 33554432;
                    }
                    i3 |= i9;
                } else {
                    dismissActionContentColor = j4;
                }
                if ((i2 & 512) != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i8 = 536870912;
                        } else {
                            i8 = 268435456;
                        }
                        i3 |= i8;
                    }
                    if ((i3 & 306783379) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        } else {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                        }
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111112 = function5;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111113 = function7;
                        final long j111114 = actionContentColor;
                        final long j111115 = dismissActionContentColor;
                        final boolean z19 = z2;
                        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111114 = function7;
                        int i11115 = (i3 & 14) | 12779520;
                        int i11116 = i3 >> 9;
                        androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11117) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                                if ((i11117 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i11117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                    }
                                    androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                    final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                    androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111115 = function1111112;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111116 = function4;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111117 = function1111113;
                                    final long j111116 = j111114;
                                    final long j111117 = j111115;
                                    final boolean z110 = z19;
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                            invoke(composer3, num.intValue());
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.runtime.Composer composer3, int i11118) {
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                            if ((i11118 & 3) != 2 || !composer3.getSkipping()) {
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11118, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                                }
                                                if (function1111115 == null) {
                                                    composer3.startReplaceableGroup(-2104362406);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111116, null, function1111117, textStyleFromToken2, j111116, j111117, composer3, 48);
                                                    composer3.endReplaceableGroup();
                                                } else if (z110) {
                                                    composer3.startReplaceableGroup(-2104362092);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                    androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function1111116, function1111115, function1111117, textStyleFromToken2, j111116, j111117, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-2104361812);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111116, function1111115, function1111117, textStyleFromToken2, j111116, j111117, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                }
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, i11115 | (i11116 & 112) | (i11116 & 896) | (i11116 & 7168), 80);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        function8 = function1111114;
                        modifier2 = companion;
                        z3 = z2;
                        shape3 = shape2;
                        j5 = dismissActionContentColor;
                        j6 = contentColor;
                        j7 = actionContentColor;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        } else {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 == 0) {
                            }
                            if (i6 != 0) {
                                z2 = false;
                            } else {
                                z2 = z;
                            }
                            if ((i2 & 16) != 0) {
                                shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            } else {
                                shape2 = shape;
                            }
                            if ((i2 & 32) != 0) {
                                color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                            if ((i2 & 64) != 0) {
                                contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                contentColor = j2;
                            }
                            if ((i2 & 128) != 0) {
                                actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                actionContentColor = j3;
                            }
                            if ((i2 & 256) != 0) {
                                i3 &= -234881025;
                                dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                        }
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111115 = function5;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111116 = function7;
                        final long j111116 = actionContentColor;
                        final long j111117 = dismissActionContentColor;
                        final boolean z110 = z2;
                        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111117 = function7;
                        int i11117 = (i3 & 14) | 12779520;
                        int i11118 = i3 >> 9;
                        androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11119) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                                if ((i11119 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i11119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                    }
                                    androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                    final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                    androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111118 = function1111115;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111119 = function4;
                                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111110 = function1111116;
                                    final long j111118 = j111116;
                                    final long j111119 = j111117;
                                    final boolean z111 = z110;
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                            invoke(composer3, num.intValue());
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.runtime.Composer composer3, int i111110) {
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                            if ((i111110 & 3) != 2 || !composer3.getSkipping()) {
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i111110, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                                }
                                                if (function1111118 == null) {
                                                    composer3.startReplaceableGroup(-2104362406);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111119, null, function11111110, textStyleFromToken2, j111118, j111119, composer3, 48);
                                                    composer3.endReplaceableGroup();
                                                } else if (z111) {
                                                    composer3.startReplaceableGroup(-2104362092);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                    androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function1111119, function1111118, function11111110, textStyleFromToken2, j111118, j111119, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                } else {
                                                    composer3.startReplaceableGroup(-2104361812);
                                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111119, function1111118, function11111110, textStyleFromToken2, j111118, j111119, composer3, 0);
                                                    composer3.endReplaceableGroup();
                                                }
                                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, i11117 | (i11118 & 112) | (i11118 & 896) | (i11118 & 7168), 80);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        function8 = function1111117;
                        modifier2 = companion;
                        z3 = z2;
                        shape3 = shape2;
                        j5 = dismissActionContentColor;
                        j6 = contentColor;
                        j7 = actionContentColor;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier11 = modifier2;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111118 = function5;
                        final long j111118 = color;
                        final long j111119 = j5;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11119) {
                                androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier11, function1111118, function8, z3, shape3, j111118, j6, j7, j111119, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 805306368;
                if ((i3 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111119 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111110 = function7;
                    final long j1111110 = actionContentColor;
                    final long j1111111 = dismissActionContentColor;
                    final boolean z111 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111 = function7;
                    int i11119 = (i3 & 14) | 12779520;
                    int i111110 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i111111) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i111111 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i111111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111112 = function1111119;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111113 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111114 = function11111110;
                                final long j1111112 = j1111110;
                                final long j1111113 = j1111111;
                                final boolean z112 = z111;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i111112) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i111112 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i111112, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function11111112 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111113, null, function11111114, textStyleFromToken2, j1111112, j1111113, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z112) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function11111113, function11111112, function11111114, textStyleFromToken2, j1111112, j1111113, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111113, function11111112, function11111114, textStyleFromToken2, j1111112, j1111113, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i11119 | (i111110 & 112) | (i111110 & 896) | (i111110 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function11111111;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111112 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111113 = function7;
                    final long j1111112 = actionContentColor;
                    final long j1111113 = dismissActionContentColor;
                    final boolean z112 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111114 = function7;
                    int i111111 = (i3 & 14) | 12779520;
                    int i111112 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i111113) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i111113 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i111113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111115 = function11111112;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111116 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111117 = function11111113;
                                final long j1111114 = j1111112;
                                final long j1111115 = j1111113;
                                final boolean z113 = z112;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i111114) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i111114 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i111114, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function11111115 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111116, null, function11111117, textStyleFromToken2, j1111114, j1111115, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z113) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function11111116, function11111115, function11111117, textStyleFromToken2, j1111114, j1111115, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111116, function11111115, function11111117, textStyleFromToken2, j1111114, j1111115, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i111111 | (i111112 & 112) | (i111112 & 896) | (i111112 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function11111114;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier12 = modifier2;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111115 = function5;
                    final long j1111114 = color;
                    final long j1111115 = j5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i111113) {
                            androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier12, function11111115, function8, z3, shape3, j1111114, j6, j7, j1111115, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            if ((i & 24576) != 0) {
                i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    color = j;
                    if (composerStartRestartGroup.changed(color)) {
                    }
                    i3 |= i14;
                } else {
                    color = j;
                }
                i3 |= i14;
            } else {
                color = j;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i11 = 524288;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i10 = 4194304;
                } else {
                    i10 = 4194304;
                }
                i3 |= i10;
            }
            if ((100663296 & i) == 0) {
                dismissActionContentColor = j4;
                if ((i2 & 256) == 0) {
                    i9 = 33554432;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            } else {
                dismissActionContentColor = j4;
            }
            if ((i2 & 512) != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i8 = 536870912;
                    } else {
                        i8 = 268435456;
                    }
                    i3 |= i8;
                }
                if ((i3 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111116 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111117 = function7;
                    final long j1111116 = actionContentColor;
                    final long j1111117 = dismissActionContentColor;
                    final boolean z113 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111118 = function7;
                    int i111113 = (i3 & 14) | 12779520;
                    int i111114 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i111115) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i111115 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i111115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111119 = function11111116;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111110 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111 = function11111117;
                                final long j1111118 = j1111116;
                                final long j1111119 = j1111117;
                                final boolean z114 = z113;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i111116) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i111116 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i111116, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function11111119 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111110, null, function111111111, textStyleFromToken2, j1111118, j1111119, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z114) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function111111110, function11111119, function111111111, textStyleFromToken2, j1111118, j1111119, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111110, function11111119, function111111111, textStyleFromToken2, j1111118, j1111119, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i111113 | (i111114 & 112) | (i111114 & 896) | (i111114 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function11111118;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111119 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111110 = function7;
                    final long j1111118 = actionContentColor;
                    final long j1111119 = dismissActionContentColor;
                    final boolean z114 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111 = function7;
                    int i111115 = (i3 & 14) | 12779520;
                    int i111116 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i111117) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i111117 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i111117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111112 = function11111119;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111113 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111114 = function111111110;
                                final long j11111110 = j1111118;
                                final long j11111111 = j1111119;
                                final boolean z115 = z114;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i111118) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i111118 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i111118, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function111111112 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111113, null, function111111114, textStyleFromToken2, j11111110, j11111111, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z115) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function111111113, function111111112, function111111114, textStyleFromToken2, j11111110, j11111111, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111113, function111111112, function111111114, textStyleFromToken2, j11111110, j11111111, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i111115 | (i111116 & 112) | (i111116 & 896) | (i111116 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function111111111;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier13 = modifier2;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111112 = function5;
                    final long j11111110 = color;
                    final long j11111111 = j5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i111117) {
                            androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier13, function111111112, function8, z3, shape3, j11111110, j6, j7, j11111111, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 805306368;
            if ((i3 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111113 = function5;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111114 = function7;
                final long j11111112 = actionContentColor;
                final long j11111113 = dismissActionContentColor;
                final boolean z115 = z2;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111115 = function7;
                int i111117 = (i3 & 14) | 12779520;
                int i111118 = i3 >> 9;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i111119) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                        if ((i111119 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i111119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                            final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111116 = function111111113;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111117 = function4;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111118 = function111111114;
                            final long j11111114 = j11111112;
                            final long j11111115 = j11111113;
                            final boolean z116 = z115;
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i1111110) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                    if ((i1111110 & 3) != 2 || !composer3.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1111110, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                        }
                                        if (function111111116 == null) {
                                            composer3.startReplaceableGroup(-2104362406);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111117, null, function111111118, textStyleFromToken2, j11111114, j11111115, composer3, 48);
                                            composer3.endReplaceableGroup();
                                        } else if (z116) {
                                            composer3.startReplaceableGroup(-2104362092);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                            androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function111111117, function111111116, function111111118, textStyleFromToken2, j11111114, j11111115, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-2104361812);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111117, function111111116, function111111118, textStyleFromToken2, j11111114, j11111115, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, i111117 | (i111118 & 112) | (i111118 & 896) | (i111118 & 7168), 80);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function111111115;
                modifier2 = companion;
                z3 = z2;
                shape3 = shape2;
                j5 = dismissActionContentColor;
                j6 = contentColor;
                j7 = actionContentColor;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111116 = function5;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111117 = function7;
                final long j11111114 = actionContentColor;
                final long j11111115 = dismissActionContentColor;
                final boolean z116 = z2;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111118 = function7;
                int i111119 = (i3 & 14) | 12779520;
                int i1111110 = i3 >> 9;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i1111111) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                        if ((i1111111 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1111111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                            final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111119 = function111111116;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111110 = function4;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111111 = function111111117;
                            final long j11111116 = j11111114;
                            final long j11111117 = j11111115;
                            final boolean z117 = z116;
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i1111112) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                    if ((i1111112 & 3) != 2 || !composer3.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1111112, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                        }
                                        if (function111111119 == null) {
                                            composer3.startReplaceableGroup(-2104362406);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111111110, null, function1111111111, textStyleFromToken2, j11111116, j11111117, composer3, 48);
                                            composer3.endReplaceableGroup();
                                        } else if (z117) {
                                            composer3.startReplaceableGroup(-2104362092);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                            androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function1111111110, function111111119, function1111111111, textStyleFromToken2, j11111116, j11111117, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-2104361812);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111111110, function111111119, function1111111111, textStyleFromToken2, j11111116, j11111117, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, i111119 | (i1111110 & 112) | (i1111110 & 896) | (i1111110 & 7168), 80);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function111111118;
                modifier2 = companion;
                z3 = z2;
                shape3 = shape2;
                j5 = dismissActionContentColor;
                j6 = contentColor;
                j7 = actionContentColor;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier14 = modifier2;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111119 = function5;
                final long j11111116 = color;
                final long j11111117 = j5;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i1111111) {
                        androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier14, function111111119, function8, z3, shape3, j11111116, j6, j7, j11111117, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        function6 = function3;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) != 0) {
                i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    color = j;
                    if (composerStartRestartGroup.changed(color)) {
                    }
                    i3 |= i14;
                } else {
                    color = j;
                }
                i3 |= i14;
            } else {
                color = j;
            }
            if ((i & 1572864) != 0) {
                if ((i2 & 64) == 0) {
                    i11 = 524288;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i10 = 4194304;
                } else {
                    i10 = 4194304;
                }
                i3 |= i10;
            }
            if ((100663296 & i) == 0) {
                dismissActionContentColor = j4;
                if ((i2 & 256) == 0) {
                    i9 = 33554432;
                } else {
                    i9 = 33554432;
                }
                i3 |= i9;
            } else {
                dismissActionContentColor = j4;
            }
            if ((i2 & 512) != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i8 = 536870912;
                    } else {
                        i8 = 268435456;
                    }
                    i3 |= i8;
                }
                if ((i3 & 306783379) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111110 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111111 = function7;
                    final long j11111118 = actionContentColor;
                    final long j11111119 = dismissActionContentColor;
                    final boolean z117 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111112 = function7;
                    int i1111111 = (i3 & 14) | 12779520;
                    int i1111112 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1111113) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i1111113 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1111113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111113 = function1111111110;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111114 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111115 = function1111111111;
                                final long j111111110 = j11111118;
                                final long j111111111 = j11111119;
                                final boolean z118 = z117;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i1111114) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i1111114 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1111114, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function1111111113 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111111114, null, function1111111115, textStyleFromToken2, j111111110, j111111111, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z118) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function1111111114, function1111111113, function1111111115, textStyleFromToken2, j111111110, j111111111, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111111114, function1111111113, function1111111115, textStyleFromToken2, j111111110, j111111111, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i1111111 | (i1111112 & 112) | (i1111112 & 896) | (i1111112 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function1111111112;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 == 0) {
                        }
                        if (i6 != 0) {
                            z2 = false;
                        } else {
                            z2 = z;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            shape2 = shape;
                        }
                        if ((i2 & 32) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            contentColor = j2;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j3;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111113 = function5;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111114 = function7;
                    final long j111111110 = actionContentColor;
                    final long j111111111 = dismissActionContentColor;
                    final boolean z118 = z2;
                    kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111115 = function7;
                    int i1111113 = (i3 & 14) | 12779520;
                    int i1111114 = i3 >> 9;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1111115) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                            if ((i1111115 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1111115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                                final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111116 = function1111111113;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111117 = function4;
                                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111118 = function1111111114;
                                final long j111111112 = j111111110;
                                final long j111111113 = j111111111;
                                final boolean z119 = z118;
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i1111116) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                        if ((i1111116 & 3) != 2 || !composer3.getSkipping()) {
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1111116, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                            }
                                            if (function1111111116 == null) {
                                                composer3.startReplaceableGroup(-2104362406);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111111117, null, function1111111118, textStyleFromToken2, j111111112, j111111113, composer3, 48);
                                                composer3.endReplaceableGroup();
                                            } else if (z119) {
                                                composer3.startReplaceableGroup(-2104362092);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                                androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function1111111117, function1111111116, function1111111118, textStyleFromToken2, j111111112, j111111113, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            } else {
                                                composer3.startReplaceableGroup(-2104361812);
                                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                                androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function1111111117, function1111111116, function1111111118, textStyleFromToken2, j111111112, j111111113, composer3, 0);
                                                composer3.endReplaceableGroup();
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        composer3.skipToGroupEnd();
                                    }
                                }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, i1111113 | (i1111114 & 112) | (i1111114 & 896) | (i1111114 & 7168), 80);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function1111111115;
                    modifier2 = companion;
                    z3 = z2;
                    shape3 = shape2;
                    j5 = dismissActionContentColor;
                    j6 = contentColor;
                    j7 = actionContentColor;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier15 = modifier2;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111116 = function5;
                    final long j111111112 = color;
                    final long j111111113 = j5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1111115) {
                            androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier15, function1111111116, function8, z3, shape3, j111111112, j6, j7, j111111113, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 805306368;
            if ((i3 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111117 = function5;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111118 = function7;
                final long j111111114 = actionContentColor;
                final long j111111115 = dismissActionContentColor;
                final boolean z119 = z2;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111111119 = function7;
                int i1111115 = (i3 & 14) | 12779520;
                int i1111116 = i3 >> 9;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i1111117) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                        if ((i1111117 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1111117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                            final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111110 = function1111111117;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111111 = function4;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111112 = function1111111118;
                            final long j111111116 = j111111114;
                            final long j111111117 = j111111115;
                            final boolean z1110 = z119;
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i1111118) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                    if ((i1111118 & 3) != 2 || !composer3.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i1111118, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                        }
                                        if (function11111111110 == null) {
                                            composer3.startReplaceableGroup(-2104362406);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111111111, null, function11111111112, textStyleFromToken2, j111111116, j111111117, composer3, 48);
                                            composer3.endReplaceableGroup();
                                        } else if (z1110) {
                                            composer3.startReplaceableGroup(-2104362092);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                            androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function11111111111, function11111111110, function11111111112, textStyleFromToken2, j111111116, j111111117, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-2104361812);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111111111, function11111111110, function11111111112, textStyleFromToken2, j111111116, j111111117, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, i1111115 | (i1111116 & 112) | (i1111116 & 896) | (i1111116 & 7168), 80);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function1111111119;
                modifier2 = companion;
                z3 = z2;
                shape3 = shape2;
                j5 = dismissActionContentColor;
                j6 = contentColor;
                j7 = actionContentColor;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111110 = function5;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111111 = function7;
                final long j111111116 = actionContentColor;
                final long j111111117 = dismissActionContentColor;
                final boolean z1110 = z2;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111112 = function7;
                int i1111117 = (i3 & 14) | 12779520;
                int i1111118 = i3 >> 9;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i1111119) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                        if ((i1111119 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i1111119, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                            final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111113 = function11111111110;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111114 = function4;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111115 = function11111111111;
                            final long j111111118 = j111111116;
                            final long j111111119 = j111111117;
                            final boolean z1111 = z1110;
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i11111110) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                    if ((i11111110 & 3) != 2 || !composer3.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11111110, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                        }
                                        if (function11111111113 == null) {
                                            composer3.startReplaceableGroup(-2104362406);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111111114, null, function11111111115, textStyleFromToken2, j111111118, j111111119, composer3, 48);
                                            composer3.endReplaceableGroup();
                                        } else if (z1111) {
                                            composer3.startReplaceableGroup(-2104362092);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                            androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function11111111114, function11111111113, function11111111115, textStyleFromToken2, j111111118, j111111119, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-2104361812);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111111114, function11111111113, function11111111115, textStyleFromToken2, j111111118, j111111119, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, i1111117 | (i1111118 & 112) | (i1111118 & 896) | (i1111118 & 7168), 80);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function11111111112;
                modifier2 = companion;
                z3 = z2;
                shape3 = shape2;
                j5 = dismissActionContentColor;
                j6 = contentColor;
                j7 = actionContentColor;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier16 = modifier2;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111113 = function5;
                final long j111111118 = color;
                final long j111111119 = j5;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i1111119) {
                        androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier16, function11111111113, function8, z3, shape3, j111111118, j6, j7, j111111119, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        if ((i & 24576) != 0) {
            i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                color = j;
                if (composerStartRestartGroup.changed(color)) {
                }
                i3 |= i14;
            } else {
                color = j;
            }
            i3 |= i14;
        } else {
            color = j;
        }
        if ((i & 1572864) != 0) {
            if ((i2 & 64) == 0) {
                i11 = 524288;
            } else {
                i11 = 524288;
            }
            i3 |= i11;
        }
        if ((i & 12582912) != 0) {
            if ((i2 & 128) == 0) {
                i10 = 4194304;
            } else {
                i10 = 4194304;
            }
            i3 |= i10;
        }
        if ((100663296 & i) == 0) {
            dismissActionContentColor = j4;
            if ((i2 & 256) == 0) {
                i9 = 33554432;
            } else {
                i9 = 33554432;
            }
            i3 |= i9;
        } else {
            dismissActionContentColor = j4;
        }
        if ((i2 & 512) != 0) {
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i8 = 536870912;
                } else {
                    i8 = 268435456;
                }
                i3 |= i8;
            }
            if ((i3 & 306783379) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111114 = function5;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111115 = function7;
                final long j1111111110 = actionContentColor;
                final long j1111111111 = dismissActionContentColor;
                final boolean z1111 = z2;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111116 = function7;
                int i1111119 = (i3 & 14) | 12779520;
                int i11111110 = i3 >> 9;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11111111) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                        if ((i11111111 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i11111111, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                            final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111117 = function11111111114;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111118 = function4;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111119 = function11111111115;
                            final long j1111111112 = j1111111110;
                            final long j1111111113 = j1111111111;
                            final boolean z1112 = z1111;
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i11111112) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                    if ((i11111112 & 3) != 2 || !composer3.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11111112, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                        }
                                        if (function11111111117 == null) {
                                            composer3.startReplaceableGroup(-2104362406);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111111118, null, function11111111119, textStyleFromToken2, j1111111112, j1111111113, composer3, 48);
                                            composer3.endReplaceableGroup();
                                        } else if (z1112) {
                                            composer3.startReplaceableGroup(-2104362092);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                            androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function11111111118, function11111111117, function11111111119, textStyleFromToken2, j1111111112, j1111111113, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-2104361812);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function11111111118, function11111111117, function11111111119, textStyleFromToken2, j1111111112, j1111111113, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, i1111119 | (i11111110 & 112) | (i11111110 & 896) | (i11111110 & 7168), 80);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function11111111116;
                modifier2 = companion;
                z3 = z2;
                shape3 = shape2;
                j5 = dismissActionContentColor;
                j6 = contentColor;
                j7 = actionContentColor;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                    }
                    if (i6 != 0) {
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        shape2 = shape;
                    }
                    if ((i2 & 32) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        contentColor = j2;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j3;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111117 = function5;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111118 = function7;
                final long j1111111112 = actionContentColor;
                final long j1111111113 = dismissActionContentColor;
                final boolean z1112 = z2;
                kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11111111119 = function7;
                int i11111111 = (i3 & 14) | 12779520;
                int i11111112 = i3 >> 9;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11111113) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                        if ((i11111113 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i11111113, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                            final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111110 = function11111111117;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111111 = function4;
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111112 = function11111111118;
                            final long j1111111114 = j1111111112;
                            final long j1111111115 = j1111111113;
                            final boolean z1113 = z1112;
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i11111114) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                    if ((i11111114 & 3) != 2 || !composer3.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11111114, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                        }
                                        if (function111111111110 == null) {
                                            composer3.startReplaceableGroup(-2104362406);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111111111, null, function111111111112, textStyleFromToken2, j1111111114, j1111111115, composer3, 48);
                                            composer3.endReplaceableGroup();
                                        } else if (z1113) {
                                            composer3.startReplaceableGroup(-2104362092);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                            androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function111111111111, function111111111110, function111111111112, textStyleFromToken2, j1111111114, j1111111115, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        } else {
                                            composer3.startReplaceableGroup(-2104361812);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                            androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111111111, function111111111110, function111111111112, textStyleFromToken2, j1111111114, j1111111115, composer3, 0);
                                            composer3.endReplaceableGroup();
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, i11111111 | (i11111112 & 112) | (i11111112 & 896) | (i11111112 & 7168), 80);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function11111111119;
                modifier2 = companion;
                z3 = z2;
                shape3 = shape2;
                j5 = dismissActionContentColor;
                j6 = contentColor;
                j7 = actionContentColor;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier17 = modifier2;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111110 = function5;
                final long j1111111114 = color;
                final long j1111111115 = j5;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11111113) {
                        androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier17, function111111111110, function8, z3, shape3, j1111111114, j6, j7, j1111111115, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 805306368;
        if ((i3 & 306783379) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i4 == 0) {
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if ((i2 & 16) != 0) {
                    shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -57345;
                } else {
                    shape2 = shape;
                }
                if ((i2 & 32) != 0) {
                    color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    contentColor = j2;
                }
                if ((i2 & 128) != 0) {
                    actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    actionContentColor = j3;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                }
            } else {
                if (i12 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i4 == 0) {
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if ((i2 & 16) != 0) {
                    shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -57345;
                } else {
                    shape2 = shape;
                }
                if ((i2 & 32) != 0) {
                    color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    contentColor = j2;
                }
                if ((i2 & 128) != 0) {
                    actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    actionContentColor = j3;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
            }
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111111 = function5;
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111112 = function7;
            final long j1111111116 = actionContentColor;
            final long j1111111117 = dismissActionContentColor;
            final boolean z1113 = z2;
            kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111113 = function7;
            int i11111113 = (i3 & 14) | 12779520;
            int i11111114 = i3 >> 9;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i11111115) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                    if ((i11111115 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i11111115, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                        }
                        androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                        final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                        androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111114 = function111111111111;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111115 = function4;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111116 = function111111111112;
                        final long j1111111118 = j1111111116;
                        final long j1111111119 = j1111111117;
                        final boolean z1114 = z1113;
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i11111116) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                if ((i11111116 & 3) != 2 || !composer3.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11111116, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                    }
                                    if (function111111111114 == null) {
                                        composer3.startReplaceableGroup(-2104362406);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                        androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111111115, null, function111111111116, textStyleFromToken2, j1111111118, j1111111119, composer3, 48);
                                        composer3.endReplaceableGroup();
                                    } else if (z1114) {
                                        composer3.startReplaceableGroup(-2104362092);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                        androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function111111111115, function111111111114, function111111111116, textStyleFromToken2, j1111111118, j1111111119, composer3, 0);
                                        composer3.endReplaceableGroup();
                                    } else {
                                        composer3.startReplaceableGroup(-2104361812);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                        androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111111115, function111111111114, function111111111116, textStyleFromToken2, j1111111118, j1111111119, composer3, 0);
                                        composer3.endReplaceableGroup();
                                    }
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, i11111113 | (i11111114 & 112) | (i11111114 & 896) | (i11111114 & 7168), 80);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            function8 = function111111111113;
            modifier2 = companion;
            z3 = z2;
            shape3 = shape2;
            j5 = dismissActionContentColor;
            j6 = contentColor;
            j7 = actionContentColor;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i4 == 0) {
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if ((i2 & 16) != 0) {
                    shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -57345;
                } else {
                    shape2 = shape;
                }
                if ((i2 & 32) != 0) {
                    color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    contentColor = j2;
                }
                if ((i2 & 128) != 0) {
                    actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    actionContentColor = j3;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                }
            } else {
                if (i12 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i4 == 0) {
                }
                if (i6 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if ((i2 & 16) != 0) {
                    shape2 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -57345;
                } else {
                    shape2 = shape;
                }
                if ((i2 & 32) != 0) {
                    color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    contentColor = j2;
                }
                if ((i2 & 128) != 0) {
                    actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    actionContentColor = j3;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1235788955, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:107)");
            }
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111114 = function5;
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111115 = function7;
            final long j1111111118 = actionContentColor;
            final long j1111111119 = dismissActionContentColor;
            final boolean z1114 = z2;
            kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111116 = function7;
            int i11111115 = (i3 & 14) | 12779520;
            int i11111116 = i3 >> 9;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, shape2, color, contentColor, 0.0f, androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2863getContainerElevationD9Ej5fM(), null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1829663446, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i11111117) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C115@5480L10,116@5580L10,117@5645L1013:Snackbar.kt#uh7d8r");
                    if ((i11111117 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1829663446, i11111117, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:115)");
                        }
                        androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getSupportingTextFont());
                        final androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.getActionLabelTextFont());
                        androidx.compose.runtime.ProvidedValue<androidx.compose.ui.text.TextStyle> providedValueProvides = androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken);
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111117 = function111111111114;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111118 = function4;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111119 = function111111111115;
                        final long j11111111110 = j1111111118;
                        final long j11111111111 = j1111111119;
                        final boolean z1115 = z1114;
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(providedValueProvides, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 835891690, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i11111118) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:Snackbar.kt#uh7d8r");
                                if ((i11111118 & 3) != 2 || !composer3.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(835891690, i11111118, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:118)");
                                    }
                                    if (function111111111117 == null) {
                                        composer3.startReplaceableGroup(-2104362406);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "119@5760L278");
                                        androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111111118, null, function111111111119, textStyleFromToken2, j11111111110, j11111111111, composer3, 48);
                                        composer3.endReplaceableGroup();
                                    } else if (z1115) {
                                        composer3.startReplaceableGroup(-2104362092);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "127@6074L255");
                                        androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function111111111118, function111111111117, function111111111119, textStyleFromToken2, j11111111110, j11111111111, composer3, 0);
                                        composer3.endReplaceableGroup();
                                    } else {
                                        composer3.startReplaceableGroup(-2104361812);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "135@6354L280");
                                        androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function111111111118, function111111111117, function111111111119, textStyleFromToken2, j11111111110, j11111111111, composer3, 0);
                                        composer3.endReplaceableGroup();
                                    }
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        }), composer2, androidx.compose.runtime.ProvidedValue.$stable | 48);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, i11111115 | (i11111116 & 112) | (i11111116 & 896) | (i11111116 & 7168), 80);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            function8 = function111111111116;
            modifier2 = companion;
            z3 = z2;
            shape3 = shape2;
            j5 = dismissActionContentColor;
            j6 = contentColor;
            j7 = actionContentColor;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier18 = modifier2;
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111111111117 = function5;
            final long j11111111110 = color;
            final long j11111111111 = j5;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i11111117) {
                    androidx.compose.material3.SnackbarKt.m1958SnackbareQBnUkQ(modifier18, function111111111117, function8, z3, shape3, j11111111110, j6, j7, j11111111111, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0126  */
    /* JADX WARN: Code duplicated, block: B:106:0x013c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0177  */
    /* JADX WARN: Code duplicated, block: B:130:0x017c  */
    /* JADX WARN: Code duplicated, block: B:132:0x017f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0181  */
    /* JADX WARN: Code duplicated, block: B:136:0x0187  */
    /* JADX WARN: Code duplicated, block: B:137:0x0190  */
    /* JADX WARN: Code duplicated, block: B:140:0x0195  */
    /* JADX WARN: Code duplicated, block: B:141:0x019e  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:145:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:157:0x01df  */
    /* JADX WARN: Code duplicated, block: B:160:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:164:0x0215  */
    /* JADX WARN: Code duplicated, block: B:167:0x0226  */
    /* JADX WARN: Code duplicated, block: B:168:0x0237  */
    /* JADX WARN: Code duplicated, block: B:171:0x028b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0299  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:95:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103  */
    /* JADX INFO: renamed from: Snackbar-sDKtq54, reason: not valid java name */
    public static final void m1959SnackbarsDKtq54(final androidx.compose.material3.SnackbarData snackbarData, androidx.compose.ui.Modifier modifier, boolean z, androidx.compose.ui.graphics.Shape shape, long j, long j2, long j3, long j4, long j5, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        androidx.compose.ui.graphics.Shape shape2;
        long j6;
        long j7;
        androidx.compose.ui.Modifier.Companion companion;
        boolean z3;
        androidx.compose.ui.graphics.Shape shape3;
        long color;
        long contentColor;
        final long actionColor;
        long actionContentColor;
        long dismissActionContentColor;
        long j8;
        final java.lang.String actionLabel;
        final androidx.compose.material3.SnackbarData snackbarData2;
        boolean z4;
        androidx.compose.runtime.internal.ComposableLambda composableLambda;
        androidx.compose.runtime.internal.ComposableLambda composableLambda2;
        long j9;
        final boolean z5;
        final androidx.compose.ui.graphics.Shape shape4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i6;
        int i7;
        int i8;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(274621471);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Snackbar)P(8,6,2,7,3:c#ui.graphics.Color,4:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color,5:c#ui.graphics.Color)203@9555L5,204@9607L5,205@9657L12,206@9713L11,207@9775L18,208@9851L25,238@10864L456:Snackbar.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(snackbarData) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        shape2 = shape;
                        int i10 = composerStartRestartGroup.changed(shape2) ? 2048 : 1024;
                        i3 |= i10;
                    } else {
                        shape2 = shape;
                    }
                    i3 |= i10;
                } else {
                    shape2 = shape;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        j6 = j;
                        int i11 = composerStartRestartGroup.changed(j6) ? 16384 : 8192;
                        i3 |= i11;
                    } else {
                        j6 = j;
                    }
                    i3 |= i11;
                } else {
                    j6 = j;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        j7 = j2;
                        int i12 = composerStartRestartGroup.changed(j7) ? 131072 : 65536;
                        i3 |= i12;
                    } else {
                        j7 = j2;
                    }
                    i3 |= i12;
                } else {
                    j7 = j2;
                }
                if ((1572864 & i) != 0) {
                    if ((i2 & 64) == 0 || !composerStartRestartGroup.changed(j3)) {
                        i8 = 524288;
                    } else {
                        i8 = 1048576;
                    }
                    i3 |= i8;
                }
                if ((i & 12582912) != 0) {
                    if ((i2 & 128) == 0 || !composerStartRestartGroup.changed(j4)) {
                        i7 = 4194304;
                    } else {
                        i7 = 8388608;
                    }
                    i3 |= i7;
                }
                if ((100663296 & i) != 0) {
                    if ((i2 & 256) == 0 || !composerStartRestartGroup.changed(j5)) {
                        i6 = 33554432;
                    } else {
                        i6 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    }
                    i3 |= i6;
                }
                if ((38347923 & i3) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i9 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 8) != 0) {
                            shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -7169;
                        } else {
                            shape3 = shape2;
                        }
                        if ((i2 & 16) != 0) {
                            color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        } else {
                            color = j6;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        } else {
                            contentColor = j7;
                        }
                        if ((i2 & 64) != 0) {
                            actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            actionColor = j3;
                        }
                        if ((i2 & 128) != 0) {
                            actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            actionContentColor = j4;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                            j8 = actionContentColor;
                            dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                        } else {
                            dismissActionContentColor = j5;
                            j8 = actionContentColor;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            i3 &= -3670017;
                        }
                        if ((i2 & 128) != 0) {
                            i3 &= -29360129;
                        }
                        if ((i2 & 256) != 0) {
                            i3 &= -234881025;
                        }
                        j8 = j4;
                        dismissActionContentColor = j5;
                        companion = modifier2;
                        z3 = z2;
                        shape3 = shape2;
                        color = j6;
                        contentColor = j7;
                        actionColor = j3;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(274621471, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:209)");
                    }
                    actionLabel = snackbarData.getVisuals().getActionLabel();
                    if (actionLabel != null) {
                        snackbarData2 = snackbarData;
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function2 = new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i13) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C214@10104L44,215@10176L32,213@10052L219:Snackbar.kt#uh7d8r");
                                if ((i13 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1378313599, i13, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:213)");
                                    }
                                    androidx.compose.material3.ButtonColors buttonColorsM1342textButtonColorsro_MJ88 = androidx.compose.material3.ButtonDefaults.INSTANCE.m1342textButtonColorsro_MJ88(0L, actionColor, 0L, 0L, composer2, 24576, 13);
                                    composer2.startReplaceableGroup(-2057496839);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                    boolean zChanged = composer2.changed(snackbarData2);
                                    final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                    java.lang.Object objRememberedValue = composer2.rememberedValue();
                                    if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                                invoke2();
                                                return kotlin.Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                snackbarData3.performAction();
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue);
                                    }
                                    composer2.endReplaceableGroup();
                                    final java.lang.String str = actionLabel;
                                    androidx.compose.material3.ButtonKt.TextButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, buttonColorsM1342textButtonColorsro_MJ88, null, null, null, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 521110564, true, new kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(3);
                                        }

                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                            invoke(rowScope, composer3, num.intValue());
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        public final void invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, int i14) {
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C216@10238L17:Snackbar.kt#uh7d8r");
                                            if ((i14 & 17) == 16 && composer3.getSkipping()) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventStart(521110564, i14, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:216)");
                                            }
                                            androidx.compose.material3.TextKt.m2190Text4IGK_g(str, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer3, 0, 0, 131070);
                                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }), composer2, 805306368, 494);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        };
                        z4 = true;
                        composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1378313599, true, function2);
                    } else {
                        snackbarData2 = snackbarData;
                        z4 = true;
                        composableLambda = null;
                    }
                    if (snackbarData.getVisuals().getWithDismissAction()) {
                        composableLambda2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1812633777, z4, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i13) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C226@10513L26,225@10471L330:Snackbar.kt#uh7d8r");
                                if ((i13 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1812633777, i13, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:225)");
                                    }
                                    composer2.startReplaceableGroup(-2057496502);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                    boolean zChanged = composer2.changed(snackbarData2);
                                    final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                    java.lang.Object objRememberedValue = composer2.rememberedValue();
                                    if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                                invoke2();
                                                return kotlin.Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2() {
                                                snackbarData3.dismiss();
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue);
                                    }
                                    composer2.endReplaceableGroup();
                                    androidx.compose.material3.IconButtonKt.IconButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, null, androidx.compose.material3.ComposableSingletons$SnackbarKt.INSTANCE.m1499getLambda1$material3_release(), composer2, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        });
                    } else {
                        composableLambda2 = null;
                    }
                    int i13 = i3 << 3;
                    m1958SnackbareQBnUkQ(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(companion, androidx.compose.ui.unit.Dp.m5795constructorimpl(12)), composableLambda, composableLambda2, z3, shape3, color, contentColor, j8, dismissActionContentColor, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1266389126, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i14) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C248@11278L34:Snackbar.kt#uh7d8r");
                            if ((i14 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1266389126, i14, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:248)");
                            }
                            androidx.compose.material3.TextKt.m2190Text4IGK_g(snackbarData2.getVisuals().getMessage(), (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composerStartRestartGroup, (i13 & 3670016) | (i13 & 7168) | 805306368 | (57344 & i13) | (458752 & i13) | (29360128 & i3) | (i3 & 234881024), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    j9 = actionColor;
                    z5 = z3;
                    shape4 = shape3;
                    modifier2 = companion;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    j8 = j4;
                    dismissActionContentColor = j5;
                    z5 = z2;
                    shape4 = shape2;
                    color = j6;
                    contentColor = j7;
                    j9 = j3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = modifier2;
                    final long j10 = color;
                    final long j11 = contentColor;
                    final long j12 = j9;
                    final long j13 = j8;
                    final long j14 = dismissActionContentColor;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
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
                            androidx.compose.material3.SnackbarKt.m1959SnackbarsDKtq54(snackbarData, modifier3, z5, shape4, j10, j11, j12, j13, j14, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            z2 = z;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i10;
                } else {
                    shape2 = shape;
                }
                i3 |= i10;
            } else {
                shape2 = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    j6 = j;
                    if (composerStartRestartGroup.changed(j6)) {
                    }
                    i3 |= i11;
                } else {
                    j6 = j;
                }
                i3 |= i11;
            } else {
                j6 = j;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    j7 = j2;
                    if (composerStartRestartGroup.changed(j7)) {
                    }
                    i3 |= i12;
                } else {
                    j7 = j2;
                }
                i3 |= i12;
            } else {
                j7 = j2;
            }
            if ((1572864 & i) != 0) {
                if ((i2 & 64) == 0) {
                    i8 = 524288;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i7 = 4194304;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            if ((100663296 & i) != 0) {
                if ((i2 & 256) == 0) {
                    i6 = 33554432;
                } else {
                    i6 = 33554432;
                }
                i3 |= i6;
            }
            if ((38347923 & i3) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        color = j6;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        contentColor = j7;
                    }
                    if ((i2 & 64) != 0) {
                        actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        actionColor = j3;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j4;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        j8 = actionContentColor;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    } else {
                        dismissActionContentColor = j5;
                        j8 = actionContentColor;
                    }
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        color = j6;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        contentColor = j7;
                    }
                    if ((i2 & 64) != 0) {
                        actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        actionColor = j3;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j4;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        j8 = actionContentColor;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    } else {
                        dismissActionContentColor = j5;
                        j8 = actionContentColor;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(274621471, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:209)");
                }
                actionLabel = snackbarData.getVisuals().getActionLabel();
                if (actionLabel != null) {
                    snackbarData2 = snackbarData;
                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3 = new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C214@10104L44,215@10176L32,213@10052L219:Snackbar.kt#uh7d8r");
                            if ((i14 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1378313599, i14, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:213)");
                                }
                                androidx.compose.material3.ButtonColors buttonColorsM1342textButtonColorsro_MJ88 = androidx.compose.material3.ButtonDefaults.INSTANCE.m1342textButtonColorsro_MJ88(0L, actionColor, 0L, 0L, composer2, 24576, 13);
                                composer2.startReplaceableGroup(-2057496839);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData2);
                                final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                java.lang.Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                            invoke2();
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            snackbarData3.performAction();
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                final java.lang.String str = actionLabel;
                                androidx.compose.material3.ButtonKt.TextButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, buttonColorsM1342textButtonColorsro_MJ88, null, null, null, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 521110564, true, new kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(rowScope, composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, int i15) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C216@10238L17:Snackbar.kt#uh7d8r");
                                        if ((i15 & 17) == 16 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(521110564, i15, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:216)");
                                        }
                                        androidx.compose.material3.TextKt.m2190Text4IGK_g(str, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer3, 0, 0, 131070);
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composer2, 805306368, 494);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    };
                    z4 = true;
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1378313599, true, function3);
                } else {
                    snackbarData2 = snackbarData;
                    z4 = true;
                    composableLambda = null;
                }
                if (snackbarData.getVisuals().getWithDismissAction()) {
                    composableLambda2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1812633777, z4, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i14) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C226@10513L26,225@10471L330:Snackbar.kt#uh7d8r");
                            if ((i14 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1812633777, i14, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:225)");
                                }
                                composer2.startReplaceableGroup(-2057496502);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData2);
                                final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                java.lang.Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                            invoke2();
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            snackbarData3.dismiss();
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.material3.IconButtonKt.IconButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, null, androidx.compose.material3.ComposableSingletons$SnackbarKt.INSTANCE.m1499getLambda1$material3_release(), composer2, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                } else {
                    composableLambda2 = null;
                }
                int i14 = i3 << 3;
                m1958SnackbareQBnUkQ(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(companion, androidx.compose.ui.unit.Dp.m5795constructorimpl(12)), composableLambda, composableLambda2, z3, shape3, color, contentColor, j8, dismissActionContentColor, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1266389126, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C248@11278L34:Snackbar.kt#uh7d8r");
                        if ((i15 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1266389126, i15, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:248)");
                        }
                        androidx.compose.material3.TextKt.m2190Text4IGK_g(snackbarData2.getVisuals().getMessage(), (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composerStartRestartGroup, (i14 & 3670016) | (i14 & 7168) | 805306368 | (57344 & i14) | (458752 & i14) | (29360128 & i3) | (i3 & 234881024), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                j9 = actionColor;
                z5 = z3;
                shape4 = shape3;
                modifier2 = companion;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        color = j6;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        contentColor = j7;
                    }
                    if ((i2 & 64) != 0) {
                        actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        actionColor = j3;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j4;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        j8 = actionContentColor;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    } else {
                        dismissActionContentColor = j5;
                        j8 = actionContentColor;
                    }
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        color = j6;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        contentColor = j7;
                    }
                    if ((i2 & 64) != 0) {
                        actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        actionColor = j3;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j4;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        j8 = actionContentColor;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    } else {
                        dismissActionContentColor = j5;
                        j8 = actionContentColor;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(274621471, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:209)");
                }
                actionLabel = snackbarData.getVisuals().getActionLabel();
                if (actionLabel != null) {
                    snackbarData2 = snackbarData;
                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C214@10104L44,215@10176L32,213@10052L219:Snackbar.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1378313599, i15, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:213)");
                                }
                                androidx.compose.material3.ButtonColors buttonColorsM1342textButtonColorsro_MJ88 = androidx.compose.material3.ButtonDefaults.INSTANCE.m1342textButtonColorsro_MJ88(0L, actionColor, 0L, 0L, composer2, 24576, 13);
                                composer2.startReplaceableGroup(-2057496839);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData2);
                                final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                java.lang.Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                            invoke2();
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            snackbarData3.performAction();
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                final java.lang.String str = actionLabel;
                                androidx.compose.material3.ButtonKt.TextButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, buttonColorsM1342textButtonColorsro_MJ88, null, null, null, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 521110564, true, new kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(rowScope, composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, int i16) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C216@10238L17:Snackbar.kt#uh7d8r");
                                        if ((i16 & 17) == 16 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(521110564, i16, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:216)");
                                        }
                                        androidx.compose.material3.TextKt.m2190Text4IGK_g(str, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer3, 0, 0, 131070);
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composer2, 805306368, 494);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    };
                    z4 = true;
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1378313599, true, function4);
                } else {
                    snackbarData2 = snackbarData;
                    z4 = true;
                    composableLambda = null;
                }
                if (snackbarData.getVisuals().getWithDismissAction()) {
                    composableLambda2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1812633777, z4, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C226@10513L26,225@10471L330:Snackbar.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1812633777, i15, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:225)");
                                }
                                composer2.startReplaceableGroup(-2057496502);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData2);
                                final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                java.lang.Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                            invoke2();
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            snackbarData3.dismiss();
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.material3.IconButtonKt.IconButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, null, androidx.compose.material3.ComposableSingletons$SnackbarKt.INSTANCE.m1499getLambda1$material3_release(), composer2, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                } else {
                    composableLambda2 = null;
                }
                int i15 = i3 << 3;
                m1958SnackbareQBnUkQ(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(companion, androidx.compose.ui.unit.Dp.m5795constructorimpl(12)), composableLambda, composableLambda2, z3, shape3, color, contentColor, j8, dismissActionContentColor, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1266389126, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i16) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C248@11278L34:Snackbar.kt#uh7d8r");
                        if ((i16 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1266389126, i16, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:248)");
                        }
                        androidx.compose.material3.TextKt.m2190Text4IGK_g(snackbarData2.getVisuals().getMessage(), (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composerStartRestartGroup, (i15 & 3670016) | (i15 & 7168) | 805306368 | (57344 & i15) | (458752 & i15) | (29360128 & i3) | (i3 & 234881024), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                j9 = actionColor;
                z5 = z3;
                shape4 = shape3;
                modifier2 = companion;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier4 = modifier2;
                final long j15 = color;
                final long j16 = contentColor;
                final long j17 = j9;
                final long j18 = j8;
                final long j19 = dismissActionContentColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i16) {
                        androidx.compose.material3.SnackbarKt.m1959SnackbarsDKtq54(snackbarData, modifier4, z5, shape4, j15, j16, j17, j18, j19, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i10;
                } else {
                    shape2 = shape;
                }
                i3 |= i10;
            } else {
                shape2 = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    j6 = j;
                    if (composerStartRestartGroup.changed(j6)) {
                    }
                    i3 |= i11;
                } else {
                    j6 = j;
                }
                i3 |= i11;
            } else {
                j6 = j;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    j7 = j2;
                    if (composerStartRestartGroup.changed(j7)) {
                    }
                    i3 |= i12;
                } else {
                    j7 = j2;
                }
                i3 |= i12;
            } else {
                j7 = j2;
            }
            if ((1572864 & i) != 0) {
                if ((i2 & 64) == 0) {
                    i8 = 524288;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((i & 12582912) != 0) {
                if ((i2 & 128) == 0) {
                    i7 = 4194304;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            if ((100663296 & i) != 0) {
                if ((i2 & 256) == 0) {
                    i6 = 33554432;
                } else {
                    i6 = 33554432;
                }
                i3 |= i6;
            }
            if ((38347923 & i3) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        color = j6;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        contentColor = j7;
                    }
                    if ((i2 & 64) != 0) {
                        actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        actionColor = j3;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j4;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        j8 = actionContentColor;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    } else {
                        dismissActionContentColor = j5;
                        j8 = actionContentColor;
                    }
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        color = j6;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        contentColor = j7;
                    }
                    if ((i2 & 64) != 0) {
                        actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        actionColor = j3;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j4;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        j8 = actionContentColor;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    } else {
                        dismissActionContentColor = j5;
                        j8 = actionContentColor;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(274621471, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:209)");
                }
                actionLabel = snackbarData.getVisuals().getActionLabel();
                if (actionLabel != null) {
                    snackbarData2 = snackbarData;
                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function5 = new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i16) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C214@10104L44,215@10176L32,213@10052L219:Snackbar.kt#uh7d8r");
                            if ((i16 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1378313599, i16, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:213)");
                                }
                                androidx.compose.material3.ButtonColors buttonColorsM1342textButtonColorsro_MJ88 = androidx.compose.material3.ButtonDefaults.INSTANCE.m1342textButtonColorsro_MJ88(0L, actionColor, 0L, 0L, composer2, 24576, 13);
                                composer2.startReplaceableGroup(-2057496839);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData2);
                                final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                java.lang.Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                            invoke2();
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            snackbarData3.performAction();
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                final java.lang.String str = actionLabel;
                                androidx.compose.material3.ButtonKt.TextButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, buttonColorsM1342textButtonColorsro_MJ88, null, null, null, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 521110564, true, new kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(rowScope, composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, int i17) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C216@10238L17:Snackbar.kt#uh7d8r");
                                        if ((i17 & 17) == 16 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(521110564, i17, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:216)");
                                        }
                                        androidx.compose.material3.TextKt.m2190Text4IGK_g(str, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer3, 0, 0, 131070);
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composer2, 805306368, 494);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    };
                    z4 = true;
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1378313599, true, function5);
                } else {
                    snackbarData2 = snackbarData;
                    z4 = true;
                    composableLambda = null;
                }
                if (snackbarData.getVisuals().getWithDismissAction()) {
                    composableLambda2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1812633777, z4, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i16) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C226@10513L26,225@10471L330:Snackbar.kt#uh7d8r");
                            if ((i16 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1812633777, i16, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:225)");
                                }
                                composer2.startReplaceableGroup(-2057496502);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData2);
                                final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                java.lang.Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                            invoke2();
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            snackbarData3.dismiss();
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.material3.IconButtonKt.IconButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, null, androidx.compose.material3.ComposableSingletons$SnackbarKt.INSTANCE.m1499getLambda1$material3_release(), composer2, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                } else {
                    composableLambda2 = null;
                }
                int i16 = i3 << 3;
                m1958SnackbareQBnUkQ(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(companion, androidx.compose.ui.unit.Dp.m5795constructorimpl(12)), composableLambda, composableLambda2, z3, shape3, color, contentColor, j8, dismissActionContentColor, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1266389126, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C248@11278L34:Snackbar.kt#uh7d8r");
                        if ((i17 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1266389126, i17, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:248)");
                        }
                        androidx.compose.material3.TextKt.m2190Text4IGK_g(snackbarData2.getVisuals().getMessage(), (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composerStartRestartGroup, (i16 & 3670016) | (i16 & 7168) | 805306368 | (57344 & i16) | (458752 & i16) | (29360128 & i3) | (i3 & 234881024), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                j9 = actionColor;
                z5 = z3;
                shape4 = shape3;
                modifier2 = companion;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        color = j6;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        contentColor = j7;
                    }
                    if ((i2 & 64) != 0) {
                        actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        actionColor = j3;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j4;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        j8 = actionContentColor;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    } else {
                        dismissActionContentColor = j5;
                        j8 = actionContentColor;
                    }
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 8) != 0) {
                        shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -7169;
                    } else {
                        shape3 = shape2;
                    }
                    if ((i2 & 16) != 0) {
                        color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    } else {
                        color = j6;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        contentColor = j7;
                    }
                    if ((i2 & 64) != 0) {
                        actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        actionColor = j3;
                    }
                    if ((i2 & 128) != 0) {
                        actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        actionContentColor = j4;
                    }
                    if ((i2 & 256) != 0) {
                        i3 &= -234881025;
                        j8 = actionContentColor;
                        dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                    } else {
                        dismissActionContentColor = j5;
                        j8 = actionContentColor;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(274621471, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:209)");
                }
                actionLabel = snackbarData.getVisuals().getActionLabel();
                if (actionLabel != null) {
                    snackbarData2 = snackbarData;
                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function6 = new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C214@10104L44,215@10176L32,213@10052L219:Snackbar.kt#uh7d8r");
                            if ((i17 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1378313599, i17, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:213)");
                                }
                                androidx.compose.material3.ButtonColors buttonColorsM1342textButtonColorsro_MJ88 = androidx.compose.material3.ButtonDefaults.INSTANCE.m1342textButtonColorsro_MJ88(0L, actionColor, 0L, 0L, composer2, 24576, 13);
                                composer2.startReplaceableGroup(-2057496839);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData2);
                                final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                java.lang.Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                            invoke2();
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            snackbarData3.performAction();
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                final java.lang.String str = actionLabel;
                                androidx.compose.material3.ButtonKt.TextButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, buttonColorsM1342textButtonColorsro_MJ88, null, null, null, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 521110564, true, new kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(rowScope, composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, int i18) {
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C216@10238L17:Snackbar.kt#uh7d8r");
                                        if ((i18 & 17) == 16 && composer3.getSkipping()) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(521110564, i18, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:216)");
                                        }
                                        androidx.compose.material3.TextKt.m2190Text4IGK_g(str, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer3, 0, 0, 131070);
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), composer2, 805306368, 494);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    };
                    z4 = true;
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1378313599, true, function6);
                } else {
                    snackbarData2 = snackbarData;
                    z4 = true;
                    composableLambda = null;
                }
                if (snackbarData.getVisuals().getWithDismissAction()) {
                    composableLambda2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1812633777, z4, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C226@10513L26,225@10471L330:Snackbar.kt#uh7d8r");
                            if ((i17 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1812633777, i17, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:225)");
                                }
                                composer2.startReplaceableGroup(-2057496502);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData2);
                                final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                                java.lang.Object objRememberedValue = composer2.rememberedValue();
                                if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                            invoke2();
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2() {
                                            snackbarData3.dismiss();
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.material3.IconButtonKt.IconButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, null, androidx.compose.material3.ComposableSingletons$SnackbarKt.INSTANCE.m1499getLambda1$material3_release(), composer2, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                } else {
                    composableLambda2 = null;
                }
                int i17 = i3 << 3;
                m1958SnackbareQBnUkQ(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(companion, androidx.compose.ui.unit.Dp.m5795constructorimpl(12)), composableLambda, composableLambda2, z3, shape3, color, contentColor, j8, dismissActionContentColor, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1266389126, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C248@11278L34:Snackbar.kt#uh7d8r");
                        if ((i18 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1266389126, i18, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:248)");
                        }
                        androidx.compose.material3.TextKt.m2190Text4IGK_g(snackbarData2.getVisuals().getMessage(), (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composerStartRestartGroup, (i17 & 3670016) | (i17 & 7168) | 805306368 | (57344 & i17) | (458752 & i17) | (29360128 & i3) | (i3 & 234881024), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                j9 = actionColor;
                z5 = z3;
                shape4 = shape3;
                modifier2 = companion;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = modifier2;
                final long j110 = color;
                final long j111 = contentColor;
                final long j112 = j9;
                final long j113 = j8;
                final long j114 = dismissActionContentColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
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
                        androidx.compose.material3.SnackbarKt.m1959SnackbarsDKtq54(snackbarData, modifier5, z5, shape4, j110, j111, j112, j113, j114, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                shape2 = shape;
                if (composerStartRestartGroup.changed(shape2)) {
                }
                i3 |= i10;
            } else {
                shape2 = shape;
            }
            i3 |= i10;
        } else {
            shape2 = shape;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                j6 = j;
                if (composerStartRestartGroup.changed(j6)) {
                }
                i3 |= i11;
            } else {
                j6 = j;
            }
            i3 |= i11;
        } else {
            j6 = j;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                j7 = j2;
                if (composerStartRestartGroup.changed(j7)) {
                }
                i3 |= i12;
            } else {
                j7 = j2;
            }
            i3 |= i12;
        } else {
            j7 = j2;
        }
        if ((1572864 & i) != 0) {
            if ((i2 & 64) == 0) {
                i8 = 524288;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        }
        if ((i & 12582912) != 0) {
            if ((i2 & 128) == 0) {
                i7 = 4194304;
            } else {
                i7 = 4194304;
            }
            i3 |= i7;
        }
        if ((100663296 & i) != 0) {
            if ((i2 & 256) == 0) {
                i6 = 33554432;
            } else {
                i6 = 33554432;
            }
            i3 |= i6;
        }
        if ((38347923 & i3) == 38347922) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i2 & 8) != 0) {
                    shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -7169;
                } else {
                    shape3 = shape2;
                }
                if ((i2 & 16) != 0) {
                    color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                } else {
                    color = j6;
                }
                if ((i2 & 32) != 0) {
                    contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                } else {
                    contentColor = j7;
                }
                if ((i2 & 64) != 0) {
                    actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    actionColor = j3;
                }
                if ((i2 & 128) != 0) {
                    actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    actionContentColor = j4;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    j8 = actionContentColor;
                    dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                } else {
                    dismissActionContentColor = j5;
                    j8 = actionContentColor;
                }
            } else {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i2 & 8) != 0) {
                    shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -7169;
                } else {
                    shape3 = shape2;
                }
                if ((i2 & 16) != 0) {
                    color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                } else {
                    color = j6;
                }
                if ((i2 & 32) != 0) {
                    contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                } else {
                    contentColor = j7;
                }
                if ((i2 & 64) != 0) {
                    actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    actionColor = j3;
                }
                if ((i2 & 128) != 0) {
                    actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    actionContentColor = j4;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    j8 = actionContentColor;
                    dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                } else {
                    dismissActionContentColor = j5;
                    j8 = actionContentColor;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(274621471, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:209)");
            }
            actionLabel = snackbarData.getVisuals().getActionLabel();
            if (actionLabel != null) {
                snackbarData2 = snackbarData;
                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function7 = new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C214@10104L44,215@10176L32,213@10052L219:Snackbar.kt#uh7d8r");
                        if ((i18 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1378313599, i18, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:213)");
                            }
                            androidx.compose.material3.ButtonColors buttonColorsM1342textButtonColorsro_MJ88 = androidx.compose.material3.ButtonDefaults.INSTANCE.m1342textButtonColorsro_MJ88(0L, actionColor, 0L, 0L, composer2, 24576, 13);
                            composer2.startReplaceableGroup(-2057496839);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                            boolean zChanged = composer2.changed(snackbarData2);
                            final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                            java.lang.Object objRememberedValue = composer2.rememberedValue();
                            if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                        invoke2();
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        snackbarData3.performAction();
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            composer2.endReplaceableGroup();
                            final java.lang.String str = actionLabel;
                            androidx.compose.material3.ButtonKt.TextButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, buttonColorsM1342textButtonColorsro_MJ88, null, null, null, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 521110564, true, new kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(rowScope, composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, int i19) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C216@10238L17:Snackbar.kt#uh7d8r");
                                    if ((i19 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(521110564, i19, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:216)");
                                    }
                                    androidx.compose.material3.TextKt.m2190Text4IGK_g(str, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer3, 0, 0, 131070);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    }
                                }
                            }), composer2, 805306368, 494);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                };
                z4 = true;
                composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1378313599, true, function7);
            } else {
                snackbarData2 = snackbarData;
                z4 = true;
                composableLambda = null;
            }
            if (snackbarData.getVisuals().getWithDismissAction()) {
                composableLambda2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1812633777, z4, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C226@10513L26,225@10471L330:Snackbar.kt#uh7d8r");
                        if ((i18 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1812633777, i18, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:225)");
                            }
                            composer2.startReplaceableGroup(-2057496502);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                            boolean zChanged = composer2.changed(snackbarData2);
                            final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                            java.lang.Object objRememberedValue = composer2.rememberedValue();
                            if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                        invoke2();
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        snackbarData3.dismiss();
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.material3.IconButtonKt.IconButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, null, androidx.compose.material3.ComposableSingletons$SnackbarKt.INSTANCE.m1499getLambda1$material3_release(), composer2, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
            } else {
                composableLambda2 = null;
            }
            int i18 = i3 << 3;
            m1958SnackbareQBnUkQ(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(companion, androidx.compose.ui.unit.Dp.m5795constructorimpl(12)), composableLambda, composableLambda2, z3, shape3, color, contentColor, j8, dismissActionContentColor, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1266389126, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i19) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C248@11278L34:Snackbar.kt#uh7d8r");
                    if ((i19 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1266389126, i19, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:248)");
                    }
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(snackbarData2.getVisuals().getMessage(), (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), composerStartRestartGroup, (i18 & 3670016) | (i18 & 7168) | 805306368 | (57344 & i18) | (458752 & i18) | (29360128 & i3) | (i3 & 234881024), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            j9 = actionColor;
            z5 = z3;
            shape4 = shape3;
            modifier2 = companion;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i2 & 8) != 0) {
                    shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -7169;
                } else {
                    shape3 = shape2;
                }
                if ((i2 & 16) != 0) {
                    color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                } else {
                    color = j6;
                }
                if ((i2 & 32) != 0) {
                    contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                } else {
                    contentColor = j7;
                }
                if ((i2 & 64) != 0) {
                    actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    actionColor = j3;
                }
                if ((i2 & 128) != 0) {
                    actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    actionContentColor = j4;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    j8 = actionContentColor;
                    dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                } else {
                    dismissActionContentColor = j5;
                    j8 = actionContentColor;
                }
            } else {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                if ((i2 & 8) != 0) {
                    shape3 = androidx.compose.material3.SnackbarDefaults.INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -7169;
                } else {
                    shape3 = shape2;
                }
                if ((i2 & 16) != 0) {
                    color = androidx.compose.material3.SnackbarDefaults.INSTANCE.getColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                } else {
                    color = j6;
                }
                if ((i2 & 32) != 0) {
                    contentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                } else {
                    contentColor = j7;
                }
                if ((i2 & 64) != 0) {
                    actionColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionColor(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    actionColor = j3;
                }
                if ((i2 & 128) != 0) {
                    actionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getActionContentColor(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    actionContentColor = j4;
                }
                if ((i2 & 256) != 0) {
                    i3 &= -234881025;
                    j8 = actionContentColor;
                    dismissActionContentColor = androidx.compose.material3.SnackbarDefaults.INSTANCE.getDismissActionContentColor(composerStartRestartGroup, 6);
                } else {
                    dismissActionContentColor = j5;
                    j8 = actionContentColor;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(274621471, i3, -1, "androidx.compose.material3.Snackbar (Snackbar.kt:209)");
            }
            actionLabel = snackbarData.getVisuals().getActionLabel();
            if (actionLabel != null) {
                snackbarData2 = snackbarData;
                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function8 = new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i19) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C214@10104L44,215@10176L32,213@10052L219:Snackbar.kt#uh7d8r");
                        if ((i19 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1378313599, i19, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:213)");
                            }
                            androidx.compose.material3.ButtonColors buttonColorsM1342textButtonColorsro_MJ88 = androidx.compose.material3.ButtonDefaults.INSTANCE.m1342textButtonColorsro_MJ88(0L, actionColor, 0L, 0L, composer2, 24576, 13);
                            composer2.startReplaceableGroup(-2057496839);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                            boolean zChanged = composer2.changed(snackbarData2);
                            final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                            java.lang.Object objRememberedValue = composer2.rememberedValue();
                            if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                        invoke2();
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        snackbarData3.performAction();
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            composer2.endReplaceableGroup();
                            final java.lang.String str = actionLabel;
                            androidx.compose.material3.ButtonKt.TextButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, buttonColorsM1342textButtonColorsro_MJ88, null, null, null, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, 521110564, true, new kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.RowScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(rowScope, composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.foundation.layout.RowScope rowScope, androidx.compose.runtime.Composer composer3, int i110) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C216@10238L17:Snackbar.kt#uh7d8r");
                                    if ((i110 & 17) == 16 && composer3.getSkipping()) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(521110564, i110, -1, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:216)");
                                    }
                                    androidx.compose.material3.TextKt.m2190Text4IGK_g(str, (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer3, 0, 0, 131070);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    }
                                }
                            }), composer2, 805306368, 494);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                };
                z4 = true;
                composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1378313599, true, function8);
            } else {
                snackbarData2 = snackbarData;
                z4 = true;
                composableLambda = null;
            }
            if (snackbarData.getVisuals().getWithDismissAction()) {
                composableLambda2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1812633777, z4, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i19) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C226@10513L26,225@10471L330:Snackbar.kt#uh7d8r");
                        if ((i19 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1812633777, i19, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:225)");
                            }
                            composer2.startReplaceableGroup(-2057496502);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Snackbar.kt#9igjgp");
                            boolean zChanged = composer2.changed(snackbarData2);
                            final androidx.compose.material3.SnackbarData snackbarData3 = snackbarData2;
                            java.lang.Object objRememberedValue = composer2.rememberedValue();
                            if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1$1$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                        invoke2();
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        snackbarData3.dismiss();
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.material3.IconButtonKt.IconButton((kotlin.jvm.functions.Function0) objRememberedValue, null, false, null, null, androidx.compose.material3.ComposableSingletons$SnackbarKt.INSTANCE.m1499getLambda1$material3_release(), composer2, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
            } else {
                composableLambda2 = null;
            }
            int i19 = i3 << 3;
            m1958SnackbareQBnUkQ(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(companion, androidx.compose.ui.unit.Dp.m5795constructorimpl(12)), composableLambda, composableLambda2, z3, shape3, color, contentColor, j8, dismissActionContentColor, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1266389126, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$3
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i110) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C248@11278L34:Snackbar.kt#uh7d8r");
                    if ((i110 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1266389126, i110, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:248)");
                    }
                    androidx.compose.material3.TextKt.m2190Text4IGK_g(snackbarData2.getVisuals().getMessage(), (androidx.compose.ui.Modifier) null, 0L, 0L, (androidx.compose.ui.text.font.FontStyle) null, (androidx.compose.ui.text.font.FontWeight) null, (androidx.compose.ui.text.font.FontFamily) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.text.style.TextAlign) null, 0L, 0, false, 0, 0, (kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.TextLayoutResult, kotlin.Unit>) null, (androidx.compose.ui.text.TextStyle) null, composer2, 0, 0, 131070);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), composerStartRestartGroup, (i19 & 3670016) | (i19 & 7168) | 805306368 | (57344 & i19) | (458752 & i19) | (29360128 & i3) | (i3 & 234881024), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            j9 = actionColor;
            z5 = z3;
            shape4 = shape3;
            modifier2 = companion;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier6 = modifier2;
            final long j115 = color;
            final long j116 = contentColor;
            final long j117 = j9;
            final long j118 = j8;
            final long j119 = dismissActionContentColor;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$Snackbar$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i110) {
                    androidx.compose.material3.SnackbarKt.m1959SnackbarsDKtq54(snackbarData, modifier6, z5, shape4, j115, j116, j117, j118, j119, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: NewLineButtonSnackbar-kKq0p4A, reason: not valid java name */
    public static final void m1956NewLineButtonSnackbarkKq0p4A(final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, final androidx.compose.ui.text.TextStyle textStyle, final long j, final long j2, androidx.compose.runtime.Composer composer, final int i) {
        int i2;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1332496681);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(NewLineButtonSnackbar)P(5!1,3,2,1:c#ui.graphics.Color,4:c#ui.graphics.Color)261@11595L1173:Snackbar.kt#uh7d8r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(textStyle) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(j2) ? 131072 : 65536;
        }
        if ((74899 & i2) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1332496681, i2, -1, "androidx.compose.material3.NewLineButtonSnackbar (Snackbar.kt:260)");
            }
            androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, 0.0f, ContainerMaxWidth, 1, null), 0.0f, 1, null), HorizontalSpacing, 0.0f, 0.0f, SeparateButtonExtraY, 6, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -916592009, "C271@11902L171,276@12083L679:Snackbar.kt#uh7d8r");
            androidx.compose.ui.Modifier modifierM509paddingFromBaselineVpY3zN4 = androidx.compose.foundation.layout.AlignmentLineKt.m509paddingFromBaselineVpY3zN4(androidx.compose.ui.Modifier.INSTANCE, HeightToFirstLine, LongButtonVerticalOffset);
            float f = HorizontalSpacingButtonSide;
            androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default2 = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(modifierM509paddingFromBaselineVpY3zN4, 0.0f, 0.0f, f, 0.0f, 11, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default2);
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 302366651, "C274@12065L6:Snackbar.kt#uh7d8r");
            function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf(i2 & 14));
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default3 = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(columnScopeInstance.align(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.ui.Alignment.INSTANCE.getEnd()), 0.0f, 0.0f, function4 == null ? f : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), 0.0f, 11, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default3);
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 302366837, "C280@12251L501:Snackbar.kt#uh7d8r");
            composerStartRestartGroup.startReplaceableGroup(693286680);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            androidx.compose.ui.Modifier.Companion companion = androidx.compose.ui.Modifier.INSTANCE;
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRowMeasurePolicy = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.INSTANCE.getTop(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companion);
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRowMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            androidx.compose.foundation.layout.RowScopeInstance rowScopeInstance = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 435596204, "C281@12273L208:Snackbar.kt#uh7d8r");
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j)), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyle)}, function3, composerStartRestartGroup, i2 & 112);
            composerStartRestartGroup.startReplaceableGroup(302367084);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "287@12547L173");
            if (function4 != null) {
                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j2)), function4, composerStartRestartGroup, ((i2 >> 3) & 112) | androidx.compose.runtime.ProvidedValue.$stable);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$NewLineButtonSnackbar$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i3) {
                    androidx.compose.material3.SnackbarKt.m1956NewLineButtonSnackbarkKq0p4A(function2, function3, function4, textStyle, j, j2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: OneRowSnackbar-kKq0p4A, reason: not valid java name */
    public static final void m1957OneRowSnackbarkKq0p4A(final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, final androidx.compose.ui.text.TextStyle textStyle, final long j, final long j2, androidx.compose.runtime.Composer composer, final int i) {
        int i2;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-903235475);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(OneRowSnackbar)P(5!1,3,2,1:c#ui.graphics.Color,4:c#ui.graphics.Color)334@14108L3465,309@13126L4447:Snackbar.kt#uh7d8r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(textStyle) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(j2) ? 131072 : 65536;
        }
        if ((74899 & i2) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-903235475, i2, -1, "androidx.compose.material3.OneRowSnackbar (Snackbar.kt:305)");
            }
            androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.ui.Modifier.INSTANCE, HorizontalSpacing, 0.0f, function4 == null ? HorizontalSpacingButtonSide : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), 0.0f, 10, null);
            composerStartRestartGroup.startReplaceableGroup(44739392);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Snackbar.kt#9igjgp");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            final java.lang.String str = "text";
            final java.lang.String str2 = "action";
            final java.lang.String str3 = "dismissAction";
            if (measurePolicyRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                measurePolicyRememberedValue = new androidx.compose.ui.layout.MeasurePolicy() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final androidx.compose.ui.layout.MeasureResult mo98measure3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, java.util.List<? extends androidx.compose.ui.layout.Measurable> list, long j3) {
                        androidx.compose.ui.layout.Measurable measurable;
                        androidx.compose.ui.layout.Measurable measurable2;
                        int iMax;
                        final int i3;
                        final int height;
                        int i4;
                        int iMin = java.lang.Math.min(androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j3), measureScope.mo371roundToPx0680j_4(androidx.compose.material3.SnackbarKt.ContainerMaxWidth));
                        java.lang.String str4 = str2;
                        int size = list.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size) {
                                measurable = null;
                                break;
                            }
                            measurable = list.get(i5);
                            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable), str4)) {
                                break;
                            }
                            i5++;
                        }
                        androidx.compose.ui.layout.Measurable measurable3 = measurable;
                        androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable3 != null ? measurable3.mo4744measureBRTryo0(j3) : null;
                        java.lang.String str5 = str3;
                        int size2 = list.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size2) {
                                measurable2 = null;
                                break;
                            }
                            measurable2 = list.get(i6);
                            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable2), str5)) {
                                break;
                            }
                            i6++;
                        }
                        androidx.compose.ui.layout.Measurable measurable4 = measurable2;
                        final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo1 = measurable4 != null ? measurable4.mo4744measureBRTryo0(j3) : null;
                        int width = placeableMo4744measureBRTryo0 != null ? placeableMo4744measureBRTryo0.getWidth() : 0;
                        int height2 = placeableMo4744measureBRTryo0 != null ? placeableMo4744measureBRTryo0.getHeight() : 0;
                        int width2 = placeableMo4744measureBRTryo1 != null ? placeableMo4744measureBRTryo1.getWidth() : 0;
                        int height3 = placeableMo4744measureBRTryo1 != null ? placeableMo4744measureBRTryo1.getHeight() : 0;
                        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(((iMin - width) - width2) - (width2 == 0 ? measureScope.mo371roundToPx0680j_4(androidx.compose.material3.SnackbarKt.TextEndExtraSpacing) : 0), androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j3));
                        java.lang.String str6 = str;
                        int size3 = list.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            androidx.compose.ui.layout.Measurable measurable5 = list.get(i7);
                            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable5), str6)) {
                                int i8 = height3;
                                final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo2 = measurable5.mo4744measureBRTryo0(androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j3, 0, iCoerceAtLeast, 0, 0, 9, null));
                                int i9 = placeableMo4744measureBRTryo2.get(androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline());
                                if (i9 == Integer.MIN_VALUE) {
                                    throw new java.lang.IllegalArgumentException("No baselines for text".toString());
                                }
                                int i10 = placeableMo4744measureBRTryo2.get(androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline());
                                if (i10 == Integer.MIN_VALUE) {
                                    throw new java.lang.IllegalArgumentException("No baselines for text".toString());
                                }
                                boolean z = i9 == i10;
                                final int i11 = iMin - width2;
                                final int i12 = i11 - width;
                                if (z) {
                                    int iMax2 = java.lang.Math.max(measureScope.mo371roundToPx0680j_4(androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2865getSingleLineContainerHeightD9Ej5fM()), java.lang.Math.max(height2, i8));
                                    int height4 = (iMax2 - placeableMo4744measureBRTryo2.getHeight()) / 2;
                                    height = (placeableMo4744measureBRTryo0 == null || (i4 = placeableMo4744measureBRTryo0.get(androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline())) == Integer.MIN_VALUE) ? 0 : (i9 + height4) - i4;
                                    i3 = height4;
                                    iMax = iMax2;
                                } else {
                                    int i13 = measureScope.mo371roundToPx0680j_4(androidx.compose.material3.SnackbarKt.HeightToFirstLine) - i9;
                                    iMax = java.lang.Math.max(measureScope.mo371roundToPx0680j_4(androidx.compose.material3.tokens.SnackbarTokens.INSTANCE.m2866getTwoLinesContainerHeightD9Ej5fM()), placeableMo4744measureBRTryo2.getHeight() + i13);
                                    i3 = i13;
                                    height = placeableMo4744measureBRTryo0 != null ? (iMax - placeableMo4744measureBRTryo0.getHeight()) / 2 : 0;
                                }
                                final int height5 = placeableMo4744measureBRTryo1 != null ? (iMax - placeableMo4744measureBRTryo1.getHeight()) / 2 : 0;
                                final androidx.compose.ui.layout.Placeable placeable = placeableMo4744measureBRTryo0;
                                return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, iMin, iMax, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1.4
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
                                        androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo4744measureBRTryo2, 0, i3, 0.0f, 4, null);
                                        androidx.compose.ui.layout.Placeable placeable2 = placeableMo4744measureBRTryo1;
                                        if (placeable2 != null) {
                                            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i11, height5, 0.0f, 4, null);
                                        }
                                        androidx.compose.ui.layout.Placeable placeable3 = placeable;
                                        if (placeable3 != null) {
                                            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, i12, height, 0.0f, 4, null);
                                        }
                                    }
                                }, 4, null);
                            }
                            i7++;
                            height3 = height3;
                        }
                        throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            }
            androidx.compose.ui.layout.MeasurePolicy measurePolicy = (androidx.compose.ui.layout.MeasurePolicy) measurePolicyRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -167734359, "C311@13156L86:Snackbar.kt#uh7d8r");
            androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "text"), 0.0f, SnackbarVerticalPadding, 1, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 448288408, "C311@13234L6:Snackbar.kt#uh7d8r");
            function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf(i2 & 14));
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-167734260);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "313@13293L295");
            if (function3 != null) {
                androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "action");
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierLayoutId);
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                    composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 448288523, "C314@13349L221:Snackbar.kt#uh7d8r");
                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j)), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyle)}, function3, composerStartRestartGroup, i2 & 112);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(44738899);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "322@13660L247");
            if (function4 != null) {
                androidx.compose.ui.Modifier modifierLayoutId2 = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "dismissAction");
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierLayoutId2);
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                    composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                    composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 448288897, "C323@13723L166:Snackbar.kt#uh7d8r");
                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(j2)), function4, composerStartRestartGroup, ((i2 >> 3) & 112) | androidx.compose.runtime.ProvidedValue.$stable);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarKt$OneRowSnackbar$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i3) {
                    androidx.compose.material3.SnackbarKt.m1957OneRowSnackbarkKq0p4A(function2, function3, function4, textStyle, j, j2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    static {
        float f = 8;
        HorizontalSpacingButtonSide = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
        TextEndExtraSpacing = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
    }
}
