package androidx.compose.foundation;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010\u001e\u001a\u00020\u001f*\u00020 2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002JF\u0010'\u001a\u00020\u001f*\u00020 2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010!\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R,\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006/"}, d2 = {"Landroidx/compose/foundation/BorderModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "widthParameter", "Landroidx/compose/ui/unit/Dp;", "brushParameter", "Landroidx/compose/ui/graphics/Brush;", "shapeParameter", "Landroidx/compose/ui/graphics/Shape;", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "borderCache", "Landroidx/compose/foundation/BorderCache;", "value", "brush", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "setBrush", "(Landroidx/compose/ui/graphics/Brush;)V", "drawWithCacheModifierNode", "Landroidx/compose/ui/draw/CacheDrawModifierNode;", "shape", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "width", "getWidth-D9Ej5fM", "()F", "setWidth-0680j_4", "(F)V", "F", "drawGenericBorder", "Landroidx/compose/ui/draw/DrawResult;", "Landroidx/compose/ui/draw/CacheDrawScope;", "outline", "Landroidx/compose/ui/graphics/Outline$Generic;", "fillArea", "", "strokeWidth", "", "drawRoundRectBorder", "Landroidx/compose/ui/graphics/Outline$Rounded;", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "borderSize", "Landroidx/compose/ui/geometry/Size;", "drawRoundRectBorder-JqoCqck", "(Landroidx/compose/ui/draw/CacheDrawScope;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Outline$Rounded;JJZF)Landroidx/compose/ui/draw/DrawResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BorderModifierNode extends androidx.compose.ui.node.DelegatingNode {
    public static final int $stable = 8;
    private androidx.compose.foundation.BorderCache borderCache;
    private androidx.compose.ui.graphics.Brush brush;
    private final androidx.compose.ui.draw.CacheDrawModifierNode drawWithCacheModifierNode;
    private androidx.compose.ui.graphics.Shape shape;
    private float width;

    public /* synthetic */ BorderModifierNode(float f, androidx.compose.ui.graphics.Brush brush, androidx.compose.ui.graphics.Shape shape, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(f, brush, shape);
    }

    public final androidx.compose.ui.graphics.Brush getBrush() {
        return this.brush;
    }

    public final androidx.compose.ui.graphics.Shape getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name and from getter */
    public final float getWidth() {
        return this.width;
    }

    private BorderModifierNode(float f, androidx.compose.ui.graphics.Brush brush, androidx.compose.ui.graphics.Shape shape) {
        this.width = f;
        this.brush = brush;
        this.shape = shape;
        this.drawWithCacheModifierNode = (androidx.compose.ui.draw.CacheDrawModifierNode) delegate(androidx.compose.ui.draw.DrawModifierKt.CacheDrawModifierNode(new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.foundation.BorderModifierNode$drawWithCacheModifierNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                if (cacheDrawScope.mo377toPx0680j_4(this.this$0.getWidth()) < 0.0f || androidx.compose.ui.geometry.Size.m3301getMinDimensionimpl(cacheDrawScope.m3140getSizeNHjbRc()) <= 0.0f) {
                    return androidx.compose.foundation.BorderKt.drawContentWithoutBorder(cacheDrawScope);
                }
                float f2 = 2;
                float fMin = java.lang.Math.min(androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.this$0.getWidth(), androidx.compose.ui.unit.Dp.INSTANCE.m5813getHairlineD9Ej5fM()) ? 1.0f : (float) java.lang.Math.ceil(cacheDrawScope.mo377toPx0680j_4(this.this$0.getWidth())), (float) java.lang.Math.ceil(androidx.compose.ui.geometry.Size.m3301getMinDimensionimpl(cacheDrawScope.m3140getSizeNHjbRc()) / f2));
                float f3 = fMin / f2;
                long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(f3, f3);
                long jSize = androidx.compose.ui.geometry.SizeKt.Size(androidx.compose.ui.geometry.Size.m3302getWidthimpl(cacheDrawScope.m3140getSizeNHjbRc()) - fMin, androidx.compose.ui.geometry.Size.m3299getHeightimpl(cacheDrawScope.m3140getSizeNHjbRc()) - fMin);
                boolean z = f2 * fMin > androidx.compose.ui.geometry.Size.m3301getMinDimensionimpl(cacheDrawScope.m3140getSizeNHjbRc());
                androidx.compose.ui.graphics.Outline outlineMo324createOutlinePq9zytI = this.this$0.getShape().mo324createOutlinePq9zytI(cacheDrawScope.m3140getSizeNHjbRc(), cacheDrawScope.getLayoutDirection(), cacheDrawScope);
                if (outlineMo324createOutlinePq9zytI instanceof androidx.compose.ui.graphics.Outline.Generic) {
                    androidx.compose.foundation.BorderModifierNode borderModifierNode = this.this$0;
                    return borderModifierNode.drawGenericBorder(cacheDrawScope, borderModifierNode.getBrush(), (androidx.compose.ui.graphics.Outline.Generic) outlineMo324createOutlinePq9zytI, z, fMin);
                }
                if (outlineMo324createOutlinePq9zytI instanceof androidx.compose.ui.graphics.Outline.Rounded) {
                    androidx.compose.foundation.BorderModifierNode borderModifierNode2 = this.this$0;
                    return borderModifierNode2.m291drawRoundRectBorderJqoCqck(cacheDrawScope, borderModifierNode2.getBrush(), (androidx.compose.ui.graphics.Outline.Rounded) outlineMo324createOutlinePq9zytI, jOffset, jSize, z, fMin);
                }
                if (outlineMo324createOutlinePq9zytI instanceof androidx.compose.ui.graphics.Outline.Rectangle) {
                    return androidx.compose.foundation.BorderKt.m288drawRectBorderNsqcLGU(cacheDrawScope, this.this$0.getBrush(), jOffset, jSize, z, fMin);
                }
                throw new kotlin.NoWhenBranchMatchedException();
            }
        }));
    }

    /* JADX INFO: renamed from: setWidth-0680j_4, reason: not valid java name */
    public final void m293setWidth0680j_4(float f) {
        if (androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.width, f)) {
            return;
        }
        this.width = f;
        this.drawWithCacheModifierNode.invalidateDrawCache();
    }

    public final void setBrush(androidx.compose.ui.graphics.Brush brush) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.brush, brush)) {
            return;
        }
        this.brush = brush;
        this.drawWithCacheModifierNode.invalidateDrawCache();
    }

    public final void setShape(androidx.compose.ui.graphics.Shape shape) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.shape, shape)) {
            return;
        }
        this.shape = shape;
        this.drawWithCacheModifierNode.invalidateDrawCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x00dd  */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [T, androidx.compose.ui.graphics.ImageBitmap] */
    public final androidx.compose.ui.draw.DrawResult drawGenericBorder(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, final androidx.compose.ui.graphics.Brush brush, final androidx.compose.ui.graphics.Outline.Generic generic, boolean z, float f) {
        int iM3695getArgb8888_sVssgQ;
        androidx.compose.ui.graphics.ColorFilter colorFilterM3515tintxETnrds$default;
        boolean z2;
        ?? r12;
        androidx.compose.ui.graphics.Canvas canvas;
        if (z) {
            return cacheDrawScope.onDrawWithContent(new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit>() { // from class: androidx.compose.foundation.BorderModifierNode.drawGenericBorder.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                    invoke2(contentDrawScope);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                    contentDrawScope.drawContent();
                    androidx.compose.ui.graphics.drawscope.DrawScope.m4013drawPathGBMwjPU$default(contentDrawScope, generic.getPath(), brush, 0.0f, null, null, 0, 60, null);
                }
            });
        }
        if (brush instanceof androidx.compose.ui.graphics.SolidColor) {
            iM3695getArgb8888_sVssgQ = androidx.compose.ui.graphics.ImageBitmapConfig.INSTANCE.m3694getAlpha8_sVssgQ();
            colorFilterM3515tintxETnrds$default = androidx.compose.ui.graphics.ColorFilter.Companion.m3515tintxETnrds$default(androidx.compose.ui.graphics.ColorFilter.INSTANCE, ((androidx.compose.ui.graphics.SolidColor) brush).getValue(), 0, 2, null);
        } else {
            iM3695getArgb8888_sVssgQ = androidx.compose.ui.graphics.ImageBitmapConfig.INSTANCE.m3695getArgb8888_sVssgQ();
            colorFilterM3515tintxETnrds$default = null;
        }
        final androidx.compose.ui.geometry.Rect bounds = generic.getPath().getBounds();
        if (this.borderCache == null) {
            this.borderCache = new androidx.compose.foundation.BorderCache(null, null, null, null, 15, null);
        }
        androidx.compose.foundation.BorderCache borderCache = this.borderCache;
        kotlin.jvm.internal.Intrinsics.checkNotNull(borderCache);
        androidx.compose.ui.graphics.Path pathObtainPath = borderCache.obtainPath();
        pathObtainPath.reset();
        pathObtainPath.addRect(bounds);
        pathObtainPath.mo3366opN5in7k0(pathObtainPath, generic.getPath(), androidx.compose.ui.graphics.PathOperation.INSTANCE.m3765getDifferenceb3I0S0c());
        final kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        final long jIntSize = androidx.compose.ui.unit.IntSizeKt.IntSize((int) java.lang.Math.ceil(bounds.getWidth()), (int) java.lang.Math.ceil(bounds.getHeight()));
        androidx.compose.foundation.BorderCache borderCache2 = this.borderCache;
        kotlin.jvm.internal.Intrinsics.checkNotNull(borderCache2);
        androidx.compose.ui.graphics.ImageBitmap imageBitmap = borderCache2.imageBitmap;
        androidx.compose.ui.graphics.Canvas canvas2 = borderCache2.canvas;
        androidx.compose.ui.graphics.ImageBitmapConfig imageBitmapConfigM3687boximpl = imageBitmap != null ? androidx.compose.ui.graphics.ImageBitmapConfig.m3687boximpl(imageBitmap.mo3341getConfig_sVssgQ()) : null;
        int iM3695getArgb8888_sVssgQ2 = androidx.compose.ui.graphics.ImageBitmapConfig.INSTANCE.m3695getArgb8888_sVssgQ();
        if (imageBitmapConfigM3687boximpl != null && androidx.compose.ui.graphics.ImageBitmapConfig.m3690equalsimpl0(imageBitmapConfigM3687boximpl.m3693unboximpl(), iM3695getArgb8888_sVssgQ2)) {
            z2 = true;
        } else {
            if (androidx.compose.ui.graphics.ImageBitmapConfig.m3689equalsimpl(iM3695getArgb8888_sVssgQ, imageBitmap != null ? androidx.compose.ui.graphics.ImageBitmapConfig.m3687boximpl(imageBitmap.mo3341getConfig_sVssgQ()) : null)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (imageBitmap == null || canvas2 == null || androidx.compose.ui.geometry.Size.m3302getWidthimpl(cacheDrawScope.m3140getSizeNHjbRc()) > imageBitmap.getWidth() || androidx.compose.ui.geometry.Size.m3299getHeightimpl(cacheDrawScope.m3140getSizeNHjbRc()) > imageBitmap.getHeight() || !z2) {
            androidx.compose.ui.graphics.ImageBitmap imageBitmapM3700ImageBitmapx__hDU$default = androidx.compose.ui.graphics.ImageBitmapKt.m3700ImageBitmapx__hDU$default(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(jIntSize), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(jIntSize), iM3695getArgb8888_sVssgQ, false, null, 24, null);
            borderCache2.imageBitmap = imageBitmapM3700ImageBitmapx__hDU$default;
            androidx.compose.ui.graphics.Canvas Canvas = androidx.compose.ui.graphics.CanvasKt.Canvas(imageBitmapM3700ImageBitmapx__hDU$default);
            borderCache2.canvas = Canvas;
            r12 = imageBitmapM3700ImageBitmapx__hDU$default;
            canvas = Canvas;
        } else {
            r12 = imageBitmap;
            canvas = canvas2;
        }
        androidx.compose.ui.graphics.drawscope.CanvasDrawScope canvasDrawScope = borderCache2.canvasDrawScope;
        if (canvasDrawScope == null) {
            canvasDrawScope = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope();
            borderCache2.canvasDrawScope = canvasDrawScope;
        }
        androidx.compose.ui.graphics.drawscope.CanvasDrawScope canvasDrawScope2 = canvasDrawScope;
        long jM5975toSizeozmzZPI = androidx.compose.ui.unit.IntSizeKt.m5975toSizeozmzZPI(jIntSize);
        androidx.compose.ui.unit.LayoutDirection layoutDirection = cacheDrawScope.getLayoutDirection();
        androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams drawParams = canvasDrawScope2.getDrawParams();
        androidx.compose.ui.unit.Density density = drawParams.getDensity();
        androidx.compose.ui.unit.LayoutDirection layoutDirection2 = drawParams.getLayoutDirection();
        androidx.compose.ui.graphics.Canvas canvas3 = drawParams.getCanvas();
        long size = drawParams.getSize();
        androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope2.getDrawParams();
        drawParams2.setDensity(cacheDrawScope);
        drawParams2.setLayoutDirection(layoutDirection);
        drawParams2.setCanvas(canvas);
        drawParams2.m3947setSizeuvyYCjk(jM5975toSizeozmzZPI);
        canvas.save();
        androidx.compose.ui.graphics.drawscope.CanvasDrawScope canvasDrawScope3 = canvasDrawScope2;
        androidx.compose.ui.graphics.drawscope.DrawScope.m4018drawRectnJ9OG0$default(canvasDrawScope3, androidx.compose.ui.graphics.Color.INSTANCE.m3500getBlack0d7_KjU(), 0L, jM5975toSizeozmzZPI, 0.0f, null, null, androidx.compose.ui.graphics.BlendMode.INSTANCE.m3389getClear0nO6VwU(), 58, null);
        float f2 = -bounds.getLeft();
        float f3 = -bounds.getTop();
        canvasDrawScope3.getDrawContext().getTransform().translate(f2, f3);
        androidx.compose.ui.graphics.drawscope.DrawScope.m4013drawPathGBMwjPU$default(canvasDrawScope3, generic.getPath(), brush, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);
        float f4 = 1;
        float fM3302getWidthimpl = (androidx.compose.ui.geometry.Size.m3302getWidthimpl(canvasDrawScope3.mo4023getSizeNHjbRc()) + f4) / androidx.compose.ui.geometry.Size.m3302getWidthimpl(canvasDrawScope3.mo4023getSizeNHjbRc());
        float fM3299getHeightimpl = (androidx.compose.ui.geometry.Size.m3299getHeightimpl(canvasDrawScope3.mo4023getSizeNHjbRc()) + f4) / androidx.compose.ui.geometry.Size.m3299getHeightimpl(canvasDrawScope3.mo4023getSizeNHjbRc());
        long jMo4022getCenterF1C5BW0 = canvasDrawScope3.mo4022getCenterF1C5BW0();
        androidx.compose.ui.graphics.drawscope.DrawContext drawContext = canvasDrawScope3.getDrawContext();
        long jMo3948getSizeNHjbRc = drawContext.mo3948getSizeNHjbRc();
        drawContext.getCanvas().save();
        drawContext.getTransform().mo3955scale0AR0LA0(fM3302getWidthimpl, fM3299getHeightimpl, jMo4022getCenterF1C5BW0);
        androidx.compose.ui.graphics.drawscope.DrawScope.m4013drawPathGBMwjPU$default(canvasDrawScope3, pathObtainPath, brush, 0.0f, null, null, androidx.compose.ui.graphics.BlendMode.INSTANCE.m3389getClear0nO6VwU(), 28, null);
        drawContext.getCanvas().restore();
        drawContext.mo3949setSizeuvyYCjk(jMo3948getSizeNHjbRc);
        canvasDrawScope3.getDrawContext().getTransform().translate(-f2, -f3);
        canvas.restore();
        androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope2.getDrawParams();
        drawParams3.setDensity(density);
        drawParams3.setLayoutDirection(layoutDirection2);
        drawParams3.setCanvas(canvas3);
        drawParams3.m3947setSizeuvyYCjk(size);
        r12.prepareToDraw();
        objectRef.element = r12;
        final androidx.compose.ui.graphics.ColorFilter colorFilter = colorFilterM3515tintxETnrds$default;
        return cacheDrawScope.onDrawWithContent(new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit>() { // from class: androidx.compose.foundation.BorderModifierNode.drawGenericBorder.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                invoke2(contentDrawScope);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                contentDrawScope.drawContent();
                androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope2 = contentDrawScope;
                float left = bounds.getLeft();
                float top = bounds.getTop();
                kotlin.jvm.internal.Ref.ObjectRef<androidx.compose.ui.graphics.ImageBitmap> objectRef2 = objectRef;
                long j = jIntSize;
                androidx.compose.ui.graphics.ColorFilter colorFilter2 = colorFilter;
                contentDrawScope2.getDrawContext().getTransform().translate(left, top);
                androidx.compose.ui.graphics.drawscope.DrawScope.m4007drawImageAZ2fEMs$default(contentDrawScope2, objectRef2.element, 0L, j, 0L, 0L, 0.0f, null, colorFilter2, 0, 0, 890, null);
                contentDrawScope2.getDrawContext().getTransform().translate(-left, -top);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawRoundRectBorder-JqoCqck, reason: not valid java name */
    public final androidx.compose.ui.draw.DrawResult m291drawRoundRectBorderJqoCqck(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope, final androidx.compose.ui.graphics.Brush brush, androidx.compose.ui.graphics.Outline.Rounded rounded, final long j, final long j2, final boolean z, final float f) {
        if (androidx.compose.ui.geometry.RoundRectKt.isSimple(rounded.getRoundRect())) {
            final long jM3283getTopLeftCornerRadiuskKHJgLs = rounded.getRoundRect().m3283getTopLeftCornerRadiuskKHJgLs();
            final float f2 = f / 2;
            final androidx.compose.ui.graphics.drawscope.Stroke stroke = new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null);
            return cacheDrawScope.onDrawWithContent(new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                    invoke2(contentDrawScope);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                    contentDrawScope.drawContent();
                    if (z) {
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4019drawRoundRectZuiqVtQ$default(contentDrawScope, brush, 0L, 0L, jM3283getTopLeftCornerRadiuskKHJgLs, 0.0f, null, null, 0, 246, null);
                        return;
                    }
                    float fM3208getXimpl = androidx.compose.ui.geometry.CornerRadius.m3208getXimpl(jM3283getTopLeftCornerRadiuskKHJgLs);
                    float f3 = f2;
                    if (fM3208getXimpl < f3) {
                        androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope2 = contentDrawScope;
                        float f4 = f;
                        float fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(contentDrawScope.mo4023getSizeNHjbRc()) - f;
                        float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(contentDrawScope.mo4023getSizeNHjbRc()) - f;
                        int iM3462getDifferencertfAjoo = androidx.compose.ui.graphics.ClipOp.INSTANCE.m3462getDifferencertfAjoo();
                        androidx.compose.ui.graphics.Brush brush2 = brush;
                        long j3 = jM3283getTopLeftCornerRadiuskKHJgLs;
                        androidx.compose.ui.graphics.drawscope.DrawContext drawContext = contentDrawScope2.getDrawContext();
                        long jMo3948getSizeNHjbRc = drawContext.mo3948getSizeNHjbRc();
                        drawContext.getCanvas().save();
                        drawContext.getTransform().mo3951clipRectN_I0leg(f4, f4, fM3302getWidthimpl, fM3299getHeightimpl, iM3462getDifferencertfAjoo);
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4019drawRoundRectZuiqVtQ$default(contentDrawScope2, brush2, 0L, 0L, j3, 0.0f, null, null, 0, 246, null);
                        drawContext.getCanvas().restore();
                        drawContext.mo3949setSizeuvyYCjk(jMo3948getSizeNHjbRc);
                        return;
                    }
                    androidx.compose.ui.graphics.drawscope.DrawScope.m4019drawRoundRectZuiqVtQ$default(contentDrawScope, brush, j, j2, androidx.compose.foundation.BorderKt.m289shrinkKibmq7A(jM3283getTopLeftCornerRadiuskKHJgLs, f3), 0.0f, stroke, null, 0, 208, null);
                }
            });
        }
        if (this.borderCache == null) {
            this.borderCache = new androidx.compose.foundation.BorderCache(null, null, null, null, 15, null);
        }
        androidx.compose.foundation.BorderCache borderCache = this.borderCache;
        kotlin.jvm.internal.Intrinsics.checkNotNull(borderCache);
        final androidx.compose.ui.graphics.Path pathCreateRoundRectPath = androidx.compose.foundation.BorderKt.createRoundRectPath(borderCache.obtainPath(), rounded.getRoundRect(), f, z);
        return cacheDrawScope.onDrawWithContent(new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit>() { // from class: androidx.compose.foundation.BorderModifierNode$drawRoundRectBorder$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                invoke2(contentDrawScope);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
                contentDrawScope.drawContent();
                androidx.compose.ui.graphics.drawscope.DrawScope.m4013drawPathGBMwjPU$default(contentDrawScope, pathCreateRoundRectPath, brush, 0.0f, null, null, 0, 60, null);
            }
        });
    }
}
