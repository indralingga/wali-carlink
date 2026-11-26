package androidx.compose.material3;

/* JADX INFO: compiled from: Card.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0014\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0015J:\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJN\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0015J:\u0010(\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010\u001cJN\u0010*\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010'J\u0017\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020/H\u0007¢\u0006\u0002\u00100J\r\u00101\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\u0015J:\u00101\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u0017H\u0007ø\u0001\u0000¢\u0006\u0004\b2\u0010\u001cJN\u00103\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010\"\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020 2\b\b\u0002\u0010%\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b4\u0010'R\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0018\u0010\u000b\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0012\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"Landroidx/compose/material3/CardDefaults;", "", "()V", "elevatedShape", "Landroidx/compose/ui/graphics/Shape;", "getElevatedShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "outlinedShape", "getOutlinedShape", "shape", "getShape", "defaultCardColors", "Landroidx/compose/material3/CardColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultCardColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/CardColors;", "defaultElevatedCardColors", "getDefaultElevatedCardColors$material3_release", "defaultOutlinedCardColors", "getDefaultOutlinedCardColors$material3_release", "cardColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/CardColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "cardColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CardColors;", "cardElevation", "Landroidx/compose/material3/CardElevation;", "defaultElevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "cardElevation-aqJV_2Y", "(FFFFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/CardElevation;", "elevatedCardColors", "elevatedCardColors-ro_MJ88", "elevatedCardElevation", "elevatedCardElevation-aqJV_2Y", "outlinedCardBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "(ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/BorderStroke;", "outlinedCardColors", "outlinedCardColors-ro_MJ88", "outlinedCardElevation", "outlinedCardElevation-aqJV_2Y", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.CardDefaults INSTANCE = new androidx.compose.material3.CardDefaults();

    private CardDefaults() {
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1266660211);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C352@16204L5:Card.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1266660211, i, -1, "androidx.compose.material3.CardDefaults.<get-shape> (Card.kt:352)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final androidx.compose.ui.graphics.Shape getElevatedShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-133496185);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C355@16341L5:Card.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-133496185, i, -1, "androidx.compose.material3.CardDefaults.<get-elevatedShape> (Card.kt:355)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final androidx.compose.ui.graphics.Shape getOutlinedShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1095404023);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C358@16478L5:Card.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1095404023, i, -1, "androidx.compose.material3.CardDefaults.<get-outlinedShape> (Card.kt:358)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    /* JADX INFO: renamed from: cardElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.CardElevation m1353cardElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-574898487);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(cardElevation)P(0:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,2:c#ui.unit.Dp,1:c#ui.unit.Dp):Card.kt#uh7d8r");
        float fM2615getContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.m2615getContainerElevationD9Ej5fM() : f;
        float fM2621getPressedContainerElevationD9Ej5fM = (i2 & 2) != 0 ? androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.m2621getPressedContainerElevationD9Ej5fM() : f2;
        float fM2618getFocusContainerElevationD9Ej5fM = (i2 & 4) != 0 ? androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.m2618getFocusContainerElevationD9Ej5fM() : f3;
        float fM2619getHoverContainerElevationD9Ej5fM = (i2 & 8) != 0 ? androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.m2619getHoverContainerElevationD9Ej5fM() : f4;
        float fM2617getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.m2617getDraggedContainerElevationD9Ej5fM() : f5;
        float fM2616getDisabledContainerElevationD9Ej5fM = (i2 & 32) != 0 ? androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.m2616getDisabledContainerElevationD9Ej5fM() : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-574898487, i, -1, "androidx.compose.material3.CardDefaults.cardElevation (Card.kt:378)");
        }
        androidx.compose.material3.CardElevation cardElevation = new androidx.compose.material3.CardElevation(fM2615getContainerElevationD9Ej5fM, fM2621getPressedContainerElevationD9Ej5fM, fM2618getFocusContainerElevationD9Ej5fM, fM2619getHoverContainerElevationD9Ej5fM, fM2617getDraggedContainerElevationD9Ej5fM, fM2616getDisabledContainerElevationD9Ej5fM, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return cardElevation;
    }

    /* JADX INFO: renamed from: elevatedCardElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.CardElevation m1355elevatedCardElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1154241939);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedCardElevation)P(0:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,2:c#ui.unit.Dp,1:c#ui.unit.Dp):Card.kt#uh7d8r");
        float fM2531getContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.m2531getContainerElevationD9Ej5fM() : f;
        float fM2537getPressedContainerElevationD9Ej5fM = (i2 & 2) != 0 ? androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.m2537getPressedContainerElevationD9Ej5fM() : f2;
        float fM2534getFocusContainerElevationD9Ej5fM = (i2 & 4) != 0 ? androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.m2534getFocusContainerElevationD9Ej5fM() : f3;
        float fM2535getHoverContainerElevationD9Ej5fM = (i2 & 8) != 0 ? androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.m2535getHoverContainerElevationD9Ej5fM() : f4;
        float fM2533getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.m2533getDraggedContainerElevationD9Ej5fM() : f5;
        float fM2532getDisabledContainerElevationD9Ej5fM = (i2 & 32) != 0 ? androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.m2532getDisabledContainerElevationD9Ej5fM() : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1154241939, i, -1, "androidx.compose.material3.CardDefaults.elevatedCardElevation (Card.kt:406)");
        }
        androidx.compose.material3.CardElevation cardElevation = new androidx.compose.material3.CardElevation(fM2531getContainerElevationD9Ej5fM, fM2537getPressedContainerElevationD9Ej5fM, fM2534getFocusContainerElevationD9Ej5fM, fM2535getHoverContainerElevationD9Ej5fM, fM2533getDraggedContainerElevationD9Ej5fM, fM2532getDisabledContainerElevationD9Ej5fM, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return cardElevation;
    }

    /* JADX INFO: renamed from: outlinedCardElevation-aqJV_2Y, reason: not valid java name */
    public final androidx.compose.material3.CardElevation m1357outlinedCardElevationaqJV_2Y(float f, float f2, float f3, float f4, float f5, float f6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-97678773);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(outlinedCardElevation)P(0:c#ui.unit.Dp,5:c#ui.unit.Dp,3:c#ui.unit.Dp,4:c#ui.unit.Dp,2:c#ui.unit.Dp,1:c#ui.unit.Dp):Card.kt#uh7d8r");
        float fM2717getContainerElevationD9Ej5fM = (i2 & 1) != 0 ? androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.m2717getContainerElevationD9Ej5fM() : f;
        float f7 = (i2 & 2) != 0 ? fM2717getContainerElevationD9Ej5fM : f2;
        float f8 = (i2 & 4) != 0 ? fM2717getContainerElevationD9Ej5fM : f3;
        float f9 = (i2 & 8) != 0 ? fM2717getContainerElevationD9Ej5fM : f4;
        float fM2719getDraggedContainerElevationD9Ej5fM = (i2 & 16) != 0 ? androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.m2719getDraggedContainerElevationD9Ej5fM() : f5;
        float fM2718getDisabledContainerElevationD9Ej5fM = (i2 & 32) != 0 ? androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.m2718getDisabledContainerElevationD9Ej5fM() : f6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-97678773, i, -1, "androidx.compose.material3.CardDefaults.outlinedCardElevation (Card.kt:434)");
        }
        androidx.compose.material3.CardElevation cardElevation = new androidx.compose.material3.CardElevation(fM2717getContainerElevationD9Ej5fM, f7, f8, f9, fM2719getDraggedContainerElevationD9Ej5fM, fM2718getDisabledContainerElevationD9Ej5fM, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return cardElevation;
    }

    public final androidx.compose.material3.CardColors cardColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1876034303);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(cardColors)448@20842L11:Card.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1876034303, i, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:448)");
        }
        androidx.compose.material3.CardColors defaultCardColors$material3_release = getDefaultCardColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultCardColors$material3_release;
    }

    /* JADX INFO: renamed from: cardColors-ro_MJ88, reason: not valid java name */
    public final androidx.compose.material3.CardColors m1352cardColorsro_MJ88(long j, long j2, long j3, long j4, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-1589582123);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(cardColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)462@21453L31,465@21651L11:Card.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM1457contentColorForek8zF_U = (i2 & 2) != 0 ? androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(jM3510getUnspecified0d7_KjU, composer, i & 14) : j2;
        long jM3510getUnspecified0d7_KjU2 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3473copywmQWz5c$default = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(jM1457contentColorForek8zF_U, 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1589582123, i, -1, "androidx.compose.material3.CardDefaults.cardColors (Card.kt:465)");
        }
        androidx.compose.material3.CardColors cardColorsM1347copyjRlVdoo = getDefaultCardColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1347copyjRlVdoo(jM3510getUnspecified0d7_KjU, jM1457contentColorForek8zF_U, jM3510getUnspecified0d7_KjU2, jM3473copywmQWz5c$default);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return cardColorsM1347copyjRlVdoo;
    }

    public final androidx.compose.material3.CardColors getDefaultCardColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.CardColors defaultCardColorsCached = colorScheme.getDefaultCardColorsCached();
        if (defaultCardColorsCached != null) {
            return defaultCardColorsCached;
        }
        androidx.compose.material3.CardColors cardColors = new androidx.compose.material3.CardColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.getContainerColor()), androidx.compose.material3.ColorSchemeKt.m1456contentColorFor4WTKRHQ(colorScheme, androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.getContainerColor())), androidx.compose.ui.graphics.ColorKt.m3519compositeOverOWjLjI(androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.getDisabledContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.m1466surfaceColorAtElevation3ABfNKs(colorScheme, androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.m2616getDisabledContainerElevationD9Ej5fM())), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.m1456contentColorFor4WTKRHQ(colorScheme, androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.FilledCardTokens.INSTANCE.getContainerColor())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultCardColorsCached$material3_release(cardColors);
        return cardColors;
    }

    public final androidx.compose.material3.CardColors elevatedCardColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1610137975);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedCardColors)498@23021L11:Card.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1610137975, i, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:498)");
        }
        androidx.compose.material3.CardColors defaultElevatedCardColors$material3_release = getDefaultElevatedCardColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultElevatedCardColors$material3_release;
    }

    /* JADX INFO: renamed from: elevatedCardColors-ro_MJ88, reason: not valid java name */
    public final androidx.compose.material3.CardColors m1354elevatedCardColorsro_MJ88(long j, long j2, long j3, long j4, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(139558303);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(elevatedCardColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)512@23689L31,515@23887L11:Card.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM1457contentColorForek8zF_U = (i2 & 2) != 0 ? androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(jM3510getUnspecified0d7_KjU, composer, i & 14) : j2;
        long jM3510getUnspecified0d7_KjU2 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3473copywmQWz5c$default = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(jM1457contentColorForek8zF_U, 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(139558303, i, -1, "androidx.compose.material3.CardDefaults.elevatedCardColors (Card.kt:515)");
        }
        androidx.compose.material3.CardColors cardColorsM1347copyjRlVdoo = getDefaultElevatedCardColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1347copyjRlVdoo(jM3510getUnspecified0d7_KjU, jM1457contentColorForek8zF_U, jM3510getUnspecified0d7_KjU2, jM3473copywmQWz5c$default);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return cardColorsM1347copyjRlVdoo;
    }

    public final androidx.compose.material3.CardColors getDefaultElevatedCardColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.CardColors defaultElevatedCardColorsCached = colorScheme.getDefaultElevatedCardColorsCached();
        if (defaultElevatedCardColorsCached != null) {
            return defaultElevatedCardColorsCached;
        }
        androidx.compose.material3.CardColors cardColors = new androidx.compose.material3.CardColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.getContainerColor()), androidx.compose.material3.ColorSchemeKt.m1456contentColorFor4WTKRHQ(colorScheme, androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.getContainerColor())), androidx.compose.ui.graphics.ColorKt.m3519compositeOverOWjLjI(androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.getDisabledContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.m1466surfaceColorAtElevation3ABfNKs(colorScheme, androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.m2532getDisabledContainerElevationD9Ej5fM())), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.m1456contentColorFor4WTKRHQ(colorScheme, androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.ElevatedCardTokens.INSTANCE.getContainerColor())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultElevatedCardColorsCached$material3_release(cardColors);
        return cardColors;
    }

    public final androidx.compose.material3.CardColors outlinedCardColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1204388929);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(outlinedCardColors)547@25299L11:Card.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1204388929, i, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:547)");
        }
        androidx.compose.material3.CardColors defaultOutlinedCardColors$material3_release = getDefaultOutlinedCardColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultOutlinedCardColors$material3_release;
    }

    /* JADX INFO: renamed from: outlinedCardColors-ro_MJ88, reason: not valid java name */
    public final androidx.compose.material3.CardColors m1356outlinedCardColorsro_MJ88(long j, long j2, long j3, long j4, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-1112362409);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(outlinedCardColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)561@25967L31,563@26097L31,564@26184L11:Card.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM1457contentColorForek8zF_U = (i2 & 2) != 0 ? androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(jM3510getUnspecified0d7_KjU, composer, i & 14) : j2;
        long jM3510getUnspecified0d7_KjU2 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3473copywmQWz5c$default = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(jM3510getUnspecified0d7_KjU, composer, i & 14), 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1112362409, i, -1, "androidx.compose.material3.CardDefaults.outlinedCardColors (Card.kt:564)");
        }
        androidx.compose.material3.CardColors cardColorsM1347copyjRlVdoo = getDefaultOutlinedCardColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1347copyjRlVdoo(jM3510getUnspecified0d7_KjU, jM1457contentColorForek8zF_U, jM3510getUnspecified0d7_KjU2, jM3473copywmQWz5c$default);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return cardColorsM1347copyjRlVdoo;
    }

    public final androidx.compose.material3.CardColors getDefaultOutlinedCardColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.CardColors defaultOutlinedCardColorsCached = colorScheme.getDefaultOutlinedCardColorsCached();
        if (defaultOutlinedCardColorsCached != null) {
            return defaultOutlinedCardColorsCached;
        }
        androidx.compose.material3.CardColors cardColors = new androidx.compose.material3.CardColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.getContainerColor()), androidx.compose.material3.ColorSchemeKt.m1456contentColorFor4WTKRHQ(colorScheme, androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.getContainerColor())), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.getContainerColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.m1456contentColorFor4WTKRHQ(colorScheme, androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.getContainerColor())), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultOutlinedCardColorsCached$material3_release(cardColors);
        return cardColors;
    }

    public final androidx.compose.foundation.BorderStroke outlinedCardBorder(boolean z, androidx.compose.runtime.Composer composer, int i, int i2) {
        long jM3519compositeOverOWjLjI;
        composer.startReplaceableGroup(-392936593);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(outlinedCardBorder)602@27787L72:Card.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            z = true;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-392936593, i, -1, "androidx.compose.material3.CardDefaults.outlinedCardBorder (Card.kt:590)");
        }
        if (z) {
            composer.startReplaceableGroup(-31426386);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "592@27395L5");
            jM3519compositeOverOWjLjI = androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.getOutlineColor(), composer, 6);
            composer.endReplaceableGroup();
        } else {
            composer.startReplaceableGroup(-31426319);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "594@27470L5,597@27615L11");
            jM3519compositeOverOWjLjI = androidx.compose.ui.graphics.ColorKt.m3519compositeOverOWjLjI(androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.getDisabledOutlineColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.m1466surfaceColorAtElevation3ABfNKs(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6), androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.m2718getDisabledContainerElevationD9Ej5fM()));
            composer.endReplaceableGroup();
        }
        composer.startReplaceableGroup(-31425948);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Card.kt#9igjgp");
        boolean zChanged = composer.changed(jM3519compositeOverOWjLjI);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = androidx.compose.foundation.BorderStrokeKt.m301BorderStrokecXLIe8U(androidx.compose.material3.tokens.OutlinedCardTokens.INSTANCE.m2723getOutlineWidthD9Ej5fM(), jM3519compositeOverOWjLjI);
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.foundation.BorderStroke borderStroke = (androidx.compose.foundation.BorderStroke) objRememberedValue;
        composer.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return borderStroke;
    }
}
