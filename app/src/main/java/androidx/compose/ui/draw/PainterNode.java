package androidx.compose.ui.draw;

/* JADX INFO: compiled from: PainterModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B?\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u001a\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u001a\u00102\u001a\u0002032\u0006\u00104\u001a\u000203H\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00101J\b\u00106\u001a\u000207H\u0016J\f\u00108\u001a\u000209*\u00020:H\u0016J\u0016\u0010;\u001a\u00020\u0007*\u00020.H\u0002ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u0016\u0010>\u001a\u00020\u0007*\u00020.H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010=J\u001c\u0010@\u001a\u00020A*\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020AH\u0016J\u001c\u0010F\u001a\u00020A*\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010G\u001a\u00020AH\u0016J&\u0010H\u001a\u00020I*\u00020J2\u0006\u0010C\u001a\u00020K2\u0006\u00104\u001a\u000203H\u0016ø\u0001\u0000¢\u0006\u0004\bL\u0010MJ\u001c\u0010N\u001a\u00020A*\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020AH\u0016J\u001c\u0010O\u001a\u00020A*\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010G\u001a\u00020AH\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010'\"\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010'\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006P"}, d2 = {"Landroidx/compose/ui/draw/PainterNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "sizeToIntrinsics", "", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/painter/Painter;ZLandroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "setAlignment", "(Landroidx/compose/ui/Alignment;)V", "getAlpha", "()F", "setAlpha", "(F)V", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "getContentScale", "()Landroidx/compose/ui/layout/ContentScale;", "setContentScale", "(Landroidx/compose/ui/layout/ContentScale;)V", "getPainter", "()Landroidx/compose/ui/graphics/painter/Painter;", "setPainter", "(Landroidx/compose/ui/graphics/painter/Painter;)V", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "getSizeToIntrinsics", "setSizeToIntrinsics", "(Z)V", "useIntrinsicSize", "getUseIntrinsicSize", "calculateScaledSize", "Landroidx/compose/ui/geometry/Size;", "dstSize", "calculateScaledSize-E7KxVPU", "(J)J", "modifyConstraints", "Landroidx/compose/ui/unit/Constraints;", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "modifyConstraints-ZezNO4M", "toString", "", "draw", "", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "hasSpecifiedAndFiniteHeight", "hasSpecifiedAndFiniteHeight-uvyYCjk", "(J)Z", "hasSpecifiedAndFiniteWidth", "hasSpecifiedAndFiniteWidth-uvyYCjk", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PainterNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode, androidx.compose.ui.node.DrawModifierNode {
    private androidx.compose.ui.Alignment alignment;
    private float alpha;
    private androidx.compose.ui.graphics.ColorFilter colorFilter;
    private androidx.compose.ui.layout.ContentScale contentScale;
    private androidx.compose.ui.graphics.painter.Painter painter;
    private boolean sizeToIntrinsics;

    public final androidx.compose.ui.Alignment getAlignment() {
        return this.alignment;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final androidx.compose.ui.graphics.ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    public final androidx.compose.ui.layout.ContentScale getContentScale() {
        return this.contentScale;
    }

    public final androidx.compose.ui.graphics.painter.Painter getPainter() {
        return this.painter;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    public final void setAlignment(androidx.compose.ui.Alignment alignment) {
        this.alignment = alignment;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setColorFilter(androidx.compose.ui.graphics.ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
    }

    public final void setContentScale(androidx.compose.ui.layout.ContentScale contentScale) {
        this.contentScale = contentScale;
    }

    public final void setPainter(androidx.compose.ui.graphics.painter.Painter painter) {
        this.painter = painter;
    }

    public final void setSizeToIntrinsics(boolean z) {
        this.sizeToIntrinsics = z;
    }

    public /* synthetic */ PainterNode(androidx.compose.ui.graphics.painter.Painter painter, boolean z, androidx.compose.ui.Alignment alignment, androidx.compose.ui.layout.ContentScale contentScale, float f, androidx.compose.ui.graphics.ColorFilter colorFilter, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(painter, z, (i & 4) != 0 ? androidx.compose.ui.Alignment.INSTANCE.getCenter() : alignment, (i & 8) != 0 ? androidx.compose.ui.layout.ContentScale.INSTANCE.getInside() : contentScale, (i & 16) != 0 ? 1.0f : f, (i & 32) != 0 ? null : colorFilter);
    }

    public PainterNode(androidx.compose.ui.graphics.painter.Painter painter, boolean z, androidx.compose.ui.Alignment alignment, androidx.compose.ui.layout.ContentScale contentScale, float f, androidx.compose.ui.graphics.ColorFilter colorFilter) {
        this.painter = painter;
        this.sizeToIntrinsics = z;
        this.alignment = alignment;
        this.contentScale = contentScale;
        this.alpha = f;
        this.colorFilter = colorFilter;
    }

    private final boolean getUseIntrinsicSize() {
        return this.sizeToIntrinsics && this.painter.getIntrinsicSize() != androidx.compose.ui.geometry.Size.INSTANCE.m3310getUnspecifiedNHjbRc();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo151measure3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
        final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(m3144modifyConstraintsZezNO4M(j));
        return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, placeableMo4744measureBRTryo0.getWidth(), placeableMo4744measureBRTryo0.getHeight(), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.ui.draw.PainterNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeableMo4744measureBRTryo0, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (getUseIntrinsicSize()) {
            long jM3144modifyConstraintsZezNO4M = m3144modifyConstraintsZezNO4M(androidx.compose.ui.unit.ConstraintsKt.Constraints$default(0, 0, 0, i, 7, null));
            return java.lang.Math.max(androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(jM3144modifyConstraintsZezNO4M), intrinsicMeasurable.minIntrinsicWidth(i));
        }
        return intrinsicMeasurable.minIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (getUseIntrinsicSize()) {
            long jM3144modifyConstraintsZezNO4M = m3144modifyConstraintsZezNO4M(androidx.compose.ui.unit.ConstraintsKt.Constraints$default(0, 0, 0, i, 7, null));
            return java.lang.Math.max(androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(jM3144modifyConstraintsZezNO4M), intrinsicMeasurable.maxIntrinsicWidth(i));
        }
        return intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (getUseIntrinsicSize()) {
            long jM3144modifyConstraintsZezNO4M = m3144modifyConstraintsZezNO4M(androidx.compose.ui.unit.ConstraintsKt.Constraints$default(0, i, 0, 0, 13, null));
            return java.lang.Math.max(androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(jM3144modifyConstraintsZezNO4M), intrinsicMeasurable.minIntrinsicHeight(i));
        }
        return intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (getUseIntrinsicSize()) {
            long jM3144modifyConstraintsZezNO4M = m3144modifyConstraintsZezNO4M(androidx.compose.ui.unit.ConstraintsKt.Constraints$default(0, i, 0, 0, 13, null));
            return java.lang.Math.max(androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(jM3144modifyConstraintsZezNO4M), intrinsicMeasurable.maxIntrinsicHeight(i));
        }
        return intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    /* JADX INFO: renamed from: calculateScaledSize-E7KxVPU, reason: not valid java name */
    private final long m3141calculateScaledSizeE7KxVPU(long dstSize) {
        float fM3302getWidthimpl;
        float fM3299getHeightimpl;
        if (!getUseIntrinsicSize()) {
            return dstSize;
        }
        if (!m3143hasSpecifiedAndFiniteWidthuvyYCjk(this.painter.getIntrinsicSize())) {
            fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(dstSize);
        } else {
            fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(this.painter.getIntrinsicSize());
        }
        if (!m3142hasSpecifiedAndFiniteHeightuvyYCjk(this.painter.getIntrinsicSize())) {
            fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(dstSize);
        } else {
            fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(this.painter.getIntrinsicSize());
        }
        long jSize = androidx.compose.ui.geometry.SizeKt.Size(fM3302getWidthimpl, fM3299getHeightimpl);
        if (androidx.compose.ui.geometry.Size.m3302getWidthimpl(dstSize) != 0.0f && androidx.compose.ui.geometry.Size.m3299getHeightimpl(dstSize) != 0.0f) {
            return androidx.compose.ui.layout.ScaleFactorKt.m4829timesUQTWf7w(jSize, this.contentScale.mo4735computeScaleFactorH7hwNQA(jSize, dstSize));
        }
        return androidx.compose.ui.geometry.Size.INSTANCE.m3311getZeroNHjbRc();
    }

    /* JADX INFO: renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    private final long m3144modifyConstraintsZezNO4M(long constraints) {
        int iM5753getMinWidthimpl;
        int iM5752getMinHeightimpl;
        boolean z = androidx.compose.ui.unit.Constraints.m5747getHasBoundedWidthimpl(constraints) && androidx.compose.ui.unit.Constraints.m5746getHasBoundedHeightimpl(constraints);
        boolean z2 = androidx.compose.ui.unit.Constraints.m5749getHasFixedWidthimpl(constraints) && androidx.compose.ui.unit.Constraints.m5748getHasFixedHeightimpl(constraints);
        if ((!getUseIntrinsicSize() && z) || z2) {
            return androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(constraints, androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(constraints), 0, androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(constraints), 0, 10, null);
        }
        long jMo4093getIntrinsicSizeNHjbRc = this.painter.getIntrinsicSize();
        if (m3143hasSpecifiedAndFiniteWidthuvyYCjk(jMo4093getIntrinsicSizeNHjbRc)) {
            iM5753getMinWidthimpl = kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3302getWidthimpl(jMo4093getIntrinsicSizeNHjbRc));
        } else {
            iM5753getMinWidthimpl = androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(constraints);
        }
        if (m3142hasSpecifiedAndFiniteHeightuvyYCjk(jMo4093getIntrinsicSizeNHjbRc)) {
            iM5752getMinHeightimpl = kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3299getHeightimpl(jMo4093getIntrinsicSizeNHjbRc));
        } else {
            iM5752getMinHeightimpl = androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(constraints);
        }
        long jM3141calculateScaledSizeE7KxVPU = m3141calculateScaledSizeE7KxVPU(androidx.compose.ui.geometry.SizeKt.Size(androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(constraints, iM5753getMinWidthimpl), androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(constraints, iM5752getMinHeightimpl)));
        return androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(constraints, androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(constraints, kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3302getWidthimpl(jM3141calculateScaledSizeE7KxVPU))), 0, androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(constraints, kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3299getHeightimpl(jM3141calculateScaledSizeE7KxVPU))), 0, 10, null);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
        float fM3302getWidthimpl;
        float fM3299getHeightimpl;
        long jM3311getZeroNHjbRc;
        long jMo4093getIntrinsicSizeNHjbRc = this.painter.getIntrinsicSize();
        if (m3143hasSpecifiedAndFiniteWidthuvyYCjk(jMo4093getIntrinsicSizeNHjbRc)) {
            fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(jMo4093getIntrinsicSizeNHjbRc);
        } else {
            fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(contentDrawScope.mo4023getSizeNHjbRc());
        }
        if (m3142hasSpecifiedAndFiniteHeightuvyYCjk(jMo4093getIntrinsicSizeNHjbRc)) {
            fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(jMo4093getIntrinsicSizeNHjbRc);
        } else {
            fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(contentDrawScope.mo4023getSizeNHjbRc());
        }
        long jSize = androidx.compose.ui.geometry.SizeKt.Size(fM3302getWidthimpl, fM3299getHeightimpl);
        if (androidx.compose.ui.geometry.Size.m3302getWidthimpl(contentDrawScope.mo4023getSizeNHjbRc()) != 0.0f && androidx.compose.ui.geometry.Size.m3299getHeightimpl(contentDrawScope.mo4023getSizeNHjbRc()) != 0.0f) {
            jM3311getZeroNHjbRc = androidx.compose.ui.layout.ScaleFactorKt.m4829timesUQTWf7w(jSize, this.contentScale.mo4735computeScaleFactorH7hwNQA(jSize, contentDrawScope.mo4023getSizeNHjbRc()));
        } else {
            jM3311getZeroNHjbRc = androidx.compose.ui.geometry.Size.INSTANCE.m3311getZeroNHjbRc();
        }
        long j = jM3311getZeroNHjbRc;
        long jMo3110alignKFBX0sM = this.alignment.mo3110alignKFBX0sM(androidx.compose.ui.unit.IntSizeKt.IntSize(kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3302getWidthimpl(j)), kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3299getHeightimpl(j))), androidx.compose.ui.unit.IntSizeKt.IntSize(kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3302getWidthimpl(contentDrawScope.mo4023getSizeNHjbRc())), kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3299getHeightimpl(contentDrawScope.mo4023getSizeNHjbRc()))), contentDrawScope.getLayoutDirection());
        float fM5923getXimpl = androidx.compose.ui.unit.IntOffset.m5923getXimpl(jMo3110alignKFBX0sM);
        float fM5924getYimpl = androidx.compose.ui.unit.IntOffset.m5924getYimpl(jMo3110alignKFBX0sM);
        androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope2 = contentDrawScope;
        contentDrawScope2.getDrawContext().getTransform().translate(fM5923getXimpl, fM5924getYimpl);
        this.painter.m4099drawx_KDEd0(contentDrawScope2, j, this.alpha, this.colorFilter);
        contentDrawScope2.getDrawContext().getTransform().translate(-fM5923getXimpl, -fM5924getYimpl);
        contentDrawScope.drawContent();
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteWidth-uvyYCjk, reason: not valid java name */
    private final boolean m3143hasSpecifiedAndFiniteWidthuvyYCjk(long j) {
        if (!androidx.compose.ui.geometry.Size.m3298equalsimpl0(j, androidx.compose.ui.geometry.Size.INSTANCE.m3310getUnspecifiedNHjbRc())) {
            float fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(j);
            if (!java.lang.Float.isInfinite(fM3302getWidthimpl) && !java.lang.Float.isNaN(fM3302getWidthimpl)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteHeight-uvyYCjk, reason: not valid java name */
    private final boolean m3142hasSpecifiedAndFiniteHeightuvyYCjk(long j) {
        if (!androidx.compose.ui.geometry.Size.m3298equalsimpl0(j, androidx.compose.ui.geometry.Size.INSTANCE.m3310getUnspecifiedNHjbRc())) {
            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(j);
            if (!java.lang.Float.isInfinite(fM3299getHeightimpl) && !java.lang.Float.isNaN(fM3299getHeightimpl)) {
                return true;
            }
        }
        return false;
    }

    public java.lang.String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
