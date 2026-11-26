package androidx.compose.ui.graphics.painter;

/* JADX INFO: compiled from: BitmapPainter.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\nH\u0014J\u0012\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\u0013\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\"\u0010$\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\f\u0010'\u001a\u00020(*\u00020)H\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u00020\u000eX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u0005X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006*"}, d2 = {"Landroidx/compose/ui/graphics/painter/BitmapPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "srcOffset", "Landroidx/compose/ui/unit/IntOffset;", "srcSize", "Landroidx/compose/ui/unit/IntSize;", "(Landroidx/compose/ui/graphics/ImageBitmap;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "filterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "getFilterQuality-f-v9h1I$ui_graphics_release", "()I", "setFilterQuality-vDHp3xo$ui_graphics_release", "(I)V", "I", "intrinsicSize", "Landroidx/compose/ui/geometry/Size;", "getIntrinsicSize-NH-jbRc", "()J", "size", "J", "applyAlpha", "", "applyColorFilter", "equals", "other", "", "hashCode", "", "toString", "", "validateSize", "validateSize-N5eqBDc", "(JJ)J", "onDraw", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BitmapPainter extends androidx.compose.ui.graphics.painter.Painter {
    private float alpha;
    private androidx.compose.ui.graphics.ColorFilter colorFilter;
    private int filterQuality;
    private final androidx.compose.ui.graphics.ImageBitmap image;
    private final long size;
    private final long srcOffset;
    private final long srcSize;

    public /* synthetic */ BitmapPainter(androidx.compose.ui.graphics.ImageBitmap imageBitmap, long j, long j2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(imageBitmap, j, j2);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyAlpha(float alpha) {
        this.alpha = alpha;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected boolean applyColorFilter(androidx.compose.ui.graphics.ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    /* JADX INFO: renamed from: getFilterQuality-f-v9h1I$ui_graphics_release, reason: not valid java name and from getter */
    public final int getFilterQuality() {
        return this.filterQuality;
    }

    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo$ui_graphics_release, reason: not valid java name */
    public final void m4094setFilterQualityvDHp3xo$ui_graphics_release(int i) {
        this.filterQuality = i;
    }

    public /* synthetic */ BitmapPainter(androidx.compose.ui.graphics.ImageBitmap imageBitmap, long j, long j2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(imageBitmap, (i & 2) != 0 ? androidx.compose.ui.unit.IntOffset.INSTANCE.m5933getZeronOccac() : j, (i & 4) != 0 ? androidx.compose.ui.unit.IntSizeKt.IntSize(imageBitmap.getWidth(), imageBitmap.getHeight()) : j2, null);
    }

    private BitmapPainter(androidx.compose.ui.graphics.ImageBitmap imageBitmap, long j, long j2) {
        this.image = imageBitmap;
        this.srcOffset = j;
        this.srcSize = j2;
        this.filterQuality = androidx.compose.ui.graphics.FilterQuality.INSTANCE.m3574getLowfv9h1I();
        this.size = m4091validateSizeN5eqBDc(j, j2);
        this.alpha = 1.0f;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected void onDraw(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
        androidx.compose.ui.graphics.drawscope.DrawScope.m4007drawImageAZ2fEMs$default(drawScope, this.image, this.srcOffset, this.srcSize, 0L, androidx.compose.ui.unit.IntSizeKt.IntSize(kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc())), kotlin.math.MathKt.roundToInt(androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc()))), this.alpha, null, this.colorFilter, 0, this.filterQuality, 328, null);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public long mo4093getIntrinsicSizeNHjbRc() {
        return androidx.compose.ui.unit.IntSizeKt.m5975toSizeozmzZPI(this.size);
    }

    /* JADX INFO: renamed from: validateSize-N5eqBDc, reason: not valid java name */
    private final long m4091validateSizeN5eqBDc(long srcOffset, long srcSize) {
        if (androidx.compose.ui.unit.IntOffset.m5923getXimpl(srcOffset) < 0 || androidx.compose.ui.unit.IntOffset.m5924getYimpl(srcOffset) < 0 || androidx.compose.ui.unit.IntSize.m5965getWidthimpl(srcSize) < 0 || androidx.compose.ui.unit.IntSize.m5964getHeightimpl(srcSize) < 0 || androidx.compose.ui.unit.IntSize.m5965getWidthimpl(srcSize) > this.image.getWidth() || androidx.compose.ui.unit.IntSize.m5964getHeightimpl(srcSize) > this.image.getHeight()) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        return srcSize;
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof androidx.compose.ui.graphics.painter.BitmapPainter)) {
            return false;
        }
        androidx.compose.ui.graphics.painter.BitmapPainter bitmapPainter = (androidx.compose.ui.graphics.painter.BitmapPainter) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.image, bitmapPainter.image) && androidx.compose.ui.unit.IntOffset.m5922equalsimpl0(this.srcOffset, bitmapPainter.srcOffset) && androidx.compose.ui.unit.IntSize.m5963equalsimpl0(this.srcSize, bitmapPainter.srcSize) && androidx.compose.ui.graphics.FilterQuality.m3569equalsimpl0(this.filterQuality, bitmapPainter.filterQuality);
    }

    public int hashCode() {
        return (((((this.image.hashCode() * 31) + androidx.compose.ui.unit.IntOffset.m5925hashCodeimpl(this.srcOffset)) * 31) + androidx.compose.ui.unit.IntSize.m5966hashCodeimpl(this.srcSize)) * 31) + androidx.compose.ui.graphics.FilterQuality.m3570hashCodeimpl(this.filterQuality);
    }

    public java.lang.String toString() {
        return "BitmapPainter(image=" + this.image + ", srcOffset=" + ((java.lang.Object) androidx.compose.ui.unit.IntOffset.m5930toStringimpl(this.srcOffset)) + ", srcSize=" + ((java.lang.Object) androidx.compose.ui.unit.IntSize.m5968toStringimpl(this.srcSize)) + ", filterQuality=" + ((java.lang.Object) androidx.compose.ui.graphics.FilterQuality.m3571toStringimpl(this.filterQuality)) + ')';
    }
}
