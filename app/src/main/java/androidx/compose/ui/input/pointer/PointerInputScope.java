package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J=\u0010\u0016\u001a\u0002H\u0017\"\u0004\b\u0000\u0010\u00172'\u0010\u0018\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00170\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019¢\u0006\u0002\b\u001dH¦@¢\u0006\u0002\u0010\u001eR\u001a\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u0010X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "Landroidx/compose/ui/unit/Density;", "extendedTouchPadding", "Landroidx/compose/ui/geometry/Size;", "getExtendedTouchPadding-NH-jbRc", "()J", "<anonymous parameter 0>", "", "interceptOutOfBoundsChildEvents", "getInterceptOutOfBoundsChildEvents$annotations", "()V", "getInterceptOutOfBoundsChildEvents", "()Z", "setInterceptOutOfBoundsChildEvents", "(Z)V", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "awaitPointerEventScope", "R", "block", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface PointerInputScope extends androidx.compose.ui.unit.Density {
    <R> java.lang.Object awaitPointerEventScope(kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> function2, kotlin.coroutines.Continuation<? super R> continuation);

    default boolean getInterceptOutOfBoundsChildEvents() {
        return false;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g */
    long mo369getSizeYbymL2g();

    androidx.compose.ui.platform.ViewConfiguration getViewConfiguration();

    default void setInterceptOutOfBoundsChildEvents(boolean z) {
    }

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void getInterceptOutOfBoundsChildEvents$annotations() {
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m4657roundToPxR2X_6o(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, long j) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo370roundToPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m4658roundToPx0680j_4(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, float f) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo371roundToPx0680j_4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m4659toDpGaN1DYA(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, long j) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo372toDpGaN1DYA(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m4660toDpu2uoSUM(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, float f) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo373toDpu2uoSUM(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m4661toDpu2uoSUM(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, int i) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo374toDpu2uoSUM(i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m4662toDpSizekrfVVM(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, long j) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo375toDpSizekrfVVM(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m4663toPxR2X_6o(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, long j) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo376toPxR2X_6o(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m4664toPx0680j_4(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, float f) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo377toPx0680j_4(f);
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, androidx.compose.ui.unit.DpRect dpRect) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.toRect(dpRect);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m4665toSizeXkaWNTQ(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, long j) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo378toSizeXkaWNTQ(j);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m4666toSp0xMU5do(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, float f) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo379toSp0xMU5do(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m4667toSpkPz2Gy4(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, float f) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo380toSpkPz2Gy4(f);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m4668toSpkPz2Gy4(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, int i) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo381toSpkPz2Gy4(i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc, reason: not valid java name */
        public static long m4656getExtendedTouchPaddingNHjbRc(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.mo368getExtendedTouchPaddingNHjbRc();
        }

        @java.lang.Deprecated
        public static boolean getInterceptOutOfBoundsChildEvents(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope) {
            return androidx.compose.ui.input.pointer.PointerInputScope.super.getInterceptOutOfBoundsChildEvents();
        }

        @java.lang.Deprecated
        public static void setInterceptOutOfBoundsChildEvents(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, boolean z) {
            androidx.compose.ui.input.pointer.PointerInputScope.super.setInterceptOutOfBoundsChildEvents(z);
        }
    }

    /* JADX INFO: renamed from: getExtendedTouchPadding-NH-jbRc */
    default long mo368getExtendedTouchPaddingNHjbRc() {
        return androidx.compose.ui.geometry.Size.INSTANCE.m3311getZeroNHjbRc();
    }
}
