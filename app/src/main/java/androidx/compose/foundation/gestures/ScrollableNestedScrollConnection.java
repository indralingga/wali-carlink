package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J#\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\"\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "scrollingLogic", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "enabled", "", "(Landroidx/compose/foundation/gestures/ScrollingLogic;Z)V", "getEnabled", "()Z", "setEnabled", "(Z)V", "getScrollingLogic", "()Landroidx/compose/foundation/gestures/ScrollingLogic;", "onPostFling", "Landroidx/compose/ui/unit/Velocity;", "consumed", "available", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollableNestedScrollConnection implements androidx.compose.ui.input.nestedscroll.NestedScrollConnection {
    private boolean enabled;
    private final androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic;

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final androidx.compose.foundation.gestures.ScrollingLogic getScrollingLogic() {
        return this.scrollingLogic;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public ScrollableNestedScrollConnection(androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic, boolean z) {
        this.scrollingLogic = scrollingLogic;
        this.enabled = z;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    public long mo465onPreScrollOzD1aCk(long available, int source) {
        if (androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4507equalsimpl0(source, androidx.compose.ui.input.nestedscroll.NestedScrollSource.INSTANCE.m4513getFlingWNlRxjI())) {
            this.scrollingLogic.registerNestedFling(true);
        }
        return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
    public long mo464onPostScrollDzOQY0M(long consumed, long available, int source) {
        if (this.enabled) {
            return this.scrollingLogic.m469performRawScrollMKHz9U(available);
        }
        return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
    public java.lang.Object mo463onPostFlingRZ2iAVY(long j, long j2, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1 scrollableNestedScrollConnection$onPostFling$1;
        long jM6041getZero9UxMQ8M;
        androidx.compose.foundation.gestures.ScrollableNestedScrollConnection scrollableNestedScrollConnection;
        if (continuation instanceof androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1) {
            scrollableNestedScrollConnection$onPostFling$1 = (androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1) continuation;
            if ((scrollableNestedScrollConnection$onPostFling$1.label & Integer.MIN_VALUE) != 0) {
                scrollableNestedScrollConnection$onPostFling$1.label -= Integer.MIN_VALUE;
            } else {
                scrollableNestedScrollConnection$onPostFling$1 = new androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1(this, continuation);
            }
        } else {
            scrollableNestedScrollConnection$onPostFling$1 = new androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1(this, continuation);
        }
        java.lang.Object objM467doFlingAnimationQWom1Mo = scrollableNestedScrollConnection$onPostFling$1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = scrollableNestedScrollConnection$onPostFling$1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(objM467doFlingAnimationQWom1Mo);
            if (this.enabled) {
                androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic = this.scrollingLogic;
                scrollableNestedScrollConnection$onPostFling$1.L$0 = this;
                scrollableNestedScrollConnection$onPostFling$1.J$0 = j2;
                scrollableNestedScrollConnection$onPostFling$1.label = 1;
                objM467doFlingAnimationQWom1Mo = scrollingLogic.m467doFlingAnimationQWom1Mo(j2, scrollableNestedScrollConnection$onPostFling$1);
                if (objM467doFlingAnimationQWom1Mo == coroutine_suspended) {
                    return coroutine_suspended;
                }
                scrollableNestedScrollConnection = this;
            } else {
                jM6041getZero9UxMQ8M = androidx.compose.ui.unit.Velocity.INSTANCE.m6041getZero9UxMQ8M();
                scrollableNestedScrollConnection = this;
            }
            androidx.compose.ui.unit.Velocity velocityM6021boximpl = androidx.compose.ui.unit.Velocity.m6021boximpl(jM6041getZero9UxMQ8M);
            velocityM6021boximpl.getPackedValue();
            scrollableNestedScrollConnection.scrollingLogic.registerNestedFling(false);
            return velocityM6021boximpl;
        }
        if (i != 1) {
            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j2 = scrollableNestedScrollConnection$onPostFling$1.J$0;
        scrollableNestedScrollConnection = (androidx.compose.foundation.gestures.ScrollableNestedScrollConnection) scrollableNestedScrollConnection$onPostFling$1.L$0;
        kotlin.ResultKt.throwOnFailure(objM467doFlingAnimationQWom1Mo);
        jM6041getZero9UxMQ8M = androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j2, ((androidx.compose.ui.unit.Velocity) objM467doFlingAnimationQWom1Mo).getPackedValue());
        androidx.compose.ui.unit.Velocity velocityM6021boximpl2 = androidx.compose.ui.unit.Velocity.m6021boximpl(jM6041getZero9UxMQ8M);
        velocityM6021boximpl2.getPackedValue();
        scrollableNestedScrollConnection.scrollingLogic.registerNestedFling(false);
        return velocityM6021boximpl2;
    }
}
