package androidx.compose.foundation.lazy.grid;

/* JADX INFO: compiled from: LazyGridMeasuredItem.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\u000e\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010B\u001a\u00020?2\u0006\u0010C\u001a\u00020DJ:\u0010E\u001a\u00020?2\u0006\u0010F\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020\u00032\b\b\u0002\u00105\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003J+\u0010I\u001a\u00020\u0013*\u00020\u00132\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030KH\u0082\bø\u0001\u0000¢\u0006\u0004\bL\u0010MR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\"R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u000e\u0010)\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\"\"\u0004\b-\u0010.R&\u0010/\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0013@RX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00103\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b4\u0010\u001bR\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00105\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001bR\u001c\u00107\u001a\u000208X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b9\u00101R\u0016\u0010\u0012\u001a\u00020\u0013X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u00102R\u0018\u0010:\u001a\u00020\u0003*\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0018\u0010%\u001a\u00020\u0003*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010=\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006N"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemInfo;", "index", "", "key", "", "isVertical", "", "crossAxisSize", "mainAxisSpacing", "reverseLayout", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "beforeContentPadding", "afterContentPadding", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "visualOffset", "Landroidx/compose/ui/unit/IntOffset;", "contentType", "animator", "Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/LayoutDirection;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "column", "getColumn", "()I", "getContentType", "()Ljava/lang/Object;", "crossAxisOffset", "getCrossAxisOffset", "getCrossAxisSize", "getIndex", "()Z", "getKey", "mainAxisLayoutSize", "mainAxisSize", "getMainAxisSize", "mainAxisSizeWithSpacings", "getMainAxisSizeWithSpacings", "maxMainAxisOffset", "minMainAxisOffset", "nonScrollableItem", "getNonScrollableItem", "setNonScrollableItem", "(Z)V", androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.S_WAVE_OFFSET, "getOffset-nOcc-ac", "()J", "J", "placeablesCount", "getPlaceablesCount", "row", "getRow", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "mainAxis", "getMainAxis--gyyYBs", "(J)I", "(Landroidx/compose/ui/layout/Placeable;)I", "applyScrollDelta", "", "delta", "getParentData", "place", "scope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "position", "mainAxisOffset", "layoutWidth", "layoutHeight", "copy", "mainAxisMap", "Lkotlin/Function1;", "copy-4Tuh3kE", "(JLkotlin/jvm/functions/Function1;)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridMeasuredItem implements androidx.compose.foundation.lazy.grid.LazyGridItemInfo {
    public static final int $stable = 8;
    private final int afterContentPadding;
    private final androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator animator;
    private final int beforeContentPadding;
    private int column;
    private final java.lang.Object contentType;
    private final int crossAxisSize;
    private final int index;
    private final boolean isVertical;
    private final java.lang.Object key;
    private final androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private int mainAxisLayoutSize;
    private final int mainAxisSize;
    private final int mainAxisSizeWithSpacings;
    private int maxMainAxisOffset;
    private int minMainAxisOffset;
    private boolean nonScrollableItem;
    private long offset;
    private final java.util.List<androidx.compose.ui.layout.Placeable> placeables;
    private final boolean reverseLayout;
    private int row;
    private final long size;
    private final long visualOffset;

    public /* synthetic */ LazyGridMeasuredItem(int i, java.lang.Object obj, boolean z, int i2, int i3, boolean z2, androidx.compose.ui.unit.LayoutDirection layoutDirection, int i4, int i5, java.util.List list, long j, java.lang.Object obj2, androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, obj, z, i2, i3, z2, layoutDirection, i4, i5, list, j, obj2, lazyGridItemPlacementAnimator);
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getColumn() {
        return this.column;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public java.lang.Object getContentType() {
        return this.contentType;
    }

    public final int getCrossAxisSize() {
        return this.crossAxisSize;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getIndex() {
        return this.index;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public java.lang.Object getKey() {
        return this.key;
    }

    public final int getMainAxisSize() {
        return this.mainAxisSize;
    }

    public final int getMainAxisSizeWithSpacings() {
        return this.mainAxisSizeWithSpacings;
    }

    public final boolean getNonScrollableItem() {
        return this.nonScrollableItem;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: getOffset-nOcc-ac, reason: from getter */
    public long getOffset() {
        return this.offset;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    public int getRow() {
        return this.row;
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridItemInfo
    /* JADX INFO: renamed from: getSize-YbymL2g, reason: from getter */
    public long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: isVertical, reason: from getter */
    public final boolean getIsVertical() {
        return this.isVertical;
    }

    public final void setNonScrollableItem(boolean z) {
        this.nonScrollableItem = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LazyGridMeasuredItem(int i, java.lang.Object obj, boolean z, int i2, int i3, boolean z2, androidx.compose.ui.unit.LayoutDirection layoutDirection, int i4, int i5, java.util.List<? extends androidx.compose.ui.layout.Placeable> list, long j, java.lang.Object obj2, androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator) {
        long jIntSize;
        this.index = i;
        this.key = obj;
        this.isVertical = z;
        this.crossAxisSize = i2;
        this.reverseLayout = z2;
        this.layoutDirection = layoutDirection;
        this.beforeContentPadding = i4;
        this.afterContentPadding = i5;
        this.placeables = list;
        this.visualOffset = j;
        this.contentType = obj2;
        this.animator = lazyGridItemPlacementAnimator;
        this.mainAxisLayoutSize = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            androidx.compose.ui.layout.Placeable placeable = (androidx.compose.ui.layout.Placeable) list.get(i6);
            iMax = java.lang.Math.max(iMax, this.isVertical ? placeable.getHeight() : placeable.getWidth());
        }
        this.mainAxisSize = iMax;
        this.mainAxisSizeWithSpacings = kotlin.ranges.RangesKt.coerceAtLeast(i3 + iMax, 0);
        if (this.isVertical) {
            jIntSize = androidx.compose.ui.unit.IntSizeKt.IntSize(this.crossAxisSize, iMax);
        } else {
            jIntSize = androidx.compose.ui.unit.IntSizeKt.IntSize(iMax, this.crossAxisSize);
        }
        this.size = jIntSize;
        this.offset = androidx.compose.ui.unit.IntOffset.INSTANCE.m5933getZeronOccac();
        this.row = -1;
        this.column = -1;
    }

    public final int getPlaceablesCount() {
        return this.placeables.size();
    }

    public final java.lang.Object getParentData(int index) {
        return this.placeables.get(index).getParentData();
    }

    public final int getCrossAxisOffset() {
        return this.isVertical ? androidx.compose.ui.unit.IntOffset.m5923getXimpl(getOffset()) : androidx.compose.ui.unit.IntOffset.m5924getYimpl(getOffset());
    }

    public final void position(int mainAxisOffset, int crossAxisOffset, int layoutWidth, int layoutHeight, int row, int column) {
        long jIntOffset;
        boolean z = this.isVertical;
        this.mainAxisLayoutSize = z ? layoutHeight : layoutWidth;
        if (!z) {
            layoutWidth = layoutHeight;
        }
        if (z && this.layoutDirection == androidx.compose.ui.unit.LayoutDirection.Rtl) {
            crossAxisOffset = (layoutWidth - crossAxisOffset) - this.crossAxisSize;
        }
        if (this.isVertical) {
            jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(crossAxisOffset, mainAxisOffset);
        } else {
            jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(mainAxisOffset, crossAxisOffset);
        }
        this.offset = jIntOffset;
        this.row = row;
        this.column = column;
        this.minMainAxisOffset = -this.beforeContentPadding;
        this.maxMainAxisOffset = this.mainAxisLayoutSize + this.afterContentPadding;
    }

    public final void applyScrollDelta(int delta) {
        if (this.nonScrollableItem) {
            return;
        }
        long offset = getOffset();
        int iM5923getXimpl = this.isVertical ? androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset) : androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset) + delta;
        boolean z = this.isVertical;
        int iM5924getYimpl = androidx.compose.ui.unit.IntOffset.m5924getYimpl(offset);
        if (z) {
            iM5924getYimpl += delta;
        }
        this.offset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(iM5923getXimpl, iM5924getYimpl);
        int placeablesCount = getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimation animation = this.animator.getAnimation(getKey(), i);
            if (animation != null) {
                long rawOffset = animation.getRawOffset();
                int iM5923getXimpl2 = this.isVertical ? androidx.compose.ui.unit.IntOffset.m5923getXimpl(rawOffset) : java.lang.Integer.valueOf(androidx.compose.ui.unit.IntOffset.m5923getXimpl(rawOffset) + delta).intValue();
                boolean z2 = this.isVertical;
                int iM5924getYimpl2 = androidx.compose.ui.unit.IntOffset.m5924getYimpl(rawOffset);
                if (z2) {
                    iM5924getYimpl2 += delta;
                }
                animation.m779setRawOffsetgyyYBs(androidx.compose.ui.unit.IntOffsetKt.IntOffset(iM5923getXimpl2, iM5924getYimpl2));
            }
        }
    }

    public final void place(androidx.compose.ui.layout.Placeable.PlacementScope scope) {
        int iM5923getXimpl;
        int iM5924getYimpl;
        if (this.mainAxisLayoutSize == Integer.MIN_VALUE) {
            throw new java.lang.IllegalArgumentException("position() should be called first".toString());
        }
        int placeablesCount = getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            androidx.compose.ui.layout.Placeable placeable = this.placeables.get(i);
            int mainAxisSize = this.minMainAxisOffset - getMainAxisSize(placeable);
            int i2 = this.maxMainAxisOffset;
            long offset = getOffset();
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimation animation = this.animator.getAnimation(getKey(), i);
            if (animation != null) {
                long jM776getPlacementDeltanOccac = animation.m776getPlacementDeltanOccac();
                long jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset) + androidx.compose.ui.unit.IntOffset.m5923getXimpl(jM776getPlacementDeltanOccac), androidx.compose.ui.unit.IntOffset.m5924getYimpl(offset) + androidx.compose.ui.unit.IntOffset.m5924getYimpl(jM776getPlacementDeltanOccac));
                if ((m766getMainAxisgyyYBs(offset) <= mainAxisSize && m766getMainAxisgyyYBs(jIntOffset) <= mainAxisSize) || (m766getMainAxisgyyYBs(offset) >= i2 && m766getMainAxisgyyYBs(jIntOffset) >= i2)) {
                    animation.cancelPlacementAnimation();
                }
                offset = jIntOffset;
            }
            if (this.reverseLayout) {
                if (!this.isVertical) {
                    iM5923getXimpl = (this.mainAxisLayoutSize - androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset)) - getMainAxisSize(placeable);
                } else {
                    iM5923getXimpl = androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset);
                }
                if (this.isVertical) {
                    iM5924getYimpl = (this.mainAxisLayoutSize - androidx.compose.ui.unit.IntOffset.m5924getYimpl(offset)) - getMainAxisSize(placeable);
                } else {
                    iM5924getYimpl = androidx.compose.ui.unit.IntOffset.m5924getYimpl(offset);
                }
                offset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(iM5923getXimpl, iM5924getYimpl);
            }
            long j = this.visualOffset;
            long jIntOffset2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(offset) + androidx.compose.ui.unit.IntOffset.m5923getXimpl(j), androidx.compose.ui.unit.IntOffset.m5924getYimpl(offset) + androidx.compose.ui.unit.IntOffset.m5924getYimpl(j));
            if (this.isVertical) {
                androidx.compose.ui.layout.Placeable.PlacementScope.m4798placeWithLayeraW9wM$default(scope, placeable, jIntOffset2, 0.0f, null, 6, null);
            } else {
                androidx.compose.ui.layout.Placeable.PlacementScope.m4797placeRelativeWithLayeraW9wM$default(scope, placeable, jIntOffset2, 0.0f, null, 6, null);
            }
        }
    }

    /* JADX INFO: renamed from: getMainAxis--gyyYBs, reason: not valid java name */
    private final int m766getMainAxisgyyYBs(long j) {
        return this.isVertical ? androidx.compose.ui.unit.IntOffset.m5924getYimpl(j) : androidx.compose.ui.unit.IntOffset.m5923getXimpl(j);
    }

    private final int getMainAxisSize(androidx.compose.ui.layout.Placeable placeable) {
        return this.isVertical ? placeable.getHeight() : placeable.getWidth();
    }

    /* JADX INFO: renamed from: copy-4Tuh3kE, reason: not valid java name */
    private final long m765copy4Tuh3kE(long j, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> function1) {
        int iM5923getXimpl = this.isVertical ? androidx.compose.ui.unit.IntOffset.m5923getXimpl(j) : function1.invoke(java.lang.Integer.valueOf(androidx.compose.ui.unit.IntOffset.m5923getXimpl(j))).intValue();
        boolean z = this.isVertical;
        int iM5924getYimpl = androidx.compose.ui.unit.IntOffset.m5924getYimpl(j);
        if (z) {
            iM5924getYimpl = function1.invoke(java.lang.Integer.valueOf(iM5924getYimpl)).intValue();
        }
        return androidx.compose.ui.unit.IntOffsetKt.IntOffset(iM5923getXimpl, iM5924getYimpl);
    }
}
