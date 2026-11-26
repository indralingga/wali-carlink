package androidx.compose.ui.text;

/* JADX INFO: compiled from: SpanStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f\u001a+\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u0002H\u000e2\u0006\u0010\u0010\u001a\u0002H\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\u0010\u0011\u001a&\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\t\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a*\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0000\u001aÀ\u0001\u0010\u001a\u001a\u00020\b*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u00012\b\u00102\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u00010\u00132\b\u00107\u001a\u0004\u0018\u000108H\u0000ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a\u0018\u0010;\u001a\u0004\u0018\u00010\u0013*\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010\u0013H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, d2 = {"DefaultBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "J", "DefaultColor", "DefaultFontSize", "Landroidx/compose/ui/unit/TextUnit;", "DefaultLetterSpacing", "lerp", "Landroidx/compose/ui/text/SpanStyle;", "start", "stop", "fraction", "", "lerpDiscrete", "T", "a", "b", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "lerpPlatformStyle", "Landroidx/compose/ui/text/PlatformSpanStyle;", "lerpTextUnitInheritable", "t", "lerpTextUnitInheritable-C3pnCVY", "(JJF)J", "resolveSpanStyleDefaults", "style", "fastMerge", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "fontSize", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "fontFeatureSettings", "", "letterSpacing", "baselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "textGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "background", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "platformStyle", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "fastMerge-dSHsh3o", "(Landroidx/compose/ui/text/SpanStyle;JLandroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;)Landroidx/compose/ui/text/SpanStyle;", "mergePlatformStyle", "other", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpanStyleKt {
    private static final long DefaultFontSize = androidx.compose.ui.unit.TextUnitKt.getSp(14);
    private static final long DefaultLetterSpacing = androidx.compose.ui.unit.TextUnitKt.getSp(0);
    private static final long DefaultBackgroundColor = androidx.compose.ui.graphics.Color.INSTANCE.m3509getTransparent0d7_KjU();
    private static final long DefaultColor = androidx.compose.ui.graphics.Color.INSTANCE.m3500getBlack0d7_KjU();

    public static final <T> T lerpDiscrete(T t, T t2, float f) {
        return ((double) f) < 0.5d ? t : t2;
    }

    /* JADX INFO: renamed from: lerpTextUnitInheritable-C3pnCVY, reason: not valid java name */
    public static final long m5260lerpTextUnitInheritableC3pnCVY(long j, long j2, float f) {
        if (androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(j) || androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(j2)) {
            return ((androidx.compose.ui.unit.TextUnit) lerpDiscrete(androidx.compose.ui.unit.TextUnit.m5976boximpl(j), androidx.compose.ui.unit.TextUnit.m5976boximpl(j2), f)).getPackedValue();
        }
        return androidx.compose.ui.unit.TextUnitKt.m6006lerpC3pnCVY(j, j2, f);
    }

    public static final androidx.compose.ui.text.SpanStyle lerp(androidx.compose.ui.text.SpanStyle spanStyle, androidx.compose.ui.text.SpanStyle spanStyle2, float f) {
        androidx.compose.ui.text.style.TextForegroundStyle textForegroundStyleLerp = androidx.compose.ui.text.style.TextDrawStyleKt.lerp(spanStyle.getTextForegroundStyle(), spanStyle2.getTextForegroundStyle(), f);
        androidx.compose.ui.text.font.FontFamily fontFamily = (androidx.compose.ui.text.font.FontFamily) lerpDiscrete(spanStyle.getFontFamily(), spanStyle2.getFontFamily(), f);
        long jM5260lerpTextUnitInheritableC3pnCVY = m5260lerpTextUnitInheritableC3pnCVY(spanStyle.getFontSize(), spanStyle2.getFontSize(), f);
        androidx.compose.ui.text.font.FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = androidx.compose.ui.text.font.FontWeight.INSTANCE.getNormal();
        }
        androidx.compose.ui.text.font.FontWeight fontWeight2 = spanStyle2.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = androidx.compose.ui.text.font.FontWeight.INSTANCE.getNormal();
        }
        androidx.compose.ui.text.font.FontWeight fontWeightLerp = androidx.compose.ui.text.font.FontWeightKt.lerp(fontWeight, fontWeight2, f);
        androidx.compose.ui.text.font.FontStyle fontStyle = (androidx.compose.ui.text.font.FontStyle) lerpDiscrete(spanStyle.getFontStyle(), spanStyle2.getFontStyle(), f);
        androidx.compose.ui.text.font.FontSynthesis fontSynthesis = (androidx.compose.ui.text.font.FontSynthesis) lerpDiscrete(spanStyle.getFontSynthesis(), spanStyle2.getFontSynthesis(), f);
        java.lang.String str = (java.lang.String) lerpDiscrete(spanStyle.getFontFeatureSettings(), spanStyle2.getFontFeatureSettings(), f);
        long jM5260lerpTextUnitInheritableC3pnCVY2 = m5260lerpTextUnitInheritableC3pnCVY(spanStyle.getLetterSpacing(), spanStyle2.getLetterSpacing(), f);
        androidx.compose.ui.text.style.BaselineShift baselineShift = spanStyle.getBaselineShift();
        float fM5577unboximpl = baselineShift != null ? baselineShift.m5577unboximpl() : androidx.compose.ui.text.style.BaselineShift.m5572constructorimpl(0.0f);
        androidx.compose.ui.text.style.BaselineShift baselineShift2 = spanStyle2.getBaselineShift();
        float fM5584lerpjWV1Mfo = androidx.compose.ui.text.style.BaselineShiftKt.m5584lerpjWV1Mfo(fM5577unboximpl, baselineShift2 != null ? baselineShift2.m5577unboximpl() : androidx.compose.ui.text.style.BaselineShift.m5572constructorimpl(0.0f), f);
        androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = androidx.compose.ui.text.style.TextGeometricTransform.INSTANCE.getNone$ui_text_release();
        }
        androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransform2 = spanStyle2.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = androidx.compose.ui.text.style.TextGeometricTransform.INSTANCE.getNone$ui_text_release();
        }
        androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransformLerp = androidx.compose.ui.text.style.TextGeometricTransformKt.lerp(textGeometricTransform, textGeometricTransform2, f);
        androidx.compose.ui.text.intl.LocaleList localeList = (androidx.compose.ui.text.intl.LocaleList) lerpDiscrete(spanStyle.getLocaleList(), spanStyle2.getLocaleList(), f);
        long jM3525lerpjxsXWHM = androidx.compose.ui.graphics.ColorKt.m3525lerpjxsXWHM(spanStyle.getBackground(), spanStyle2.getBackground(), f);
        androidx.compose.ui.text.style.TextDecoration textDecoration = (androidx.compose.ui.text.style.TextDecoration) lerpDiscrete(spanStyle.getTextDecoration(), spanStyle2.getTextDecoration(), f);
        androidx.compose.ui.graphics.Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = new androidx.compose.ui.graphics.Shadow(0L, 0L, 0.0f, 7, null);
        }
        androidx.compose.ui.graphics.Shadow shadow2 = spanStyle2.getShadow();
        if (shadow2 == null) {
            shadow2 = new androidx.compose.ui.graphics.Shadow(0L, 0L, 0.0f, 7, null);
        }
        return new androidx.compose.ui.text.SpanStyle(textForegroundStyleLerp, jM5260lerpTextUnitInheritableC3pnCVY, fontWeightLerp, fontStyle, fontSynthesis, fontFamily, str, jM5260lerpTextUnitInheritableC3pnCVY2, androidx.compose.ui.text.style.BaselineShift.m5571boximpl(fM5584lerpjWV1Mfo), textGeometricTransformLerp, localeList, jM3525lerpjxsXWHM, textDecoration, androidx.compose.ui.graphics.ShadowKt.lerp(shadow, shadow2, f), lerpPlatformStyle(spanStyle.getPlatformStyle(), spanStyle2.getPlatformStyle(), f), (androidx.compose.ui.graphics.drawscope.DrawStyle) lerpDiscrete(spanStyle.getDrawStyle(), spanStyle2.getDrawStyle(), f), (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    private static final androidx.compose.ui.text.PlatformSpanStyle lerpPlatformStyle(androidx.compose.ui.text.PlatformSpanStyle platformSpanStyle, androidx.compose.ui.text.PlatformSpanStyle platformSpanStyle2, float f) {
        if (platformSpanStyle == null && platformSpanStyle2 == null) {
            return null;
        }
        if (platformSpanStyle == null) {
            platformSpanStyle = androidx.compose.ui.text.PlatformSpanStyle.INSTANCE.getDefault();
        }
        if (platformSpanStyle2 == null) {
            platformSpanStyle2 = androidx.compose.ui.text.PlatformSpanStyle.INSTANCE.getDefault();
        }
        return androidx.compose.ui.text.AndroidTextStyle_androidKt.lerp(platformSpanStyle, platformSpanStyle2, f);
    }

    public static final androidx.compose.ui.text.SpanStyle resolveSpanStyleDefaults(androidx.compose.ui.text.SpanStyle spanStyle) {
        androidx.compose.ui.text.style.TextForegroundStyle textForegroundStyleTakeOrElse = spanStyle.getTextForegroundStyle().takeOrElse(new kotlin.jvm.functions.Function0<androidx.compose.ui.text.style.TextForegroundStyle>() { // from class: androidx.compose.ui.text.SpanStyleKt.resolveSpanStyleDefaults.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final androidx.compose.ui.text.style.TextForegroundStyle invoke() {
                return androidx.compose.ui.text.style.TextForegroundStyle.INSTANCE.m5708from8_81llA(androidx.compose.ui.text.SpanStyleKt.DefaultColor);
            }
        });
        long fontSize = androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(spanStyle.getFontSize()) ? DefaultFontSize : spanStyle.getFontSize();
        androidx.compose.ui.text.font.FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = androidx.compose.ui.text.font.FontWeight.INSTANCE.getNormal();
        }
        androidx.compose.ui.text.font.FontWeight fontWeight2 = fontWeight;
        androidx.compose.ui.text.font.FontStyle fontStyle = spanStyle.getFontStyle();
        androidx.compose.ui.text.font.FontStyle fontStyleM5402boximpl = androidx.compose.ui.text.font.FontStyle.m5402boximpl(fontStyle != null ? fontStyle.m5408unboximpl() : androidx.compose.ui.text.font.FontStyle.INSTANCE.m5412getNormal_LCdwA());
        androidx.compose.ui.text.font.FontSynthesis fontSynthesis = spanStyle.getFontSynthesis();
        androidx.compose.ui.text.font.FontSynthesis fontSynthesisM5413boximpl = androidx.compose.ui.text.font.FontSynthesis.m5413boximpl(fontSynthesis != null ? fontSynthesis.getValue() : androidx.compose.ui.text.font.FontSynthesis.INSTANCE.m5422getAllGVVA2EU());
        androidx.compose.ui.text.font.SystemFontFamily fontFamily = spanStyle.getFontFamily();
        if (fontFamily == null) {
            fontFamily = androidx.compose.ui.text.font.FontFamily.INSTANCE.getDefault();
        }
        androidx.compose.ui.text.font.FontFamily fontFamily2 = fontFamily;
        java.lang.String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        java.lang.String str = fontFeatureSettings;
        long letterSpacing = androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(spanStyle.getLetterSpacing()) ? DefaultLetterSpacing : spanStyle.getLetterSpacing();
        androidx.compose.ui.text.style.BaselineShift baselineShift = spanStyle.getBaselineShift();
        androidx.compose.ui.text.style.BaselineShift baselineShiftM5571boximpl = androidx.compose.ui.text.style.BaselineShift.m5571boximpl(baselineShift != null ? baselineShift.m5577unboximpl() : androidx.compose.ui.text.style.BaselineShift.INSTANCE.m5581getNoney9eOQZs());
        androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = androidx.compose.ui.text.style.TextGeometricTransform.INSTANCE.getNone$ui_text_release();
        }
        androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        androidx.compose.ui.text.intl.LocaleList localeList = spanStyle.getLocaleList();
        if (localeList == null) {
            localeList = androidx.compose.ui.text.intl.LocaleList.INSTANCE.getCurrent();
        }
        androidx.compose.ui.text.intl.LocaleList localeList2 = localeList;
        long background = spanStyle.getBackground();
        if (background == androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU()) {
            background = DefaultBackgroundColor;
        }
        long j = background;
        androidx.compose.ui.text.style.TextDecoration textDecoration = spanStyle.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = androidx.compose.ui.text.style.TextDecoration.INSTANCE.getNone();
        }
        androidx.compose.ui.text.style.TextDecoration textDecoration2 = textDecoration;
        androidx.compose.ui.graphics.Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = androidx.compose.ui.graphics.Shadow.INSTANCE.getNone();
        }
        androidx.compose.ui.graphics.Shadow shadow2 = shadow;
        androidx.compose.ui.text.PlatformSpanStyle platformStyle = spanStyle.getPlatformStyle();
        androidx.compose.ui.graphics.drawscope.Fill drawStyle = spanStyle.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE;
        }
        return new androidx.compose.ui.text.SpanStyle(textForegroundStyleTakeOrElse, fontSize, fontWeight2, fontStyleM5402boximpl, fontSynthesisM5413boximpl, fontFamily2, str, letterSpacing, baselineShiftM5571boximpl, textGeometricTransform2, localeList2, j, textDecoration2, shadow2, platformStyle, drawStyle, (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }

    private static final androidx.compose.ui.text.PlatformSpanStyle mergePlatformStyle(androidx.compose.ui.text.SpanStyle spanStyle, androidx.compose.ui.text.PlatformSpanStyle platformSpanStyle) {
        if (spanStyle.getPlatformStyle() == null) {
            return platformSpanStyle;
        }
        if (platformSpanStyle == null) {
            return spanStyle.getPlatformStyle();
        }
        return spanStyle.getPlatformStyle().merge(platformSpanStyle);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0033  */
    /* JADX INFO: renamed from: fastMerge-dSHsh3o, reason: not valid java name */
    public static final androidx.compose.ui.text.SpanStyle m5259fastMergedSHsh3o(androidx.compose.ui.text.SpanStyle spanStyle, long j, androidx.compose.ui.graphics.Brush brush, float f, long j2, androidx.compose.ui.text.font.FontWeight fontWeight, androidx.compose.ui.text.font.FontStyle fontStyle, androidx.compose.ui.text.font.FontSynthesis fontSynthesis, androidx.compose.ui.text.font.FontFamily fontFamily, java.lang.String str, long j3, androidx.compose.ui.text.style.BaselineShift baselineShift, androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransform, androidx.compose.ui.text.intl.LocaleList localeList, long j4, androidx.compose.ui.text.style.TextDecoration textDecoration, androidx.compose.ui.graphics.Shadow shadow, androidx.compose.ui.text.PlatformSpanStyle platformSpanStyle, androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle) {
        androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransform2;
        androidx.compose.ui.text.PlatformSpanStyle platformSpanStyle2;
        androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle2;
        androidx.compose.ui.text.style.TextForegroundStyle textForegroundStyleM5708from8_81llA;
        androidx.compose.ui.text.font.FontWeight fontWeight2 = fontWeight;
        androidx.compose.ui.text.font.FontStyle fontStyle2 = fontStyle;
        androidx.compose.ui.text.font.FontSynthesis fontSynthesis2 = fontSynthesis;
        java.lang.String fontFeatureSettings = str;
        androidx.compose.ui.text.style.BaselineShift baselineShift2 = baselineShift;
        if ((!androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(j2)) && !androidx.compose.ui.unit.TextUnit.m5983equalsimpl0(j2, spanStyle.getFontSize())) {
            textGeometricTransform2 = textGeometricTransform;
            platformSpanStyle2 = platformSpanStyle;
            drawStyle2 = drawStyle;
        } else if ((brush != null || j == androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() || androidx.compose.ui.graphics.Color.m3475equalsimpl0(j, spanStyle.getTextForegroundStyle().mo5585getColor0d7_KjU())) && ((fontStyle2 == null || kotlin.jvm.internal.Intrinsics.areEqual(fontStyle2, spanStyle.getFontStyle())) && ((fontWeight2 == null || kotlin.jvm.internal.Intrinsics.areEqual(fontWeight2, spanStyle.getFontWeight())) && ((fontFamily == null || fontFamily == spanStyle.getFontFamily()) && (!(!androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(j3)) || androidx.compose.ui.unit.TextUnit.m5983equalsimpl0(j3, spanStyle.getLetterSpacing())))))) {
            if ((textDecoration == null || kotlin.jvm.internal.Intrinsics.areEqual(textDecoration, spanStyle.getTextDecoration())) && kotlin.jvm.internal.Intrinsics.areEqual(brush, spanStyle.getTextForegroundStyle().getBrush()) && ((brush == null || f == spanStyle.getTextForegroundStyle().getAlpha()) && ((fontSynthesis2 == null || kotlin.jvm.internal.Intrinsics.areEqual(fontSynthesis2, spanStyle.getFontSynthesis())) && ((fontFeatureSettings == null || kotlin.jvm.internal.Intrinsics.areEqual(fontFeatureSettings, spanStyle.getFontFeatureSettings())) && (baselineShift2 == null || kotlin.jvm.internal.Intrinsics.areEqual(baselineShift2, spanStyle.getBaselineShift())))))) {
                textGeometricTransform2 = textGeometricTransform;
                if ((textGeometricTransform2 == null || kotlin.jvm.internal.Intrinsics.areEqual(textGeometricTransform2, spanStyle.getTextGeometricTransform())) && (localeList == null || kotlin.jvm.internal.Intrinsics.areEqual(localeList, spanStyle.getLocaleList()))) {
                    if ((j4 == androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() || androidx.compose.ui.graphics.Color.m3475equalsimpl0(j4, spanStyle.getBackground())) && (shadow == null || kotlin.jvm.internal.Intrinsics.areEqual(shadow, spanStyle.getShadow()))) {
                        platformSpanStyle2 = platformSpanStyle;
                        if (platformSpanStyle2 == null || kotlin.jvm.internal.Intrinsics.areEqual(platformSpanStyle2, spanStyle.getPlatformStyle())) {
                            drawStyle2 = drawStyle;
                            if (drawStyle2 == null || kotlin.jvm.internal.Intrinsics.areEqual(drawStyle2, spanStyle.getDrawStyle())) {
                                return spanStyle;
                            }
                            spanStyle = spanStyle;
                        } else {
                            spanStyle = spanStyle;
                            drawStyle2 = drawStyle;
                        }
                    } else {
                        spanStyle = spanStyle;
                        platformSpanStyle2 = platformSpanStyle;
                        drawStyle2 = drawStyle;
                    }
                }
            } else {
                textGeometricTransform2 = textGeometricTransform;
            }
            platformSpanStyle2 = platformSpanStyle;
            drawStyle2 = drawStyle;
        } else {
            textGeometricTransform2 = textGeometricTransform;
            platformSpanStyle2 = platformSpanStyle;
            drawStyle2 = drawStyle;
        }
        if (brush != null) {
            textForegroundStyleM5708from8_81llA = androidx.compose.ui.text.style.TextForegroundStyle.INSTANCE.from(brush, f);
        } else {
            textForegroundStyleM5708from8_81llA = androidx.compose.ui.text.style.TextForegroundStyle.INSTANCE.m5708from8_81llA(j);
        }
        androidx.compose.ui.text.style.TextForegroundStyle textForegroundStyleMerge = spanStyle.getTextForegroundStyle().merge(textForegroundStyleM5708from8_81llA);
        androidx.compose.ui.text.font.FontFamily fontFamily2 = fontFamily == null ? spanStyle.getFontFamily() : fontFamily;
        long fontSize = !androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(j2) ? j2 : spanStyle.getFontSize();
        if (fontWeight2 == null) {
            fontWeight2 = spanStyle.getFontWeight();
        }
        if (fontStyle2 == null) {
            fontStyle2 = spanStyle.getFontStyle();
        }
        if (fontSynthesis2 == null) {
            fontSynthesis2 = spanStyle.getFontSynthesis();
        }
        if (fontFeatureSettings == null) {
            fontFeatureSettings = spanStyle.getFontFeatureSettings();
        }
        long letterSpacing = !androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(j3) ? j3 : spanStyle.getLetterSpacing();
        if (baselineShift2 == null) {
            baselineShift2 = spanStyle.getBaselineShift();
        }
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = spanStyle.getTextGeometricTransform();
        }
        androidx.compose.ui.text.intl.LocaleList localeList2 = localeList == null ? spanStyle.getLocaleList() : localeList;
        long background = j4 != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? j4 : spanStyle.getBackground();
        androidx.compose.ui.text.style.TextDecoration textDecoration2 = textDecoration == null ? spanStyle.getTextDecoration() : textDecoration;
        androidx.compose.ui.graphics.Shadow shadow2 = shadow == null ? spanStyle.getShadow() : shadow;
        androidx.compose.ui.text.PlatformSpanStyle platformSpanStyleMergePlatformStyle = mergePlatformStyle(spanStyle, platformSpanStyle2);
        if (drawStyle2 == null) {
            drawStyle2 = spanStyle.getDrawStyle();
        }
        return new androidx.compose.ui.text.SpanStyle(textForegroundStyleMerge, fontSize, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, fontFeatureSettings, letterSpacing, baselineShift2, textGeometricTransform2, localeList2, background, textDecoration2, shadow2, platformSpanStyleMergePlatformStyle, drawStyle2, (kotlin.jvm.internal.DefaultConstructorMarker) null);
    }
}
