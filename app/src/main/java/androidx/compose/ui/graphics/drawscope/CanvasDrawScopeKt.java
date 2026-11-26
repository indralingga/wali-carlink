package androidx.compose.ui.graphics.drawscope;

/* JADX INFO: compiled from: CanvasDrawScope.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"asDrawTransform", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CanvasDrawScopeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.graphics.drawscope.DrawTransform asDrawTransform(final androidx.compose.ui.graphics.drawscope.DrawContext drawContext) {
        return new androidx.compose.ui.graphics.drawscope.DrawTransform() { // from class: androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt.asDrawTransform.1
            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
            public long mo3953getSizeNHjbRc() {
                return drawContext.mo3948getSizeNHjbRc();
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
            public long mo3952getCenterF1C5BW0() {
                return androidx.compose.ui.geometry.SizeKt.m3312getCenteruvyYCjk(mo3953getSizeNHjbRc());
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public void inset(float left, float top, float right, float bottom) {
                androidx.compose.ui.graphics.Canvas canvas = drawContext.getCanvas();
                androidx.compose.ui.graphics.drawscope.DrawContext drawContext2 = drawContext;
                long jSize = androidx.compose.ui.geometry.SizeKt.Size(androidx.compose.ui.geometry.Size.m3302getWidthimpl(mo3953getSizeNHjbRc()) - (right + left), androidx.compose.ui.geometry.Size.m3299getHeightimpl(mo3953getSizeNHjbRc()) - (bottom + top));
                if (androidx.compose.ui.geometry.Size.m3302getWidthimpl(jSize) < 0.0f || androidx.compose.ui.geometry.Size.m3299getHeightimpl(jSize) < 0.0f) {
                    throw new java.lang.IllegalArgumentException("Width and height must be greater than or equal to zero".toString());
                }
                drawContext2.mo3949setSizeuvyYCjk(jSize);
                canvas.translate(left, top);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: clipRect-N_I0leg, reason: not valid java name */
            public void mo3951clipRectN_I0leg(float left, float top, float right, float bottom, int clipOp) {
                drawContext.getCanvas().mo3328clipRectN_I0leg(left, top, right, bottom, clipOp);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: clipPath-mtrdD-E, reason: not valid java name */
            public void mo3950clipPathmtrdDE(androidx.compose.ui.graphics.Path path, int clipOp) {
                drawContext.getCanvas().mo3327clipPathmtrdDE(path, clipOp);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            public void translate(float left, float top) {
                drawContext.getCanvas().translate(left, top);
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: rotate-Uv8p0NA, reason: not valid java name */
            public void mo3954rotateUv8p0NA(float degrees, long pivot) {
                androidx.compose.ui.graphics.Canvas canvas = drawContext.getCanvas();
                canvas.translate(androidx.compose.ui.geometry.Offset.m3233getXimpl(pivot), androidx.compose.ui.geometry.Offset.m3234getYimpl(pivot));
                canvas.rotate(degrees);
                canvas.translate(-androidx.compose.ui.geometry.Offset.m3233getXimpl(pivot), -androidx.compose.ui.geometry.Offset.m3234getYimpl(pivot));
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: scale-0AR0LA0, reason: not valid java name */
            public void mo3955scale0AR0LA0(float scaleX, float scaleY, long pivot) {
                androidx.compose.ui.graphics.Canvas canvas = drawContext.getCanvas();
                canvas.translate(androidx.compose.ui.geometry.Offset.m3233getXimpl(pivot), androidx.compose.ui.geometry.Offset.m3234getYimpl(pivot));
                canvas.scale(scaleX, scaleY);
                canvas.translate(-androidx.compose.ui.geometry.Offset.m3233getXimpl(pivot), -androidx.compose.ui.geometry.Offset.m3234getYimpl(pivot));
            }

            @Override // androidx.compose.ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: transform-58bKbWc, reason: not valid java name */
            public void mo3956transform58bKbWc(float[] matrix) {
                drawContext.getCanvas().mo3329concat58bKbWc(matrix);
            }
        };
    }
}
