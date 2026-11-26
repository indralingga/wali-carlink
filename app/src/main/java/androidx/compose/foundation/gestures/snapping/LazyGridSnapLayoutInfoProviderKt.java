package androidx.compose.foundation.gestures.snapping;

/* JADX INFO: compiled from: LazyGridSnapLayoutInfoProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a\u0014\u0010\u000f\u001a\u00020\u0001*\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0010"}, d2 = {"singleAxisViewportSize", "", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "getSingleAxisViewportSize", "(Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;)I", "SnapLayoutInfoProvider", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "lazyGridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "positionInLayout", "Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "offsetOnMainAxis", "Landroidx/compose/foundation/lazy/grid/LazyGridItemInfo;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "sizeOnMainAxis", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyGridSnapLayoutInfoProviderKt {
    public static /* synthetic */ androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider SnapLayoutInfoProvider$default(androidx.compose.foundation.lazy.grid.LazyGridState lazyGridState, androidx.compose.foundation.gestures.snapping.SnapPositionInLayout snapPositionInLayout, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            snapPositionInLayout = androidx.compose.foundation.gestures.snapping.SnapPositionInLayout.INSTANCE.getCenterToCenter();
        }
        return SnapLayoutInfoProvider(lazyGridState, snapPositionInLayout);
    }

    public static final androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider SnapLayoutInfoProvider(final androidx.compose.foundation.lazy.grid.LazyGridState lazyGridState, final androidx.compose.foundation.gestures.snapping.SnapPositionInLayout snapPositionInLayout) {
        return new androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider() { // from class: androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.SnapLayoutInfoProvider.1
            private final androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo getLayoutInfo() {
                return lazyGridState.getLayoutInfo();
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            public float calculateApproachOffset(float initialVelocity) {
                float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((((float) java.lang.Math.floor(java.lang.Math.abs(java.lang.Math.abs(androidx.compose.animation.core.DecayAnimationSpecKt.calculateTargetValue(androidx.compose.animation.SplineBasedDecayKt.splineBasedDecay(lazyGridState.getDensity()), 0.0f, initialVelocity))) / averageItemSize())) * averageItemSize()) - averageItemSize(), 0.0f);
                return fCoerceAtLeast == 0.0f ? fCoerceAtLeast : fCoerceAtLeast * java.lang.Math.signum(initialVelocity);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x003c  */
            private final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridItemInfo> singleAxisItems() {
                java.util.List<androidx.compose.foundation.lazy.grid.LazyGridItemInfo> visibleItemsInfo = lazyGridState.getLayoutInfo().getVisibleItemsInfo();
                androidx.compose.foundation.lazy.grid.LazyGridState lazyGridState2 = lazyGridState;
                java.util.ArrayList arrayList = new java.util.ArrayList(visibleItemsInfo.size());
                int size = visibleItemsInfo.size();
                for (int i = 0; i < size; i++) {
                    androidx.compose.foundation.lazy.grid.LazyGridItemInfo lazyGridItemInfo = visibleItemsInfo.get(i);
                    androidx.compose.foundation.lazy.grid.LazyGridItemInfo lazyGridItemInfo2 = lazyGridItemInfo;
                    if (lazyGridState2.getLayoutInfo().getOrientation() == androidx.compose.foundation.gestures.Orientation.Horizontal) {
                        if (lazyGridItemInfo2.getRow() == 0) {
                            arrayList.add(lazyGridItemInfo);
                        }
                    } else if (lazyGridItemInfo2.getColumn() == 0) {
                        arrayList.add(lazyGridItemInfo);
                    }
                }
                return arrayList;
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            public float calculateSnappingOffset(float currentVelocity) {
                java.util.List<androidx.compose.foundation.lazy.grid.LazyGridItemInfo> visibleItemsInfo = getLayoutInfo().getVisibleItemsInfo();
                androidx.compose.foundation.gestures.snapping.SnapPositionInLayout snapPositionInLayout2 = snapPositionInLayout;
                int size = visibleItemsInfo.size();
                float f = Float.NEGATIVE_INFINITY;
                float f2 = Float.POSITIVE_INFINITY;
                for (int i = 0; i < size; i++) {
                    androidx.compose.foundation.lazy.grid.LazyGridItemInfo lazyGridItemInfo = visibleItemsInfo.get(i);
                    float fCalculateDistanceToDesiredSnapPosition = androidx.compose.foundation.gestures.snapping.SnapPositionInLayoutKt.calculateDistanceToDesiredSnapPosition(androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.getSingleAxisViewportSize(getLayoutInfo()), getLayoutInfo().getBeforeContentPadding(), getLayoutInfo().getAfterContentPadding(), androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.sizeOnMainAxis(lazyGridItemInfo, getLayoutInfo().getOrientation()), androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt.offsetOnMainAxis(lazyGridItemInfo, getLayoutInfo().getOrientation()), lazyGridItemInfo.getIndex(), snapPositionInLayout2);
                    if (fCalculateDistanceToDesiredSnapPosition <= 0.0f && fCalculateDistanceToDesiredSnapPosition > f) {
                        f = fCalculateDistanceToDesiredSnapPosition;
                    }
                    if (fCalculateDistanceToDesiredSnapPosition >= 0.0f && fCalculateDistanceToDesiredSnapPosition < f2) {
                        f2 = fCalculateDistanceToDesiredSnapPosition;
                    }
                }
                return androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.m501calculateFinalOffsetFhqu1e0(androidx.compose.foundation.gestures.snapping.LazyListSnapLayoutInfoProviderKt.calculateFinalSnappingItem(lazyGridState.getDensity(), currentVelocity), f, f2);
            }

            public final float averageItemSize() {
                int iM5965getWidthimpl;
                java.util.List<androidx.compose.foundation.lazy.grid.LazyGridItemInfo> listSingleAxisItems = singleAxisItems();
                if (!(!listSingleAxisItems.isEmpty())) {
                    return 0.0f;
                }
                int i = 0;
                if (getLayoutInfo().getOrientation() == androidx.compose.foundation.gestures.Orientation.Vertical) {
                    int size = listSingleAxisItems.size();
                    iM5965getWidthimpl = 0;
                    while (i < size) {
                        iM5965getWidthimpl += androidx.compose.ui.unit.IntSize.m5964getHeightimpl(listSingleAxisItems.get(i).getSize());
                        i++;
                    }
                } else {
                    int size2 = listSingleAxisItems.size();
                    iM5965getWidthimpl = 0;
                    while (i < size2) {
                        iM5965getWidthimpl += androidx.compose.ui.unit.IntSize.m5965getWidthimpl(listSingleAxisItems.get(i).getSize());
                        i++;
                    }
                }
                return iM5965getWidthimpl / listSingleAxisItems.size();
            }
        };
    }

    public static final int getSingleAxisViewportSize(androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo lazyGridLayoutInfo) {
        if (lazyGridLayoutInfo.getOrientation() == androidx.compose.foundation.gestures.Orientation.Vertical) {
            return androidx.compose.ui.unit.IntSize.m5964getHeightimpl(lazyGridLayoutInfo.mo763getViewportSizeYbymL2g());
        }
        return androidx.compose.ui.unit.IntSize.m5965getWidthimpl(lazyGridLayoutInfo.mo763getViewportSizeYbymL2g());
    }

    public static final int sizeOnMainAxis(androidx.compose.foundation.lazy.grid.LazyGridItemInfo lazyGridItemInfo, androidx.compose.foundation.gestures.Orientation orientation) {
        if (orientation == androidx.compose.foundation.gestures.Orientation.Vertical) {
            return androidx.compose.ui.unit.IntSize.m5964getHeightimpl(lazyGridItemInfo.getSize());
        }
        return androidx.compose.ui.unit.IntSize.m5965getWidthimpl(lazyGridItemInfo.getSize());
    }

    public static final int offsetOnMainAxis(androidx.compose.foundation.lazy.grid.LazyGridItemInfo lazyGridItemInfo, androidx.compose.foundation.gestures.Orientation orientation) {
        if (orientation == androidx.compose.foundation.gestures.Orientation.Vertical) {
            return androidx.compose.ui.unit.IntOffset.m5924getYimpl(lazyGridItemInfo.getOffset());
        }
        return androidx.compose.ui.unit.IntOffset.m5923getXimpl(lazyGridItemInfo.getOffset());
    }
}
