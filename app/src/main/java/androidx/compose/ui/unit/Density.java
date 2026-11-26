package androidx.compose.ui.unit;

/* JADX INFO: compiled from: Density.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0016\u0010\b\u001a\u00020\t*\u00020\nH\u0017ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\b\u001a\u00020\t*\u00020\rH\u0017ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\n*\u00020\u0003H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0010\u001a\u00020\n*\u00020\tH\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u0003*\u00020\nH\u0017ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0012J\u0016\u0010\u0019\u001a\u00020\u0003*\u00020\rH\u0017ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\f\u0010\u001d\u001a\u00020\u001e*\u00020\u001fH\u0017J\u0016\u0010 \u001a\u00020\u0016*\u00020\u0015H\u0017ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0018J\u0019\u0010\"\u001a\u00020\r*\u00020\u0003H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0019\u0010\"\u001a\u00020\r*\u00020\tH\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010%R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006&À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/FontScaling;", "density", "", "getDensity$annotations", "()V", "getDensity", "()F", "roundToPx", "", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "(J)F", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-kPz2Gy4", "(F)J", "(I)J", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Density extends androidx.compose.ui.unit.FontScaling {
    float getDensity();

    /* JADX INFO: compiled from: Density.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void getDensity$annotations() {
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m5783toDpGaN1DYA(androidx.compose.ui.unit.Density density, long j) {
            return androidx.compose.ui.unit.Density.super.mo372toDpGaN1DYA(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m5790toSp0xMU5do(androidx.compose.ui.unit.Density density, float f) {
            return androidx.compose.ui.unit.Density.super.mo379toSp0xMU5do(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m5788toPx0680j_4(androidx.compose.ui.unit.Density density, float f) {
            return androidx.compose.ui.unit.Density.super.mo377toPx0680j_4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m5782roundToPx0680j_4(androidx.compose.ui.unit.Density density, float f) {
            return androidx.compose.ui.unit.Density.super.mo371roundToPx0680j_4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m5787toPxR2X_6o(androidx.compose.ui.unit.Density density, long j) {
            return androidx.compose.ui.unit.Density.super.mo376toPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m5781roundToPxR2X_6o(androidx.compose.ui.unit.Density density, long j) {
            return androidx.compose.ui.unit.Density.super.mo370roundToPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m5785toDpu2uoSUM(androidx.compose.ui.unit.Density density, int i) {
            return androidx.compose.ui.unit.Density.super.mo374toDpu2uoSUM(i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m5792toSpkPz2Gy4(androidx.compose.ui.unit.Density density, int i) {
            return androidx.compose.ui.unit.Density.super.mo381toSpkPz2Gy4(i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m5784toDpu2uoSUM(androidx.compose.ui.unit.Density density, float f) {
            return androidx.compose.ui.unit.Density.super.mo373toDpu2uoSUM(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m5791toSpkPz2Gy4(androidx.compose.ui.unit.Density density, float f) {
            return androidx.compose.ui.unit.Density.super.mo380toSpkPz2Gy4(f);
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.Density density, androidx.compose.ui.unit.DpRect dpRect) {
            return androidx.compose.ui.unit.Density.super.toRect(dpRect);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m5789toSizeXkaWNTQ(androidx.compose.ui.unit.Density density, long j) {
            return androidx.compose.ui.unit.Density.super.mo378toSizeXkaWNTQ(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m5786toDpSizekrfVVM(androidx.compose.ui.unit.Density density, long j) {
            return androidx.compose.ui.unit.Density.super.mo375toDpSizekrfVVM(j);
        }
    }

    /* JADX INFO: renamed from: toPx-0680j_4 */
    default float mo377toPx0680j_4(float f) {
        return f * getDensity();
    }

    /* JADX INFO: renamed from: roundToPx-0680j_4 */
    default int mo371roundToPx0680j_4(float f) {
        float fMo377toPx0680j_4 = mo377toPx0680j_4(f);
        if (java.lang.Float.isInfinite(fMo377toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return kotlin.math.MathKt.roundToInt(fMo377toPx0680j_4);
    }

    /* JADX INFO: renamed from: toPx--R2X_6o */
    default float mo376toPxR2X_6o(long j) {
        if (!androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(androidx.compose.ui.unit.TextUnit.m5985getTypeUIouoOA(j), androidx.compose.ui.unit.TextUnitType.INSTANCE.m6019getSpUIouoOA())) {
            throw new java.lang.IllegalStateException("Only Sp can convert to Px".toString());
        }
        return mo377toPx0680j_4(mo372toDpGaN1DYA(j));
    }

    /* JADX INFO: renamed from: roundToPx--R2X_6o */
    default int mo370roundToPxR2X_6o(long j) {
        return kotlin.math.MathKt.roundToInt(mo376toPxR2X_6o(j));
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo374toDpu2uoSUM(int i) {
        return androidx.compose.ui.unit.Dp.m5795constructorimpl(i / getDensity());
    }

    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo381toSpkPz2Gy4(int i) {
        return mo379toSp0xMU5do(mo374toDpu2uoSUM(i));
    }

    /* JADX INFO: renamed from: toDp-u2uoSUM */
    default float mo373toDpu2uoSUM(float f) {
        return androidx.compose.ui.unit.Dp.m5795constructorimpl(f / getDensity());
    }

    /* JADX INFO: renamed from: toSp-kPz2Gy4 */
    default long mo380toSpkPz2Gy4(float f) {
        return mo379toSp0xMU5do(mo373toDpu2uoSUM(f));
    }

    default androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.DpRect dpRect) {
        return new androidx.compose.ui.geometry.Rect(mo377toPx0680j_4(dpRect.m5878getLeftD9Ej5fM()), mo377toPx0680j_4(dpRect.m5880getTopD9Ej5fM()), mo377toPx0680j_4(dpRect.m5879getRightD9Ej5fM()), mo377toPx0680j_4(dpRect.m5877getBottomD9Ej5fM()));
    }

    /* JADX INFO: renamed from: toSize-XkaWNTQ */
    default long mo378toSizeXkaWNTQ(long j) {
        if (j != androidx.compose.ui.unit.DpSize.INSTANCE.m5902getUnspecifiedMYxV2XQ()) {
            return androidx.compose.ui.geometry.SizeKt.Size(mo377toPx0680j_4(androidx.compose.ui.unit.DpSize.m5893getWidthD9Ej5fM(j)), mo377toPx0680j_4(androidx.compose.ui.unit.DpSize.m5891getHeightD9Ej5fM(j)));
        }
        return androidx.compose.ui.geometry.Size.INSTANCE.m3310getUnspecifiedNHjbRc();
    }

    /* JADX INFO: renamed from: toDpSize-k-rfVVM */
    default long mo375toDpSizekrfVVM(long j) {
        if (j != androidx.compose.ui.geometry.Size.INSTANCE.m3310getUnspecifiedNHjbRc()) {
            return androidx.compose.ui.unit.DpKt.m5817DpSizeYgX7TsA(mo373toDpu2uoSUM(androidx.compose.ui.geometry.Size.m3302getWidthimpl(j)), mo373toDpu2uoSUM(androidx.compose.ui.geometry.Size.m3299getHeightimpl(j)));
        }
        return androidx.compose.ui.unit.DpSize.INSTANCE.m5902getUnspecifiedMYxV2XQ();
    }
}
