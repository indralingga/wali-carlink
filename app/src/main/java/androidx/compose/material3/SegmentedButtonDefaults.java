package androidx.compose.material3;

/* JADX INFO: compiled from: SegmentedButton.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010\u0015JA\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0002\b\u001b2\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a¢\u0006\u0002\b\u001bH\u0007¢\u0006\u0002\u0010\u001dJ\"\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010&J\u008a\u0001\u0010%\u001a\u00020\u000f2\b\b\u0002\u0010'\u001a\u00020!2\b\b\u0002\u0010(\u001a\u00020!2\b\b\u0002\u0010)\u001a\u00020!2\b\b\u0002\u0010*\u001a\u00020!2\b\b\u0002\u0010+\u001a\u00020!2\b\b\u0002\u0010,\u001a\u00020!2\b\b\u0002\u0010-\u001a\u00020!2\b\b\u0002\u0010.\u001a\u00020!2\b\b\u0002\u0010/\u001a\u00020!2\b\b\u0002\u00100\u001a\u00020!2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u00102\u001a\u00020!H\u0007ø\u0001\u0000¢\u0006\u0004\b3\u00104J'\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010:R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, d2 = {"Landroidx/compose/material3/SegmentedButtonDefaults;", "", "()V", "BorderWidth", "Landroidx/compose/ui/unit/Dp;", "getBorderWidth-D9Ej5fM", "()F", "F", "IconSize", "getIconSize-D9Ej5fM", "baseShape", "Landroidx/compose/foundation/shape/CornerBasedShape;", "getBaseShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/shape/CornerBasedShape;", "defaultSegmentedButtonColors", "Landroidx/compose/material3/SegmentedButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultSegmentedButtonColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SegmentedButtonColors;", "ActiveIcon", "", "(Landroidx/compose/runtime/Composer;I)V", "Icon", "active", "", "activeContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "inactiveContent", "(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "borderStroke", "Landroidx/compose/foundation/BorderStroke;", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "width", "borderStroke-l07J4OM", "(JF)Landroidx/compose/foundation/BorderStroke;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SegmentedButtonColors;", "activeContainerColor", "activeContentColor", "activeBorderColor", "inactiveContainerColor", "inactiveContentColor", "inactiveBorderColor", "disabledActiveContainerColor", "disabledActiveContentColor", "disabledActiveBorderColor", "disabledInactiveContainerColor", "disabledInactiveContentColor", "disabledInactiveBorderColor", "colors-XqyqHi0", "(JJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SegmentedButtonColors;", "itemShape", "Landroidx/compose/ui/graphics/Shape;", "index", "", "count", "(IILandroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/graphics/Shape;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SegmentedButtonDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.SegmentedButtonDefaults INSTANCE = new androidx.compose.material3.SegmentedButtonDefaults();
    private static final float BorderWidth = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.m2730getOutlineWidthD9Ej5fM();
    private static final float IconSize = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.m2729getIconSizeD9Ej5fM();

    /* JADX INFO: renamed from: getBorderWidth-D9Ej5fM, reason: not valid java name */
    public final float m1888getBorderWidthD9Ej5fM() {
        return BorderWidth;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1889getIconSizeD9Ej5fM() {
        return IconSize;
    }

    private SegmentedButtonDefaults() {
    }

    public final androidx.compose.material3.SegmentedButtonColors colors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(679457321);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(colors)438@18578L11:SegmentedButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(679457321, i, -1, "androidx.compose.material3.SegmentedButtonDefaults.colors (SegmentedButton.kt:438)");
        }
        androidx.compose.material3.SegmentedButtonColors defaultSegmentedButtonColors$material3_release = getDefaultSegmentedButtonColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultSegmentedButtonColors$material3_release;
    }

    /* JADX INFO: renamed from: colors-XqyqHi0, reason: not valid java name */
    public final androidx.compose.material3.SegmentedButtonColors m1887colorsXqyqHi0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, androidx.compose.runtime.Composer composer, int i, int i2, int i3) {
        composer.startReplaceableGroup(132526205);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(colors)P(1:c#ui.graphics.Color,2:c#ui.graphics.Color,0:c#ui.graphics.Color,10:c#ui.graphics.Color,11:c#ui.graphics.Color,9:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,3:c#ui.graphics.Color,7:c#ui.graphics.Color,8:c#ui.graphics.Color,6:c#ui.graphics.Color)474@20740L11:SegmentedButton.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i3 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM3510getUnspecified0d7_KjU2 = (i3 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j2;
        long jM3510getUnspecified0d7_KjU3 = (i3 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3510getUnspecified0d7_KjU4 = (i3 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j4;
        long jM3510getUnspecified0d7_KjU5 = (i3 & 16) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j5;
        long jM3510getUnspecified0d7_KjU6 = (i3 & 32) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j6;
        long jM3510getUnspecified0d7_KjU7 = (i3 & 64) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j7;
        long jM3510getUnspecified0d7_KjU8 = (i3 & 128) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j8;
        long jM3510getUnspecified0d7_KjU9 = (i3 & 256) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j9;
        long jM3510getUnspecified0d7_KjU10 = (i3 & 512) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j10;
        long jM3510getUnspecified0d7_KjU11 = (i3 & 1024) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j11;
        long jM3510getUnspecified0d7_KjU12 = (i3 & 2048) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j12;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(132526205, i, i2, "androidx.compose.material3.SegmentedButtonDefaults.colors (SegmentedButton.kt:474)");
        }
        androidx.compose.material3.SegmentedButtonColors segmentedButtonColorsM1872copy2qZNXz8 = getDefaultSegmentedButtonColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1872copy2qZNXz8(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, jM3510getUnspecified0d7_KjU7, jM3510getUnspecified0d7_KjU8, jM3510getUnspecified0d7_KjU9, jM3510getUnspecified0d7_KjU10, jM3510getUnspecified0d7_KjU11, jM3510getUnspecified0d7_KjU12);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return segmentedButtonColorsM1872copy2qZNXz8;
    }

    public final androidx.compose.material3.SegmentedButtonColors getDefaultSegmentedButtonColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.SegmentedButtonColors defaultSegmentedButtonColorsCached = colorScheme.getDefaultSegmentedButtonColorsCached();
        if (defaultSegmentedButtonColorsCached != null) {
            return defaultSegmentedButtonColorsCached;
        }
        androidx.compose.material3.SegmentedButtonColors segmentedButtonColors = new androidx.compose.material3.SegmentedButtonColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getSelectedContainerColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getSelectedLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getOutlineColor()), colorScheme.getSurface(), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getUnselectedLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getOutlineColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getSelectedContainerColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getDisabledLabelTextColor()), androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getDisabledLabelTextOpacity(), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getOutlineColor()), androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getDisabledOutlineOpacity(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface(), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getDisabledLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getOutlineColor()), null);
        colorScheme.setDefaultSegmentedButtonColorsCached$material3_release(segmentedButtonColors);
        return segmentedButtonColors;
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getBaseShape(androidx.compose.runtime.Composer composer, int i) {
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 1264240381, "C518@23091L5:SegmentedButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1264240381, i, -1, "androidx.compose.material3.SegmentedButtonDefaults.<get-baseShape> (SegmentedButton.kt:518)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE.getShape(), composer, 6);
        kotlin.jvm.internal.Intrinsics.checkNotNull(value, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
        androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape = (androidx.compose.foundation.shape.CornerBasedShape) value;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        return cornerBasedShape;
    }

    public final androidx.compose.ui.graphics.Shape itemShape(int i, int i2, androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape, androidx.compose.runtime.Composer composer, int i3, int i4) {
        androidx.compose.foundation.shape.CornerBasedShape rectangleShape;
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, -942072063, "C(itemShape)P(2,1)534@23755L9:SegmentedButton.kt#uh7d8r");
        if ((i4 & 4) != 0) {
            cornerBasedShape = getBaseShape(composer, (i3 >> 9) & 14);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-942072063, i3, -1, "androidx.compose.material3.SegmentedButtonDefaults.itemShape (SegmentedButton.kt:534)");
        }
        if (i2 == 1) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            return cornerBasedShape;
        }
        if (i == 0) {
            rectangleShape = androidx.compose.material3.ShapesKt.start(cornerBasedShape);
        } else if (i == i2 - 1) {
            rectangleShape = androidx.compose.material3.ShapesKt.end(cornerBasedShape);
        } else {
            rectangleShape = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        return rectangleShape;
    }

    public final void ActiveIcon(androidx.compose.runtime.Composer composer, final int i) {
        int i2;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1273041460);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(ActiveIcon)554@24257L147:SegmentedButton.kt#uh7d8r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !composerStartRestartGroup.getSkipping()) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1273041460, i2, -1, "androidx.compose.material3.SegmentedButtonDefaults.ActiveIcon (SegmentedButton.kt:553)");
            }
            androidx.compose.material3.IconKt.m1662Iconww6aTOc(androidx.compose.material.icons.filled.CheckKt.getCheck(androidx.compose.material.icons.Icons.Filled.INSTANCE), (java.lang.String) null, androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.ui.Modifier.INSTANCE, IconSize), 0L, composerStartRestartGroup, 48, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.ActiveIcon.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i3) {
                    androidx.compose.material3.SegmentedButtonDefaults.this.ActiveIcon(composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0130  */
    /* JADX WARN: Code duplicated, block: B:60:0x013a  */
    /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
    public final void Icon(final boolean z, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4;
        int i4;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5;
        int i5;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2M1497getLambda1$material3_release;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function6;
        androidx.compose.runtime.Composer composer2;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function8;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(683517296);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Icon):SegmentedButton.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                function4 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function4) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function5 = function3;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) == 146 || !composerStartRestartGroup.getSkipping()) {
                    if (i6 != 0) {
                        function2M1497getLambda1$material3_release = androidx.compose.material3.ComposableSingletons$SegmentedButtonKt.INSTANCE.m1497getLambda1$material3_release();
                    } else {
                        function2M1497getLambda1$material3_release = function4;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    } else {
                        function6 = function5;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(683517296, i3, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:574)");
                    }
                    if (function6 == null) {
                        composerStartRestartGroup.startReplaceableGroup(-905565055);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "576@24995L448");
                        composer2 = composerStartRestartGroup;
                        function7 = function6;
                        androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(z, (androidx.compose.ui.Modifier) null, androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, 2, null).plus(androidx.compose.animation.EnterExitTransitionKt.m133scaleInL8ZKhE(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(0.0f, 1.0f))), androidx.compose.animation.ExitTransition.INSTANCE.getNone(), (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -750750819, true, new kotlin.jvm.functions.Function3<androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(animatedVisibilityScope, composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, int i7) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C585@25414L15:SegmentedButton.kt#uh7d8r");
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-750750819, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:585)");
                                }
                                function2M1497getLambda1$material3_release.invoke(composer3, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        }), composer2, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                        composer2.endReplaceableGroup();
                    } else {
                        composer2 = composerStartRestartGroup;
                        function7 = function6;
                        composer2.startReplaceableGroup(-905564577);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "588@25473L110");
                        androidx.compose.animation.CrossfadeKt.Crossfade(java.lang.Boolean.valueOf(z), (androidx.compose.ui.Modifier) null, (androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>) null, (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -1364873619, true, new kotlin.jvm.functions.Function3<java.lang.Boolean, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(bool.booleanValue(), composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(boolean z2, androidx.compose.runtime.Composer composer3, int i7) {
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function9;
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:SegmentedButton.kt#uh7d8r");
                                if ((i7 & 6) == 0) {
                                    i7 |= composer3.changed(z2) ? 4 : 2;
                                }
                                if ((i7 & 19) == 18 && composer3.getSkipping()) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1364873619, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:589)");
                                }
                                if (z2) {
                                    composer3.startReplaceableGroup(-412602680);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25531L15");
                                    function9 = function2M1497getLambda1$material3_release;
                                } else {
                                    composer3.startReplaceableGroup(-412602659);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25552L17");
                                    function9 = function7;
                                }
                                function9.invoke(composer3, 0);
                                composer3.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        }), composer2, (i3 & 14) | 24576, 14);
                        composer2.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    function8 = function7;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    function2M1497getLambda1$material3_release = function4;
                    function8 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function9 = function2M1497getLambda1$material3_release;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.3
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i7) {
                            androidx.compose.material3.SegmentedButtonDefaults.this.Icon(z, function9, function8, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            function5 = function3;
            if ((i3 & 147) == 146) {
                if (i6 != 0) {
                    function2M1497getLambda1$material3_release = androidx.compose.material3.ComposableSingletons$SegmentedButtonKt.INSTANCE.m1497getLambda1$material3_release();
                } else {
                    function2M1497getLambda1$material3_release = function4;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(683517296, i3, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:574)");
                }
                if (function6 == null) {
                    composerStartRestartGroup.startReplaceableGroup(-905565055);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "576@24995L448");
                    composer2 = composerStartRestartGroup;
                    function7 = function6;
                    androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(z, (androidx.compose.ui.Modifier) null, androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, 2, null).plus(androidx.compose.animation.EnterExitTransitionKt.m133scaleInL8ZKhE(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(0.0f, 1.0f))), androidx.compose.animation.ExitTransition.INSTANCE.getNone(), (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -750750819, true, new kotlin.jvm.functions.Function3<androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(animatedVisibilityScope, composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, int i7) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C585@25414L15:SegmentedButton.kt#uh7d8r");
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-750750819, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:585)");
                            }
                            function2M1497getLambda1$material3_release.invoke(composer3, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                    composer2.endReplaceableGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    function7 = function6;
                    composer2.startReplaceableGroup(-905564577);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "588@25473L110");
                    androidx.compose.animation.CrossfadeKt.Crossfade(java.lang.Boolean.valueOf(z), (androidx.compose.ui.Modifier) null, (androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>) null, (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -1364873619, true, new kotlin.jvm.functions.Function3<java.lang.Boolean, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(bool.booleanValue(), composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(boolean z2, androidx.compose.runtime.Composer composer3, int i7) {
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function10;
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:SegmentedButton.kt#uh7d8r");
                            if ((i7 & 6) == 0) {
                                i7 |= composer3.changed(z2) ? 4 : 2;
                            }
                            if ((i7 & 19) == 18 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1364873619, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:589)");
                            }
                            if (z2) {
                                composer3.startReplaceableGroup(-412602680);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25531L15");
                                function10 = function2M1497getLambda1$material3_release;
                            } else {
                                composer3.startReplaceableGroup(-412602659);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25552L17");
                                function10 = function7;
                            }
                            function10.invoke(composer3, 0);
                            composer3.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i3 & 14) | 24576, 14);
                    composer2.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function7;
            } else {
                if (i6 != 0) {
                    function2M1497getLambda1$material3_release = androidx.compose.material3.ComposableSingletons$SegmentedButtonKt.INSTANCE.m1497getLambda1$material3_release();
                } else {
                    function2M1497getLambda1$material3_release = function4;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(683517296, i3, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:574)");
                }
                if (function6 == null) {
                    composerStartRestartGroup.startReplaceableGroup(-905565055);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "576@24995L448");
                    composer2 = composerStartRestartGroup;
                    function7 = function6;
                    androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(z, (androidx.compose.ui.Modifier) null, androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, 2, null).plus(androidx.compose.animation.EnterExitTransitionKt.m133scaleInL8ZKhE(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(0.0f, 1.0f))), androidx.compose.animation.ExitTransition.INSTANCE.getNone(), (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -750750819, true, new kotlin.jvm.functions.Function3<androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(animatedVisibilityScope, composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, int i7) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C585@25414L15:SegmentedButton.kt#uh7d8r");
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-750750819, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:585)");
                            }
                            function2M1497getLambda1$material3_release.invoke(composer3, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                    composer2.endReplaceableGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    function7 = function6;
                    composer2.startReplaceableGroup(-905564577);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "588@25473L110");
                    androidx.compose.animation.CrossfadeKt.Crossfade(java.lang.Boolean.valueOf(z), (androidx.compose.ui.Modifier) null, (androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>) null, (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -1364873619, true, new kotlin.jvm.functions.Function3<java.lang.Boolean, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(bool.booleanValue(), composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(boolean z2, androidx.compose.runtime.Composer composer3, int i7) {
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function10;
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:SegmentedButton.kt#uh7d8r");
                            if ((i7 & 6) == 0) {
                                i7 |= composer3.changed(z2) ? 4 : 2;
                            }
                            if ((i7 & 19) == 18 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1364873619, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:589)");
                            }
                            if (z2) {
                                composer3.startReplaceableGroup(-412602680);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25531L15");
                                function10 = function2M1497getLambda1$material3_release;
                            } else {
                                composer3.startReplaceableGroup(-412602659);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25552L17");
                                function10 = function7;
                            }
                            function10.invoke(composer3, 0);
                            composer3.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i3 & 14) | 24576, 14);
                    composer2.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function10 = function2M1497getLambda1$material3_release;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.3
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i7) {
                        androidx.compose.material3.SegmentedButtonDefaults.this.Icon(z, function10, function8, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        function4 = function2;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function5 = function3;
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) == 146) {
                if (i6 != 0) {
                    function2M1497getLambda1$material3_release = androidx.compose.material3.ComposableSingletons$SegmentedButtonKt.INSTANCE.m1497getLambda1$material3_release();
                } else {
                    function2M1497getLambda1$material3_release = function4;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(683517296, i3, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:574)");
                }
                if (function6 == null) {
                    composerStartRestartGroup.startReplaceableGroup(-905565055);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "576@24995L448");
                    composer2 = composerStartRestartGroup;
                    function7 = function6;
                    androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(z, (androidx.compose.ui.Modifier) null, androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, 2, null).plus(androidx.compose.animation.EnterExitTransitionKt.m133scaleInL8ZKhE(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(0.0f, 1.0f))), androidx.compose.animation.ExitTransition.INSTANCE.getNone(), (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -750750819, true, new kotlin.jvm.functions.Function3<androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(animatedVisibilityScope, composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, int i7) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C585@25414L15:SegmentedButton.kt#uh7d8r");
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-750750819, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:585)");
                            }
                            function2M1497getLambda1$material3_release.invoke(composer3, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                    composer2.endReplaceableGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    function7 = function6;
                    composer2.startReplaceableGroup(-905564577);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "588@25473L110");
                    androidx.compose.animation.CrossfadeKt.Crossfade(java.lang.Boolean.valueOf(z), (androidx.compose.ui.Modifier) null, (androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>) null, (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -1364873619, true, new kotlin.jvm.functions.Function3<java.lang.Boolean, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(bool.booleanValue(), composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(boolean z2, androidx.compose.runtime.Composer composer3, int i7) {
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function11;
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:SegmentedButton.kt#uh7d8r");
                            if ((i7 & 6) == 0) {
                                i7 |= composer3.changed(z2) ? 4 : 2;
                            }
                            if ((i7 & 19) == 18 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1364873619, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:589)");
                            }
                            if (z2) {
                                composer3.startReplaceableGroup(-412602680);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25531L15");
                                function11 = function2M1497getLambda1$material3_release;
                            } else {
                                composer3.startReplaceableGroup(-412602659);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25552L17");
                                function11 = function7;
                            }
                            function11.invoke(composer3, 0);
                            composer3.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i3 & 14) | 24576, 14);
                    composer2.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function7;
            } else {
                if (i6 != 0) {
                    function2M1497getLambda1$material3_release = androidx.compose.material3.ComposableSingletons$SegmentedButtonKt.INSTANCE.m1497getLambda1$material3_release();
                } else {
                    function2M1497getLambda1$material3_release = function4;
                }
                if (i4 != 0) {
                    function6 = null;
                } else {
                    function6 = function5;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(683517296, i3, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:574)");
                }
                if (function6 == null) {
                    composerStartRestartGroup.startReplaceableGroup(-905565055);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "576@24995L448");
                    composer2 = composerStartRestartGroup;
                    function7 = function6;
                    androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(z, (androidx.compose.ui.Modifier) null, androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, 2, null).plus(androidx.compose.animation.EnterExitTransitionKt.m133scaleInL8ZKhE(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(0.0f, 1.0f))), androidx.compose.animation.ExitTransition.INSTANCE.getNone(), (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -750750819, true, new kotlin.jvm.functions.Function3<androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(animatedVisibilityScope, composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, int i7) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C585@25414L15:SegmentedButton.kt#uh7d8r");
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-750750819, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:585)");
                            }
                            function2M1497getLambda1$material3_release.invoke(composer3, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                    composer2.endReplaceableGroup();
                } else {
                    composer2 = composerStartRestartGroup;
                    function7 = function6;
                    composer2.startReplaceableGroup(-905564577);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "588@25473L110");
                    androidx.compose.animation.CrossfadeKt.Crossfade(java.lang.Boolean.valueOf(z), (androidx.compose.ui.Modifier) null, (androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>) null, (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -1364873619, true, new kotlin.jvm.functions.Function3<java.lang.Boolean, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(bool.booleanValue(), composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(boolean z2, androidx.compose.runtime.Composer composer3, int i7) {
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function11;
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:SegmentedButton.kt#uh7d8r");
                            if ((i7 & 6) == 0) {
                                i7 |= composer3.changed(z2) ? 4 : 2;
                            }
                            if ((i7 & 19) == 18 && composer3.getSkipping()) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1364873619, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:589)");
                            }
                            if (z2) {
                                composer3.startReplaceableGroup(-412602680);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25531L15");
                                function11 = function2M1497getLambda1$material3_release;
                            } else {
                                composer3.startReplaceableGroup(-412602659);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25552L17");
                                function11 = function7;
                            }
                            function11.invoke(composer3, 0);
                            composer3.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composer2, (i3 & 14) | 24576, 14);
                    composer2.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                function8 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11 = function2M1497getLambda1$material3_release;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.3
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i7) {
                        androidx.compose.material3.SegmentedButtonDefaults.this.Icon(z, function11, function8, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        function5 = function3;
        if ((i3 & 147) == 146) {
            if (i6 != 0) {
                function2M1497getLambda1$material3_release = androidx.compose.material3.ComposableSingletons$SegmentedButtonKt.INSTANCE.m1497getLambda1$material3_release();
            } else {
                function2M1497getLambda1$material3_release = function4;
            }
            if (i4 != 0) {
                function6 = null;
            } else {
                function6 = function5;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(683517296, i3, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:574)");
            }
            if (function6 == null) {
                composerStartRestartGroup.startReplaceableGroup(-905565055);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "576@24995L448");
                composer2 = composerStartRestartGroup;
                function7 = function6;
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(z, (androidx.compose.ui.Modifier) null, androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, 2, null).plus(androidx.compose.animation.EnterExitTransitionKt.m133scaleInL8ZKhE(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(0.0f, 1.0f))), androidx.compose.animation.ExitTransition.INSTANCE.getNone(), (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -750750819, true, new kotlin.jvm.functions.Function3<androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(animatedVisibilityScope, composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, int i7) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C585@25414L15:SegmentedButton.kt#uh7d8r");
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-750750819, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:585)");
                        }
                        function2M1497getLambda1$material3_release.invoke(composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                composer2.endReplaceableGroup();
            } else {
                composer2 = composerStartRestartGroup;
                function7 = function6;
                composer2.startReplaceableGroup(-905564577);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "588@25473L110");
                androidx.compose.animation.CrossfadeKt.Crossfade(java.lang.Boolean.valueOf(z), (androidx.compose.ui.Modifier) null, (androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>) null, (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -1364873619, true, new kotlin.jvm.functions.Function3<java.lang.Boolean, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(bool.booleanValue(), composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(boolean z2, androidx.compose.runtime.Composer composer3, int i7) {
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function12;
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:SegmentedButton.kt#uh7d8r");
                        if ((i7 & 6) == 0) {
                            i7 |= composer3.changed(z2) ? 4 : 2;
                        }
                        if ((i7 & 19) == 18 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1364873619, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:589)");
                        }
                        if (z2) {
                            composer3.startReplaceableGroup(-412602680);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25531L15");
                            function12 = function2M1497getLambda1$material3_release;
                        } else {
                            composer3.startReplaceableGroup(-412602659);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25552L17");
                            function12 = function7;
                        }
                        function12.invoke(composer3, 0);
                        composer3.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i3 & 14) | 24576, 14);
                composer2.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            function8 = function7;
        } else {
            if (i6 != 0) {
                function2M1497getLambda1$material3_release = androidx.compose.material3.ComposableSingletons$SegmentedButtonKt.INSTANCE.m1497getLambda1$material3_release();
            } else {
                function2M1497getLambda1$material3_release = function4;
            }
            if (i4 != 0) {
                function6 = null;
            } else {
                function6 = function5;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(683517296, i3, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:574)");
            }
            if (function6 == null) {
                composerStartRestartGroup.startReplaceableGroup(-905565055);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "576@24995L448");
                composer2 = composerStartRestartGroup;
                function7 = function6;
                androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(z, (androidx.compose.ui.Modifier) null, androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, 2, null).plus(androidx.compose.animation.EnterExitTransitionKt.m133scaleInL8ZKhE(androidx.compose.animation.core.AnimationSpecKt.tween$default(350, 0, null, 6, null), 0.0f, androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(0.0f, 1.0f))), androidx.compose.animation.ExitTransition.INSTANCE.getNone(), (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -750750819, true, new kotlin.jvm.functions.Function3<androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(animatedVisibilityScope, composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.AnimatedVisibilityScope animatedVisibilityScope, androidx.compose.runtime.Composer composer3, int i7) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C585@25414L15:SegmentedButton.kt#uh7d8r");
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-750750819, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:585)");
                        }
                        function2M1497getLambda1$material3_release.invoke(composer3, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i3 & 14) | androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
                composer2.endReplaceableGroup();
            } else {
                composer2 = composerStartRestartGroup;
                function7 = function6;
                composer2.startReplaceableGroup(-905564577);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "588@25473L110");
                androidx.compose.animation.CrossfadeKt.Crossfade(java.lang.Boolean.valueOf(z), (androidx.compose.ui.Modifier) null, (androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>) null, (java.lang.String) null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composer2, -1364873619, true, new kotlin.jvm.functions.Function3<java.lang.Boolean, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean bool, androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(bool.booleanValue(), composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(boolean z2, androidx.compose.runtime.Composer composer3, int i7) {
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function12;
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "C:SegmentedButton.kt#uh7d8r");
                        if ((i7 & 6) == 0) {
                            i7 |= composer3.changed(z2) ? 4 : 2;
                        }
                        if ((i7 & 19) == 18 && composer3.getSkipping()) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1364873619, i7, -1, "androidx.compose.material3.SegmentedButtonDefaults.Icon.<anonymous> (SegmentedButton.kt:589)");
                        }
                        if (z2) {
                            composer3.startReplaceableGroup(-412602680);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25531L15");
                            function12 = function2M1497getLambda1$material3_release;
                        } else {
                            composer3.startReplaceableGroup(-412602659);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer3, "589@25552L17");
                            function12 = function7;
                        }
                        function12.invoke(composer3, 0);
                        composer3.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composer2, (i3 & 14) | 24576, 14);
                composer2.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            function8 = function7;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function12 = function2M1497getLambda1$material3_release;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SegmentedButtonDefaults.Icon.3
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

                public final void invoke(androidx.compose.runtime.Composer composer3, int i7) {
                    androidx.compose.material3.SegmentedButtonDefaults.this.Icon(z, function12, function8, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: borderStroke-l07J4OM$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.BorderStroke m1885borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults segmentedButtonDefaults, long j, float f, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            f = BorderWidth;
        }
        return segmentedButtonDefaults.m1886borderStrokel07J4OM(j, f);
    }

    /* JADX INFO: renamed from: borderStroke-l07J4OM, reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m1886borderStrokel07J4OM(long color, float width) {
        return androidx.compose.foundation.BorderStrokeKt.m301BorderStrokecXLIe8U(width, color);
    }
}
