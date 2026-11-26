package androidx.compose.ui.geometry;

/* JADX INFO: compiled from: Rect.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a \u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\rH\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, d2 = {"Rect", "Landroidx/compose/ui/geometry/Rect;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "bottomRight", "Rect-0a9Yr6o", "(JJ)Landroidx/compose/ui/geometry/Rect;", androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.S_WAVE_OFFSET, "size", "Landroidx/compose/ui/geometry/Size;", "Rect-tz77jQw", "center", "radius", "", "Rect-3MmeM6k", "(JF)Landroidx/compose/ui/geometry/Rect;", "lerp", "start", "stop", "fraction", "ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RectKt {
    /* JADX INFO: renamed from: Rect-tz77jQw, reason: not valid java name */
    public static final androidx.compose.ui.geometry.Rect m3273Recttz77jQw(long j, long j2) {
        return new androidx.compose.ui.geometry.Rect(androidx.compose.ui.geometry.Offset.m3233getXimpl(j), androidx.compose.ui.geometry.Offset.m3234getYimpl(j), androidx.compose.ui.geometry.Offset.m3233getXimpl(j) + androidx.compose.ui.geometry.Size.m3302getWidthimpl(j2), androidx.compose.ui.geometry.Offset.m3234getYimpl(j) + androidx.compose.ui.geometry.Size.m3299getHeightimpl(j2));
    }

    /* JADX INFO: renamed from: Rect-0a9Yr6o, reason: not valid java name */
    public static final androidx.compose.ui.geometry.Rect m3271Rect0a9Yr6o(long j, long j2) {
        return new androidx.compose.ui.geometry.Rect(androidx.compose.ui.geometry.Offset.m3233getXimpl(j), androidx.compose.ui.geometry.Offset.m3234getYimpl(j), androidx.compose.ui.geometry.Offset.m3233getXimpl(j2), androidx.compose.ui.geometry.Offset.m3234getYimpl(j2));
    }

    /* JADX INFO: renamed from: Rect-3MmeM6k, reason: not valid java name */
    public static final androidx.compose.ui.geometry.Rect m3272Rect3MmeM6k(long j, float f) {
        return new androidx.compose.ui.geometry.Rect(androidx.compose.ui.geometry.Offset.m3233getXimpl(j) - f, androidx.compose.ui.geometry.Offset.m3234getYimpl(j) - f, androidx.compose.ui.geometry.Offset.m3233getXimpl(j) + f, androidx.compose.ui.geometry.Offset.m3234getYimpl(j) + f);
    }

    public static final androidx.compose.ui.geometry.Rect lerp(androidx.compose.ui.geometry.Rect rect, androidx.compose.ui.geometry.Rect rect2, float f) {
        return new androidx.compose.ui.geometry.Rect(androidx.compose.ui.util.MathHelpersKt.lerp(rect.getLeft(), rect2.getLeft(), f), androidx.compose.ui.util.MathHelpersKt.lerp(rect.getTop(), rect2.getTop(), f), androidx.compose.ui.util.MathHelpersKt.lerp(rect.getRight(), rect2.getRight(), f), androidx.compose.ui.util.MathHelpersKt.lerp(rect.getBottom(), rect2.getBottom(), f));
    }
}
