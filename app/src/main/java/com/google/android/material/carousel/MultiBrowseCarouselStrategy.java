package com.google.android.material.carousel;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiBrowseCarouselStrategy extends com.google.android.material.carousel.CarouselStrategy {
    private int keylineCount = 0;
    private static final int[] SMALL_COUNTS = {1};
    private static final int[] MEDIUM_COUNTS = {1, 0};

    @Override // com.google.android.material.carousel.CarouselStrategy
    com.google.android.material.carousel.KeylineState onFirstChildMeasuredWithMargins(com.google.android.material.carousel.Carousel carousel, android.view.View view) {
        float containerHeight = carousel.getContainerHeight();
        if (carousel.isHorizontal()) {
            containerHeight = carousel.getContainerWidth();
        }
        androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) view.getLayoutParams();
        float f = layoutParams.topMargin + layoutParams.bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (carousel.isHorizontal()) {
            f = layoutParams.leftMargin + layoutParams.rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f2 = f;
        float smallSizeMin = com.google.android.material.carousel.CarouselStrategyHelper.getSmallSizeMin(view.getContext()) + f2;
        float smallSizeMax = com.google.android.material.carousel.CarouselStrategyHelper.getSmallSizeMax(view.getContext()) + f2;
        float fMin = java.lang.Math.min(measuredHeight + f2, containerHeight);
        float fClamp = androidx.core.math.MathUtils.clamp((measuredHeight / 3.0f) + f2, com.google.android.material.carousel.CarouselStrategyHelper.getSmallSizeMin(view.getContext()) + f2, com.google.android.material.carousel.CarouselStrategyHelper.getSmallSizeMax(view.getContext()) + f2);
        float f3 = (fMin + fClamp) / 2.0f;
        int[] iArrDoubleCounts = SMALL_COUNTS;
        if (containerHeight < 2.0f * smallSizeMin) {
            iArrDoubleCounts = new int[]{0};
        }
        int[] iArrDoubleCounts2 = MEDIUM_COUNTS;
        if (carousel.getCarouselAlignment() == 1) {
            iArrDoubleCounts = doubleCounts(iArrDoubleCounts);
            iArrDoubleCounts2 = doubleCounts(iArrDoubleCounts2);
        }
        int[] iArr = iArrDoubleCounts;
        int[] iArr2 = iArrDoubleCounts2;
        int iMax = (int) java.lang.Math.max(1.0d, java.lang.Math.floor(((containerHeight - (com.google.android.material.carousel.CarouselStrategyHelper.maxValue(iArr2) * f3)) - (com.google.android.material.carousel.CarouselStrategyHelper.maxValue(iArr) * smallSizeMax)) / fMin));
        int iCeil = (int) java.lang.Math.ceil(containerHeight / fMin);
        int i = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr3[i2] = iCeil - i2;
        }
        com.google.android.material.carousel.Arrangement arrangementFindLowestCostArrangement = com.google.android.material.carousel.Arrangement.findLowestCostArrangement(containerHeight, fClamp, smallSizeMin, smallSizeMax, iArr, f3, iArr2, fMin, iArr3);
        this.keylineCount = arrangementFindLowestCostArrangement.getItemCount();
        if (ensureArrangementFitsItemCount(arrangementFindLowestCostArrangement, carousel.getItemCount())) {
            arrangementFindLowestCostArrangement = com.google.android.material.carousel.Arrangement.findLowestCostArrangement(containerHeight, fClamp, smallSizeMin, smallSizeMax, new int[]{arrangementFindLowestCostArrangement.smallCount}, f3, new int[]{arrangementFindLowestCostArrangement.mediumCount}, fMin, new int[]{arrangementFindLowestCostArrangement.largeCount});
        }
        return com.google.android.material.carousel.CarouselStrategyHelper.createKeylineState(view.getContext(), f2, containerHeight, arrangementFindLowestCostArrangement, carousel.getCarouselAlignment());
    }

    boolean ensureArrangementFitsItemCount(com.google.android.material.carousel.Arrangement arrangement, int i) {
        int itemCount = arrangement.getItemCount() - i;
        boolean z = itemCount > 0 && (arrangement.smallCount > 0 || arrangement.mediumCount > 1);
        while (itemCount > 0) {
            if (arrangement.smallCount > 0) {
                arrangement.smallCount--;
            } else if (arrangement.mediumCount > 1) {
                arrangement.mediumCount--;
            }
            itemCount--;
        }
        return z;
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    boolean shouldRefreshKeylineState(com.google.android.material.carousel.Carousel carousel, int i) {
        return (i < this.keylineCount && carousel.getItemCount() >= this.keylineCount) || (i >= this.keylineCount && carousel.getItemCount() < this.keylineCount);
    }
}
