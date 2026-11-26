package androidx.compose.material3;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J^\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010$J\u0094\u0001\u0010#\u001a\u00020\u00112\b\b\u0002\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010&\u001a\u00020\u001b2\b\b\u0002\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010(\u001a\u00020\u001b2\b\b\u0002\u0010)\u001a\u00020\u001b2\b\b\u0002\u0010*\u001a\u00020\u001b2\b\b\u0002\u0010+\u001a\u00020\u001b2\b\b\u0002\u0010,\u001a\u00020\u001b2\b\b\u0002\u0010-\u001a\u00020\u001b2\b\b\u0002\u0010.\u001a\u00020\u001b2\b\b\u0002\u0010/\u001a\u00020\u001b2\b\b\u0002\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103JN\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u00020\u00042\b\b\u0002\u00107\u001a\u00020\u00042\b\b\u0002\u00108\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u00020\u00042\b\b\u0002\u0010;\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b<\u0010=R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011*\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006>"}, d2 = {"Landroidx/compose/material3/InputChipDefaults;", "", "()V", "AvatarSize", "Landroidx/compose/ui/unit/Dp;", "getAvatarSize-D9Ej5fM", "()F", "F", "Height", "getHeight-D9Ej5fM", "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultInputChipColors", "Landroidx/compose/material3/SelectableChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultInputChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SelectableChipColors;", "inputChipBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "selected", "borderColor", "Landroidx/compose/ui/graphics/Color;", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "inputChipBorder-_7El2pE", "(ZZJJJJFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "inputChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SelectableChipColors;", "containerColor", "labelColor", "leadingIconColor", "trailingIconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "inputChipColors-kwJvTHA", "(JJJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SelectableChipColors;", "inputChipElevation", "Landroidx/compose/material3/SelectableChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "inputChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SelectableChipElevation;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InputChipDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.InputChipDefaults INSTANCE = new androidx.compose.material3.InputChipDefaults();
    private static final float Height = androidx.compose.material3.tokens.InputChipTokens.INSTANCE.m2661getContainerHeightD9Ej5fM();
    private static final float IconSize = androidx.compose.material3.tokens.InputChipTokens.INSTANCE.m2663getLeadingIconSizeD9Ej5fM();
    private static final float AvatarSize = androidx.compose.material3.tokens.InputChipTokens.INSTANCE.m2659getAvatarSizeD9Ej5fM();

    /* JADX INFO: renamed from: getAvatarSize-D9Ej5fM, reason: not valid java name */
    public final float m1670getAvatarSizeD9Ej5fM() {
        return AvatarSize;
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m1671getHeightD9Ej5fM() {
        return Height;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1672getIconSizeD9Ej5fM() {
        return IconSize;
    }

    private InputChipDefaults() {
    }

    public final androidx.compose.material3.SelectableChipColors inputChipColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-770375587);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(inputChipColors)1478@74336L11:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-770375587, i, -1, "androidx.compose.material3.InputChipDefaults.inputChipColors (Chip.kt:1478)");
        }
        androidx.compose.material3.SelectableChipColors defaultInputChipColors$material3_release = getDefaultInputChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultInputChipColors$material3_release;
    }

    /* JADX INFO: renamed from: inputChipColors-kwJvTHA, reason: not valid java name */
    public final androidx.compose.material3.SelectableChipColors m1674inputChipColorskwJvTHA(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, androidx.compose.runtime.Composer composer, int i, int i2, int i3) {
        composer.startReplaceableGroup(1312840646);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(inputChipColors)P(0:c#ui.graphics.Color,6:c#ui.graphics.Color,7:c#ui.graphics.Color,12:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,5:c#ui.graphics.Color,8:c#ui.graphics.Color,4:c#ui.graphics.Color,9:c#ui.graphics.Color,10:c#ui.graphics.Color,11:c#ui.graphics.Color)1514@76462L11:Chip.kt#uh7d8r");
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
        long jM3510getUnspecified0d7_KjU13 = (i3 & 4096) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j13;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1312840646, i, i2, "androidx.compose.material3.InputChipDefaults.inputChipColors (Chip.kt:1514)");
        }
        androidx.compose.material3.SelectableChipColors selectableChipColorsM1894copydaRQuJA = getDefaultInputChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1894copydaRQuJA(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, jM3510getUnspecified0d7_KjU7, jM3510getUnspecified0d7_KjU8, jM3510getUnspecified0d7_KjU9, jM3510getUnspecified0d7_KjU10, jM3510getUnspecified0d7_KjU11, jM3510getUnspecified0d7_KjU12, jM3510getUnspecified0d7_KjU13);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return selectableChipColorsM1894copydaRQuJA;
    }

    public final androidx.compose.material3.SelectableChipColors getDefaultInputChipColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.SelectableChipColors defaultInputChipColorsCached = colorScheme.getDefaultInputChipColorsCached();
        if (defaultInputChipColorsCached != null) {
            return defaultInputChipColorsCached;
        }
        androidx.compose.material3.SelectableChipColors selectableChipColors = new androidx.compose.material3.SelectableChipColors(androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU(), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getUnselectedLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getUnselectedLeadingIconColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getUnselectedTrailingIconColor()), androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU(), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getDisabledLeadingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getDisabledTrailingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getSelectedContainerColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getDisabledSelectedContainerColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getSelectedLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getSelectedLeadingIconColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getSelectedTrailingIconColor()), null);
        colorScheme.setDefaultInputChipColorsCached$material3_release(selectableChipColors);
        return selectableChipColors;
    }

    /* JADX INFO: renamed from: inputChipElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.SelectableChipElevation m1675inputChipElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1745270109);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(inputChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r");
        float fM2660getContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.InputChipTokens.INSTANCE.m2660getContainerElevationD9Ej5fM() : f;
        float f7 = (i2 & 2) != 0 ? fM2660getContainerElevationD9Ej5fM : f2;
        float f8 = (i2 & 4) != 0 ? fM2660getContainerElevationD9Ej5fM : f3;
        float f9 = (i2 & 8) != 0 ? fM2660getContainerElevationD9Ej5fM : f4;
        float fM2662getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.InputChipTokens.INSTANCE.m2662getDraggedContainerElevationD9Ej5fM() : f5;
        float f10 = (i2 & 32) != 0 ? fM2660getContainerElevationD9Ej5fM : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1745270109, i, -1, "androidx.compose.material3.InputChipDefaults.inputChipElevation (Chip.kt:1578)");
        }
        androidx.compose.material3.SelectableChipElevation selectableChipElevation = new androidx.compose.material3.SelectableChipElevation(fM2660getContainerElevationD9Ej5fM, f7, f8, f9, fM2662getDraggedContainerElevationD9Ej5fM, f10, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return selectableChipElevation;
    }

    /* JADX INFO: renamed from: inputChipBorder-_7El2pE, reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m1673inputChipBorder_7El2pE(boolean z, boolean z2, long j, long j2, long j3, long j4, float f, float f2, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(2050575347);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(inputChipBorder)P(4,5,0:c#ui.graphics.Color,6:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,1:c#ui.unit.Dp,7:c#ui.unit.Dp)1607@81413L5,1609@81560L5:Chip.kt#uh7d8r");
        long value = (i2 & 4) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getUnselectedOutlineColor(), composer, 6) : j;
        long jM3509getTransparent0d7_KjU = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j2;
        long jM3473copywmQWz5c$default = (i2 & 16) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getDisabledUnselectedOutlineColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j3;
        long jM3509getTransparent0d7_KjU2 = (i2 & 32) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j4;
        float fM2666getUnselectedOutlineWidthD9Ej5fM = (i2 & 64) != 0 ? androidx.compose.material3.tokens.InputChipTokens.INSTANCE.m2666getUnselectedOutlineWidthD9Ej5fM() : f;
        float fM2664getSelectedOutlineWidthD9Ej5fM = (i2 & 128) != 0 ? androidx.compose.material3.tokens.InputChipTokens.INSTANCE.m2664getSelectedOutlineWidthD9Ej5fM() : f2;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(2050575347, i, -1, "androidx.compose.material3.InputChipDefaults.inputChipBorder (Chip.kt:1614)");
        }
        if (!z) {
            value = z2 ? jM3509getTransparent0d7_KjU2 : jM3473copywmQWz5c$default;
        } else if (z2) {
            value = jM3509getTransparent0d7_KjU;
        }
        if (z2) {
            fM2666getUnselectedOutlineWidthD9Ej5fM = fM2664getSelectedOutlineWidthD9Ej5fM;
        }
        androidx.compose.foundation.BorderStroke borderStrokeM301BorderStrokecXLIe8U = androidx.compose.foundation.BorderStrokeKt.m301BorderStrokecXLIe8U(fM2666getUnselectedOutlineWidthD9Ej5fM, value);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return borderStrokeM301BorderStrokecXLIe8U;
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1052444143);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C1624@82280L5:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1052444143, i, -1, "androidx.compose.material3.InputChipDefaults.<get-shape> (Chip.kt:1624)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.InputChipTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }
}
