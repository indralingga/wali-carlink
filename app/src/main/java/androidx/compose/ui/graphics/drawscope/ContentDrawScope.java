package androidx.compose.ui.graphics.drawscope;

/* JADX INFO: compiled from: ContentDrawScope.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawContent", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface ContentDrawScope extends androidx.compose.ui.graphics.drawscope.DrawScope {
    void drawContent();

    /* JADX INFO: compiled from: ContentDrawScope.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        /* JADX INFO: renamed from: drawImage-AZ2fEMs, reason: not valid java name */
        public static void m3972drawImageAZ2fEMs(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, androidx.compose.ui.graphics.ImageBitmap imageBitmap, long j, long j2, long j3, long j4, float f, androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle, androidx.compose.ui.graphics.ColorFilter colorFilter, int i, int i2) {
            androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo3929drawImageAZ2fEMs(imageBitmap, j, j2, j3, j4, f, drawStyle, colorFilter, i, i2);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
        public static long m3973getCenterF1C5BW0(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo4022getCenterF1C5BW0();
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public static long m3974getSizeNHjbRc(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo4023getSizeNHjbRc();
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m3975roundToPxR2X_6o(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, long j) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo370roundToPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m3976roundToPx0680j_4(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, float f) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo371roundToPx0680j_4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m3977toDpGaN1DYA(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, long j) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo372toDpGaN1DYA(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m3978toDpu2uoSUM(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, float f) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo373toDpu2uoSUM(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m3979toDpu2uoSUM(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, int i) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo374toDpu2uoSUM(i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m3980toDpSizekrfVVM(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, long j) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo375toDpSizekrfVVM(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m3981toPxR2X_6o(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, long j) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo376toPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m3982toPx0680j_4(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, float f) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo377toPx0680j_4(f);
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, androidx.compose.ui.unit.DpRect dpRect) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.toRect(dpRect);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m3983toSizeXkaWNTQ(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, long j) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo378toSizeXkaWNTQ(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m3984toSp0xMU5do(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, float f) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo379toSp0xMU5do(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m3985toSpkPz2Gy4(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, float f) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo380toSpkPz2Gy4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m3986toSpkPz2Gy4(androidx.compose.ui.graphics.drawscope.ContentDrawScope contentDrawScope, int i) {
            return androidx.compose.ui.graphics.drawscope.ContentDrawScope.super.mo381toSpkPz2Gy4(i);
        }
    }
}
