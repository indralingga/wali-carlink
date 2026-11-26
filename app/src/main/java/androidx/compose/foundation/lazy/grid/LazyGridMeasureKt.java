package androidx.compose.foundation.lazy.grid;

/* JADX INFO: compiled from: LazyGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0092\u0001\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\bH\u0083\b\u001a\u008c\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\u001aõ\u0001\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042/\u00105\u001a+\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\b¢\u0006\u0002\b9\u0012\u0004\u0012\u00020:06H\u0000ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, d2 = {"calculateExtraItems", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "pinnedItems", "", "measuredItemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "itemConstraints", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Constraints;", "filter", "", "calculateItemsOffsets", "", "lines", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "isVertical", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "measureLazyGrid", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "itemsCount", "measuredLineProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "scrollToBeConsumed", "", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "placementAnimator", "Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "spanLayoutProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "layout", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyGrid-W2FL7xs", "(ILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;IIIIIIFJZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;Ljava/util/List;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyGridMeasureKt {
    private static final int calculateItemsOffsets$reverseAware(int i, boolean z, int i2) {
        return !z ? i : (i2 - i) - 1;
    }

    /* JADX INFO: renamed from: measureLazyGrid-W2FL7xs, reason: not valid java name */
    public static final androidx.compose.foundation.lazy.grid.LazyGridMeasureResult m764measureLazyGridW2FL7xs(int i, androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider lazyGridMeasuredLineProvider, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider lazyGridMeasuredItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, boolean z, androidx.compose.foundation.layout.Arrangement.Vertical vertical, androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, boolean z2, androidx.compose.ui.unit.Density density, androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator, androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider, java.util.List<java.lang.Integer> list, kotlinx.coroutines.CoroutineScope coroutineScope, final androidx.compose.runtime.MutableState<kotlin.Unit> mutableState, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>, ? extends androidx.compose.ui.layout.MeasureResult> function3) {
        boolean z3;
        boolean z4;
        int i8;
        int index;
        int i9;
        int mainAxisSizeWithSpacings;
        int i10;
        androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine lazyGridMeasuredLine;
        int iM5765constrainWidthK40F9xA;
        int iM5750getMaxHeightimpl;
        androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] items;
        androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem;
        int i11;
        int i12;
        boolean z5;
        int i13;
        java.util.List<java.lang.Integer> list2 = list;
        if (i3 < 0) {
            throw new java.lang.IllegalArgumentException("negative beforeContentPadding".toString());
        }
        if (i4 < 0) {
            throw new java.lang.IllegalArgumentException("negative afterContentPadding".toString());
        }
        if (i <= 0) {
            return new androidx.compose.foundation.lazy.grid.LazyGridMeasureResult(null, 0, false, 0.0f, function3.invoke(java.lang.Integer.valueOf(androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j)), java.lang.Integer.valueOf(androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(j)), new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return kotlin.Unit.INSTANCE;
                }
            }), false, kotlin.collections.CollectionsKt.emptyList(), -i3, i2 + i4, 0, z2, z ? androidx.compose.foundation.gestures.Orientation.Vertical : androidx.compose.foundation.gestures.Orientation.Horizontal, i4, i5);
        }
        int iRoundToInt = kotlin.math.MathKt.roundToInt(f);
        int i14 = i7 - iRoundToInt;
        if (i6 == 0 && i14 < 0) {
            iRoundToInt += i14;
            i14 = 0;
        }
        kotlin.collections.ArrayDeque arrayDeque = new kotlin.collections.ArrayDeque();
        int i15 = -i3;
        int i16 = (i5 < 0 ? i5 : 0) + i15;
        int mainAxisSizeWithSpacings2 = i14 + i16;
        int i17 = i6;
        while (mainAxisSizeWithSpacings2 < 0 && i17 > 0) {
            i17--;
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine andMeasure = lazyGridMeasuredLineProvider.getAndMeasure(i17);
            arrayDeque.add(0, andMeasure);
            mainAxisSizeWithSpacings2 += andMeasure.getMainAxisSizeWithSpacings();
        }
        if (mainAxisSizeWithSpacings2 < i16) {
            iRoundToInt += mainAxisSizeWithSpacings2;
            mainAxisSizeWithSpacings2 = i16;
        }
        int i18 = mainAxisSizeWithSpacings2 - i16;
        int i19 = i2 + i4;
        int i20 = i17;
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(i19, 0);
        int mainAxisSizeWithSpacings3 = -i18;
        int i21 = i20;
        int mainAxisSizeWithSpacings4 = i18;
        int i22 = 0;
        boolean z6 = false;
        while (true) {
            z3 = true;
            if (i22 >= arrayDeque.size()) {
                break;
            }
            if (mainAxisSizeWithSpacings3 >= iCoerceAtLeast) {
                arrayDeque.remove(i22);
                z6 = true;
            } else {
                i21++;
                mainAxisSizeWithSpacings3 += ((androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) arrayDeque.get(i22)).getMainAxisSizeWithSpacings();
                i22++;
            }
        }
        int i23 = mainAxisSizeWithSpacings3;
        int i24 = i21;
        boolean z7 = z6;
        while (i24 < i && (i23 < iCoerceAtLeast || i23 <= 0 || arrayDeque.isEmpty())) {
            int i25 = iCoerceAtLeast;
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine andMeasure2 = lazyGridMeasuredLineProvider.getAndMeasure(i24);
            if (andMeasure2.isEmpty()) {
                break;
            }
            int mainAxisSizeWithSpacings5 = i23 + andMeasure2.getMainAxisSizeWithSpacings();
            if (mainAxisSizeWithSpacings5 <= i16) {
                i11 = i16;
                i12 = mainAxisSizeWithSpacings5;
                if (((androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) kotlin.collections.ArraysKt.last(andMeasure2.getItems())).getIndex() != i - 1) {
                    i13 = i24 + 1;
                    mainAxisSizeWithSpacings4 -= andMeasure2.getMainAxisSizeWithSpacings();
                    z5 = true;
                }
                i24++;
                i20 = i13;
                i23 = i12;
                i16 = i11;
                z7 = z5;
                iCoerceAtLeast = i25;
            } else {
                i11 = i16;
                i12 = mainAxisSizeWithSpacings5;
            }
            arrayDeque.add(andMeasure2);
            z5 = z7;
            i13 = i20;
            i24++;
            i20 = i13;
            i23 = i12;
            i16 = i11;
            z7 = z5;
            iCoerceAtLeast = i25;
        }
        if (i23 < i2) {
            int i26 = i2 - i23;
            int i27 = i23 + i26;
            int i28 = i20;
            mainAxisSizeWithSpacings = mainAxisSizeWithSpacings4 - i26;
            while (mainAxisSizeWithSpacings < i3 && i28 > 0) {
                i28--;
                int i29 = i15;
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine andMeasure3 = lazyGridMeasuredLineProvider.getAndMeasure(i28);
                arrayDeque.add(0, andMeasure3);
                mainAxisSizeWithSpacings += andMeasure3.getMainAxisSizeWithSpacings();
                z7 = z7;
                i15 = i29;
            }
            z4 = z7;
            i8 = i15;
            index = 0;
            iRoundToInt += i26;
            if (mainAxisSizeWithSpacings < 0) {
                iRoundToInt += mainAxisSizeWithSpacings;
                i27 += mainAxisSizeWithSpacings;
                mainAxisSizeWithSpacings = 0;
            }
            i9 = i27;
        } else {
            z4 = z7;
            i8 = i15;
            index = 0;
            i9 = i23;
            mainAxisSizeWithSpacings = mainAxisSizeWithSpacings4;
        }
        float f2 = (kotlin.math.MathKt.getSign(kotlin.math.MathKt.roundToInt(f)) != kotlin.math.MathKt.getSign(iRoundToInt) || java.lang.Math.abs(kotlin.math.MathKt.roundToInt(f)) < java.lang.Math.abs(iRoundToInt)) ? f : iRoundToInt;
        if (mainAxisSizeWithSpacings < 0) {
            throw new java.lang.IllegalArgumentException("negative initial offset".toString());
        }
        int i30 = -mainAxisSizeWithSpacings;
        androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine lazyGridMeasuredLine2 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) arrayDeque.first();
        androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem2 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) kotlin.collections.ArraysKt.firstOrNull(lazyGridMeasuredLine2.getItems());
        int index2 = lazyGridMeasuredItem2 != null ? lazyGridMeasuredItem2.getIndex() : index;
        androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine lazyGridMeasuredLine3 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) arrayDeque.lastOrNull();
        if (lazyGridMeasuredLine3 != null && (items = lazyGridMeasuredLine3.getItems()) != null && (lazyGridMeasuredItem = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) kotlin.collections.ArraysKt.lastOrNull(items)) != null) {
            index = lazyGridMeasuredItem.getIndex();
        }
        int i31 = mainAxisSizeWithSpacings;
        int size = list.size();
        java.util.ArrayList arrayListEmptyList = null;
        java.util.ArrayList arrayListEmptyList2 = null;
        int i32 = 0;
        while (i32 < size) {
            int i33 = size;
            int iIntValue = list2.get(i32).intValue();
            if (iIntValue >= 0 && iIntValue < index2) {
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItemM767getAndMeasure3p2s80s$default = androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider.m767getAndMeasure3p2s80s$default(lazyGridMeasuredItemProvider, iIntValue, 0, lazyGridMeasuredLineProvider.m770itemConstraintsOenEA2s(iIntValue), 2, null);
                if (arrayListEmptyList2 == null) {
                    arrayListEmptyList2 = new java.util.ArrayList();
                }
                java.util.List list3 = arrayListEmptyList2;
                list3.add(lazyGridMeasuredItemM767getAndMeasure3p2s80s$default);
                arrayListEmptyList2 = list3;
            }
            i32++;
            index2 = index2;
            size = i33;
        }
        int i34 = index2;
        if (arrayListEmptyList2 == null) {
            arrayListEmptyList2 = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List list4 = arrayListEmptyList2;
        int size2 = list.size();
        int i35 = 0;
        while (i35 < size2) {
            int iIntValue2 = list2.get(i35).intValue();
            if (index + 1 <= iIntValue2 && iIntValue2 < i) {
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItemM767getAndMeasure3p2s80s$default2 = androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider.m767getAndMeasure3p2s80s$default(lazyGridMeasuredItemProvider, iIntValue2, 0, lazyGridMeasuredLineProvider.m770itemConstraintsOenEA2s(iIntValue2), 2, null);
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = new java.util.ArrayList();
                }
                java.util.List list5 = arrayListEmptyList;
                list5.add(lazyGridMeasuredItemM767getAndMeasure3p2s80s$default2);
                arrayListEmptyList = list5;
            }
            i35++;
            list2 = list;
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.List list6 = arrayListEmptyList;
        if (i3 > 0 || i5 < 0) {
            int size3 = arrayDeque.size();
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine lazyGridMeasuredLine4 = lazyGridMeasuredLine2;
            int i36 = i31;
            int i37 = 0;
            while (i37 < size3) {
                int mainAxisSizeWithSpacings6 = ((androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) arrayDeque.get(i37)).getMainAxisSizeWithSpacings();
                if (i36 == 0 || mainAxisSizeWithSpacings6 > i36) {
                    break;
                }
                int i38 = size3;
                if (i37 == kotlin.collections.CollectionsKt.getLastIndex(arrayDeque)) {
                    break;
                }
                i36 -= mainAxisSizeWithSpacings6;
                i37++;
                lazyGridMeasuredLine4 = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine) arrayDeque.get(i37);
                size3 = i38;
            }
            i10 = i36;
            lazyGridMeasuredLine = lazyGridMeasuredLine4;
        } else {
            lazyGridMeasuredLine = lazyGridMeasuredLine2;
            i10 = i31;
        }
        if (z) {
            iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j);
        } else {
            iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, i9);
        }
        int i39 = iM5765constrainWidthK40F9xA;
        if (z) {
            iM5750getMaxHeightimpl = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, i9);
        } else {
            iM5750getMaxHeightimpl = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j);
        }
        int i40 = i8;
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> listCalculateItemsOffsets = calculateItemsOffsets(arrayDeque, list4, list6, i39, iM5750getMaxHeightimpl, i9, i2, i30, z, vertical, horizontal, z2, density);
        lazyGridItemPlacementAnimator.onMeasured((int) f2, i39, iM5750getMaxHeightimpl, listCalculateItemsOffsets, lazyGridMeasuredItemProvider, lazyGridSpanLayoutProvider, z, coroutineScope);
        if (index == i - 1 && i9 <= i2) {
            z3 = false;
        }
        final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list7 = listCalculateItemsOffsets;
        androidx.compose.ui.layout.MeasureResult measureResultInvoke = function3.invoke(java.lang.Integer.valueOf(i39), java.lang.Integer.valueOf(iM5750getMaxHeightimpl), new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$5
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
                java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list8 = list7;
                int size4 = list8.size();
                for (int i41 = 0; i41 < size4; i41++) {
                    list8.get(i41).place(placementScope);
                }
                androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m794attachToScopeimpl(mutableState);
            }
        });
        if (!list4.isEmpty() || !list6.isEmpty()) {
            java.util.ArrayList arrayList = new java.util.ArrayList(list7.size());
            int size4 = list7.size();
            for (int i41 = 0; i41 < size4; i41++) {
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem3 = list7.get(i41);
                int index3 = lazyGridMeasuredItem3.getIndex();
                if (i34 <= index3 && index3 <= index) {
                    arrayList.add(lazyGridMeasuredItem3);
                }
            }
            list7 = arrayList;
        }
        return new androidx.compose.foundation.lazy.grid.LazyGridMeasureResult(lazyGridMeasuredLine, i10, z3, f2, measureResultInvoke, z4, list7, i40, i19, i, z2, z ? androidx.compose.foundation.gestures.Orientation.Vertical : androidx.compose.foundation.gestures.Orientation.Horizontal, i4, i5);
    }

    private static final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> calculateItemsOffsets(java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine> list, java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list2, java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list3, int i, int i2, int i3, int i4, int i5, boolean z, androidx.compose.foundation.layout.Arrangement.Vertical vertical, androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, boolean z2, androidx.compose.ui.unit.Density density) {
        int i6 = z ? i2 : i;
        boolean z3 = i3 < java.lang.Math.min(i6, i4);
        if (z3 && i5 != 0) {
            throw new java.lang.IllegalStateException("non-zero firstLineScrollOffset".toString());
        }
        int size = list.size();
        int length = 0;
        for (int i7 = 0; i7 < size; i7++) {
            length += list.get(i7).getItems().length;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(length);
        if (z3) {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new java.lang.IllegalArgumentException("no items".toString());
            }
            int size2 = list.size();
            int[] iArr = new int[size2];
            for (int i8 = 0; i8 < size2; i8++) {
                iArr[i8] = list.get(calculateItemsOffsets$reverseAware(i8, z2, size2)).getMainAxisSize();
            }
            int[] iArr2 = new int[size2];
            for (int i9 = 0; i9 < size2; i9++) {
                iArr2[i9] = 0;
            }
            if (z) {
                if (vertical == null) {
                    throw new java.lang.IllegalArgumentException("null verticalArrangement".toString());
                }
                vertical.arrange(density, i6, iArr, iArr2);
            } else {
                if (horizontal == null) {
                    throw new java.lang.IllegalArgumentException("null horizontalArrangement".toString());
                }
                horizontal.arrange(density, i6, iArr, androidx.compose.ui.unit.LayoutDirection.Ltr, iArr2);
            }
            kotlin.ranges.IntRange indices = kotlin.collections.ArraysKt.getIndices(iArr2);
            if (z2) {
                indices = kotlin.ranges.RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int mainAxisSize = iArr2[first];
                    androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine lazyGridMeasuredLine = list.get(calculateItemsOffsets$reverseAware(first, z2, size2));
                    if (z2) {
                        mainAxisSize = (i6 - mainAxisSize) - lazyGridMeasuredLine.getMainAxisSize();
                    }
                    kotlin.collections.CollectionsKt.addAll(arrayList, lazyGridMeasuredLine.position(mainAxisSize, i, i2));
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list2.size() - 1;
            if (size3 >= 0) {
                int i10 = i5;
                while (true) {
                    int i11 = size3 - 1;
                    androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem = list2.get(size3);
                    int mainAxisSizeWithSpacings = i10 - lazyGridMeasuredItem.getMainAxisSizeWithSpacings();
                    lazyGridMeasuredItem.position(mainAxisSizeWithSpacings, 0, i, i2, (48 & 16) != 0 ? -1 : 0, (48 & 32) != 0 ? -1 : 0);
                    arrayList.add(lazyGridMeasuredItem);
                    if (i11 < 0) {
                        break;
                    }
                    size3 = i11;
                    i10 = mainAxisSizeWithSpacings;
                }
            }
            int size4 = list.size();
            int mainAxisSizeWithSpacings2 = i5;
            for (int i12 = 0; i12 < size4; i12++) {
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine lazyGridMeasuredLine2 = list.get(i12);
                kotlin.collections.CollectionsKt.addAll(arrayList, lazyGridMeasuredLine2.position(mainAxisSizeWithSpacings2, i, i2));
                mainAxisSizeWithSpacings2 += lazyGridMeasuredLine2.getMainAxisSizeWithSpacings();
            }
            int mainAxisSizeWithSpacings3 = mainAxisSizeWithSpacings2;
            int i13 = 0;
            for (int size5 = list3.size(); i13 < size5; size5 = size5) {
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem2 = list3.get(i13);
                lazyGridMeasuredItem2.position(mainAxisSizeWithSpacings3, 0, i, i2, (48 & 16) != 0 ? -1 : 0, (48 & 32) != 0 ? -1 : 0);
                arrayList.add(lazyGridMeasuredItem2);
                mainAxisSizeWithSpacings3 += lazyGridMeasuredItem2.getMainAxisSizeWithSpacings();
                i13++;
            }
        }
        return arrayList;
    }

    private static final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> calculateExtraItems(java.util.List<java.lang.Integer> list, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider lazyGridMeasuredItemProvider, kotlin.jvm.functions.Function1<? super java.lang.Integer, androidx.compose.ui.unit.Constraints> function1, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> function2) {
        int size = list.size();
        java.util.ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            int iIntValue = list.get(i).intValue();
            if (function2.invoke(java.lang.Integer.valueOf(iIntValue)).booleanValue()) {
                androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItemM767getAndMeasure3p2s80s$default = androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider.m767getAndMeasure3p2s80s$default(lazyGridMeasuredItemProvider, iIntValue, 0, function1.invoke(java.lang.Integer.valueOf(iIntValue)).getValue(), 2, null);
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(lazyGridMeasuredItemM767getAndMeasure3p2s80s$default);
            }
        }
        return arrayList == null ? kotlin.collections.CollectionsKt.emptyList() : arrayList;
    }
}
