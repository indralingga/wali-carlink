package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: AspectRatio.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0010\u001a\u00020\u0011*\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u001c\u0010\u001b\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J&\u0010\u001d\u001a\u00020\u001e*\u00020\u001f2\u0006\u0010\u0018\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001c\u0010$\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0016H\u0016J\u001c\u0010%\u001a\u00020\u0016*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0016H\u0016J \u0010&\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b(\u0010)J \u0010*\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010)J \u0010,\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010)J \u0010.\u001a\u00020\u0011*\u00020\u00122\b\b\u0002\u0010'\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u0010)R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "aspectRatio", "", "matchHeightConstraintsFirst", "", "(FZ)V", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "getMatchHeightConstraintsFirst", "()Z", "setMatchHeightConstraintsFirst", "(Z)V", "findSize", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/Constraints;", "findSize-ToXhtMw", "(J)J", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "tryMaxHeight", "enforceConstraints", "tryMaxHeight-JN-0ABg", "(JZ)J", "tryMaxWidth", "tryMaxWidth-JN-0ABg", "tryMinHeight", "tryMinHeight-JN-0ABg", "tryMinWidth", "tryMinWidth-JN-0ABg", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AspectRatioNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private float aspectRatio;
    private boolean matchHeightConstraintsFirst;

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.matchHeightConstraintsFirst;
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setMatchHeightConstraintsFirst(boolean z) {
        this.matchHeightConstraintsFirst = z;
    }

    public AspectRatioNode(float f, boolean z) {
        this.aspectRatio = f;
        this.matchHeightConstraintsFirst = z;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo151measure3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
        long jM552findSizeToXhtMw = m552findSizeToXhtMw(j);
        if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM552findSizeToXhtMw, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
            j = androidx.compose.ui.unit.Constraints.INSTANCE.m5759fixedJhjzzOo(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(jM552findSizeToXhtMw), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(jM552findSizeToXhtMw));
        }
        final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(j);
        return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, placeableMo4744measureBRTryo0.getWidth(), placeableMo4744measureBRTryo0.getHeight(), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.layout.AspectRatioNode$measure$1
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
        if (i != Integer.MAX_VALUE) {
            return kotlin.math.MathKt.roundToInt(i * this.aspectRatio);
        }
        return intrinsicMeasurable.minIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return kotlin.math.MathKt.roundToInt(i * this.aspectRatio);
        }
        return intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return kotlin.math.MathKt.roundToInt(i / this.aspectRatio);
        }
        return intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope intrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i != Integer.MAX_VALUE) {
            return kotlin.math.MathKt.roundToInt(i / this.aspectRatio);
        }
        return intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    /* JADX INFO: renamed from: findSize-ToXhtMw, reason: not valid java name */
    private final long m552findSizeToXhtMw(long j) {
        if (!this.matchHeightConstraintsFirst) {
            long jM556tryMaxWidthJN0ABg$default = m556tryMaxWidthJN0ABg$default(this, j, false, 1, null);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM556tryMaxWidthJN0ABg$default, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM556tryMaxWidthJN0ABg$default;
            }
            long jM554tryMaxHeightJN0ABg$default = m554tryMaxHeightJN0ABg$default(this, j, false, 1, null);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM554tryMaxHeightJN0ABg$default, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM554tryMaxHeightJN0ABg$default;
            }
            long jM560tryMinWidthJN0ABg$default = m560tryMinWidthJN0ABg$default(this, j, false, 1, null);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM560tryMinWidthJN0ABg$default, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM560tryMinWidthJN0ABg$default;
            }
            long jM558tryMinHeightJN0ABg$default = m558tryMinHeightJN0ABg$default(this, j, false, 1, null);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM558tryMinHeightJN0ABg$default, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM558tryMinHeightJN0ABg$default;
            }
            long jM555tryMaxWidthJN0ABg = m555tryMaxWidthJN0ABg(j, false);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM555tryMaxWidthJN0ABg, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM555tryMaxWidthJN0ABg;
            }
            long jM553tryMaxHeightJN0ABg = m553tryMaxHeightJN0ABg(j, false);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM553tryMaxHeightJN0ABg, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM553tryMaxHeightJN0ABg;
            }
            long jM559tryMinWidthJN0ABg = m559tryMinWidthJN0ABg(j, false);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM559tryMinWidthJN0ABg, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM559tryMinWidthJN0ABg;
            }
            long jM557tryMinHeightJN0ABg = m557tryMinHeightJN0ABg(j, false);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM557tryMinHeightJN0ABg, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM557tryMinHeightJN0ABg;
            }
        } else {
            long jM554tryMaxHeightJN0ABg$default2 = m554tryMaxHeightJN0ABg$default(this, j, false, 1, null);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM554tryMaxHeightJN0ABg$default2, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM554tryMaxHeightJN0ABg$default2;
            }
            long jM556tryMaxWidthJN0ABg$default2 = m556tryMaxWidthJN0ABg$default(this, j, false, 1, null);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM556tryMaxWidthJN0ABg$default2, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM556tryMaxWidthJN0ABg$default2;
            }
            long jM558tryMinHeightJN0ABg$default2 = m558tryMinHeightJN0ABg$default(this, j, false, 1, null);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM558tryMinHeightJN0ABg$default2, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM558tryMinHeightJN0ABg$default2;
            }
            long jM560tryMinWidthJN0ABg$default2 = m560tryMinWidthJN0ABg$default(this, j, false, 1, null);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM560tryMinWidthJN0ABg$default2, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM560tryMinWidthJN0ABg$default2;
            }
            long jM553tryMaxHeightJN0ABg2 = m553tryMaxHeightJN0ABg(j, false);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM553tryMaxHeightJN0ABg2, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM553tryMaxHeightJN0ABg2;
            }
            long jM555tryMaxWidthJN0ABg2 = m555tryMaxWidthJN0ABg(j, false);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM555tryMaxWidthJN0ABg2, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM555tryMaxWidthJN0ABg2;
            }
            long jM557tryMinHeightJN0ABg2 = m557tryMinHeightJN0ABg(j, false);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM557tryMinHeightJN0ABg2, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM557tryMinHeightJN0ABg2;
            }
            long jM559tryMinWidthJN0ABg2 = m559tryMinWidthJN0ABg(j, false);
            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(jM559tryMinWidthJN0ABg2, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                return jM559tryMinWidthJN0ABg2;
            }
        }
        return androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m556tryMaxWidthJN0ABg$default(androidx.compose.foundation.layout.AspectRatioNode aspectRatioNode, long j, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m555tryMaxWidthJN0ABg(j, z);
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m555tryMaxWidthJN0ABg(long j, boolean z) {
        int iRoundToInt;
        int iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j);
        if (iM5751getMaxWidthimpl != Integer.MAX_VALUE && (iRoundToInt = kotlin.math.MathKt.roundToInt(iM5751getMaxWidthimpl / this.aspectRatio)) > 0) {
            long jIntSize = androidx.compose.ui.unit.IntSizeKt.IntSize(iM5751getMaxWidthimpl, iRoundToInt);
            if (!z || androidx.compose.ui.unit.ConstraintsKt.m5766isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m554tryMaxHeightJN0ABg$default(androidx.compose.foundation.layout.AspectRatioNode aspectRatioNode, long j, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m553tryMaxHeightJN0ABg(j, z);
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m553tryMaxHeightJN0ABg(long j, boolean z) {
        int iRoundToInt;
        int iM5750getMaxHeightimpl = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j);
        if (iM5750getMaxHeightimpl != Integer.MAX_VALUE && (iRoundToInt = kotlin.math.MathKt.roundToInt(iM5750getMaxHeightimpl * this.aspectRatio)) > 0) {
            long jIntSize = androidx.compose.ui.unit.IntSizeKt.IntSize(iRoundToInt, iM5750getMaxHeightimpl);
            if (!z || androidx.compose.ui.unit.ConstraintsKt.m5766isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m560tryMinWidthJN0ABg$default(androidx.compose.foundation.layout.AspectRatioNode aspectRatioNode, long j, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m559tryMinWidthJN0ABg(j, z);
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m559tryMinWidthJN0ABg(long j, boolean z) {
        int iM5753getMinWidthimpl = androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j);
        int iRoundToInt = kotlin.math.MathKt.roundToInt(iM5753getMinWidthimpl / this.aspectRatio);
        if (iRoundToInt > 0) {
            long jIntSize = androidx.compose.ui.unit.IntSizeKt.IntSize(iM5753getMinWidthimpl, iRoundToInt);
            if (!z || androidx.compose.ui.unit.ConstraintsKt.m5766isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m558tryMinHeightJN0ABg$default(androidx.compose.foundation.layout.AspectRatioNode aspectRatioNode, long j, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioNode.m557tryMinHeightJN0ABg(j, z);
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m557tryMinHeightJN0ABg(long j, boolean z) {
        int iM5752getMinHeightimpl = androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(j);
        int iRoundToInt = kotlin.math.MathKt.roundToInt(iM5752getMinHeightimpl * this.aspectRatio);
        if (iRoundToInt > 0) {
            long jIntSize = androidx.compose.ui.unit.IntSizeKt.IntSize(iRoundToInt, iM5752getMinHeightimpl);
            if (!z || androidx.compose.ui.unit.ConstraintsKt.m5766isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
    }
}
