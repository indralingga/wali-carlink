package androidx.compose.material3;

/* JADX INFO: compiled from: IconButton.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015JN\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\u001c\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u0015JN\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001bJ\r\u0010 \u001a\u00020\nH\u0007¢\u0006\u0002\u0010!J:\u0010 \u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0015JN\u0010#\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010\u001bJ\u0015\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0007¢\u0006\u0002\u0010)J:\u0010*\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010\u0015J\u001f\u0010,\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020(H\u0007¢\u0006\u0002\u0010.JN\u0010/\u001a\u00020\u00172\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u0010H\u0007ø\u0001\u0000¢\u0006\u0004\b0\u0010\u001bR\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0018\u0010\t\u001a\u00020\n*\u00020\u000b8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061"}, d2 = {"Landroidx/compose/material3/IconButtonDefaults;", "", "()V", "filledShape", "Landroidx/compose/ui/graphics/Shape;", "getFilledShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "outlinedShape", "getOutlinedShape", "defaultIconButtonColors", "Landroidx/compose/material3/IconButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultIconButtonColors", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;", "filledIconButtonColors", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "disabledContainerColor", "disabledContentColor", "filledIconButtonColors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/IconButtonColors;", "filledIconToggleButtonColors", "Landroidx/compose/material3/IconToggleButtonColors;", "checkedContainerColor", "checkedContentColor", "filledIconToggleButtonColors-5tl4gsc", "(JJJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/IconToggleButtonColors;", "filledTonalIconButtonColors", "filledTonalIconButtonColors-ro_MJ88", "filledTonalIconToggleButtonColors", "filledTonalIconToggleButtonColors-5tl4gsc", "iconButtonColors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/IconButtonColors;", "iconButtonColors-ro_MJ88", "iconToggleButtonColors", "iconToggleButtonColors-5tl4gsc", "outlinedIconButtonBorder", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "outlinedIconButtonColors", "outlinedIconButtonColors-ro_MJ88", "outlinedIconToggleButtonBorder", "checked", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "outlinedIconToggleButtonColors", "outlinedIconToggleButtonColors-5tl4gsc", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IconButtonDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.IconButtonDefaults INSTANCE = new androidx.compose.material3.IconButtonDefaults();

    private IconButtonDefaults() {
    }

    public final androidx.compose.ui.graphics.Shape getFilledShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1265841879);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C540@26359L5:IconButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1265841879, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-filledShape> (IconButton.kt:540)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final androidx.compose.ui.graphics.Shape getOutlinedShape(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1327125527);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C545@26529L5:IconButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1327125527, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-outlinedShape> (IconButton.kt:545)");
        }
        androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.OutlinedIconButtonTokens.INSTANCE.getContainerShape(), composer, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return value;
    }

    public final androidx.compose.material3.IconButtonColors iconButtonColors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1519621781);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(iconButtonColors)552@26745L11,552@26757L23,553@26826L7:IconButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1519621781, i, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButton.kt:551)");
        }
        androidx.compose.material3.IconButtonColors defaultIconButtonColors = getDefaultIconButtonColors(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i << 3) & 112);
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.graphics.Color> localContentColor = androidx.compose.material3.ContentColorKt.getLocalContentColor();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localContentColor);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        long jM3484unboximpl = ((androidx.compose.ui.graphics.Color) objConsume).m3484unboximpl();
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(defaultIconButtonColors.getContentColor(), jM3484unboximpl)) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return defaultIconButtonColors;
        }
        androidx.compose.material3.IconButtonColors iconButtonColorsM1647copyjRlVdoo = defaultIconButtonColors.m1647copyjRlVdoo((5 & 1) != 0 ? defaultIconButtonColors.containerColor : 0L, (5 & 2) != 0 ? defaultIconButtonColors.contentColor : jM3484unboximpl, (5 & 4) != 0 ? defaultIconButtonColors.disabledContainerColor : 0L, (5 & 8) != 0 ? defaultIconButtonColors.disabledContentColor : androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(jM3484unboximpl, 0.38f, 0.0f, 0.0f, 0.0f, 14, null));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return iconButtonColorsM1647copyjRlVdoo;
    }

    /* JADX INFO: renamed from: iconButtonColors-ro_MJ88, reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1656iconButtonColorsro_MJ88(long j, long j2, long j3, long j4, androidx.compose.runtime.Composer composer, int i, int i2) {
        long jM3484unboximpl;
        composer.startReplaceableGroup(999008085);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(iconButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)576@27762L7,580@27984L11,580@27996L23:IconButton.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        if ((i2 & 2) != 0) {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.graphics.Color> localContentColor = androidx.compose.material3.ContentColorKt.getLocalContentColor();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume = composer.consume(localContentColor);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            jM3484unboximpl = ((androidx.compose.ui.graphics.Color) objConsume).m3484unboximpl();
        } else {
            jM3484unboximpl = j2;
        }
        long jM3510getUnspecified0d7_KjU2 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3473copywmQWz5c$default = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(jM3484unboximpl, 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(999008085, i, -1, "androidx.compose.material3.IconButtonDefaults.iconButtonColors (IconButton.kt:580)");
        }
        androidx.compose.material3.IconButtonColors iconButtonColorsM1647copyjRlVdoo = getDefaultIconButtonColors(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i >> 9) & 112).m1647copyjRlVdoo(jM3510getUnspecified0d7_KjU, jM3484unboximpl, jM3510getUnspecified0d7_KjU2, jM3473copywmQWz5c$default);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return iconButtonColorsM1647copyjRlVdoo;
    }

    public final androidx.compose.material3.IconButtonColors getDefaultIconButtonColors(androidx.compose.material3.ColorScheme colorScheme, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1437915677);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C*591@28444L7:IconButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1437915677, i, -1, "androidx.compose.material3.IconButtonDefaults.<get-defaultIconButtonColors> (IconButton.kt:589)");
        }
        androidx.compose.material3.IconButtonColors defaultIconButtonColorsCached = colorScheme.getDefaultIconButtonColorsCached();
        if (defaultIconButtonColorsCached == null) {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.graphics.Color> localContentColor = androidx.compose.material3.ContentColorKt.getLocalContentColor();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume = composer.consume(localContentColor);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            long jM3484unboximpl = ((androidx.compose.ui.graphics.Color) objConsume).m3484unboximpl();
            defaultIconButtonColorsCached = new androidx.compose.material3.IconButtonColors(androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU(), jM3484unboximpl, androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU(), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(jM3484unboximpl, 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
            colorScheme.setDefaultIconButtonColorsCached$material3_release(defaultIconButtonColorsCached);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultIconButtonColorsCached;
    }

    /* JADX INFO: renamed from: iconToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1657iconToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, androidx.compose.runtime.Composer composer, int i, int i2) {
        long jM3484unboximpl;
        composer.startReplaceableGroup(-2020719549);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(iconToggleButtonColors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)618@29723L7,623@30036L5:IconButton.kt#uh7d8r");
        long jM3509getTransparent0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j;
        if ((i2 & 2) != 0) {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.graphics.Color> localContentColor = androidx.compose.material3.ContentColorKt.getLocalContentColor();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume = composer.consume(localContentColor);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            jM3484unboximpl = ((androidx.compose.ui.graphics.Color) objConsume).m3484unboximpl();
        } else {
            jM3484unboximpl = j2;
        }
        long jM3509getTransparent0d7_KjU2 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j3;
        long jM3473copywmQWz5c$default = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(jM3484unboximpl, 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        long jM3509getTransparent0d7_KjU3 = (i2 & 16) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j5;
        long value = (i2 & 32) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.IconButtonTokens.INSTANCE.getSelectedIconColor(), composer, 6) : j6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2020719549, i, -1, "androidx.compose.material3.IconButtonDefaults.iconToggleButtonColors (IconButton.kt:625)");
        }
        androidx.compose.material3.IconToggleButtonColors iconToggleButtonColors = new androidx.compose.material3.IconToggleButtonColors(jM3509getTransparent0d7_KjU, jM3484unboximpl, jM3509getTransparent0d7_KjU2, jM3473copywmQWz5c$default, jM3509getTransparent0d7_KjU3, value, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return iconToggleButtonColors;
    }

    /* JADX INFO: renamed from: filledIconButtonColors-ro_MJ88, reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1652filledIconButtonColorsro_MJ88(long j, long j2, long j3, long j4, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-669858473);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(filledIconButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)644@31025L5,645@31062L31,646@31181L5,648@31338L5:IconButton.kt#uh7d8r");
        long value = (i2 & 1) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE.getContainerColor(), composer, 6) : j;
        long jM1457contentColorForek8zF_U = (i2 & 2) != 0 ? androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(value, composer, i & 14) : j2;
        long jM3473copywmQWz5c$default = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE.getDisabledContainerColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j3;
        long jM3473copywmQWz5c$default2 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE.getDisabledColor(), composer, 6), 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-669858473, i, -1, "androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButton.kt:651)");
        }
        androidx.compose.material3.IconButtonColors iconButtonColors = new androidx.compose.material3.IconButtonColors(value, jM1457contentColorForek8zF_U, jM3473copywmQWz5c$default, jM3473copywmQWz5c$default2, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return iconButtonColors;
    }

    /* JADX INFO: renamed from: filledIconToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1653filledIconToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1887173701);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(filledIconToggleButtonColors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)671@32478L5,674@32693L5,675@32786L5,677@32943L5,679@33101L5,680@33145L38:IconButton.kt#uh7d8r");
        long value = (i2 & 1) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE.getUnselectedContainerColor(), composer, 6) : j;
        long value2 = (i2 & 2) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE.getToggleUnselectedColor(), composer, 6) : j2;
        long jM3473copywmQWz5c$default = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE.getDisabledContainerColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j3;
        long jM3473copywmQWz5c$default2 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE.getDisabledColor(), composer, 6), 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        long value3 = (i2 & 16) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledIconButtonTokens.INSTANCE.getSelectedContainerColor(), composer, 6) : j5;
        long jM1457contentColorForek8zF_U = (i2 & 32) != 0 ? androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(value3, composer, (i >> 12) & 14) : j6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1887173701, i, -1, "androidx.compose.material3.IconButtonDefaults.filledIconToggleButtonColors (IconButton.kt:682)");
        }
        androidx.compose.material3.IconToggleButtonColors iconToggleButtonColors = new androidx.compose.material3.IconToggleButtonColors(value, value2, jM3473copywmQWz5c$default, jM3473copywmQWz5c$default2, value3, jM1457contentColorForek8zF_U, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return iconToggleButtonColors;
    }

    /* JADX INFO: renamed from: filledTonalIconButtonColors-ro_MJ88, reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1654filledTonalIconButtonColorsro_MJ88(long j, long j2, long j3, long j4, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-18532843);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(filledTonalIconButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)702@34189L5,703@34226L31,704@34350L5,706@34517L5:IconButton.kt#uh7d8r");
        long value = (i2 & 1) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE.getContainerColor(), composer, 6) : j;
        long jM1457contentColorForek8zF_U = (i2 & 2) != 0 ? androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(value, composer, i & 14) : j2;
        long jM3473copywmQWz5c$default = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE.getDisabledContainerColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j3;
        long jM3473copywmQWz5c$default2 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE.getDisabledColor(), composer, 6), 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-18532843, i, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconButtonColors (IconButton.kt:709)");
        }
        androidx.compose.material3.IconButtonColors iconButtonColors = new androidx.compose.material3.IconButtonColors(value, jM1457contentColorForek8zF_U, jM3473copywmQWz5c$default, jM3473copywmQWz5c$default2, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return iconButtonColors;
    }

    /* JADX INFO: renamed from: filledTonalIconToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1655filledTonalIconToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-19426557);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(filledTonalIconToggleButtonColors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)729@35677L5,730@35714L31,731@35838L5,733@36005L5,736@36185L5,737@36277L5:IconButton.kt#uh7d8r");
        long value = (i2 & 1) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE.getUnselectedContainerColor(), composer, 6) : j;
        long jM1457contentColorForek8zF_U = (i2 & 2) != 0 ? androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(value, composer, i & 14) : j2;
        long jM3473copywmQWz5c$default = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE.getDisabledContainerColor(), composer, 6), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j3;
        long jM3473copywmQWz5c$default2 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE.getDisabledColor(), composer, 6), 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        long value2 = (i2 & 16) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE.getSelectedContainerColor(), composer, 6) : j5;
        long value3 = (i2 & 32) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.FilledTonalIconButtonTokens.INSTANCE.getToggleSelectedColor(), composer, 6) : j6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-19426557, i, -1, "androidx.compose.material3.IconButtonDefaults.filledTonalIconToggleButtonColors (IconButton.kt:739)");
        }
        androidx.compose.material3.IconToggleButtonColors iconToggleButtonColors = new androidx.compose.material3.IconToggleButtonColors(value, jM1457contentColorForek8zF_U, jM3473copywmQWz5c$default, jM3473copywmQWz5c$default2, value2, value3, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return iconToggleButtonColors;
    }

    /* JADX INFO: renamed from: outlinedIconButtonColors-ro_MJ88, reason: not valid java name */
    public final androidx.compose.material3.IconButtonColors m1658outlinedIconButtonColorsro_MJ88(long j, long j2, long j3, long j4, androidx.compose.runtime.Composer composer, int i, int i2) {
        long jM3484unboximpl;
        composer.startReplaceableGroup(-1030517545);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(outlinedIconButtonColors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.graphics.Color,3:c#ui.graphics.Color)760@37306L7:IconButton.kt#uh7d8r");
        long jM3509getTransparent0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j;
        if ((i2 & 2) != 0) {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.graphics.Color> localContentColor = androidx.compose.material3.ContentColorKt.getLocalContentColor();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume = composer.consume(localContentColor);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            jM3484unboximpl = ((androidx.compose.ui.graphics.Color) objConsume).m3484unboximpl();
        } else {
            jM3484unboximpl = j2;
        }
        long jM3509getTransparent0d7_KjU2 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j3;
        long jM3473copywmQWz5c$default = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(jM3484unboximpl, 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1030517545, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonColors (IconButton.kt:765)");
        }
        androidx.compose.material3.IconButtonColors iconButtonColors = new androidx.compose.material3.IconButtonColors(jM3509getTransparent0d7_KjU, jM3484unboximpl, jM3509getTransparent0d7_KjU2, jM3473copywmQWz5c$default, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return iconButtonColors;
    }

    /* JADX INFO: renamed from: outlinedIconToggleButtonColors-5tl4gsc, reason: not valid java name */
    public final androidx.compose.material3.IconToggleButtonColors m1659outlinedIconToggleButtonColors5tl4gsc(long j, long j2, long j3, long j4, long j5, long j6, androidx.compose.runtime.Composer composer, int i, int i2) {
        long jM3484unboximpl;
        composer.startReplaceableGroup(2130592709);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(outlinedIconToggleButtonColors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)786@38583L7,791@38869L5,792@38913L38:IconButton.kt#uh7d8r");
        long jM3509getTransparent0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j;
        if ((i2 & 2) != 0) {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.graphics.Color> localContentColor = androidx.compose.material3.ContentColorKt.getLocalContentColor();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume = composer.consume(localContentColor);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            jM3484unboximpl = ((androidx.compose.ui.graphics.Color) objConsume).m3484unboximpl();
        } else {
            jM3484unboximpl = j2;
        }
        long jM3509getTransparent0d7_KjU2 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU() : j3;
        long jM3473copywmQWz5c$default = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(jM3484unboximpl, 0.38f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        long value = (i2 & 16) != 0 ? androidx.compose.material3.ColorSchemeKt.getValue(androidx.compose.material3.tokens.OutlinedIconButtonTokens.INSTANCE.getSelectedContainerColor(), composer, 6) : j5;
        long jM1457contentColorForek8zF_U = (i2 & 32) != 0 ? androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(value, composer, (i >> 12) & 14) : j6;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(2130592709, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonColors (IconButton.kt:794)");
        }
        androidx.compose.material3.IconToggleButtonColors iconToggleButtonColors = new androidx.compose.material3.IconToggleButtonColors(jM3509getTransparent0d7_KjU, jM3484unboximpl, jM3509getTransparent0d7_KjU2, jM3473copywmQWz5c$default, value, jM1457contentColorForek8zF_U, null);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return iconToggleButtonColors;
    }

    public final androidx.compose.foundation.BorderStroke outlinedIconToggleButtonBorder(boolean z, boolean z2, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1244729690);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(outlinedIconToggleButtonBorder)P(1)815@39783L33:IconButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1244729690, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconToggleButtonBorder (IconButton.kt:811)");
        }
        if (z2) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return null;
        }
        androidx.compose.foundation.BorderStroke borderStrokeOutlinedIconButtonBorder = outlinedIconButtonBorder(z, composer, (i & 14) | ((i >> 3) & 112));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return borderStrokeOutlinedIconButtonBorder;
    }

    public final androidx.compose.foundation.BorderStroke outlinedIconButtonBorder(boolean z, androidx.compose.runtime.Composer composer, int i) {
        long jM3473copywmQWz5c$default;
        composer.startReplaceableGroup(-511461558);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(outlinedIconButtonBorder)831@40336L108:IconButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-511461558, i, -1, "androidx.compose.material3.IconButtonDefaults.outlinedIconButtonBorder (IconButton.kt:824)");
        }
        if (z) {
            composer.startReplaceableGroup(1252616568);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "826@40159L7");
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.graphics.Color> localContentColor = androidx.compose.material3.ContentColorKt.getLocalContentColor();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume = composer.consume(localContentColor);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            jM3473copywmQWz5c$default = ((androidx.compose.ui.graphics.Color) objConsume).m3484unboximpl();
            composer.endReplaceableGroup();
        } else {
            composer.startReplaceableGroup(1252616623);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "828@40214L7");
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.graphics.Color> localContentColor2 = androidx.compose.material3.ContentColorKt.getLocalContentColor();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume2 = composer.consume(localContentColor2);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(((androidx.compose.ui.graphics.Color) objConsume2).m3484unboximpl(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            composer.endReplaceableGroup();
        }
        composer.startReplaceableGroup(1252616777);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):IconButton.kt#9igjgp");
        boolean zChanged = composer.changed(jM3473copywmQWz5c$default);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = androidx.compose.foundation.BorderStrokeKt.m301BorderStrokecXLIe8U(androidx.compose.material3.tokens.OutlinedIconButtonTokens.INSTANCE.m2727getUnselectedOutlineWidthD9Ej5fM(), jM3473copywmQWz5c$default);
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
