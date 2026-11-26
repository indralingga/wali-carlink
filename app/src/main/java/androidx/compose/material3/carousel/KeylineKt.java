package androidx.compose.material3.carousel;

/* JADX INFO: compiled from: Keyline.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0000\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0000¨\u0006\u000e"}, d2 = {"keylineListOf", "Landroidx/compose/material3/carousel/KeylineList;", "carouselMainAxisSize", "", "carouselAlignment", "Landroidx/compose/material3/carousel/CarouselAlignment;", "keylines", "Lkotlin/Function1;", "Landroidx/compose/material3/carousel/KeylineListScope;", "", "Lkotlin/ExtensionFunctionType;", "pivotIndex", "", "pivotOffset", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class KeylineKt {
    public static final androidx.compose.material3.carousel.KeylineList keylineListOf(float f, androidx.compose.material3.carousel.CarouselAlignment carouselAlignment, kotlin.jvm.functions.Function1<? super androidx.compose.material3.carousel.KeylineListScope, kotlin.Unit> function1) {
        androidx.compose.material3.carousel.KeylineListScopeImpl keylineListScopeImpl = new androidx.compose.material3.carousel.KeylineListScopeImpl();
        function1.invoke(keylineListScopeImpl);
        return keylineListScopeImpl.createWithAlignment(f, carouselAlignment);
    }

    public static final androidx.compose.material3.carousel.KeylineList keylineListOf(float f, int i, float f2, kotlin.jvm.functions.Function1<? super androidx.compose.material3.carousel.KeylineListScope, kotlin.Unit> function1) {
        androidx.compose.material3.carousel.KeylineListScopeImpl keylineListScopeImpl = new androidx.compose.material3.carousel.KeylineListScopeImpl();
        function1.invoke(keylineListScopeImpl);
        return keylineListScopeImpl.createWithPivot(f, i, f2);
    }
}
