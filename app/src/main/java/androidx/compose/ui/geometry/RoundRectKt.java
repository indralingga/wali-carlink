package androidx.compose.ui.geometry;

/* JADX INFO: compiled from: RoundRect.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0019\u001a \u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a@\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u001c2\b\b\u0002\u0010\"\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u001e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0012\u001a8\u0010\u0019\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a6\u0010\u0019\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0012\u001a\u001e\u0010-\u001a\u00020\u00022\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0012\u001a\u001c\u00101\u001a\u00020\u0002*\u00020\u00022\u0006\u00102\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b3\u00104\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0015\u0010\t\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000b\"\u0015\u0010\f\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000b\"\u0015\u0010\r\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\"\u0015\u0010\u000e\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000b\"\u0015\u0010\u000f\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\"\u0015\u0010\u0010\u001a\u00020\n*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000b\"\u0015\u0010\u0011\u001a\u00020\u0012*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0015\u0010\u0015\u001a\u00020\u0012*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014\"\u0015\u0010\u0017\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"boundingRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/geometry/RoundRect;", "getBoundingRect", "(Landroidx/compose/ui/geometry/RoundRect;)Landroidx/compose/ui/geometry/Rect;", "center", "Landroidx/compose/ui/geometry/Offset;", "getCenter", "(Landroidx/compose/ui/geometry/RoundRect;)J", "isCircle", "", "(Landroidx/compose/ui/geometry/RoundRect;)Z", "isEllipse", "isEmpty", "isFinite", "isRect", "isSimple", "maxDimension", "", "getMaxDimension", "(Landroidx/compose/ui/geometry/RoundRect;)F", "minDimension", "getMinDimension", "safeInnerRect", "getSafeInnerRect", "RoundRect", "rect", "cornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "RoundRect-sniSvfs", "(Landroidx/compose/ui/geometry/Rect;J)Landroidx/compose/ui/geometry/RoundRect;", "topLeft", "topRight", "bottomRight", "bottomLeft", "RoundRect-ZAM2FJo", "(Landroidx/compose/ui/geometry/Rect;JJJJ)Landroidx/compose/ui/geometry/RoundRect;", "radiusX", "radiusY", "left", "top", "right", "bottom", "RoundRect-gG7oq9Y", "(FFFFJ)Landroidx/compose/ui/geometry/RoundRect;", "lerp", "start", "stop", "fraction", "translate", androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.S_WAVE_OFFSET, "translate-Uv8p0NA", "(Landroidx/compose/ui/geometry/RoundRect;J)Landroidx/compose/ui/geometry/RoundRect;", "ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RoundRectKt {
    public static final androidx.compose.ui.geometry.RoundRect RoundRect(float f, float f2, float f3, float f4, float f5, float f6) {
        long jCornerRadius = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(f5, f6);
        return new androidx.compose.ui.geometry.RoundRect(f, f2, f3, f4, jCornerRadius, jCornerRadius, jCornerRadius, jCornerRadius, null);
    }

    /* JADX INFO: renamed from: RoundRect-gG7oq9Y, reason: not valid java name */
    public static final androidx.compose.ui.geometry.RoundRect m3287RoundRectgG7oq9Y(float f, float f2, float f3, float f4, long j) {
        return RoundRect(f, f2, f3, f4, androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(j), androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(j));
    }

    public static final androidx.compose.ui.geometry.RoundRect RoundRect(androidx.compose.ui.geometry.Rect rect, float f, float f2) {
        return RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), f, f2);
    }

    /* JADX INFO: renamed from: RoundRect-sniSvfs, reason: not valid java name */
    public static final androidx.compose.ui.geometry.RoundRect m3288RoundRectsniSvfs(androidx.compose.ui.geometry.Rect rect, long j) {
        return RoundRect(rect, androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(j), androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(j));
    }

    /* JADX INFO: renamed from: RoundRect-ZAM2FJo, reason: not valid java name */
    public static final androidx.compose.ui.geometry.RoundRect m3285RoundRectZAM2FJo(androidx.compose.ui.geometry.Rect rect, long j, long j2, long j3, long j4) {
        return new androidx.compose.ui.geometry.RoundRect(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom(), j, j2, j3, j4, null);
    }

    /* JADX INFO: renamed from: translate-Uv8p0NA, reason: not valid java name */
    public static final androidx.compose.ui.geometry.RoundRect m3289translateUv8p0NA(androidx.compose.ui.geometry.RoundRect roundRect, long j) {
        return new androidx.compose.ui.geometry.RoundRect(androidx.compose.ui.geometry.Offset.m3233getXimpl(j) + roundRect.getLeft(), androidx.compose.ui.geometry.Offset.m3234getYimpl(j) + roundRect.getTop(), androidx.compose.ui.geometry.Offset.m3233getXimpl(j) + roundRect.getRight(), androidx.compose.ui.geometry.Offset.m3234getYimpl(j) + roundRect.getBottom(), roundRect.m3283getTopLeftCornerRadiuskKHJgLs(), roundRect.m3284getTopRightCornerRadiuskKHJgLs(), roundRect.m3282getBottomRightCornerRadiuskKHJgLs(), roundRect.m3281getBottomLeftCornerRadiuskKHJgLs(), null);
    }

    public static final androidx.compose.ui.geometry.Rect getBoundingRect(androidx.compose.ui.geometry.RoundRect roundRect) {
        return new androidx.compose.ui.geometry.Rect(roundRect.getLeft(), roundRect.getTop(), roundRect.getRight(), roundRect.getBottom());
    }

    public static final androidx.compose.ui.geometry.Rect getSafeInnerRect(androidx.compose.ui.geometry.RoundRect roundRect) {
        return new androidx.compose.ui.geometry.Rect(roundRect.getLeft() + (java.lang.Math.max(androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3281getBottomLeftCornerRadiuskKHJgLs()), androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs())) * 0.29289323f), roundRect.getTop() + (java.lang.Math.max(androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()), androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs())) * 0.29289323f), roundRect.getRight() - (java.lang.Math.max(androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs()), androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs())) * 0.29289323f), roundRect.getBottom() - (java.lang.Math.max(androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs()), androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3281getBottomLeftCornerRadiuskKHJgLs())) * 0.29289323f));
    }

    public static final boolean isEmpty(androidx.compose.ui.geometry.RoundRect roundRect) {
        return roundRect.getLeft() >= roundRect.getRight() || roundRect.getTop() >= roundRect.getBottom();
    }

    public static final boolean isFinite(androidx.compose.ui.geometry.RoundRect roundRect) {
        float left = roundRect.getLeft();
        if (!java.lang.Float.isInfinite(left) && !java.lang.Float.isNaN(left)) {
            float top = roundRect.getTop();
            if (!java.lang.Float.isInfinite(top) && !java.lang.Float.isNaN(top)) {
                float right = roundRect.getRight();
                if (!java.lang.Float.isInfinite(right) && !java.lang.Float.isNaN(right)) {
                    float bottom = roundRect.getBottom();
                    if (!java.lang.Float.isInfinite(bottom) && !java.lang.Float.isNaN(bottom)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean isRect(androidx.compose.ui.geometry.RoundRect roundRect) {
        return (androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == 0.0f || androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == 0.0f) && (androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs()) == 0.0f || androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs()) == 0.0f) && ((androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3281getBottomLeftCornerRadiuskKHJgLs()) == 0.0f || androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3281getBottomLeftCornerRadiuskKHJgLs()) == 0.0f) && (androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs()) == 0.0f || androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs()) == 0.0f));
    }

    public static final boolean isEllipse(androidx.compose.ui.geometry.RoundRect roundRect) {
        return androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3281getBottomLeftCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3281getBottomLeftCornerRadiuskKHJgLs()) && ((double) roundRect.getWidth()) <= ((double) androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs())) * 2.0d && ((double) roundRect.getHeight()) <= ((double) androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs())) * 2.0d;
    }

    public static final boolean isCircle(androidx.compose.ui.geometry.RoundRect roundRect) {
        return roundRect.getWidth() == roundRect.getHeight() && isEllipse(roundRect);
    }

    public static final float getMinDimension(androidx.compose.ui.geometry.RoundRect roundRect) {
        return java.lang.Math.min(java.lang.Math.abs(roundRect.getWidth()), java.lang.Math.abs(roundRect.getHeight()));
    }

    public static final float getMaxDimension(androidx.compose.ui.geometry.RoundRect roundRect) {
        return java.lang.Math.max(java.lang.Math.abs(roundRect.getWidth()), java.lang.Math.abs(roundRect.getHeight()));
    }

    public static final long getCenter(androidx.compose.ui.geometry.RoundRect roundRect) {
        return androidx.compose.ui.geometry.OffsetKt.Offset(roundRect.getLeft() + (roundRect.getWidth() / 2.0f), roundRect.getTop() + (roundRect.getHeight() / 2.0f));
    }

    public static final boolean isSimple(androidx.compose.ui.geometry.RoundRect roundRect) {
        return androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3284getTopRightCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3282getBottomRightCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3281getBottomLeftCornerRadiuskKHJgLs()) && androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRect.m3283getTopLeftCornerRadiuskKHJgLs()) == androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRect.m3281getBottomLeftCornerRadiuskKHJgLs());
    }

    public static final androidx.compose.ui.geometry.RoundRect lerp(androidx.compose.ui.geometry.RoundRect roundRect, androidx.compose.ui.geometry.RoundRect roundRect2, float f) {
        return new androidx.compose.ui.geometry.RoundRect(androidx.compose.ui.util.MathHelpersKt.lerp(roundRect.getLeft(), roundRect2.getLeft(), f), androidx.compose.ui.util.MathHelpersKt.lerp(roundRect.getTop(), roundRect2.getTop(), f), androidx.compose.ui.util.MathHelpersKt.lerp(roundRect.getRight(), roundRect2.getRight(), f), androidx.compose.ui.util.MathHelpersKt.lerp(roundRect.getBottom(), roundRect2.getBottom(), f), androidx.compose.ui.geometry.CornerRadiusKt.m3219lerp3Ry4LBc(roundRect.m3283getTopLeftCornerRadiuskKHJgLs(), roundRect2.m3283getTopLeftCornerRadiuskKHJgLs(), f), androidx.compose.ui.geometry.CornerRadiusKt.m3219lerp3Ry4LBc(roundRect.m3284getTopRightCornerRadiuskKHJgLs(), roundRect2.m3284getTopRightCornerRadiuskKHJgLs(), f), androidx.compose.ui.geometry.CornerRadiusKt.m3219lerp3Ry4LBc(roundRect.m3282getBottomRightCornerRadiuskKHJgLs(), roundRect2.m3282getBottomRightCornerRadiuskKHJgLs(), f), androidx.compose.ui.geometry.CornerRadiusKt.m3219lerp3Ry4LBc(roundRect.m3281getBottomLeftCornerRadiuskKHJgLs(), roundRect2.m3281getBottomLeftCornerRadiuskKHJgLs(), f), null);
    }
}
