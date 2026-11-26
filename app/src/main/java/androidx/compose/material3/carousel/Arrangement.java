package androidx.compose.material3.carousel;

/* JADX INFO: compiled from: Arrangement.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0015"}, d2 = {"Landroidx/compose/material3/carousel/Arrangement;", "", "priority", "", "smallSize", "", "smallCount", "mediumSize", "mediumCount", "largeSize", "largeCount", "(IFIFIFI)V", "getLargeSize", "()F", "getMediumSize", "getSmallSize", "cost", "targetLargeSize", "isValid", "", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Arrangement {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.material3.carousel.Arrangement.Companion INSTANCE = new androidx.compose.material3.carousel.Arrangement.Companion(null);
    private static final float MediumItemFlexPercentage = 0.1f;
    private final int largeCount;
    private final float largeSize;
    private final int mediumCount;
    private final float mediumSize;
    private final int priority;
    private final int smallCount;
    private final float smallSize;

    private final boolean isValid() {
        int i = this.largeCount;
        if (i <= 0 || this.smallCount <= 0 || this.mediumCount <= 0) {
            return i <= 0 || this.smallCount <= 0 || this.largeSize > this.smallSize;
        }
        float f = this.largeSize;
        float f2 = this.mediumSize;
        return f > f2 && f2 > this.smallSize;
    }

    public final float getLargeSize() {
        return this.largeSize;
    }

    public final float getMediumSize() {
        return this.mediumSize;
    }

    public final float getSmallSize() {
        return this.smallSize;
    }

    public Arrangement(int i, float f, int i2, float f2, int i3, float f3, int i4) {
        this.priority = i;
        this.smallSize = f;
        this.smallCount = i2;
        this.mediumSize = f2;
        this.mediumCount = i3;
        this.largeSize = f3;
        this.largeCount = i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float cost(float targetLargeSize) {
        if (isValid()) {
            return java.lang.Math.abs(targetLargeSize - this.largeSize) * this.priority;
        }
        return Float.MAX_VALUE;
    }

    /* JADX INFO: compiled from: Arrangement.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002JH\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0012JP\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/carousel/Arrangement$Companion;", "", "()V", "MediumItemFlexPercentage", "", "calculateLargeSize", "availableSpace", "smallCount", "", "smallSize", "mediumCount", "largeCount", "findLowestCostArrangement", "Landroidx/compose/material3/carousel/Arrangement;", "targetSmallSize", "smallSizeRange", "Landroidx/annotation/FloatRange;", "smallCounts", "", "targetMediumSize", "mediumCounts", "targetLargeSize", "largeCounts", "fit", "priority", "mediumSize", "largeSize", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final float calculateLargeSize(float availableSpace, int smallCount, float smallSize, int mediumCount, int largeCount) {
            float f = mediumCount / 2.0f;
            return (availableSpace - ((smallCount + f) * smallSize)) / (largeCount + f);
        }

        private Companion() {
        }

        public final androidx.compose.material3.carousel.Arrangement findLowestCostArrangement(float availableSpace, float targetSmallSize, androidx.annotation.FloatRange smallSizeRange, int[] smallCounts, float targetMediumSize, int[] mediumCounts, float targetLargeSize, int[] largeCounts) {
            int length = largeCounts.length;
            androidx.compose.material3.carousel.Arrangement arrangement = null;
            int i = 1;
            int i2 = 0;
            while (i2 < length) {
                int i3 = largeCounts[i2];
                int length2 = mediumCounts.length;
                int i4 = 0;
                while (i4 < length2) {
                    int i5 = mediumCounts[i4];
                    int length3 = smallCounts.length;
                    androidx.compose.material3.carousel.Arrangement arrangement2 = arrangement;
                    int i6 = i;
                    int i7 = 0;
                    while (i7 < length3) {
                        int i8 = i7;
                        androidx.compose.material3.carousel.Arrangement arrangement3 = arrangement2;
                        int i9 = length3;
                        int i10 = i4;
                        int i11 = length2;
                        int i12 = i2;
                        androidx.compose.material3.carousel.Arrangement arrangementFit = fit(i6, availableSpace, smallCounts[i7], targetSmallSize, smallSizeRange, i5, targetMediumSize, i3, targetLargeSize);
                        if (arrangement3 != null && arrangementFit.cost(targetLargeSize) >= arrangement3.cost(targetLargeSize)) {
                            arrangement2 = arrangement3;
                        } else {
                            if (arrangementFit.cost(targetLargeSize) == 0.0f) {
                                return arrangementFit;
                            }
                            arrangement2 = arrangementFit;
                        }
                        i6++;
                        i7 = i8 + 1;
                        length3 = i9;
                        i4 = i10;
                        length2 = i11;
                        i2 = i12;
                    }
                    i4++;
                    arrangement = arrangement2;
                    i = i6;
                }
                i2++;
            }
            return arrangement;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x004b  */
        /* JADX WARN: Code duplicated, block: B:14:0x004d  */
        /* JADX WARN: Code duplicated, block: B:22:0x007b  */
        /* JADX WARN: Code duplicated, block: B:23:0x0081  */
        private final androidx.compose.material3.carousel.Arrangement fit(int priority, float availableSpace, int smallCount, float smallSize, androidx.annotation.FloatRange smallSizeRange, int mediumCount, float mediumSize, int largeCount, float largeSize) {
            float fMax;
            float f;
            float fCalculateLargeSize;
            float f2;
            float f3;
            float fMin;
            float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(smallSize, (float) smallSizeRange.from(), (float) smallSizeRange.to());
            float f4 = largeCount;
            float f5 = mediumCount;
            float f6 = smallCount;
            float f7 = availableSpace - (((largeSize * f4) + (mediumSize * f5)) + (fCoerceIn * f6));
            if (smallCount > 0 && f7 > 0.0f) {
                fMax = java.lang.Math.min(f7 / f6, ((float) smallSizeRange.to()) - fCoerceIn);
            } else {
                if (smallCount > 0 && f7 < 0.0f) {
                    fMax = java.lang.Math.max(f7 / f6, ((float) smallSizeRange.from()) - fCoerceIn);
                }
                if (smallCount > 0) {
                    f = fCoerceIn;
                } else {
                    f = 0.0f;
                }
                fCalculateLargeSize = calculateLargeSize(availableSpace, smallCount, f, mediumCount, largeCount);
                f2 = (fCalculateLargeSize + f) / 2.0f;
                if (mediumCount > 0 && fCalculateLargeSize != largeSize) {
                    f3 = (largeSize - fCalculateLargeSize) * f4;
                    fMin = java.lang.Math.min(java.lang.Math.abs(f3), 0.1f * f2 * f5);
                    if (f3 > 0.0f) {
                        f2 -= fMin / f5;
                        fCalculateLargeSize += fMin / f4;
                    } else {
                        f2 += fMin / f5;
                        fCalculateLargeSize -= fMin / f4;
                    }
                }
                return new androidx.compose.material3.carousel.Arrangement(priority, f, smallCount, f2, mediumCount, fCalculateLargeSize, largeCount);
            }
            fCoerceIn += fMax;
            if (smallCount > 0) {
                f = fCoerceIn;
            } else {
                f = 0.0f;
            }
            fCalculateLargeSize = calculateLargeSize(availableSpace, smallCount, f, mediumCount, largeCount);
            f2 = (fCalculateLargeSize + f) / 2.0f;
            if (mediumCount > 0) {
                f3 = (largeSize - fCalculateLargeSize) * f4;
                fMin = java.lang.Math.min(java.lang.Math.abs(f3), 0.1f * f2 * f5);
                if (f3 > 0.0f) {
                    f2 -= fMin / f5;
                    fCalculateLargeSize += fMin / f4;
                } else {
                    f2 += fMin / f5;
                    fCalculateLargeSize -= fMin / f4;
                }
            }
            return new androidx.compose.material3.carousel.Arrangement(priority, f, smallCount, f2, mediumCount, fCalculateLargeSize, largeCount);
        }
    }
}
