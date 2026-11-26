package androidx.compose.foundation.lazy;

/* JADX INFO: compiled from: LazyItemScopeImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\tJ&\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/lazy/ParentSizeNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "fraction", "", "widthState", "Landroidx/compose/runtime/State;", "", "heightState", "(FLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;)V", "getFraction", "()F", "setFraction", "(F)V", "getHeightState", "()Landroidx/compose/runtime/State;", "setHeightState", "(Landroidx/compose/runtime/State;)V", "getWidthState", "setWidthState", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ParentSizeNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode {
    private float fraction;
    private androidx.compose.runtime.State<java.lang.Integer> heightState;
    private androidx.compose.runtime.State<java.lang.Integer> widthState;

    public final float getFraction() {
        return this.fraction;
    }

    public final androidx.compose.runtime.State<java.lang.Integer> getHeightState() {
        return this.heightState;
    }

    public final androidx.compose.runtime.State<java.lang.Integer> getWidthState() {
        return this.widthState;
    }

    public final void setFraction(float f) {
        this.fraction = f;
    }

    public final void setHeightState(androidx.compose.runtime.State<java.lang.Integer> state) {
        this.heightState = state;
    }

    public final void setWidthState(androidx.compose.runtime.State<java.lang.Integer> state) {
        this.widthState = state;
    }

    public /* synthetic */ ParentSizeNode(float f, androidx.compose.runtime.State state, androidx.compose.runtime.State state2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(f, (i & 2) != 0 ? null : state, (i & 4) != 0 ? null : state2);
    }

    public ParentSizeNode(float f, androidx.compose.runtime.State<java.lang.Integer> state, androidx.compose.runtime.State<java.lang.Integer> state2) {
        this.fraction = f;
        this.widthState = state;
        this.heightState = state2;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo151measure3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
        androidx.compose.runtime.State<java.lang.Integer> state = this.widthState;
        int iRoundToInt = (state == null || state.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : kotlin.math.MathKt.roundToInt(state.getValue().floatValue() * this.fraction);
        androidx.compose.runtime.State<java.lang.Integer> state2 = this.heightState;
        int iRoundToInt2 = (state2 == null || state2.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : kotlin.math.MathKt.roundToInt(state2.getValue().floatValue() * this.fraction);
        int iM5753getMinWidthimpl = iRoundToInt != Integer.MAX_VALUE ? iRoundToInt : androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j);
        int iM5752getMinHeightimpl = iRoundToInt2 != Integer.MAX_VALUE ? iRoundToInt2 : androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(j);
        if (iRoundToInt == Integer.MAX_VALUE) {
            iRoundToInt = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j);
        }
        if (iRoundToInt2 == Integer.MAX_VALUE) {
            iRoundToInt2 = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j);
        }
        final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(androidx.compose.ui.unit.ConstraintsKt.Constraints(iM5753getMinWidthimpl, iRoundToInt, iM5752getMinHeightimpl, iRoundToInt2));
        return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, placeableMo4744measureBRTryo0.getWidth(), placeableMo4744measureBRTryo0.getHeight(), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.ParentSizeNode$measure$1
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
                androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placementScope, placeableMo4744measureBRTryo0, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }
}
