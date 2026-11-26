package androidx.compose.material3.pulltorefresh;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u0000 82\u00020\u0001:\u00018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010-J\u0006\u0010.\u001a\u00020\u0005J\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200ø\u0001\u0000¢\u0006\u0004\b2\u00103J\b\u00104\u001a\u00020+H\u0016J\u0016\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010-J\b\u00107\u001a\u00020+H\u0016R+\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R+\u0010\u001a\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u001f\u001a\u00020 X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0013R\u0014\u0010&\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0013R\u0014\u0010(\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00069"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshStateImpl;", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "initialRefreshing", "", "positionalThreshold", "", "enabled", "Lkotlin/Function0;", "(ZFLkotlin/jvm/functions/Function0;)V", "<set-?>", "_refreshing", "get_refreshing", "()Z", "set_refreshing", "(Z)V", "_refreshing$delegate", "Landroidx/compose/runtime/MutableState;", "_verticalOffset", "get_verticalOffset", "()F", "set_verticalOffset", "(F)V", "_verticalOffset$delegate", "Landroidx/compose/runtime/MutableFloatState;", "adjustedDistancePulled", "getAdjustedDistancePulled", "distancePulled", "getDistancePulled$material3_release", "setDistancePulled$material3_release", "distancePulled$delegate", "isRefreshing", "nestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "getNestedScrollConnection", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "setNestedScrollConnection", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;)V", "getPositionalThreshold", "progress", "getProgress", "verticalOffset", "getVerticalOffset", "animateTo", "", androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.S_WAVE_OFFSET, "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "calculateVerticalOffset", "consumeAvailableOffset", "Landroidx/compose/ui/geometry/Offset;", "available", "consumeAvailableOffset-MK-Hz9U", "(J)J", "endRefresh", "onRelease", "velocity", "startRefresh", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PullToRefreshStateImpl implements androidx.compose.material3.pulltorefresh.PullToRefreshState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.Companion INSTANCE = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.Companion(null);

    /* JADX INFO: renamed from: _refreshing$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableState _refreshing;
    private androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection;
    private final float positionalThreshold;

    /* JADX INFO: renamed from: distancePulled$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableFloatState distancePulled = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);

    /* JADX INFO: renamed from: _verticalOffset$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.MutableFloatState _verticalOffset = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);

    /* JADX INFO: renamed from: androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$onRelease$1, reason: invalid class name */
    /* JADX INFO: compiled from: PullToRefresh.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl", f = "PullToRefresh.kt", i = {0, 0}, l = {364}, m = "onRelease", n = {"this", "velocity"}, s = {"L$0", "F$0"})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
        float F$0;
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;

        AnonymousClass1(kotlin.coroutines.Continuation<? super androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.this.onRelease(0.0f, this);
        }
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public androidx.compose.ui.input.nestedscroll.NestedScrollConnection getNestedScrollConnection() {
        return this.nestedScrollConnection;
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public float getPositionalThreshold() {
        return this.positionalThreshold;
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public void setNestedScrollConnection(androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection) {
        this.nestedScrollConnection = nestedScrollConnection;
    }

    public PullToRefreshStateImpl(boolean z, float f, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
        this.positionalThreshold = f;
        this.nestedScrollConnection = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1(function0, this);
        this._refreshing = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(java.lang.Boolean.valueOf(z), null, 2, null);
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public float getProgress() {
        return getAdjustedDistancePulled() / getPositionalThreshold();
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public float getVerticalOffset() {
        return get_verticalOffset();
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public boolean isRefreshing() {
        return get_refreshing();
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public void startRefresh() {
        set_refreshing(true);
        set_verticalOffset(getPositionalThreshold());
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public void endRefresh() {
        set_verticalOffset(0.0f);
        set_refreshing(false);
    }

    /* JADX INFO: renamed from: consumeAvailableOffset-MK-Hz9U, reason: not valid java name */
    public final long m2366consumeAvailableOffsetMKHz9U(long available) {
        float distancePulled$material3_release;
        if (isRefreshing()) {
            distancePulled$material3_release = 0.0f;
        } else {
            float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(getDistancePulled$material3_release() + androidx.compose.ui.geometry.Offset.m3234getYimpl(available), 0.0f);
            distancePulled$material3_release = fCoerceAtLeast - getDistancePulled$material3_release();
            setDistancePulled$material3_release(fCoerceAtLeast);
            set_verticalOffset(calculateVerticalOffset());
        }
        return androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, distancePulled$material3_release);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final java.lang.Object onRelease(float f, kotlin.coroutines.Continuation<? super java.lang.Float> continuation) {
        androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.AnonymousClass1 anonymousClass1;
        androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl pullToRefreshStateImpl;
        if (continuation instanceof androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.AnonymousClass1) {
            anonymousClass1 = (androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.AnonymousClass1(continuation);
        }
        java.lang.Object obj = anonymousClass1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            if (isRefreshing()) {
                return kotlin.coroutines.jvm.internal.Boxing.boxFloat(0.0f);
            }
            if (getAdjustedDistancePulled() > getPositionalThreshold()) {
                startRefresh();
            } else {
                anonymousClass1.L$0 = this;
                anonymousClass1.F$0 = f;
                anonymousClass1.label = 1;
                if (animateTo(0.0f, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            pullToRefreshStateImpl = this;
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f = anonymousClass1.F$0;
            pullToRefreshStateImpl = (androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl) anonymousClass1.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
        }
        if (pullToRefreshStateImpl.getDistancePulled$material3_release() == 0.0f || f < 0.0f) {
            f = 0.0f;
        }
        pullToRefreshStateImpl.setDistancePulled$material3_release(0.0f);
        return kotlin.coroutines.jvm.internal.Boxing.boxFloat(f);
    }

    public final java.lang.Object animateTo(float f, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        java.lang.Object objAnimate$default = androidx.compose.animation.core.SuspendAnimationKt.animate$default(get_verticalOffset(), f, 0.0f, null, new kotlin.jvm.functions.Function2<java.lang.Float, java.lang.Float, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.animateTo.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Float f2, java.lang.Float f3) {
                invoke(f2.floatValue(), f3.floatValue());
                return kotlin.Unit.INSTANCE;
            }

            public final void invoke(float f2, float f3) {
                androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.this.set_verticalOffset(f2);
            }
        }, continuation, 12, null);
        return objAnimate$default == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimate$default : kotlin.Unit.INSTANCE;
    }

    public final float calculateVerticalOffset() {
        if (getAdjustedDistancePulled() <= getPositionalThreshold()) {
            return getAdjustedDistancePulled();
        }
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(java.lang.Math.abs(getProgress()) - 1.0f, 0.0f, 2.0f);
        return getPositionalThreshold() + (getPositionalThreshold() * (fCoerceIn - (((float) java.lang.Math.pow(fCoerceIn, 2)) / 4)));
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshStateImpl$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "", "positionalThreshold", "", "enabled", "Lkotlin/Function0;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.pulltorefresh.PullToRefreshState, java.lang.Boolean> Saver(final float positionalThreshold, final kotlin.jvm.functions.Function0<java.lang.Boolean> enabled) {
            return androidx.compose.runtime.saveable.SaverKt.Saver(new kotlin.jvm.functions.Function2<androidx.compose.runtime.saveable.SaverScope, androidx.compose.material3.pulltorefresh.PullToRefreshState, java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$Companion$Saver$1
                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Boolean invoke(androidx.compose.runtime.saveable.SaverScope saverScope, androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState) {
                    return java.lang.Boolean.valueOf(pullToRefreshState.isRefreshing());
                }
            }, new kotlin.jvm.functions.Function1<java.lang.Boolean, androidx.compose.material3.pulltorefresh.PullToRefreshState>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$Companion$Saver$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ androidx.compose.material3.pulltorefresh.PullToRefreshState invoke(java.lang.Boolean bool) {
                    return invoke(bool.booleanValue());
                }

                public final androidx.compose.material3.pulltorefresh.PullToRefreshState invoke(boolean z) {
                    return new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl(z, positionalThreshold, enabled);
                }
            });
        }
    }

    public final float getDistancePulled$material3_release() {
        return this.distancePulled.getFloatValue();
    }

    private final float getAdjustedDistancePulled() {
        return getDistancePulled$material3_release() * 0.5f;
    }

    private final float get_verticalOffset() {
        return this._verticalOffset.getFloatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean get_refreshing() {
        return ((java.lang.Boolean) this._refreshing.getValue()).booleanValue();
    }

    private final void set_refreshing(boolean z) {
        this._refreshing.setValue(java.lang.Boolean.valueOf(z));
    }

    public final void setDistancePulled$material3_release(float f) {
        this.distancePulled.setFloatValue(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void set_verticalOffset(float f) {
        this._verticalOffset.setFloatValue(f);
    }
}
