package androidx.compose.material3;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ\r\u0010 \u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010!J:\u0010 \u001a\u00020\u00142\b\b\u0002\u0010\"\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\b2\b\b\u0002\u0010$\u001a\u00020\b2\b\b\u0002\u0010%\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\b8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\nR\u0011\u0010\u0011\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\u0013\u001a\u00020\u0014*\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/material3/TooltipDefaults;", "", "()V", "caretProperties", "Landroidx/compose/material3/CaretProperties;", "getCaretProperties", "()Landroidx/compose/material3/CaretProperties;", "plainTooltipContainerColor", "Landroidx/compose/ui/graphics/Color;", "getPlainTooltipContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "plainTooltipContainerShape", "Landroidx/compose/ui/graphics/Shape;", "getPlainTooltipContainerShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "plainTooltipContentColor", "getPlainTooltipContentColor", "richTooltipContainerShape", "getRichTooltipContainerShape", "defaultRichTooltipColors", "Landroidx/compose/material3/RichTooltipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultRichTooltipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/RichTooltipColors;", "rememberPlainTooltipPositionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "spacingBetweenTooltipAndAnchor", "Landroidx/compose/ui/unit/Dp;", "rememberPlainTooltipPositionProvider-kHDZbjc", "(FLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/window/PopupPositionProvider;", "rememberRichTooltipPositionProvider", "rememberRichTooltipPositionProvider-kHDZbjc", "richTooltipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/RichTooltipColors;", "containerColor", "contentColor", "titleContentColor", "actionContentColor", "richTooltipColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/RichTooltipColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TooltipDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.TooltipDefaults INSTANCE = new androidx.compose.material3.TooltipDefaults();
    private static final androidx.compose.material3.CaretProperties caretProperties = new androidx.compose.material3.CaretProperties(androidx.compose.ui.unit.Dp.m5795constructorimpl(8), androidx.compose.ui.unit.Dp.m5795constructorimpl(16), null);

    public final androidx.compose.material3.CaretProperties getCaretProperties() {
        return caretProperties;
    }

    private TooltipDefaults() {
    }

    public final androidx.compose.ui.graphics.Shape getPlainTooltipContainerShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(49570325);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C304@12134L5:Tooltip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(49570325, i, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerShape> (Tooltip.kt:304)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final long getPlainTooltipContainerColor(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(102696215);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C310@12322L5:Tooltip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(102696215, i, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerColor> (Tooltip.kt:310)");
        }
        long value = androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getContainerColor(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final long getPlainTooltipContentColor(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1982928937);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C316@12522L5:Tooltip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1982928937, i, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContentColor> (Tooltip.kt:316)");
        }
        long value = androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.PlainTooltipTokens.INSTANCE.getSupportingTextColor(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final androidx.compose.ui.graphics.Shape getRichTooltipContainerShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1138709783);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C322@12707L5:Tooltip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1138709783, i, -1, "androidx.compose.material3.TooltipDefaults.<get-richTooltipContainerShape> (Tooltip.kt:322)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final androidx.compose.material3.RichTooltipColors richTooltipColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1622312141);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(richTooltipColors)335@13065L11:Tooltip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1622312141, i, -1, "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:335)");
        }
        androidx.compose.material3.RichTooltipColors defaultRichTooltipColors$material3_release = getDefaultRichTooltipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultRichTooltipColors$material3_release;
    }

    /* JADX INFO: renamed from: richTooltipColors-ro_MJ88, reason: not valid java name */
    public final androidx.compose.material3.RichTooltipColors m2332richTooltipColorsro_MJ88(long j, long j2, long j3, long j4, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1498555081);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(richTooltipColors)P(1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,0:c#ui.graphics.Color)347@13539L11:Tooltip.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM3510getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j2;
        long jM3510getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3510getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j4;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1498555081, i, -1, "androidx.compose.material3.TooltipDefaults.richTooltipColors (Tooltip.kt:347)");
        }
        androidx.compose.material3.RichTooltipColors richTooltipColorsM1839copyjRlVdoo = getDefaultRichTooltipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1839copyjRlVdoo(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return richTooltipColorsM1839copyjRlVdoo;
    }

    public final androidx.compose.material3.RichTooltipColors getDefaultRichTooltipColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.RichTooltipColors defaultRichTooltipColorsCached = colorScheme.getDefaultRichTooltipColorsCached();
        if (defaultRichTooltipColorsCached != null) {
            return defaultRichTooltipColorsCached;
        }
        androidx.compose.material3.RichTooltipColors richTooltipColors = new androidx.compose.material3.RichTooltipColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getContainerColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextColor()), null);
        colorScheme.setDefaultRichTooltipColorsCached$material3_release(richTooltipColors);
        return richTooltipColors;
    }

    /* JADX INFO: renamed from: rememberPlainTooltipPositionProvider-kHDZbjc, reason: not valid java name */
    public final androidx.compose.ui.window.PopupPositionProvider m2330rememberPlainTooltipPositionProviderkHDZbjc(float f, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1047866909);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberPlainTooltipPositionProvider)P(0:c#ui.unit.Dp)*376@14841L7,379@14932L921:Tooltip.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            f = androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1047866909, i, -1, "androidx.compose.material3.TooltipDefaults.rememberPlainTooltipPositionProvider (Tooltip.kt:375)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localDensity);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        final int iMo371roundToPx0680j_4 = ((androidx.compose.ui.unit.Density) objConsume).mo371roundToPx0680j_4(f);
        composer.startReplaceableGroup(-2013870024);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Tooltip.kt#9igjgp");
        boolean zChanged = composer.changed(iMo371roundToPx0680j_4);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new androidx.compose.ui.window.PopupPositionProvider() { // from class: androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1
                @Override // androidx.compose.ui.window.PopupPositionProvider
                /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
                public long mo1052calculatePositionllwVHH4(androidx.compose.ui.unit.IntRect anchorBounds, long windowSize, androidx.compose.ui.unit.LayoutDirection layoutDirection, long popupContentSize) {
                    int left = anchorBounds.getLeft() + ((anchorBounds.getWidth() - androidx.compose.ui.unit.IntSize.m5965getWidthimpl(popupContentSize)) / 2);
                    int top = (anchorBounds.getTop() - androidx.compose.ui.unit.IntSize.m5964getHeightimpl(popupContentSize)) - iMo371roundToPx0680j_4;
                    if (top < 0) {
                        top = iMo371roundToPx0680j_4 + anchorBounds.getBottom();
                    }
                    return androidx.compose.ui.unit.IntOffsetKt.IntOffset(left, top);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1 tooltipDefaults$rememberPlainTooltipPositionProvider$1$1 = (androidx.compose.material3.TooltipDefaults$rememberPlainTooltipPositionProvider$1$1) objRememberedValue;
        composer.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return tooltipDefaults$rememberPlainTooltipPositionProvider$1$1;
    }

    /* JADX INFO: renamed from: rememberRichTooltipPositionProvider-kHDZbjc, reason: not valid java name */
    public final androidx.compose.ui.window.PopupPositionProvider m2331rememberRichTooltipPositionProviderkHDZbjc(float f, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-1538806795);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberRichTooltipPositionProvider)P(0:c#ui.unit.Dp)*411@16353L7,414@16444L1445:Tooltip.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            f = androidx.compose.material3.TooltipKt.getSpacingBetweenTooltipAndAnchor();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1538806795, i, -1, "androidx.compose.material3.TooltipDefaults.rememberRichTooltipPositionProvider (Tooltip.kt:410)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localDensity);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        final int iMo371roundToPx0680j_4 = ((androidx.compose.ui.unit.Density) objConsume).mo371roundToPx0680j_4(f);
        composer.startReplaceableGroup(1605213924);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Tooltip.kt#9igjgp");
        boolean zChanged = composer.changed(iMo371roundToPx0680j_4);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new androidx.compose.ui.window.PopupPositionProvider() { // from class: androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1
                @Override // androidx.compose.ui.window.PopupPositionProvider
                /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
                public long mo1052calculatePositionllwVHH4(androidx.compose.ui.unit.IntRect anchorBounds, long windowSize, androidx.compose.ui.unit.LayoutDirection layoutDirection, long popupContentSize) {
                    int right = anchorBounds.getRight();
                    if (androidx.compose.ui.unit.IntSize.m5965getWidthimpl(popupContentSize) + right > androidx.compose.ui.unit.IntSize.m5965getWidthimpl(windowSize) && (right = anchorBounds.getLeft() - androidx.compose.ui.unit.IntSize.m5965getWidthimpl(popupContentSize)) < 0) {
                        right = anchorBounds.getLeft() + ((anchorBounds.getWidth() - androidx.compose.ui.unit.IntSize.m5965getWidthimpl(popupContentSize)) / 2);
                    }
                    int top = (anchorBounds.getTop() - androidx.compose.ui.unit.IntSize.m5964getHeightimpl(popupContentSize)) - iMo371roundToPx0680j_4;
                    if (top < 0) {
                        top = iMo371roundToPx0680j_4 + anchorBounds.getBottom();
                    }
                    return androidx.compose.ui.unit.IntOffsetKt.IntOffset(right, top);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1 tooltipDefaults$rememberRichTooltipPositionProvider$1$1 = (androidx.compose.material3.TooltipDefaults$rememberRichTooltipPositionProvider$1$1) objRememberedValue;
        composer.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return tooltipDefaults$rememberRichTooltipPositionProvider$1$1;
    }
}
