package androidx.compose.ui.input.nestedscroll;

/* JADX INFO: compiled from: NestedScrollModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface NestedScrollConnection {
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    default java.lang.Object mo463onPostFlingRZ2iAVY(long j, long j2, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        return m4494onPostFlingRZ2iAVY$suspendImpl(this, j, j2, continuation);
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    default java.lang.Object mo705onPreFlingQWom1Mo(long j, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        return m4495onPreFlingQWom1Mo$suspendImpl(this, j, continuation);
    }

    /* JADX INFO: compiled from: NestedScrollModifier.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
        public static long m4499onPreScrollOzD1aCk(androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection, long j, int i) {
            return androidx.compose.ui.input.nestedscroll.NestedScrollConnection.super.mo465onPreScrollOzD1aCk(j, i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
        public static long m4497onPostScrollDzOQY0M(androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection, long j, long j2, int i) {
            return androidx.compose.ui.input.nestedscroll.NestedScrollConnection.super.mo464onPostScrollDzOQY0M(j, j2, i);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public static java.lang.Object m4498onPreFlingQWom1Mo(androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection, long j, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
            return androidx.compose.ui.input.nestedscroll.NestedScrollConnection.super.mo705onPreFlingQWom1Mo(j, continuation);
        }

        @java.lang.Deprecated
        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
        public static java.lang.Object m4496onPostFlingRZ2iAVY(androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection, long j, long j2, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
            return androidx.compose.ui.input.nestedscroll.NestedScrollConnection.super.mo463onPostFlingRZ2iAVY(j, j2, continuation);
        }
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    default long mo465onPreScrollOzD1aCk(long available, int source) {
        return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
    }

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    default long mo464onPostScrollDzOQY0M(long consumed, long available, int source) {
        return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo$suspendImpl, reason: not valid java name */
    static /* synthetic */ java.lang.Object m4495onPreFlingQWom1Mo$suspendImpl(androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection, long j, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M());
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY$suspendImpl, reason: not valid java name */
    static /* synthetic */ java.lang.Object m4494onPostFlingRZ2iAVY$suspendImpl(androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection, long j, long j2, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M());
    }
}
