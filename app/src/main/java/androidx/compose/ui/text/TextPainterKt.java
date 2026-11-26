package androidx.compose.ui.text;

/* JADX INFO: compiled from: TextPainter.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0096\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001af\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001ah\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0080\u0001\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\u0014\b\u0002\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0(2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001aj\u0010\u0005\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020/2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a&\u00102\u001a\u000203*\u00020\u00062\u0006\u0010+\u001a\u00020,2\u0006\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00105\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"clip", "", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "drawText", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "brush", "Landroidx/compose/ui/graphics/Brush;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "alpha", "", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "drawText-LVfH_YU", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/graphics/Brush;JFLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "drawText-d8-rzKo", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextLayoutResult;JJFLandroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/drawscope/DrawStyle;I)V", "textMeasurer", "Landroidx/compose/ui/text/TextMeasurer;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "size", "Landroidx/compose/ui/geometry/Size;", "drawText-JFhB2K4", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextMeasurer;Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextStyle;IZILjava/util/List;JI)V", "", "drawText-TPWCCtM", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/text/TextMeasurer;Ljava/lang/String;JLandroidx/compose/ui/text/TextStyle;IZIJI)V", "textLayoutConstraints", "Landroidx/compose/ui/unit/Constraints;", "textLayoutConstraints-v_w8tDc", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JJ)J", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextPainterKt {
    /* JADX INFO: renamed from: drawText-JFhB2K4, reason: not valid java name */
    public static final void m5274drawTextJFhB2K4(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, androidx.compose.ui.text.TextMeasurer textMeasurer, androidx.compose.ui.text.AnnotatedString annotatedString, long j, androidx.compose.ui.text.TextStyle textStyle, int i, boolean z, int i2, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> list, long j2, int i3) {
        androidx.compose.ui.text.TextLayoutResult textLayoutResultM5271measurexDpz5zY$default = androidx.compose.ui.text.TextMeasurer.m5271measurexDpz5zY$default(textMeasurer, annotatedString, textStyle, i, z, i2, list, m5282textLayoutConstraintsv_w8tDc(drawScope, j2, j), drawScope.getLayoutDirection(), drawScope, null, false, 1536, null);
        androidx.compose.ui.graphics.drawscope.DrawContext drawContext = drawScope.getDrawContext();
        long jMo3948getSizeNHjbRc = drawContext.mo3948getSizeNHjbRc();
        drawContext.getCanvas().save();
        androidx.compose.ui.graphics.drawscope.DrawTransform transform = drawContext.getTransform();
        transform.translate(androidx.compose.ui.geometry.Offset.m3233getXimpl(j), androidx.compose.ui.geometry.Offset.m3234getYimpl(j));
        clip(transform, textLayoutResultM5271measurexDpz5zY$default);
        textLayoutResultM5271measurexDpz5zY$default.getMultiParagraph().m5174paintLG529CI(drawScope.getDrawContext().getCanvas(), (32 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : 0L, (32 & 4) != 0 ? null : null, (32 & 8) != 0 ? null : null, (32 & 16) == 0 ? null : null, (32 & 32) != 0 ? androidx.compose.ui.graphics.drawscope.DrawScope.INSTANCE.m4024getDefaultBlendMode0nO6VwU() : i3);
        drawContext.getCanvas().restore();
        drawContext.mo3949setSizeuvyYCjk(jMo3948getSizeNHjbRc);
    }

    /* JADX INFO: renamed from: drawText-TPWCCtM, reason: not valid java name */
    public static final void m5278drawTextTPWCCtM(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, androidx.compose.ui.text.TextMeasurer textMeasurer, java.lang.String str, long j, androidx.compose.ui.text.TextStyle textStyle, int i, boolean z, int i2, long j2, int i3) {
        androidx.compose.ui.text.TextLayoutResult textLayoutResultM5271measurexDpz5zY$default = androidx.compose.ui.text.TextMeasurer.m5271measurexDpz5zY$default(textMeasurer, new androidx.compose.ui.text.AnnotatedString(str, null, null, 6, null), textStyle, i, z, i2, null, m5282textLayoutConstraintsv_w8tDc(drawScope, j2, j), drawScope.getLayoutDirection(), drawScope, null, false, 1568, null);
        androidx.compose.ui.graphics.drawscope.DrawContext drawContext = drawScope.getDrawContext();
        long jMo3948getSizeNHjbRc = drawContext.mo3948getSizeNHjbRc();
        drawContext.getCanvas().save();
        androidx.compose.ui.graphics.drawscope.DrawTransform transform = drawContext.getTransform();
        transform.translate(androidx.compose.ui.geometry.Offset.m3233getXimpl(j), androidx.compose.ui.geometry.Offset.m3234getYimpl(j));
        clip(transform, textLayoutResultM5271measurexDpz5zY$default);
        textLayoutResultM5271measurexDpz5zY$default.getMultiParagraph().m5174paintLG529CI(drawScope.getDrawContext().getCanvas(), (32 & 2) != 0 ? androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() : 0L, (32 & 4) != 0 ? null : null, (32 & 8) != 0 ? null : null, (32 & 16) == 0 ? null : null, (32 & 32) != 0 ? androidx.compose.ui.graphics.drawscope.DrawScope.INSTANCE.m4024getDefaultBlendMode0nO6VwU() : i3);
        drawContext.getCanvas().restore();
        drawContext.mo3949setSizeuvyYCjk(jMo3948getSizeNHjbRc);
    }

    /* JADX INFO: renamed from: drawText-d8-rzKo, reason: not valid java name */
    public static final void m5280drawTextd8rzKo(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, androidx.compose.ui.text.TextLayoutResult textLayoutResult, long j, long j2, float f, androidx.compose.ui.graphics.Shadow shadow, androidx.compose.ui.text.style.TextDecoration textDecoration, androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle, int i) {
        androidx.compose.ui.graphics.Shadow shadow2 = shadow == null ? textLayoutResult.getLayoutInput().getStyle().getShadow() : shadow;
        androidx.compose.ui.text.style.TextDecoration textDecoration2 = textDecoration == null ? textLayoutResult.getLayoutInput().getStyle().getTextDecoration() : textDecoration;
        androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle2 = drawStyle == null ? textLayoutResult.getLayoutInput().getStyle().getDrawStyle() : drawStyle;
        androidx.compose.ui.graphics.drawscope.DrawContext drawContext = drawScope.getDrawContext();
        long jMo3948getSizeNHjbRc = drawContext.mo3948getSizeNHjbRc();
        drawContext.getCanvas().save();
        androidx.compose.ui.graphics.drawscope.DrawTransform transform = drawContext.getTransform();
        transform.translate(androidx.compose.ui.geometry.Offset.m3233getXimpl(j2), androidx.compose.ui.geometry.Offset.m3234getYimpl(j2));
        clip(transform, textLayoutResult);
        androidx.compose.ui.graphics.Brush brush = textLayoutResult.getLayoutInput().getStyle().getBrush();
        if (brush != null && j == androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU()) {
            textLayoutResult.getMultiParagraph().m5176painthn5TExg(drawScope.getDrawContext().getCanvas(), brush, !java.lang.Float.isNaN(f) ? f : textLayoutResult.getLayoutInput().getStyle().getAlpha(), shadow2, textDecoration2, drawStyle2, i);
        } else {
            textLayoutResult.getMultiParagraph().m5174paintLG529CI(drawScope.getDrawContext().getCanvas(), androidx.compose.ui.text.style.TextDrawStyleKt.m5707modulateDxMtmZc(j != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU() ? j : textLayoutResult.getLayoutInput().getStyle().m5325getColor0d7_KjU(), f), shadow2, textDecoration2, drawStyle2, i);
        }
        drawContext.getCanvas().restore();
        drawContext.mo3949setSizeuvyYCjk(jMo3948getSizeNHjbRc);
    }

    /* JADX INFO: renamed from: drawText-LVfH_YU, reason: not valid java name */
    public static final void m5276drawTextLVfH_YU(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, androidx.compose.ui.text.TextLayoutResult textLayoutResult, androidx.compose.ui.graphics.Brush brush, long j, float f, androidx.compose.ui.graphics.Shadow shadow, androidx.compose.ui.text.style.TextDecoration textDecoration, androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle, int i) {
        androidx.compose.ui.graphics.Shadow shadow2 = shadow == null ? textLayoutResult.getLayoutInput().getStyle().getShadow() : shadow;
        androidx.compose.ui.text.style.TextDecoration textDecoration2 = textDecoration == null ? textLayoutResult.getLayoutInput().getStyle().getTextDecoration() : textDecoration;
        androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle2 = drawStyle == null ? textLayoutResult.getLayoutInput().getStyle().getDrawStyle() : drawStyle;
        androidx.compose.ui.graphics.drawscope.DrawContext drawContext = drawScope.getDrawContext();
        long jMo3948getSizeNHjbRc = drawContext.mo3948getSizeNHjbRc();
        drawContext.getCanvas().save();
        androidx.compose.ui.graphics.drawscope.DrawTransform transform = drawContext.getTransform();
        transform.translate(androidx.compose.ui.geometry.Offset.m3233getXimpl(j), androidx.compose.ui.geometry.Offset.m3234getYimpl(j));
        clip(transform, textLayoutResult);
        textLayoutResult.getMultiParagraph().m5176painthn5TExg(drawScope.getDrawContext().getCanvas(), brush, !java.lang.Float.isNaN(f) ? f : textLayoutResult.getLayoutInput().getStyle().getAlpha(), shadow2, textDecoration2, drawStyle2, i);
        drawContext.getCanvas().restore();
        drawContext.mo3949setSizeuvyYCjk(jMo3948getSizeNHjbRc);
    }

    private static final void clip(androidx.compose.ui.graphics.drawscope.DrawTransform drawTransform, androidx.compose.ui.text.TextLayoutResult textLayoutResult) {
        if (!textLayoutResult.getHasVisualOverflow() || androidx.compose.ui.text.style.TextOverflow.m5729equalsimpl0(textLayoutResult.getLayoutInput().getOverflow(), androidx.compose.ui.text.style.TextOverflow.INSTANCE.m5738getVisiblegIe3tQ8())) {
            return;
        }
        androidx.compose.ui.graphics.drawscope.DrawTransform.m4075clipRectN_I0leg$default(drawTransform, 0.0f, 0.0f, androidx.compose.ui.unit.IntSize.m5965getWidthimpl(textLayoutResult.getSize()), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(textLayoutResult.getSize()), 0, 16, null);
    }

    /* JADX INFO: renamed from: textLayoutConstraints-v_w8tDc, reason: not valid java name */
    private static final long m5282textLayoutConstraintsv_w8tDc(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, long j, long j2) {
        int iRoundToInt;
        int iRoundToInt2;
        int iRoundToInt3;
        int iRoundToInt4 = 0;
        if (j == androidx.compose.ui.geometry.Size.INSTANCE.m3310getUnspecifiedNHjbRc() || java.lang.Float.isNaN(androidx.compose.ui.geometry.Size.m3302getWidthimpl(j))) {
            iRoundToInt = kotlin.math.MathKt.roundToInt((float) java.lang.Math.ceil(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc()) - androidx.compose.ui.geometry.Offset.m3233getXimpl(j2)));
            iRoundToInt2 = 0;
        } else {
            iRoundToInt2 = kotlin.math.MathKt.roundToInt((float) java.lang.Math.ceil(androidx.compose.ui.geometry.Size.m3302getWidthimpl(j)));
            iRoundToInt = iRoundToInt2;
        }
        if (j == androidx.compose.ui.geometry.Size.INSTANCE.m3310getUnspecifiedNHjbRc() || java.lang.Float.isNaN(androidx.compose.ui.geometry.Size.m3299getHeightimpl(j))) {
            iRoundToInt3 = kotlin.math.MathKt.roundToInt((float) java.lang.Math.ceil(androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc()) - androidx.compose.ui.geometry.Offset.m3234getYimpl(j2)));
        } else {
            iRoundToInt4 = kotlin.math.MathKt.roundToInt((float) java.lang.Math.ceil(androidx.compose.ui.geometry.Size.m3299getHeightimpl(j)));
            iRoundToInt3 = iRoundToInt4;
        }
        return androidx.compose.ui.unit.ConstraintsKt.Constraints(iRoundToInt2, iRoundToInt, iRoundToInt4, iRoundToInt3);
    }
}
