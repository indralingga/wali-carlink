package androidx.compose.foundation.pager;

/* JADX INFO: compiled from: PagerMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0082\b\u001a\u0099\u0001\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\b\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005H\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u0014\u0010%\u001a\u00020\u0017*\u00020\u00102\u0006\u0010&\u001a\u00020\u0017H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, d2 = {"DEBUG", "", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "rememberPagerMeasurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "itemProviderLambda", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "state", "Landroidx/compose/foundation/pager/PagerState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "beyondBoundsPageCount", "", "pageSpacing", "Landroidx/compose/ui/unit/Dp;", "pageSize", "Landroidx/compose/foundation/pager/PageSize;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "snapPositionInLayout", "Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "pageCount", "rememberPagerMeasurePolicy-121YqSk", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/gestures/Orientation;IFLandroidx/compose/foundation/pager/PageSize;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function2;", "calculateCurrentPageLayoutOffset", "pageSizeWithSpacing", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerMeasurePolicyKt {
    private static final boolean DEBUG = false;

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> function0) {
    }

    /* JADX INFO: renamed from: rememberPagerMeasurePolicy-121YqSk, reason: not valid java name */
    public static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> m859rememberPagerMeasurePolicy121YqSk(final kotlin.jvm.functions.Function0<androidx.compose.foundation.pager.PagerLazyLayoutItemProvider> function0, final androidx.compose.foundation.pager.PagerState pagerState, final androidx.compose.foundation.layout.PaddingValues paddingValues, final boolean z, final androidx.compose.foundation.gestures.Orientation orientation, final int i, final float f, final androidx.compose.foundation.pager.PageSize pageSize, final androidx.compose.ui.Alignment.Horizontal horizontal, final androidx.compose.ui.Alignment.Vertical vertical, final androidx.compose.foundation.gestures.snapping.SnapPositionInLayout snapPositionInLayout, final kotlin.jvm.functions.Function0<java.lang.Integer> function1, androidx.compose.runtime.Composer composer, int i2, int i3) {
        composer.startReplaceableGroup(-1615726010);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberPagerMeasurePolicy)P(3,10,1,8,4!1,7:c#ui.unit.Dp,6!1,11,9)56@2324L5682:PagerMeasurePolicy.kt#g6yjnt");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1615726010, i2, i3, "androidx.compose.foundation.pager.rememberPagerMeasurePolicy (PagerMeasurePolicy.kt:56)");
        }
        java.lang.Object[] objArr = {pagerState, paddingValues, java.lang.Boolean.valueOf(z), orientation, horizontal, vertical, androidx.compose.ui.unit.Dp.m5793boximpl(f), pageSize, snapPositionInLayout, function1};
        composer.startReplaceableGroup(-568225417);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = false;
        for (int i4 = 0; i4 < 10; i4++) {
            zChanged |= composer.changed(objArr[i4]);
        }
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.pager.PagerMeasureResult>() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ androidx.compose.foundation.pager.PagerMeasureResult invoke(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints constraints) {
                    return m860invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final androidx.compose.foundation.pager.PagerMeasureResult m860invoke0kLqBqw(final androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, final long j) {
                    int i5;
                    int i6;
                    int i7;
                    int iM5751getMaxWidthimpl;
                    long jIntOffset;
                    boolean z2 = orientation == androidx.compose.foundation.gestures.Orientation.Vertical;
                    androidx.compose.foundation.CheckScrollableContainerConstraintsKt.m302checkScrollableContainerConstraintsK40F9xA(j, z2 ? androidx.compose.foundation.gestures.Orientation.Vertical : androidx.compose.foundation.gestures.Orientation.Horizontal);
                    if (z2) {
                        i5 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.mo577calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection()));
                    } else {
                        i5 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    }
                    if (z2) {
                        i6 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.mo578calculateRightPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection()));
                    } else {
                        i6 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    }
                    int i8 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.getTop());
                    int i9 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.getBottom());
                    final int i10 = i8 + i9;
                    final int i11 = i5 + i6;
                    int i12 = z2 ? i10 : i11;
                    if (z2 && !z) {
                        i7 = i8;
                    } else if (z2 && z) {
                        i7 = i9;
                    } else {
                        i7 = (z2 || z) ? i6 : i5;
                    }
                    int i13 = i12 - i7;
                    long jM5767offsetNN6EwU = androidx.compose.ui.unit.ConstraintsKt.m5767offsetNN6EwU(j, -i11, -i10);
                    androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                    pagerState.setDensity$foundation_release(lazyLayoutMeasureScope2);
                    int i14 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(f);
                    if (z2) {
                        iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j) - i10;
                    } else {
                        iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j) - i11;
                    }
                    if (!z || iM5751getMaxWidthimpl > 0) {
                        jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(i5, i8);
                    } else {
                        if (!z2) {
                            i5 += iM5751getMaxWidthimpl;
                        }
                        if (z2) {
                            i8 += iM5751getMaxWidthimpl;
                        }
                        jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(i5, i8);
                    }
                    long j2 = jIntOffset;
                    int iCalculateMainAxisPageSize = pageSize.calculateMainAxisPageSize(lazyLayoutMeasureScope2, iM5751getMaxWidthimpl, i14);
                    pagerState.m864setPremeasureConstraintsBRTryo0$foundation_release(androidx.compose.ui.unit.ConstraintsKt.Constraints$default(0, orientation == androidx.compose.foundation.gestures.Orientation.Vertical ? androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(jM5767offsetNN6EwU) : iCalculateMainAxisPageSize, 0, orientation != androidx.compose.foundation.gestures.Orientation.Vertical ? androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(jM5767offsetNN6EwU) : iCalculateMainAxisPageSize, 5, null));
                    androidx.compose.foundation.pager.PagerLazyLayoutItemProvider pagerLazyLayoutItemProviderInvoke = function0.invoke();
                    int i15 = iCalculateMainAxisPageSize + i14;
                    androidx.compose.runtime.snapshots.Snapshot.Companion companion = androidx.compose.runtime.snapshots.Snapshot.INSTANCE;
                    androidx.compose.foundation.pager.PagerState pagerState2 = pagerState;
                    androidx.compose.runtime.snapshots.Snapshot snapshotCreateNonObservableSnapshot = companion.createNonObservableSnapshot();
                    try {
                        androidx.compose.runtime.snapshots.Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
                        try {
                            int iMatchScrollPositionWithKey$foundation_release = pagerState2.matchScrollPositionWithKey$foundation_release(pagerLazyLayoutItemProviderInvoke, pagerState2.getCurrentPage());
                            int iCalculateCurrentPageLayoutOffset = androidx.compose.foundation.pager.PagerMeasurePolicyKt.calculateCurrentPageLayoutOffset(pagerState2, i15);
                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                            snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                            snapshotCreateNonObservableSnapshot.dispose();
                            int i16 = iM5751getMaxWidthimpl;
                            androidx.compose.foundation.pager.PagerMeasureResult pagerMeasureResultM858measurePager_JDW0YA = androidx.compose.foundation.pager.PagerMeasureKt.m858measurePager_JDW0YA(lazyLayoutMeasureScope, function1.invoke().intValue(), pagerLazyLayoutItemProviderInvoke, i16, i7, i13, i14, iMatchScrollPositionWithKey$foundation_release, iCalculateCurrentPageLayoutOffset, jM5767offsetNN6EwU, orientation, vertical, horizontal, z, j2, iCalculateMainAxisPageSize, i, androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(pagerLazyLayoutItemProviderInvoke, pagerState.getPinnedPages(), pagerState.getBeyondBoundsInfo()), snapPositionInLayout, pagerState.m861getPlacementScopeInvalidatorzYiylxw$foundation_release(), new kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.Integer, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? extends kotlin.Unit>, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.foundation.pager.PagerMeasurePolicyKt$rememberPagerMeasurePolicy$1$1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(java.lang.Integer num, java.lang.Integer num2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? extends kotlin.Unit> function2) {
                                    return invoke(num.intValue(), num2.intValue(), (kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>) function2);
                                }

                                public final androidx.compose.ui.layout.MeasureResult invoke(int i17, int i18, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> function2) {
                                    return lazyLayoutMeasureScope.layout(androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, i17 + i11), androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, i18 + i10), kotlin.collections.MapsKt.emptyMap(), function2);
                                }
                            });
                            androidx.compose.foundation.pager.PagerState.applyMeasureResult$foundation_release$default(pagerState, pagerMeasureResultM858measurePager_JDW0YA, false, 2, null);
                            return pagerMeasureResultM858measurePager_JDW0YA;
                        } catch (java.lang.Throwable th) {
                            snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                            throw th;
                        }
                    } catch (java.lang.Throwable th2) {
                        snapshotCreateNonObservableSnapshot.dispose();
                        throw th2;
                    }
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2 = (kotlin.jvm.functions.Function2) objRememberedValue;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return function2;
    }

    public static final int calculateCurrentPageLayoutOffset(androidx.compose.foundation.pager.PagerState pagerState, int i) {
        androidx.compose.foundation.pager.PageInfo pageInfo;
        java.util.List<androidx.compose.foundation.pager.PageInfo> visiblePagesInfo = pagerState.getLayoutInfo().getVisiblePagesInfo();
        int size = visiblePagesInfo.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                pageInfo = null;
                break;
            }
            pageInfo = visiblePagesInfo.get(i2);
            if (pageInfo.getIndex() == pagerState.getCurrentPage()) {
                break;
            }
            i2++;
        }
        androidx.compose.foundation.pager.PageInfo pageInfo2 = pageInfo;
        int offset = pageInfo2 != null ? pageInfo2.getOffset() : 0;
        return -kotlin.math.MathKt.roundToInt(((pagerState.getCurrentPageOffsetFraction() - (i == 0 ? pagerState.getCurrentPageOffsetFraction() : (-offset) / i)) * i) - offset);
    }
}
