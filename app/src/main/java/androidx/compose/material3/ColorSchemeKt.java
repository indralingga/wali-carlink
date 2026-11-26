package androidx.compose.material3;

/* JADX INFO: compiled from: ColorScheme.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001a\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a´\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b1\u00102\u001aø\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u00020\u000b2\b\b\u0002\u00104\u001a\u00020\u000b2\b\b\u0002\u00105\u001a\u00020\u000b2\b\b\u0002\u00106\u001a\u00020\u000b2\b\b\u0002\u00107\u001a\u00020\u000b2\b\b\u0002\u00108\u001a\u00020\u000b2\b\b\u0002\u00109\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a´\u0002\u0010<\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b=\u00102\u001aø\u0002\u0010<\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u00020\u000b2\b\b\u0002\u00104\u001a\u00020\u000b2\b\b\u0002\u00105\u001a\u00020\u000b2\b\b\u0002\u00106\u001a\u00020\u000b2\b\b\u0002\u00107\u001a\u00020\u000b2\b\b\u0002\u00108\u001a\u00020\u000b2\b\b\u0002\u00109\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b>\u0010;\u001a&\u0010?\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020AH\u0001ø\u0001\u0000¢\u0006\u0004\bB\u0010C\u001a\u001e\u0010\u000f\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\bD\u0010E\u001a\u0019\u0010F\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\n\u001a\u00020\fH\u0001¢\u0006\u0002\u0010G\u001a\u001e\u0010H\u001a\u00020\u000b*\u00020\u00042\u0006\u0010@\u001a\u00020AH\u0007ø\u0001\u0000¢\u0006\u0004\bI\u0010J\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006\"\u0018\u0010\n\u001a\u00020\u000b*\u00020\f8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006K"}, d2 = {"DisabledAlpha", "", "LocalColorScheme", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/ColorScheme;", "getLocalColorScheme", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalTonalElevationEnabled", "", "getLocalTonalElevationEnabled", "value", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "getValue", "(Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;Landroidx/compose/runtime/Composer;I)J", "contentColorFor", "backgroundColor", "contentColorFor-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)J", "darkColorScheme", "primary", "onPrimary", "primaryContainer", "onPrimaryContainer", "inversePrimary", "secondary", "onSecondary", "secondaryContainer", "onSecondaryContainer", "tertiary", "onTertiary", "tertiaryContainer", "onTertiaryContainer", "background", "onBackground", "surface", "onSurface", "surfaceVariant", "onSurfaceVariant", "surfaceTint", "inverseSurface", "inverseOnSurface", "error", "onError", "errorContainer", "onErrorContainer", "outline", "outlineVariant", "scrim", "darkColorScheme-G1PFc-w", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/ColorScheme;", "surfaceBright", "surfaceContainer", "surfaceContainerHigh", "surfaceContainerHighest", "surfaceContainerLow", "surfaceContainerLowest", "surfaceDim", "darkColorScheme-C-Xl9yA", "(JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/ColorScheme;", "lightColorScheme", "lightColorScheme-G1PFc-w", "lightColorScheme-C-Xl9yA", "applyTonalElevation", "elevation", "Landroidx/compose/ui/unit/Dp;", "applyTonalElevation-RFCenO8", "(Landroidx/compose/material3/ColorScheme;JFLandroidx/compose/runtime/Composer;I)J", "contentColorFor-4WTKRHQ", "(Landroidx/compose/material3/ColorScheme;J)J", "fromToken", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;)J", "surfaceColorAtElevation", "surfaceColorAtElevation-3ABfNKs", "(Landroidx/compose/material3/ColorScheme;F)J", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ColorSchemeKt {
    public static final float DisabledAlpha = 0.38f;
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.ColorScheme> LocalColorScheme = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(new kotlin.jvm.functions.Function0<androidx.compose.material3.ColorScheme>() { // from class: androidx.compose.material3.ColorSchemeKt$LocalColorScheme$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.material3.ColorScheme invoke() {
            return androidx.compose.material3.ColorSchemeKt.m1463lightColorSchemeCXl9yA$default(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 15, null);
        }
    });
    private static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> LocalTonalElevationEnabled = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.ColorSchemeKt$LocalTonalElevationEnabled$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final java.lang.Boolean invoke() {
            return true;
        }
    });

    /* JADX INFO: compiled from: ColorScheme.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.compose.material3.tokens.ColorSchemeKeyTokens.values().length];
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.Background.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.Error.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.ErrorContainer.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.InverseOnSurface.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.InversePrimary.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.InverseSurface.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnBackground.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnError.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnErrorContainer.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnPrimary.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnPrimaryContainer.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSecondary.ordinal()] = 12;
            } catch (java.lang.NoSuchFieldError unused12) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSecondaryContainer.ordinal()] = 13;
            } catch (java.lang.NoSuchFieldError unused13) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSurface.ordinal()] = 14;
            } catch (java.lang.NoSuchFieldError unused14) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSurfaceVariant.ordinal()] = 15;
            } catch (java.lang.NoSuchFieldError unused15) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceTint.ordinal()] = 16;
            } catch (java.lang.NoSuchFieldError unused16) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnTertiary.ordinal()] = 17;
            } catch (java.lang.NoSuchFieldError unused17) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnTertiaryContainer.ordinal()] = 18;
            } catch (java.lang.NoSuchFieldError unused18) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.Outline.ordinal()] = 19;
            } catch (java.lang.NoSuchFieldError unused19) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.OutlineVariant.ordinal()] = 20;
            } catch (java.lang.NoSuchFieldError unused20) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.Primary.ordinal()] = 21;
            } catch (java.lang.NoSuchFieldError unused21) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.PrimaryContainer.ordinal()] = 22;
            } catch (java.lang.NoSuchFieldError unused22) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.Scrim.ordinal()] = 23;
            } catch (java.lang.NoSuchFieldError unused23) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.Secondary.ordinal()] = 24;
            } catch (java.lang.NoSuchFieldError unused24) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SecondaryContainer.ordinal()] = 25;
            } catch (java.lang.NoSuchFieldError unused25) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.Surface.ordinal()] = 26;
            } catch (java.lang.NoSuchFieldError unused26) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceVariant.ordinal()] = 27;
            } catch (java.lang.NoSuchFieldError unused27) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceBright.ordinal()] = 28;
            } catch (java.lang.NoSuchFieldError unused28) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainer.ordinal()] = 29;
            } catch (java.lang.NoSuchFieldError unused29) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainerHigh.ordinal()] = 30;
            } catch (java.lang.NoSuchFieldError unused30) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainerHighest.ordinal()] = 31;
            } catch (java.lang.NoSuchFieldError unused31) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainerLow.ordinal()] = 32;
            } catch (java.lang.NoSuchFieldError unused32) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceContainerLowest.ordinal()] = 33;
            } catch (java.lang.NoSuchFieldError unused33) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.SurfaceDim.ordinal()] = 34;
            } catch (java.lang.NoSuchFieldError unused34) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.Tertiary.ordinal()] = 35;
            } catch (java.lang.NoSuchFieldError unused35) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ColorSchemeKeyTokens.TertiaryContainer.ordinal()] = 36;
            } catch (java.lang.NoSuchFieldError unused36) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.ColorScheme> getLocalColorScheme() {
        return LocalColorScheme;
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> getLocalTonalElevationEnabled() {
        return LocalTonalElevationEnabled;
    }

    /* JADX INFO: renamed from: lightColorScheme-C-Xl9yA$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ColorScheme m1463lightColorSchemeCXl9yA$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, int i, int i2, java.lang.Object obj) {
        long jM2476getPrimary0d7_KjU = (i & 1) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2476getPrimary0d7_KjU() : j;
        return m1462lightColorSchemeCXl9yA(jM2476getPrimary0d7_KjU, (i & 2) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2460getOnPrimary0d7_KjU() : j2, (i & 4) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2477getPrimaryContainer0d7_KjU() : j3, (i & 8) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2461getOnPrimaryContainer0d7_KjU() : j4, (i & 16) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2455getInversePrimary0d7_KjU() : j5, (i & 32) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2481getSecondary0d7_KjU() : j6, (i & 64) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2464getOnSecondary0d7_KjU() : j7, (i & 128) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2482getSecondaryContainer0d7_KjU() : j8, (i & 256) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2465getOnSecondaryContainer0d7_KjU() : j9, (i & 512) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2495getTertiary0d7_KjU() : j10, (i & 1024) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2470getOnTertiary0d7_KjU() : j11, (i & 2048) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2496getTertiaryContainer0d7_KjU() : j12, (i & 4096) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2471getOnTertiaryContainer0d7_KjU() : j13, (i & 8192) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2451getBackground0d7_KjU() : j14, (i & 16384) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2457getOnBackground0d7_KjU() : j15, (i & 32768) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2485getSurface0d7_KjU() : j16, (i & 65536) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2468getOnSurface0d7_KjU() : j17, (i & 131072) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2494getSurfaceVariant0d7_KjU() : j18, (i & 262144) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2469getOnSurfaceVariant0d7_KjU() : j19, (i & 524288) != 0 ? jM2476getPrimary0d7_KjU : j20, (i & 1048576) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2456getInverseSurface0d7_KjU() : j21, (i & 2097152) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2454getInverseOnSurface0d7_KjU() : j22, (i & 4194304) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2452getError0d7_KjU() : j23, (i & 8388608) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2458getOnError0d7_KjU() : j24, (i & 16777216) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2453getErrorContainer0d7_KjU() : j25, (i & 33554432) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2459getOnErrorContainer0d7_KjU() : j26, (i & androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2474getOutline0d7_KjU() : j27, (i & 134217728) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2475getOutlineVariant0d7_KjU() : j28, (i & 268435456) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2480getScrim0d7_KjU() : j29, (i & 536870912) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2486getSurfaceBright0d7_KjU() : j30, (i & 1073741824) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2487getSurfaceContainer0d7_KjU() : j31, (i & Integer.MIN_VALUE) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2488getSurfaceContainerHigh0d7_KjU() : j32, (i2 & 1) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2489getSurfaceContainerHighest0d7_KjU() : j33, (i2 & 2) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2490getSurfaceContainerLow0d7_KjU() : j34, (i2 & 4) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2491getSurfaceContainerLowest0d7_KjU() : j35, (i2 & 8) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2492getSurfaceDim0d7_KjU() : j36);
    }

    /* JADX INFO: renamed from: lightColorScheme-C-Xl9yA, reason: not valid java name */
    public static final androidx.compose.material3.ColorScheme m1462lightColorSchemeCXl9yA(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36) {
        return new androidx.compose.material3.ColorScheme(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j36, j31, j32, j33, j34, j35, null);
    }

    /* JADX INFO: renamed from: lightColorScheme-G1PFc-w$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ColorScheme m1465lightColorSchemeG1PFcw$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, int i, java.lang.Object obj) {
        long jM2476getPrimary0d7_KjU = (i & 1) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2476getPrimary0d7_KjU() : j;
        return m1464lightColorSchemeG1PFcw(jM2476getPrimary0d7_KjU, (i & 2) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2460getOnPrimary0d7_KjU() : j2, (i & 4) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2477getPrimaryContainer0d7_KjU() : j3, (i & 8) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2461getOnPrimaryContainer0d7_KjU() : j4, (i & 16) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2455getInversePrimary0d7_KjU() : j5, (i & 32) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2481getSecondary0d7_KjU() : j6, (i & 64) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2464getOnSecondary0d7_KjU() : j7, (i & 128) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2482getSecondaryContainer0d7_KjU() : j8, (i & 256) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2465getOnSecondaryContainer0d7_KjU() : j9, (i & 512) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2495getTertiary0d7_KjU() : j10, (i & 1024) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2470getOnTertiary0d7_KjU() : j11, (i & 2048) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2496getTertiaryContainer0d7_KjU() : j12, (i & 4096) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2471getOnTertiaryContainer0d7_KjU() : j13, (i & 8192) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2451getBackground0d7_KjU() : j14, (i & 16384) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2457getOnBackground0d7_KjU() : j15, (i & 32768) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2485getSurface0d7_KjU() : j16, (i & 65536) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2468getOnSurface0d7_KjU() : j17, (i & 131072) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2494getSurfaceVariant0d7_KjU() : j18, (i & 262144) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2469getOnSurfaceVariant0d7_KjU() : j19, (i & 524288) != 0 ? jM2476getPrimary0d7_KjU : j20, (i & 1048576) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2456getInverseSurface0d7_KjU() : j21, (i & 2097152) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2454getInverseOnSurface0d7_KjU() : j22, (i & 4194304) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2452getError0d7_KjU() : j23, (i & 8388608) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2458getOnError0d7_KjU() : j24, (i & 16777216) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2453getErrorContainer0d7_KjU() : j25, (i & 33554432) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2459getOnErrorContainer0d7_KjU() : j26, (i & androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2474getOutline0d7_KjU() : j27, (i & 134217728) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2475getOutlineVariant0d7_KjU() : j28, (i & 268435456) != 0 ? androidx.compose.material3.tokens.ColorLightTokens.INSTANCE.m2480getScrim0d7_KjU() : j29);
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional surface roles instead")
    /* JADX INFO: renamed from: lightColorScheme-G1PFc-w, reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.ColorScheme m1464lightColorSchemeG1PFcw(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29) {
        return m1463lightColorSchemeCXl9yA$default(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -536870912, 15, null);
    }

    /* JADX INFO: renamed from: darkColorScheme-C-Xl9yA$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ColorScheme m1459darkColorSchemeCXl9yA$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, int i, int i2, java.lang.Object obj) {
        long jM2428getPrimary0d7_KjU = (i & 1) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2428getPrimary0d7_KjU() : j;
        return m1458darkColorSchemeCXl9yA(jM2428getPrimary0d7_KjU, (i & 2) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2412getOnPrimary0d7_KjU() : j2, (i & 4) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2429getPrimaryContainer0d7_KjU() : j3, (i & 8) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2413getOnPrimaryContainer0d7_KjU() : j4, (i & 16) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2407getInversePrimary0d7_KjU() : j5, (i & 32) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2433getSecondary0d7_KjU() : j6, (i & 64) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2416getOnSecondary0d7_KjU() : j7, (i & 128) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2434getSecondaryContainer0d7_KjU() : j8, (i & 256) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2417getOnSecondaryContainer0d7_KjU() : j9, (i & 512) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2447getTertiary0d7_KjU() : j10, (i & 1024) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2422getOnTertiary0d7_KjU() : j11, (i & 2048) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2448getTertiaryContainer0d7_KjU() : j12, (i & 4096) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2423getOnTertiaryContainer0d7_KjU() : j13, (i & 8192) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2403getBackground0d7_KjU() : j14, (i & 16384) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2409getOnBackground0d7_KjU() : j15, (i & 32768) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2437getSurface0d7_KjU() : j16, (i & 65536) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2420getOnSurface0d7_KjU() : j17, (i & 131072) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2446getSurfaceVariant0d7_KjU() : j18, (i & 262144) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2421getOnSurfaceVariant0d7_KjU() : j19, (i & 524288) != 0 ? jM2428getPrimary0d7_KjU : j20, (i & 1048576) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2408getInverseSurface0d7_KjU() : j21, (i & 2097152) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2406getInverseOnSurface0d7_KjU() : j22, (i & 4194304) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2404getError0d7_KjU() : j23, (i & 8388608) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2410getOnError0d7_KjU() : j24, (i & 16777216) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2405getErrorContainer0d7_KjU() : j25, (i & 33554432) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2411getOnErrorContainer0d7_KjU() : j26, (i & androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2426getOutline0d7_KjU() : j27, (i & 134217728) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2427getOutlineVariant0d7_KjU() : j28, (i & 268435456) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2432getScrim0d7_KjU() : j29, (i & 536870912) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2438getSurfaceBright0d7_KjU() : j30, (i & 1073741824) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2439getSurfaceContainer0d7_KjU() : j31, (i & Integer.MIN_VALUE) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2440getSurfaceContainerHigh0d7_KjU() : j32, (i2 & 1) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2441getSurfaceContainerHighest0d7_KjU() : j33, (i2 & 2) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2442getSurfaceContainerLow0d7_KjU() : j34, (i2 & 4) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2443getSurfaceContainerLowest0d7_KjU() : j35, (i2 & 8) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2444getSurfaceDim0d7_KjU() : j36);
    }

    /* JADX INFO: renamed from: darkColorScheme-C-Xl9yA, reason: not valid java name */
    public static final androidx.compose.material3.ColorScheme m1458darkColorSchemeCXl9yA(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36) {
        return new androidx.compose.material3.ColorScheme(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j36, j31, j32, j33, j34, j35, null);
    }

    /* JADX INFO: renamed from: darkColorScheme-G1PFc-w$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ColorScheme m1461darkColorSchemeG1PFcw$default(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, int i, java.lang.Object obj) {
        long jM2428getPrimary0d7_KjU = (i & 1) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2428getPrimary0d7_KjU() : j;
        return m1460darkColorSchemeG1PFcw(jM2428getPrimary0d7_KjU, (i & 2) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2412getOnPrimary0d7_KjU() : j2, (i & 4) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2429getPrimaryContainer0d7_KjU() : j3, (i & 8) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2413getOnPrimaryContainer0d7_KjU() : j4, (i & 16) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2407getInversePrimary0d7_KjU() : j5, (i & 32) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2433getSecondary0d7_KjU() : j6, (i & 64) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2416getOnSecondary0d7_KjU() : j7, (i & 128) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2434getSecondaryContainer0d7_KjU() : j8, (i & 256) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2417getOnSecondaryContainer0d7_KjU() : j9, (i & 512) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2447getTertiary0d7_KjU() : j10, (i & 1024) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2422getOnTertiary0d7_KjU() : j11, (i & 2048) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2448getTertiaryContainer0d7_KjU() : j12, (i & 4096) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2423getOnTertiaryContainer0d7_KjU() : j13, (i & 8192) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2403getBackground0d7_KjU() : j14, (i & 16384) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2409getOnBackground0d7_KjU() : j15, (i & 32768) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2437getSurface0d7_KjU() : j16, (i & 65536) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2420getOnSurface0d7_KjU() : j17, (i & 131072) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2446getSurfaceVariant0d7_KjU() : j18, (i & 262144) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2421getOnSurfaceVariant0d7_KjU() : j19, (i & 524288) != 0 ? jM2428getPrimary0d7_KjU : j20, (i & 1048576) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2408getInverseSurface0d7_KjU() : j21, (i & 2097152) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2406getInverseOnSurface0d7_KjU() : j22, (i & 4194304) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2404getError0d7_KjU() : j23, (i & 8388608) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2410getOnError0d7_KjU() : j24, (i & 16777216) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2405getErrorContainer0d7_KjU() : j25, (i & 33554432) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2411getOnErrorContainer0d7_KjU() : j26, (i & androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2426getOutline0d7_KjU() : j27, (i & 134217728) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2427getOutlineVariant0d7_KjU() : j28, (i & 268435456) != 0 ? androidx.compose.material3.tokens.ColorDarkTokens.INSTANCE.m2432getScrim0d7_KjU() : j29);
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with additional surface roles instead")
    /* JADX INFO: renamed from: darkColorScheme-G1PFc-w, reason: not valid java name */
    public static final /* synthetic */ androidx.compose.material3.ColorScheme m1460darkColorSchemeG1PFcw(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29) {
        return m1459darkColorSchemeCXl9yA$default(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -536870912, 15, null);
    }

    /* JADX INFO: renamed from: contentColorFor-4WTKRHQ, reason: not valid java name */
    public static final long m1456contentColorFor4WTKRHQ(androidx.compose.material3.ColorScheme colorScheme, long j) {
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getPrimary())) {
            return colorScheme.getOnPrimary();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSecondary())) {
            return colorScheme.getOnSecondary();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getTertiary())) {
            return colorScheme.getOnTertiary();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getBackground())) {
            return colorScheme.getOnBackground();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getError())) {
            return colorScheme.getOnError();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getPrimaryContainer())) {
            return colorScheme.getOnPrimaryContainer();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSecondaryContainer())) {
            return colorScheme.getOnSecondaryContainer();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getTertiaryContainer())) {
            return colorScheme.getOnTertiaryContainer();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getErrorContainer())) {
            return colorScheme.getOnErrorContainer();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getInverseSurface())) {
            return colorScheme.getInverseOnSurface();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSurface())) {
            return colorScheme.getOnSurface();
        }
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSurfaceVariant())) {
            return colorScheme.getOnSurfaceVariant();
        }
        if (!androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSurfaceBright()) && !androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSurfaceContainer()) && !androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSurfaceContainerHigh()) && !androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSurfaceContainerHighest()) && !androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSurfaceContainerLow()) && !androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSurfaceContainerLowest())) {
            return androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU();
        }
        return colorScheme.getOnSurface();
    }

    /* JADX INFO: renamed from: contentColorFor-ek8zF_U, reason: not valid java name */
    public static final long m1457contentColorForek8zF_U(long j, androidx.compose.runtime.Composer composer, int i) {
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 509589638, "C(contentColorFor)P(0:c#ui.graphics.Color)*823@36848L11,824@36932L7:ColorScheme.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(509589638, i, -1, "androidx.compose.material3.contentColorFor (ColorScheme.kt:823)");
        }
        long jM1456contentColorFor4WTKRHQ = m1456contentColorFor4WTKRHQ(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6), j);
        if (jM1456contentColorFor4WTKRHQ == androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU()) {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.graphics.Color> localContentColor = androidx.compose.material3.ContentColorKt.getLocalContentColor();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume = composer.consume(localContentColor);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            jM1456contentColorFor4WTKRHQ = ((androidx.compose.ui.graphics.Color) objConsume).m3484unboximpl();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        return jM1456contentColorFor4WTKRHQ;
    }

    /* JADX INFO: renamed from: applyTonalElevation-RFCenO8, reason: not valid java name */
    public static final long m1455applyTonalElevationRFCenO8(androidx.compose.material3.ColorScheme colorScheme, long j, float f, androidx.compose.runtime.Composer composer, int i) {
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, -1610977682, "C(applyTonalElevation)P(0:c#ui.graphics.Color,1:c#ui.unit.Dp)842@37787L7:ColorScheme.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1610977682, i, -1, "androidx.compose.material3.applyTonalElevation (ColorScheme.kt:841)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<java.lang.Boolean> providableCompositionLocal = LocalTonalElevationEnabled;
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(providableCompositionLocal);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        boolean zBooleanValue = ((java.lang.Boolean) objConsume).booleanValue();
        if (androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, colorScheme.getSurface()) && zBooleanValue) {
            j = m1466surfaceColorAtElevation3ABfNKs(colorScheme, f);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        return j;
    }

    public static final long fromToken(androidx.compose.material3.ColorScheme colorScheme, androidx.compose.material3.tokens.ColorSchemeKeyTokens colorSchemeKeyTokens) {
        switch (androidx.compose.material3.ColorSchemeKt.WhenMappings.$EnumSwitchMapping$0[colorSchemeKeyTokens.ordinal()]) {
            case 1:
                return colorScheme.getBackground();
            case 2:
                return colorScheme.getError();
            case 3:
                return colorScheme.getErrorContainer();
            case 4:
                return colorScheme.getInverseOnSurface();
            case 5:
                return colorScheme.getInversePrimary();
            case 6:
                return colorScheme.getInverseSurface();
            case 7:
                return colorScheme.getOnBackground();
            case 8:
                return colorScheme.getOnError();
            case 9:
                return colorScheme.getOnErrorContainer();
            case 10:
                return colorScheme.getOnPrimary();
            case 11:
                return colorScheme.getOnPrimaryContainer();
            case 12:
                return colorScheme.getOnSecondary();
            case 13:
                return colorScheme.getOnSecondaryContainer();
            case 14:
                return colorScheme.getOnSurface();
            case 15:
                return colorScheme.getOnSurfaceVariant();
            case 16:
                return colorScheme.getSurfaceTint();
            case 17:
                return colorScheme.getOnTertiary();
            case 18:
                return colorScheme.getOnTertiaryContainer();
            case 19:
                return colorScheme.getOutline();
            case 20:
                return colorScheme.getOutlineVariant();
            case 21:
                return colorScheme.getPrimary();
            case 22:
                return colorScheme.getPrimaryContainer();
            case 23:
                return colorScheme.getScrim();
            case 24:
                return colorScheme.getSecondary();
            case 25:
                return colorScheme.getSecondaryContainer();
            case 26:
                return colorScheme.getSurface();
            case 27:
                return colorScheme.getSurfaceVariant();
            case 28:
                return colorScheme.getSurfaceBright();
            case 29:
                return colorScheme.getSurfaceContainer();
            case 30:
                return colorScheme.getSurfaceContainerHigh();
            case 31:
                return colorScheme.getSurfaceContainerHighest();
            case 32:
                return colorScheme.getSurfaceContainerLow();
            case 33:
                return colorScheme.getSurfaceContainerLowest();
            case 34:
                return colorScheme.getSurfaceDim();
            case 35:
                return colorScheme.getTertiary();
            case 36:
                return colorScheme.getTertiaryContainer();
            default:
                return androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU();
        }
    }

    public static final long getValue(androidx.compose.material3.tokens.ColorSchemeKeyTokens colorSchemeKeyTokens, androidx.compose.runtime.Composer composer, int i) {
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, -810780884, "C945@42076L11:ColorScheme.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-810780884, i, -1, "androidx.compose.material3.<get-value> (ColorScheme.kt:945)");
        }
        long jFromToken = fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getColorScheme(composer, 6), colorSchemeKeyTokens);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        return jFromToken;
    }

    /* JADX INFO: renamed from: surfaceColorAtElevation-3ABfNKs, reason: not valid java name */
    public static final long m1466surfaceColorAtElevation3ABfNKs(androidx.compose.material3.ColorScheme colorScheme, float f) {
        if (androidx.compose.ui.unit.Dp.m5800equalsimpl0(f, androidx.compose.ui.unit.Dp.m5795constructorimpl(0))) {
            return colorScheme.getSurface();
        }
        return androidx.compose.ui.graphics.ColorKt.m3519compositeOverOWjLjI(androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(colorScheme.getSurfaceTint(), ((((float) java.lang.Math.log(f + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface());
    }
}
