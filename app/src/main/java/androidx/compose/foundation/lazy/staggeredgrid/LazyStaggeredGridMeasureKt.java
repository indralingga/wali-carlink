package androidx.compose.foundation.lazy.staggeredgrid;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082\b\u001a5\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\n0\u000e¢\u0006\u0002\b\u000fH\u0083\b¢\u0006\u0002\u0010\u0010\u001aR\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0001H\u0083\b\u001a;\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\"\u001a\u001d\u0010#\u001a\u00020\b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001dH\u0002¢\u0006\u0002\u0010$\u001a\u001c\u0010%\u001a\u00020\u0005*\u00020\u00142\u0006\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0003H\u0002\u001a7\u0010(\u001a\u00020\u0005\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00122\b\b\u0002\u0010)\u001a\u00020\u00012\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\b\u001a\u001c\u0010+\u001a\u00020\u0003*\u00020\u00142\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003H\u0002\u001a+\u0010.\u001a\u00020\u0005*\u00020/2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\bø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\f\u00102\u001a\u00020\u0003*\u00020 H\u0002\u001a2\u00103\u001a\u00020\u0003\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u001d2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b¢\u0006\u0002\u00104\u001a\u0016\u00105\u001a\u00020\u0003*\u00020 2\b\b\u0002\u00106\u001a\u00020\u0003H\u0000\u001a\u001e\u00107\u001a\u00020\u0003*\u00020 2\u0006\u00108\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a,\u0010;\u001a\u00020<*\u00020\u00142\u0006\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020 2\u0006\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020\u0001H\u0003\u001a\u0084\u0001\u0010A\u001a\u00020<*\u00020\f2\u0006\u0010B\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\u00012\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020TH\u0001ø\u0001\u0000¢\u0006\u0004\bU\u0010V\u001a\u0014\u0010W\u001a\u00020\u0005*\u00020 2\u0006\u0010X\u001a\u00020\u0003H\u0002\u001a!\u0010Y\u001a\u00020 *\u00020 2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Z"}, d2 = {"DebugLoggingEnabled", "", "Unset", "", "debugLog", "", "message", "Lkotlin/Function0;", "", "withDebugLogging", "T", "scope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "calculateExtraItems", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "position", "filter", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "itemIndex", "beforeVisibleBounds", "calculateVisibleItems", "measuredItems", "", "Lkotlin/collections/ArrayDeque;", "itemScrollOffsets", "", "mainAxisLayoutSize", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;[Lkotlin/collections/ArrayDeque;[II)Ljava/util/List;", "debugRender", "([Lkotlin/collections/ArrayDeque;)Ljava/lang/String;", "ensureIndicesInRange", "indices", "itemCount", "fastForEach", "reverse", "action", "findPreviousItemIndex", "item", "lane", "forEach", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "forEach-nIS5qE8", "(JLkotlin/jvm/functions/Function1;)V", "indexOfMaxValue", "indexOfMinBy", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "indexOfMinValue", "minBound", "maxInRange", "indexRange", "maxInRange-jy6DScQ", "([IJ)I", "measure", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "initialScrollDelta", "initialItemIndices", "initialItemOffsets", "canRestartMeasure", "measureStaggeredGrid", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "pinnedItems", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "resolvedSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "Landroidx/compose/ui/unit/Constraints;", "isVertical", "reverseLayout", "contentOffset", "Landroidx/compose/ui/unit/IntOffset;", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "measureStaggeredGrid-sdzDtKU", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZZJIIIILkotlinx/coroutines/CoroutineScope;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "offsetBy", "delta", "transform", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasureKt {
    private static final boolean DebugLoggingEnabled = false;
    private static final int Unset = Integer.MIN_VALUE;

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> function0) {
    }

    private static final java.lang.String debugRender(kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem>[] arrayDequeArr) {
        return "";
    }

    private static final <T> T withDebugLogging(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, ? extends T> function1) {
        return function1.invoke(lazyLayoutMeasureScope);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: measureStaggeredGrid-sdzDtKU, reason: not valid java name */
    public static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult m827measureStaggeredGridsdzDtKU(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState lazyStaggeredGridState, java.util.List<java.lang.Integer> list, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots lazyStaggeredGridSlots, long j, boolean z, boolean z2, long j2, int i, int i2, int i3, int i4, kotlinx.coroutines.CoroutineScope coroutineScope) {
        T t;
        int iM826maxInRangejy6DScQ;
        T t2;
        int i5;
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext(lazyStaggeredGridState, list, lazyStaggeredGridItemProvider, lazyStaggeredGridSlots, j, z, lazyLayoutMeasureScope, i, j2, i3, i4, z2, i2, coroutineScope, null);
        kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        kotlin.jvm.internal.Ref.ObjectRef objectRef2 = new kotlin.jvm.internal.Ref.ObjectRef();
        androidx.compose.runtime.snapshots.Snapshot snapshotCreateNonObservableSnapshot = androidx.compose.runtime.snapshots.Snapshot.INSTANCE.createNonObservableSnapshot();
        try {
            androidx.compose.runtime.snapshots.Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
            try {
                int[] iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyStaggeredGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyStaggeredGridItemProvider, lazyStaggeredGridState.getScrollPosition().getIndices());
                int[] scrollOffsets = lazyStaggeredGridState.getScrollPosition().getScrollOffsets();
                if (iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length == lazyStaggeredGridMeasureContext.getLaneCount()) {
                    t = iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release;
                } else {
                    lazyStaggeredGridMeasureContext.getLaneInfo().reset();
                    int laneCount = lazyStaggeredGridMeasureContext.getLaneCount();
                    int[] iArr = new int[laneCount];
                    int i6 = 0;
                    while (i6 < laneCount) {
                        if (i6 >= iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length || (iM826maxInRangejy6DScQ = iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release[i6]) == -1) {
                            iM826maxInRangejy6DScQ = i6 == 0 ? 0 : m826maxInRangejy6DScQ(iArr, androidx.compose.foundation.lazy.staggeredgrid.SpanRange.m836constructorimpl(0, i6)) + 1;
                        }
                        iArr[i6] = iM826maxInRangejy6DScQ;
                        lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iArr[i6], i6);
                        i6++;
                    }
                    t = iArr;
                }
                objectRef.element = t;
                if (scrollOffsets.length == lazyStaggeredGridMeasureContext.getLaneCount()) {
                    t2 = scrollOffsets;
                } else {
                    int laneCount2 = lazyStaggeredGridMeasureContext.getLaneCount();
                    int[] iArr2 = new int[laneCount2];
                    int i7 = 0;
                    while (i7 < laneCount2) {
                        if (i7 < scrollOffsets.length) {
                            i5 = scrollOffsets[i7];
                        } else {
                            i5 = i7 == 0 ? 0 : iArr2[i7 - 1];
                        }
                        iArr2[i7] = i5;
                        i7++;
                    }
                    t2 = iArr2;
                }
                objectRef2.element = t2;
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                snapshotCreateNonObservableSnapshot.dispose();
                return measure(lazyStaggeredGridMeasureContext, kotlin.math.MathKt.roundToInt(lazyStaggeredGridState.getScrollToBeConsumed()), (int[]) objectRef.element, (int[]) objectRef2.element, true);
            } catch (java.lang.Throwable th) {
                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            snapshotCreateNonObservableSnapshot.dispose();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:253:0x056c  */
    private static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult measure(final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int[] iArr, int[] iArr2, boolean z) {
        int iIndexOf;
        int i2;
        int i3;
        int[] iArr3;
        int[] iArr4;
        int i4;
        java.util.List list;
        int iM5765constrainWidthK40F9xA;
        int iM5750getMaxHeightimpl;
        java.util.ArrayList arrayListEmptyList;
        boolean z2;
        java.util.List<java.lang.Integer> list2;
        int[] iArr5;
        int i5;
        int i6;
        int[] gaps;
        boolean z3;
        lazyStaggeredGridMeasureContext = lazyStaggeredGridMeasureContext;
        int i7 = i;
        androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope measureScope = lazyStaggeredGridMeasureContext.getMeasureScope();
        int itemCount = lazyStaggeredGridMeasureContext.getItemProvider().getItemCount();
        if (itemCount <= 0 || lazyStaggeredGridMeasureContext.getLaneCount() == 0) {
            return new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult(iArr, iArr2, 0.0f, androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(lazyStaggeredGridMeasureContext.getConstraints()), androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(lazyStaggeredGridMeasureContext.getConstraints()), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return kotlin.Unit.INSTANCE;
                }
            }, 4, null), false, lazyStaggeredGridMeasureContext.getIsVertical(), false, itemCount, kotlin.collections.CollectionsKt.emptyList(), androidx.compose.ui.unit.IntSizeKt.IntSize(androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(lazyStaggeredGridMeasureContext.getConstraints()), androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(lazyStaggeredGridMeasureContext.getConstraints())), -lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), null);
        }
        int[] iArrCopyOf = java.util.Arrays.copyOf(iArr, iArr.length);
        java.lang.String str = "copyOf(this, size)";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, size)");
        int[] iArrCopyOf2 = java.util.Arrays.copyOf(iArr2, iArr2.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(this, size)");
        ensureIndicesInRange(lazyStaggeredGridMeasureContext, iArrCopyOf, itemCount);
        offsetBy(iArrCopyOf2, -i7);
        int laneCount = lazyStaggeredGridMeasureContext.getLaneCount();
        kotlin.collections.ArrayDeque[] arrayDequeArr = new kotlin.collections.ArrayDeque[laneCount];
        for (int i8 = 0; i8 < laneCount; i8++) {
            arrayDequeArr[i8] = new kotlin.collections.ArrayDeque(16);
        }
        offsetBy(iArrCopyOf2, -lazyStaggeredGridMeasureContext.getBeforeContentPadding());
        boolean z4 = false;
        while (true) {
            if (!measure$lambda$38$hasSpaceBeforeFirst(iArrCopyOf, iArrCopyOf2, lazyStaggeredGridMeasureContext)) {
                iIndexOf = -1;
                break;
            }
            iIndexOf = indexOfMaxValue(iArrCopyOf);
            int i9 = iArrCopyOf[iIndexOf];
            int length = iArrCopyOf2.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (iArrCopyOf[i10] != iArrCopyOf[iIndexOf]) {
                    int i11 = iArrCopyOf2[i10];
                    int i12 = iArrCopyOf2[iIndexOf];
                    if (i11 < i12) {
                        iArrCopyOf2[i10] = i12;
                    }
                }
            }
            int iFindPreviousItemIndex = findPreviousItemIndex(lazyStaggeredGridMeasureContext, i9, iIndexOf);
            if (iFindPreviousItemIndex < 0) {
                break;
            }
            long jM823getSpanRangelOCCd4c = lazyStaggeredGridMeasureContext.m823getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iFindPreviousItemIndex, iIndexOf);
            int i13 = (int) (4294967295L & jM823getSpanRangelOCCd4c);
            int i14 = itemCount;
            int i15 = (int) (jM823getSpanRangelOCCd4c >> 32);
            int i16 = i13 - i15;
            boolean z5 = z4;
            lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iFindPreviousItemIndex, i16 != 1 ? -2 : i15);
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m831getAndMeasurejy6DScQ(iFindPreviousItemIndex, jM823getSpanRangelOCCd4c);
            int iM826maxInRangejy6DScQ = m826maxInRangejy6DScQ(iArrCopyOf2, jM823getSpanRangelOCCd4c);
            int[] gaps2 = i16 != 1 ? lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(iFindPreviousItemIndex) : null;
            boolean z6 = z5;
            while (i15 < i13) {
                iArrCopyOf[i15] = iFindPreviousItemIndex;
                int sizeWithSpacings = iM826maxInRangejy6DScQ + lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ.getSizeWithSpacings() + (gaps2 == null ? 0 : gaps2[i15]);
                iArrCopyOf2[i15] = sizeWithSpacings;
                if (lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + sizeWithSpacings <= 0) {
                    z6 = true;
                }
                i15++;
            }
            z4 = z6;
            itemCount = i14;
        }
        int i17 = -lazyStaggeredGridMeasureContext.getBeforeContentPadding();
        int i18 = iArrCopyOf2[0];
        if (i18 < i17) {
            i7 += i18;
            offsetBy(iArrCopyOf2, i17 - i18);
        }
        offsetBy(iArrCopyOf2, lazyStaggeredGridMeasureContext.getBeforeContentPadding());
        int i19 = -1;
        if (iIndexOf == -1) {
            iIndexOf = kotlin.collections.ArraysKt.indexOf(iArrCopyOf, 0);
        }
        if (iIndexOf != -1 && measure$lambda$38$misalignedStart(iArrCopyOf, lazyStaggeredGridMeasureContext, iArrCopyOf2, iIndexOf) && z) {
            lazyStaggeredGridMeasureContext.getLaneInfo().reset();
            int length2 = iArrCopyOf.length;
            int[] iArr6 = new int[length2];
            int i20 = 0;
            while (i20 < length2) {
                iArr6[i20] = i19;
                i20++;
                i19 = -1;
            }
            int length3 = iArrCopyOf2.length;
            int[] iArr7 = new int[length3];
            for (int i21 = 0; i21 < length3; i21++) {
                iArr7[i21] = iArrCopyOf2[iIndexOf];
            }
            return measure(lazyStaggeredGridMeasureContext, i7, iArr6, iArr7, false);
        }
        int[] iArrCopyOf3 = java.util.Arrays.copyOf(iArrCopyOf, iArrCopyOf.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(iArrCopyOf3, "copyOf(this, size)");
        int length4 = iArrCopyOf2.length;
        int[] iArr8 = new int[length4];
        for (int i22 = 0; i22 < length4; i22++) {
            iArr8[i22] = -iArrCopyOf2[i22];
        }
        int mainAxisSpacing = i17 + lazyStaggeredGridMeasureContext.getMainAxisSpacing();
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext.getAfterContentPadding(), 0);
        boolean z7 = z4;
        int iIndexOfMinValue$default = indexOfMinValue$default(iArrCopyOf3, 0, 1, null);
        int laneCount2 = 0;
        int i23 = -1;
        while (iIndexOfMinValue$default != i23 && laneCount2 < lazyStaggeredGridMeasureContext.getLaneCount()) {
            int i24 = iArrCopyOf3[iIndexOfMinValue$default];
            iIndexOfMinValue$default = indexOfMinValue(iArrCopyOf3, i24);
            laneCount2++;
            if (i24 >= 0) {
                androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope = measureScope;
                java.lang.String str2 = str;
                long jM823getSpanRangelOCCd4c2 = lazyStaggeredGridMeasureContext.m823getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), i24, iIndexOfMinValue$default);
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m831getAndMeasurejy6DScQ(i24, jM823getSpanRangelOCCd4c2);
                int i25 = i7;
                int i26 = (int) (jM823getSpanRangelOCCd4c2 & 4294967295L);
                int[] iArr9 = iArrCopyOf;
                int[] iArr10 = iArrCopyOf2;
                int i27 = (int) (jM823getSpanRangelOCCd4c2 >> 32);
                int i28 = i26 - i27;
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(i24, i28 != 1 ? -2 : i27);
                int iM826maxInRangejy6DScQ2 = m826maxInRangejy6DScQ(iArr8, jM823getSpanRangelOCCd4c2);
                for (int i29 = i27; i29 < i26; i29++) {
                    iArr8[i29] = lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ2.getSizeWithSpacings() + iM826maxInRangejy6DScQ2;
                    iArrCopyOf3[i29] = i24;
                    arrayDequeArr[i29].addLast(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ2);
                }
                if (iM826maxInRangejy6DScQ2 >= mainAxisSpacing || iArr8[i27] > mainAxisSpacing) {
                    z3 = z7;
                } else {
                    lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ2.setVisible(false);
                    z3 = true;
                }
                laneCount2 = i28 != 1 ? lazyStaggeredGridMeasureContext.getLaneCount() : laneCount2;
                z7 = z3;
                measureScope = lazyLayoutMeasureScope;
                str = str2;
                i7 = i25;
                iArrCopyOf = iArr9;
                iArrCopyOf2 = iArr10;
                i23 = -1;
            } else {
                i23 = -1;
            }
        }
        int i30 = i7;
        androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope2 = measureScope;
        java.lang.String str3 = str;
        int[] iArr11 = iArrCopyOf;
        int[] iArr12 = iArrCopyOf2;
        loop9: while (true) {
            int i31 = 0;
            while (true) {
                if (i31 >= length4) {
                    for (int i32 = 0; i32 < laneCount; i32++) {
                        if (!arrayDequeArr[i32].isEmpty()) {
                            i2 = itemCount;
                            i3 = 1;
                            break loop9;
                        }
                    }
                    break;
                }
                int i33 = iArr8[i31];
                if (i33 < iCoerceAtLeast || i33 <= 0) {
                    break;
                }
                i31++;
            }
            i3 = 1;
            int iIndexOfMinValue$default2 = indexOfMinValue$default(iArr8, 0, 1, null);
            int iMaxOrThrow = kotlin.collections.ArraysKt.maxOrThrow(iArrCopyOf3) + 1;
            i2 = itemCount;
            if (iMaxOrThrow >= i2) {
                break;
            }
            int i34 = iCoerceAtLeast;
            int i35 = laneCount;
            int i36 = length4;
            int i37 = i30;
            int[] iArr13 = iArr11;
            int[] iArr14 = iArrCopyOf3;
            java.lang.String str4 = str3;
            int[] iArr15 = iArr12;
            long jM823getSpanRangelOCCd4c3 = lazyStaggeredGridMeasureContext.m823getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iMaxOrThrow, iIndexOfMinValue$default2);
            int i38 = (int) (jM823getSpanRangelOCCd4c3 & 4294967295L);
            int i39 = (int) (jM823getSpanRangelOCCd4c3 >> 32);
            int i40 = i38 - i39;
            lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iMaxOrThrow, i40 != 1 ? -2 : i39);
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ3 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m831getAndMeasurejy6DScQ(iMaxOrThrow, jM823getSpanRangelOCCd4c3);
            int iM826maxInRangejy6DScQ3 = m826maxInRangejy6DScQ(iArr8, jM823getSpanRangelOCCd4c3);
            if (i40 != 1) {
                gaps = lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(iMaxOrThrow);
                if (gaps == null) {
                    gaps = new int[lazyStaggeredGridMeasureContext.getLaneCount()];
                }
            } else {
                gaps = null;
            }
            for (int i41 = i39; i41 < i38; i41++) {
                if (gaps != null) {
                    gaps[i41] = iM826maxInRangejy6DScQ3 - iArr8[i41];
                }
                iArr14[i41] = iMaxOrThrow;
                iArr8[i41] = iM826maxInRangejy6DScQ3 + lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ3.getSizeWithSpacings();
                arrayDequeArr[i41].addLast(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ3);
            }
            lazyStaggeredGridMeasureContext.getLaneInfo().setGaps(iMaxOrThrow, gaps);
            if (iM826maxInRangejy6DScQ3 < mainAxisSpacing && iArr8[i39] <= mainAxisSpacing) {
                lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ3.setVisible(false);
            }
            iCoerceAtLeast = i34;
            laneCount = i35;
            i30 = i37;
            iArr11 = iArr13;
            itemCount = i2;
            iArr12 = iArr15;
            str3 = str4;
            iArrCopyOf3 = iArr14;
            length4 = i36;
        }
        int i42 = 0;
        while (i42 < laneCount) {
            kotlin.collections.ArrayDeque arrayDeque = arrayDequeArr[i42];
            while (arrayDeque.size() > i3 && !((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) arrayDeque.first()).getIsVisible()) {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) arrayDeque.removeFirst();
                int[] gaps3 = lazyStaggeredGridMeasuredItem.getSpan() != i3 ? lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(lazyStaggeredGridMeasuredItem.getIndex()) : null;
                iArr12[i42] = iArr12[i42] - (lazyStaggeredGridMeasuredItem.getSizeWithSpacings() + (gaps3 == null ? 0 : gaps3[i42]));
                i3 = 1;
            }
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) arrayDeque.firstOrNull();
            iArr11[i42] = lazyStaggeredGridMeasuredItem2 != null ? lazyStaggeredGridMeasuredItem2.getIndex() : -1;
            i42++;
            i3 = 1;
        }
        for (int i43 : iArrCopyOf3) {
            if (i43 == i2 - 1) {
                offsetBy(iArr8, -lazyStaggeredGridMeasureContext.getMainAxisSpacing());
                break;
            }
        }
        int i44 = 0;
        while (true) {
            if (i44 < length4) {
                if (iArr8[i44] >= lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) {
                    lazyStaggeredGridMeasureContext = lazyStaggeredGridMeasureContext;
                    iCoerceAtLeast = iCoerceAtLeast;
                    iArrCopyOf3 = iArrCopyOf3;
                    length4 = length4;
                    iArr4 = iArr11;
                    iArr3 = iArr12;
                    list = null;
                    int i45 = i30;
                    i2 = i2;
                    i4 = i45;
                    break;
                }
                i44++;
            } else {
                int mainAxisAvailableSize = lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() - iArr8[indexOfMaxValue(iArr8)];
                iArr3 = iArr12;
                offsetBy(iArr3, -mainAxisAvailableSize);
                offsetBy(iArr8, mainAxisAvailableSize);
                boolean z8 = false;
                loop25: while (true) {
                    int length5 = iArr3.length;
                    int i46 = 0;
                    while (true) {
                        if (i46 >= length5) {
                            lazyStaggeredGridMeasureContext = lazyStaggeredGridMeasureContext;
                            iArr4 = iArr11;
                            break loop25;
                        }
                        if (iArr3[i46] < lazyStaggeredGridMeasureContext.getBeforeContentPadding()) {
                            break;
                        }
                        i46++;
                        i30 = i30;
                    }
                    int iIndexOfMinValue$default3 = indexOfMinValue$default(iArr3, 0, 1, null);
                    int iIndexOfMaxValue = indexOfMaxValue(iArr11);
                    if (iIndexOfMinValue$default3 != iIndexOfMaxValue) {
                        if (iArr3[iIndexOfMinValue$default3] == iArr3[iIndexOfMaxValue]) {
                            iIndexOfMinValue$default3 = iIndexOfMaxValue;
                        } else {
                            z8 = true;
                        }
                    }
                    int i47 = iArr11[iIndexOfMinValue$default3];
                    if (i47 == -1) {
                        i47 = i2;
                    }
                    int iFindPreviousItemIndex2 = findPreviousItemIndex(lazyStaggeredGridMeasureContext, i47, iIndexOfMinValue$default3);
                    if (iFindPreviousItemIndex2 < 0) {
                        iArr4 = iArr11;
                        if ((!z8 && !measure$lambda$38$misalignedStart(iArr4, lazyStaggeredGridMeasureContext, iArr3, iIndexOfMinValue$default3)) || !z) {
                            break;
                        }
                        lazyStaggeredGridMeasureContext.getLaneInfo().reset();
                        int length6 = iArr4.length;
                        int[] iArr16 = new int[length6];
                        for (int i48 = 0; i48 < length6; i48++) {
                            iArr16[i48] = -1;
                        }
                        int length7 = iArr3.length;
                        int[] iArr17 = new int[length7];
                        for (int i49 = 0; i49 < length7; i49++) {
                            iArr17[i49] = iArr3[iIndexOfMinValue$default3];
                        }
                        return measure(lazyStaggeredGridMeasureContext, i30, iArr16, iArr17, false);
                    }
                    int i50 = i30;
                    int[] iArr18 = iArr11;
                    int i51 = iCoerceAtLeast;
                    long jM823getSpanRangelOCCd4c4 = lazyStaggeredGridMeasureContext.m823getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iFindPreviousItemIndex2, iIndexOfMinValue$default3);
                    int[] iArr19 = iArrCopyOf3;
                    int i52 = length4;
                    int i53 = (int) (jM823getSpanRangelOCCd4c4 & 4294967295L);
                    boolean z9 = z8;
                    int i54 = i2;
                    int i55 = (int) (jM823getSpanRangelOCCd4c4 >> 32);
                    int i56 = i53 - i55;
                    lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iFindPreviousItemIndex2, i56 != 1 ? -2 : i55);
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ4 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m831getAndMeasurejy6DScQ(iFindPreviousItemIndex2, jM823getSpanRangelOCCd4c4);
                    int iM826maxInRangejy6DScQ4 = m826maxInRangejy6DScQ(iArr3, jM823getSpanRangelOCCd4c4);
                    int[] gaps4 = i56 != 1 ? lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(iFindPreviousItemIndex2) : null;
                    while (i55 < i53) {
                        if (iArr3[i55] != iM826maxInRangejy6DScQ4) {
                            z9 = true;
                        }
                        arrayDequeArr[i55].addFirst(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ4);
                        iArr18[i55] = iFindPreviousItemIndex2;
                        iArr3[i55] = lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ4.getSizeWithSpacings() + iM826maxInRangejy6DScQ4 + (gaps4 == null ? 0 : gaps4[i55]);
                        i55++;
                    }
                    iCoerceAtLeast = i51;
                    iArrCopyOf3 = iArr19;
                    length4 = i52;
                    i2 = i54;
                    z8 = z9;
                    iArr11 = iArr18;
                    i30 = i50;
                }
                if (z8 && z) {
                    lazyStaggeredGridMeasureContext.getLaneInfo().reset();
                    return measure(lazyStaggeredGridMeasureContext, i30, iArr4, iArr3, false);
                }
                i4 = i30 + mainAxisAvailableSize;
                list = null;
                int i57 = iArr3[indexOfMinValue$default(iArr3, 0, 1, null)];
                if (i57 >= 0) {
                    break;
                }
                i4 += i57;
                offsetBy(iArr8, i57);
                offsetBy(iArr3, -i57);
                break;
            }
        }
        float scrollToBeConsumed = (kotlin.math.MathKt.getSign(kotlin.math.MathKt.roundToInt(lazyStaggeredGridMeasureContext.getState().getScrollToBeConsumed())) != kotlin.math.MathKt.getSign(i4) || java.lang.Math.abs(kotlin.math.MathKt.roundToInt(lazyStaggeredGridMeasureContext.getState().getScrollToBeConsumed())) < java.lang.Math.abs(i4)) ? lazyStaggeredGridMeasureContext.getState().getScrollToBeConsumed() : i4;
        int[] iArrCopyOf4 = java.util.Arrays.copyOf(iArr3, iArr3.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(iArrCopyOf4, str3);
        int length8 = iArrCopyOf4.length;
        for (int i58 = 0; i58 < length8; i58++) {
            iArrCopyOf4[i58] = -iArrCopyOf4[i58];
        }
        if (lazyStaggeredGridMeasureContext.getBeforeContentPadding() > lazyStaggeredGridMeasureContext.getMainAxisSpacing()) {
            for (int i59 = 0; i59 < laneCount; i59++) {
                kotlin.collections.ArrayDeque arrayDeque2 = arrayDequeArr[i59];
                int size = arrayDeque2.size();
                int i60 = 0;
                while (i60 < size) {
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem3 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) arrayDeque2.get(i60);
                    int[] gaps5 = lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(lazyStaggeredGridMeasuredItem3.getIndex());
                    int sizeWithSpacings2 = lazyStaggeredGridMeasuredItem3.getSizeWithSpacings() + (gaps5 == null ? 0 : gaps5[i59]);
                    if (i60 == kotlin.collections.CollectionsKt.getLastIndex(arrayDeque2) || (i6 = iArr3[i59]) == 0 || i6 < sizeWithSpacings2) {
                        break;
                    }
                    iArr3[i59] = i6 - sizeWithSpacings2;
                    i60++;
                    iArr4[i59] = ((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) arrayDeque2.get(i60)).getIndex();
                }
            }
        }
        int beforeContentPadding = lazyStaggeredGridMeasureContext.getBeforeContentPadding() + lazyStaggeredGridMeasureContext.getAfterContentPadding();
        if (lazyStaggeredGridMeasureContext.getIsVertical()) {
            iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(lazyStaggeredGridMeasureContext.getConstraints());
        } else {
            iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), kotlin.collections.ArraysKt.maxOrThrow(iArr8) + beforeContentPadding);
        }
        if (lazyStaggeredGridMeasureContext.getIsVertical()) {
            iM5750getMaxHeightimpl = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(lazyStaggeredGridMeasureContext.getConstraints(), kotlin.collections.ArraysKt.maxOrThrow(iArr8) + beforeContentPadding);
        } else {
            iM5750getMaxHeightimpl = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(lazyStaggeredGridMeasureContext.getConstraints());
        }
        int iMin = (java.lang.Math.min(lazyStaggeredGridMeasureContext.getIsVertical() ? iM5750getMaxHeightimpl : iM5765constrainWidthK40F9xA, lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) - lazyStaggeredGridMeasureContext.getBeforeContentPadding()) + lazyStaggeredGridMeasureContext.getAfterContentPadding();
        int sizeWithSpacings3 = iArrCopyOf4[0];
        java.util.List<java.lang.Integer> pinnedItems = lazyStaggeredGridMeasureContext.getPinnedItems();
        int size2 = pinnedItems.size() - 1;
        if (size2 >= 0) {
            arrayListEmptyList = list;
            while (true) {
                int i61 = size2 - 1;
                int iIntValue = pinnedItems.get(size2).intValue();
                int lane = lazyStaggeredGridMeasureContext.getLaneInfo().getLane(iIntValue);
                java.util.List<java.lang.Integer> list3 = pinnedItems;
                if (lane != -2 && lane != -1) {
                    if (iArr4[lane] > iIntValue) {
                        long jM823getSpanRangelOCCd4c5 = lazyStaggeredGridMeasureContext.m823getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue, 0);
                        if (arrayListEmptyList == null) {
                            arrayListEmptyList = new java.util.ArrayList();
                        }
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ5 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m831getAndMeasurejy6DScQ(iIntValue, jM823getSpanRangelOCCd4c5);
                        sizeWithSpacings3 -= lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ5.getSizeWithSpacings();
                        lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ5.position(sizeWithSpacings3, 0, iMin);
                        arrayListEmptyList.add(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ5);
                    }
                } else {
                    int length9 = iArr4.length;
                    int i62 = 0;
                    while (true) {
                        if (i62 < length9) {
                            int i63 = length9;
                            if (iArr4[i62] > iIntValue) {
                                i62++;
                                length9 = i63;
                            }
                        } else {
                            long jM823getSpanRangelOCCd4c6 = lazyStaggeredGridMeasureContext.m823getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue, 0);
                            if (arrayListEmptyList == null) {
                                arrayListEmptyList = new java.util.ArrayList();
                            }
                            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ6 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m831getAndMeasurejy6DScQ(iIntValue, jM823getSpanRangelOCCd4c6);
                            sizeWithSpacings3 -= lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ6.getSizeWithSpacings();
                            lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ6.position(sizeWithSpacings3, 0, iMin);
                            arrayListEmptyList.add(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ6);
                        }
                    }
                }
                if (i61 < 0) {
                    break;
                }
                pinnedItems = list3;
                size2 = i61;
                iArr3 = iArr3;
            }
        } else {
            iArr3 = iArr3;
            arrayListEmptyList = null;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> listCalculateVisibleItems = calculateVisibleItems(lazyStaggeredGridMeasureContext, arrayDequeArr, iArrCopyOf4, iMin);
        int sizeWithSpacings4 = iArrCopyOf4[0];
        java.util.List<java.lang.Integer> pinnedItems2 = lazyStaggeredGridMeasureContext.getPinnedItems();
        int size3 = pinnedItems2.size();
        int i64 = 0;
        java.util.ArrayList arrayListEmptyList2 = null;
        while (i64 < size3) {
            int iIntValue2 = pinnedItems2.get(i64).intValue();
            i2 = i2;
            if (iIntValue2 >= i2) {
                list2 = pinnedItems2;
                i5 = size3;
            } else {
                int lane2 = lazyStaggeredGridMeasureContext.getLaneInfo().getLane(iIntValue2);
                list2 = pinnedItems2;
                if (lane2 != -2 && lane2 != -1) {
                    i5 = size3;
                    if (iArrCopyOf3[lane2] < iIntValue2) {
                        iArr5 = iArrCopyOf3;
                    }
                } else {
                    iArr5 = iArrCopyOf3;
                    int length10 = iArr5.length;
                    i5 = size3;
                    int i65 = 0;
                    while (true) {
                        if (i65 < length10) {
                            int i66 = length10;
                            if (iArr5[i65] < iIntValue2) {
                                i65++;
                                length10 = i66;
                            } else {
                                i64++;
                                lazyStaggeredGridMeasureContext = lazyStaggeredGridMeasureContext;
                                pinnedItems2 = list2;
                                size3 = i5;
                                iArr4 = iArr4;
                                iArrCopyOf3 = iArr5;
                            }
                        }
                    }
                }
                long jM823getSpanRangelOCCd4c7 = lazyStaggeredGridMeasureContext.m823getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue2, 0);
                if (arrayListEmptyList2 == null) {
                    arrayListEmptyList2 = new java.util.ArrayList();
                }
                java.util.List list4 = arrayListEmptyList2;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ7 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m831getAndMeasurejy6DScQ(iIntValue2, jM823getSpanRangelOCCd4c7);
                lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ7.position(sizeWithSpacings4, 0, iMin);
                sizeWithSpacings4 += lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ7.getSizeWithSpacings();
                list4.add(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ7);
                arrayListEmptyList2 = list4;
                i64++;
                lazyStaggeredGridMeasureContext = lazyStaggeredGridMeasureContext;
                pinnedItems2 = list2;
                size3 = i5;
                iArr4 = iArr4;
                iArrCopyOf3 = iArr5;
            }
            iArr5 = iArrCopyOf3;
            i64++;
            lazyStaggeredGridMeasureContext = lazyStaggeredGridMeasureContext;
            pinnedItems2 = list2;
            size3 = i5;
            iArr4 = iArr4;
            iArrCopyOf3 = iArr5;
        }
        int[] iArr20 = iArrCopyOf3;
        int[] iArr21 = iArr4;
        if (arrayListEmptyList2 == null) {
            arrayListEmptyList2 = kotlin.collections.CollectionsKt.emptyList();
        }
        final java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.addAll(arrayListEmptyList);
        arrayList.addAll(listCalculateVisibleItems);
        arrayList.addAll(arrayListEmptyList2);
        lazyStaggeredGridMeasureContext.getState().getPlacementAnimator().onMeasured((int) scrollToBeConsumed, iM5765constrainWidthK40F9xA, iM5750getMaxHeightimpl, arrayList, lazyStaggeredGridMeasureContext.getMeasuredItemProvider(), lazyStaggeredGridMeasureContext.getIsVertical(), lazyStaggeredGridMeasureContext.getLaneCount(), lazyStaggeredGridMeasureContext.getCoroutineScope());
        int i67 = length4;
        int i68 = 0;
        while (true) {
            if (i68 >= i67) {
                for (int i69 : iArr20) {
                    if (i69 >= i2 - 1) {
                        z2 = false;
                        return new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult(iArr21, iArr3, scrollToBeConsumed, androidx.compose.ui.layout.MeasureScope.layout$default(lazyLayoutMeasureScope2, iM5765constrainWidthK40F9xA, iM5750getMaxHeightimpl, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$29
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list5 = arrayList;
                                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                                int size4 = list5.size();
                                for (int i70 = 0; i70 < size4; i70++) {
                                    list5.get(i70).place(placementScope, lazyStaggeredGridMeasureContext2);
                                }
                                androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m794attachToScopeimpl(lazyStaggeredGridMeasureContext.getState().m834getPlacementScopeInvalidatorzYiylxw$foundation_release());
                            }
                        }, 4, null), z2, lazyStaggeredGridMeasureContext.getIsVertical(), z7, i2, listCalculateVisibleItems, androidx.compose.ui.unit.IntSizeKt.IntSize(iM5765constrainWidthK40F9xA, iM5750getMaxHeightimpl), i17, iCoerceAtLeast, lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), null);
                    }
                }
                break;
            }
            if (iArr8[i68] > lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) {
                break;
            }
            i68++;
        }
        z2 = true;
        return new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult(iArr21, iArr3, scrollToBeConsumed, androidx.compose.ui.layout.MeasureScope.layout$default(lazyLayoutMeasureScope2, iM5765constrainWidthK40F9xA, iM5750getMaxHeightimpl, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$29
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list5 = arrayList;
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                int size4 = list5.size();
                for (int i70 = 0; i70 < size4; i70++) {
                    list5.get(i70).place(placementScope, lazyStaggeredGridMeasureContext2);
                }
                androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m794attachToScopeimpl(lazyStaggeredGridMeasureContext.getState().m834getPlacementScopeInvalidatorzYiylxw$foundation_release());
            }
        }, 4, null), z2, lazyStaggeredGridMeasureContext.getIsVertical(), z7, i2, listCalculateVisibleItems, androidx.compose.ui.unit.IntSizeKt.IntSize(iM5765constrainWidthK40F9xA, iM5750getMaxHeightimpl), i17, iCoerceAtLeast, lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), null);
    }

    private static final boolean measure$lambda$38$hasSpaceBeforeFirst(int[] iArr, int[] iArr2, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (iArr2[i] < java.lang.Math.max(-lazyStaggeredGridMeasureContext.getMainAxisSpacing(), 0) && i2 > 0) {
                return true;
            }
        }
        return false;
    }

    private static final boolean measure$lambda$38$misalignedStart(int[] iArr, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr2, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int lane = lazyStaggeredGridMeasureContext.getLaneInfo().getLane(0);
        return (lane == 0 || lane == -1 || lane == -2) ? false : true;
    }

    private static final java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> calculateVisibleItems(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem>[] arrayDequeArr, int[] iArr, int i) {
        int size = 0;
        for (kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> arrayDeque : arrayDequeArr) {
            size += arrayDeque.size();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(size);
        while (true) {
            for (kotlin.collections.ArrayDeque<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> arrayDeque2 : arrayDequeArr) {
                if (!arrayDeque2.isEmpty()) {
                    int length = arrayDequeArr.length;
                    int i2 = -1;
                    int i3 = Integer.MAX_VALUE;
                    for (int i4 = 0; i4 < length; i4++) {
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemFirstOrNull = arrayDequeArr[i4].firstOrNull();
                        int index = lazyStaggeredGridMeasuredItemFirstOrNull != null ? lazyStaggeredGridMeasuredItemFirstOrNull.getIndex() : Integer.MAX_VALUE;
                        if (i3 > index) {
                            i2 = i4;
                            i3 = index;
                        }
                    }
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemRemoveFirst = arrayDequeArr[i2].removeFirst();
                    if (lazyStaggeredGridMeasuredItemRemoveFirst.getLane() == i2) {
                        long jM836constructorimpl = androidx.compose.foundation.lazy.staggeredgrid.SpanRange.m836constructorimpl(lazyStaggeredGridMeasuredItemRemoveFirst.getLane(), lazyStaggeredGridMeasuredItemRemoveFirst.getSpan());
                        int iM826maxInRangejy6DScQ = m826maxInRangejy6DScQ(iArr, jM836constructorimpl);
                        int i5 = lazyStaggeredGridMeasureContext.getResolvedSlots().getPositions()[i2];
                        if (lazyStaggeredGridMeasuredItemRemoveFirst.getPlaceablesCount() != 0) {
                            lazyStaggeredGridMeasuredItemRemoveFirst.position(iM826maxInRangejy6DScQ, i5, i);
                            arrayList.add(lazyStaggeredGridMeasuredItemRemoveFirst);
                            int i6 = (int) (jM836constructorimpl & 4294967295L);
                            for (int i7 = (int) (jM836constructorimpl >> 32); i7 < i6; i7++) {
                                iArr[i7] = lazyStaggeredGridMeasuredItemRemoveFirst.getSizeWithSpacings() + iM826maxInRangejy6DScQ;
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    private static final java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> calculateExtraItems(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> function2, boolean z) {
        java.util.List<java.lang.Integer> pinnedItems = lazyStaggeredGridMeasureContext.getPinnedItems();
        java.util.ArrayList arrayList = null;
        if (z) {
            int size = pinnedItems.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    int iIntValue = pinnedItems.get(size).intValue();
                    if (function2.invoke(java.lang.Integer.valueOf(iIntValue)).booleanValue()) {
                        long jM823getSpanRangelOCCd4c = lazyStaggeredGridMeasureContext.m823getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue, 0);
                        if (arrayList == null) {
                            arrayList = new java.util.ArrayList();
                        }
                        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m831getAndMeasurejy6DScQ(iIntValue, jM823getSpanRangelOCCd4c);
                        function1.invoke(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ);
                        arrayList.add(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ);
                    }
                    if (i < 0) {
                        break;
                    }
                    size = i;
                }
            }
        } else {
            int size2 = pinnedItems.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iIntValue2 = pinnedItems.get(i2).intValue();
                if (function2.invoke(java.lang.Integer.valueOf(iIntValue2)).booleanValue()) {
                    long jM823getSpanRangelOCCd4c2 = lazyStaggeredGridMeasureContext.m823getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue2, 0);
                    if (arrayList == null) {
                        arrayList = new java.util.ArrayList();
                    }
                    androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m831getAndMeasurejy6DScQ(iIntValue2, jM823getSpanRangelOCCd4c2);
                    function1.invoke(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ2);
                    arrayList.add(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ2);
                }
            }
        }
        return arrayList == null ? kotlin.collections.CollectionsKt.emptyList() : arrayList;
    }

    /* JADX INFO: renamed from: forEach-nIS5qE8, reason: not valid java name */
    private static final void m825forEachnIS5qE8(long j, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function1) {
        int i = (int) (j & 4294967295L);
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            function1.invoke(java.lang.Integer.valueOf(i2));
        }
    }

    private static final void offsetBy(int[] iArr, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = iArr[i2] + i;
        }
    }

    /* JADX INFO: renamed from: maxInRange-jy6DScQ, reason: not valid java name */
    private static final int m826maxInRangejy6DScQ(int[] iArr, long j) {
        int i = (int) (j & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = java.lang.Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    public static /* synthetic */ int indexOfMinValue$default(int[] iArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MIN_VALUE;
        }
        return indexOfMinValue(iArr, i);
    }

    public static final int indexOfMinValue(int[] iArr, int i) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = i + 1;
            int i6 = iArr[i4];
            if (i5 <= i6 && i6 < i3) {
                i2 = i4;
                i3 = i6;
            }
        }
        return i2;
    }

    private static final <T> int indexOfMinBy(T[] tArr, kotlin.jvm.functions.Function1<? super T, java.lang.Integer> function1) {
        int length = tArr.length;
        int i = -1;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int iIntValue = function1.invoke(tArr[i3]).intValue();
            if (i2 > iIntValue) {
                i = i3;
                i2 = iIntValue;
            }
        }
        return i;
    }

    private static final int indexOfMaxValue(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    private static final int[] transform(int[] iArr, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> function1) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = function1.invoke(java.lang.Integer.valueOf(iArr[i])).intValue();
        }
        return iArr;
    }

    private static final void ensureIndicesInRange(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr, int i) {
        int length = iArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            while (true) {
                if (iArr[length] < i && lazyStaggeredGridMeasureContext.getLaneInfo().assignedToLane(iArr[length], length)) {
                    break;
                } else {
                    iArr[length] = findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[length], length);
                }
            }
            if (iArr[length] >= 0 && !lazyStaggeredGridMeasureContext.isFullSpan(lazyStaggeredGridMeasureContext.getItemProvider(), iArr[length])) {
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iArr[length], length);
            }
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    private static final int findPreviousItemIndex(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int i2) {
        return lazyStaggeredGridMeasureContext.getLaneInfo().findPreviousItemIndex(i, i2);
    }

    private static final <T> void fastForEach(java.util.List<? extends T> list, boolean z, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function1) {
        if (z) {
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            while (true) {
                int i = size - 1;
                function1.invoke(list.get(size));
                if (i < 0) {
                    return;
                } else {
                    size = i;
                }
            }
        } else {
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                function1.invoke(list.get(i2));
            }
        }
    }

    static /* synthetic */ void fastForEach$default(java.util.List list, boolean z, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if (z) {
            int size = list.size() - 1;
            if (size < 0) {
                return;
            }
            while (true) {
                int i2 = size - 1;
                function1.invoke(list.get(size));
                if (i2 < 0) {
                    return;
                } else {
                    size = i2;
                }
            }
        } else {
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                function1.invoke(list.get(i3));
            }
        }
    }
}
