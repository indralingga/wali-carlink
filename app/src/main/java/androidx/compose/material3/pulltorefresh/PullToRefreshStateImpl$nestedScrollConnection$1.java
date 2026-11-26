package androidx.compose.material3.pulltorefresh;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"androidx/compose/material3/pulltorefresh/PullToRefreshStateImpl$nestedScrollConnection$1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "consumed", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PullToRefreshStateImpl$nestedScrollConnection$1 implements androidx.compose.ui.input.nestedscroll.NestedScrollConnection {
    final /* synthetic */ kotlin.jvm.functions.Function0<java.lang.Boolean> $enabled;
    final /* synthetic */ androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl this$0;

    PullToRefreshStateImpl$nestedScrollConnection$1(kotlin.jvm.functions.Function0<java.lang.Boolean> function0, androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl pullToRefreshStateImpl) {
        this.$enabled = function0;
        this.this$0 = pullToRefreshStateImpl;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo465onPreScrollOzD1aCk(long available, int source) {
        if (!this.$enabled.invoke().booleanValue()) {
            return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        }
        if (androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4507equalsimpl0(source, androidx.compose.ui.input.nestedscroll.NestedScrollSource.INSTANCE.m4512getDragWNlRxjI()) && androidx.compose.ui.geometry.Offset.m3234getYimpl(available) < 0.0f) {
            return this.this$0.m2366consumeAvailableOffsetMKHz9U(available);
        }
        return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo464onPostScrollDzOQY0M(long consumed, long available, int source) {
        if (!this.$enabled.invoke().booleanValue()) {
            return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        }
        if (androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4507equalsimpl0(source, androidx.compose.ui.input.nestedscroll.NestedScrollSource.INSTANCE.m4512getDragWNlRxjI()) && androidx.compose.ui.geometry.Offset.m3234getYimpl(available) > 0.0f) {
            return this.this$0.m2366consumeAvailableOffsetMKHz9U(available);
        }
        return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public java.lang.Object mo705onPreFlingQWom1Mo(long j, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1;
        float f;
        if (continuation instanceof androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1) {
            pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 = (androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1) continuation;
            if ((pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.label & Integer.MIN_VALUE) != 0) {
                pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.label -= Integer.MIN_VALUE;
            } else {
                pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1(this, continuation);
            }
        } else {
            pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1(this, continuation);
        }
        java.lang.Object objOnRelease = pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(objOnRelease);
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl pullToRefreshStateImpl = this.this$0;
            float fM6031getYimpl = androidx.compose.ui.unit.Velocity.m6031getYimpl(j);
            pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.F$0 = 0.0f;
            pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.label = 1;
            objOnRelease = pullToRefreshStateImpl.onRelease(fM6031getYimpl, pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1);
            if (objOnRelease == coroutine_suspended) {
                return coroutine_suspended;
            }
            f = 0.0f;
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f = pullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1.F$0;
            kotlin.ResultKt.throwOnFailure(objOnRelease);
        }
        return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.VelocityKt.Velocity(f, ((java.lang.Number) objOnRelease).floatValue()));
    }
}
