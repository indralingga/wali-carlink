package androidx.compose.ui.geometry;

/* JADX INFO: compiled from: RoundRect.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0001>BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0016\u0010!\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010\u0011J\u0016\u0010#\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b$\u0010\u0011J\u0016\u0010%\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010\u0011J\u0016\u0010'\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010\u0011J\u001b\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.Jc\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\bHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u00020*2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J(\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u0003H\u0002J\b\u0010;\u001a\u00020\u0000H\u0002J\b\u0010<\u001a\u00020=H\u0016R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u000b\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\n\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011R\u0019\u0010\t\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006?"}, d2 = {"Landroidx/compose/ui/geometry/RoundRect;", "", "left", "", "top", "right", "bottom", "topLeftCornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "topRightCornerRadius", "bottomRightCornerRadius", "bottomLeftCornerRadius", "(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "_scaledRadiiRect", "getBottom", "()F", "getBottomLeftCornerRadius-kKHJgLs", "()J", "J", "getBottomRightCornerRadius-kKHJgLs", "height", "getHeight", "getLeft", "getRight", "getTop", "getTopLeftCornerRadius-kKHJgLs", "getTopRightCornerRadius-kKHJgLs", "width", "getWidth", "component1", "component2", "component3", "component4", "component5", "component5-kKHJgLs", "component6", "component6-kKHJgLs", "component7", "component7-kKHJgLs", "component8", "component8-kKHJgLs", "contains", "", "point", "Landroidx/compose/ui/geometry/Offset;", "contains-k-4lQ0M", "(J)Z", "copy", "copy-MDFrsts", "(FFFFJJJJ)Landroidx/compose/ui/geometry/RoundRect;", "equals", "other", "hashCode", "", "minRadius", "min", "radius1", "radius2", "limit", "scaledRadiiRect", "toString", "", "Companion", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RoundRect {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.ui.geometry.RoundRect.Companion INSTANCE = new androidx.compose.ui.geometry.RoundRect.Companion(null);
    private static final androidx.compose.ui.geometry.RoundRect Zero = androidx.compose.ui.geometry.RoundRectKt.m3287RoundRectgG7oq9Y(0.0f, 0.0f, 0.0f, 0.0f, androidx.compose.ui.geometry.CornerRadius.INSTANCE.m3218getZerokKHJgLs());
    private androidx.compose.ui.geometry.RoundRect _scaledRadiiRect;
    private final float bottom;
    private final long bottomLeftCornerRadius;
    private final long bottomRightCornerRadius;
    private final float left;
    private final float right;
    private final float top;
    private final long topLeftCornerRadius;
    private final long topRightCornerRadius;

    public /* synthetic */ RoundRect(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, j, j2, j3, j4);
    }

    public static final androidx.compose.ui.geometry.RoundRect getZero() {
        return INSTANCE.getZero();
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getRight() {
        return this.right;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component5-kKHJgLs, reason: not valid java name and from getter */
    public final long getTopLeftCornerRadius() {
        return this.topLeftCornerRadius;
    }

    /* JADX INFO: renamed from: component6-kKHJgLs, reason: not valid java name and from getter */
    public final long getTopRightCornerRadius() {
        return this.topRightCornerRadius;
    }

    /* JADX INFO: renamed from: component7-kKHJgLs, reason: not valid java name and from getter */
    public final long getBottomRightCornerRadius() {
        return this.bottomRightCornerRadius;
    }

    /* JADX INFO: renamed from: component8-kKHJgLs, reason: not valid java name and from getter */
    public final long getBottomLeftCornerRadius() {
        return this.bottomLeftCornerRadius;
    }

    /* JADX INFO: renamed from: copy-MDFrsts, reason: not valid java name */
    public final androidx.compose.ui.geometry.RoundRect m3280copyMDFrsts(float left, float top, float right, float bottom, long topLeftCornerRadius, long topRightCornerRadius, long bottomRightCornerRadius, long bottomLeftCornerRadius) {
        return new androidx.compose.ui.geometry.RoundRect(left, top, right, bottom, topLeftCornerRadius, topRightCornerRadius, bottomRightCornerRadius, bottomLeftCornerRadius, null);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof androidx.compose.ui.geometry.RoundRect)) {
            return false;
        }
        androidx.compose.ui.geometry.RoundRect roundRect = (androidx.compose.ui.geometry.RoundRect) other;
        return java.lang.Float.compare(this.left, roundRect.left) == 0 && java.lang.Float.compare(this.top, roundRect.top) == 0 && java.lang.Float.compare(this.right, roundRect.right) == 0 && java.lang.Float.compare(this.bottom, roundRect.bottom) == 0 && androidx.compose.ui.geometry.CornerRadius.m3207equalsimpl0(this.topLeftCornerRadius, roundRect.topLeftCornerRadius) && androidx.compose.ui.geometry.CornerRadius.m3207equalsimpl0(this.topRightCornerRadius, roundRect.topRightCornerRadius) && androidx.compose.ui.geometry.CornerRadius.m3207equalsimpl0(this.bottomRightCornerRadius, roundRect.bottomRightCornerRadius) && androidx.compose.ui.geometry.CornerRadius.m3207equalsimpl0(this.bottomLeftCornerRadius, roundRect.bottomLeftCornerRadius);
    }

    public final float getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: getBottomLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m3281getBottomLeftCornerRadiuskKHJgLs() {
        return this.bottomLeftCornerRadius;
    }

    /* JADX INFO: renamed from: getBottomRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m3282getBottomRightCornerRadiuskKHJgLs() {
        return this.bottomRightCornerRadius;
    }

    public final float getHeight() {
        return this.bottom - this.top;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getRight() {
        return this.right;
    }

    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: getTopLeftCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m3283getTopLeftCornerRadiuskKHJgLs() {
        return this.topLeftCornerRadius;
    }

    /* JADX INFO: renamed from: getTopRightCornerRadius-kKHJgLs, reason: not valid java name */
    public final long m3284getTopRightCornerRadiuskKHJgLs() {
        return this.topRightCornerRadius;
    }

    public final float getWidth() {
        return this.right - this.left;
    }

    public int hashCode() {
        return (((((((((((((java.lang.Float.hashCode(this.left) * 31) + java.lang.Float.hashCode(this.top)) * 31) + java.lang.Float.hashCode(this.right)) * 31) + java.lang.Float.hashCode(this.bottom)) * 31) + androidx.compose.ui.geometry.CornerRadius.m3210hashCodeimpl(this.topLeftCornerRadius)) * 31) + androidx.compose.ui.geometry.CornerRadius.m3210hashCodeimpl(this.topRightCornerRadius)) * 31) + androidx.compose.ui.geometry.CornerRadius.m3210hashCodeimpl(this.bottomRightCornerRadius)) * 31) + androidx.compose.ui.geometry.CornerRadius.m3210hashCodeimpl(this.bottomLeftCornerRadius);
    }

    private RoundRect(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.left = f;
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
        this.topLeftCornerRadius = j;
        this.topRightCornerRadius = j2;
        this.bottomRightCornerRadius = j3;
        this.bottomLeftCornerRadius = j4;
    }

    public /* synthetic */ RoundRect(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, (i & 16) != 0 ? androidx.compose.ui.geometry.CornerRadius.INSTANCE.m3218getZerokKHJgLs() : j, (i & 32) != 0 ? androidx.compose.ui.geometry.CornerRadius.INSTANCE.m3218getZerokKHJgLs() : j2, (i & 64) != 0 ? androidx.compose.ui.geometry.CornerRadius.INSTANCE.m3218getZerokKHJgLs() : j3, (i & 128) != 0 ? androidx.compose.ui.geometry.CornerRadius.INSTANCE.m3218getZerokKHJgLs() : j4, null);
    }

    private final androidx.compose.ui.geometry.RoundRect scaledRadiiRect() {
        androidx.compose.ui.geometry.RoundRect roundRect = this._scaledRadiiRect;
        if (roundRect != null) {
            return roundRect;
        }
        float fMinRadius = minRadius(minRadius(minRadius(minRadius(1.0f, androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(this.bottomLeftCornerRadius), androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(this.topLeftCornerRadius), getHeight()), androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(this.topLeftCornerRadius), androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(this.topRightCornerRadius), getWidth()), androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(this.topRightCornerRadius), androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(this.bottomRightCornerRadius), getHeight()), androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(this.bottomRightCornerRadius), androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(this.bottomLeftCornerRadius), getWidth());
        androidx.compose.ui.geometry.RoundRect roundRect2 = new androidx.compose.ui.geometry.RoundRect(this.left * fMinRadius, this.top * fMinRadius, this.right * fMinRadius, this.bottom * fMinRadius, androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(this.topLeftCornerRadius) * fMinRadius, androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(this.topLeftCornerRadius) * fMinRadius), androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(this.topRightCornerRadius) * fMinRadius, androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(this.topRightCornerRadius) * fMinRadius), androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(this.bottomRightCornerRadius) * fMinRadius, androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(this.bottomRightCornerRadius) * fMinRadius), androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius(androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(this.bottomLeftCornerRadius) * fMinRadius, androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(this.bottomLeftCornerRadius) * fMinRadius), null);
        this._scaledRadiiRect = roundRect2;
        return roundRect2;
    }

    private final float minRadius(float min, float radius1, float radius2, float limit) {
        float f = radius1 + radius2;
        return (f <= limit || f == 0.0f) ? min : java.lang.Math.min(min, limit / f);
    }

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m3279containsk4lQ0M(long point) {
        float fM3233getXimpl;
        float fM3234getYimpl;
        float fM3208getXimpl;
        float fM3209getYimpl;
        if (androidx.compose.ui.geometry.Offset.m3233getXimpl(point) < this.left || androidx.compose.ui.geometry.Offset.m3233getXimpl(point) >= this.right || androidx.compose.ui.geometry.Offset.m3234getYimpl(point) < this.top || androidx.compose.ui.geometry.Offset.m3234getYimpl(point) >= this.bottom) {
            return false;
        }
        androidx.compose.ui.geometry.RoundRect roundRectScaledRadiiRect = scaledRadiiRect();
        if (androidx.compose.ui.geometry.Offset.m3233getXimpl(point) < this.left + androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.topLeftCornerRadius) && androidx.compose.ui.geometry.Offset.m3234getYimpl(point) < this.top + androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.topLeftCornerRadius)) {
            fM3233getXimpl = (androidx.compose.ui.geometry.Offset.m3233getXimpl(point) - this.left) - androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.topLeftCornerRadius);
            fM3234getYimpl = (androidx.compose.ui.geometry.Offset.m3234getYimpl(point) - this.top) - androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.topLeftCornerRadius);
            fM3208getXimpl = androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.topLeftCornerRadius);
            fM3209getYimpl = androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.topLeftCornerRadius);
        } else if (androidx.compose.ui.geometry.Offset.m3233getXimpl(point) > this.right - androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.topRightCornerRadius) && androidx.compose.ui.geometry.Offset.m3234getYimpl(point) < this.top + androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.topRightCornerRadius)) {
            fM3233getXimpl = (androidx.compose.ui.geometry.Offset.m3233getXimpl(point) - this.right) + androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.topRightCornerRadius);
            fM3234getYimpl = (androidx.compose.ui.geometry.Offset.m3234getYimpl(point) - this.top) - androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.topRightCornerRadius);
            fM3208getXimpl = androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.topRightCornerRadius);
            fM3209getYimpl = androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.topRightCornerRadius);
        } else if (androidx.compose.ui.geometry.Offset.m3233getXimpl(point) > this.right - androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.bottomRightCornerRadius) && androidx.compose.ui.geometry.Offset.m3234getYimpl(point) > this.bottom - androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.bottomRightCornerRadius)) {
            fM3233getXimpl = (androidx.compose.ui.geometry.Offset.m3233getXimpl(point) - this.right) + androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.bottomRightCornerRadius);
            fM3234getYimpl = (androidx.compose.ui.geometry.Offset.m3234getYimpl(point) - this.bottom) + androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.bottomRightCornerRadius);
            fM3208getXimpl = androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.bottomRightCornerRadius);
            fM3209getYimpl = androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.bottomRightCornerRadius);
        } else {
            if (androidx.compose.ui.geometry.Offset.m3233getXimpl(point) >= this.left + androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius) || androidx.compose.ui.geometry.Offset.m3234getYimpl(point) <= this.bottom - androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius)) {
                return true;
            }
            fM3233getXimpl = (androidx.compose.ui.geometry.Offset.m3233getXimpl(point) - this.left) - androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius);
            fM3234getYimpl = (androidx.compose.ui.geometry.Offset.m3234getYimpl(point) - this.bottom) + androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius);
            fM3208getXimpl = androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius);
            fM3209getYimpl = androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(roundRectScaledRadiiRect.bottomLeftCornerRadius);
        }
        float f = fM3233getXimpl / fM3208getXimpl;
        float f2 = fM3234getYimpl / fM3209getYimpl;
        return (f * f) + (f2 * f2) <= 1.0f;
    }

    public java.lang.String toString() {
        long j = this.topLeftCornerRadius;
        long j2 = this.topRightCornerRadius;
        long j3 = this.bottomRightCornerRadius;
        long j4 = this.bottomLeftCornerRadius;
        java.lang.String str = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(this.left, 1) + ", " + androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(this.top, 1) + ", " + androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(this.right, 1) + ", " + androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(this.bottom, 1);
        if (androidx.compose.ui.geometry.CornerRadius.m3207equalsimpl0(j, j2) && androidx.compose.ui.geometry.CornerRadius.m3207equalsimpl0(j2, j3) && androidx.compose.ui.geometry.CornerRadius.m3207equalsimpl0(j3, j4)) {
            return androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(j) == androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(j) ? "RoundRect(rect=" + str + ", radius=" + androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(j), 1) + ')' : "RoundRect(rect=" + str + ", x=" + androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(j), 1) + ", y=" + androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(androidx.compose.ui.geometry.CornerRadius.m3209getYimpl(j), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", topLeft=" + ((java.lang.Object) androidx.compose.ui.geometry.CornerRadius.m3214toStringimpl(j)) + ", topRight=" + ((java.lang.Object) androidx.compose.ui.geometry.CornerRadius.m3214toStringimpl(j2)) + ", bottomRight=" + ((java.lang.Object) androidx.compose.ui.geometry.CornerRadius.m3214toStringimpl(j3)) + ", bottomLeft=" + ((java.lang.Object) androidx.compose.ui.geometry.CornerRadius.m3214toStringimpl(j4)) + ')';
    }

    /* JADX INFO: compiled from: RoundRect.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/geometry/RoundRect$Companion;", "", "()V", "Zero", "Landroidx/compose/ui/geometry/RoundRect;", "getZero$annotations", "getZero", "()Landroidx/compose/ui/geometry/RoundRect;", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @kotlin.jvm.JvmStatic
        public static /* synthetic */ void getZero$annotations() {
        }

        private Companion() {
        }

        public final androidx.compose.ui.geometry.RoundRect getZero() {
            return androidx.compose.ui.geometry.RoundRect.Zero;
        }
    }
}
