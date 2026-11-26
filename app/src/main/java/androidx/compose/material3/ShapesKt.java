package androidx.compose.material3;

/* JADX INFO: compiled from: Shapes.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u000bH\u0000\u001a\f\u0010\f\u001a\u00020\u000b*\u00020\u000bH\u0000\u001a\u0014\u0010\r\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0007H\u0000\u001a\f\u0010\u000e\u001a\u00020\u000b*\u00020\u000bH\u0000\u001a\f\u0010\u000f\u001a\u00020\u000b*\u00020\u000bH\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"LocalShapes", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/Shapes;", "getLocalShapes", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "value", "Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "getValue", "(Landroidx/compose/material3/tokens/ShapeKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "bottom", "Landroidx/compose/foundation/shape/CornerBasedShape;", "end", "fromToken", "start", "top", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ShapesKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.Shapes> LocalShapes = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(new kotlin.jvm.functions.Function0<androidx.compose.material3.Shapes>() { // from class: androidx.compose.material3.ShapesKt$LocalShapes$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.material3.Shapes invoke() {
            return new androidx.compose.material3.Shapes(null, null, null, null, null, 31, null);
        }
    });

    /* JADX INFO: compiled from: Shapes.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.compose.material3.tokens.ShapeKeyTokens.values().length];
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerExtraLarge.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerExtraLargeTop.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerExtraSmall.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerExtraSmallTop.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerFull.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerLarge.ordinal()] = 6;
            } catch (java.lang.NoSuchFieldError unused6) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerLargeEnd.ordinal()] = 7;
            } catch (java.lang.NoSuchFieldError unused7) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerLargeTop.ordinal()] = 8;
            } catch (java.lang.NoSuchFieldError unused8) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerMedium.ordinal()] = 9;
            } catch (java.lang.NoSuchFieldError unused9) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerNone.ordinal()] = 10;
            } catch (java.lang.NoSuchFieldError unused10) {
            }
            try {
                iArr[androidx.compose.material3.tokens.ShapeKeyTokens.CornerSmall.ordinal()] = 11;
            } catch (java.lang.NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.Shapes> getLocalShapes() {
        return LocalShapes;
    }

    public static final androidx.compose.ui.graphics.Shape fromToken(androidx.compose.material3.Shapes shapes, androidx.compose.material3.tokens.ShapeKeyTokens shapeKeyTokens) {
        switch (androidx.compose.material3.ShapesKt.WhenMappings.$EnumSwitchMapping$0[shapeKeyTokens.ordinal()]) {
            case 1:
                return shapes.getExtraLarge();
            case 2:
                return top(shapes.getExtraLarge());
            case 3:
                return shapes.getExtraSmall();
            case 4:
                return top(shapes.getExtraSmall());
            case 5:
                return androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape();
            case 6:
                return shapes.getLarge();
            case 7:
                return end(shapes.getLarge());
            case 8:
                return top(shapes.getLarge());
            case 9:
                return shapes.getMedium();
            case 10:
                return androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape();
            case 11:
                return shapes.getSmall();
            default:
                throw new kotlin.NoWhenBranchMatchedException();
        }
    }

    public static final androidx.compose.ui.graphics.Shape getValue(androidx.compose.material3.tokens.ShapeKeyTokens shapeKeyTokens, androidx.compose.runtime.Composer composer, int i) {
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 1629172543, "C192@7777L6:Shapes.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1629172543, i, -1, "androidx.compose.material3.<get-value> (Shapes.kt:192)");
        }
        androidx.compose.ui.graphics.Shape shapeFromToken = fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getShapes(composer, 6), shapeKeyTokens);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        return shapeFromToken;
    }

    public static final androidx.compose.foundation.shape.CornerBasedShape top(androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape) {
        float f = (float) 0.0d;
        return androidx.compose.foundation.shape.CornerBasedShape.copy$default(cornerBasedShape, null, null, androidx.compose.foundation.shape.CornerSizeKt.m888CornerSize0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(f)), androidx.compose.foundation.shape.CornerSizeKt.m888CornerSize0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(f)), 3, null);
    }

    public static final androidx.compose.foundation.shape.CornerBasedShape bottom(androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape) {
        float f = (float) 0.0d;
        return androidx.compose.foundation.shape.CornerBasedShape.copy$default(cornerBasedShape, androidx.compose.foundation.shape.CornerSizeKt.m888CornerSize0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(f)), androidx.compose.foundation.shape.CornerSizeKt.m888CornerSize0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(f)), null, null, 12, null);
    }

    public static final androidx.compose.foundation.shape.CornerBasedShape start(androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape) {
        float f = (float) 0.0d;
        return androidx.compose.foundation.shape.CornerBasedShape.copy$default(cornerBasedShape, null, androidx.compose.foundation.shape.CornerSizeKt.m888CornerSize0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(f)), androidx.compose.foundation.shape.CornerSizeKt.m888CornerSize0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(f)), null, 9, null);
    }

    public static final androidx.compose.foundation.shape.CornerBasedShape end(androidx.compose.foundation.shape.CornerBasedShape cornerBasedShape) {
        float f = (float) 0.0d;
        return androidx.compose.foundation.shape.CornerBasedShape.copy$default(cornerBasedShape, androidx.compose.foundation.shape.CornerSizeKt.m888CornerSize0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(f)), null, null, androidx.compose.foundation.shape.CornerSizeKt.m888CornerSize0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(f)), 6, null);
    }
}
