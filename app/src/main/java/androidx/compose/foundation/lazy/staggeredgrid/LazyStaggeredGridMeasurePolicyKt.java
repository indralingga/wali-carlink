package androidx.compose.foundation.lazy.staggeredgrid;

/* JADX INFO: compiled from: LazyStaggeredGridMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aw\u0010\u0000\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0002\b\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a)\u0010\u001a\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010\u001d\u001a)\u0010\u001e\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010\u001d\u001a!\u0010\u001f\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, d2 = {"rememberStaggeredGridMeasurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "Lkotlin/ExtensionFunctionType;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisSpacing", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "rememberStaggeredGridMeasurePolicy-1tP8Re8", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;FFLkotlinx/coroutines/CoroutineScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "afterPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/ui/unit/LayoutDirection;)F", "beforePadding", "startPadding", "(Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/unit/LayoutDirection;)F", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasurePolicyKt {

    /* JADX INFO: compiled from: LazyStaggeredGridMeasurePolicy.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.compose.foundation.gestures.Orientation.values().length];
            try {
                iArr[androidx.compose.foundation.gestures.Orientation.Vertical.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.gestures.Orientation.Horizontal.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: rememberStaggeredGridMeasurePolicy-1tP8Re8, reason: not valid java name */
    public static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> m828rememberStaggeredGridMeasurePolicy1tP8Re8(final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState lazyStaggeredGridState, final kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider> function0, final androidx.compose.foundation.layout.PaddingValues paddingValues, final boolean z, final androidx.compose.foundation.gestures.Orientation orientation, final float f, float f2, final kotlinx.coroutines.CoroutineScope coroutineScope, final androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider lazyGridStaggeredGridSlotsProvider, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-72951591);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberStaggeredGridMeasurePolicy)P(8,3!1,6,5,4:c#ui.unit.Dp,2:c#ui.unit.Dp)48@2083L2788:LazyStaggeredGridMeasurePolicy.kt#fzvcnm");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-72951591, i, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberStaggeredGridMeasurePolicy (LazyStaggeredGridMeasurePolicy.kt:48)");
        }
        java.lang.Object[] objArr = {lazyStaggeredGridState, function0, paddingValues, java.lang.Boolean.valueOf(z), orientation, androidx.compose.ui.unit.Dp.m5793boximpl(f), androidx.compose.ui.unit.Dp.m5793boximpl(f2), lazyGridStaggeredGridSlotsProvider};
        composer.startReplaceableGroup(-568225417);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = false;
        for (int i2 = 0; i2 < 8; i2++) {
            zChanged |= composer.changed(objArr[i2]);
        }
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt$rememberStaggeredGridMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult invoke(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints constraints) {
                    return m829invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult m829invoke0kLqBqw(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, long j) {
                    long jIntOffset;
                    androidx.compose.foundation.CheckScrollableContainerConstraintsKt.m302checkScrollableContainerConstraintsK40F9xA(j, orientation);
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots lazyStaggeredGridSlotsMo811invoke0kLqBqw = lazyGridStaggeredGridSlotsProvider.mo811invoke0kLqBqw(lazyLayoutMeasureScope, j);
                    boolean z2 = orientation == androidx.compose.foundation.gestures.Orientation.Vertical;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider lazyStaggeredGridItemProviderInvoke = function0.invoke();
                    lazyStaggeredGridState.setSlots$foundation_release(lazyStaggeredGridSlotsMo811invoke0kLqBqw);
                    lazyStaggeredGridState.setVertical$foundation_release(z2);
                    lazyStaggeredGridState.setSpanProvider$foundation_release(lazyStaggeredGridItemProviderInvoke.getSpanProvider());
                    int i3 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.beforePadding(paddingValues, orientation, z, lazyLayoutMeasureScope.getLayoutDirection()));
                    int i4 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.afterPadding(paddingValues, orientation, z, lazyLayoutMeasureScope.getLayoutDirection()));
                    int i5 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.startPadding(paddingValues, orientation, lazyLayoutMeasureScope.getLayoutDirection()));
                    int iM5750getMaxHeightimpl = ((z2 ? androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j) : androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j)) - i3) - i4;
                    if (z2) {
                        jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(i5, i3);
                    } else {
                        jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(i3, i5);
                    }
                    long j2 = jIntOffset;
                    androidx.compose.foundation.layout.PaddingValues paddingValues2 = paddingValues;
                    int i6 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(paddingValues2, lazyLayoutMeasureScope.getLayoutDirection()) + androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(paddingValues2, lazyLayoutMeasureScope.getLayoutDirection())));
                    androidx.compose.foundation.layout.PaddingValues paddingValues3 = paddingValues;
                    boolean z3 = z2;
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult lazyStaggeredGridMeasureResultM827measureStaggeredGridsdzDtKU = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt.m827measureStaggeredGridsdzDtKU(lazyLayoutMeasureScope, lazyStaggeredGridState, androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(lazyStaggeredGridItemProviderInvoke, lazyStaggeredGridState.getPinnedItems(), lazyStaggeredGridState.getBeyondBoundsInfo()), lazyStaggeredGridItemProviderInvoke, lazyStaggeredGridSlotsMo811invoke0kLqBqw, androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j, androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, i6), 0, androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(paddingValues3.getTop() + paddingValues3.getBottom()))), 0, 10, null), z3, z, j2, iM5750getMaxHeightimpl, lazyLayoutMeasureScope.mo371roundToPx0680j_4(f), i3, i4, coroutineScope);
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.applyMeasureResult$foundation_release$default(lazyStaggeredGridState, lazyStaggeredGridMeasureResultM827measureStaggeredGridsdzDtKU, false, 2, null);
                    return lazyStaggeredGridMeasureResultM827measureStaggeredGridsdzDtKU;
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult> function2 = (kotlin.jvm.functions.Function2) objRememberedValue;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float startPadding(androidx.compose.foundation.layout.PaddingValues paddingValues, androidx.compose.foundation.gestures.Orientation orientation, androidx.compose.ui.unit.LayoutDirection layoutDirection) {
        int i = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()];
        if (i == 1) {
            return androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(paddingValues, layoutDirection);
        }
        if (i == 2) {
            return paddingValues.getTop();
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float beforePadding(androidx.compose.foundation.layout.PaddingValues paddingValues, androidx.compose.foundation.gestures.Orientation orientation, boolean z, androidx.compose.ui.unit.LayoutDirection layoutDirection) {
        int i = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()];
        if (i == 1) {
            return z ? paddingValues.getBottom() : paddingValues.getTop();
        }
        if (i != 2) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        if (z) {
            return androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(paddingValues, layoutDirection);
        }
        return androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(paddingValues, layoutDirection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float afterPadding(androidx.compose.foundation.layout.PaddingValues paddingValues, androidx.compose.foundation.gestures.Orientation orientation, boolean z, androidx.compose.ui.unit.LayoutDirection layoutDirection) {
        int i = androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasurePolicyKt.WhenMappings.$EnumSwitchMapping$0[orientation.ordinal()];
        if (i == 1) {
            return z ? paddingValues.getTop() : paddingValues.getBottom();
        }
        if (i != 2) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        if (z) {
            return androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(paddingValues, layoutDirection);
        }
        return androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(paddingValues, layoutDirection);
    }
}
