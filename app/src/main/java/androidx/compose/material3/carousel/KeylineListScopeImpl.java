package androidx.compose.material3.carousel;

/* JADX INFO: compiled from: Keyline.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016JL\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0002J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aJ\u001e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\u0018\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J \u0010\u001f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Landroidx/compose/material3/carousel/KeylineListScopeImpl;", "Landroidx/compose/material3/carousel/KeylineListScope;", "()V", "firstFocalIndex", "", "focalItemSize", "", "pivotIndex", "pivotOffset", "tmpKeylines", "", "Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;", "add", "", "size", "isAnchor", "", "createKeylinesWithPivot", "", "Landroidx/compose/material3/carousel/Keyline;", "lastFocalIndex", "itemMainAxisSize", "carouselMainAxisSize", "createWithAlignment", "Landroidx/compose/material3/carousel/KeylineList;", "carouselAlignment", "Landroidx/compose/material3/carousel/CarouselAlignment;", "createWithPivot", "findLastFocalIndex", "isCutoffLeft", androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.S_WAVE_OFFSET, "isCutoffRight", "TmpKeyline", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class KeylineListScopeImpl implements androidx.compose.material3.carousel.KeylineListScope {
    private float focalItemSize;
    private float pivotOffset;
    private int firstFocalIndex = -1;
    private int pivotIndex = -1;
    private final java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline> tmpKeylines = new java.util.ArrayList();

    /* JADX INFO: compiled from: Keyline.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.compose.material3.carousel.CarouselAlignment.values().length];
            try {
                iArr[androidx.compose.material3.carousel.CarouselAlignment.Start.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.material3.carousel.CarouselAlignment.Center.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.material3.carousel.CarouselAlignment.End.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean isCutoffLeft(float size, float offset) {
        float f = size / 2;
        return offset - f < 0.0f && offset + f > 0.0f;
    }

    private final boolean isCutoffRight(float size, float offset, float carouselMainAxisSize) {
        float f = size / 2;
        return offset - f < carouselMainAxisSize && offset + f > carouselMainAxisSize;
    }

    /* JADX INFO: compiled from: Keyline.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;", "", "size", "", "isAnchor", "", "(FZ)V", "()Z", "getSize", "()F", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final /* data */ class TmpKeyline {
        private final boolean isAnchor;
        private final float size;

        public static /* synthetic */ androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline copy$default(androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline tmpKeyline, float f, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                f = tmpKeyline.size;
            }
            if ((i & 2) != 0) {
                z = tmpKeyline.isAnchor;
            }
            return tmpKeyline.copy(f, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsAnchor() {
            return this.isAnchor;
        }

        public final androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline copy(float size, boolean isAnchor) {
            return new androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline(size, isAnchor);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline)) {
                return false;
            }
            androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline tmpKeyline = (androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline) other;
            return java.lang.Float.compare(this.size, tmpKeyline.size) == 0 && this.isAnchor == tmpKeyline.isAnchor;
        }

        public final float getSize() {
            return this.size;
        }

        public int hashCode() {
            return (java.lang.Float.hashCode(this.size) * 31) + java.lang.Boolean.hashCode(this.isAnchor);
        }

        public final boolean isAnchor() {
            return this.isAnchor;
        }

        public java.lang.String toString() {
            return "TmpKeyline(size=" + this.size + ", isAnchor=" + this.isAnchor + ')';
        }

        public TmpKeyline(float f, boolean z) {
            this.size = f;
            this.isAnchor = z;
        }
    }

    @Override // androidx.compose.material3.carousel.KeylineListScope
    public void add(float size, boolean isAnchor) {
        this.tmpKeylines.add(new androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline(size, isAnchor));
        if (size > this.focalItemSize) {
            this.firstFocalIndex = kotlin.collections.CollectionsKt.getLastIndex(this.tmpKeylines);
            this.focalItemSize = size;
        }
    }

    public final androidx.compose.material3.carousel.KeylineList createWithPivot(float carouselMainAxisSize, int pivotIndex, float pivotOffset) {
        return new androidx.compose.material3.carousel.KeylineList(createKeylinesWithPivot(pivotIndex, pivotOffset, this.firstFocalIndex, findLastFocalIndex(), this.focalItemSize, carouselMainAxisSize, this.tmpKeylines));
    }

    public final androidx.compose.material3.carousel.KeylineList createWithAlignment(float carouselMainAxisSize, androidx.compose.material3.carousel.CarouselAlignment carouselAlignment) {
        float f;
        float f2;
        int iFindLastFocalIndex = findLastFocalIndex();
        int i = this.firstFocalIndex;
        int i2 = iFindLastFocalIndex - i;
        this.pivotIndex = i;
        int i3 = androidx.compose.material3.carousel.KeylineListScopeImpl.WhenMappings.$EnumSwitchMapping$0[carouselAlignment.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                float f3 = 2;
                f2 = (carouselMainAxisSize / f3) - ((this.focalItemSize / f3) * i2);
            } else {
                if (i3 != 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                f = carouselMainAxisSize - (this.focalItemSize / 2);
            }
            this.pivotOffset = f2;
            return new androidx.compose.material3.carousel.KeylineList(createKeylinesWithPivot(this.pivotIndex, f2, this.firstFocalIndex, iFindLastFocalIndex, this.focalItemSize, carouselMainAxisSize, this.tmpKeylines));
        }
        f = this.focalItemSize / 2;
        f2 = f;
        this.pivotOffset = f2;
        return new androidx.compose.material3.carousel.KeylineList(createKeylinesWithPivot(this.pivotIndex, f2, this.firstFocalIndex, iFindLastFocalIndex, this.focalItemSize, carouselMainAxisSize, this.tmpKeylines));
    }

    private final int findLastFocalIndex() {
        int i = this.firstFocalIndex;
        while (i < kotlin.collections.CollectionsKt.getLastIndex(this.tmpKeylines)) {
            int i2 = i + 1;
            if (this.tmpKeylines.get(i2).getSize() != this.focalItemSize) {
                break;
            }
            i = i2;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059  */
    /* JADX WARN: Code duplicated, block: B:18:0x008d  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:33:0x0121  */
    /* JADX WARN: Code duplicated, block: B:34:0x012b  */
    /* JADX WARN: Code duplicated, block: B:39:0x013a  */
    private final java.util.List<androidx.compose.material3.carousel.Keyline> createKeylinesWithPivot(int pivotIndex, float pivotOffset, int firstFocalIndex, int lastFocalIndex, float itemMainAxisSize, float carouselMainAxisSize, java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline> tmpKeylines) {
        float f;
        float size;
        boolean z;
        float f2;
        float f3;
        float size2;
        java.util.Iterator<java.lang.Integer> it;
        float f4;
        boolean z2;
        float size3;
        java.util.Iterator<java.lang.Integer> it2;
        float f5;
        int iNextInt;
        androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline tmpKeyline;
        float size4;
        boolean z3;
        float size5;
        boolean z4;
        int iNextInt2;
        androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline tmpKeyline2;
        float size6;
        float size7;
        boolean z5;
        androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline tmpKeyline3 = tmpKeylines.get(pivotIndex);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (!isCutoffLeft(tmpKeyline3.getSize(), pivotOffset)) {
            if (isCutoffRight(tmpKeyline3.getSize(), pivotOffset, carouselMainAxisSize)) {
                size = ((tmpKeyline3.getSize() / 2) + pivotOffset) - carouselMainAxisSize;
            } else {
                f = 0.0f;
            }
            float size8 = tmpKeyline3.getSize();
            if (firstFocalIndex <= pivotIndex || pivotIndex > lastFocalIndex) {
                z = false;
            } else {
                z = true;
            }
            arrayList.add(new androidx.compose.material3.carousel.Keyline(size8, pivotOffset, pivotOffset, z, tmpKeyline3.isAnchor(), true, f));
            f2 = 2;
            f3 = itemMainAxisSize / f2;
            size2 = pivotOffset - f3;
            it = kotlin.ranges.RangesKt.downTo(pivotIndex - 1, 0).iterator();
            f4 = size2;
            while (it.hasNext()) {
                iNextInt2 = ((kotlin.collections.IntIterator) it).nextInt();
                tmpKeyline2 = tmpKeylines.get(iNextInt2);
                size6 = size2 - (tmpKeyline2.getSize() / f2);
                float f6 = f4 - f3;
                if (isCutoffLeft(tmpKeyline2.getSize(), size6)) {
                    size7 = size6 - (tmpKeyline2.getSize() / f2);
                } else {
                    size7 = 0.0f;
                }
                float size9 = tmpKeyline2.getSize();
                if (firstFocalIndex <= iNextInt2 || iNextInt2 > lastFocalIndex) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                arrayList.add(0, new androidx.compose.material3.carousel.Keyline(size9, size6, f6, z5, tmpKeyline2.isAnchor(), false, size7));
                size2 -= tmpKeyline2.getSize();
                f4 -= itemMainAxisSize;
            }
            z2 = false;
            size3 = pivotOffset + f3;
            it2 = kotlin.ranges.RangesKt.until(pivotIndex + 1, tmpKeylines.size()).iterator();
            f5 = size3;
            while (it2.hasNext()) {
                iNextInt = ((kotlin.collections.IntIterator) it2).nextInt();
                tmpKeyline = tmpKeylines.get(iNextInt);
                size4 = (tmpKeyline.getSize() / f2) + size3;
                float f7 = f5 + f3;
                z3 = z2;
                if (isCutoffRight(tmpKeyline.getSize(), size4, carouselMainAxisSize)) {
                    size5 = ((tmpKeyline.getSize() / f2) + size4) - carouselMainAxisSize;
                } else {
                    size5 = 0.0f;
                }
                float size10 = tmpKeyline.getSize();
                if (firstFocalIndex <= iNextInt || iNextInt > lastFocalIndex) {
                    z4 = z3;
                } else {
                    z4 = true;
                }
                arrayList.add(new androidx.compose.material3.carousel.Keyline(size10, size4, f7, z4, tmpKeyline.isAnchor(), false, size5));
                size3 += tmpKeyline.getSize();
                f5 += itemMainAxisSize;
                z2 = z3;
            }
            return arrayList;
        }
        size = pivotOffset - (tmpKeyline3.getSize() / 2);
        f = size;
        float size11 = tmpKeyline3.getSize();
        if (firstFocalIndex <= pivotIndex) {
            z = false;
        } else {
            z = false;
        }
        arrayList.add(new androidx.compose.material3.carousel.Keyline(size11, pivotOffset, pivotOffset, z, tmpKeyline3.isAnchor(), true, f));
        f2 = 2;
        f3 = itemMainAxisSize / f2;
        size2 = pivotOffset - f3;
        it = kotlin.ranges.RangesKt.downTo(pivotIndex - 1, 0).iterator();
        f4 = size2;
        while (it.hasNext()) {
            iNextInt2 = ((kotlin.collections.IntIterator) it).nextInt();
            tmpKeyline2 = tmpKeylines.get(iNextInt2);
            size6 = size2 - (tmpKeyline2.getSize() / f2);
            float f8 = f4 - f3;
            if (isCutoffLeft(tmpKeyline2.getSize(), size6)) {
                size7 = size6 - (tmpKeyline2.getSize() / f2);
            } else {
                size7 = 0.0f;
            }
            float size12 = tmpKeyline2.getSize();
            if (firstFocalIndex <= iNextInt2) {
                z5 = false;
            } else {
                z5 = false;
            }
            arrayList.add(0, new androidx.compose.material3.carousel.Keyline(size12, size6, f8, z5, tmpKeyline2.isAnchor(), false, size7));
            size2 -= tmpKeyline2.getSize();
            f4 -= itemMainAxisSize;
        }
        z2 = false;
        size3 = pivotOffset + f3;
        it2 = kotlin.ranges.RangesKt.until(pivotIndex + 1, tmpKeylines.size()).iterator();
        f5 = size3;
        while (it2.hasNext()) {
            iNextInt = ((kotlin.collections.IntIterator) it2).nextInt();
            tmpKeyline = tmpKeylines.get(iNextInt);
            size4 = (tmpKeyline.getSize() / f2) + size3;
            float f9 = f5 + f3;
            z3 = z2;
            if (isCutoffRight(tmpKeyline.getSize(), size4, carouselMainAxisSize)) {
                size5 = ((tmpKeyline.getSize() / f2) + size4) - carouselMainAxisSize;
            } else {
                size5 = 0.0f;
            }
            float size13 = tmpKeyline.getSize();
            if (firstFocalIndex <= iNextInt) {
                z4 = z3;
            } else {
                z4 = z3;
            }
            arrayList.add(new androidx.compose.material3.carousel.Keyline(size13, size4, f9, z4, tmpKeyline.isAnchor(), false, size5));
            size3 += tmpKeyline.getSize();
            f5 += itemMainAxisSize;
            z2 = z3;
        }
        return arrayList;
    }
}
