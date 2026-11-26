package androidx.compose.foundation.shape;

/* JADX INFO: compiled from: CornerBasedShape.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003J0\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H&J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018JB\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/shape/CornerBasedShape;", "Landroidx/compose/ui/graphics/Shape;", "topStart", "Landroidx/compose/foundation/shape/CornerSize;", "topEnd", "bottomEnd", "bottomStart", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)V", "getBottomEnd", "()Landroidx/compose/foundation/shape/CornerSize;", "getBottomStart", "getTopEnd", "getTopStart", "copy", "all", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "size", "Landroidx/compose/ui/geometry/Size;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "createOutline-Pq9zytI", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "", "createOutline-LjSzlW0", "(JFFFFLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/graphics/Outline;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CornerBasedShape implements androidx.compose.ui.graphics.Shape {
    public static final int $stable = 0;
    private final androidx.compose.foundation.shape.CornerSize bottomEnd;
    private final androidx.compose.foundation.shape.CornerSize bottomStart;
    private final androidx.compose.foundation.shape.CornerSize topEnd;
    private final androidx.compose.foundation.shape.CornerSize topStart;

    public abstract androidx.compose.foundation.shape.CornerBasedShape copy(androidx.compose.foundation.shape.CornerSize topStart, androidx.compose.foundation.shape.CornerSize topEnd, androidx.compose.foundation.shape.CornerSize bottomEnd, androidx.compose.foundation.shape.CornerSize bottomStart);

    /* JADX INFO: renamed from: createOutline-LjSzlW0 */
    public abstract androidx.compose.ui.graphics.Outline mo879createOutlineLjSzlW0(long size, float topStart, float topEnd, float bottomEnd, float bottomStart, androidx.compose.ui.unit.LayoutDirection layoutDirection);

    public final androidx.compose.foundation.shape.CornerSize getBottomEnd() {
        return this.bottomEnd;
    }

    public final androidx.compose.foundation.shape.CornerSize getBottomStart() {
        return this.bottomStart;
    }

    public final androidx.compose.foundation.shape.CornerSize getTopEnd() {
        return this.topEnd;
    }

    public final androidx.compose.foundation.shape.CornerSize getTopStart() {
        return this.topStart;
    }

    public CornerBasedShape(androidx.compose.foundation.shape.CornerSize cornerSize, androidx.compose.foundation.shape.CornerSize cornerSize2, androidx.compose.foundation.shape.CornerSize cornerSize3, androidx.compose.foundation.shape.CornerSize cornerSize4) {
        this.topStart = cornerSize;
        this.topEnd = cornerSize2;
        this.bottomEnd = cornerSize3;
        this.bottomStart = cornerSize4;
    }

    @Override // androidx.compose.ui.graphics.Shape
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final androidx.compose.ui.graphics.Outline mo324createOutlinePq9zytI(long size, androidx.compose.ui.unit.LayoutDirection layoutDirection, androidx.compose.ui.unit.Density density) {
        float fMo887toPxTmRCtEA = this.topStart.mo887toPxTmRCtEA(size, density);
        float fMo887toPxTmRCtEA2 = this.topEnd.mo887toPxTmRCtEA(size, density);
        float fMo887toPxTmRCtEA3 = this.bottomEnd.mo887toPxTmRCtEA(size, density);
        float fMo887toPxTmRCtEA4 = this.bottomStart.mo887toPxTmRCtEA(size, density);
        float fM3301getMinDimensionimpl = androidx.compose.ui.geometry.Size.m3301getMinDimensionimpl(size);
        float f = fMo887toPxTmRCtEA + fMo887toPxTmRCtEA4;
        if (f > fM3301getMinDimensionimpl) {
            float f2 = fM3301getMinDimensionimpl / f;
            fMo887toPxTmRCtEA *= f2;
            fMo887toPxTmRCtEA4 *= f2;
        }
        float f3 = fMo887toPxTmRCtEA4;
        float f4 = fMo887toPxTmRCtEA2 + fMo887toPxTmRCtEA3;
        if (f4 > fM3301getMinDimensionimpl) {
            float f5 = fM3301getMinDimensionimpl / f4;
            fMo887toPxTmRCtEA2 *= f5;
            fMo887toPxTmRCtEA3 *= f5;
        }
        if (fMo887toPxTmRCtEA < 0.0f || fMo887toPxTmRCtEA2 < 0.0f || fMo887toPxTmRCtEA3 < 0.0f || f3 < 0.0f) {
            throw new java.lang.IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fMo887toPxTmRCtEA + ", topEnd = " + fMo887toPxTmRCtEA2 + ", bottomEnd = " + fMo887toPxTmRCtEA3 + ", bottomStart = " + f3 + ")!").toString());
        }
        return mo879createOutlineLjSzlW0(size, fMo887toPxTmRCtEA, fMo887toPxTmRCtEA2, fMo887toPxTmRCtEA3, f3, layoutDirection);
    }

    public static /* synthetic */ androidx.compose.foundation.shape.CornerBasedShape copy$default(androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape, androidx.compose.foundation.shape.CornerSize cornerSize, androidx.compose.foundation.shape.CornerSize cornerSize2, androidx.compose.foundation.shape.CornerSize cornerSize3, androidx.compose.foundation.shape.CornerSize cornerSize4, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            cornerSize = cornerBasedShape.topStart;
        }
        if ((i & 2) != 0) {
            cornerSize2 = cornerBasedShape.topEnd;
        }
        if ((i & 4) != 0) {
            cornerSize3 = cornerBasedShape.bottomEnd;
        }
        if ((i & 8) != 0) {
            cornerSize4 = cornerBasedShape.bottomStart;
        }
        return cornerBasedShape.copy(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    public final androidx.compose.foundation.shape.CornerBasedShape copy(androidx.compose.foundation.shape.CornerSize all) {
        return copy(all, all, all, all);
    }
}
