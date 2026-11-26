package androidx.compose.material3;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010\u0015\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010#Jb\u0010\"\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020\u00182\b\b\u0002\u0010'\u001a\u00020\u00182\b\b\u0002\u0010(\u001a\u00020\u00182\b\b\u0002\u0010)\u001a\u00020\u00182\b\b\u0002\u0010*\u001a\u00020\u00182\b\b\u0002\u0010+\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-JN\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u00042\b\b\u0002\u00101\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u00042\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u00042\b\b\u0002\u00105\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010#Jb\u00108\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020\u00182\b\b\u0002\u0010%\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020\u00182\b\b\u0002\u0010'\u001a\u00020\u00182\b\b\u0002\u0010(\u001a\u00020\u00182\b\b\u0002\u0010)\u001a\u00020\u00182\b\b\u0002\u0010*\u001a\u00020\u00182\b\b\u0002\u0010+\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b9\u0010-JN\u0010:\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u00042\b\b\u0002\u00101\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u00042\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u00104\u001a\u00020\u00042\b\b\u0002\u00105\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b;\u00107R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006<"}, d2 = {"Landroidx/compose/material3/AssistChipDefaults;", "", "()V", "Height", "Landroidx/compose/ui/unit/Dp;", "getHeight-D9Ej5fM", "()F", "F", "IconSize", "getIconSize-D9Ej5fM", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultAssistChipColors", "Landroidx/compose/material3/ChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultAssistChipColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ChipColors;", "defaultElevatedAssistChipColors", "getDefaultElevatedAssistChipColors$material3_release", "assistChipBorder", "Landroidx/compose/material3/ChipBorder;", "borderColor", "Landroidx/compose/ui/graphics/Color;", "disabledBorderColor", "borderWidth", "assistChipBorder-d_3_b6Q", "(JJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipBorder;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "assistChipBorder-h1eT-Ww", "(ZJJFLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "assistChipColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ChipColors;", "containerColor", "labelColor", "leadingIconContentColor", "trailingIconContentColor", "disabledContainerColor", "disabledLabelColor", "disabledLeadingIconContentColor", "disabledTrailingIconContentColor", "assistChipColors-oq7We08", "(JJJJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipColors;", "assistChipElevation", "Landroidx/compose/material3/ChipElevation;", "elevation", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "assistChipElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ChipElevation;", "elevatedAssistChipColors", "elevatedAssistChipColors-oq7We08", "elevatedAssistChipElevation", "elevatedAssistChipElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AssistChipDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.AssistChipDefaults INSTANCE = new androidx.compose.material3.AssistChipDefaults();
    private static final float Height = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2367getContainerHeightD9Ej5fM();
    private static final float IconSize = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2376getIconSizeD9Ej5fM();

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m1307getHeightD9Ej5fM() {
        return Height;
    }

    /* JADX INFO: renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    public final float m1308getIconSizeD9Ej5fM() {
        return IconSize;
    }

    private AssistChipDefaults() {
    }

    public final androidx.compose.material3.ChipColors assistChipColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1961061417);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(assistChipColors)952@47331L11:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1961061417, i, -1, "androidx.compose.material3.AssistChipDefaults.assistChipColors (Chip.kt:952)");
        }
        androidx.compose.material3.ChipColors defaultAssistChipColors$material3_release = getDefaultAssistChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultAssistChipColors$material3_release;
    }

    /* JADX INFO: renamed from: assistChipColors-oq7We08, reason: not valid java name */
    public final androidx.compose.material3.ChipColors m1303assistChipColorsoq7We08(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-391745725);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(assistChipColors)P(0:c#ui.graphics.Color,5:c#ui.graphics.Color,6:c#ui.graphics.Color,7:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color)977@48744L11:Chip.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM3510getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j2;
        long jM3510getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3510getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j4;
        long jM3510getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j5;
        long jM3510getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j6;
        long jM3510getUnspecified0d7_KjU7 = (i2 & 64) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j7;
        long jM3510getUnspecified0d7_KjU8 = (i2 & 128) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j8;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-391745725, i, -1, "androidx.compose.material3.AssistChipDefaults.assistChipColors (Chip.kt:977)");
        }
        androidx.compose.material3.ChipColors chipColorsM1386copyFD3wquc = getDefaultAssistChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1386copyFD3wquc(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, jM3510getUnspecified0d7_KjU7, jM3510getUnspecified0d7_KjU8);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipColorsM1386copyFD3wquc;
    }

    public final androidx.compose.material3.ChipColors getDefaultAssistChipColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.ChipColors defaultAssistChipColorsCached = colorScheme.getDefaultAssistChipColorsCached();
        if (defaultAssistChipColorsCached != null) {
            return defaultAssistChipColorsCached;
        }
        androidx.compose.material3.ChipColors chipColors = new androidx.compose.material3.ChipColors(androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU(), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getIconColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getIconColor()), androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU(), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getDisabledIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getDisabledIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultAssistChipColorsCached$material3_release(chipColors);
        return chipColors;
    }

    /* JADX INFO: renamed from: assistChipElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.ChipElevation m1304assistChipElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(245366099);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(assistChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r");
        float fM2374getFlatContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2374getFlatContainerElevationD9Ej5fM() : f;
        float f7 = (i2 & 2) != 0 ? fM2374getFlatContainerElevationD9Ej5fM : f2;
        float f8 = (i2 & 4) != 0 ? fM2374getFlatContainerElevationD9Ej5fM : f3;
        float f9 = (i2 & 8) != 0 ? fM2374getFlatContainerElevationD9Ej5fM : f4;
        float fM2368getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2368getDraggedContainerElevationD9Ej5fM() : f5;
        float f10 = (i2 & 32) != 0 ? fM2374getFlatContainerElevationD9Ej5fM : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(245366099, i, -1, "androidx.compose.material3.AssistChipDefaults.assistChipElevation (Chip.kt:1029)");
        }
        androidx.compose.material3.ChipElevation chipElevation = new androidx.compose.material3.ChipElevation(fM2374getFlatContainerElevationD9Ej5fM, f7, f8, f9, fM2368getDraggedContainerElevationD9Ej5fM, f10, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipElevation;
    }

    /* JADX INFO: renamed from: assistChipBorder-h1eT-Ww, reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m1302assistChipBorderh1eTWw(boolean z, long j, long j2, float f, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-1458649561);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(assistChipBorder)P(3,0:c#ui.graphics.Color,2:c#ui.graphics.Color,1:c#ui.unit.Dp)1049@52199L5,1050@52285L5:Chip.kt#uh7d8r");
        long value = (i2 & 2) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getFlatOutlineColor(), composer, 6) : j;
        long jM3473copywmQWz5c$default = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getFlatDisabledOutlineColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j2;
        float fM2375getFlatOutlineWidthD9Ej5fM = (i2 & 8) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2375getFlatOutlineWidthD9Ej5fM() : f;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1458649561, i, -1, "androidx.compose.material3.AssistChipDefaults.assistChipBorder (Chip.kt:1053)");
        }
        if (!z) {
            value = jM3473copywmQWz5c$default;
        }
        androidx.compose.foundation.BorderStroke borderStrokeM301BorderStrokecXLIe8U = androidx.compose.foundation.BorderStrokeKt.m301BorderStrokecXLIe8U(fM2375getFlatOutlineWidthD9Ej5fM, value);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return borderStrokeM301BorderStrokecXLIe8U;
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Maintained for binary compatibility. Use the assistChipBorder function that returns BorderStroke instead", replaceWith = @kotlin.ReplaceWith(expression = "assistChipBorder(enabled, borderColor, disabledBorderColor, borderWidth)", imports = {}))
    /* JADX INFO: renamed from: assistChipBorder-d_3_b6Q, reason: not valid java name */
    public final androidx.compose.material3.ChipBorder m1301assistChipBorderd_3_b6Q(long j, long j2, float f, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(382372847);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(assistChipBorder)P(0:c#ui.graphics.Color,2:c#ui.graphics.Color,1:c#ui.unit.Dp)1072@53313L5,1073@53399L5:Chip.kt#uh7d8r");
        long value = (i2 & 1) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getFlatOutlineColor(), composer, 6) : j;
        long jM3473copywmQWz5c$default = (i2 & 2) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getFlatDisabledOutlineColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j2;
        float fM2375getFlatOutlineWidthD9Ej5fM = (i2 & 4) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2375getFlatOutlineWidthD9Ej5fM() : f;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(382372847, i, -1, "androidx.compose.material3.AssistChipDefaults.assistChipBorder (Chip.kt:1076)");
        }
        androidx.compose.material3.ChipBorder chipBorder = new androidx.compose.material3.ChipBorder(value, jM3473copywmQWz5c$default, fM2375getFlatOutlineWidthD9Ej5fM, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipBorder;
    }

    public final androidx.compose.material3.ChipColors elevatedAssistChipColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(655175583);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedAssistChipColors)1087@53913L11:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(655175583, i, -1, "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipColors (Chip.kt:1087)");
        }
        androidx.compose.material3.ChipColors defaultElevatedAssistChipColors$material3_release = getDefaultElevatedAssistChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultElevatedAssistChipColors$material3_release;
    }

    /* JADX INFO: renamed from: elevatedAssistChipColors-oq7We08, reason: not valid java name */
    public final androidx.compose.material3.ChipColors m1305elevatedAssistChipColorsoq7We08(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-535762675);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedAssistChipColors)P(0:c#ui.graphics.Color,5:c#ui.graphics.Color,6:c#ui.graphics.Color,7:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color)1112@55342L11:Chip.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM3510getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j2;
        long jM3510getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3510getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j4;
        long jM3510getUnspecified0d7_KjU5 = (i2 & 16) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j5;
        long jM3510getUnspecified0d7_KjU6 = (i2 & 32) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j6;
        long jM3510getUnspecified0d7_KjU7 = (i2 & 64) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j7;
        long jM3510getUnspecified0d7_KjU8 = (i2 & 128) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j8;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-535762675, i, -1, "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipColors (Chip.kt:1112)");
        }
        androidx.compose.material3.ChipColors chipColorsM1386copyFD3wquc = androidx.compose.material3.SuggestionChipDefaults.INSTANCE.getDefaultElevatedSuggestionChipColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1386copyFD3wquc(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, jM3510getUnspecified0d7_KjU7, jM3510getUnspecified0d7_KjU8);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipColorsM1386copyFD3wquc;
    }

    public final androidx.compose.material3.ChipColors getDefaultElevatedAssistChipColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.ChipColors defaultElevatedAssistChipColorsCached = colorScheme.getDefaultElevatedAssistChipColorsCached();
        if (defaultElevatedAssistChipColorsCached != null) {
            return defaultElevatedAssistChipColorsCached;
        }
        androidx.compose.material3.ChipColors chipColors = new androidx.compose.material3.ChipColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getElevatedContainerColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getLabelTextColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getIconColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getIconColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getElevatedDisabledContainerColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getDisabledLabelTextColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getDisabledIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getDisabledIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultElevatedAssistChipColorsCached$material3_release(chipColors);
        return chipColors;
    }

    /* JADX INFO: renamed from: elevatedAssistChipElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.ChipElevation m1306elevatedAssistChipElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1457698077);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedAssistChipElevation)P(2:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,1:c#ui.unit.Dp,0:c#ui.unit.Dp):Chip.kt#uh7d8r");
        float fM2369getElevatedContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2369getElevatedContainerElevationD9Ej5fM() : f;
        float fM2373getElevatedPressedContainerElevationD9Ej5fM = (i2 & 2) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2373getElevatedPressedContainerElevationD9Ej5fM() : f2;
        float fM2371getElevatedFocusContainerElevationD9Ej5fM = (i2 & 4) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2371getElevatedFocusContainerElevationD9Ej5fM() : f3;
        float fM2372getElevatedHoverContainerElevationD9Ej5fM = (i2 & 8) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2372getElevatedHoverContainerElevationD9Ej5fM() : f4;
        float fM2368getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2368getDraggedContainerElevationD9Ej5fM() : f5;
        float fM2370getElevatedDisabledContainerElevationD9Ej5fM = (i2 & 32) != 0 ? androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.m2370getElevatedDisabledContainerElevationD9Ej5fM() : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1457698077, i, -1, "androidx.compose.material3.AssistChipDefaults.elevatedAssistChipElevation (Chip.kt:1164)");
        }
        androidx.compose.material3.ChipElevation chipElevation = new androidx.compose.material3.ChipElevation(fM2369getElevatedContainerElevationD9Ej5fM, fM2373getElevatedPressedContainerElevationD9Ej5fM, fM2371getElevatedFocusContainerElevationD9Ej5fM, fM2372getElevatedHoverContainerElevationD9Ej5fM, fM2368getDraggedContainerElevationD9Ej5fM, fM2370getElevatedDisabledContainerElevationD9Ej5fM, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return chipElevation;
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1988153916);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C1174@58755L5:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1988153916, i, -1, "androidx.compose.material3.AssistChipDefaults.<get-shape> (Chip.kt:1174)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.AssistChipTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }
}
