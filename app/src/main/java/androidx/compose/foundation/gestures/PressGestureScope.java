package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: TapGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/unit/Density;", "awaitRelease", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryAwaitRelease", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface PressGestureScope extends androidx.compose.ui.unit.Density {
    java.lang.Object awaitRelease(kotlin.coroutines.Continuation<? super kotlin.Unit> continuation);

    java.lang.Object tryAwaitRelease(kotlin.coroutines.Continuation<? super java.lang.Boolean> continuation);

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m449roundToPxR2X_6o(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, long j) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo370roundToPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m450roundToPx0680j_4(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, float f) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo371roundToPx0680j_4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m451toDpGaN1DYA(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, long j) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo372toDpGaN1DYA(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m452toDpu2uoSUM(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, float f) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo373toDpu2uoSUM(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m453toDpu2uoSUM(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, int i) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo374toDpu2uoSUM(i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m454toDpSizekrfVVM(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, long j) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo375toDpSizekrfVVM(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m455toPxR2X_6o(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, long j) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo376toPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m456toPx0680j_4(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, float f) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo377toPx0680j_4(f);
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, androidx.compose.ui.unit.DpRect dpRect) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.toRect(dpRect);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m457toSizeXkaWNTQ(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, long j) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo378toSizeXkaWNTQ(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m458toSp0xMU5do(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, float f) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo379toSp0xMU5do(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m459toSpkPz2Gy4(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, float f) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo380toSpkPz2Gy4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m460toSpkPz2Gy4(androidx.compose.foundation.gestures.PressGestureScope pressGestureScope, int i) {
            return androidx.compose.foundation.gestures.PressGestureScope.super.mo381toSpkPz2Gy4(i);
        }
    }
}
