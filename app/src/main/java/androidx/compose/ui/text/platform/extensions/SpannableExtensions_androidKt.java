package androidx.compose.ui.text.platform.extensions;

/* JADX INFO: compiled from: SpannableExtensions.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000Ð\u0001\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aF\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00120\u00112\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000e0\u0014H\u0000\u001a\u0010\u0010\u0016\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\nH\u0002\u001a*\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\f\u0010\u001d\u001a\u00020\u0001*\u00020\u001eH\u0002\u001a\u0016\u0010\u001f\u001a\u00020\u0002*\u0004\u0018\u00010\u00022\u0006\u0010 \u001a\u00020\u0002H\u0002\u001a.\u0010!\u001a\u00020\u000e*\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a.\u0010)\u001a\u00020\u000e*\u00020\"2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0002\b,\u001a.\u0010-\u001a\u00020\u000e*\u00020\"2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002\u001a.\u00101\u001a\u00020\u000e*\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b2\u0010(\u001a&\u00103\u001a\u00020\u000e*\u00020\"2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002\u001aP\u00106\u001a\u00020\u000e*\u00020\"2\u0006\u00107\u001a\u00020\u001e2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00120\u00112&\u00108\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010:\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>09H\u0002\u001a&\u0010?\u001a\u00020\u000e*\u00020\"2\b\u0010@\u001a\u0004\u0018\u00010A2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002\u001a6\u0010B\u001a\u00020\u000e*\u00020\"2\u0006\u0010C\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\bD\u0010E\u001a&\u0010F\u001a\u00020\u000e*\u00020\"2\b\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002\u001a.\u0010I\u001a\u00020\u000e*\u00020\"2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\bJ\u0010K\u001a6\u0010I\u001a\u00020\u000e*\u00020\"2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\n2\u0006\u0010L\u001a\u00020MH\u0000ø\u0001\u0000¢\u0006\u0004\bN\u0010O\u001a&\u0010P\u001a\u00020\u000e*\u00020\"2\b\u0010Q\u001a\u0004\u0018\u00010R2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0000\u001a&\u0010S\u001a\u00020\u000e*\u00020\"2\b\u0010T\u001a\u0004\u0018\u00010U2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0002\u001a$\u0010V\u001a\u00020\u000e*\u00020\"2\u0006\u0010W\u001a\u00020X2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0000\u001a\"\u0010Y\u001a\u00020\u000e*\u00020\"2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\t\u001a\u00020\nH\u0002\u001aX\u0010[\u001a\u00020\u000e*\u00020\"2\u0006\u00107\u001a\u00020\u001e2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00120\u00112\u0006\u0010\t\u001a\u00020\n2&\u00108\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010:\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>09H\u0000\u001a&\u0010\\\u001a\u00020\u000e*\u00020\"2\b\u0010]\u001a\u0004\u0018\u00010^2\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0015H\u0000\u001a&\u0010_\u001a\u00020\u000e*\u00020\"2\b\u0010`\u001a\u0004\u0018\u00010a2\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\nH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006b"}, d2 = {"needsLetterSpacingSpan", "", "Landroidx/compose/ui/text/SpanStyle;", "getNeedsLetterSpacingSpan", "(Landroidx/compose/ui/text/SpanStyle;)Z", "createLetterSpacingSpan", "Landroid/text/style/MetricAffectingSpan;", "letterSpacing", "Landroidx/compose/ui/unit/TextUnit;", "density", "Landroidx/compose/ui/unit/Density;", "createLetterSpacingSpan-eAf_CNQ", "(JLandroidx/compose/ui/unit/Density;)Landroid/text/style/MetricAffectingSpan;", "flattenFontStylesAndApply", "", "contextFontSpanStyle", "spanStyles", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "block", "Lkotlin/Function3;", "", "isNonLinearFontScalingActive", "resolveLineHeightInPx", "", "lineHeight", "contextFontSize", "resolveLineHeightInPx-o2QH7mI", "(JFLandroidx/compose/ui/unit/Density;)F", "hasFontAttributes", "Landroidx/compose/ui/text/TextStyle;", "merge", "spanStyle", "setBackground", "Landroid/text/Spannable;", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "start", "end", "setBackground-RPmYEkk", "(Landroid/text/Spannable;JII)V", "setBaselineShift", "baselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "setBaselineShift-0ocSgnM", "setBrush", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "setColor", "setColor-RPmYEkk", "setDrawStyle", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "setFontAttributes", "contextTextStyle", "resolveTypeface", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroid/graphics/Typeface;", "setFontFeatureSettings", "fontFeatureSettings", "", "setFontSize", "fontSize", "setFontSize-KmRG4DE", "(Landroid/text/Spannable;JLandroidx/compose/ui/unit/Density;II)V", "setGeometricTransform", "textGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "setLineHeight", "setLineHeight-r9BaKPg", "(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/Density;)V", "lineHeightStyle", "Landroidx/compose/ui/text/style/LineHeightStyle;", "setLineHeight-KmRG4DE", "(Landroid/text/Spannable;JFLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/style/LineHeightStyle;)V", "setLocaleList", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "setShadow", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "setSpan", "span", "", "setSpanStyle", "spanStyleRange", "setSpanStyles", "setTextDecoration", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "setTextIndent", "textIndent", "Landroidx/compose/ui/text/style/TextIndent;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpannableExtensions_androidKt {
    public static final void setSpan(android.text.Spannable spannable, java.lang.Object obj, int i, int i2) {
        spannable.setSpan(obj, i, i2, 33);
    }

    public static final void setTextIndent(android.text.Spannable spannable, androidx.compose.ui.text.style.TextIndent textIndent, float f, androidx.compose.ui.unit.Density density) {
        float fM5986getValueimpl;
        if (textIndent != null) {
            if ((androidx.compose.ui.unit.TextUnit.m5983equalsimpl0(textIndent.getFirstLine(), androidx.compose.ui.unit.TextUnitKt.getSp(0)) && androidx.compose.ui.unit.TextUnit.m5983equalsimpl0(textIndent.getRestLine(), androidx.compose.ui.unit.TextUnitKt.getSp(0))) || androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(textIndent.getFirstLine()) || androidx.compose.ui.unit.TextUnitKt.m6004isUnspecifiedR2X_6o(textIndent.getRestLine())) {
                return;
            }
            long jM5985getTypeUIouoOA = androidx.compose.ui.unit.TextUnit.m5985getTypeUIouoOA(textIndent.getFirstLine());
            float fM5986getValueimpl2 = 0.0f;
            if (androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6019getSpUIouoOA())) {
                fM5986getValueimpl = density.mo376toPxR2X_6o(textIndent.getFirstLine());
            } else {
                fM5986getValueimpl = androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6018getEmUIouoOA()) ? androidx.compose.ui.unit.TextUnit.m5986getValueimpl(textIndent.getFirstLine()) * f : 0.0f;
            }
            long jM5985getTypeUIouoOA2 = androidx.compose.ui.unit.TextUnit.m5985getTypeUIouoOA(textIndent.getRestLine());
            if (androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA2, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6019getSpUIouoOA())) {
                fM5986getValueimpl2 = density.mo376toPxR2X_6o(textIndent.getRestLine());
            } else if (androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA2, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6018getEmUIouoOA())) {
                fM5986getValueimpl2 = androidx.compose.ui.unit.TextUnit.m5986getValueimpl(textIndent.getRestLine()) * f;
            }
            setSpan(spannable, new android.text.style.LeadingMarginSpan.Standard((int) java.lang.Math.ceil(fM5986getValueimpl), (int) java.lang.Math.ceil(fM5986getValueimpl2)), 0, spannable.length());
        }
    }

    /* JADX INFO: renamed from: setLineHeight-KmRG4DE, reason: not valid java name */
    public static final void m5564setLineHeightKmRG4DE(android.text.Spannable spannable, long j, float f, androidx.compose.ui.unit.Density density, androidx.compose.ui.text.style.LineHeightStyle lineHeightStyle) {
        float fM5559resolveLineHeightInPxo2QH7mI = m5559resolveLineHeightInPxo2QH7mI(j, f, density);
        if (java.lang.Float.isNaN(fM5559resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        android.text.Spannable spannable2 = spannable;
        setSpan(spannable, new androidx.compose.ui.text.android.style.LineHeightStyleSpan(fM5559resolveLineHeightInPxo2QH7mI, 0, (spannable2.length() == 0 || kotlin.text.StringsKt.last(spannable2) == '\n') ? spannable.length() + 1 : spannable.length(), androidx.compose.ui.text.style.LineHeightStyle.Trim.m5672isTrimFirstLineTopimpl$ui_text_release(lineHeightStyle.getTrim()), androidx.compose.ui.text.style.LineHeightStyle.Trim.m5673isTrimLastLineBottomimpl$ui_text_release(lineHeightStyle.getTrim()), lineHeightStyle.getAlignment()), 0, spannable.length());
    }

    /* JADX INFO: renamed from: setLineHeight-r9BaKPg, reason: not valid java name */
    public static final void m5565setLineHeightr9BaKPg(android.text.Spannable spannable, long j, float f, androidx.compose.ui.unit.Density density) {
        float fM5559resolveLineHeightInPxo2QH7mI = m5559resolveLineHeightInPxo2QH7mI(j, f, density);
        if (java.lang.Float.isNaN(fM5559resolveLineHeightInPxo2QH7mI)) {
            return;
        }
        setSpan(spannable, new androidx.compose.ui.text.android.style.LineHeightSpan(fM5559resolveLineHeightInPxo2QH7mI), 0, spannable.length());
    }

    /* JADX INFO: renamed from: resolveLineHeightInPx-o2QH7mI, reason: not valid java name */
    private static final float m5559resolveLineHeightInPxo2QH7mI(long j, float f, androidx.compose.ui.unit.Density density) {
        float fM5986getValueimpl;
        long jM5985getTypeUIouoOA = androidx.compose.ui.unit.TextUnit.m5985getTypeUIouoOA(j);
        if (androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6019getSpUIouoOA())) {
            if (!isNonLinearFontScalingActive(density)) {
                return density.mo376toPxR2X_6o(j);
            }
            fM5986getValueimpl = androidx.compose.ui.unit.TextUnit.m5986getValueimpl(j) / androidx.compose.ui.unit.TextUnit.m5986getValueimpl(density.mo380toSpkPz2Gy4(f));
        } else {
            if (!androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6018getEmUIouoOA())) {
                return Float.NaN;
            }
            fM5986getValueimpl = androidx.compose.ui.unit.TextUnit.m5986getValueimpl(j);
        }
        return fM5986getValueimpl * f;
    }

    private static final boolean isNonLinearFontScalingActive(androidx.compose.ui.unit.Density density) {
        return ((double) density.getFontScale()) > 1.05d;
    }

    public static final void setSpanStyles(android.text.Spannable spannable, androidx.compose.ui.text.TextStyle textStyle, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> list, androidx.compose.ui.unit.Density density, kotlin.jvm.functions.Function4<? super androidx.compose.ui.text.font.FontFamily, ? super androidx.compose.ui.text.font.FontWeight, ? super androidx.compose.ui.text.font.FontStyle, ? super androidx.compose.ui.text.font.FontSynthesis, ? extends android.graphics.Typeface> function4) {
        android.text.style.MetricAffectingSpan metricAffectingSpanM5558createLetterSpacingSpaneAf_CNQ;
        setFontAttributes(spannable, textStyle, list, function4);
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle> range = list.get(i);
            int start = range.getStart();
            int end = range.getEnd();
            if (start >= 0 && start < spannable.length() && end > start && end <= spannable.length()) {
                setSpanStyle(spannable, range, density);
                if (getNeedsLetterSpacingSpan(range.getItem())) {
                    z = true;
                }
            }
        }
        if (z) {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle> range2 = list.get(i2);
                int start2 = range2.getStart();
                int end2 = range2.getEnd();
                androidx.compose.ui.text.SpanStyle item = range2.getItem();
                if (start2 >= 0 && start2 < spannable.length() && end2 > start2 && end2 <= spannable.length() && (metricAffectingSpanM5558createLetterSpacingSpaneAf_CNQ = m5558createLetterSpacingSpaneAf_CNQ(item.getLetterSpacing(), density)) != null) {
                    setSpan(spannable, metricAffectingSpanM5558createLetterSpacingSpaneAf_CNQ, start2, end2);
                }
            }
        }
    }

    private static final void setSpanStyle(android.text.Spannable spannable, androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle> range, androidx.compose.ui.unit.Density density) {
        int start = range.getStart();
        int end = range.getEnd();
        androidx.compose.ui.text.SpanStyle item = range.getItem();
        m5561setBaselineShift0ocSgnM(spannable, item.getBaselineShift(), start, end);
        m5562setColorRPmYEkk(spannable, item.m5254getColor0d7_KjU(), start, end);
        setBrush(spannable, item.getBrush(), item.getAlpha(), start, end);
        setTextDecoration(spannable, item.getTextDecoration(), start, end);
        m5563setFontSizeKmRG4DE(spannable, item.getFontSize(), density, start, end);
        setFontFeatureSettings(spannable, item.getFontFeatureSettings(), start, end);
        setGeometricTransform(spannable, item.getTextGeometricTransform(), start, end);
        setLocaleList(spannable, item.getLocaleList(), start, end);
        m5560setBackgroundRPmYEkk(spannable, item.getBackground(), start, end);
        setShadow(spannable, item.getShadow(), start, end);
        setDrawStyle(spannable, item.getDrawStyle(), start, end);
    }

    public static final void flattenFontStylesAndApply(androidx.compose.ui.text.SpanStyle spanStyle, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> list, kotlin.jvm.functions.Function3<? super androidx.compose.ui.text.SpanStyle, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> function3) {
        if (list.size() <= 1) {
            if (!list.isEmpty()) {
                function3.invoke(merge(spanStyle, list.get(0).getItem()), java.lang.Integer.valueOf(list.get(0).getStart()), java.lang.Integer.valueOf(list.get(0).getEnd()));
                return;
            }
            return;
        }
        int size = list.size();
        int i = size * 2;
        java.lang.Integer[] numArr = new java.lang.Integer[i];
        for (int i2 = 0; i2 < i; i2++) {
            numArr[i2] = 0;
        }
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle> range = list.get(i3);
            numArr[i3] = java.lang.Integer.valueOf(range.getStart());
            numArr[i3 + size] = java.lang.Integer.valueOf(range.getEnd());
        }
        kotlin.collections.ArraysKt.sort((java.lang.Object[]) numArr);
        int iIntValue = ((java.lang.Number) kotlin.collections.ArraysKt.first(numArr)).intValue();
        for (int i4 = 0; i4 < i; i4++) {
            int iIntValue2 = numArr[i4].intValue();
            if (iIntValue2 != iIntValue) {
                int size3 = list.size();
                androidx.compose.ui.text.SpanStyle spanStyleMerge = spanStyle;
                for (int i5 = 0; i5 < size3; i5++) {
                    androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle> range2 = list.get(i5);
                    if (range2.getStart() != range2.getEnd() && androidx.compose.ui.text.AnnotatedStringKt.intersect(iIntValue, iIntValue2, range2.getStart(), range2.getEnd())) {
                        spanStyleMerge = merge(spanStyleMerge, range2.getItem());
                    }
                }
                if (spanStyleMerge != null) {
                    function3.invoke(spanStyleMerge, java.lang.Integer.valueOf(iIntValue), java.lang.Integer.valueOf(iIntValue2));
                }
                iIntValue = iIntValue2;
            }
        }
    }

    /* JADX INFO: renamed from: createLetterSpacingSpan-eAf_CNQ, reason: not valid java name */
    private static final android.text.style.MetricAffectingSpan m5558createLetterSpacingSpaneAf_CNQ(long j, androidx.compose.ui.unit.Density density) {
        long jM5985getTypeUIouoOA = androidx.compose.ui.unit.TextUnit.m5985getTypeUIouoOA(j);
        if (androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6019getSpUIouoOA())) {
            return new androidx.compose.ui.text.android.style.LetterSpacingSpanPx(density.mo376toPxR2X_6o(j));
        }
        if (androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6018getEmUIouoOA())) {
            return new androidx.compose.ui.text.android.style.LetterSpacingSpanEm(androidx.compose.ui.unit.TextUnit.m5986getValueimpl(j));
        }
        return null;
    }

    private static final boolean getNeedsLetterSpacingSpan(androidx.compose.ui.text.SpanStyle spanStyle) {
        return androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(androidx.compose.ui.unit.TextUnit.m5985getTypeUIouoOA(spanStyle.getLetterSpacing()), androidx.compose.ui.unit.TextUnitType.INSTANCE.m6019getSpUIouoOA()) || androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(androidx.compose.ui.unit.TextUnit.m5985getTypeUIouoOA(spanStyle.getLetterSpacing()), androidx.compose.ui.unit.TextUnitType.INSTANCE.m6018getEmUIouoOA());
    }

    private static final void setShadow(android.text.Spannable spannable, androidx.compose.ui.graphics.Shadow shadow, int i, int i2) {
        if (shadow != null) {
            setSpan(spannable, new androidx.compose.ui.text.android.style.ShadowSpan(androidx.compose.ui.graphics.ColorKt.m3528toArgb8_81llA(shadow.getColor()), androidx.compose.ui.geometry.Offset.m3233getXimpl(shadow.getOffset()), androidx.compose.ui.geometry.Offset.m3234getYimpl(shadow.getOffset()), androidx.compose.ui.text.platform.extensions.TextPaintExtensions_androidKt.correctBlurRadius(shadow.getBlurRadius())), i, i2);
        }
    }

    private static final void setDrawStyle(android.text.Spannable spannable, androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle, int i, int i2) {
        if (drawStyle != null) {
            setSpan(spannable, new androidx.compose.ui.text.platform.style.DrawStyleSpan(drawStyle), i, i2);
        }
    }

    public static final void setLocaleList(android.text.Spannable spannable, androidx.compose.ui.text.intl.LocaleList localeList, int i, int i2) {
        if (localeList != null) {
            setSpan(spannable, androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods.INSTANCE.localeSpan(localeList), i, i2);
        }
    }

    private static final void setGeometricTransform(android.text.Spannable spannable, androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransform, int i, int i2) {
        if (textGeometricTransform != null) {
            setSpan(spannable, new android.text.style.ScaleXSpan(textGeometricTransform.getScaleX()), i, i2);
            setSpan(spannable, new androidx.compose.ui.text.android.style.SkewXSpan(textGeometricTransform.getSkewX()), i, i2);
        }
    }

    private static final void setFontFeatureSettings(android.text.Spannable spannable, java.lang.String str, int i, int i2) {
        if (str != null) {
            setSpan(spannable, new androidx.compose.ui.text.android.style.FontFeatureSpan(str), i, i2);
        }
    }

    /* JADX INFO: renamed from: setFontSize-KmRG4DE, reason: not valid java name */
    public static final void m5563setFontSizeKmRG4DE(android.text.Spannable spannable, long j, androidx.compose.ui.unit.Density density, int i, int i2) {
        long jM5985getTypeUIouoOA = androidx.compose.ui.unit.TextUnit.m5985getTypeUIouoOA(j);
        if (androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6019getSpUIouoOA())) {
            setSpan(spannable, new android.text.style.AbsoluteSizeSpan(kotlin.math.MathKt.roundToInt(density.mo376toPxR2X_6o(j)), false), i, i2);
        } else if (androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM5985getTypeUIouoOA, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6018getEmUIouoOA())) {
            setSpan(spannable, new android.text.style.RelativeSizeSpan(androidx.compose.ui.unit.TextUnit.m5986getValueimpl(j)), i, i2);
        }
    }

    public static final void setTextDecoration(android.text.Spannable spannable, androidx.compose.ui.text.style.TextDecoration textDecoration, int i, int i2) {
        if (textDecoration != null) {
            setSpan(spannable, new androidx.compose.ui.text.android.style.TextDecorationSpan(textDecoration.contains(androidx.compose.ui.text.style.TextDecoration.INSTANCE.getUnderline()), textDecoration.contains(androidx.compose.ui.text.style.TextDecoration.INSTANCE.getLineThrough())), i, i2);
        }
    }

    /* JADX INFO: renamed from: setBaselineShift-0ocSgnM, reason: not valid java name */
    private static final void m5561setBaselineShift0ocSgnM(android.text.Spannable spannable, androidx.compose.ui.text.style.BaselineShift baselineShift, int i, int i2) {
        if (baselineShift != null) {
            setSpan(spannable, new androidx.compose.ui.text.android.style.BaselineShiftSpan(baselineShift.m5577unboximpl()), i, i2);
        }
    }

    private static final void setBrush(android.text.Spannable spannable, androidx.compose.ui.graphics.Brush brush, float f, int i, int i2) {
        if (brush != null) {
            if (brush instanceof androidx.compose.ui.graphics.SolidColor) {
                m5562setColorRPmYEkk(spannable, ((androidx.compose.ui.graphics.SolidColor) brush).getValue(), i, i2);
            } else if (brush instanceof androidx.compose.ui.graphics.ShaderBrush) {
                setSpan(spannable, new androidx.compose.ui.text.platform.style.ShaderBrushSpan((androidx.compose.ui.graphics.ShaderBrush) brush, f), i, i2);
            }
        }
    }

    private static final boolean hasFontAttributes(androidx.compose.ui.text.TextStyle textStyle) {
        return androidx.compose.ui.text.platform.extensions.TextPaintExtensions_androidKt.hasFontAttributes(textStyle.toSpanStyle()) || textStyle.m5328getFontSynthesisZQGJjVo() != null;
    }

    private static final androidx.compose.ui.text.SpanStyle merge(androidx.compose.ui.text.SpanStyle spanStyle, androidx.compose.ui.text.SpanStyle spanStyle2) {
        return spanStyle == null ? spanStyle2 : spanStyle.merge(spanStyle2);
    }

    private static final void setFontAttributes(final android.text.Spannable spannable, androidx.compose.ui.text.TextStyle textStyle, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> list, final kotlin.jvm.functions.Function4<? super androidx.compose.ui.text.font.FontFamily, ? super androidx.compose.ui.text.font.FontWeight, ? super androidx.compose.ui.text.font.FontStyle, ? super androidx.compose.ui.text.font.FontSynthesis, ? extends android.graphics.Typeface> function4) {
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle> range = list.get(i);
            androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle> range2 = range;
            if (androidx.compose.ui.text.platform.extensions.TextPaintExtensions_androidKt.hasFontAttributes(range2.getItem()) || range2.getItem().getFontSynthesis() != null) {
                arrayList.add(range);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        flattenFontStylesAndApply(hasFontAttributes(textStyle) ? new androidx.compose.ui.text.SpanStyle(0L, 0L, textStyle.getFontWeight(), textStyle.m5327getFontStyle4Lr2A7w(), textStyle.m5328getFontSynthesisZQGJjVo(), textStyle.getFontFamily(), (java.lang.String) null, 0L, (androidx.compose.ui.text.style.BaselineShift) null, (androidx.compose.ui.text.style.TextGeometricTransform) null, (androidx.compose.ui.text.intl.LocaleList) null, 0L, (androidx.compose.ui.text.style.TextDecoration) null, (androidx.compose.ui.graphics.Shadow) null, (androidx.compose.ui.text.PlatformSpanStyle) null, (androidx.compose.ui.graphics.drawscope.DrawStyle) null, 65475, (kotlin.jvm.internal.DefaultConstructorMarker) null) : null, arrayList2, new kotlin.jvm.functions.Function3<androidx.compose.ui.text.SpanStyle, java.lang.Integer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.setFontAttributes.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.text.SpanStyle spanStyle, java.lang.Integer num, java.lang.Integer num2) {
                invoke(spanStyle, num.intValue(), num2.intValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.text.SpanStyle spanStyle, int i2, int i3) {
                android.text.Spannable spannable2 = spannable;
                kotlin.jvm.functions.Function4<androidx.compose.ui.text.font.FontFamily, androidx.compose.ui.text.font.FontWeight, androidx.compose.ui.text.font.FontStyle, androidx.compose.ui.text.font.FontSynthesis, android.graphics.Typeface> function5 = function4;
                androidx.compose.ui.text.font.FontFamily fontFamily = spanStyle.getFontFamily();
                androidx.compose.ui.text.font.FontWeight fontWeight = spanStyle.getFontWeight();
                if (fontWeight == null) {
                    fontWeight = androidx.compose.ui.text.font.FontWeight.INSTANCE.getNormal();
                }
                androidx.compose.ui.text.font.FontStyle fontStyle = spanStyle.getFontStyle();
                androidx.compose.ui.text.font.FontStyle fontStyleM5402boximpl = androidx.compose.ui.text.font.FontStyle.m5402boximpl(fontStyle != null ? fontStyle.m5408unboximpl() : androidx.compose.ui.text.font.FontStyle.INSTANCE.m5412getNormal_LCdwA());
                androidx.compose.ui.text.font.FontSynthesis fontSynthesis = spanStyle.getFontSynthesis();
                spannable2.setSpan(new androidx.compose.ui.text.android.style.TypefaceSpan(function5.invoke(fontFamily, fontWeight, fontStyleM5402boximpl, androidx.compose.ui.text.font.FontSynthesis.m5413boximpl(fontSynthesis != null ? fontSynthesis.getValue() : androidx.compose.ui.text.font.FontSynthesis.INSTANCE.m5422getAllGVVA2EU()))), i2, i3, 33);
            }
        });
    }

    /* JADX INFO: renamed from: setBackground-RPmYEkk, reason: not valid java name */
    public static final void m5560setBackgroundRPmYEkk(android.text.Spannable spannable, long j, int i, int i2) {
        if (j != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU()) {
            setSpan(spannable, new android.text.style.BackgroundColorSpan(androidx.compose.ui.graphics.ColorKt.m3528toArgb8_81llA(j)), i, i2);
        }
    }

    /* JADX INFO: renamed from: setColor-RPmYEkk, reason: not valid java name */
    public static final void m5562setColorRPmYEkk(android.text.Spannable spannable, long j, int i, int i2) {
        if (j != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU()) {
            setSpan(spannable, new android.text.style.ForegroundColorSpan(androidx.compose.ui.graphics.ColorKt.m3528toArgb8_81llA(j)), i, i2);
        }
    }
}
