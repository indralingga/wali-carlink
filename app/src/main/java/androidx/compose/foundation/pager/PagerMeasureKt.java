package androidx.compose.foundation.pager;

/* JADX INFO: compiled from: PagerMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000¨\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a@\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002\u001aH\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0002\u001a@\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0002\u001a\u0017\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0082\b\u001a\u008c\u0001\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u001f*\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH\u0002\u001aj\u0010\u0015\u001a\u00020\u0006*\u00020 2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010)\u001a\u00020*2\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020<2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001aé\u0001\u0010?\u001a\u00020@*\u00020 2\u0006\u0010A\u001a\u00020\b2\u0006\u00103\u001a\u0002042\u0006\u0010B\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010.\u001a\u00020\b2\u0006\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u0002022\u0006\u0010)\u001a\u00020*2\b\u00109\u001a\u0004\u0018\u00010:2\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010+\u001a\u00020\u00012\u0006\u00105\u001a\u0002062\u0006\u0010/\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020G2/\u0010H\u001a+\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\u001a0\u0016¢\u0006\u0002\bK\u0012\u0004\u0012\u00020L0IH\u0000ø\u0001\u0000¢\u0006\u0004\bM\u0010N\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006O"}, d2 = {"DEBUG", "", "MaxPageOffset", "", "MinPageOffset", "calculateNewCurrentPage", "Landroidx/compose/foundation/pager/MeasuredPage;", "viewportSize", "", "visiblePagesInfo", "", "beforeContentPadding", "afterContentPadding", "itemSize", "snapPositionInLayout", "Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "createPagesAfterList", "currentLastPage", "pagesCount", "beyondBoundsPageCount", "pinnedPages", "getAndMeasure", "Lkotlin/Function1;", "createPagesBeforeList", "currentFirstPage", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "calculatePagesOffsets", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "reverseLayout", "density", "Landroidx/compose/ui/unit/Density;", "spaceBetweenPages", "pageAvailableSize", "index", "childConstraints", "Landroidx/compose/ui/unit/Constraints;", "pagerItemProvider", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "visualPageOffset", "Landroidx/compose/ui/unit/IntOffset;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getAndMeasure-SGf7dI0", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJLandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;JLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZI)Landroidx/compose/foundation/pager/MeasuredPage;", "measurePager", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "pageCount", "mainAxisAvailableSize", "currentPage", "currentPageOffset", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "placementScopeInvalidator", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "layout", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "measurePager-_JDW0YA", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;ILandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;IIIIIIJLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/Alignment$Horizontal;ZJIILjava/util/List;Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/pager/PagerMeasureResult;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerMeasureKt {
    private static final boolean DEBUG = false;
    public static final float MaxPageOffset = 0.5f;
    public static final float MinPageOffset = -0.5f;

    private static final int calculatePagesOffsets$reverseAware(int i, boolean z, int i2) {
        return !z ? i : (i2 - i) - 1;
    }

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> function0) {
    }

    /* JADX INFO: renamed from: measurePager-_JDW0YA, reason: not valid java name */
    public static final androidx.compose.foundation.pager.PagerMeasureResult m858measurePager_JDW0YA(final androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, final androidx.compose.foundation.pager.PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, long j, final androidx.compose.foundation.gestures.Orientation orientation, final androidx.compose.ui.Alignment.Vertical vertical, final androidx.compose.ui.Alignment.Horizontal horizontal, final boolean z, final long j2, final int i8, int i9, java.util.List<java.lang.Integer> list, androidx.compose.foundation.gestures.snapping.SnapPositionInLayout snapPositionInLayout, final androidx.compose.runtime.MutableState<kotlin.Unit> mutableState, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>, ? extends androidx.compose.ui.layout.MeasureResult> function3) {
        int i10;
        int i11;
        int i12;
        java.util.List<androidx.compose.foundation.pager.MeasuredPage> list2;
        int i13;
        if (i3 < 0) {
            throw new java.lang.IllegalArgumentException("negative beforeContentPadding".toString());
        }
        if (i4 < 0) {
            throw new java.lang.IllegalArgumentException("negative afterContentPadding".toString());
        }
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(i8 + i5, 0);
        if (i <= 0) {
            return new androidx.compose.foundation.pager.PagerMeasureResult(kotlin.collections.CollectionsKt.emptyList(), i8, i5, i4, orientation, -i3, i2 + i4, false, i9, null, null, 0.0f, 0, false, function3.invoke(java.lang.Integer.valueOf(androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j)), java.lang.Integer.valueOf(androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(j)), new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$4
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return kotlin.Unit.INSTANCE;
                }
            }), false);
        }
        final long jConstraints$default = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(0, orientation == androidx.compose.foundation.gestures.Orientation.Vertical ? androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j) : i8, 0, orientation != androidx.compose.foundation.gestures.Orientation.Vertical ? androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j) : i8, 5, null);
        int i14 = i6;
        int i15 = i7;
        while (i14 > 0 && i15 > 0) {
            i14--;
            i15 -= iCoerceAtLeast;
        }
        int i16 = i15 * (-1);
        if (i14 >= i) {
            i14 = i - 1;
            i16 = 0;
        }
        kotlin.collections.ArrayDeque arrayDeque = new kotlin.collections.ArrayDeque();
        int i17 = -i3;
        int i18 = i17 + (i5 < 0 ? i5 : 0);
        int iMax = 0;
        int i19 = i16 + i18;
        int i20 = i14;
        while (i19 < 0 && i20 > 0) {
            int i21 = i20 - 1;
            androidx.compose.foundation.pager.MeasuredPage measuredPageM857getAndMeasureSGf7dI0 = m857getAndMeasureSGf7dI0(lazyLayoutMeasureScope, i21, jConstraints$default, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8);
            arrayDeque.add(0, measuredPageM857getAndMeasureSGf7dI0);
            iMax = java.lang.Math.max(iMax, measuredPageM857getAndMeasureSGf7dI0.getCrossAxisSize());
            i19 += iCoerceAtLeast;
            i20 = i21;
        }
        if (i19 < i18) {
            i19 = i18;
        }
        int i22 = i19 - i18;
        int i23 = i2 + i4;
        int i24 = i20;
        int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(i23, 0);
        int i25 = i24;
        boolean z2 = false;
        int i26 = -i22;
        int i27 = 0;
        while (i27 < arrayDeque.size()) {
            if (i26 >= iCoerceAtLeast2) {
                arrayDeque.remove(i27);
                z2 = true;
            } else {
                i25++;
                i26 += iCoerceAtLeast;
                i27++;
            }
        }
        boolean z3 = z2;
        int i28 = i25;
        int i29 = i22;
        while (i28 < i && (i26 < iCoerceAtLeast2 || i26 <= 0 || arrayDeque.isEmpty())) {
            int i30 = iCoerceAtLeast2;
            androidx.compose.foundation.pager.MeasuredPage measuredPageM857getAndMeasureSGf7dI1 = m857getAndMeasureSGf7dI0(lazyLayoutMeasureScope, i28, jConstraints$default, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8);
            int i31 = i - 1;
            i26 += i28 == i31 ? i8 : iCoerceAtLeast;
            if (i26 > i18 || i28 == i31) {
                iMax = java.lang.Math.max(iMax, measuredPageM857getAndMeasureSGf7dI1.getCrossAxisSize());
                arrayDeque.add(measuredPageM857getAndMeasureSGf7dI1);
                i13 = i24;
            } else {
                i13 = i28 + 1;
                i29 -= iCoerceAtLeast;
                z3 = true;
            }
            i28++;
            i24 = i13;
            iCoerceAtLeast2 = i30;
        }
        if (i26 < i2) {
            int i32 = i2 - i26;
            i29 -= i32;
            i26 += i32;
            i10 = i24;
            while (i29 < i3 && i10 > 0) {
                i10--;
                androidx.compose.foundation.pager.MeasuredPage measuredPageM857getAndMeasureSGf7dI2 = m857getAndMeasureSGf7dI0(lazyLayoutMeasureScope, i10, jConstraints$default, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8);
                arrayDeque.add(0, measuredPageM857getAndMeasureSGf7dI2);
                iMax = java.lang.Math.max(iMax, measuredPageM857getAndMeasureSGf7dI2.getCrossAxisSize());
                i29 += iCoerceAtLeast;
            }
            if (i29 < 0) {
                i26 += i29;
                i29 = 0;
            }
        } else {
            i10 = i24;
        }
        int i33 = iMax;
        int i34 = i26;
        if (i29 < 0) {
            throw new java.lang.IllegalArgumentException("invalid currentFirstPageScrollOffset".toString());
        }
        int i35 = -i29;
        androidx.compose.foundation.pager.MeasuredPage measuredPage = (androidx.compose.foundation.pager.MeasuredPage) arrayDeque.first();
        if (i3 > 0 || i5 < 0) {
            int size = arrayDeque.size();
            int i36 = i29;
            int i37 = 0;
            while (true) {
                if (i37 >= size || i36 == 0 || iCoerceAtLeast > i36) {
                    i11 = i35;
                    break;
                }
                i11 = i35;
                if (i37 == kotlin.collections.CollectionsKt.getLastIndex(arrayDeque)) {
                    break;
                }
                i36 -= iCoerceAtLeast;
                i37++;
                measuredPage = (androidx.compose.foundation.pager.MeasuredPage) arrayDeque.get(i37);
                i35 = i11;
            }
            i12 = i36;
        } else {
            i12 = i29;
            i11 = i35;
        }
        androidx.compose.foundation.pager.MeasuredPage measuredPage2 = measuredPage;
        java.util.List<androidx.compose.foundation.pager.MeasuredPage> listCreatePagesBeforeList = createPagesBeforeList(i10, i9, list, new kotlin.jvm.functions.Function1<java.lang.Integer, androidx.compose.foundation.pager.MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesBefore$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ androidx.compose.foundation.pager.MeasuredPage invoke(java.lang.Integer num) {
                return invoke(num.intValue());
            }

            public final androidx.compose.foundation.pager.MeasuredPage invoke(int i38) {
                androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                return androidx.compose.foundation.pager.PagerMeasureKt.m857getAndMeasureSGf7dI0(lazyLayoutMeasureScope2, i38, jConstraints$default, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope2.getLayoutDirection(), z, i8);
            }
        });
        int iMax2 = i33;
        int i38 = 0;
        for (int size2 = listCreatePagesBeforeList.size(); i38 < size2; size2 = size2) {
            iMax2 = java.lang.Math.max(iMax2, listCreatePagesBeforeList.get(i38).getCrossAxisSize());
            i38++;
        }
        java.util.List<androidx.compose.foundation.pager.MeasuredPage> listCreatePagesAfterList = createPagesAfterList(((androidx.compose.foundation.pager.MeasuredPage) arrayDeque.last()).getIndex(), i, i9, list, new kotlin.jvm.functions.Function1<java.lang.Integer, androidx.compose.foundation.pager.MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesAfter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ androidx.compose.foundation.pager.MeasuredPage invoke(java.lang.Integer num) {
                return invoke(num.intValue());
            }

            public final androidx.compose.foundation.pager.MeasuredPage invoke(int i39) {
                androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                return androidx.compose.foundation.pager.PagerMeasureKt.m857getAndMeasureSGf7dI0(lazyLayoutMeasureScope2, i39, jConstraints$default, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope2.getLayoutDirection(), z, i8);
            }
        });
        int size3 = listCreatePagesAfterList.size();
        for (int i39 = 0; i39 < size3; i39++) {
            iMax2 = java.lang.Math.max(iMax2, listCreatePagesAfterList.get(i39).getCrossAxisSize());
        }
        boolean z4 = kotlin.jvm.internal.Intrinsics.areEqual(measuredPage2, arrayDeque.first()) && listCreatePagesBeforeList.isEmpty() && listCreatePagesAfterList.isEmpty();
        int iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, orientation == androidx.compose.foundation.gestures.Orientation.Vertical ? iMax2 : i34);
        if (orientation == androidx.compose.foundation.gestures.Orientation.Vertical) {
            iMax2 = i34;
        }
        int iM5764constrainHeightK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, iMax2);
        int i40 = i28;
        final java.util.List<androidx.compose.foundation.pager.MeasuredPage> listCalculatePagesOffsets = calculatePagesOffsets(lazyLayoutMeasureScope, arrayDeque, listCreatePagesBeforeList, listCreatePagesAfterList, iM5765constrainWidthK40F9xA, iM5764constrainHeightK40F9xA, i34, i2, i11, orientation, z, lazyLayoutMeasureScope, i5, i8);
        if (z4) {
            list2 = listCalculatePagesOffsets;
        } else {
            java.util.ArrayList arrayList = new java.util.ArrayList(listCalculatePagesOffsets.size());
            int size4 = listCalculatePagesOffsets.size();
            for (int i41 = 0; i41 < size4; i41++) {
                androidx.compose.foundation.pager.MeasuredPage measuredPage3 = listCalculatePagesOffsets.get(i41);
                androidx.compose.foundation.pager.MeasuredPage measuredPage4 = measuredPage3;
                if (measuredPage4.getIndex() >= ((androidx.compose.foundation.pager.MeasuredPage) arrayDeque.first()).getIndex() && measuredPage4.getIndex() <= ((androidx.compose.foundation.pager.MeasuredPage) arrayDeque.last()).getIndex()) {
                    arrayList.add(measuredPage3);
                }
            }
            list2 = arrayList;
        }
        androidx.compose.foundation.pager.MeasuredPage measuredPageCalculateNewCurrentPage = calculateNewCurrentPage(orientation == androidx.compose.foundation.gestures.Orientation.Vertical ? iM5764constrainHeightK40F9xA : iM5765constrainWidthK40F9xA, list2, i3, i4, iCoerceAtLeast, snapPositionInLayout);
        return new androidx.compose.foundation.pager.PagerMeasureResult(list2, i8, i5, i4, orientation, i17, i23, z, i9, measuredPage2, measuredPageCalculateNewCurrentPage, r41 == 0 ? 0.0f : kotlin.ranges.RangesKt.coerceIn((-(measuredPageCalculateNewCurrentPage != null ? measuredPageCalculateNewCurrentPage.getOffset() : 0)) / iCoerceAtLeast, -0.5f, 0.5f), i12, i40 < i || i34 > i2, function3.invoke(java.lang.Integer.valueOf(iM5765constrainWidthK40F9xA), java.lang.Integer.valueOf(iM5764constrainHeightK40F9xA), new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$9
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
                java.util.List<androidx.compose.foundation.pager.MeasuredPage> list3 = listCalculatePagesOffsets;
                int size5 = list3.size();
                for (int i42 = 0; i42 < size5; i42++) {
                    list3.get(i42).place(placementScope);
                }
                androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator.m794attachToScopeimpl(mutableState);
            }
        }), z3);
    }

    private static final java.util.List<androidx.compose.foundation.pager.MeasuredPage> createPagesAfterList(int i, int i2, int i3, java.util.List<java.lang.Integer> list, kotlin.jvm.functions.Function1<? super java.lang.Integer, androidx.compose.foundation.pager.MeasuredPage> function1) {
        int iMin = java.lang.Math.min(i3 + i, i2 - 1);
        int i4 = i + 1;
        java.util.ArrayList arrayList = null;
        if (i4 <= iMin) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(function1.invoke(java.lang.Integer.valueOf(i4)));
                if (i4 == iMin) {
                    break;
                }
                i4++;
            }
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            int iIntValue = list.get(i5).intValue();
            if (iMin + 1 <= iIntValue && iIntValue < i2) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(function1.invoke(java.lang.Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? kotlin.collections.CollectionsKt.emptyList() : arrayList;
    }

    private static final java.util.List<androidx.compose.foundation.pager.MeasuredPage> createPagesBeforeList(int i, int i2, java.util.List<java.lang.Integer> list, kotlin.jvm.functions.Function1<? super java.lang.Integer, androidx.compose.foundation.pager.MeasuredPage> function1) {
        int iMax = java.lang.Math.max(0, i - i2);
        int i3 = i - 1;
        java.util.ArrayList arrayList = null;
        if (iMax <= i3) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(function1.invoke(java.lang.Integer.valueOf(i3)));
                if (i3 == iMax) {
                    break;
                }
                i3--;
            }
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            int iIntValue = list.get(i4).intValue();
            if (iIntValue < iMax) {
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList();
                }
                arrayList.add(function1.invoke(java.lang.Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? kotlin.collections.CollectionsKt.emptyList() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getAndMeasure-SGf7dI0, reason: not valid java name */
    public static final androidx.compose.foundation.pager.MeasuredPage m857getAndMeasureSGf7dI0(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, long j, androidx.compose.foundation.pager.PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, long j2, androidx.compose.foundation.gestures.Orientation orientation, androidx.compose.ui.Alignment.Horizontal horizontal, androidx.compose.ui.Alignment.Vertical vertical, androidx.compose.ui.unit.LayoutDirection layoutDirection, boolean z, int i2) {
        return new androidx.compose.foundation.pager.MeasuredPage(i, i2, lazyLayoutMeasureScope.mo790measure0kLqBqw(i, j), j2, pagerLazyLayoutItemProvider.getKey(i), orientation, horizontal, vertical, layoutDirection, z, null);
    }

    private static final java.util.List<androidx.compose.foundation.pager.MeasuredPage> calculatePagesOffsets(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, java.util.List<androidx.compose.foundation.pager.MeasuredPage> list, java.util.List<androidx.compose.foundation.pager.MeasuredPage> list2, java.util.List<androidx.compose.foundation.pager.MeasuredPage> list3, int i, int i2, int i3, int i4, int i5, androidx.compose.foundation.gestures.Orientation orientation, boolean z, androidx.compose.ui.unit.Density density, int i6, int i7) {
        int i8 = i5;
        int i9 = i7 + i6;
        int i10 = orientation == androidx.compose.foundation.gestures.Orientation.Vertical ? i2 : i;
        boolean z2 = i3 < java.lang.Math.min(i10, i4);
        if (z2 && i8 != 0) {
            throw new java.lang.IllegalStateException(("non-zero pagesScrollOffset=" + i8).toString());
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size() + list2.size() + list3.size());
        if (z2) {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                throw new java.lang.IllegalArgumentException("No extra pages".toString());
            }
            int size = list.size();
            int[] iArr = new int[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = i7;
            }
            int[] iArr2 = new int[size];
            for (int i12 = 0; i12 < size; i12++) {
                iArr2[i12] = 0;
            }
            androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM538spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.Absolute.INSTANCE.m538spacedBy0680j_4(lazyLayoutMeasureScope.mo374toDpu2uoSUM(i6));
            if (orientation == androidx.compose.foundation.gestures.Orientation.Vertical) {
                horizontalOrVerticalM538spacedBy0680j_4.arrange(density, i10, iArr, iArr2);
            } else {
                horizontalOrVerticalM538spacedBy0680j_4.arrange(density, i10, iArr, androidx.compose.ui.unit.LayoutDirection.Ltr, iArr2);
            }
            kotlin.ranges.IntRange indices = kotlin.collections.ArraysKt.getIndices(iArr2);
            if (z) {
                indices = kotlin.ranges.RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int size2 = iArr2[first];
                    androidx.compose.foundation.pager.MeasuredPage measuredPage = list.get(calculatePagesOffsets$reverseAware(first, z, size));
                    if (z) {
                        size2 = (i10 - size2) - measuredPage.getSize();
                    }
                    measuredPage.position(size2, i, i2);
                    arrayList.add(measuredPage);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
        } else {
            int size3 = list2.size();
            int i13 = i8;
            for (int i14 = 0; i14 < size3; i14++) {
                androidx.compose.foundation.pager.MeasuredPage measuredPage2 = list2.get(i14);
                i13 -= i9;
                measuredPage2.position(i13, i, i2);
                arrayList.add(measuredPage2);
            }
            int size4 = list.size();
            for (int i15 = 0; i15 < size4; i15++) {
                androidx.compose.foundation.pager.MeasuredPage measuredPage3 = list.get(i15);
                measuredPage3.position(i8, i, i2);
                arrayList.add(measuredPage3);
                i8 += i9;
            }
            int size5 = list3.size();
            for (int i16 = 0; i16 < size5; i16++) {
                androidx.compose.foundation.pager.MeasuredPage measuredPage4 = list3.get(i16);
                measuredPage4.position(i8, i, i2);
                arrayList.add(measuredPage4);
                i8 += i9;
            }
        }
        return arrayList;
    }

    private static final androidx.compose.foundation.pager.MeasuredPage calculateNewCurrentPage(int i, java.util.List<androidx.compose.foundation.pager.MeasuredPage> list, int i2, int i3, int i4, androidx.compose.foundation.gestures.snapping.SnapPositionInLayout snapPositionInLayout) {
        androidx.compose.foundation.pager.MeasuredPage measuredPage;
        if (list.isEmpty()) {
            measuredPage = null;
        } else {
            androidx.compose.foundation.pager.MeasuredPage measuredPage2 = list.get(0);
            androidx.compose.foundation.pager.MeasuredPage measuredPage3 = measuredPage2;
            float f = -java.lang.Math.abs(androidx.compose.foundation.gestures.snapping.SnapPositionInLayoutKt.calculateDistanceToDesiredSnapPosition(i, i2, i3, i4, measuredPage3.getOffset(), measuredPage3.getIndex(), snapPositionInLayout));
            int lastIndex = kotlin.collections.CollectionsKt.getLastIndex(list);
            int i5 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    androidx.compose.foundation.pager.MeasuredPage measuredPage4 = list.get(i5);
                    androidx.compose.foundation.pager.MeasuredPage measuredPage5 = measuredPage4;
                    float f2 = -java.lang.Math.abs(androidx.compose.foundation.gestures.snapping.SnapPositionInLayoutKt.calculateDistanceToDesiredSnapPosition(i, i2, i3, i4, measuredPage5.getOffset(), measuredPage5.getIndex(), snapPositionInLayout));
                    if (java.lang.Float.compare(f, f2) < 0) {
                        measuredPage2 = measuredPage4;
                        f = f2;
                    }
                    if (i5 == lastIndex) {
                        break;
                    }
                    i5++;
                }
            }
            measuredPage = measuredPage2;
        }
        return measuredPage;
    }
}
