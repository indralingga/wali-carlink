package androidx.compose.foundation.lazy.staggeredgrid;

/* JADX INFO: compiled from: LazyStaggeredGridItemPlacementAnimator.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0004J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0002JL\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020\u001bJ\u0010\u0010+\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\u00020\u0013*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemPlacementAnimator;", "", "()V", "firstVisibleIndex", "", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "keyToItemInfoMap", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/foundation/lazy/staggeredgrid/ItemInfo;", "movingAwayKeys", "Landroidx/collection/MutableScatterSet;", "movingAwayToEndBound", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "movingAwayToStartBound", "movingInFromEndBound", "movingInFromStartBound", "hasAnimations", "", "getHasAnimations", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;)Z", "getAnimation", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", "key", "placeableIndex", "initializeAnimation", "", "item", "mainAxisOffset", "itemInfo", "onMeasured", "consumedScroll", "layoutWidth", "layoutHeight", "positionedItems", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "isVertical", "laneCount", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "reset", "startAnimationsIfNeeded", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridItemPlacementAnimator {
    public static final int $stable = 8;
    private int firstVisibleIndex;
    private final androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.staggeredgrid.ItemInfo> keyToItemInfoMap = androidx.collection.ScatterMapKt.mutableScatterMapOf();
    private androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap keyIndexMap = androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap.INSTANCE;
    private final androidx.collection.MutableScatterSet<java.lang.Object> movingAwayKeys = androidx.collection.ScatterSetKt.mutableScatterSetOf();
    private final java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> movingInFromStartBound = new java.util.ArrayList();
    private final java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> movingInFromEndBound = new java.util.ArrayList();
    private final java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> movingAwayToStartBound = new java.util.ArrayList();
    private final java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> movingAwayToEndBound = new java.util.ArrayList();

    public final void reset() {
        this.keyToItemInfoMap.clear();
        this.keyIndexMap = androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap.INSTANCE;
        this.firstVisibleIndex = -1;
    }

    static /* synthetic */ void initializeAnimation$default(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimator lazyStaggeredGridItemPlacementAnimator, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem, int i, androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo2 = lazyStaggeredGridItemPlacementAnimator.keyToItemInfoMap.get(lazyStaggeredGridMeasuredItem.getKey());
            kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo2);
            itemInfo = itemInfo2;
        }
        lazyStaggeredGridItemPlacementAnimator.initializeAnimation(lazyStaggeredGridMeasuredItem, i, itemInfo);
    }

    private final void initializeAnimation(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem item, int mainAxisOffset, androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo) {
        long jM5919copyiSbpLlY$default;
        long jMo816getOffsetnOccac = item.getOffset();
        if (item.getIsVertical()) {
            jM5919copyiSbpLlY$default = androidx.compose.ui.unit.IntOffset.m5919copyiSbpLlY$default(jMo816getOffsetnOccac, 0, mainAxisOffset, 1, null);
        } else {
            jM5919copyiSbpLlY$default = androidx.compose.ui.unit.IntOffset.m5919copyiSbpLlY$default(jMo816getOffsetnOccac, mainAxisOffset, 0, 2, null);
        }
        for (androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation : itemInfo.getAnimations()) {
            if (lazyLayoutAnimation != null) {
                long jMo816getOffsetnOccac2 = item.getOffset();
                long jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(jMo816getOffsetnOccac2) - androidx.compose.ui.unit.IntOffset.m5923getXimpl(jMo816getOffsetnOccac), androidx.compose.ui.unit.IntOffset.m5924getYimpl(jMo816getOffsetnOccac2) - androidx.compose.ui.unit.IntOffset.m5924getYimpl(jMo816getOffsetnOccac));
                lazyLayoutAnimation.m779setRawOffsetgyyYBs(androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(jM5919copyiSbpLlY$default) + androidx.compose.ui.unit.IntOffset.m5923getXimpl(jIntOffset), androidx.compose.ui.unit.IntOffset.m5924getYimpl(jM5919copyiSbpLlY$default) + androidx.compose.ui.unit.IntOffset.m5924getYimpl(jIntOffset)));
            }
        }
    }

    private final void startAnimationsIfNeeded(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem item) {
        androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo = this.keyToItemInfoMap.get(item.getKey());
        kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo);
        for (androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation : itemInfo.getAnimations()) {
            if (lazyLayoutAnimation != null) {
                long jMo816getOffsetnOccac = item.getOffset();
                long rawOffset = lazyLayoutAnimation.getRawOffset();
                if (!androidx.compose.ui.unit.IntOffset.m5922equalsimpl0(rawOffset, androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.INSTANCE.m780getNotInitializednOccac()) && !androidx.compose.ui.unit.IntOffset.m5922equalsimpl0(rawOffset, jMo816getOffsetnOccac)) {
                    lazyLayoutAnimation.m774animatePlacementDeltagyyYBs(androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(jMo816getOffsetnOccac) - androidx.compose.ui.unit.IntOffset.m5923getXimpl(rawOffset), androidx.compose.ui.unit.IntOffset.m5924getYimpl(jMo816getOffsetnOccac) - androidx.compose.ui.unit.IntOffset.m5924getYimpl(rawOffset)));
                }
                lazyLayoutAnimation.m779setRawOffsetgyyYBs(jMo816getOffsetnOccac);
            }
        }
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutAnimation getAnimation(java.lang.Object key, int placeableIndex) {
        androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo;
        androidx.compose.foundation.lazy.layout.LazyLayoutAnimation[] animations;
        if (this.keyToItemInfoMap.isEmpty() || (itemInfo = this.keyToItemInfoMap.get(key)) == null || (animations = itemInfo.getAnimations()) == null) {
            return null;
        }
        return animations[placeableIndex];
    }

    private final boolean getHasAnimations(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem) {
        int placeablesCount = lazyStaggeredGridMeasuredItem.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            if (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimatorKt.getSpecs(lazyStaggeredGridMeasuredItem.getParentData(i)) != null) {
                return true;
            }
        }
        return false;
    }

    public final void onMeasured(int consumedScroll, int layoutWidth, int layoutHeight, java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> positionedItems, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider itemProvider, boolean isVertical, int laneCount, kotlinx.coroutines.CoroutineScope coroutineScope) {
        long jIntOffset;
        androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap;
        int i;
        final androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2;
        int i2;
        long[] jArr;
        java.lang.Object[] objArr;
        long[] jArr2;
        java.lang.Object[] objArr2;
        int i3;
        androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap3;
        androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap4;
        long[] jArr3;
        java.lang.Object[] objArr3;
        java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list = positionedItems;
        int size = positionedItems.size();
        int i4 = 0;
        while (true) {
            if (i4 < size) {
                if (getHasAnimations(list.get(i4))) {
                    break;
                } else {
                    i4++;
                }
            } else {
                if (!this.keyToItemInfoMap.isEmpty()) {
                    break;
                }
                reset();
                return;
            }
        }
        int i5 = this.firstVisibleIndex;
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) kotlin.collections.CollectionsKt.firstOrNull((java.util.List) positionedItems);
        this.firstVisibleIndex = lazyStaggeredGridMeasuredItem != null ? lazyStaggeredGridMeasuredItem.getIndex() : 0;
        androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap5 = this.keyIndexMap;
        this.keyIndexMap = itemProvider.getKeyIndexMap();
        int i6 = isVertical ? layoutHeight : layoutWidth;
        if (isVertical) {
            jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(0, consumedScroll);
        } else {
            jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(consumedScroll, 0);
        }
        androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.staggeredgrid.ItemInfo> mutableScatterMap = this.keyToItemInfoMap;
        java.lang.Object[] objArr4 = mutableScatterMap.keys;
        long[] jArr4 = mutableScatterMap.metadata;
        int length = jArr4.length - 2;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j = jArr4[i7];
                lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap5;
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j & 255) < 128) {
                            this.movingAwayKeys.add(objArr4[(i7 << 3) + i9]);
                        }
                        j >>= 8;
                        i9++;
                        objArr4 = objArr4;
                        jArr4 = jArr4;
                    }
                    jArr3 = jArr4;
                    objArr3 = objArr4;
                    if (i8 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr4;
                    objArr3 = objArr4;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                lazyLayoutKeyIndexMap5 = lazyLayoutKeyIndexMap;
                objArr4 = objArr3;
                jArr4 = jArr3;
            }
        } else {
            lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap5;
        }
        int size2 = positionedItems.size();
        int i10 = 0;
        while (true) {
            i = -1;
            if (i10 >= size2) {
                break;
            }
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = list.get(i10);
            this.movingAwayKeys.remove(lazyStaggeredGridMeasuredItem2.getKey());
            if (getHasAnimations(lazyStaggeredGridMeasuredItem2)) {
                androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo = this.keyToItemInfoMap.get(lazyStaggeredGridMeasuredItem2.getKey());
                if (itemInfo == null) {
                    androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo2 = new androidx.compose.foundation.lazy.staggeredgrid.ItemInfo(lazyStaggeredGridMeasuredItem2.getLane(), lazyStaggeredGridMeasuredItem2.getSpan(), lazyStaggeredGridMeasuredItem2.getCrossAxisOffset());
                    itemInfo2.updateAnimation(lazyStaggeredGridMeasuredItem2, coroutineScope);
                    this.keyToItemInfoMap.set(lazyStaggeredGridMeasuredItem2.getKey(), itemInfo2);
                    int index = lazyLayoutKeyIndexMap.getIndex(lazyStaggeredGridMeasuredItem2.getKey());
                    if (index == -1 || lazyStaggeredGridMeasuredItem2.getIndex() == index) {
                        long jMo816getOffsetnOccac = lazyStaggeredGridMeasuredItem2.getOffset();
                        initializeAnimation(lazyStaggeredGridMeasuredItem2, lazyStaggeredGridMeasuredItem2.getIsVertical() ? androidx.compose.ui.unit.IntOffset.m5924getYimpl(jMo816getOffsetnOccac) : androidx.compose.ui.unit.IntOffset.m5923getXimpl(jMo816getOffsetnOccac), itemInfo2);
                    } else if (index < i5) {
                        this.movingInFromStartBound.add(lazyStaggeredGridMeasuredItem2);
                    } else {
                        this.movingInFromEndBound.add(lazyStaggeredGridMeasuredItem2);
                    }
                    i3 = size2;
                    lazyLayoutKeyIndexMap3 = lazyLayoutKeyIndexMap;
                } else {
                    androidx.compose.foundation.lazy.layout.LazyLayoutAnimation[] animations = itemInfo.getAnimations();
                    int length2 = animations.length;
                    int i11 = 0;
                    while (i11 < length2) {
                        int i12 = size2;
                        androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation = animations[i11];
                        androidx.compose.foundation.lazy.layout.LazyLayoutAnimation[] lazyLayoutAnimationArr = animations;
                        if (lazyLayoutAnimation != null) {
                            lazyLayoutKeyIndexMap4 = lazyLayoutKeyIndexMap;
                            if (!androidx.compose.ui.unit.IntOffset.m5922equalsimpl0(lazyLayoutAnimation.getRawOffset(), androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.INSTANCE.m780getNotInitializednOccac())) {
                                long rawOffset = lazyLayoutAnimation.getRawOffset();
                                lazyLayoutAnimation.m779setRawOffsetgyyYBs(androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(rawOffset) + androidx.compose.ui.unit.IntOffset.m5923getXimpl(jIntOffset), androidx.compose.ui.unit.IntOffset.m5924getYimpl(rawOffset) + androidx.compose.ui.unit.IntOffset.m5924getYimpl(jIntOffset)));
                            }
                        } else {
                            lazyLayoutKeyIndexMap4 = lazyLayoutKeyIndexMap;
                        }
                        i11++;
                        size2 = i12;
                        animations = lazyLayoutAnimationArr;
                        lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap4;
                    }
                    i3 = size2;
                    lazyLayoutKeyIndexMap3 = lazyLayoutKeyIndexMap;
                    itemInfo.setLane(lazyStaggeredGridMeasuredItem2.getLane());
                    itemInfo.setSpan(lazyStaggeredGridMeasuredItem2.getSpan());
                    itemInfo.setCrossAxisOffset(lazyStaggeredGridMeasuredItem2.getCrossAxisOffset());
                    startAnimationsIfNeeded(lazyStaggeredGridMeasuredItem2);
                }
            } else {
                i3 = size2;
                lazyLayoutKeyIndexMap3 = lazyLayoutKeyIndexMap;
                this.keyToItemInfoMap.remove(lazyStaggeredGridMeasuredItem2.getKey());
            }
            i10++;
            list = positionedItems;
            size2 = i3;
            lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap3;
        }
        androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap6 = lazyLayoutKeyIndexMap;
        int[] iArr = new int[laneCount];
        for (int i13 = 0; i13 < laneCount; i13++) {
            iArr[i13] = 0;
        }
        if (!this.movingInFromStartBound.isEmpty()) {
            java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list2 = this.movingInFromStartBound;
            if (list2.size() > 1) {
                lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap6;
                kotlin.collections.CollectionsKt.sortWith(list2, new java.util.Comparator() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) t2).getKey())), java.lang.Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) t).getKey())));
                    }
                });
            } else {
                lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap6;
            }
            java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list3 = this.movingInFromStartBound;
            int size3 = list3.size();
            for (int i14 = 0; i14 < size3; i14++) {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem3 = list3.get(i14);
                int lane = lazyStaggeredGridMeasuredItem3.getLane();
                iArr[lane] = iArr[lane] + lazyStaggeredGridMeasuredItem3.getMainAxisSize();
                initializeAnimation$default(this, lazyStaggeredGridMeasuredItem3, 0 - iArr[lazyStaggeredGridMeasuredItem3.getLane()], null, 4, null);
                startAnimationsIfNeeded(lazyStaggeredGridMeasuredItem3);
            }
            kotlin.collections.ArraysKt.fill$default(iArr, 0, 0, 0, 6, (java.lang.Object) null);
        } else {
            lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap6;
        }
        if (!this.movingInFromEndBound.isEmpty()) {
            java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list4 = this.movingInFromEndBound;
            if (list4.size() > 1) {
                kotlin.collections.CollectionsKt.sortWith(list4, new java.util.Comparator() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimator$onMeasured$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) t).getKey())), java.lang.Integer.valueOf(lazyLayoutKeyIndexMap2.getIndex(((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) t2).getKey())));
                    }
                });
            }
            java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list5 = this.movingInFromEndBound;
            int size4 = list5.size();
            for (int i15 = 0; i15 < size4; i15++) {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem4 = list5.get(i15);
                int i16 = i6 + iArr[lazyStaggeredGridMeasuredItem4.getLane()];
                int lane2 = lazyStaggeredGridMeasuredItem4.getLane();
                iArr[lane2] = iArr[lane2] + lazyStaggeredGridMeasuredItem4.getMainAxisSize();
                initializeAnimation$default(this, lazyStaggeredGridMeasuredItem4, i16, null, 4, null);
                startAnimationsIfNeeded(lazyStaggeredGridMeasuredItem4);
            }
            kotlin.collections.ArraysKt.fill$default(iArr, 0, 0, 0, 6, (java.lang.Object) null);
        }
        androidx.collection.MutableScatterSet<java.lang.Object> mutableScatterSet = this.movingAwayKeys;
        java.lang.Object[] objArr5 = mutableScatterSet.elements;
        long[] jArr5 = mutableScatterSet.metadata;
        int length3 = jArr5.length - 2;
        if (length3 >= 0) {
            int i17 = 0;
            while (true) {
                long j2 = jArr5[i17];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i18 = 8 - ((~(i17 - length3)) >>> 31);
                    long j3 = j2;
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((j3 & 255) < 128) {
                            java.lang.Object obj = objArr5[(i17 << 3) + i19];
                            androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo3 = this.keyToItemInfoMap.get(obj);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo3);
                            androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo4 = itemInfo3;
                            int index2 = this.keyIndexMap.getIndex(obj);
                            if (index2 == i) {
                                this.keyToItemInfoMap.remove(obj);
                                jArr2 = jArr5;
                                objArr2 = objArr5;
                            } else {
                                jArr2 = jArr5;
                                objArr2 = objArr5;
                                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ = itemProvider.m831getAndMeasurejy6DScQ(index2, androidx.compose.foundation.lazy.staggeredgrid.SpanRange.m836constructorimpl(itemInfo4.getLane(), itemInfo4.getSpan()));
                                lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ.setNonScrollableItem(true);
                                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation[] animations2 = itemInfo4.getAnimations();
                                int length4 = animations2.length;
                                int i20 = 0;
                                while (true) {
                                    if (i20 < length4) {
                                        androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation2 = animations2[i20];
                                        int i21 = length4;
                                        if (lazyLayoutAnimation2 != null && lazyLayoutAnimation2.isPlacementAnimationInProgress()) {
                                        }
                                        i20++;
                                        animations2 = animations2;
                                        length4 = i21;
                                    } else if (index2 == lazyLayoutKeyIndexMap2.getIndex(obj)) {
                                        this.keyToItemInfoMap.remove(obj);
                                    }
                                    if (index2 < this.firstVisibleIndex) {
                                        this.movingAwayToStartBound.add(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ);
                                    } else {
                                        this.movingAwayToEndBound.add(lazyStaggeredGridMeasuredItemM831getAndMeasurejy6DScQ);
                                    }
                                }
                            }
                        } else {
                            jArr2 = jArr5;
                            objArr2 = objArr5;
                        }
                        j3 >>= 8;
                        i19++;
                        jArr5 = jArr2;
                        objArr5 = objArr2;
                        i = -1;
                    }
                    jArr = jArr5;
                    objArr = objArr5;
                    if (i18 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr5;
                    objArr = objArr5;
                }
                if (i17 == length3) {
                    break;
                }
                i17++;
                jArr5 = jArr;
                objArr5 = objArr;
                i = -1;
            }
        }
        if (!this.movingAwayToStartBound.isEmpty()) {
            java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list6 = this.movingAwayToStartBound;
            if (list6.size() > 1) {
                kotlin.collections.CollectionsKt.sortWith(list6, new java.util.Comparator() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(this.this$0.keyIndexMap.getIndex(((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) t2).getKey())), java.lang.Integer.valueOf(this.this$0.keyIndexMap.getIndex(((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) t).getKey())));
                    }
                });
            }
            java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list7 = this.movingAwayToStartBound;
            int size5 = list7.size();
            for (int i22 = 0; i22 < size5; i22++) {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem5 = list7.get(i22);
                int lane3 = lazyStaggeredGridMeasuredItem5.getLane();
                iArr[lane3] = iArr[lane3] + lazyStaggeredGridMeasuredItem5.getMainAxisSize();
                int i23 = 0 - iArr[lazyStaggeredGridMeasuredItem5.getLane()];
                androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo5 = this.keyToItemInfoMap.get(lazyStaggeredGridMeasuredItem5.getKey());
                kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo5);
                lazyStaggeredGridMeasuredItem5.position(i23, itemInfo5.getCrossAxisOffset(), i6);
                positionedItems.add(lazyStaggeredGridMeasuredItem5);
                startAnimationsIfNeeded(lazyStaggeredGridMeasuredItem5);
            }
            i2 = 0;
            kotlin.collections.ArraysKt.fill$default(iArr, 0, 0, 0, 6, (java.lang.Object) null);
        } else {
            i2 = 0;
        }
        if (!this.movingAwayToEndBound.isEmpty()) {
            java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list8 = this.movingAwayToEndBound;
            if (list8.size() > 1) {
                kotlin.collections.CollectionsKt.sortWith(list8, new java.util.Comparator() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemPlacementAnimator$onMeasured$$inlined$sortBy$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(this.this$0.keyIndexMap.getIndex(((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) t).getKey())), java.lang.Integer.valueOf(this.this$0.keyIndexMap.getIndex(((androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem) t2).getKey())));
                    }
                });
            }
            java.util.List<androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem> list9 = this.movingAwayToEndBound;
            int size6 = list9.size();
            for (int i24 = i2; i24 < size6; i24++) {
                androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem6 = list9.get(i24);
                int i25 = iArr[lazyStaggeredGridMeasuredItem6.getLane()] + i6;
                int lane4 = lazyStaggeredGridMeasuredItem6.getLane();
                iArr[lane4] = iArr[lane4] + lazyStaggeredGridMeasuredItem6.getMainAxisSize();
                androidx.compose.foundation.lazy.staggeredgrid.ItemInfo itemInfo6 = this.keyToItemInfoMap.get(lazyStaggeredGridMeasuredItem6.getKey());
                kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo6);
                lazyStaggeredGridMeasuredItem6.position(i25, itemInfo6.getCrossAxisOffset(), i6);
                positionedItems.add(lazyStaggeredGridMeasuredItem6);
                startAnimationsIfNeeded(lazyStaggeredGridMeasuredItem6);
            }
        }
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.clear();
    }
}
