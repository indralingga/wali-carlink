package androidx.compose.material3;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\tJ:\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/RadioButtonDefaults;", "", "()V", "defaultRadioButtonColors", "Landroidx/compose/material3/RadioButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultRadioButtonColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/RadioButtonColors;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/RadioButtonColors;", "selectedColor", "Landroidx/compose/ui/graphics/Color;", "unselectedColor", "disabledSelectedColor", "disabledUnselectedColor", "colors-ro_MJ88", "(JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/RadioButtonColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RadioButtonDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.RadioButtonDefaults INSTANCE = new androidx.compose.material3.RadioButtonDefaults();

    private RadioButtonDefaults() {
    }

    public final androidx.compose.material3.RadioButtonColors colors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1191566130);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(colors)139@5810L11:RadioButton.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1191566130, i, -1, "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:139)");
        }
        androidx.compose.material3.RadioButtonColors defaultRadioButtonColors$material3_release = getDefaultRadioButtonColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultRadioButtonColors$material3_release;
    }

    /* JADX INFO: renamed from: colors-ro_MJ88, reason: not valid java name */
    public final androidx.compose.material3.RadioButtonColors m1836colorsro_MJ88(long j, long j2, long j3, long j4, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-351083046);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(colors)P(2:c#ui.graphics.Color,3:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color)158@6771L11:RadioButton.kt#uh7d8r");
        long jM3510getUnspecified0d7_KjU = (i2 & 1) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j;
        long jM3510getUnspecified0d7_KjU2 = (i2 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j2;
        long jM3510getUnspecified0d7_KjU3 = (i2 & 4) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j3;
        long jM3510getUnspecified0d7_KjU4 = (i2 & 8) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : j4;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-351083046, i, -1, "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:158)");
        }
        androidx.compose.material3.RadioButtonColors radioButtonColorsM1831copyjRlVdoo = getDefaultRadioButtonColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1831copyjRlVdoo(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return radioButtonColorsM1831copyjRlVdoo;
    }

    public final androidx.compose.material3.RadioButtonColors getDefaultRadioButtonColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.RadioButtonColors defaultRadioButtonColorsCached = colorScheme.getDefaultRadioButtonColorsCached();
        if (defaultRadioButtonColorsCached != null) {
            return defaultRadioButtonColorsCached;
        }
        androidx.compose.material3.RadioButtonColors radioButtonColors = new androidx.compose.material3.RadioButtonColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.getSelectedIconColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.getUnselectedIconColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.getDisabledSelectedIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.getDisabledUnselectedIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultRadioButtonColorsCached$material3_release(radioButtonColors);
        return radioButtonColors;
    }
}
