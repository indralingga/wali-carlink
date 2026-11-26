package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: GraphicsLayerScope.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R*\u0010\b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007R \u0010\u0011\u001a\u00020\u00128fX¦\u000e¢\u0006\u0012\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u001f\u001a\u0004\u0018\u00010 8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0018\u0010&\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0005\"\u0004\b(\u0010\u0007R\u0018\u0010)\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010\u0005\"\u0004\b+\u0010\u0007R\u0018\u0010,\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010\u0005\"\u0004\b.\u0010\u0007R\u0018\u0010/\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b0\u0010\u0005\"\u0004\b1\u0010\u0007R\u0018\u00102\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b3\u0010\u0005\"\u0004\b4\u0010\u0007R\u0018\u00105\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b6\u0010\u0005\"\u0004\b7\u0010\u0007R\u0018\u00108\u001a\u000209X¦\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020?8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b@\u0010\u000bR*\u0010A\u001a\u00020\t2\u0006\u0010A\u001a\u00020\t8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bB\u0010\u000b\"\u0004\bC\u0010\rR\u001e\u0010D\u001a\u00020EX¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bF\u0010\u000b\"\u0004\bG\u0010\rR\u0018\u0010H\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\bI\u0010\u0005\"\u0004\bJ\u0010\u0007R\u0018\u0010K\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\bL\u0010\u0005\"\u0004\bM\u0010\u0007ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006NÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Landroidx/compose/ui/unit/Density;", "alpha", "", "getAlpha", "()F", "setAlpha", "(F)V", "ambientShadowColor", "Landroidx/compose/ui/graphics/Color;", "getAmbientShadowColor-0d7_KjU", "()J", "setAmbientShadowColor-8_81llA", "(J)V", "cameraDistance", "getCameraDistance", "setCameraDistance", "clip", "", "getClip$annotations", "()V", "getClip", "()Z", "setClip", "(Z)V", "compositingStrategy", "Landroidx/compose/ui/graphics/CompositingStrategy;", "getCompositingStrategy--NrFUSI", "()I", "setCompositingStrategy-aDBOjCE", "(I)V", "<anonymous parameter 0>", "Landroidx/compose/ui/graphics/RenderEffect;", "renderEffect", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "rotationX", "getRotationX", "setRotationX", "rotationY", "getRotationY", "setRotationY", "rotationZ", "getRotationZ", "setRotationZ", "scaleX", "getScaleX", "setScaleX", "scaleY", "getScaleY", "setScaleY", "shadowElevation", "getShadowElevation", "setShadowElevation", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "spotShadowColor", "getSpotShadowColor-0d7_KjU", "setSpotShadowColor-8_81llA", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "getTransformOrigin-SzJe1aQ", "setTransformOrigin-__ExYCQ", "translationX", "getTranslationX", "setTranslationX", "translationY", "getTranslationY", "setTranslationY", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface GraphicsLayerScope extends androidx.compose.ui.unit.Density {
    float getAlpha();

    float getCameraDistance();

    boolean getClip();

    default androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
        return null;
    }

    float getRotationX();

    float getRotationY();

    float getRotationZ();

    float getScaleX();

    float getScaleY();

    float getShadowElevation();

    androidx.compose.ui.graphics.Shape getShape();

    /* JADX INFO: renamed from: getTransformOrigin-SzJe1aQ, reason: not valid java name */
    long mo3663getTransformOriginSzJe1aQ();

    float getTranslationX();

    float getTranslationY();

    void setAlpha(float f);

    /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA, reason: not valid java name */
    default void mo3664setAmbientShadowColor8_81llA(long j) {
    }

    void setCameraDistance(float f);

    void setClip(boolean z);

    /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE, reason: not valid java name */
    default void mo3665setCompositingStrategyaDBOjCE(int i) {
    }

    default void setRenderEffect(androidx.compose.ui.graphics.RenderEffect renderEffect) {
    }

    void setRotationX(float f);

    void setRotationY(float f);

    void setRotationZ(float f);

    void setScaleX(float f);

    void setScaleY(float f);

    void setShadowElevation(float f);

    void setShape(androidx.compose.ui.graphics.Shape shape);

    /* JADX INFO: renamed from: setSpotShadowColor-8_81llA, reason: not valid java name */
    default void mo3666setSpotShadowColor8_81llA(long j) {
    }

    /* JADX INFO: renamed from: setTransformOrigin-__ExYCQ, reason: not valid java name */
    void mo3667setTransformOrigin__ExYCQ(long j);

    void setTranslationX(float f);

    void setTranslationY(float f);

    /* JADX INFO: compiled from: GraphicsLayerScope.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void getClip$annotations() {
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m3672roundToPxR2X_6o(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, long j) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo370roundToPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m3673roundToPx0680j_4(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, float f) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo371roundToPx0680j_4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m3677toDpGaN1DYA(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, long j) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo372toDpGaN1DYA(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m3678toDpu2uoSUM(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, float f) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo373toDpu2uoSUM(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m3679toDpu2uoSUM(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, int i) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo374toDpu2uoSUM(i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m3680toDpSizekrfVVM(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, long j) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo375toDpSizekrfVVM(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m3681toPxR2X_6o(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, long j) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo376toPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m3682toPx0680j_4(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, float f) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo377toPx0680j_4(f);
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, androidx.compose.ui.unit.DpRect dpRect) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.toRect(dpRect);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m3683toSizeXkaWNTQ(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, long j) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo378toSizeXkaWNTQ(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m3684toSp0xMU5do(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, float f) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo379toSp0xMU5do(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m3685toSpkPz2Gy4(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, float f) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo380toSpkPz2Gy4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m3686toSpkPz2Gy4(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, int i) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo381toSpkPz2Gy4(i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU, reason: not valid java name */
        public static long m3668getAmbientShadowColor0d7_KjU(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo3659getAmbientShadowColor0d7_KjU();
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: setAmbientShadowColor-8_81llA, reason: not valid java name */
        public static void m3674setAmbientShadowColor8_81llA(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, long j) {
            androidx.compose.ui.graphics.GraphicsLayerScope.super.mo3664setAmbientShadowColor8_81llA(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU, reason: not valid java name */
        public static long m3671getSpotShadowColor0d7_KjU(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo3662getSpotShadowColor0d7_KjU();
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: setSpotShadowColor-8_81llA, reason: not valid java name */
        public static void m3676setSpotShadowColor8_81llA(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, long j) {
            androidx.compose.ui.graphics.GraphicsLayerScope.super.mo3666setSpotShadowColor8_81llA(j);
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.graphics.RenderEffect getRenderEffect(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.getRenderEffect();
        }

        @java.lang.Deprecated
        public static void setRenderEffect(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, androidx.compose.ui.graphics.RenderEffect renderEffect) {
            androidx.compose.ui.graphics.GraphicsLayerScope.super.setRenderEffect(renderEffect);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI, reason: not valid java name */
        public static int m3669getCompositingStrategyNrFUSI(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo3660getCompositingStrategyNrFUSI();
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: setCompositingStrategy-aDBOjCE, reason: not valid java name */
        public static void m3675setCompositingStrategyaDBOjCE(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope, int i) {
            androidx.compose.ui.graphics.GraphicsLayerScope.super.mo3665setCompositingStrategyaDBOjCE(i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public static long m3670getSizeNHjbRc(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
            return androidx.compose.ui.graphics.GraphicsLayerScope.super.mo3661getSizeNHjbRc();
        }
    }

    /* JADX INFO: renamed from: getAmbientShadowColor-0d7_KjU, reason: not valid java name */
    default long mo3659getAmbientShadowColor0d7_KjU() {
        return androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor();
    }

    /* JADX INFO: renamed from: getSpotShadowColor-0d7_KjU, reason: not valid java name */
    default long mo3662getSpotShadowColor0d7_KjU() {
        return androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor();
    }

    /* JADX INFO: renamed from: getCompositingStrategy--NrFUSI, reason: not valid java name */
    default int mo3660getCompositingStrategyNrFUSI() {
        return androidx.compose.ui.graphics.CompositingStrategy.INSTANCE.m3563getAutoNrFUSI();
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    default long mo3661getSizeNHjbRc() {
        return androidx.compose.ui.geometry.Size.INSTANCE.m3310getUnspecifiedNHjbRc();
    }
}
