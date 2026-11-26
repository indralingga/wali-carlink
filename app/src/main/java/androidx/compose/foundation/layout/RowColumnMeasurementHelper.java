package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: RowColumnMeasurementHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\u0002\u0010\u0014J2\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010&2\u0006\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020+H\u0002J(\u00102\u001a\u0002032\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u0002032\u0006\u00102\u001a\u0002032\u0006\u00106\u001a\u000207H\u0002J0\u00108\u001a\u0002092\u0006\u00106\u001a\u0002072\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020+2\u0006\u0010=\u001a\u00020+ø\u0001\u0000¢\u0006\u0004\b>\u0010?J&\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u0002092\u0006\u0010E\u001a\u00020+2\u0006\u0010/\u001a\u000200J\n\u0010\n\u001a\u00020+*\u00020\u0013J\n\u0010F\u001a\u00020+*\u00020\u0013R\u0019\u0010\b\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001b\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0012¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0018\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006G"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnMeasurementHelper;", "", "orientation", "Landroidx/compose/foundation/layout/LayoutOrientation;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "arrangementSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisSize", "Landroidx/compose/foundation/layout/SizeMode;", "crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "(Landroidx/compose/foundation/layout/LayoutOrientation;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/SizeMode;Landroidx/compose/foundation/layout/CrossAxisAlignment;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getArrangementSpacing-D9Ej5fM", "()F", "F", "getCrossAxisAlignment", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCrossAxisSize", "()Landroidx/compose/foundation/layout/SizeMode;", "getHorizontalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getMeasurables", "()Ljava/util/List;", "getOrientation", "()Landroidx/compose/foundation/layout/LayoutOrientation;", "getPlaceables", "()[Landroidx/compose/ui/layout/Placeable;", "[Landroidx/compose/ui/layout/Placeable;", "rowColumnParentData", "Landroidx/compose/foundation/layout/RowColumnParentData;", "[Landroidx/compose/foundation/layout/RowColumnParentData;", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "getCrossAxisPosition", "", "placeable", "parentData", "crossAxisLayoutSize", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "beforeCrossAxisAlignmentLine", "mainAxisPositions", "", "mainAxisLayoutSize", "childrenMainAxisSize", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "measureWithoutPlacing", "Landroidx/compose/foundation/layout/RowColumnMeasureHelperResult;", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "Landroidx/compose/ui/unit/Constraints;", "startIndex", "endIndex", "measureWithoutPlacing-_EkL_-Y", "(Landroidx/compose/ui/layout/MeasureScope;JII)Landroidx/compose/foundation/layout/RowColumnMeasureHelperResult;", "placeHelper", "", "placeableScope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "measureResult", "crossAxisOffset", "mainAxisSize", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RowColumnMeasurementHelper {
    public static final int $stable = 8;
    private final float arrangementSpacing;
    private final androidx.compose.foundation.layout.CrossAxisAlignment crossAxisAlignment;
    private final androidx.compose.foundation.layout.SizeMode crossAxisSize;
    private final androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement;
    private final java.util.List<androidx.compose.ui.layout.Measurable> measurables;
    private final androidx.compose.foundation.layout.LayoutOrientation orientation;
    private final androidx.compose.ui.layout.Placeable[] placeables;
    private final androidx.compose.foundation.layout.RowColumnParentData[] rowColumnParentData;
    private final androidx.compose.foundation.layout.Arrangement.Vertical verticalArrangement;

    public /* synthetic */ RowColumnMeasurementHelper(androidx.compose.foundation.layout.LayoutOrientation layoutOrientation, androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, androidx.compose.foundation.layout.Arrangement.Vertical vertical, float f, androidx.compose.foundation.layout.SizeMode sizeMode, androidx.compose.foundation.layout.CrossAxisAlignment crossAxisAlignment, java.util.List list, androidx.compose.ui.layout.Placeable[] placeableArr, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(layoutOrientation, horizontal, vertical, f, sizeMode, crossAxisAlignment, list, placeableArr);
    }

    /* JADX INFO: renamed from: getArrangementSpacing-D9Ej5fM, reason: not valid java name and from getter */
    public final float getArrangementSpacing() {
        return this.arrangementSpacing;
    }

    public final androidx.compose.foundation.layout.CrossAxisAlignment getCrossAxisAlignment() {
        return this.crossAxisAlignment;
    }

    public final androidx.compose.foundation.layout.SizeMode getCrossAxisSize() {
        return this.crossAxisSize;
    }

    public final androidx.compose.foundation.layout.Arrangement.Horizontal getHorizontalArrangement() {
        return this.horizontalArrangement;
    }

    public final java.util.List<androidx.compose.ui.layout.Measurable> getMeasurables() {
        return this.measurables;
    }

    public final androidx.compose.foundation.layout.LayoutOrientation getOrientation() {
        return this.orientation;
    }

    public final androidx.compose.ui.layout.Placeable[] getPlaceables() {
        return this.placeables;
    }

    public final androidx.compose.foundation.layout.Arrangement.Vertical getVerticalArrangement() {
        return this.verticalArrangement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private RowColumnMeasurementHelper(androidx.compose.foundation.layout.LayoutOrientation layoutOrientation, androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, androidx.compose.foundation.layout.Arrangement.Vertical vertical, float f, androidx.compose.foundation.layout.SizeMode sizeMode, androidx.compose.foundation.layout.CrossAxisAlignment crossAxisAlignment, java.util.List<? extends androidx.compose.ui.layout.Measurable> list, androidx.compose.ui.layout.Placeable[] placeableArr) {
        this.orientation = layoutOrientation;
        this.horizontalArrangement = horizontal;
        this.verticalArrangement = vertical;
        this.arrangementSpacing = f;
        this.crossAxisSize = sizeMode;
        this.crossAxisAlignment = crossAxisAlignment;
        this.measurables = list;
        this.placeables = placeableArr;
        int size = list.size();
        androidx.compose.foundation.layout.RowColumnParentData[] rowColumnParentDataArr = new androidx.compose.foundation.layout.RowColumnParentData[size];
        for (int i = 0; i < size; i++) {
            rowColumnParentDataArr[i] = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(this.measurables.get(i));
        }
        this.rowColumnParentData = rowColumnParentDataArr;
    }

    public final int mainAxisSize(androidx.compose.ui.layout.Placeable placeable) {
        return this.orientation == androidx.compose.foundation.layout.LayoutOrientation.Horizontal ? placeable.getWidth() : placeable.getHeight();
    }

    public final int crossAxisSize(androidx.compose.ui.layout.Placeable placeable) {
        return this.orientation == androidx.compose.foundation.layout.LayoutOrientation.Horizontal ? placeable.getHeight() : placeable.getWidth();
    }

    /* JADX INFO: renamed from: measureWithoutPlacing-_EkL_-Y, reason: not valid java name */
    public final androidx.compose.foundation.layout.RowColumnMeasureHelperResult m655measureWithoutPlacing_EkL_Y(androidx.compose.ui.layout.MeasureScope measureScope, long constraints, int startIndex, int endIndex) {
        int iM5753getMinWidthimpl;
        int i;
        int i2;
        int iCoerceIn;
        int iMax;
        int i3;
        int iMax2;
        long j;
        int i4 = endIndex;
        long jM595constructorimpl = androidx.compose.foundation.layout.OrientationIndependentConstraints.m595constructorimpl(constraints, this.orientation);
        long j2 = measureScope.mo371roundToPx0680j_4(this.arrangementSpacing);
        int i5 = i4 - startIndex;
        long j3 = 0;
        int i6 = startIndex;
        long jMainAxisSize = 0;
        float f = 0.0f;
        int i7 = 0;
        int iMax3 = 0;
        int i8 = 0;
        boolean z = false;
        while (true) {
            boolean z2 = true;
            if (i6 >= i4) {
                break;
            }
            androidx.compose.ui.layout.Measurable measurable = this.measurables.get(i6);
            androidx.compose.foundation.layout.RowColumnParentData rowColumnParentData = this.rowColumnParentData[i6];
            float weight = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(rowColumnParentData);
            if (weight > 0.0f) {
                f += weight;
                i8++;
                i6 = i6;
                j = j3;
            } else {
                int iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(jM595constructorimpl);
                androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = this.placeables[i6];
                if (placeableMo4744measureBRTryo0 == null) {
                    placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(androidx.compose.foundation.layout.OrientationIndependentConstraints.m608toBoxConstraintsOenEA2s(androidx.compose.foundation.layout.OrientationIndependentConstraints.m597copyyUG9Ft0$default(jM595constructorimpl, 0, iM5751getMaxWidthimpl == Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) kotlin.ranges.RangesKt.coerceAtLeast(((long) iM5751getMaxWidthimpl) - jMainAxisSize, j3), 0, 0, 8, null), this.orientation));
                }
                j = 0;
                int iMin = java.lang.Math.min((int) j2, (int) kotlin.ranges.RangesKt.coerceAtLeast((((long) iM5751getMaxWidthimpl) - jMainAxisSize) - ((long) mainAxisSize(placeableMo4744measureBRTryo0)), 0L));
                jMainAxisSize += (long) (mainAxisSize(placeableMo4744measureBRTryo0) + iMin);
                int iMax4 = java.lang.Math.max(iMax3, crossAxisSize(placeableMo4744measureBRTryo0));
                if (!z && !androidx.compose.foundation.layout.RowColumnImplKt.isRelative(rowColumnParentData)) {
                    z2 = false;
                }
                this.placeables[i6] = placeableMo4744measureBRTryo0;
                i7 = iMin;
                iMax3 = iMax4;
                z = z2;
            }
            j3 = j;
            i6++;
        }
        long j4 = j3;
        if (i8 == 0) {
            jMainAxisSize -= (long) i7;
            i = i5;
            i2 = 0;
            iCoerceIn = 0;
        } else {
            if (f > 0.0f && androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(jM595constructorimpl) != Integer.MAX_VALUE) {
                iM5753getMinWidthimpl = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(jM595constructorimpl);
            } else {
                iM5753getMinWidthimpl = androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(jM595constructorimpl);
            }
            long j5 = j2 * ((long) (i8 - 1));
            long jCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((((long) iM5753getMinWidthimpl) - jMainAxisSize) - j5, j4);
            float f2 = f > 0.0f ? jCoerceAtLeast / f : 0.0f;
            java.util.Iterator<java.lang.Integer> it = kotlin.ranges.RangesKt.until(startIndex, endIndex).iterator();
            int iRoundToInt = 0;
            while (it.hasNext()) {
                iRoundToInt += kotlin.math.MathKt.roundToInt(androidx.compose.foundation.layout.RowColumnImplKt.getWeight(this.rowColumnParentData[((kotlin.collections.IntIterator) it).nextInt()]) * f2);
            }
            long j6 = jCoerceAtLeast - ((long) iRoundToInt);
            int i9 = startIndex;
            int iMainAxisSize = 0;
            while (i9 < i4) {
                if (this.placeables[i9] == null) {
                    androidx.compose.ui.layout.Measurable measurable2 = this.measurables.get(i9);
                    androidx.compose.foundation.layout.RowColumnParentData rowColumnParentData2 = this.rowColumnParentData[i9];
                    float weight2 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(rowColumnParentData2);
                    if (weight2 <= 0.0f) {
                        throw new java.lang.IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                    int sign = kotlin.math.MathKt.getSign(j6);
                    j6 -= (long) sign;
                    int iMax5 = java.lang.Math.max(0, kotlin.math.MathKt.roundToInt(weight2 * f2) + sign);
                    androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo1 = measurable2.mo4744measureBRTryo0(androidx.compose.foundation.layout.OrientationIndependentConstraints.m608toBoxConstraintsOenEA2s(androidx.compose.foundation.layout.OrientationIndependentConstraints.m593constructorimpl((!androidx.compose.foundation.layout.RowColumnImplKt.getFill(rowColumnParentData2) || iMax5 == Integer.MAX_VALUE) ? 0 : iMax5, iMax5, 0, androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(jM595constructorimpl)), this.orientation));
                    iMainAxisSize += mainAxisSize(placeableMo4744measureBRTryo1);
                    iMax3 = java.lang.Math.max(iMax3, crossAxisSize(placeableMo4744measureBRTryo1));
                    boolean z3 = z || androidx.compose.foundation.layout.RowColumnImplKt.isRelative(rowColumnParentData2);
                    this.placeables[i9] = placeableMo4744measureBRTryo1;
                    z = z3;
                }
                i9++;
                i5 = i5;
                i4 = endIndex;
                f2 = f2;
            }
            i = i5;
            i2 = 0;
            iCoerceIn = (int) kotlin.ranges.RangesKt.coerceIn(((long) iMainAxisSize) + j5, 0L, ((long) androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(jM595constructorimpl)) - jMainAxisSize);
        }
        if (z) {
            int iMax6 = i2;
            iMax = iMax6;
            for (int i10 = startIndex; i10 < endIndex; i10++) {
                androidx.compose.ui.layout.Placeable placeable = this.placeables[i10];
                kotlin.jvm.internal.Intrinsics.checkNotNull(placeable);
                androidx.compose.foundation.layout.CrossAxisAlignment crossAxisAlignment = androidx.compose.foundation.layout.RowColumnImplKt.getCrossAxisAlignment(this.rowColumnParentData[i10]);
                java.lang.Integer numCalculateAlignmentLinePosition$foundation_layout_release = crossAxisAlignment != null ? crossAxisAlignment.calculateAlignmentLinePosition$foundation_layout_release(placeable) : null;
                if (numCalculateAlignmentLinePosition$foundation_layout_release != null) {
                    java.lang.Integer num = numCalculateAlignmentLinePosition$foundation_layout_release;
                    int iIntValue = num.intValue();
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = i2;
                    }
                    iMax6 = java.lang.Math.max(iMax6, iIntValue);
                    int iCrossAxisSize = crossAxisSize(placeable);
                    int iIntValue2 = num.intValue();
                    if (iIntValue2 == Integer.MIN_VALUE) {
                        iIntValue2 = crossAxisSize(placeable);
                    }
                    iMax = java.lang.Math.max(iMax, iCrossAxisSize - iIntValue2);
                }
            }
            i3 = iMax6;
        } else {
            iMax = i2;
            i3 = iMax;
        }
        int iMax7 = java.lang.Math.max((int) kotlin.ranges.RangesKt.coerceAtLeast(jMainAxisSize + ((long) iCoerceIn), 0L), androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(jM595constructorimpl));
        if (androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(jM595constructorimpl) == Integer.MAX_VALUE || this.crossAxisSize != androidx.compose.foundation.layout.SizeMode.Expand) {
            iMax2 = java.lang.Math.max(iMax3, java.lang.Math.max(androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(jM595constructorimpl), iMax + i3));
        } else {
            iMax2 = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(jM595constructorimpl);
        }
        int i11 = i;
        int[] iArr = new int[i11];
        for (int i12 = i2; i12 < i11; i12++) {
            iArr[i12] = i2;
        }
        int[] iArr2 = new int[i11];
        for (int i13 = i2; i13 < i11; i13++) {
            androidx.compose.ui.layout.Placeable placeable2 = this.placeables[i13 + startIndex];
            kotlin.jvm.internal.Intrinsics.checkNotNull(placeable2);
            iArr2[i13] = mainAxisSize(placeable2);
        }
        return new androidx.compose.foundation.layout.RowColumnMeasureHelperResult(iMax2, iMax7, startIndex, endIndex, i3, mainAxisPositions(iMax7, iArr2, iArr, measureScope));
    }

    private final int[] mainAxisPositions(int mainAxisLayoutSize, int[] childrenMainAxisSize, int[] mainAxisPositions, androidx.compose.ui.layout.MeasureScope measureScope) {
        if (this.orientation == androidx.compose.foundation.layout.LayoutOrientation.Vertical) {
            androidx.compose.foundation.layout.Arrangement.Vertical vertical = this.verticalArrangement;
            if (vertical == null) {
                throw new java.lang.IllegalArgumentException("null verticalArrangement in Column".toString());
            }
            vertical.arrange(measureScope, mainAxisLayoutSize, childrenMainAxisSize, mainAxisPositions);
        } else {
            androidx.compose.foundation.layout.Arrangement.Horizontal horizontal = this.horizontalArrangement;
            if (horizontal == null) {
                throw new java.lang.IllegalArgumentException("null horizontalArrangement in Row".toString());
            }
            horizontal.arrange(measureScope, mainAxisLayoutSize, childrenMainAxisSize, measureScope.getLayoutDirection(), mainAxisPositions);
        }
        return mainAxisPositions;
    }

    private final int getCrossAxisPosition(androidx.compose.ui.layout.Placeable placeable, androidx.compose.foundation.layout.RowColumnParentData parentData, int crossAxisLayoutSize, androidx.compose.ui.unit.LayoutDirection layoutDirection, int beforeCrossAxisAlignmentLine) {
        androidx.compose.foundation.layout.CrossAxisAlignment crossAxisAlignment;
        if (parentData == null || (crossAxisAlignment = parentData.getCrossAxisAlignment()) == null) {
            crossAxisAlignment = this.crossAxisAlignment;
        }
        int iCrossAxisSize = crossAxisLayoutSize - crossAxisSize(placeable);
        if (this.orientation == androidx.compose.foundation.layout.LayoutOrientation.Horizontal) {
            layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr;
        }
        return crossAxisAlignment.align$foundation_layout_release(iCrossAxisSize, layoutDirection, placeable, beforeCrossAxisAlignmentLine);
    }

    public final void placeHelper(androidx.compose.ui.layout.Placeable.PlacementScope placeableScope, androidx.compose.foundation.layout.RowColumnMeasureHelperResult measureResult, int crossAxisOffset, androidx.compose.ui.unit.LayoutDirection layoutDirection) {
        int endIndex = measureResult.getEndIndex();
        for (int startIndex = measureResult.getStartIndex(); startIndex < endIndex; startIndex++) {
            androidx.compose.ui.layout.Placeable placeable = this.placeables[startIndex];
            kotlin.jvm.internal.Intrinsics.checkNotNull(placeable);
            int[] mainAxisPositions = measureResult.getMainAxisPositions();
            java.lang.Object parentData = this.measurables.get(startIndex).getParentData();
            int crossAxisPosition = getCrossAxisPosition(placeable, parentData instanceof androidx.compose.foundation.layout.RowColumnParentData ? (androidx.compose.foundation.layout.RowColumnParentData) parentData : null, measureResult.getCrossAxisSize(), layoutDirection, measureResult.getBeforeCrossAxisAlignmentLine()) + crossAxisOffset;
            if (this.orientation == androidx.compose.foundation.layout.LayoutOrientation.Horizontal) {
                androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placeableScope, placeable, mainAxisPositions[startIndex - measureResult.getStartIndex()], crossAxisPosition, 0.0f, 4, null);
            } else {
                androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placeableScope, placeable, crossAxisPosition, mainAxisPositions[startIndex - measureResult.getStartIndex()], 0.0f, 4, null);
            }
        }
    }
}
