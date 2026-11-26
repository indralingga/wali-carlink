package androidx.compose.foundation.lazy.grid;

/* JADX INFO: compiled from: LazyGridItemPlacementAnimator.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0004J\"\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0002JL\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020\u001bJ\u0010\u0010,\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\u00020\u0013*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "", "()V", "firstVisibleIndex", "", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "keyToItemInfoMap", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/foundation/lazy/grid/ItemInfo;", "movingAwayKeys", "Landroidx/collection/MutableScatterSet;", "movingAwayToEndBound", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "movingAwayToStartBound", "movingInFromEndBound", "movingInFromStartBound", "hasAnimations", "", "getHasAnimations", "(Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;)Z", "getAnimation", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", "key", "placeableIndex", "initializeAnimation", "", "item", "mainAxisOffset", "itemInfo", "onMeasured", "consumedScroll", "layoutWidth", "layoutHeight", "positionedItems", "itemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "spanLayoutProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "isVertical", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "reset", "startAnimationsIfNeeded", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridItemPlacementAnimator {
    public static final int $stable = 8;
    private int firstVisibleIndex;
    private final androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.grid.ItemInfo> keyToItemInfoMap = androidx.collection.ScatterMapKt.mutableScatterMapOf();
    private androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap keyIndexMap = androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap.INSTANCE;
    private final androidx.collection.MutableScatterSet<java.lang.Object> movingAwayKeys = androidx.collection.ScatterSetKt.mutableScatterSetOf();
    private final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> movingInFromStartBound = new java.util.ArrayList();
    private final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> movingInFromEndBound = new java.util.ArrayList();
    private final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> movingAwayToStartBound = new java.util.ArrayList();
    private final java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> movingAwayToEndBound = new java.util.ArrayList();

    public final void reset() {
        this.keyToItemInfoMap.clear();
        this.keyIndexMap = androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap.INSTANCE;
        this.firstVisibleIndex = -1;
    }

    static /* synthetic */ void initializeAnimation$default(androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem, int i, androidx.compose.foundation.lazy.grid.ItemInfo itemInfo, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            androidx.compose.foundation.lazy.grid.ItemInfo itemInfo2 = lazyGridItemPlacementAnimator.keyToItemInfoMap.get(lazyGridMeasuredItem.getKey());
            kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo2);
            itemInfo = itemInfo2;
        }
        lazyGridItemPlacementAnimator.initializeAnimation(lazyGridMeasuredItem, i, itemInfo);
    }

    private final void initializeAnimation(androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem item, int mainAxisOffset, androidx.compose.foundation.lazy.grid.ItemInfo itemInfo) {
        long jM5919copyiSbpLlY$default;
        long offset = item.getOffset();
        if (item.getIsVertical()) {
            jM5919copyiSbpLlY$default = androidx.compose.ui.unit.IntOffset.m5919copyiSbpLlY$default(offset, 0, mainAxisOffset, 1, null);
        } else {
            jM5919copyiSbpLlY$default = androidx.compose.ui.unit.IntOffset.m5919copyiSbpLlY$default(offset, mainAxisOffset, 0, 2, null);
        }
        for (androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation : itemInfo.getAnimations()) {
            if (lazyLayoutAnimation != null) {
                long offset2 = item.getOffset();
                long jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset2) - androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset), androidx.compose.ui.unit.IntOffset.m5924getYimpl(offset2) - androidx.compose.ui.unit.IntOffset.m5924getYimpl(offset));
                lazyLayoutAnimation.m779setRawOffsetgyyYBs(androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(jM5919copyiSbpLlY$default) + androidx.compose.ui.unit.IntOffset.m5923getXimpl(jIntOffset), androidx.compose.ui.unit.IntOffset.m5924getYimpl(jM5919copyiSbpLlY$default) + androidx.compose.ui.unit.IntOffset.m5924getYimpl(jIntOffset)));
            }
        }
    }

    private final void startAnimationsIfNeeded(androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem item) {
        androidx.compose.foundation.lazy.grid.ItemInfo itemInfo = this.keyToItemInfoMap.get(item.getKey());
        kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo);
        for (androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation : itemInfo.getAnimations()) {
            if (lazyLayoutAnimation != null) {
                long offset = item.getOffset();
                long rawOffset = lazyLayoutAnimation.getRawOffset();
                if (!androidx.compose.ui.unit.IntOffset.m5922equalsimpl0(rawOffset, androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.INSTANCE.m780getNotInitializednOccac()) && !androidx.compose.ui.unit.IntOffset.m5922equalsimpl0(rawOffset, offset)) {
                    lazyLayoutAnimation.m774animatePlacementDeltagyyYBs(androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset) - androidx.compose.ui.unit.IntOffset.m5923getXimpl(rawOffset), androidx.compose.ui.unit.IntOffset.m5924getYimpl(offset) - androidx.compose.ui.unit.IntOffset.m5924getYimpl(rawOffset)));
                }
                lazyLayoutAnimation.m779setRawOffsetgyyYBs(offset);
            }
        }
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutAnimation getAnimation(java.lang.Object key, int placeableIndex) {
        androidx.compose.foundation.lazy.grid.ItemInfo itemInfo;
        androidx.compose.foundation.lazy.layout.LazyLayoutAnimation[] animations;
        if (this.keyToItemInfoMap.isEmpty() || (itemInfo = this.keyToItemInfoMap.get(key)) == null || (animations = itemInfo.getAnimations()) == null) {
            return null;
        }
        return animations[placeableIndex];
    }

    private final boolean getHasAnimations(androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem) {
        int placeablesCount = lazyGridMeasuredItem.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            if (androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimatorKt.getSpecs(lazyGridMeasuredItem.getParentData(i)) != null) {
                return true;
            }
        }
        return false;
    }

    public final void onMeasured(int consumedScroll, int layoutWidth, int layoutHeight, java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> positionedItems, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider itemProvider, androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider spanLayoutProvider, boolean isVertical, kotlinx.coroutines.CoroutineScope coroutineScope) {
        long jIntOffset;
        final androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap;
        int i;
        long[] jArr;
        java.lang.Object[] objArr;
        long[] jArr2;
        java.lang.Object[] objArr2;
        long jM5760fixedHeightOenEA2s;
        int mainAxisSize;
        int i2;
        int i3;
        int mainAxisSize2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        long[] jArr3;
        java.lang.Object[] objArr3;
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list = positionedItems;
        int size = positionedItems.size();
        int i9 = 0;
        while (true) {
            if (i9 < size) {
                if (getHasAnimations(list.get(i9))) {
                    break;
                } else {
                    i9++;
                }
            } else {
                if (!this.keyToItemInfoMap.isEmpty()) {
                    break;
                }
                reset();
                return;
            }
        }
        int i10 = this.firstVisibleIndex;
        androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem = (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) kotlin.collections.CollectionsKt.firstOrNull((java.util.List) positionedItems);
        this.firstVisibleIndex = lazyGridMeasuredItem != null ? lazyGridMeasuredItem.getIndex() : 0;
        androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap2 = this.keyIndexMap;
        this.keyIndexMap = itemProvider.getKeyIndexMap();
        int i11 = isVertical ? layoutHeight : layoutWidth;
        if (isVertical) {
            jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(0, consumedScroll);
        } else {
            jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(consumedScroll, 0);
        }
        androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.grid.ItemInfo> mutableScatterMap = this.keyToItemInfoMap;
        java.lang.Object[] objArr4 = mutableScatterMap.keys;
        long[] jArr4 = mutableScatterMap.metadata;
        int length = jArr4.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j = jArr4[i12];
                lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap2;
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j & 255) < 128) {
                            this.movingAwayKeys.add(objArr4[(i12 << 3) + i14]);
                        }
                        j >>= 8;
                        i14++;
                        objArr4 = objArr4;
                        jArr4 = jArr4;
                    }
                    jArr3 = jArr4;
                    objArr3 = objArr4;
                    if (i13 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr4;
                    objArr3 = objArr4;
                }
                if (i12 == length) {
                    break;
                }
                i12++;
                lazyLayoutKeyIndexMap2 = lazyLayoutKeyIndexMap;
                objArr4 = objArr3;
                jArr4 = jArr3;
            }
        } else {
            lazyLayoutKeyIndexMap = lazyLayoutKeyIndexMap2;
        }
        int size2 = positionedItems.size();
        int i15 = 0;
        while (true) {
            i = -1;
            if (i15 >= size2) {
                break;
            }
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem2 = list.get(i15);
            this.movingAwayKeys.remove(lazyGridMeasuredItem2.getKey());
            if (getHasAnimations(lazyGridMeasuredItem2)) {
                androidx.compose.foundation.lazy.grid.ItemInfo itemInfo = this.keyToItemInfoMap.get(lazyGridMeasuredItem2.getKey());
                if (itemInfo == null) {
                    androidx.compose.foundation.lazy.grid.ItemInfo itemInfo2 = new androidx.compose.foundation.lazy.grid.ItemInfo(lazyGridMeasuredItem2.getCrossAxisSize(), lazyGridMeasuredItem2.getCrossAxisOffset());
                    itemInfo2.updateAnimation(lazyGridMeasuredItem2, coroutineScope);
                    this.keyToItemInfoMap.set(lazyGridMeasuredItem2.getKey(), itemInfo2);
                    int index = lazyLayoutKeyIndexMap.getIndex(lazyGridMeasuredItem2.getKey());
                    if (index == -1 || lazyGridMeasuredItem2.getIndex() == index) {
                        long offset = lazyGridMeasuredItem2.getOffset();
                        initializeAnimation(lazyGridMeasuredItem2, lazyGridMeasuredItem2.getIsVertical() ? androidx.compose.ui.unit.IntOffset.m5924getYimpl(offset) : androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset), itemInfo2);
                    } else if (index < i10) {
                        this.movingInFromStartBound.add(lazyGridMeasuredItem2);
                    } else {
                        this.movingInFromEndBound.add(lazyGridMeasuredItem2);
                    }
                    i6 = size2;
                    i7 = i11;
                } else {
                    androidx.compose.foundation.lazy.layout.LazyLayoutAnimation[] animations = itemInfo.getAnimations();
                    int length2 = animations.length;
                    int i16 = 0;
                    while (i16 < length2) {
                        int i17 = size2;
                        androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation = animations[i16];
                        if (lazyLayoutAnimation != null) {
                            i8 = i11;
                            if (!androidx.compose.ui.unit.IntOffset.m5922equalsimpl0(lazyLayoutAnimation.getRawOffset(), androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.INSTANCE.m780getNotInitializednOccac())) {
                                long rawOffset = lazyLayoutAnimation.getRawOffset();
                                lazyLayoutAnimation.m779setRawOffsetgyyYBs(androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(rawOffset) + androidx.compose.ui.unit.IntOffset.m5923getXimpl(jIntOffset), androidx.compose.ui.unit.IntOffset.m5924getYimpl(rawOffset) + androidx.compose.ui.unit.IntOffset.m5924getYimpl(jIntOffset)));
                            }
                        } else {
                            i8 = i11;
                        }
                        i16++;
                        size2 = i17;
                        i11 = i8;
                    }
                    i6 = size2;
                    i7 = i11;
                    itemInfo.setCrossAxisSize(lazyGridMeasuredItem2.getCrossAxisSize());
                    itemInfo.setCrossAxisOffset(lazyGridMeasuredItem2.getCrossAxisOffset());
                    startAnimationsIfNeeded(lazyGridMeasuredItem2);
                }
            } else {
                i6 = size2;
                i7 = i11;
                this.keyToItemInfoMap.remove(lazyGridMeasuredItem2.getKey());
            }
            i15++;
            list = positionedItems;
            size2 = i6;
            i11 = i7;
        }
        int i18 = i11;
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list2 = this.movingInFromStartBound;
        boolean z = true;
        if (list2.size() > 1) {
            kotlin.collections.CollectionsKt.sortWith(list2, new java.util.Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) t2).getKey())), java.lang.Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) t).getKey())));
                }
            });
        }
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list3 = this.movingInFromStartBound;
        int size3 = list3.size();
        int i19 = -1;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        while (i22 < size3) {
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem3 = list3.get(i22);
            int row = isVertical ? lazyGridMeasuredItem3.getRow() : lazyGridMeasuredItem3.getColumn();
            if (row != -1 && row == i19) {
                i5 = i19;
                mainAxisSize2 = java.lang.Math.max(i20, lazyGridMeasuredItem3.getMainAxisSize());
                i4 = i21;
            } else {
                mainAxisSize2 = lazyGridMeasuredItem3.getMainAxisSize();
                i4 = i21 + i20;
                i5 = row;
            }
            initializeAnimation$default(this, lazyGridMeasuredItem3, (0 - i4) - lazyGridMeasuredItem3.getMainAxisSize(), null, 4, null);
            startAnimationsIfNeeded(lazyGridMeasuredItem3);
            i22++;
            i19 = i5;
            i20 = mainAxisSize2;
            i21 = i4;
        }
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list4 = this.movingInFromEndBound;
        if (list4.size() > 1) {
            kotlin.collections.CollectionsKt.sortWith(list4, new java.util.Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) t).getKey())), java.lang.Integer.valueOf(lazyLayoutKeyIndexMap.getIndex(((androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) t2).getKey())));
                }
            });
        }
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list5 = this.movingInFromEndBound;
        int size4 = list5.size();
        int i23 = -1;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        while (i26 < size4) {
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem4 = list5.get(i26);
            int row2 = isVertical ? lazyGridMeasuredItem4.getRow() : lazyGridMeasuredItem4.getColumn();
            if (row2 != -1 && row2 == i23) {
                i3 = i23;
                mainAxisSize = java.lang.Math.max(i24, lazyGridMeasuredItem4.getMainAxisSize());
                i2 = i25;
            } else {
                mainAxisSize = lazyGridMeasuredItem4.getMainAxisSize();
                i2 = i25 + i24;
                i3 = row2;
            }
            initializeAnimation$default(this, lazyGridMeasuredItem4, i18 + i2, null, 4, null);
            startAnimationsIfNeeded(lazyGridMeasuredItem4);
            i26++;
            i23 = i3;
            i24 = mainAxisSize;
            i25 = i2;
        }
        androidx.collection.MutableScatterSet<java.lang.Object> mutableScatterSet = this.movingAwayKeys;
        java.lang.Object[] objArr5 = mutableScatterSet.elements;
        long[] jArr5 = mutableScatterSet.metadata;
        int length3 = jArr5.length - 2;
        if (length3 >= 0) {
            int i27 = 0;
            while (true) {
                long j2 = jArr5[i27];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i28 = 8 - ((~(i27 - length3)) >>> 31);
                    int i29 = 0;
                    while (i29 < i28) {
                        if ((j2 & 255) < 128) {
                            java.lang.Object obj = objArr5[(i27 << 3) + i29];
                            androidx.compose.foundation.lazy.grid.ItemInfo itemInfo3 = this.keyToItemInfoMap.get(obj);
                            kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo3);
                            androidx.compose.foundation.lazy.grid.ItemInfo itemInfo4 = itemInfo3;
                            int index2 = this.keyIndexMap.getIndex(obj);
                            if (index2 == i) {
                                this.keyToItemInfoMap.remove(obj);
                                jArr2 = jArr5;
                                objArr2 = objArr5;
                            } else {
                                if (isVertical) {
                                    jM5760fixedHeightOenEA2s = androidx.compose.ui.unit.Constraints.INSTANCE.m5761fixedWidthOenEA2s(itemInfo4.getCrossAxisSize());
                                } else {
                                    jM5760fixedHeightOenEA2s = androidx.compose.ui.unit.Constraints.INSTANCE.m5760fixedHeightOenEA2s(itemInfo4.getCrossAxisSize());
                                }
                                androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItemM767getAndMeasure3p2s80s$default = androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider.m767getAndMeasure3p2s80s$default(itemProvider, index2, 0, jM5760fixedHeightOenEA2s, 2, null);
                                lazyGridMeasuredItemM767getAndMeasure3p2s80s$default.setNonScrollableItem(z);
                                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation[] animations2 = itemInfo4.getAnimations();
                                int length4 = animations2.length;
                                int i30 = 0;
                                while (true) {
                                    if (i30 < length4) {
                                        androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation2 = animations2[i30];
                                        jArr2 = jArr5;
                                        if (lazyLayoutAnimation2 != null) {
                                            boolean zIsPlacementAnimationInProgress = lazyLayoutAnimation2.isPlacementAnimationInProgress();
                                            objArr2 = objArr5;
                                            if (zIsPlacementAnimationInProgress) {
                                            }
                                        } else {
                                            objArr2 = objArr5;
                                        }
                                        i30++;
                                        objArr5 = objArr2;
                                        jArr5 = jArr2;
                                    } else {
                                        jArr2 = jArr5;
                                        objArr2 = objArr5;
                                        if (index2 == lazyLayoutKeyIndexMap.getIndex(obj)) {
                                            this.keyToItemInfoMap.remove(obj);
                                        }
                                    }
                                    if (index2 < this.firstVisibleIndex) {
                                        this.movingAwayToStartBound.add(lazyGridMeasuredItemM767getAndMeasure3p2s80s$default);
                                    } else {
                                        this.movingAwayToEndBound.add(lazyGridMeasuredItemM767getAndMeasure3p2s80s$default);
                                    }
                                }
                            }
                        } else {
                            jArr2 = jArr5;
                            objArr2 = objArr5;
                        }
                        j2 >>= 8;
                        i29++;
                        objArr5 = objArr2;
                        jArr5 = jArr2;
                        z = true;
                        i = -1;
                    }
                    jArr = jArr5;
                    objArr = objArr5;
                    if (i28 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr5;
                    objArr = objArr5;
                }
                if (i27 == length3) {
                    break;
                }
                i27++;
                objArr5 = objArr;
                jArr5 = jArr;
                z = true;
                i = -1;
            }
        }
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list6 = this.movingAwayToStartBound;
        if (list6.size() > 1) {
            kotlin.collections.CollectionsKt.sortWith(list6, new java.util.Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(this.this$0.keyIndexMap.getIndex(((androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) t2).getKey())), java.lang.Integer.valueOf(this.this$0.keyIndexMap.getIndex(((androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) t).getKey())));
                }
            });
        }
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list7 = this.movingAwayToStartBound;
        int size5 = list7.size();
        int i31 = -1;
        int mainAxisSize3 = 0;
        int i32 = 0;
        for (int i33 = 0; i33 < size5; i33++) {
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem5 = list7.get(i33);
            int lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(lazyGridMeasuredItem5.getIndex());
            if (lineIndexOfItem != -1 && lineIndexOfItem == i31) {
                mainAxisSize3 = java.lang.Math.max(mainAxisSize3, lazyGridMeasuredItem5.getMainAxisSize());
            } else {
                i32 += mainAxisSize3;
                mainAxisSize3 = lazyGridMeasuredItem5.getMainAxisSize();
                i31 = lineIndexOfItem;
            }
            int mainAxisSize4 = (0 - i32) - lazyGridMeasuredItem5.getMainAxisSize();
            androidx.compose.foundation.lazy.grid.ItemInfo itemInfo5 = this.keyToItemInfoMap.get(lazyGridMeasuredItem5.getKey());
            kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo5);
            lazyGridMeasuredItem5.position(mainAxisSize4, itemInfo5.getCrossAxisOffset(), layoutWidth, layoutHeight, (48 & 16) != 0 ? -1 : 0, (48 & 32) != 0 ? -1 : 0);
            positionedItems.add(lazyGridMeasuredItem5);
            startAnimationsIfNeeded(lazyGridMeasuredItem5);
        }
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list8 = this.movingAwayToEndBound;
        if (list8.size() > 1) {
            kotlin.collections.CollectionsKt.sortWith(list8, new java.util.Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(this.this$0.keyIndexMap.getIndex(((androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) t).getKey())), java.lang.Integer.valueOf(this.this$0.keyIndexMap.getIndex(((androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem) t2).getKey())));
                }
            });
        }
        java.util.List<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> list9 = this.movingAwayToEndBound;
        int size6 = list9.size();
        int i34 = -1;
        int mainAxisSize5 = 0;
        int i35 = 0;
        for (int i36 = 0; i36 < size6; i36++) {
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem lazyGridMeasuredItem6 = list9.get(i36);
            int lineIndexOfItem2 = spanLayoutProvider.getLineIndexOfItem(lazyGridMeasuredItem6.getIndex());
            if (lineIndexOfItem2 != -1 && lineIndexOfItem2 == i34) {
                mainAxisSize5 = java.lang.Math.max(mainAxisSize5, lazyGridMeasuredItem6.getMainAxisSize());
            } else {
                i35 += mainAxisSize5;
                mainAxisSize5 = lazyGridMeasuredItem6.getMainAxisSize();
                i34 = lineIndexOfItem2;
            }
            androidx.compose.foundation.lazy.grid.ItemInfo itemInfo6 = this.keyToItemInfoMap.get(lazyGridMeasuredItem6.getKey());
            kotlin.jvm.internal.Intrinsics.checkNotNull(itemInfo6);
            lazyGridMeasuredItem6.position(i18 + i35, itemInfo6.getCrossAxisOffset(), layoutWidth, layoutHeight, (48 & 16) != 0 ? -1 : 0, (48 & 32) != 0 ? -1 : 0);
            positionedItems.add(lazyGridMeasuredItem6);
            startAnimationsIfNeeded(lazyGridMeasuredItem6);
        }
        this.movingInFromStartBound.clear();
        this.movingInFromEndBound.clear();
        this.movingAwayToStartBound.clear();
        this.movingAwayToEndBound.clear();
        this.movingAwayKeys.clear();
    }
}
