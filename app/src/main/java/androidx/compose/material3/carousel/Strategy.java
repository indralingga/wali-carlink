package androidx.compose.material3.carousel;

/* JADX INFO: compiled from: Strategy.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014BK\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\rJ'\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/carousel/Strategy;", "", "defaultKeylines", "Landroidx/compose/material3/carousel/KeylineList;", "startKeylineSteps", "", "endKeylineSteps", "startShiftDistance", "", "endShiftDistance", "startShiftPoints", "Landroidx/collection/FloatList;", "endShiftPoints", "(Landroidx/compose/material3/carousel/KeylineList;Ljava/util/List;Ljava/util/List;FFLandroidx/collection/FloatList;Landroidx/collection/FloatList;)V", "getKeylineListForScrollOffset", "scrollOffset", "maxScrollOffset", "roundToNearestStep", "", "getKeylineListForScrollOffset$material3_release", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Strategy {
    private final androidx.compose.material3.carousel.KeylineList defaultKeylines;
    private final java.util.List<androidx.compose.material3.carousel.KeylineList> endKeylineSteps;
    private final float endShiftDistance;
    private final androidx.collection.FloatList endShiftPoints;
    private final java.util.List<androidx.compose.material3.carousel.KeylineList> startKeylineSteps;
    private final float startShiftDistance;
    private final androidx.collection.FloatList startShiftPoints;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.material3.carousel.Strategy.Companion INSTANCE = new androidx.compose.material3.carousel.Strategy.Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ Strategy(androidx.compose.material3.carousel.KeylineList keylineList, java.util.List list, java.util.List list2, float f, float f2, androidx.collection.FloatList floatList, androidx.collection.FloatList floatList2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(keylineList, list, list2, f, f2, floatList, floatList2);
    }

    private Strategy(androidx.compose.material3.carousel.KeylineList keylineList, java.util.List<androidx.compose.material3.carousel.KeylineList> list, java.util.List<androidx.compose.material3.carousel.KeylineList> list2, float f, float f2, androidx.collection.FloatList floatList, androidx.collection.FloatList floatList2) {
        this.defaultKeylines = keylineList;
        this.startKeylineSteps = list;
        this.endKeylineSteps = list2;
        this.startShiftDistance = f;
        this.endShiftDistance = f2;
        this.startShiftPoints = floatList;
        this.endShiftPoints = floatList2;
    }

    public static /* synthetic */ androidx.compose.material3.carousel.KeylineList getKeylineListForScrollOffset$material3_release$default(androidx.compose.material3.carousel.Strategy strategy, float f, float f2, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return strategy.getKeylineListForScrollOffset$material3_release(f, f2, z);
    }

    public final androidx.compose.material3.carousel.KeylineList getKeylineListForScrollOffset$material3_release(float scrollOffset, float maxScrollOffset, boolean roundToNearestStep) {
        int toStepIndex;
        float f = this.startShiftDistance;
        float f2 = maxScrollOffset - this.endShiftDistance;
        if (f <= scrollOffset && scrollOffset <= f2) {
            return this.defaultKeylines;
        }
        float fLerp = androidx.compose.material3.carousel.StrategyKt.lerp(1.0f, 0.0f, 0.0f, f, scrollOffset);
        androidx.collection.FloatList floatList = this.startShiftPoints;
        java.util.List<androidx.compose.material3.carousel.KeylineList> list = this.startKeylineSteps;
        if (scrollOffset > f2) {
            fLerp = androidx.compose.material3.carousel.StrategyKt.lerp(0.0f, 1.0f, f2, maxScrollOffset, scrollOffset);
            floatList = this.endShiftPoints;
            list = this.endKeylineSteps;
        }
        androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange shiftPointRange = INSTANCE.getShiftPointRange(list.size(), floatList, fLerp);
        if (roundToNearestStep) {
            if (kotlin.math.MathKt.roundToInt(shiftPointRange.getSteppedInterpolation()) == 0) {
                toStepIndex = shiftPointRange.getFromStepIndex();
            } else {
                toStepIndex = shiftPointRange.getToStepIndex();
            }
            return list.get(toStepIndex);
        }
        return androidx.compose.material3.carousel.StrategyKt.lerp(list.get(shiftPointRange.getFromStepIndex()), list.get(shiftPointRange.getToStepIndex()), shiftPointRange.getSteppedInterpolation());
    }

    /* JADX INFO: compiled from: Strategy.kt */
    @kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001!B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J&\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J(\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f*\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¨\u0006\""}, d2 = {"Landroidx/compose/material3/carousel/Strategy$Companion;", "", "()V", "create", "Landroidx/compose/material3/carousel/Strategy;", "carouselMainAxisSize", "", "keylineList", "Landroidx/compose/material3/carousel/KeylineList;", "create$material3_release", "getEndKeylineSteps", "", "defaultKeylines", "getShiftPointRange", "Landroidx/compose/material3/carousel/Strategy$Companion$ShiftPointRange;", "stepsCount", "", "shiftPoint", "Landroidx/collection/FloatList;", "interpolation", "getStartKeylineSteps", "getStepInterpolationPoints", "totalShiftDistance", "steps", "isShiftingLeft", "", "moveKeylineAndCreateShiftedKeylineList", androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_FROM, "srcIndex", "dstIndex", "move", "", "Landroidx/compose/material3/carousel/Keyline;", "ShiftPointRange", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final androidx.compose.material3.carousel.Strategy create$material3_release(float carouselMainAxisSize, androidx.compose.material3.carousel.KeylineList keylineList) {
            java.util.List<androidx.compose.material3.carousel.KeylineList> startKeylineSteps = getStartKeylineSteps(keylineList, carouselMainAxisSize);
            java.util.List<androidx.compose.material3.carousel.KeylineList> endKeylineSteps = getEndKeylineSteps(keylineList, carouselMainAxisSize);
            androidx.compose.material3.carousel.KeylineList keylineList2 = keylineList;
            float unadjustedOffset = ((androidx.compose.material3.carousel.Keyline) kotlin.collections.CollectionsKt.first((java.util.List) kotlin.collections.CollectionsKt.last((java.util.List) startKeylineSteps))).getUnadjustedOffset() - ((androidx.compose.material3.carousel.Keyline) kotlin.collections.CollectionsKt.first((java.util.List) keylineList2)).getUnadjustedOffset();
            float unadjustedOffset2 = ((androidx.compose.material3.carousel.Keyline) kotlin.collections.CollectionsKt.last((java.util.List) keylineList2)).getUnadjustedOffset() - ((androidx.compose.material3.carousel.Keyline) kotlin.collections.CollectionsKt.last((java.util.List) kotlin.collections.CollectionsKt.last((java.util.List) endKeylineSteps))).getUnadjustedOffset();
            return new androidx.compose.material3.carousel.Strategy(keylineList, startKeylineSteps, endKeylineSteps, unadjustedOffset, unadjustedOffset2, getStepInterpolationPoints(unadjustedOffset, startKeylineSteps, true), getStepInterpolationPoints(unadjustedOffset2, endKeylineSteps, false), null);
        }

        private final java.util.List<androidx.compose.material3.carousel.KeylineList> getStartKeylineSteps(androidx.compose.material3.carousel.KeylineList defaultKeylines, float carouselMainAxisSize) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            arrayList.add(defaultKeylines);
            if (defaultKeylines.isFirstFocalItemAtStartOfContainer()) {
                return arrayList;
            }
            int firstNonAnchorIndex = defaultKeylines.getFirstNonAnchorIndex();
            int firstFocalIndex = defaultKeylines.getFirstFocalIndex() - firstNonAnchorIndex;
            if (firstFocalIndex <= 0 && defaultKeylines.getFirstFocal().getCutoff() > 0.0f) {
                arrayList.add(moveKeylineAndCreateShiftedKeylineList(defaultKeylines, 0, 0, carouselMainAxisSize));
                return arrayList;
            }
            for (int i = 0; i < firstFocalIndex; i++) {
                androidx.compose.material3.carousel.KeylineList keylineList = (androidx.compose.material3.carousel.KeylineList) kotlin.collections.CollectionsKt.last((java.util.List) arrayList);
                int i2 = firstNonAnchorIndex + i;
                int lastIndex = kotlin.collections.CollectionsKt.getLastIndex(defaultKeylines);
                if (i2 > 0) {
                    lastIndex = keylineList.firstIndexAfterFocalRangeWithSize(defaultKeylines.get(i2 - 1).getSize()) - 1;
                }
                arrayList.add(moveKeylineAndCreateShiftedKeylineList(keylineList, defaultKeylines.getFirstNonAnchorIndex(), lastIndex, carouselMainAxisSize));
            }
            return arrayList;
        }

        private final java.util.List<androidx.compose.material3.carousel.KeylineList> getEndKeylineSteps(androidx.compose.material3.carousel.KeylineList defaultKeylines, float carouselMainAxisSize) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            arrayList.add(defaultKeylines);
            if (defaultKeylines.isLastFocalItemAtEndOfContainer(carouselMainAxisSize)) {
                return arrayList;
            }
            int lastFocalIndex = defaultKeylines.getLastFocalIndex();
            int lastNonAnchorIndex = defaultKeylines.getLastNonAnchorIndex();
            int i = lastNonAnchorIndex - lastFocalIndex;
            if (i <= 0 && defaultKeylines.getLastFocal().getCutoff() > 0.0f) {
                arrayList.add(moveKeylineAndCreateShiftedKeylineList(defaultKeylines, 0, 0, carouselMainAxisSize));
                return arrayList;
            }
            for (int i2 = 0; i2 < i; i2++) {
                androidx.compose.material3.carousel.KeylineList keylineList = (androidx.compose.material3.carousel.KeylineList) kotlin.collections.CollectionsKt.last((java.util.List) arrayList);
                int i3 = lastNonAnchorIndex - i2;
                arrayList.add(moveKeylineAndCreateShiftedKeylineList(keylineList, defaultKeylines.getLastNonAnchorIndex(), i3 < kotlin.collections.CollectionsKt.getLastIndex(defaultKeylines) ? keylineList.lastIndexBeforeFocalRangeWithSize(defaultKeylines.get(i3 + 1).getSize()) + 1 : 0, carouselMainAxisSize));
            }
            return arrayList;
        }

        private final androidx.compose.material3.carousel.KeylineList moveKeylineAndCreateShiftedKeylineList(final androidx.compose.material3.carousel.KeylineList from, final int srcIndex, final int dstIndex, float carouselMainAxisSize) {
            int i = srcIndex > dstIndex ? 1 : -1;
            return androidx.compose.material3.carousel.KeylineKt.keylineListOf(carouselMainAxisSize, from.getPivotIndex() + i, from.getPivot().getOffset() + (from.get(srcIndex).getSize() * i), new kotlin.jvm.functions.Function1<androidx.compose.material3.carousel.KeylineListScope, kotlin.Unit>() { // from class: androidx.compose.material3.carousel.Strategy$Companion$moveKeylineAndCreateShiftedKeylineList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.material3.carousel.KeylineListScope keylineListScope) {
                    invoke2(keylineListScope);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.material3.carousel.KeylineListScope keylineListScope) {
                    java.util.List listMove = androidx.compose.material3.carousel.Strategy.INSTANCE.move(kotlin.collections.CollectionsKt.toMutableList((java.util.Collection) from), srcIndex, dstIndex);
                    int size = listMove.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        androidx.compose.material3.carousel.Keyline keyline = (androidx.compose.material3.carousel.Keyline) listMove.get(i2);
                        keylineListScope.add(keyline.getSize(), keyline.isAnchor());
                    }
                }
            });
        }

        private final androidx.collection.FloatList getStepInterpolationPoints(float totalShiftDistance, java.util.List<androidx.compose.material3.carousel.KeylineList> steps, boolean isShiftingLeft) {
            float unadjustedOffset;
            androidx.collection.MutableFloatList mutableFloatListMutableFloatListOf = androidx.collection.FloatListKt.mutableFloatListOf(0.0f);
            if (totalShiftDistance == 0.0f) {
                return mutableFloatListMutableFloatListOf;
            }
            kotlin.ranges.IntRange intRangeUntil = kotlin.ranges.RangesKt.until(1, steps.size());
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            java.util.Iterator<java.lang.Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                int iNextInt = ((kotlin.collections.IntIterator) it).nextInt();
                int i = iNextInt - 1;
                androidx.compose.material3.carousel.KeylineList keylineList = steps.get(i);
                androidx.compose.material3.carousel.KeylineList keylineList2 = steps.get(iNextInt);
                if (isShiftingLeft) {
                    unadjustedOffset = ((androidx.compose.material3.carousel.Keyline) kotlin.collections.CollectionsKt.first((java.util.List) keylineList2)).getUnadjustedOffset() - ((androidx.compose.material3.carousel.Keyline) kotlin.collections.CollectionsKt.first((java.util.List) keylineList)).getUnadjustedOffset();
                } else {
                    unadjustedOffset = ((androidx.compose.material3.carousel.Keyline) kotlin.collections.CollectionsKt.last((java.util.List) keylineList)).getUnadjustedOffset() - ((androidx.compose.material3.carousel.Keyline) kotlin.collections.CollectionsKt.last((java.util.List) keylineList2)).getUnadjustedOffset();
                }
                arrayList.add(java.lang.Boolean.valueOf(mutableFloatListMutableFloatListOf.add(iNextInt == kotlin.collections.CollectionsKt.getLastIndex(steps) ? 1.0f : mutableFloatListMutableFloatListOf.get(i) + (unadjustedOffset / totalShiftDistance))));
            }
            return mutableFloatListMutableFloatListOf;
        }

        /* JADX INFO: compiled from: Strategy.kt */
        @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/carousel/Strategy$Companion$ShiftPointRange;", "", "fromStepIndex", "", "toStepIndex", "steppedInterpolation", "", "(IIF)V", "getFromStepIndex", "()I", "getSteppedInterpolation", "()F", "getToStepIndex", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        private static final /* data */ class ShiftPointRange {
            private final int fromStepIndex;
            private final float steppedInterpolation;
            private final int toStepIndex;

            public static /* synthetic */ androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange copy$default(androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange shiftPointRange, int i, int i2, float f, int i3, java.lang.Object obj) {
                if ((i3 & 1) != 0) {
                    i = shiftPointRange.fromStepIndex;
                }
                if ((i3 & 2) != 0) {
                    i2 = shiftPointRange.toStepIndex;
                }
                if ((i3 & 4) != 0) {
                    f = shiftPointRange.steppedInterpolation;
                }
                return shiftPointRange.copy(i, i2, f);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getFromStepIndex() {
                return this.fromStepIndex;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getToStepIndex() {
                return this.toStepIndex;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final float getSteppedInterpolation() {
                return this.steppedInterpolation;
            }

            public final androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange copy(int fromStepIndex, int toStepIndex, float steppedInterpolation) {
                return new androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange(fromStepIndex, toStepIndex, steppedInterpolation);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange)) {
                    return false;
                }
                androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange shiftPointRange = (androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange) other;
                return this.fromStepIndex == shiftPointRange.fromStepIndex && this.toStepIndex == shiftPointRange.toStepIndex && java.lang.Float.compare(this.steppedInterpolation, shiftPointRange.steppedInterpolation) == 0;
            }

            public final int getFromStepIndex() {
                return this.fromStepIndex;
            }

            public final float getSteppedInterpolation() {
                return this.steppedInterpolation;
            }

            public final int getToStepIndex() {
                return this.toStepIndex;
            }

            public int hashCode() {
                return (((java.lang.Integer.hashCode(this.fromStepIndex) * 31) + java.lang.Integer.hashCode(this.toStepIndex)) * 31) + java.lang.Float.hashCode(this.steppedInterpolation);
            }

            public java.lang.String toString() {
                return "ShiftPointRange(fromStepIndex=" + this.fromStepIndex + ", toStepIndex=" + this.toStepIndex + ", steppedInterpolation=" + this.steppedInterpolation + ')';
            }

            public ShiftPointRange(int i, int i2, float f) {
                this.fromStepIndex = i;
                this.toStepIndex = i2;
                this.steppedInterpolation = f;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange getShiftPointRange(int stepsCount, androidx.collection.FloatList shiftPoint, float interpolation) {
            float f = shiftPoint.get(0);
            java.util.Iterator<java.lang.Integer> it = kotlin.ranges.RangesKt.until(1, stepsCount).iterator();
            while (it.hasNext()) {
                int iNextInt = ((kotlin.collections.IntIterator) it).nextInt();
                float f2 = shiftPoint.get(iNextInt);
                if (interpolation <= f2) {
                    return new androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange(iNextInt - 1, iNextInt, androidx.compose.material3.carousel.StrategyKt.lerp(0.0f, 1.0f, f, f2, interpolation));
                }
                f = f2;
            }
            return new androidx.compose.material3.carousel.Strategy.Companion.ShiftPointRange(0, 0, 0.0f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final java.util.List<androidx.compose.material3.carousel.Keyline> move(java.util.List<androidx.compose.material3.carousel.Keyline> list, int i, int i2) {
            androidx.compose.material3.carousel.Keyline keyline = list.get(i);
            list.remove(i);
            list.add(i2, keyline);
            return list;
        }
    }
}
