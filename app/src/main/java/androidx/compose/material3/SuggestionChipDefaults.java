package androidx.compose.material3;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0013\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0014JN\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJN\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'J0\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u00162\b\b\u0002\u0010+\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b-\u0010.J8\u0010(\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\b\u0002\u0010*\u001a\u00020\u00162\b\b\u0002\u0010+\u001a\u00020\u00162\b\b\u0002\u0010,\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0014JN\u00104\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b5\u0010\u001dJN\u00106\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b7\u0010'R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, d2 = {"Landroidx/compose/material3/SuggestionChipDefaults;", "", "()V", "Height", "Landroidx/compose/ui/unit/Dp;", "getHeight-D9Ej5fM", "()F", "F", "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultElevatedSuggestionChipColors", "Landroidx/compose/material3/ChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultElevatedSuggestionChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ChipColors;", "elevatedSuggestionChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ChipColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "iconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledIconContentColor", "elevatedSuggestionChipColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipColors;", "elevatedSuggestionChipElevation", "Landroidx/compose/material3/ChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "elevatedSuggestionChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipElevation;", "suggestionChipBorder", "Landroidx/compose/material3/ChipBorder;", "borderColor", "disabledBorderColor", "borderWidth", "suggestionChipBorder-d_3_b6Q", "(JJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipBorder;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "suggestionChipBorder-h1eT-Ww", "(ZJJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "suggestionChipColors", "suggestionChipColors-5tl4gsc", "suggestionChipElevation", "suggestionChipElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SuggestionChipDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.SuggestionChipDefaults INSTANCE = new androidx.compose.material3.SuggestionChipDefaults();
    private static final float Height = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2867getContainerHeightD9Ej5fM();
    private static final float IconSize = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2876getLeadingIconSizeD9Ej5fM();

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m2036getHeightD9Ej5fM() {
        return Height;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m2037getIconSizeD9Ej5fM() {
        return IconSize;
    }

    private SuggestionChipDefaults() {
    }

    public final androidx.compose.material3.ChipColors suggestionChipColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1918570697);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(suggestionChipColors)1647@82919L11:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1918570697, i, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipColors (Chip.kt:1647)");
        }
        androidx.compose.material3.ChipColors defaultSuggestionChipColors = androidx.compose.material3.ChipKt.getDefaultSuggestionChipColors(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultSuggestionChipColors;
    }

    /* JADX INFO: renamed from: suggestionChipColors-5tl4gsc, reason: not valid java name */
    public final androidx.compose.material3.ChipColors m2040suggestionChipColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1882647883);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(suggestionChipColors)P(0:c#ui.graphics.Color,5:c#ui.graphics.Color,4:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color)1668@83988L11:Chip.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM3510getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j2;
        long jM3510getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3510getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j4;
        long jM3510getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j5;
        long jM3510getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1882647883, i, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipColors (Chip.kt:1668)");
        }
        androidx.compose.material3.ChipColors chipColorsM1386copyFD3wquc = androidx.compose.material3.ChipKt.getDefaultSuggestionChipColors(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1386copyFD3wquc(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU(), jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU());
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipColorsM1386copyFD3wquc;
    }

    /* JADX INFO: renamed from: suggestionChipElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.ChipElevation m2041suggestionChipElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1929994057);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(suggestionChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r");
        float fM2874getFlatContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2874getFlatContainerElevationD9Ej5fM() : f;
        float f7 = (i2 & 2) != 0 ? fM2874getFlatContainerElevationD9Ej5fM : f2;
        float f8 = (i2 & 4) != 0 ? fM2874getFlatContainerElevationD9Ej5fM : f3;
        float f9 = (i2 & 8) != 0 ? fM2874getFlatContainerElevationD9Ej5fM : f4;
        float fM2868getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2868getDraggedContainerElevationD9Ej5fM() : f5;
        float f10 = (i2 & 32) != 0 ? fM2874getFlatContainerElevationD9Ej5fM : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1929994057, i, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipElevation (Chip.kt:1698)");
        }
        androidx.compose.material3.ChipElevation chipElevation = new androidx.compose.material3.ChipElevation(fM2874getFlatContainerElevationD9Ej5fM, f7, f8, f9, fM2868getDraggedContainerElevationD9Ej5fM, f10, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipElevation;
    }

    /* JADX INFO: renamed from: suggestionChipBorder-h1eT-Ww, reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m2039suggestionChipBorderh1eTWw(boolean z, long j, long j2, float f, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-637354809);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(suggestionChipBorder)P(3,0:c#ui.graphics.Color,2:c#ui.graphics.Color,1:c#ui.unit.Dp)1718@86296L5,1719@86386L5:Chip.kt#uh7d8r");
        long value = (i2 & 2) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getFlatOutlineColor(), composer, 6) : j;
        long jM3473copywmQWz5c$default = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getFlatDisabledOutlineColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j2;
        float fM2875getFlatOutlineWidthD9Ej5fM = (i2 & 8) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2875getFlatOutlineWidthD9Ej5fM() : f;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-637354809, i, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipBorder (Chip.kt:1722)");
        }
        if (!z) {
            value = jM3473copywmQWz5c$default;
        }
        androidx.compose.foundation.BorderStroke borderStrokeM301BorderStrokecXLIe8U = androidx.compose.foundation.BorderStrokeKt.m301BorderStrokecXLIe8U(fM2875getFlatOutlineWidthD9Ej5fM, value);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return borderStrokeM301BorderStrokecXLIe8U;
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the suggestChipBorder functions instead", replaceWith = @kotlin.ReplaceWith(expression = "suggestionChipBorder(enabled, borderColor, disabledBorderColor, borderWidth)", imports = {}))
    /* JADX INFO: renamed from: suggestionChipBorder-d_3_b6Q, reason: not valid java name */
    public final androidx.compose.material3.ChipBorder m2038suggestionChipBorderd_3_b6Q(long j, long j2, float f, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(439283919);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(suggestionChipBorder)P(0:c#ui.graphics.Color,2:c#ui.graphics.Color,1:c#ui.unit.Dp)1740@87397L5,1741@87487L5:Chip.kt#uh7d8r");
        long value = (i2 & 1) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getFlatOutlineColor(), composer, 6) : j;
        long jM3473copywmQWz5c$default = (i2 & 2) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getFlatDisabledOutlineColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j2;
        float fM2875getFlatOutlineWidthD9Ej5fM = (i2 & 4) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2875getFlatOutlineWidthD9Ej5fM() : f;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(439283919, i, -1, "androidx.compose.material3.SuggestionChipDefaults.suggestionChipBorder (Chip.kt:1744)");
        }
        androidx.compose.material3.ChipBorder chipBorder = new androidx.compose.material3.ChipBorder(value, jM3473copywmQWz5c$default, fM2875getFlatOutlineWidthD9Ej5fM, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipBorder;
    }

    public final androidx.compose.material3.ChipColors elevatedSuggestionChipColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1671233087);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedSuggestionChipColors)1756@88025L11:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1671233087, i, -1, "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipColors (Chip.kt:1756)");
        }
        androidx.compose.material3.ChipColors defaultElevatedSuggestionChipColors$material3_release = getDefaultElevatedSuggestionChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultElevatedSuggestionChipColors$material3_release;
    }

    /* JADX INFO: renamed from: elevatedSuggestionChipColors-5tl4gsc, reason: not valid java name */
    public final androidx.compose.material3.ChipColors m2034elevatedSuggestionChipColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1269423125);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedSuggestionChipColors)P(0:c#ui.graphics.Color,5:c#ui.graphics.Color,4:c#ui.graphics.Color,1:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color)1777@89115L11:Chip.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM3510getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j2;
        long jM3510getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3510getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j4;
        long jM3510getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j5;
        long jM3510getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1269423125, i, -1, "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipColors (Chip.kt:1777)");
        }
        androidx.compose.material3.ChipColors chipColorsM1386copyFD3wquc = getDefaultElevatedSuggestionChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1386copyFD3wquc(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU(), jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU());
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipColorsM1386copyFD3wquc;
    }

    public final androidx.compose.material3.ChipColors getDefaultElevatedSuggestionChipColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.ChipColors defaultElevatedSuggestionChipColorsCached = colorScheme.getDefaultElevatedSuggestionChipColorsCached();
        if (defaultElevatedSuggestionChipColorsCached != null) {
            return defaultElevatedSuggestionChipColorsCached;
        }
        androidx.compose.material3.ChipColors chipColors = new androidx.compose.material3.ChipColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getElevatedContainerColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getLeadingIconColor()), androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU(), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getElevatedDisabledContainerColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getDisabledIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU(), null);
        colorScheme.setDefaultElevatedSuggestionChipColorsCached$material3_release(chipColors);
        return chipColors;
    }

    /* JADX INFO: renamed from: elevatedSuggestionChipElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.ChipElevation m2035elevatedSuggestionChipElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1118088467);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedSuggestionChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r");
        float fM2869getElevatedContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2869getElevatedContainerElevationD9Ej5fM() : f;
        float fM2873getElevatedPressedContainerElevationD9Ej5fM = (i2 & 2) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2873getElevatedPressedContainerElevationD9Ej5fM() : f2;
        float fM2871getElevatedFocusContainerElevationD9Ej5fM = (i2 & 4) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2871getElevatedFocusContainerElevationD9Ej5fM() : f3;
        float fM2872getElevatedHoverContainerElevationD9Ej5fM = (i2 & 8) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2872getElevatedHoverContainerElevationD9Ej5fM() : f4;
        float fM2868getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2868getDraggedContainerElevationD9Ej5fM() : f5;
        float fM2870getElevatedDisabledContainerElevationD9Ej5fM = (i2 & 32) != 0 ? androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.m2870getElevatedDisabledContainerElevationD9Ej5fM() : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1118088467, i, -1, "androidx.compose.material3.SuggestionChipDefaults.elevatedSuggestionChipElevation (Chip.kt:1829)");
        }
        androidx.compose.material3.ChipElevation chipElevation = new androidx.compose.material3.ChipElevation(fM2869getElevatedContainerElevationD9Ej5fM, fM2873getElevatedPressedContainerElevationD9Ej5fM, fM2871getElevatedFocusContainerElevationD9Ej5fM, fM2872getElevatedHoverContainerElevationD9Ej5fM, fM2868getDraggedContainerElevationD9Ej5fM, fM2870getElevatedDisabledContainerElevationD9Ej5fM, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipElevation;
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(641188183);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C1839@92461L5:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(641188183, i, -1, "androidx.compose.material3.SuggestionChipDefaults.<get-shape> (Chip.kt:1839)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }
}
