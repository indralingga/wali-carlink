package com.google.android.material.carousel;

/* JADX INFO: loaded from: classes2.dex */
public class HeroCarouselStrategy extends com.google.android.material.carousel.CarouselStrategy {
    private int keylineCount = 0;
    private static final int[] SMALL_COUNTS = {1};
    private static final int[] MEDIUM_COUNTS = {0, 1};

    @Override // com.google.android.material.carousel.CarouselStrategy
    com.google.android.material.carousel.KeylineState onFirstChildMeasuredWithMargins(com.google.android.material.carousel.Carousel carousel, android.view.View view) {
        int i;
        int containerHeight = carousel.getContainerHeight();
        if (carousel.isHorizontal()) {
            containerHeight = carousel.getContainerWidth();
        }
        androidx.recyclerview.widget.RecyclerView.LayoutParams layoutParams = (androidx.recyclerview.widget.RecyclerView.LayoutParams) view.getLayoutParams();
        float f = layoutParams.topMargin + layoutParams.bottomMargin;
        float measuredWidth = view.getMeasuredWidth() * 2;
        if (carousel.isHorizontal()) {
            f = layoutParams.leftMargin + layoutParams.rightMargin;
            measuredWidth = view.getMeasuredHeight() * 2;
        }
        float smallSizeMin = com.google.android.material.carousel.CarouselStrategyHelper.getSmallSizeMin(view.getContext()) + f;
        float smallSizeMax = com.google.android.material.carousel.CarouselStrategyHelper.getSmallSizeMax(view.getContext()) + f;
        float f2 = containerHeight;
        float fMin = java.lang.Math.min(measuredWidth + f, f2);
        float fClamp = androidx.core.math.MathUtils.clamp((measuredWidth / 3.0f) + f, com.google.android.material.carousel.CarouselStrategyHelper.getSmallSizeMin(view.getContext()) + f, com.google.android.material.carousel.CarouselStrategyHelper.getSmallSizeMax(view.getContext()) + f);
        float f3 = (fMin + fClamp) / 2.0f;
        int[] iArr = SMALL_COUNTS;
        int[] iArr2 = f2 < 2.0f * smallSizeMin ? new int[]{0} : iArr;
        int iMax = (int) java.lang.Math.max(1.0d, java.lang.Math.floor((f2 - (com.google.android.material.carousel.CarouselStrategyHelper.maxValue(iArr) * smallSizeMax)) / fMin));
        int iCeil = (((int) java.lang.Math.ceil(f2 / fMin)) - iMax) + 1;
        int[] iArr3 = new int[iCeil];
        for (int i2 = 0; i2 < iCeil; i2++) {
            iArr3[i2] = iMax + i2;
        }
        int i3 = carousel.getCarouselAlignment() == 1 ? 1 : 0;
        com.google.android.material.carousel.Arrangement arrangementFindLowestCostArrangement = com.google.android.material.carousel.Arrangement.findLowestCostArrangement(f2, fClamp, smallSizeMin, smallSizeMax, i3 != 0 ? doubleCounts(iArr2) : iArr2, f3, i3 != 0 ? doubleCounts(MEDIUM_COUNTS) : MEDIUM_COUNTS, fMin, iArr3);
        this.keylineCount = arrangementFindLowestCostArrangement.getItemCount();
        if (arrangementFindLowestCostArrangement.getItemCount() > carousel.getItemCount()) {
            arrangementFindLowestCostArrangement = com.google.android.material.carousel.Arrangement.findLowestCostArrangement(f2, fClamp, smallSizeMin, smallSizeMax, iArr2, f3, MEDIUM_COUNTS, fMin, iArr3);
            i = 0;
        } else {
            i = i3;
        }
        return com.google.android.material.carousel.CarouselStrategyHelper.createKeylineState(view.getContext(), f, f2, arrangementFindLowestCostArrangement, i);
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    boolean shouldRefreshKeylineState(com.google.android.material.carousel.Carousel carousel, int i) {
        if (carousel.getCarouselAlignment() == 1) {
            if (i < this.keylineCount && carousel.getItemCount() >= this.keylineCount) {
                return true;
            }
            if (i >= this.keylineCount && carousel.getItemCount() < this.keylineCount) {
                return true;
            }
        }
        return false;
    }
}
