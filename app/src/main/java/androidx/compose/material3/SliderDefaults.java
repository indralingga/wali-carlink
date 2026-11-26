package androidx.compose.material3;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JB\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0018J3\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\u001bJ3\u0010\u0015\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\u001eJ\r\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u001fJv\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020!2\b\b\u0002\u0010%\u001a\u00020!2\b\b\u0002\u0010&\u001a\u00020!2\b\b\u0002\u0010'\u001a\u00020!2\b\b\u0002\u0010(\u001a\u00020!2\b\b\u0002\u0010)\u001a\u00020!2\b\b\u0002\u0010*\u001a\u00020!H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,JN\u0010-\u001a\u00020\t*\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u0010$\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010%\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00105R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"Landroidx/compose/material3/SliderDefaults;", "", "()V", "defaultSliderColors", "Landroidx/compose/material3/SliderColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultSliderColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SliderColors;", "Thumb", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "modifier", "Landroidx/compose/ui/Modifier;", "colors", "enabled", "", "thumbSize", "Landroidx/compose/ui/unit/DpSize;", "Thumb-9LiSoMs", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZJLandroidx/compose/runtime/Composer;II)V", "Track", "rangeSliderState", "Landroidx/compose/material3/RangeSliderState;", "(Landroidx/compose/material3/RangeSliderState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "sliderPositions", "Landroidx/compose/material3/SliderPositions;", "(Landroidx/compose/material3/SliderPositions;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "sliderState", "Landroidx/compose/material3/SliderState;", "(Landroidx/compose/material3/SliderState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/SliderColors;ZLandroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SliderColors;", "thumbColor", "Landroidx/compose/ui/graphics/Color;", "activeTrackColor", "activeTickColor", "inactiveTrackColor", "inactiveTickColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "colors-q0g_0yA", "(JJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SliderColors;", "drawTrack", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "tickFractions", "", "activeRangeStart", "", "activeRangeEnd", "drawTrack-LUBghH0", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;[FFFJJJJ)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SliderDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.SliderDefaults INSTANCE = new androidx.compose.material3.SliderDefaults();

    private SliderDefaults() {
    }

    public final androidx.compose.material3.SliderColors colors(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1376295968);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(colors)885@36081L11:Slider.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1376295968, i, -1, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:885)");
        }
        androidx.compose.material3.SliderColors defaultSliderColors$material3_release = getDefaultSliderColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return defaultSliderColors$material3_release;
    }

    /* JADX INFO: renamed from: colors-q0g_0yA, reason: not valid java name */
    public final androidx.compose.material3.SliderColors m1934colorsq0g_0yA(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, androidx.compose.runtime.Composer composer, int i, int i2, int i3) {
        composer.startReplaceableGroup(885588574);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(colors)P(9:c#ui.graphics.Color,1:c#ui.graphics.Color,0:c#ui.graphics.Color,8:c#ui.graphics.Color,7:c#ui.graphics.Color,6:c#ui.graphics.Color,3:c#ui.graphics.Color,2:c#ui.graphics.Color,5:c#ui.graphics.Color,4:c#ui.graphics.Color)926@38380L11:Slider.kt#uh7d8r");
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
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(885588574, i, i2, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:926)");
        }
        androidx.compose.material3.SliderColors sliderColorsM1917copyK518z4 = getDefaultSliderColors$material3_release(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6)).m1917copyK518z4(jM3510getUnspecified0d7_KjU, jM3510getUnspecified0d7_KjU2, jM3510getUnspecified0d7_KjU3, jM3510getUnspecified0d7_KjU4, jM3510getUnspecified0d7_KjU5, jM3510getUnspecified0d7_KjU6, jM3510getUnspecified0d7_KjU7, jM3510getUnspecified0d7_KjU8, jM3510getUnspecified0d7_KjU9, jM3510getUnspecified0d7_KjU10);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return sliderColorsM1917copyK518z4;
    }

    public final androidx.compose.material3.SliderColors getDefaultSliderColors$material3_release(androidx.compose.material3.ColorScheme colorScheme) {
        androidx.compose.material3.SliderColors defaultSliderColorsCached = colorScheme.getDefaultSliderColorsCached();
        if (defaultSliderColorsCached != null) {
            return defaultSliderColorsCached;
        }
        androidx.compose.material3.SliderColors sliderColors = new androidx.compose.material3.SliderColors(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleColor()), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getActiveTrackColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getTickMarksActiveContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getInactiveTrackColor()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getTickMarksInactiveContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.ColorKt.m3519compositeOverOWjLjI(androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getDisabledHandleColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getDisabledActiveTrackColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getTickMarksDisabledContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getDisabledInactiveTrackColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(androidx.compose.material3.ColorSchemeKt.fromToken(colorScheme, androidx.compose.material3.tokens.SliderTokens.INSTANCE.getTickMarksDisabledContainerColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.setDefaultSliderColorsCached$material3_release(sliderColors);
        return sliderColors;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0156  */
    /* JADX WARN: Code duplicated, block: B:105:0x015e  */
    /* JADX WARN: Code duplicated, block: B:108:0x017a  */
    /* JADX WARN: Code duplicated, block: B:109:0x017f  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:120:0x0200  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7 A[PHI: r3 r7 r9 r12
  0x00e7: PHI (r3v24 int) = (r3v19 int), (r3v18 int), (r3v26 int) binds: [B:89:0x0104, B:79:0x00e3, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
  0x00e7: PHI (r7v6 androidx.compose.ui.Modifier) = (r7v3 androidx.compose.ui.Modifier), (r7v2 androidx.compose.ui.Modifier), (r7v2 androidx.compose.ui.Modifier) binds: [B:89:0x0104, B:79:0x00e3, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
  0x00e7: PHI (r9v10 androidx.compose.material3.SliderColors) = 
  (r9v7 androidx.compose.material3.SliderColors)
  (r9v6 androidx.compose.material3.SliderColors)
  (r9v6 androidx.compose.material3.SliderColors)
 binds: [B:89:0x0104, B:79:0x00e3, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]
  0x00e7: PHI (r12v15 boolean) = (r12v3 boolean), (r12v2 boolean), (r12v2 boolean) binds: [B:89:0x0104, B:79:0x00e3, B:80:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x00eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:90:0x0106  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115  */
    /* JADX WARN: Code duplicated, block: B:96:0x0132  */
    /* JADX WARN: Code duplicated, block: B:99:0x014c  */
    /* JADX INFO: renamed from: Thumb-9LiSoMs, reason: not valid java name */
    public final void m1933Thumb9LiSoMs(final androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource, androidx.compose.ui.Modifier modifier, androidx.compose.material3.SliderColors sliderColors, boolean z, long j, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        androidx.compose.material3.SliderColors sliderColors2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        long j3;
        int i9;
        boolean z3;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList;
        int i10;
        boolean z4;
        androidx.compose.material3.SliderDefaults$Thumb$1$1 sliderDefaults$Thumb$1$1RememberedValue;
        float fM5795constructorimpl;
        final boolean z5;
        final androidx.compose.ui.Modifier modifier3;
        final androidx.compose.material3.SliderColors sliderColors3;
        final long j4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-290277409);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Thumb)P(2,3!,4:c#ui.unit.DpSize)982@41514L8,986@41630L46,987@41719L658,987@41685L692,1005@42576L5,1013@42846L143,1008@42630L595:Slider.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(mutableInteractionSource) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    sliderColors2 = sliderColors;
                    int i12 = composerStartRestartGroup.changed(sliderColors2) ? 256 : 128;
                    i3 |= i12;
                } else {
                    sliderColors2 = sliderColors;
                }
                i3 |= i12;
            } else {
                sliderColors2 = sliderColors;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        j2 = j;
                        if (composerStartRestartGroup.changed(j2)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i3 |= i8;
                    }
                    if ((i3 & 74899) == 74898 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 4) != 0) {
                                i3 &= -897;
                            }
                        } else {
                            if (i11 != 0) {
                                modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                            }
                            if ((i2 & 4) != 0) {
                                androidx.compose.material3.SliderColors sliderColorsColors = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                                i3 &= -897;
                                sliderColors2 = sliderColorsColors;
                            }
                            if (i4 != 0) {
                                z2 = true;
                            }
                            if (i6 != 0) {
                                j3 = androidx.compose.material3.SliderKt.ThumbSize;
                                i9 = i3;
                                z3 = z2;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                            }
                            composerStartRestartGroup.startReplaceableGroup(-1142853216);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.startReplaceableGroup(-1142853127);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                            i10 = i9 & 14;
                            if (i10 == 4) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z4 || sliderDefaults$Thumb$1$1RememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                                composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                            if (!snapshotStateList.isEmpty()) {
                                fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                            } else {
                                fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                            }
                            androidx.compose.ui.graphics.Shape value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                            long j5 = j3;
                            androidx.compose.ui.Modifier modifierHoverable$default = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                            if (!z3) {
                                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                            }
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default, fM5795constructorimpl, value, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value), composerStartRestartGroup, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z3;
                            modifier3 = modifier2;
                            sliderColors3 = sliderColors2;
                            j4 = j5;
                        }
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(-1142853216);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(-1142853127);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                        i10 = i9 & 14;
                        if (i10 == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z4) {
                            sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                            composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                        } else {
                            sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                            composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                        if (!snapshotStateList.isEmpty()) {
                            fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                        } else {
                            fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                        }
                        androidx.compose.ui.graphics.Shape value2 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                        long j6 = j3;
                        androidx.compose.ui.Modifier modifierHoverable$default2 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                        if (!z3) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        }
                        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default2, fM5795constructorimpl, value2, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value2), composerStartRestartGroup, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z3;
                        modifier3 = modifier2;
                        sliderColors3 = sliderColors2;
                        j4 = j6;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        sliderColors3 = sliderColors2;
                        z5 = z2;
                        j4 = j2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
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
                                this.$tmp2_rcvr.m1933Thumb9LiSoMs(mutableInteractionSource, modifier3, sliderColors3, z5, j4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                j2 = j;
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i3 |= i8;
                }
                if ((i3 & 74899) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors2 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors2;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors3 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors3;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1142853216);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(-1142853127);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    i10 = i9 & 14;
                    if (i10 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z4) {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    } else {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                    if (!snapshotStateList.isEmpty()) {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                    } else {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                    }
                    androidx.compose.ui.graphics.Shape value3 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                    long j7 = j3;
                    androidx.compose.ui.Modifier modifierHoverable$default3 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                    if (!z3) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default3, fM5795constructorimpl, value3, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value3), composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z3;
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    j4 = j7;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors4 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors4;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors5 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors5;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1142853216);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(-1142853127);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    i10 = i9 & 14;
                    if (i10 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z4) {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    } else {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                    if (!snapshotStateList.isEmpty()) {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                    } else {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                    }
                    androidx.compose.ui.graphics.Shape value4 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                    long j8 = j3;
                    androidx.compose.ui.Modifier modifierHoverable$default4 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                    if (!z3) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default4, fM5795constructorimpl, value4, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value4), composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z3;
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    j4 = j8;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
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
                            this.$tmp2_rcvr.m1933Thumb9LiSoMs(mutableInteractionSource, modifier3, sliderColors3, z5, j4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    j2 = j;
                    if (composerStartRestartGroup.changed(j2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i3 |= i8;
                }
                if ((i3 & 74899) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors6 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors6;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors7 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors7;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1142853216);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(-1142853127);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    i10 = i9 & 14;
                    if (i10 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z4) {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    } else {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                    if (!snapshotStateList.isEmpty()) {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                    } else {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                    }
                    androidx.compose.ui.graphics.Shape value5 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                    long j9 = j3;
                    androidx.compose.ui.Modifier modifierHoverable$default5 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                    if (!z3) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default5, fM5795constructorimpl, value5, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value5), composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z3;
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    j4 = j9;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors8 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors8;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors9 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors9;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1142853216);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(-1142853127);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    i10 = i9 & 14;
                    if (i10 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z4) {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    } else {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                    if (!snapshotStateList.isEmpty()) {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                    } else {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                    }
                    androidx.compose.ui.graphics.Shape value6 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                    long j10 = j3;
                    androidx.compose.ui.Modifier modifierHoverable$default6 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                    if (!z3) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default6, fM5795constructorimpl, value6, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value6), composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z3;
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    j4 = j10;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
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
                            this.$tmp2_rcvr.m1933Thumb9LiSoMs(mutableInteractionSource, modifier3, sliderColors3, z5, j4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            j2 = j;
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((i3 & 74899) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors10 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors10;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors11 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors11;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1142853216);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(-1142853127);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                i10 = i9 & 14;
                if (i10 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                } else {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                if (!snapshotStateList.isEmpty()) {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                } else {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                }
                androidx.compose.ui.graphics.Shape value7 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                long j11 = j3;
                androidx.compose.ui.Modifier modifierHoverable$default7 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                if (!z3) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default7, fM5795constructorimpl, value7, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value7), composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z3;
                modifier3 = modifier2;
                sliderColors3 = sliderColors2;
                j4 = j11;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors12 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors12;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors13 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors13;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1142853216);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(-1142853127);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                i10 = i9 & 14;
                if (i10 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                } else {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                if (!snapshotStateList.isEmpty()) {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                } else {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                }
                androidx.compose.ui.graphics.Shape value8 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                long j12 = j3;
                androidx.compose.ui.Modifier modifierHoverable$default8 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                if (!z3) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default8, fM5795constructorimpl, value8, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value8), composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z3;
                modifier3 = modifier2;
                sliderColors3 = sliderColors2;
                j4 = j12;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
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
                        this.$tmp2_rcvr.m1933Thumb9LiSoMs(mutableInteractionSource, modifier3, sliderColors3, z5, j4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                sliderColors2 = sliderColors;
                if (composerStartRestartGroup.changed(sliderColors2)) {
                }
                i3 |= i12;
            } else {
                sliderColors2 = sliderColors;
            }
            i3 |= i12;
        } else {
            sliderColors2 = sliderColors;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    j2 = j;
                    if (composerStartRestartGroup.changed(j2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i3 |= i8;
                }
                if ((i3 & 74899) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors14 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors14;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors15 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors15;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1142853216);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(-1142853127);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    i10 = i9 & 14;
                    if (i10 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z4) {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    } else {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                    if (!snapshotStateList.isEmpty()) {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                    } else {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                    }
                    androidx.compose.ui.graphics.Shape value9 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                    long j13 = j3;
                    androidx.compose.ui.Modifier modifierHoverable$default9 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                    if (!z3) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default9, fM5795constructorimpl, value9, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value9), composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z3;
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    j4 = j13;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors16 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors16;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    } else {
                        if (i11 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors17 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors17;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if (i6 != 0) {
                            j3 = androidx.compose.material3.SliderKt.ThumbSize;
                            i9 = i3;
                            z3 = z2;
                        } else {
                            i9 = i3;
                            z3 = z2;
                            j3 = j2;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-1142853216);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(-1142853127);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                    i10 = i9 & 14;
                    if (i10 == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z4) {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    } else {
                        sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                        composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                    if (!snapshotStateList.isEmpty()) {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                    } else {
                        fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                    }
                    androidx.compose.ui.graphics.Shape value10 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                    long j14 = j3;
                    androidx.compose.ui.Modifier modifierHoverable$default10 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                    if (!z3) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default10, fM5795constructorimpl, value10, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value10), composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z3;
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    j4 = j14;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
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
                            this.$tmp2_rcvr.m1933Thumb9LiSoMs(mutableInteractionSource, modifier3, sliderColors3, z5, j4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            j2 = j;
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((i3 & 74899) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors18 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors18;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors19 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors19;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1142853216);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(-1142853127);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                i10 = i9 & 14;
                if (i10 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                } else {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                if (!snapshotStateList.isEmpty()) {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                } else {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                }
                androidx.compose.ui.graphics.Shape value11 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                long j15 = j3;
                androidx.compose.ui.Modifier modifierHoverable$default11 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                if (!z3) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default11, fM5795constructorimpl, value11, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value11), composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z3;
                modifier3 = modifier2;
                sliderColors3 = sliderColors2;
                j4 = j15;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors110 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors110;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors111 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors111;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1142853216);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(-1142853127);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                i10 = i9 & 14;
                if (i10 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                } else {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                if (!snapshotStateList.isEmpty()) {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                } else {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                }
                androidx.compose.ui.graphics.Shape value12 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                long j16 = j3;
                androidx.compose.ui.Modifier modifierHoverable$default12 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                if (!z3) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default12, fM5795constructorimpl, value12, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value12), composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z3;
                modifier3 = modifier2;
                sliderColors3 = sliderColors2;
                j4 = j16;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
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
                        this.$tmp2_rcvr.m1933Thumb9LiSoMs(mutableInteractionSource, modifier3, sliderColors3, z5, j4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                j2 = j;
                if (composerStartRestartGroup.changed(j2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i3 |= i8;
            }
            if ((i3 & 74899) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors112 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors112;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors113 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors113;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1142853216);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(-1142853127);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                i10 = i9 & 14;
                if (i10 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                } else {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                if (!snapshotStateList.isEmpty()) {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                } else {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                }
                androidx.compose.ui.graphics.Shape value13 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                long j17 = j3;
                androidx.compose.ui.Modifier modifierHoverable$default13 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                if (!z3) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default13, fM5795constructorimpl, value13, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value13), composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z3;
                modifier3 = modifier2;
                sliderColors3 = sliderColors2;
                j4 = j17;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors114 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors114;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                } else {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors115 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors115;
                    }
                    if (i4 != 0) {
                        z2 = true;
                    }
                    if (i6 != 0) {
                        j3 = androidx.compose.material3.SliderKt.ThumbSize;
                        i9 = i3;
                        z3 = z2;
                    } else {
                        i9 = i3;
                        z3 = z2;
                        j3 = j2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
                }
                composerStartRestartGroup.startReplaceableGroup(-1142853216);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(-1142853127);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
                i10 = i9 & 14;
                if (i10 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                } else {
                    sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                    composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
                if (!snapshotStateList.isEmpty()) {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
                } else {
                    fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
                }
                androidx.compose.ui.graphics.Shape value14 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
                long j18 = j3;
                androidx.compose.ui.Modifier modifierHoverable$default14 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
                if (!z3) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default14, fM5795constructorimpl, value14, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value14), composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z3;
                modifier3 = modifier2;
                sliderColors3 = sliderColors2;
                j4 = j18;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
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
                        this.$tmp2_rcvr.m1933Thumb9LiSoMs(mutableInteractionSource, modifier3, sliderColors3, z5, j4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        j2 = j;
        if ((i2 & 32) != 0) {
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i3 |= i8;
        }
        if ((i3 & 74899) == 74898) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors116 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors116;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (i6 != 0) {
                    j3 = androidx.compose.material3.SliderKt.ThumbSize;
                    i9 = i3;
                    z3 = z2;
                } else {
                    i9 = i3;
                    z3 = z2;
                    j3 = j2;
                }
            } else {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors117 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors117;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (i6 != 0) {
                    j3 = androidx.compose.material3.SliderKt.ThumbSize;
                    i9 = i3;
                    z3 = z2;
                } else {
                    i9 = i3;
                    z3 = z2;
                    j3 = j2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1142853216);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-1142853127);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
            i10 = i9 & 14;
            if (i10 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
            } else {
                sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
            if (!snapshotStateList.isEmpty()) {
                fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
            } else {
                fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
            }
            androidx.compose.ui.graphics.Shape value15 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
            long j19 = j3;
            androidx.compose.ui.Modifier modifierHoverable$default15 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
            if (!z3) {
                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default15, fM5795constructorimpl, value15, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value15), composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            z5 = z3;
            modifier3 = modifier2;
            sliderColors3 = sliderColors2;
            j4 = j19;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors118 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors118;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (i6 != 0) {
                    j3 = androidx.compose.material3.SliderKt.ThumbSize;
                    i9 = i3;
                    z3 = z2;
                } else {
                    i9 = i3;
                    z3 = z2;
                    j3 = j2;
                }
            } else {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors119 = colors(composerStartRestartGroup, (i3 >> 15) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors119;
                }
                if (i4 != 0) {
                    z2 = true;
                }
                if (i6 != 0) {
                    j3 = androidx.compose.material3.SliderKt.ThumbSize;
                    i9 = i3;
                    z3 = z2;
                } else {
                    i9 = i3;
                    z3 = z2;
                    j3 = j2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-290277409, i9, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:985)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1142853216);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-1142853127);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Slider.kt#9igjgp");
            i10 = i9 & 14;
            if (i10 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            sliderDefaults$Thumb$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
            } else {
                sliderDefaults$Thumb$1$1RememberedValue = new androidx.compose.material3.SliderDefaults$Thumb$1$1(mutableInteractionSource, snapshotStateList, null);
                composerStartRestartGroup.updateRememberedValue(sliderDefaults$Thumb$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(mutableInteractionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) sliderDefaults$Thumb$1$1RememberedValue, composerStartRestartGroup, i10);
            if (!snapshotStateList.isEmpty()) {
                fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbPressedElevation;
            } else {
                fM5795constructorimpl = androidx.compose.material3.SliderKt.ThumbDefaultElevation;
            }
            androidx.compose.ui.graphics.Shape value16 = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.SliderTokens.INSTANCE.getHandleShape(), composerStartRestartGroup, 6);
            long j110 = j3;
            androidx.compose.ui.Modifier modifierHoverable$default16 = androidx.compose.foundation.HoverableKt.hoverable$default(androidx.compose.foundation.IndicationKt.indication(androidx.compose.foundation.layout.SizeKt.m676size6HolHcs(modifier2, j3), mutableInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.SliderTokens.INSTANCE.m2860getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4)), mutableInteractionSource, false, 2, null);
            if (!z3) {
                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(modifierHoverable$default16, fM5795constructorimpl, value16, false, 0L, 0L, 24, null), sliderColors2.m1928thumbColorvNxB06k$material3_release(z3), value16), composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            z5 = z3;
            modifier3 = modifier2;
            sliderColors3 = sliderColors2;
            j4 = j110;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Thumb$2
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
                    this.$tmp2_rcvr.m1933Thumb9LiSoMs(mutableInteractionSource, modifier3, sliderColors3, z5, j4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9 A[PHI: r4 r5 r9
  0x00c9: PHI (r4v24 int) = (r4v14 int), (r4v25 int) binds: [B:79:0x00e7, B:70:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r5v7 androidx.compose.ui.Modifier) = (r5v2 androidx.compose.ui.Modifier), (r5v9 androidx.compose.ui.Modifier) binds: [B:79:0x00e7, B:70:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r9v19 androidx.compose.material3.SliderColors) = (r9v7 androidx.compose.material3.SliderColors), (r9v6 androidx.compose.material3.SliderColors) binds: [B:79:0x00e7, B:70:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x0133  */
    /* JADX WARN: Code duplicated, block: B:87:0x0135  */
    /* JADX WARN: Code duplicated, block: B:90:0x0154  */
    /* JADX WARN: Code duplicated, block: B:92:0x015c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0182  */
    /* JADX WARN: Code duplicated, block: B:99:0x018f  */
    @kotlin.Deprecated(message = "Use version that supports slider state")
    public final void Track(final androidx.compose.material3.SliderPositions sliderPositions, androidx.compose.ui.Modifier modifier, androidx.compose.material3.SliderColors sliderColors, boolean z, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        androidx.compose.material3.SliderColors sliderColors2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        androidx.compose.ui.Modifier.Companion companion;
        boolean z3;
        int i7;
        final long jM1930trackColorWaAFU9c$material3_release;
        final long jM1930trackColorWaAFU9c$material3_release2;
        final long jM1929tickColorWaAFU9c$material3_release;
        final long jM1929tickColorWaAFU9c$material3_release2;
        androidx.compose.runtime.Composer composer2;
        boolean z4;
        boolean zChanged;
        java.lang.Object objRememberedValue;
        final androidx.compose.material3.SliderColors sliderColors3;
        final androidx.compose.ui.Modifier modifier3;
        final boolean z5;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1546713545);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Track)P(3,2)1042@44132L8,1053@44593L1870,1049@44485L1978:Slider.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(sliderPositions) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    sliderColors2 = sliderColors;
                    int i9 = composerStartRestartGroup.changed(sliderColors2) ? 256 : 128;
                    i3 |= i9;
                } else {
                    sliderColors2 = sliderColors;
                }
                i3 |= i9;
            } else {
                sliderColors2 = sliderColors;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
                if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        androidx.compose.material3.SliderColors sliderColors4 = sliderColors2;
                        i7 = i3;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1546713545, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1044)");
                        }
                        jM1930trackColorWaAFU9c$material3_release = sliderColors4.m1930trackColorWaAFU9c$material3_release(z3, false);
                        jM1930trackColorWaAFU9c$material3_release2 = sliderColors4.m1930trackColorWaAFU9c$material3_release(z3, true);
                        jM1929tickColorWaAFU9c$material3_release = sliderColors4.m1929tickColorWaAFU9c$material3_release(z3, false);
                        jM1929tickColorWaAFU9c$material3_release2 = sliderColors4.m1929tickColorWaAFU9c$material3_release(z3, true);
                        androidx.compose.ui.Modifier modifierM661height3ABfNKs = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceableGroup(-1134220194);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                        boolean zChanged2 = composer2.changed(jM1930trackColorWaAFU9c$material3_release);
                        if ((i7 & 14) == 4) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        zChanged = zChanged2 | z4 | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                        objRememberedValue = composer2.rememberedValue();
                        if (!zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    invoke2(drawScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                                    long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                                    long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                                    long j = z6 ? jOffset2 : jOffset;
                                    long j2 = z6 ? jOffset : jOffset2;
                                    float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                                    float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                                    long j3 = j2;
                                    long j4 = j;
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                    float[] tickFractions = sliderPositions.getTickFractions();
                                    androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                                    java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                                    int length = tickFractions.length;
                                    for (int i10 = 0; i10 < length; i10++) {
                                        float f3 = tickFractions[i10];
                                        java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                        java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                        if (obj == null) {
                                            obj = (java.util.List) new java.util.ArrayList();
                                            linkedHashMap.put(boolValueOf, obj);
                                        }
                                        ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                                    }
                                    long j5 = jM1929tickColorWaAFU9c$material3_release;
                                    long j6 = jM1929tickColorWaAFU9c$material3_release2;
                                    for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                        boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                        java.util.List list = (java.util.List) entry.getValue();
                                        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                        int size = list.size();
                                        int i11 = 0;
                                        while (i11 < size) {
                                            long j7 = j4;
                                            arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                            i11++;
                                            j4 = j7;
                                        }
                                        long j8 = j4;
                                        j3 = j3;
                                        androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                        j6 = j6;
                                        j4 = j8;
                                    }
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        sliderColors3 = sliderColors4;
                        modifier3 = companion;
                        z5 = z3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        companion = modifier2;
                    }
                    z3 = z2;
                    androidx.compose.material3.SliderColors sliderColors5 = sliderColors2;
                    i7 = i3;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1546713545, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1044)");
                    }
                    jM1930trackColorWaAFU9c$material3_release = sliderColors5.m1930trackColorWaAFU9c$material3_release(z3, false);
                    jM1930trackColorWaAFU9c$material3_release2 = sliderColors5.m1930trackColorWaAFU9c$material3_release(z3, true);
                    jM1929tickColorWaAFU9c$material3_release = sliderColors5.m1929tickColorWaAFU9c$material3_release(z3, false);
                    jM1929tickColorWaAFU9c$material3_release2 = sliderColors5.m1929tickColorWaAFU9c$material3_release(z3, true);
                    androidx.compose.ui.Modifier modifierM661height3ABfNKs2 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceableGroup(-1134220194);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                    boolean zChanged3 = composer2.changed(jM1930trackColorWaAFU9c$material3_release);
                    if ((i7 & 14) == 4) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    zChanged = zChanged3 | z4 | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                                long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                                long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                                long j = z6 ? jOffset2 : jOffset;
                                long j2 = z6 ? jOffset : jOffset2;
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                                float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                                long j3 = j2;
                                long j4 = j;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                float[] tickFractions = sliderPositions.getTickFractions();
                                androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                                java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                                int length = tickFractions.length;
                                for (int i10 = 0; i10 < length; i10++) {
                                    float f3 = tickFractions[i10];
                                    java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                    java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                    if (obj == null) {
                                        obj = (java.util.List) new java.util.ArrayList();
                                        linkedHashMap.put(boolValueOf, obj);
                                    }
                                    ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                                }
                                long j5 = jM1929tickColorWaAFU9c$material3_release;
                                long j6 = jM1929tickColorWaAFU9c$material3_release2;
                                for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                    boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                    java.util.List list = (java.util.List) entry.getValue();
                                    java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                    int size = list.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        long j7 = j4;
                                        arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                        i11++;
                                        j4 = j7;
                                    }
                                    long j8 = j4;
                                    j3 = j3;
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                    j6 = j6;
                                    j4 = j8;
                                }
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                                long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                                long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                                long j = z6 ? jOffset2 : jOffset;
                                long j2 = z6 ? jOffset : jOffset2;
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                                float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                                long j3 = j2;
                                long j4 = j;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                float[] tickFractions = sliderPositions.getTickFractions();
                                androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                                java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                                int length = tickFractions.length;
                                for (int i10 = 0; i10 < length; i10++) {
                                    float f3 = tickFractions[i10];
                                    java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                    java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                    if (obj == null) {
                                        obj = (java.util.List) new java.util.ArrayList();
                                        linkedHashMap.put(boolValueOf, obj);
                                    }
                                    ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                                }
                                long j5 = jM1929tickColorWaAFU9c$material3_release;
                                long j6 = jM1929tickColorWaAFU9c$material3_release2;
                                for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                    boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                    java.util.List list = (java.util.List) entry.getValue();
                                    java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                    int size = list.size();
                                    int i11 = 0;
                                    while (i11 < size) {
                                        long j7 = j4;
                                        arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                        i11++;
                                        j4 = j7;
                                    }
                                    long j8 = j4;
                                    j3 = j3;
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                    j6 = j6;
                                    j4 = j8;
                                }
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer2.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs2, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    sliderColors3 = sliderColors5;
                    modifier3 = companion;
                    z5 = z3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    z5 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                            androidx.compose.material3.SliderDefaults.this.Track(sliderPositions, modifier3, sliderColors3, z5, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors2 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors3 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors3;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors6 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1546713545, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1044)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors6.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors6.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors6.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors6.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs3 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134220194);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                boolean zChanged4 = composer2.changed(jM1930trackColorWaAFU9c$material3_release);
                if ((i7 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zChanged = zChanged4 | z4 | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                            long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long j = z6 ? jOffset2 : jOffset;
                            long j2 = z6 ? jOffset : jOffset2;
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                            float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                            long j3 = j2;
                            long j4 = j;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            float[] tickFractions = sliderPositions.getTickFractions();
                            androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                            int length = tickFractions.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                float f3 = tickFractions[i10];
                                java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                if (obj == null) {
                                    obj = (java.util.List) new java.util.ArrayList();
                                    linkedHashMap.put(boolValueOf, obj);
                                }
                                ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                            }
                            long j5 = jM1929tickColorWaAFU9c$material3_release;
                            long j6 = jM1929tickColorWaAFU9c$material3_release2;
                            for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                java.util.List list = (java.util.List) entry.getValue();
                                java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                int size = list.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    long j7 = j4;
                                    arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                    i11++;
                                    j4 = j7;
                                }
                                long j8 = j4;
                                j3 = j3;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                j6 = j6;
                                j4 = j8;
                            }
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                            long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long j = z6 ? jOffset2 : jOffset;
                            long j2 = z6 ? jOffset : jOffset2;
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                            float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                            long j3 = j2;
                            long j4 = j;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            float[] tickFractions = sliderPositions.getTickFractions();
                            androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                            int length = tickFractions.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                float f3 = tickFractions[i10];
                                java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                if (obj == null) {
                                    obj = (java.util.List) new java.util.ArrayList();
                                    linkedHashMap.put(boolValueOf, obj);
                                }
                                ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                            }
                            long j5 = jM1929tickColorWaAFU9c$material3_release;
                            long j6 = jM1929tickColorWaAFU9c$material3_release2;
                            for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                java.util.List list = (java.util.List) entry.getValue();
                                java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                int size = list.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    long j7 = j4;
                                    arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                    i11++;
                                    j4 = j7;
                                }
                                long j8 = j4;
                                j3 = j3;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                j6 = j6;
                                j4 = j8;
                            }
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs3, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                sliderColors3 = sliderColors6;
                modifier3 = companion;
                z5 = z3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors4 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors4;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors5 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors5;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors7 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1546713545, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1044)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors7.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors7.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors7.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors7.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs4 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134220194);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                boolean zChanged5 = composer2.changed(jM1930trackColorWaAFU9c$material3_release);
                if ((i7 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zChanged = zChanged5 | z4 | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                            long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long j = z6 ? jOffset2 : jOffset;
                            long j2 = z6 ? jOffset : jOffset2;
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                            float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                            long j3 = j2;
                            long j4 = j;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            float[] tickFractions = sliderPositions.getTickFractions();
                            androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                            int length = tickFractions.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                float f3 = tickFractions[i10];
                                java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                if (obj == null) {
                                    obj = (java.util.List) new java.util.ArrayList();
                                    linkedHashMap.put(boolValueOf, obj);
                                }
                                ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                            }
                            long j5 = jM1929tickColorWaAFU9c$material3_release;
                            long j6 = jM1929tickColorWaAFU9c$material3_release2;
                            for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                java.util.List list = (java.util.List) entry.getValue();
                                java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                int size = list.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    long j7 = j4;
                                    arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                    i11++;
                                    j4 = j7;
                                }
                                long j8 = j4;
                                j3 = j3;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                j6 = j6;
                                j4 = j8;
                            }
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                            long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long j = z6 ? jOffset2 : jOffset;
                            long j2 = z6 ? jOffset : jOffset2;
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                            float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                            long j3 = j2;
                            long j4 = j;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            float[] tickFractions = sliderPositions.getTickFractions();
                            androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                            int length = tickFractions.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                float f3 = tickFractions[i10];
                                java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                if (obj == null) {
                                    obj = (java.util.List) new java.util.ArrayList();
                                    linkedHashMap.put(boolValueOf, obj);
                                }
                                ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                            }
                            long j5 = jM1929tickColorWaAFU9c$material3_release;
                            long j6 = jM1929tickColorWaAFU9c$material3_release2;
                            for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                java.util.List list = (java.util.List) entry.getValue();
                                java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                int size = list.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    long j7 = j4;
                                    arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                    i11++;
                                    j4 = j7;
                                }
                                long j8 = j4;
                                j3 = j3;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                j6 = j6;
                                j4 = j8;
                            }
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs4, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                sliderColors3 = sliderColors7;
                modifier3 = companion;
                z5 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                        androidx.compose.material3.SliderDefaults.this.Track(sliderPositions, modifier3, sliderColors3, z5, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                sliderColors2 = sliderColors;
                if (composerStartRestartGroup.changed(sliderColors2)) {
                }
                i3 |= i9;
            } else {
                sliderColors2 = sliderColors;
            }
            i3 |= i9;
        } else {
            sliderColors2 = sliderColors;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors6 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors6;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors7 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors7;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors8 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1546713545, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1044)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors8.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors8.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors8.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors8.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs5 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134220194);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                boolean zChanged6 = composer2.changed(jM1930trackColorWaAFU9c$material3_release);
                if ((i7 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zChanged = zChanged6 | z4 | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                            long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long j = z6 ? jOffset2 : jOffset;
                            long j2 = z6 ? jOffset : jOffset2;
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                            float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                            long j3 = j2;
                            long j4 = j;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            float[] tickFractions = sliderPositions.getTickFractions();
                            androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                            int length = tickFractions.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                float f3 = tickFractions[i10];
                                java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                if (obj == null) {
                                    obj = (java.util.List) new java.util.ArrayList();
                                    linkedHashMap.put(boolValueOf, obj);
                                }
                                ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                            }
                            long j5 = jM1929tickColorWaAFU9c$material3_release;
                            long j6 = jM1929tickColorWaAFU9c$material3_release2;
                            for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                java.util.List list = (java.util.List) entry.getValue();
                                java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                int size = list.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    long j7 = j4;
                                    arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                    i11++;
                                    j4 = j7;
                                }
                                long j8 = j4;
                                j3 = j3;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                j6 = j6;
                                j4 = j8;
                            }
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                            long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long j = z6 ? jOffset2 : jOffset;
                            long j2 = z6 ? jOffset : jOffset2;
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                            float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                            long j3 = j2;
                            long j4 = j;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            float[] tickFractions = sliderPositions.getTickFractions();
                            androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                            int length = tickFractions.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                float f3 = tickFractions[i10];
                                java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                if (obj == null) {
                                    obj = (java.util.List) new java.util.ArrayList();
                                    linkedHashMap.put(boolValueOf, obj);
                                }
                                ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                            }
                            long j5 = jM1929tickColorWaAFU9c$material3_release;
                            long j6 = jM1929tickColorWaAFU9c$material3_release2;
                            for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                java.util.List list = (java.util.List) entry.getValue();
                                java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                int size = list.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    long j7 = j4;
                                    arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                    i11++;
                                    j4 = j7;
                                }
                                long j8 = j4;
                                j3 = j3;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                j6 = j6;
                                j4 = j8;
                            }
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs5, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                sliderColors3 = sliderColors8;
                modifier3 = companion;
                z5 = z3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors8 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors8;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors9 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors9;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors9 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1546713545, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1044)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors9.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors9.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors9.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors9.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs6 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134220194);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                boolean zChanged7 = composer2.changed(jM1930trackColorWaAFU9c$material3_release);
                if ((i7 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zChanged = zChanged7 | z4 | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                            long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long j = z6 ? jOffset2 : jOffset;
                            long j2 = z6 ? jOffset : jOffset2;
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                            float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                            long j3 = j2;
                            long j4 = j;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            float[] tickFractions = sliderPositions.getTickFractions();
                            androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                            int length = tickFractions.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                float f3 = tickFractions[i10];
                                java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                if (obj == null) {
                                    obj = (java.util.List) new java.util.ArrayList();
                                    linkedHashMap.put(boolValueOf, obj);
                                }
                                ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                            }
                            long j5 = jM1929tickColorWaAFU9c$material3_release;
                            long j6 = jM1929tickColorWaAFU9c$material3_release2;
                            for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                java.util.List list = (java.util.List) entry.getValue();
                                java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                int size = list.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    long j7 = j4;
                                    arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                    i11++;
                                    j4 = j7;
                                }
                                long j8 = j4;
                                j3 = j3;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                j6 = j6;
                                j4 = j8;
                            }
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                            long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                            long j = z6 ? jOffset2 : jOffset;
                            long j2 = z6 ? jOffset : jOffset2;
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                            float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                            long j3 = j2;
                            long j4 = j;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            float[] tickFractions = sliderPositions.getTickFractions();
                            androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                            int length = tickFractions.length;
                            for (int i10 = 0; i10 < length; i10++) {
                                float f3 = tickFractions[i10];
                                java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                                java.lang.Object obj = linkedHashMap.get(boolValueOf);
                                if (obj == null) {
                                    obj = (java.util.List) new java.util.ArrayList();
                                    linkedHashMap.put(boolValueOf, obj);
                                }
                                ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                            }
                            long j5 = jM1929tickColorWaAFU9c$material3_release;
                            long j6 = jM1929tickColorWaAFU9c$material3_release2;
                            for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                                boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                                java.util.List list = (java.util.List) entry.getValue();
                                java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                                int size = list.size();
                                int i11 = 0;
                                while (i11 < size) {
                                    long j7 = j4;
                                    arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                    i11++;
                                    j4 = j7;
                                }
                                long j8 = j4;
                                j3 = j3;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                                j6 = j6;
                                j4 = j8;
                            }
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs6, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                sliderColors3 = sliderColors9;
                modifier3 = companion;
                z5 = z3;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                        androidx.compose.material3.SliderDefaults.this.Track(sliderPositions, modifier3, sliderColors3, z5, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors10 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors10;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors11 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors11;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            }
            androidx.compose.material3.SliderColors sliderColors10 = sliderColors2;
            i7 = i3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1546713545, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1044)");
            }
            jM1930trackColorWaAFU9c$material3_release = sliderColors10.m1930trackColorWaAFU9c$material3_release(z3, false);
            jM1930trackColorWaAFU9c$material3_release2 = sliderColors10.m1930trackColorWaAFU9c$material3_release(z3, true);
            jM1929tickColorWaAFU9c$material3_release = sliderColors10.m1929tickColorWaAFU9c$material3_release(z3, false);
            jM1929tickColorWaAFU9c$material3_release2 = sliderColors10.m1929tickColorWaAFU9c$material3_release(z3, true);
            androidx.compose.ui.Modifier modifierM661height3ABfNKs7 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
            composer2 = composerStartRestartGroup;
            composer2.startReplaceableGroup(-1134220194);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
            boolean zChanged8 = composer2.changed(jM1930trackColorWaAFU9c$material3_release);
            if ((i7 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            zChanged = zChanged8 | z4 | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
            objRememberedValue = composer2.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                        long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                        long j = z6 ? jOffset2 : jOffset;
                        long j2 = z6 ? jOffset : jOffset2;
                        float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                        float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                        long j3 = j2;
                        long j4 = j;
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        float[] tickFractions = sliderPositions.getTickFractions();
                        androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                        int length = tickFractions.length;
                        for (int i10 = 0; i10 < length; i10++) {
                            float f3 = tickFractions[i10];
                            java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                            java.lang.Object obj = linkedHashMap.get(boolValueOf);
                            if (obj == null) {
                                obj = (java.util.List) new java.util.ArrayList();
                                linkedHashMap.put(boolValueOf, obj);
                            }
                            ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                        }
                        long j5 = jM1929tickColorWaAFU9c$material3_release;
                        long j6 = jM1929tickColorWaAFU9c$material3_release2;
                        for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                            boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                            java.util.List list = (java.util.List) entry.getValue();
                            java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                            int size = list.size();
                            int i11 = 0;
                            while (i11 < size) {
                                long j7 = j4;
                                arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                i11++;
                                j4 = j7;
                            }
                            long j8 = j4;
                            j3 = j3;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            j6 = j6;
                            j4 = j8;
                        }
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                        long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                        long j = z6 ? jOffset2 : jOffset;
                        long j2 = z6 ? jOffset : jOffset2;
                        float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                        float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                        long j3 = j2;
                        long j4 = j;
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        float[] tickFractions = sliderPositions.getTickFractions();
                        androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                        int length = tickFractions.length;
                        for (int i10 = 0; i10 < length; i10++) {
                            float f3 = tickFractions[i10];
                            java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                            java.lang.Object obj = linkedHashMap.get(boolValueOf);
                            if (obj == null) {
                                obj = (java.util.List) new java.util.ArrayList();
                                linkedHashMap.put(boolValueOf, obj);
                            }
                            ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                        }
                        long j5 = jM1929tickColorWaAFU9c$material3_release;
                        long j6 = jM1929tickColorWaAFU9c$material3_release2;
                        for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                            boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                            java.util.List list = (java.util.List) entry.getValue();
                            java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                            int size = list.size();
                            int i11 = 0;
                            while (i11 < size) {
                                long j7 = j4;
                                arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                i11++;
                                j4 = j7;
                            }
                            long j8 = j4;
                            j3 = j3;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            j6 = j6;
                            j4 = j8;
                        }
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer2.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs7, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            sliderColors3 = sliderColors10;
            modifier3 = companion;
            z5 = z3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors12 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors12;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors13 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors13;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            }
            androidx.compose.material3.SliderColors sliderColors11 = sliderColors2;
            i7 = i3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1546713545, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1044)");
            }
            jM1930trackColorWaAFU9c$material3_release = sliderColors11.m1930trackColorWaAFU9c$material3_release(z3, false);
            jM1930trackColorWaAFU9c$material3_release2 = sliderColors11.m1930trackColorWaAFU9c$material3_release(z3, true);
            jM1929tickColorWaAFU9c$material3_release = sliderColors11.m1929tickColorWaAFU9c$material3_release(z3, false);
            jM1929tickColorWaAFU9c$material3_release2 = sliderColors11.m1929tickColorWaAFU9c$material3_release(z3, true);
            androidx.compose.ui.Modifier modifierM661height3ABfNKs8 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
            composer2 = composerStartRestartGroup;
            composer2.startReplaceableGroup(-1134220194);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
            boolean zChanged9 = composer2.changed(jM1930trackColorWaAFU9c$material3_release);
            if ((i7 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            zChanged = zChanged9 | z4 | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
            objRememberedValue = composer2.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                        long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                        long j = z6 ? jOffset2 : jOffset;
                        long j2 = z6 ? jOffset : jOffset2;
                        float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                        float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                        long j3 = j2;
                        long j4 = j;
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        float[] tickFractions = sliderPositions.getTickFractions();
                        androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                        int length = tickFractions.length;
                        for (int i10 = 0; i10 < length; i10++) {
                            float f3 = tickFractions[i10];
                            java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                            java.lang.Object obj = linkedHashMap.get(boolValueOf);
                            if (obj == null) {
                                obj = (java.util.List) new java.util.ArrayList();
                                linkedHashMap.put(boolValueOf, obj);
                            }
                            ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                        }
                        long j5 = jM1929tickColorWaAFU9c$material3_release;
                        long j6 = jM1929tickColorWaAFU9c$material3_release2;
                        for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                            boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                            java.util.List list = (java.util.List) entry.getValue();
                            java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                            int size = list.size();
                            int i11 = 0;
                            while (i11 < size) {
                                long j7 = j4;
                                arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                i11++;
                                j4 = j7;
                            }
                            long j8 = j4;
                            j3 = j3;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            j6 = j6;
                            j4 = j8;
                        }
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        boolean z6 = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
                        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                        long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
                        long j = z6 ? jOffset2 : jOffset;
                        long j2 = z6 ? jOffset : jOffset2;
                        float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
                        float f2 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
                        long j3 = j2;
                        long j4 = j;
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release, j, j2, f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, jM1930trackColorWaAFU9c$material3_release2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getStart().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j4) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j3) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j4)) * sliderPositions.getActiveRange().getEndInclusive().floatValue()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f2, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                        float[] tickFractions = sliderPositions.getTickFractions();
                        androidx.compose.material3.SliderPositions sliderPositions2 = sliderPositions;
                        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
                        int length = tickFractions.length;
                        for (int i10 = 0; i10 < length; i10++) {
                            float f3 = tickFractions[i10];
                            java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(f3 > sliderPositions2.getActiveRange().getEndInclusive().floatValue() || f3 < sliderPositions2.getActiveRange().getStart().floatValue());
                            java.lang.Object obj = linkedHashMap.get(boolValueOf);
                            if (obj == null) {
                                obj = (java.util.List) new java.util.ArrayList();
                                linkedHashMap.put(boolValueOf, obj);
                            }
                            ((java.util.List) obj).add(java.lang.Float.valueOf(f3));
                        }
                        long j5 = jM1929tickColorWaAFU9c$material3_release;
                        long j6 = jM1929tickColorWaAFU9c$material3_release2;
                        for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
                            boolean zBooleanValue = ((java.lang.Boolean) entry.getKey()).booleanValue();
                            java.util.List list = (java.util.List) entry.getValue();
                            java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
                            int size = list.size();
                            int i11 = 0;
                            while (i11 < size) {
                                long j7 = j4;
                                arrayList.add(androidx.compose.ui.geometry.Offset.m3222boximpl(androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j7, j3, ((java.lang.Number) list.get(i11)).floatValue())), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()))));
                                i11++;
                                j4 = j7;
                            }
                            long j8 = j4;
                            j3 = j3;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4015drawPointsF8ZwMP8$default(drawScope, arrayList, androidx.compose.ui.graphics.PointMode.INSTANCE.m3779getPointsr_lszbg(), zBooleanValue ? j5 : j6, f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
                            j6 = j6;
                            j4 = j8;
                        }
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer2.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs8, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            sliderColors3 = sliderColors11;
            modifier3 = companion;
            z5 = z3;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                    invoke(composer3, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                    androidx.compose.material3.SliderDefaults.this.Track(sliderPositions, modifier3, sliderColors3, z5, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9 A[PHI: r4 r5 r9
  0x00c9: PHI (r4v20 int) = (r4v14 int), (r4v21 int) binds: [B:79:0x00e7, B:70:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r5v7 androidx.compose.ui.Modifier) = (r5v2 androidx.compose.ui.Modifier), (r5v9 androidx.compose.ui.Modifier) binds: [B:79:0x00e7, B:70:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r9v20 androidx.compose.material3.SliderColors) = (r9v7 androidx.compose.material3.SliderColors), (r9v6 androidx.compose.material3.SliderColors) binds: [B:79:0x00e7, B:70:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x0130  */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Code duplicated, block: B:92:0x0159  */
    /* JADX WARN: Code duplicated, block: B:95:0x017c  */
    /* JADX WARN: Code duplicated, block: B:99:0x018a  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00b0, please report this as an issue */
    public final void Track(final androidx.compose.material3.SliderState sliderState, androidx.compose.ui.Modifier modifier, androidx.compose.material3.SliderColors sliderColors, boolean z, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        androidx.compose.material3.SliderColors sliderColors2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        androidx.compose.ui.Modifier.Companion companion;
        boolean z3;
        int i7;
        final long jM1930trackColorWaAFU9c$material3_release;
        final long jM1930trackColorWaAFU9c$material3_release2;
        final long jM1929tickColorWaAFU9c$material3_release;
        final long jM1929tickColorWaAFU9c$material3_release2;
        androidx.compose.runtime.Composer composer2;
        boolean zChanged;
        java.lang.Object objRememberedValue;
        final androidx.compose.ui.Modifier modifier3;
        final boolean z4;
        final androidx.compose.material3.SliderColors sliderColors3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(593554206);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Track)P(3,2)1120@47223L8,1131@47683L300,1127@47575L408:Slider.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(sliderState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    sliderColors2 = sliderColors;
                    int i9 = composerStartRestartGroup.changed(sliderColors2) ? 256 : 128;
                    i3 |= i9;
                } else {
                    sliderColors2 = sliderColors;
                }
                i3 |= i9;
            } else {
                sliderColors2 = sliderColors;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
                if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        androidx.compose.material3.SliderColors sliderColors4 = sliderColors2;
                        i7 = i3;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(593554206, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1122)");
                        }
                        jM1930trackColorWaAFU9c$material3_release = sliderColors4.m1930trackColorWaAFU9c$material3_release(z3, false);
                        jM1930trackColorWaAFU9c$material3_release2 = sliderColors4.m1930trackColorWaAFU9c$material3_release(z3, true);
                        jM1929tickColorWaAFU9c$material3_release = sliderColors4.m1929tickColorWaAFU9c$material3_release(z3, false);
                        jM1929tickColorWaAFU9c$material3_release2 = sliderColors4.m1929tickColorWaAFU9c$material3_release(z3, true);
                        androidx.compose.ui.Modifier modifierM661height3ABfNKs = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceableGroup(-1134217104);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                        androidx.compose.ui.Modifier modifier4 = companion;
                        zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                        objRememberedValue = composer2.rememberedValue();
                        if (!zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    invoke2(drawScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        z4 = z3;
                        sliderColors3 = sliderColors4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        companion = modifier2;
                    }
                    z3 = z2;
                    androidx.compose.material3.SliderColors sliderColors5 = sliderColors2;
                    i7 = i3;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(593554206, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1122)");
                    }
                    jM1930trackColorWaAFU9c$material3_release = sliderColors5.m1930trackColorWaAFU9c$material3_release(z3, false);
                    jM1930trackColorWaAFU9c$material3_release2 = sliderColors5.m1930trackColorWaAFU9c$material3_release(z3, true);
                    jM1929tickColorWaAFU9c$material3_release = sliderColors5.m1929tickColorWaAFU9c$material3_release(z3, false);
                    jM1929tickColorWaAFU9c$material3_release2 = sliderColors5.m1929tickColorWaAFU9c$material3_release(z3, true);
                    androidx.compose.ui.Modifier modifierM661height3ABfNKs2 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceableGroup(-1134217104);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                    androidx.compose.ui.Modifier modifier5 = companion;
                    zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer2.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs2, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier5;
                    z4 = z3;
                    sliderColors3 = sliderColors5;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    z4 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                            androidx.compose.material3.SliderDefaults.this.Track(sliderState, modifier3, sliderColors3, z4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors2 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors3 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors3;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors6 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(593554206, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1122)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors6.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors6.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors6.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors6.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs3 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134217104);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                androidx.compose.ui.Modifier modifier6 = companion;
                zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs3, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier6;
                z4 = z3;
                sliderColors3 = sliderColors6;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors4 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors4;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors5 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors5;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors7 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(593554206, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1122)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors7.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors7.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors7.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors7.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs4 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134217104);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                androidx.compose.ui.Modifier modifier7 = companion;
                zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs4, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier7;
                z4 = z3;
                sliderColors3 = sliderColors7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                        androidx.compose.material3.SliderDefaults.this.Track(sliderState, modifier3, sliderColors3, z4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                sliderColors2 = sliderColors;
                if (composerStartRestartGroup.changed(sliderColors2)) {
                }
                i3 |= i9;
            } else {
                sliderColors2 = sliderColors;
            }
            i3 |= i9;
        } else {
            sliderColors2 = sliderColors;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors6 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors6;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors7 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors7;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors8 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(593554206, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1122)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors8.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors8.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors8.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors8.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs5 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134217104);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                androidx.compose.ui.Modifier modifier8 = companion;
                zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs5, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier8;
                z4 = z3;
                sliderColors3 = sliderColors8;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors8 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors8;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors9 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors9;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors9 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(593554206, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1122)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors9.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors9.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors9.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors9.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs6 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134217104);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                androidx.compose.ui.Modifier modifier9 = companion;
                zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs6, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier9;
                z4 = z3;
                sliderColors3 = sliderColors9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                        androidx.compose.material3.SliderDefaults.this.Track(sliderState, modifier3, sliderColors3, z4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors10 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors10;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors11 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors11;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            }
            androidx.compose.material3.SliderColors sliderColors10 = sliderColors2;
            i7 = i3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(593554206, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1122)");
            }
            jM1930trackColorWaAFU9c$material3_release = sliderColors10.m1930trackColorWaAFU9c$material3_release(z3, false);
            jM1930trackColorWaAFU9c$material3_release2 = sliderColors10.m1930trackColorWaAFU9c$material3_release(z3, true);
            jM1929tickColorWaAFU9c$material3_release = sliderColors10.m1929tickColorWaAFU9c$material3_release(z3, false);
            jM1929tickColorWaAFU9c$material3_release2 = sliderColors10.m1929tickColorWaAFU9c$material3_release(z3, true);
            androidx.compose.ui.Modifier modifierM661height3ABfNKs7 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
            composer2 = composerStartRestartGroup;
            composer2.startReplaceableGroup(-1134217104);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
            androidx.compose.ui.Modifier modifier10 = companion;
            zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
            objRememberedValue = composer2.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer2.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs7, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier3 = modifier10;
            z4 = z3;
            sliderColors3 = sliderColors10;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors12 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors12;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors13 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors13;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            }
            androidx.compose.material3.SliderColors sliderColors11 = sliderColors2;
            i7 = i3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(593554206, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1122)");
            }
            jM1930trackColorWaAFU9c$material3_release = sliderColors11.m1930trackColorWaAFU9c$material3_release(z3, false);
            jM1930trackColorWaAFU9c$material3_release2 = sliderColors11.m1930trackColorWaAFU9c$material3_release(z3, true);
            jM1929tickColorWaAFU9c$material3_release = sliderColors11.m1929tickColorWaAFU9c$material3_release(z3, false);
            jM1929tickColorWaAFU9c$material3_release2 = sliderColors11.m1929tickColorWaAFU9c$material3_release(z3, true);
            androidx.compose.ui.Modifier modifierM661height3ABfNKs8 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
            composer2 = composerStartRestartGroup;
            composer2.startReplaceableGroup(-1134217104);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
            androidx.compose.ui.Modifier modifier11 = companion;
            zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
            objRememberedValue = composer2.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, sliderState.getTickFractions(), 0.0f, sliderState.getCoercedValueAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer2.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs8, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier3 = modifier11;
            z4 = z3;
            sliderColors3 = sliderColors11;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                    invoke(composer3, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                    androidx.compose.material3.SliderDefaults.this.Track(sliderState, modifier3, sliderColors3, z4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9 A[PHI: r4 r5 r9
  0x00c9: PHI (r4v20 int) = (r4v14 int), (r4v21 int) binds: [B:79:0x00e7, B:70:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r5v7 androidx.compose.ui.Modifier) = (r5v2 androidx.compose.ui.Modifier), (r5v9 androidx.compose.ui.Modifier) binds: [B:79:0x00e7, B:70:0x00c8] A[DONT_GENERATE, DONT_INLINE]
  0x00c9: PHI (r9v20 androidx.compose.material3.SliderColors) = (r9v7 androidx.compose.material3.SliderColors), (r9v6 androidx.compose.material3.SliderColors) binds: [B:79:0x00e7, B:70:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x0130  */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Code duplicated, block: B:92:0x0159  */
    /* JADX WARN: Code duplicated, block: B:95:0x017c  */
    /* JADX WARN: Code duplicated, block: B:99:0x018a  */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x00b0, please report this as an issue */
    public final void Track(final androidx.compose.material3.RangeSliderState rangeSliderState, androidx.compose.ui.Modifier modifier, androidx.compose.material3.SliderColors sliderColors, boolean z, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        androidx.compose.material3.SliderColors sliderColors2;
        int i4;
        boolean z2;
        int i5;
        int i6;
        androidx.compose.ui.Modifier.Companion companion;
        boolean z3;
        int i7;
        final long jM1930trackColorWaAFU9c$material3_release;
        final long jM1930trackColorWaAFU9c$material3_release2;
        final long jM1929tickColorWaAFU9c$material3_release;
        final long jM1929tickColorWaAFU9c$material3_release2;
        androidx.compose.runtime.Composer composer2;
        boolean zChanged;
        java.lang.Object objRememberedValue;
        final androidx.compose.ui.Modifier modifier3;
        final boolean z4;
        final androidx.compose.material3.SliderColors sliderColors3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1617869097);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Track)P(3,2)1160@48782L8,1171@49242L367,1167@49134L475:Slider.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(rangeSliderState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if ((i2 & 4) == 0) {
                    sliderColors2 = sliderColors;
                    int i9 = composerStartRestartGroup.changed(sliderColors2) ? 256 : 128;
                    i3 |= i9;
                } else {
                    sliderColors2 = sliderColors;
                }
                i3 |= i9;
            } else {
                sliderColors2 = sliderColors;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i3 |= i6;
                }
                if ((i3 & 9363) == 9362 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 4) != 0) {
                            androidx.compose.material3.SliderColors sliderColorsColors = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                            i3 &= -897;
                            sliderColors2 = sliderColorsColors;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        androidx.compose.material3.SliderColors sliderColors4 = sliderColors2;
                        i7 = i3;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1617869097, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1162)");
                        }
                        jM1930trackColorWaAFU9c$material3_release = sliderColors4.m1930trackColorWaAFU9c$material3_release(z3, false);
                        jM1930trackColorWaAFU9c$material3_release2 = sliderColors4.m1930trackColorWaAFU9c$material3_release(z3, true);
                        jM1929tickColorWaAFU9c$material3_release = sliderColors4.m1929tickColorWaAFU9c$material3_release(z3, false);
                        jM1929tickColorWaAFU9c$material3_release2 = sliderColors4.m1929tickColorWaAFU9c$material3_release(z3, true);
                        androidx.compose.ui.Modifier modifierM661height3ABfNKs = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                        composer2 = composerStartRestartGroup;
                        composer2.startReplaceableGroup(-1134215545);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                        androidx.compose.ui.Modifier modifier4 = companion;
                        zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                        objRememberedValue = composer2.rememberedValue();
                        if (!zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    invoke2(drawScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        z4 = z3;
                        sliderColors3 = sliderColors4;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        companion = modifier2;
                    }
                    z3 = z2;
                    androidx.compose.material3.SliderColors sliderColors5 = sliderColors2;
                    i7 = i3;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1617869097, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1162)");
                    }
                    jM1930trackColorWaAFU9c$material3_release = sliderColors5.m1930trackColorWaAFU9c$material3_release(z3, false);
                    jM1930trackColorWaAFU9c$material3_release2 = sliderColors5.m1930trackColorWaAFU9c$material3_release(z3, true);
                    jM1929tickColorWaAFU9c$material3_release = sliderColors5.m1929tickColorWaAFU9c$material3_release(z3, false);
                    jM1929tickColorWaAFU9c$material3_release2 = sliderColors5.m1929tickColorWaAFU9c$material3_release(z3, true);
                    androidx.compose.ui.Modifier modifierM661height3ABfNKs2 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                    composer2 = composerStartRestartGroup;
                    composer2.startReplaceableGroup(-1134215545);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                    androidx.compose.ui.Modifier modifier5 = companion;
                    zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    composer2.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs2, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier5;
                    z4 = z3;
                    sliderColors3 = sliderColors5;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    composer2 = composerStartRestartGroup;
                    modifier3 = modifier2;
                    sliderColors3 = sliderColors2;
                    z4 = z2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                            androidx.compose.material3.SliderDefaults.this.Track(rangeSliderState, modifier3, sliderColors3, z4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            z2 = z;
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors2 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors3 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors3;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors6 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1617869097, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1162)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors6.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors6.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors6.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors6.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs3 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134215545);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                androidx.compose.ui.Modifier modifier6 = companion;
                zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs3, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier6;
                z4 = z3;
                sliderColors3 = sliderColors6;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors4 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors4;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors5 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors5;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors7 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1617869097, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1162)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors7.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors7.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors7.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors7.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs4 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134215545);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                androidx.compose.ui.Modifier modifier7 = companion;
                zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs4, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier7;
                z4 = z3;
                sliderColors3 = sliderColors7;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                        androidx.compose.material3.SliderDefaults.this.Track(rangeSliderState, modifier3, sliderColors3, z4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                sliderColors2 = sliderColors;
                if (composerStartRestartGroup.changed(sliderColors2)) {
                }
                i3 |= i9;
            } else {
                sliderColors2 = sliderColors;
            }
            i3 |= i9;
        } else {
            sliderColors2 = sliderColors;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i3 |= i6;
            }
            if ((i3 & 9363) == 9362) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors6 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors6;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors7 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors7;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors8 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1617869097, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1162)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors8.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors8.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors8.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors8.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs5 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134215545);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                androidx.compose.ui.Modifier modifier8 = companion;
                zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs5, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier8;
                z4 = z3;
                sliderColors3 = sliderColors8;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors8 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors8;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 4) != 0) {
                        androidx.compose.material3.SliderColors sliderColorsColors9 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                        i3 &= -897;
                        sliderColors2 = sliderColorsColors9;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                }
                androidx.compose.material3.SliderColors sliderColors9 = sliderColors2;
                i7 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1617869097, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1162)");
                }
                jM1930trackColorWaAFU9c$material3_release = sliderColors9.m1930trackColorWaAFU9c$material3_release(z3, false);
                jM1930trackColorWaAFU9c$material3_release2 = sliderColors9.m1930trackColorWaAFU9c$material3_release(z3, true);
                jM1929tickColorWaAFU9c$material3_release = sliderColors9.m1929tickColorWaAFU9c$material3_release(z3, false);
                jM1929tickColorWaAFU9c$material3_release2 = sliderColors9.m1929tickColorWaAFU9c$material3_release(z3, true);
                androidx.compose.ui.Modifier modifierM661height3ABfNKs6 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
                composer2 = composerStartRestartGroup;
                composer2.startReplaceableGroup(-1134215545);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
                androidx.compose.ui.Modifier modifier9 = companion;
                zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                composer2.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs6, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier9;
                z4 = z3;
                sliderColors3 = sliderColors9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                        androidx.compose.material3.SliderDefaults.this.Track(rangeSliderState, modifier3, sliderColors3, z4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i3 |= i6;
        }
        if ((i3 & 9363) == 9362) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors10 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors10;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors11 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors11;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            }
            androidx.compose.material3.SliderColors sliderColors10 = sliderColors2;
            i7 = i3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1617869097, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1162)");
            }
            jM1930trackColorWaAFU9c$material3_release = sliderColors10.m1930trackColorWaAFU9c$material3_release(z3, false);
            jM1930trackColorWaAFU9c$material3_release2 = sliderColors10.m1930trackColorWaAFU9c$material3_release(z3, true);
            jM1929tickColorWaAFU9c$material3_release = sliderColors10.m1929tickColorWaAFU9c$material3_release(z3, false);
            jM1929tickColorWaAFU9c$material3_release2 = sliderColors10.m1929tickColorWaAFU9c$material3_release(z3, true);
            androidx.compose.ui.Modifier modifierM661height3ABfNKs7 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
            composer2 = composerStartRestartGroup;
            composer2.startReplaceableGroup(-1134215545);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
            androidx.compose.ui.Modifier modifier10 = companion;
            zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
            objRememberedValue = composer2.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer2.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs7, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier3 = modifier10;
            z4 = z3;
            sliderColors3 = sliderColors10;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors12 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors12;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 4) != 0) {
                    androidx.compose.material3.SliderColors sliderColorsColors13 = colors(composerStartRestartGroup, (i3 >> 12) & 14);
                    i3 &= -897;
                    sliderColors2 = sliderColorsColors13;
                }
                if (i4 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
            }
            androidx.compose.material3.SliderColors sliderColors11 = sliderColors2;
            i7 = i3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1617869097, i7, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1162)");
            }
            jM1930trackColorWaAFU9c$material3_release = sliderColors11.m1930trackColorWaAFU9c$material3_release(z3, false);
            jM1930trackColorWaAFU9c$material3_release2 = sliderColors11.m1930trackColorWaAFU9c$material3_release(z3, true);
            jM1929tickColorWaAFU9c$material3_release = sliderColors11.m1929tickColorWaAFU9c$material3_release(z3, false);
            jM1929tickColorWaAFU9c$material3_release2 = sliderColors11.m1929tickColorWaAFU9c$material3_release(z3, true);
            androidx.compose.ui.Modifier modifierM661height3ABfNKs8 = androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), androidx.compose.material3.SliderKt.getTrackHeight());
            composer2 = composerStartRestartGroup;
            composer2.startReplaceableGroup(-1134215545);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Slider.kt#9igjgp");
            androidx.compose.ui.Modifier modifier11 = companion;
            zChanged = composer2.changed(jM1930trackColorWaAFU9c$material3_release) | ((i7 & 14) == 4) | composer2.changed(jM1930trackColorWaAFU9c$material3_release2) | composer2.changed(jM1929tickColorWaAFU9c$material3_release) | composer2.changed(jM1929tickColorWaAFU9c$material3_release2);
            objRememberedValue = composer2.rememberedValue();
            if (!zChanged) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults$Track$5$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        androidx.compose.material3.SliderDefaults.INSTANCE.m1932drawTrackLUBghH0(drawScope, rangeSliderState.getTickFractions(), rangeSliderState.getCoercedActiveRangeStartAsFraction$material3_release(), rangeSliderState.getCoercedActiveRangeEndAsFraction$material3_release(), jM1930trackColorWaAFU9c$material3_release, jM1930trackColorWaAFU9c$material3_release2, jM1929tickColorWaAFU9c$material3_release, jM1929tickColorWaAFU9c$material3_release2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            composer2.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM661height3ABfNKs8, (kotlin.jvm.functions.Function1) objRememberedValue, composer2, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier3 = modifier11;
            z4 = z3;
            sliderColors3 = sliderColors11;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SliderDefaults.Track.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                    invoke(composer3, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer3, int i10) {
                    androidx.compose.material3.SliderDefaults.this.Track(rangeSliderState, modifier3, sliderColors3, z4, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawTrack-LUBghH0, reason: not valid java name */
    public final void m1932drawTrackLUBghH0(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, float[] fArr, float f, float f2, long j, long j2, long j3, long j4) {
        boolean z = drawScope.getLayoutDirection() == androidx.compose.ui.unit.LayoutDirection.Rtl;
        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
        long jOffset2 = androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0()));
        long j5 = z ? jOffset2 : jOffset;
        long j6 = z ? jOffset : jOffset2;
        float f3 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.TickSize);
        float f4 = drawScope.mo377toPx0680j_4(androidx.compose.material3.SliderKt.getTrackHeight());
        long j7 = j6;
        long j8 = j5;
        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, j, j5, j6, f4, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        androidx.compose.ui.graphics.drawscope.DrawScope.m4010drawLineNGM6Ib0$default(drawScope, j2, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j8) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j7) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j8)) * f), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(j8) + ((androidx.compose.ui.geometry.Offset.m3233getXimpl(j7) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j8)) * f2), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), f4, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3827getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        int length = fArr.length;
        int i = 0;
        while (i < length) {
            float f5 = fArr[i];
            long j9 = j8;
            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, (f5 > f2 || f5 < f) ? j3 : j4, f3 / 2.0f, androidx.compose.ui.geometry.OffsetKt.Offset(androidx.compose.ui.geometry.Offset.m3233getXimpl(androidx.compose.ui.geometry.OffsetKt.m3256lerpWko1d7g(j9, j7, f5)), androidx.compose.ui.geometry.Offset.m3234getYimpl(drawScope.mo4022getCenterF1C5BW0())), 0.0f, null, null, 0, androidx.compose.material3.MenuKt.InTransitionDuration, null);
            i++;
            j7 = j7;
            j8 = j9;
        }
    }
}
