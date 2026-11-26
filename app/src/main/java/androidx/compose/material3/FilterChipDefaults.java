package androidx.compose.material3;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0015\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0016J\u008a\u0001\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%JN\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020\u00042\b\b\u0002\u0010-\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b.\u0010/J^\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u00020\u00182\b\b\u0002\u00106\u001a\u00020\u00182\b\b\u0002\u00107\u001a\u00020\u00182\b\b\u0002\u00108\u001a\u00020\u00182\b\b\u0002\u00109\u001a\u00020\u00042\b\b\u0002\u0010:\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010\u0016J\u008a\u0001\u0010=\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u00182\b\b\u0002\u0010\u001c\u001a\u00020\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u00182\b\b\u0002\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u00182\b\b\u0002\u0010\"\u001a\u00020\u00182\b\b\u0002\u0010#\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010%JN\u0010?\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00042\b\b\u0002\u0010)\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020\u00042\b\b\u0002\u0010-\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010/R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006A"}, d2 = {"Landroidx/compose/material3/FilterChipDefaults;", "", "()V", "Height", "Landroidx/compose/ui/unit/Dp;", "getHeight-D9Ej5fM", "()F", "F", "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultElevatedFilterChipColors", "Landroidx/compose/material3/SelectableChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultElevatedFilterChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SelectableChipColors;", "defaultFilterChipColors", "getDefaultFilterChipColors$material3_release", "elevatedFilterChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SelectableChipColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "labelColor", "iconColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "selectedContainerColor", "disabledSelectedContainerColor", "selectedLabelColor", "selectedLeadingIconColor", "selectedTrailingIconColor", "elevatedFilterChipColors-XqyqHi0", "(JJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SelectableChipColors;", "elevatedFilterChipElevation", "Landroidx/compose/material3/SelectableChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "elevatedFilterChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SelectableChipElevation;", "filterChipBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "selected", "borderColor", "selectedBorderColor", "disabledBorderColor", "disabledSelectedBorderColor", "borderWidth", "selectedBorderWidth", "filterChipBorder-_7El2pE", "(ZZJJJJFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "filterChipColors", "filterChipColors-XqyqHi0", "filterChipElevation", "filterChipElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FilterChipDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.FilterChipDefaults INSTANCE = new androidx.compose.material3.FilterChipDefaults();
    private static final float Height = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2640getContainerHeightD9Ej5fM();
    private static final float IconSize = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2656getIconSizeD9Ej5fM();

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m1629getHeightD9Ej5fM() {
        return Height;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1630getIconSizeD9Ej5fM() {
        return IconSize;
    }

    private FilterChipDefaults() {
    }

    public final androidx.compose.material3.SelectableChipColors filterChipColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1743772077);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(filterChipColors)1197@59368L11:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1743772077, i, -1, "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1197)");
        }
        androidx.compose.material3.SelectableChipColors defaultFilterChipColors$material3_release = getDefaultFilterChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultFilterChipColors$material3_release;
    }

    /* JADX INFO: renamed from: filterChipColors-XqyqHi0, reason: not valid java name */
    public final androidx.compose.material3.SelectableChipColors m1627filterChipColorsXqyqHi0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, androidx.compose.runtime.Composer composer, int i, int i2, int i3) {
        composer.startReplaceableGroup(-1831479801);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(filterChipColors)P(0:c#ui.graphics.Color,7:c#ui.graphics.Color,6:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,5:c#ui.graphics.Color,8:c#ui.graphics.Color,4:c#ui.graphics.Color,9:c#ui.graphics.Color,10:c#ui.graphics.Color,11:c#ui.graphics.Color)1231@61356L11:Chip.kt#uh7d8r");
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
            androidx.compose.runtime.ComposerKt.traceEventStart(-1831479801, i, i2, "androidx.compose.material3.FilterChipDefaults.filterChipColors (Chip.kt:1231)");
        }
        androidx.compose.material3.SelectableChipColors selectableChipColorsM1894copydaRQuJA = getDefaultFilterChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1894copydaRQuJA(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, jM3510getUnspecified0d7_KjU7, jM3510getUnspecified0d7_KjU8, jM3510getUnspecified0d7_KjU9, jM3510getUnspecified0d7_KjU10, jM3510getUnspecified0d7_KjU11, jM3510getUnspecified0d7_KjU12);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return selectableChipColorsM1894copydaRQuJA;
    }

    public final androidx.compose.material3.SelectableChipColors getDefaultFilterChipColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.SelectableChipColors defaultFilterChipColorsCached = colorScheme.getDefaultFilterChipColorsCached();
        if (defaultFilterChipColorsCached != null) {
            return defaultFilterChipColorsCached;
        }
        androidx.compose.material3.SelectableChipColors selectableChipColors = new androidx.compose.material3.SelectableChipColors(androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU(), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getUnselectedLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getLeadingIconUnselectedColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getTrailingIconUnselectedColor()), androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU(), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getDisabledLeadingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getDisabledTrailingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getFlatSelectedContainerColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getFlatDisabledSelectedContainerColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getSelectedLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getSelectedLeadingIconColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getSelectedTrailingIconColor()), null);
        colorScheme.setDefaultFilterChipColorsCached$material3_release(selectableChipColors);
        return selectableChipColors;
    }

    /* JADX INFO: renamed from: filterChipElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.SelectableChipElevation m1628filterChipElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-757972185);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(filterChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r");
        float fM2647getFlatContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2647getFlatContainerElevationD9Ej5fM() : f;
        float fM2651getFlatSelectedPressedContainerElevationD9Ej5fM = (i2 & 2) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2651getFlatSelectedPressedContainerElevationD9Ej5fM() : f2;
        float fM2648getFlatSelectedFocusContainerElevationD9Ej5fM = (i2 & 4) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2648getFlatSelectedFocusContainerElevationD9Ej5fM() : f3;
        float fM2649getFlatSelectedHoverContainerElevationD9Ej5fM = (i2 & 8) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2649getFlatSelectedHoverContainerElevationD9Ej5fM() : f4;
        float fM2641getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2641getDraggedContainerElevationD9Ej5fM() : f5;
        float f7 = (i2 & 32) != 0 ? fM2647getFlatContainerElevationD9Ej5fM : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-757972185, i, -1, "androidx.compose.material3.FilterChipDefaults.filterChipElevation (Chip.kt:1293)");
        }
        androidx.compose.material3.SelectableChipElevation selectableChipElevation = new androidx.compose.material3.SelectableChipElevation(fM2647getFlatContainerElevationD9Ej5fM, fM2651getFlatSelectedPressedContainerElevationD9Ej5fM, fM2648getFlatSelectedFocusContainerElevationD9Ej5fM, fM2649getFlatSelectedHoverContainerElevationD9Ej5fM, fM2641getDraggedContainerElevationD9Ej5fM, f7, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return selectableChipElevation;
    }

    /* JADX INFO: renamed from: filterChipBorder-_7El2pE, reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m1626filterChipBorder_7El2pE(boolean z, boolean z2, long j, long j2, long j3, long j4, float f, float f2, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-1138342447);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(filterChipBorder)P(4,5,0:c#ui.graphics.Color,6:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,1:c#ui.unit.Dp,7:c#ui.unit.Dp)1323@66380L5,1325@66532L5:Chip.kt#uh7d8r");
        long value = (i2 & 4) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getFlatUnselectedOutlineColor(), composer, 6) : j;
        long jM3509getTransparent0d7_KjU = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j2;
        long jM3473copywmQWz5c$default = (i2 & 16) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getFlatDisabledUnselectedOutlineColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j3;
        long jM3509getTransparent0d7_KjU2 = (i2 & 32) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j4;
        float fM2654getFlatUnselectedOutlineWidthD9Ej5fM = (i2 & 64) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2654getFlatUnselectedOutlineWidthD9Ej5fM() : f;
        float fM2650getFlatSelectedOutlineWidthD9Ej5fM = (i2 & 128) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2650getFlatSelectedOutlineWidthD9Ej5fM() : f2;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1138342447, i, -1, "androidx.compose.material3.FilterChipDefaults.filterChipBorder (Chip.kt:1330)");
        }
        if (!z) {
            value = z2 ? jM3509getTransparent0d7_KjU2 : jM3473copywmQWz5c$default;
        } else if (z2) {
            value = jM3509getTransparent0d7_KjU;
        }
        if (z2) {
            fM2654getFlatUnselectedOutlineWidthD9Ej5fM = fM2650getFlatSelectedOutlineWidthD9Ej5fM;
        }
        androidx.compose.foundation.BorderStroke borderStrokeM301BorderStrokecXLIe8U = androidx.compose.foundation.BorderStrokeKt.m301BorderStrokecXLIe8U(fM2654getFlatUnselectedOutlineWidthD9Ej5fM, value);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return borderStrokeM301BorderStrokecXLIe8U;
    }

    public final androidx.compose.material3.SelectableChipColors elevatedFilterChipColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1082953289);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedFilterChipColors)1344@67373L11:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1082953289, i, -1, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipColors (Chip.kt:1344)");
        }
        androidx.compose.material3.SelectableChipColors defaultElevatedFilterChipColors$material3_release = getDefaultElevatedFilterChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultElevatedFilterChipColors$material3_release;
    }

    /* JADX INFO: renamed from: elevatedFilterChipColors-XqyqHi0, reason: not valid java name */
    public final androidx.compose.material3.SelectableChipColors m1624elevatedFilterChipColorsXqyqHi0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, androidx.compose.runtime.Composer composer, int i, int i2, int i3) {
        composer.startReplaceableGroup(-915841711);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedFilterChipColors)P(0:c#ui.graphics.Color,7:c#ui.graphics.Color,6:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,5:c#ui.graphics.Color,8:c#ui.graphics.Color,4:c#ui.graphics.Color,9:c#ui.graphics.Color,10:c#ui.graphics.Color,11:c#ui.graphics.Color)1378@69382L11:Chip.kt#uh7d8r");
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
            androidx.compose.runtime.ComposerKt.traceEventStart(-915841711, i, i2, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipColors (Chip.kt:1378)");
        }
        androidx.compose.material3.SelectableChipColors selectableChipColorsM1894copydaRQuJA = getDefaultElevatedFilterChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1894copydaRQuJA(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, jM3510getUnspecified0d7_KjU7, jM3510getUnspecified0d7_KjU8, jM3510getUnspecified0d7_KjU9, jM3510getUnspecified0d7_KjU10, jM3510getUnspecified0d7_KjU11, jM3510getUnspecified0d7_KjU12);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return selectableChipColorsM1894copydaRQuJA;
    }

    public final androidx.compose.material3.SelectableChipColors getDefaultElevatedFilterChipColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.SelectableChipColors defaultElevatedFilterChipColorsCached = colorScheme.getDefaultElevatedFilterChipColorsCached();
        if (defaultElevatedFilterChipColorsCached != null) {
            return defaultElevatedFilterChipColorsCached;
        }
        androidx.compose.material3.SelectableChipColors selectableChipColors = new androidx.compose.material3.SelectableChipColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getElevatedUnselectedContainerColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getUnselectedLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getLeadingIconUnselectedColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getTrailingIconUnselectedColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getElevatedDisabledContainerColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getDisabledLeadingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getDisabledTrailingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getElevatedSelectedContainerColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getElevatedDisabledContainerColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getSelectedLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getSelectedLeadingIconColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getSelectedTrailingIconColor()), null);
        colorScheme.setDefaultElevatedFilterChipColorsCached$material3_release(selectableChipColors);
        return selectableChipColors;
    }

    /* JADX INFO: renamed from: elevatedFilterChipElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.SelectableChipElevation m1625elevatedFilterChipElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(684803697);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedFilterChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r");
        float fM2642getElevatedContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2642getElevatedContainerElevationD9Ej5fM() : f;
        float fM2646getElevatedPressedContainerElevationD9Ej5fM = (i2 & 2) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2646getElevatedPressedContainerElevationD9Ej5fM() : f2;
        float fM2644getElevatedFocusContainerElevationD9Ej5fM = (i2 & 4) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2644getElevatedFocusContainerElevationD9Ej5fM() : f3;
        float fM2645getElevatedHoverContainerElevationD9Ej5fM = (i2 & 8) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2645getElevatedHoverContainerElevationD9Ej5fM() : f4;
        float fM2641getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2641getDraggedContainerElevationD9Ej5fM() : f5;
        float fM2643getElevatedDisabledContainerElevationD9Ej5fM = (i2 & 32) != 0 ? androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.m2643getElevatedDisabledContainerElevationD9Ej5fM() : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(684803697, i, -1, "androidx.compose.material3.FilterChipDefaults.elevatedFilterChipElevation (Chip.kt:1440)");
        }
        androidx.compose.material3.SelectableChipElevation selectableChipElevation = new androidx.compose.material3.SelectableChipElevation(fM2642getElevatedContainerElevationD9Ej5fM, fM2646getElevatedPressedContainerElevationD9Ej5fM, fM2644getElevatedFocusContainerElevationD9Ej5fM, fM2645getElevatedHoverContainerElevationD9Ej5fM, fM2641getDraggedContainerElevationD9Ej5fM, fM2643getElevatedDisabledContainerElevationD9Ej5fM, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return selectableChipElevation;
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1598643637);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C1450@73620L5:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1598643637, i, -1, "androidx.compose.material3.FilterChipDefaults.<get-shape> (Chip.kt:1450)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.FilterChipTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }
}
