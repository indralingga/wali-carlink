package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: Brush.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001e\u0010\u0013\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016R\u0016\u0010\u0007\u001a\u00020\bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u00020\u000bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/ui/graphics/RadialGradient;", "Landroidx/compose/ui/graphics/ShaderBrush;", "colors", "", "Landroidx/compose/ui/graphics/Color;", "stops", "", "center", "Landroidx/compose/ui/geometry/Offset;", "radius", "tileMode", "Landroidx/compose/ui/graphics/TileMode;", "(Ljava/util/List;Ljava/util/List;JFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "I", "createShader", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "size", "createShader-uvyYCjk", "(J)Landroid/graphics/Shader;", "equals", "", "other", "", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RadialGradient extends androidx.compose.ui.graphics.ShaderBrush {
    private final long center;
    private final java.util.List<androidx.compose.ui.graphics.Color> colors;
    private final float radius;
    private final java.util.List<java.lang.Float> stops;
    private final int tileMode;

    public /* synthetic */ RadialGradient(java.util.List list, java.util.List list2, long j, float f, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j, f, i);
    }

    public /* synthetic */ RadialGradient(java.util.List list, java.util.List list2, long j, float f, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? null : list2, j, f, (i2 & 16) != 0 ? androidx.compose.ui.graphics.TileMode.INSTANCE.m3846getClamp3opZhB0() : i, null);
    }

    private RadialGradient(java.util.List<androidx.compose.ui.graphics.Color> list, java.util.List<java.lang.Float> list2, long j, float f, int i) {
        this.colors = list;
        this.stops = list2;
        this.center = j;
        this.radius = f;
        this.tileMode = i;
    }

    @Override // androidx.compose.ui.graphics.Brush
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long getIntrinsicSize() {
        float f = this.radius;
        if (java.lang.Float.isInfinite(f) || java.lang.Float.isNaN(f)) {
            return androidx.compose.ui.geometry.Size.INSTANCE.m3310getUnspecifiedNHjbRc();
        }
        float f2 = this.radius;
        float f3 = 2;
        return androidx.compose.ui.geometry.SizeKt.Size(f2 * f3, f2 * f3);
    }

    @Override // androidx.compose.ui.graphics.ShaderBrush
    /* JADX INFO: renamed from: createShader-uvyYCjk */
    public android.graphics.Shader mo3443createShaderuvyYCjk(long size) {
        float fM3302getWidthimpl;
        float fM3299getHeightimpl;
        if (androidx.compose.ui.geometry.OffsetKt.m3254isUnspecifiedk4lQ0M(this.center)) {
            long jM3312getCenteruvyYCjk = androidx.compose.ui.geometry.SizeKt.m3312getCenteruvyYCjk(size);
            fM3302getWidthimpl = androidx.compose.ui.geometry.Offset.m3233getXimpl(jM3312getCenteruvyYCjk);
            fM3299getHeightimpl = androidx.compose.ui.geometry.Offset.m3234getYimpl(jM3312getCenteruvyYCjk);
        } else {
            fM3302getWidthimpl = androidx.compose.ui.geometry.Offset.m3233getXimpl(this.center) == Float.POSITIVE_INFINITY ? androidx.compose.ui.geometry.Size.m3302getWidthimpl(size) : androidx.compose.ui.geometry.Offset.m3233getXimpl(this.center);
            fM3299getHeightimpl = androidx.compose.ui.geometry.Offset.m3234getYimpl(this.center) == Float.POSITIVE_INFINITY ? androidx.compose.ui.geometry.Size.m3299getHeightimpl(size) : androidx.compose.ui.geometry.Offset.m3234getYimpl(this.center);
        }
        java.util.List<androidx.compose.ui.graphics.Color> list = this.colors;
        java.util.List<java.lang.Float> list2 = this.stops;
        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(fM3302getWidthimpl, fM3299getHeightimpl);
        float f = this.radius;
        return androidx.compose.ui.graphics.ShaderKt.m3790RadialGradientShader8uybcMk(jOffset, f == Float.POSITIVE_INFINITY ? androidx.compose.ui.geometry.Size.m3301getMinDimensionimpl(size) / 2 : f, list, list2, this.tileMode);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof androidx.compose.ui.graphics.RadialGradient)) {
            return false;
        }
        androidx.compose.ui.graphics.RadialGradient radialGradient = (androidx.compose.ui.graphics.RadialGradient) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.colors, radialGradient.colors) && kotlin.jvm.internal.Intrinsics.areEqual(this.stops, radialGradient.stops) && androidx.compose.ui.geometry.Offset.m3230equalsimpl0(this.center, radialGradient.center) && this.radius == radialGradient.radius && androidx.compose.ui.graphics.TileMode.m3842equalsimpl0(this.tileMode, radialGradient.tileMode);
    }

    public int hashCode() {
        int iHashCode = this.colors.hashCode() * 31;
        java.util.List<java.lang.Float> list = this.stops;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + androidx.compose.ui.geometry.Offset.m3235hashCodeimpl(this.center)) * 31) + java.lang.Float.hashCode(this.radius)) * 31) + androidx.compose.ui.graphics.TileMode.m3843hashCodeimpl(this.tileMode);
    }

    public java.lang.String toString() {
        java.lang.String str = "";
        java.lang.String str2 = androidx.compose.ui.geometry.OffsetKt.m3252isSpecifiedk4lQ0M(this.center) ? "center=" + ((java.lang.Object) androidx.compose.ui.geometry.Offset.m3241toStringimpl(this.center)) + ", " : "";
        float f = this.radius;
        if (!java.lang.Float.isInfinite(f) && !java.lang.Float.isNaN(f)) {
            str = "radius=" + this.radius + ", ";
        }
        return "RadialGradient(colors=" + this.colors + ", stops=" + this.stops + ", " + str2 + str + "tileMode=" + ((java.lang.Object) androidx.compose.ui.graphics.TileMode.m3844toStringimpl(this.tileMode)) + ')';
    }
}
