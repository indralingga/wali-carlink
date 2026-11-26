package androidx.compose.foundation.lazy;

/* JADX INFO: compiled from: LazyListMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0090\u0001\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u008c\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a\\\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002\u001a4\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\u0006\u0010#\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H\u0002\u001a\u0095\u0002\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00100\u001a\u0002012\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u00102\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u00010!2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072/\u00108\u001a+\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<0:¢\u0006\u0002\b=\u0012\u0004\u0012\u00020>09H\u0000ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A"}, d2 = {"calculateItemsOffsets", "", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "items", "", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "isVertical", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "createItemsAfterList", "visibleItems", "measuredItemProvider", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "itemsCount", "beyondBoundsItemCount", "pinnedItems", "consumedScroll", "", "isLookingAhead", "lastPostLookaheadLayoutInfo", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "createItemsBeforeList", "currentFirstItemIndex", "measureLazyList", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "scrollToBeConsumed", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "Landroidx/compose/ui/unit/Constraints;", "headerIndexes", "itemAnimator", "Landroidx/compose/foundation/lazy/LazyListItemAnimator;", "hasLookaheadPassOccurred", "postLookaheadLayoutInfo", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "layout", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measureLazyList-5IMabDg", "(ILandroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;IIIIIIFJZLjava/util/List;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/LazyListItemAnimator;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/LazyListLayoutInfo;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyListMeasureKt {
    private static final int calculateItemsOffsets$reverseAware(int i, boolean z, int i2) {
        return !z ? i : (i2 - i) - 1;
    }

    /* JADX INFO: renamed from: measureLazyList-5IMabDg, reason: not valid java name */
    public static final androidx.compose.foundation.lazy.LazyListMeasureResult m735measureLazyList5IMabDg(int i, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, boolean z, java.util.List<java.lang.Integer> list, androidx.compose.foundation.layout.Arrangement.Vertical vertical, androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, boolean z2, androidx.compose.ui.unit.Density density, androidx.compose.foundation.lazy.LazyListItemAnimator lazyListItemAnimator, int i8, java.util.List<java.lang.Integer> list2, boolean z3, final boolean z4, androidx.compose.foundation.lazy.LazyListLayoutInfo lazyListLayoutInfo, kotlinx.coroutines.CoroutineScope coroutineScope, final androidx.compose.runtime.MutableState<kotlin.Unit> mutableState, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>, ? extends androidx.compose.ui.layout.MeasureResult> function3) {
        int i9;
        int i10;
        int i11;
        int iMax;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem;
        int i16;
        java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> list3;
        int i17;
        int i18;
        if (i3 < 0) {
            throw new java.lang.IllegalArgumentException("invalid beforeContentPadding".toString());
        }
        if (i4 < 0) {
            throw new java.lang.IllegalArgumentException("invalid afterContentPadding".toString());
        }
        if (i <= 0) {
            int iM5753getMinWidthimpl = androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j);
            int iM5752getMinHeightimpl = androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(j);
            lazyListItemAnimator.onMeasured(0, iM5753getMinWidthimpl, iM5752getMinHeightimpl, new java.util.ArrayList(), lazyListMeasuredItemProvider, z, z4, z3, coroutineScope);
            return new androidx.compose.foundation.lazy.LazyListMeasureResult(null, 0, false, 0.0f, function3.invoke(java.lang.Integer.valueOf(iM5753getMinWidthimpl), java.lang.Integer.valueOf(iM5752getMinHeightimpl), new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return kotlin.Unit.INSTANCE;
                }
            }), 0.0f, false, kotlin.collections.CollectionsKt.emptyList(), -i3, i2 + i4, 0, z2, z ? androidx.compose.foundation.gestures.Orientation.Vertical : androidx.compose.foundation.gestures.Orientation.Horizontal, i4, i5);
        }
        int i19 = 0;
        int i20 = i6;
        if (i20 >= i) {
            i20 = i - 1;
            i9 = 0;
        } else {
            i9 = i7;
        }
        int iRoundToInt = kotlin.math.MathKt.roundToInt(f);
        int i21 = i9 - iRoundToInt;
        if (i20 == 0 && i21 < 0) {
            iRoundToInt += i21;
            i21 = 0;
        }
        kotlin.collections.ArrayDeque arrayDeque = new kotlin.collections.ArrayDeque();
        int i22 = -i3;
        int i23 = (i5 < 0 ? i5 : 0) + i22;
        int sizeWithSpacings = i21 + i23;
        int iMax2 = 0;
        while (sizeWithSpacings < 0 && i20 > 0) {
            i20--;
            int i24 = i22;
            androidx.compose.foundation.lazy.LazyListMeasuredItem andMeasure = lazyListMeasuredItemProvider.getAndMeasure(i20);
            arrayDeque.add(i19, andMeasure);
            iMax2 = java.lang.Math.max(iMax2, andMeasure.getCrossAxisSize());
            sizeWithSpacings += andMeasure.getSizeWithSpacings();
            i22 = i24;
            i19 = 0;
        }
        int i25 = i22;
        if (sizeWithSpacings < i23) {
            iRoundToInt += sizeWithSpacings;
            sizeWithSpacings = i23;
        }
        int i26 = sizeWithSpacings - i23;
        int i27 = i2 + i4;
        int i28 = i20;
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(i27, 0);
        int i29 = i28;
        int i30 = iMax2;
        int sizeWithSpacings2 = -i26;
        int i31 = 0;
        boolean z5 = false;
        while (i31 < arrayDeque.size()) {
            if (sizeWithSpacings2 >= iCoerceAtLeast) {
                arrayDeque.remove(i31);
                z5 = true;
            } else {
                i29++;
                sizeWithSpacings2 += ((androidx.compose.foundation.lazy.LazyListMeasuredItem) arrayDeque.get(i31)).getSizeWithSpacings();
                i31++;
            }
        }
        int sizeWithSpacings3 = i26;
        int sizeWithSpacings4 = sizeWithSpacings2;
        boolean z6 = z5;
        int i32 = i29;
        int iMax3 = i30;
        while (i32 < i && (sizeWithSpacings4 < iCoerceAtLeast || sizeWithSpacings4 <= 0 || arrayDeque.isEmpty())) {
            int i33 = iCoerceAtLeast;
            androidx.compose.foundation.lazy.LazyListMeasuredItem andMeasure2 = lazyListMeasuredItemProvider.getAndMeasure(i32);
            sizeWithSpacings4 += andMeasure2.getSizeWithSpacings();
            if (sizeWithSpacings4 <= i23) {
                i17 = i23;
                if (i32 != i - 1) {
                    i18 = i32 + 1;
                    sizeWithSpacings3 -= andMeasure2.getSizeWithSpacings();
                    z6 = true;
                }
                i32++;
                iCoerceAtLeast = i33;
                i28 = i18;
                i23 = i17;
            } else {
                i17 = i23;
            }
            iMax3 = java.lang.Math.max(iMax3, andMeasure2.getCrossAxisSize());
            arrayDeque.add(andMeasure2);
            i18 = i28;
            i32++;
            iCoerceAtLeast = i33;
            i28 = i18;
            i23 = i17;
        }
        if (sizeWithSpacings4 < i2) {
            int i34 = i2 - sizeWithSpacings4;
            sizeWithSpacings3 -= i34;
            int i35 = sizeWithSpacings4 + i34;
            iMax = iMax3;
            i14 = i28;
            while (sizeWithSpacings3 < i3 && i14 > 0) {
                i14--;
                int i36 = i27;
                androidx.compose.foundation.lazy.LazyListMeasuredItem andMeasure3 = lazyListMeasuredItemProvider.getAndMeasure(i14);
                arrayDeque.add(0, andMeasure3);
                iMax = java.lang.Math.max(iMax, andMeasure3.getCrossAxisSize());
                sizeWithSpacings3 += andMeasure3.getSizeWithSpacings();
                i27 = i36;
                i32 = i32;
            }
            i10 = i27;
            i11 = i32;
            i12 = i34 + iRoundToInt;
            if (sizeWithSpacings3 < 0) {
                i12 += sizeWithSpacings3;
                i13 = i35 + sizeWithSpacings3;
                sizeWithSpacings3 = 0;
            } else {
                i13 = i35;
            }
        } else {
            i10 = i27;
            i11 = i32;
            iMax = iMax3;
            i12 = iRoundToInt;
            i13 = sizeWithSpacings4;
            i14 = i28;
        }
        float f2 = (kotlin.math.MathKt.getSign(kotlin.math.MathKt.roundToInt(f)) != kotlin.math.MathKt.getSign(i12) || java.lang.Math.abs(kotlin.math.MathKt.roundToInt(f)) < java.lang.Math.abs(i12)) ? f : i12;
        float f3 = f - f2;
        float f4 = (!z4 || i12 <= iRoundToInt || f3 > 0.0f) ? 0.0f : (i12 - iRoundToInt) + f3;
        if (sizeWithSpacings3 < 0) {
            throw new java.lang.IllegalArgumentException("negative currentFirstItemScrollOffset".toString());
        }
        int i37 = -sizeWithSpacings3;
        androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem2 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) arrayDeque.first();
        if (i3 > 0 || i5 < 0) {
            int size = arrayDeque.size();
            androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem3 = lazyListMeasuredItem2;
            int i38 = sizeWithSpacings3;
            int i39 = 0;
            while (true) {
                if (i39 < size) {
                    int i40 = size;
                    int sizeWithSpacings5 = ((androidx.compose.foundation.lazy.LazyListMeasuredItem) arrayDeque.get(i39)).getSizeWithSpacings();
                    if (i38 != 0 && sizeWithSpacings5 <= i38) {
                        i15 = iMax;
                        if (i39 == kotlin.collections.CollectionsKt.getLastIndex(arrayDeque)) {
                            break;
                        }
                        i38 -= sizeWithSpacings5;
                        i39++;
                        lazyListMeasuredItem3 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) arrayDeque.get(i39);
                        iMax = i15;
                        size = i40;
                    }
                }
                i15 = iMax;
                break;
            }
            lazyListMeasuredItem = lazyListMeasuredItem3;
            i16 = i38;
        } else {
            i15 = iMax;
            i16 = sizeWithSpacings3;
            lazyListMeasuredItem = lazyListMeasuredItem2;
        }
        java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> listCreateItemsBeforeList = createItemsBeforeList(i14, lazyListMeasuredItemProvider, i8, list2);
        int iMax4 = i15;
        int i41 = 0;
        for (int size2 = listCreateItemsBeforeList.size(); i41 < size2; size2 = size2) {
            iMax4 = java.lang.Math.max(iMax4, listCreateItemsBeforeList.get(i41).getCrossAxisSize());
            i41++;
        }
        kotlin.collections.ArrayDeque arrayDeque2 = arrayDeque;
        int i42 = iMax4;
        androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem4 = lazyListMeasuredItem;
        int i43 = i10;
        float f5 = f2;
        java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> listCreateItemsAfterList = createItemsAfterList(arrayDeque2, lazyListMeasuredItemProvider, i, i8, list2, f2, z4, lazyListLayoutInfo);
        int size3 = listCreateItemsAfterList.size();
        int iMax5 = i42;
        for (int i44 = 0; i44 < size3; i44++) {
            iMax5 = java.lang.Math.max(iMax5, listCreateItemsAfterList.get(i44).getCrossAxisSize());
        }
        boolean z7 = kotlin.jvm.internal.Intrinsics.areEqual(lazyListMeasuredItem4, arrayDeque.first()) && listCreateItemsBeforeList.isEmpty() && listCreateItemsAfterList.isEmpty();
        int iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, z ? iMax5 : i13);
        if (z) {
            iMax5 = i13;
        }
        int iM5764constrainHeightK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, iMax5);
        int i45 = i13;
        int i46 = i11;
        final java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> listCalculateItemsOffsets = calculateItemsOffsets(arrayDeque2, listCreateItemsBeforeList, listCreateItemsAfterList, iM5765constrainWidthK40F9xA, iM5764constrainHeightK40F9xA, i45, i2, i37, z, vertical, horizontal, z2, density);
        lazyListItemAnimator.onMeasured((int) f5, iM5765constrainWidthK40F9xA, iM5764constrainHeightK40F9xA, listCalculateItemsOffsets, lazyListMeasuredItemProvider, z, z4, z3, coroutineScope);
        final androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItemFindOrComposeLazyListHeader = list.isEmpty() ^ true ? androidx.compose.foundation.lazy.LazyListHeadersKt.findOrComposeLazyListHeader(listCalculateItemsOffsets, lazyListMeasuredItemProvider, list, i3, iM5765constrainWidthK40F9xA, iM5764constrainHeightK40F9xA) : null;
        boolean z8 = i46 < i || i45 > i2;
        androidx.compose.ui.layout.MeasureResult measureResultInvoke = function3.invoke(java.lang.Integer.valueOf(iM5765constrainWidthK40F9xA), java.lang.Integer.valueOf(iM5764constrainHeightK40F9xA), new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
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
                java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> list4 = listCalculateItemsOffsets;
                androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem5 = lazyListMeasuredItemFindOrComposeLazyListHeader;
                boolean z9 = z4;
                int size4 = list4.size();
                for (int i47 = 0; i47 < size4; i47++) {
                    androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem6 = list4.get(i47);
                    if (lazyListMeasuredItem6 != lazyListMeasuredItem5) {
                        lazyListMeasuredItem6.place(placementScope, z9);
                    }
                }
                androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem7 = lazyListMeasuredItemFindOrComposeLazyListHeader;
                if (lazyListMeasuredItem7 != null) {
                    lazyListMeasuredItem7.place(placementScope, z4);
                }
                androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m794attachToScopeimpl(mutableState);
            }
        });
        if (z7) {
            list3 = listCalculateItemsOffsets;
        } else {
            java.util.ArrayList arrayList = new java.util.ArrayList(listCalculateItemsOffsets.size());
            int size4 = listCalculateItemsOffsets.size();
            for (int i47 = 0; i47 < size4; i47++) {
                androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem5 = listCalculateItemsOffsets.get(i47);
                androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem6 = lazyListMeasuredItem5;
                if ((lazyListMeasuredItem6.getIndex() >= ((androidx.compose.foundation.lazy.LazyListMeasuredItem) arrayDeque.first()).getIndex() && lazyListMeasuredItem6.getIndex() <= ((androidx.compose.foundation.lazy.LazyListMeasuredItem) arrayDeque.last()).getIndex()) || lazyListMeasuredItem6 == lazyListMeasuredItemFindOrComposeLazyListHeader) {
                    arrayList.add(lazyListMeasuredItem5);
                }
            }
            list3 = arrayList;
        }
        return new androidx.compose.foundation.lazy.LazyListMeasureResult(lazyListMeasuredItem4, i16, z8, f5, measureResultInvoke, f4, z6, list3, i25, i43, i, z2, z ? androidx.compose.foundation.gestures.Orientation.Vertical : androidx.compose.foundation.gestures.Orientation.Horizontal, i4, i5);
    }

    private static final java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> createItemsAfterList(java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> list, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i, int i2, java.util.List<java.lang.Integer> list2, float f, boolean z, androidx.compose.foundation.lazy.LazyListLayoutInfo lazyListLayoutInfo) {
        androidx.compose.foundation.lazy.LazyListItemInfo lazyListItemInfo;
        androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem;
        androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem2;
        int sizeWithSpacings;
        androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem3;
        int index;
        int iMin;
        androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem4;
        androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem5;
        int i3 = i - 1;
        int iMin2 = java.lang.Math.min(((androidx.compose.foundation.lazy.LazyListMeasuredItem) kotlin.collections.CollectionsKt.last((java.util.List) list)).getIndex() + i2, i3);
        int index2 = ((androidx.compose.foundation.lazy.LazyListMeasuredItem) kotlin.collections.CollectionsKt.last((java.util.List) list)).getIndex() + 1;
        java.util.ArrayList arrayList = null;
        if (index2 <= iMin2) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(index2));
                if (index2 == iMin2) {
                    break;
                }
                index2++;
            }
        }
        if (z && lazyListLayoutInfo != null && (!lazyListLayoutInfo.getVisibleItemsInfo().isEmpty())) {
            java.util.List<androidx.compose.foundation.lazy.LazyListItemInfo> visibleItemsInfo = lazyListLayoutInfo.getVisibleItemsInfo();
            int size = visibleItemsInfo.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    lazyListItemInfo = null;
                    break;
                }
                if (visibleItemsInfo.get(size).getIndex() > iMin2 && (size == 0 || visibleItemsInfo.get(size - 1).getIndex() <= iMin2)) {
                    lazyListItemInfo = visibleItemsInfo.get(size);
                    break;
                }
            }
            androidx.compose.foundation.lazy.LazyListItemInfo lazyListItemInfo2 = (androidx.compose.foundation.lazy.LazyListItemInfo) kotlin.collections.CollectionsKt.last((java.util.List) lazyListLayoutInfo.getVisibleItemsInfo());
            if (lazyListItemInfo != null && (index = lazyListItemInfo.getIndex()) <= (iMin = java.lang.Math.min(lazyListItemInfo2.getIndex(), i3))) {
                while (true) {
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size2) {
                                lazyListMeasuredItem5 = null;
                                break;
                            }
                            lazyListMeasuredItem5 = arrayList.get(i4);
                            if (lazyListMeasuredItem5.getIndex() == index) {
                                break;
                            }
                            i4++;
                        }
                        lazyListMeasuredItem4 = lazyListMeasuredItem5;
                    } else {
                        lazyListMeasuredItem4 = null;
                    }
                    if (lazyListMeasuredItem4 == null) {
                        if (arrayList == null) {
                            arrayList = new java.util.ArrayList();
                        }
                        arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(index));
                    }
                    if (index == iMin) {
                        break;
                    }
                    index++;
                }
            }
            float viewportEndOffset = ((lazyListLayoutInfo.getViewportEndOffset() - lazyListItemInfo2.getOffset()) - lazyListItemInfo2.getSize()) - f;
            if (viewportEndOffset > 0.0f) {
                int index3 = lazyListItemInfo2.getIndex() + 1;
                int i5 = 0;
                while (index3 < i && i5 < viewportEndOffset) {
                    if (index3 <= iMin2) {
                        int size3 = list.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size3) {
                                lazyListMeasuredItem3 = null;
                                break;
                            }
                            lazyListMeasuredItem3 = list.get(i6);
                            if (lazyListMeasuredItem3.getIndex() == index3) {
                                break;
                            }
                            i6++;
                        }
                        lazyListMeasuredItem = lazyListMeasuredItem3;
                    } else if (arrayList != null) {
                        int size4 = arrayList.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size4) {
                                lazyListMeasuredItem2 = null;
                                break;
                            }
                            lazyListMeasuredItem2 = arrayList.get(i7);
                            if (lazyListMeasuredItem2.getIndex() == index3) {
                                break;
                            }
                            i7++;
                        }
                        lazyListMeasuredItem = lazyListMeasuredItem2;
                    } else {
                        lazyListMeasuredItem = null;
                    }
                    if (lazyListMeasuredItem != null) {
                        index3++;
                        sizeWithSpacings = lazyListMeasuredItem.getSizeWithSpacings();
                    } else {
                        if (arrayList == null) {
                            arrayList = new java.util.ArrayList();
                        }
                        arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(index3));
                        index3++;
                        sizeWithSpacings = ((androidx.compose.foundation.lazy.LazyListMeasuredItem) kotlin.collections.CollectionsKt.last((java.util.List) arrayList)).getSizeWithSpacings();
                    }
                    i5 += sizeWithSpacings;
                }
            }
        }
        if (arrayList != null && ((androidx.compose.foundation.lazy.LazyListMeasuredItem) kotlin.collections.CollectionsKt.last((java.util.List) arrayList)).getIndex() > iMin2) {
            iMin2 = ((androidx.compose.foundation.lazy.LazyListMeasuredItem) kotlin.collections.CollectionsKt.last((java.util.List) arrayList)).getIndex();
        }
        int size5 = list2.size();
        for (int i8 = 0; i8 < size5; i8++) {
            int iIntValue = list2.get(i8).intValue();
            if (iIntValue > iMin2) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(iIntValue));
            }
        }
        return arrayList == null ? kotlin.collections.CollectionsKt.emptyList() : arrayList;
    }

    private static final java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> createItemsBeforeList(int i, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i2, java.util.List<java.lang.Integer> list) {
        int iMax = java.lang.Math.max(0, i - i2);
        int i3 = i - 1;
        java.util.ArrayList arrayList = null;
        if (iMax <= i3) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(i3));
                if (i3 == iMax) {
                    break;
                }
                i3--;
            }
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i4 = size - 1;
                int iIntValue = list.get(size).intValue();
                if (iIntValue < iMax) {
                    if (arrayList == null) {
                        arrayList = new java.util.ArrayList();
                    }
                    arrayList.add(lazyListMeasuredItemProvider.getAndMeasure(iIntValue));
                }
                if (i4 < 0) {
                    break;
                }
                size = i4;
            }
        }
        return arrayList == null ? kotlin.collections.CollectionsKt.emptyList() : arrayList;
    }

    private static final java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> calculateItemsOffsets(java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> list, java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> list2, java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> list3, int i, int i2, int i3, int i4, int i5, boolean z, androidx.compose.foundation.layout.Arrangement.Vertical vertical, androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, boolean z2, androidx.compose.ui.unit.Density density) {
        int i6 = z ? i2 : i;
        boolean z3 = i3 < java.lang.Math.min(i6, i4);
        if (z3 && i5 != 0) {
            throw new java.lang.IllegalStateException("non-zero itemsScrollOffset".toString());
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size() + list2.size() + list3.size());
        if (z3) {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new java.lang.IllegalArgumentException("no extra items".toString());
            }
            int size = list.size();
            int[] iArr = new int[size];
            for (int i7 = 0; i7 < size; i7++) {
                iArr[i7] = list.get(calculateItemsOffsets$reverseAware(i7, z2, size)).getSize();
            }
            int[] iArr2 = new int[size];
            for (int i8 = 0; i8 < size; i8++) {
                iArr2[i8] = 0;
            }
            if (z) {
                if (vertical == null) {
                    throw new java.lang.IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
                }
                vertical.arrange(density, i6, iArr, iArr2);
            } else {
                if (horizontal == null) {
                    throw new java.lang.IllegalArgumentException("null horizontalArrangement when isVertical == false".toString());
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
                    int size2 = iArr2[first];
                    androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem = list.get(calculateItemsOffsets$reverseAware(first, z2, size));
                    if (z2) {
                        size2 = (i6 - size2) - lazyListMeasuredItem.getSize();
                    }
                    lazyListMeasuredItem.position(size2, i, i2);
                    arrayList.add(lazyListMeasuredItem);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list2.size();
            int sizeWithSpacings = i5;
            for (int i9 = 0; i9 < size3; i9++) {
                androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem2 = list2.get(i9);
                sizeWithSpacings -= lazyListMeasuredItem2.getSizeWithSpacings();
                lazyListMeasuredItem2.position(sizeWithSpacings, i, i2);
                arrayList.add(lazyListMeasuredItem2);
            }
            int size4 = list.size();
            int sizeWithSpacings2 = i5;
            for (int i10 = 0; i10 < size4; i10++) {
                androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem3 = list.get(i10);
                lazyListMeasuredItem3.position(sizeWithSpacings2, i, i2);
                arrayList.add(lazyListMeasuredItem3);
                sizeWithSpacings2 += lazyListMeasuredItem3.getSizeWithSpacings();
            }
            int size5 = list3.size();
            for (int i11 = 0; i11 < size5; i11++) {
                androidx.compose.foundation.lazy.LazyListMeasuredItem lazyListMeasuredItem4 = list3.get(i11);
                lazyListMeasuredItem4.position(sizeWithSpacings2, i, i2);
                arrayList.add(lazyListMeasuredItem4);
                sizeWithSpacings2 += lazyListMeasuredItem4.getSizeWithSpacings();
            }
        }
        return arrayList;
    }
}
