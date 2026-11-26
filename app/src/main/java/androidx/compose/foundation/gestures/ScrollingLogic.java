package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u001b\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b \u0010\u001cJ\u0018\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u000e\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020\tJ\u0006\u0010(\u001a\u00020\tJ8\u0010)\u001a\u00020\u001e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ$\u0010*\u001a\u00020\"*\u00020+2\u0006\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020.ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u0014\u00101\u001a\u00020\"*\u00020\"ø\u0001\u0000¢\u0006\u0004\b2\u0010%J\n\u00101\u001a\u000203*\u000203J\u0014\u00104\u001a\u00020\"*\u00020\"ø\u0001\u0000¢\u0006\u0004\b5\u0010%J\u0014\u00106\u001a\u00020\u0019*\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b7\u0010%J\u0014\u00108\u001a\u000203*\u00020\"ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u0014\u00108\u001a\u000203*\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b;\u0010:J\u0017\u0010<\u001a\u00020\"*\u000203ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u001c\u0010)\u001a\u00020\u0019*\u00020\u00192\u0006\u0010?\u001a\u000203ø\u0001\u0000¢\u0006\u0004\b@\u0010AR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006B"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollingLogic;", "", "scrollableState", "Landroidx/compose/foundation/gestures/ScrollableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "reverseDirection", "", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "nestedScrollDispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/OverscrollEffect;ZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "isNestedFlinging", "Landroidx/compose/runtime/MutableState;", "getScrollableState", "()Landroidx/compose/foundation/gestures/ScrollableState;", "setScrollableState", "(Landroidx/compose/foundation/gestures/ScrollableState;)V", "shouldDispatchOverscroll", "getShouldDispatchOverscroll", "()Z", "doFlingAnimation", "Landroidx/compose/ui/unit/Velocity;", "available", "doFlingAnimation-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDragStopped", "", "initialVelocity", "onDragStopped-sF-c-tU", "performRawScroll", "Landroidx/compose/ui/geometry/Offset;", "scroll", "performRawScroll-MK-Hz9U", "(J)J", "registerNestedFling", "isFlinging", "shouldScrollImmediately", "update", "dispatchScroll", "Landroidx/compose/foundation/gestures/ScrollScope;", "initialAvailableDelta", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "dispatchScroll-3eAAhYA", "(Landroidx/compose/foundation/gestures/ScrollScope;JI)J", "reverseIfNeeded", "reverseIfNeeded-MK-Hz9U", "", "singleAxisOffset", "singleAxisOffset-MK-Hz9U", "singleAxisVelocity", "singleAxisVelocity-AH228Gc", "toFloat", "toFloat-k-4lQ0M", "(J)F", "toFloat-TH1AsA0", "toOffset", "toOffset-tuRUvjQ", "(F)J", "newValue", "update-QWom1Mo", "(JF)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollingLogic {
    private androidx.compose.foundation.gestures.FlingBehavior flingBehavior;
    private final androidx.compose.runtime.MutableState<java.lang.Boolean> isNestedFlinging = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    private androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher nestedScrollDispatcher;
    private androidx.compose.foundation.gestures.Orientation orientation;
    private androidx.compose.foundation.OverscrollEffect overscrollEffect;
    private boolean reverseDirection;
    private androidx.compose.foundation.gestures.ScrollableState scrollableState;

    public final androidx.compose.foundation.gestures.ScrollableState getScrollableState() {
        return this.scrollableState;
    }

    public final float reverseIfNeeded(float f) {
        return this.reverseDirection ? f * (-1) : f;
    }

    public final void setScrollableState(androidx.compose.foundation.gestures.ScrollableState scrollableState) {
        this.scrollableState = scrollableState;
    }

    public final void update(androidx.compose.foundation.gestures.ScrollableState scrollableState, androidx.compose.foundation.gestures.Orientation orientation, androidx.compose.foundation.OverscrollEffect overscrollEffect, boolean reverseDirection, androidx.compose.foundation.gestures.FlingBehavior flingBehavior, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher nestedScrollDispatcher) {
        this.scrollableState = scrollableState;
        this.orientation = orientation;
        this.overscrollEffect = overscrollEffect;
        this.reverseDirection = reverseDirection;
        this.flingBehavior = flingBehavior;
        this.nestedScrollDispatcher = nestedScrollDispatcher;
    }

    public ScrollingLogic(androidx.compose.foundation.gestures.ScrollableState scrollableState, androidx.compose.foundation.gestures.Orientation orientation, androidx.compose.foundation.OverscrollEffect overscrollEffect, boolean z, androidx.compose.foundation.gestures.FlingBehavior flingBehavior, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher nestedScrollDispatcher) {
        this.scrollableState = scrollableState;
        this.orientation = orientation;
        this.overscrollEffect = overscrollEffect;
        this.reverseDirection = z;
        this.flingBehavior = flingBehavior;
        this.nestedScrollDispatcher = nestedScrollDispatcher;
    }

    /* JADX INFO: renamed from: toOffset-tuRUvjQ, reason: not valid java name */
    public final long m475toOffsettuRUvjQ(float f) {
        if (f == 0.0f) {
            return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        }
        return this.orientation == androidx.compose.foundation.gestures.Orientation.Horizontal ? androidx.compose.ui.geometry.OffsetKt.Offset(f, 0.0f) : androidx.compose.ui.geometry.OffsetKt.Offset(0.0f, f);
    }

    /* JADX INFO: renamed from: singleAxisOffset-MK-Hz9U, reason: not valid java name */
    public final long m471singleAxisOffsetMKHz9U(long j) {
        return this.orientation == androidx.compose.foundation.gestures.Orientation.Horizontal ? androidx.compose.ui.geometry.Offset.m3227copydBAh8RU$default(j, 0.0f, 0.0f, 1, null) : androidx.compose.ui.geometry.Offset.m3227copydBAh8RU$default(j, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: toFloat-k-4lQ0M, reason: not valid java name */
    public final float m474toFloatk4lQ0M(long j) {
        return this.orientation == androidx.compose.foundation.gestures.Orientation.Horizontal ? androidx.compose.ui.geometry.Offset.m3233getXimpl(j) : androidx.compose.ui.geometry.Offset.m3234getYimpl(j);
    }

    /* JADX INFO: renamed from: toFloat-TH1AsA0, reason: not valid java name */
    public final float m473toFloatTH1AsA0(long j) {
        return this.orientation == androidx.compose.foundation.gestures.Orientation.Horizontal ? androidx.compose.ui.unit.Velocity.m6030getXimpl(j) : androidx.compose.ui.unit.Velocity.m6031getYimpl(j);
    }

    /* JADX INFO: renamed from: singleAxisVelocity-AH228Gc, reason: not valid java name */
    public final long m472singleAxisVelocityAH228Gc(long j) {
        return this.orientation == androidx.compose.foundation.gestures.Orientation.Horizontal ? androidx.compose.ui.unit.Velocity.m6026copyOhffZ5M$default(j, 0.0f, 0.0f, 1, null) : androidx.compose.ui.unit.Velocity.m6026copyOhffZ5M$default(j, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: update-QWom1Mo, reason: not valid java name */
    public final long m476updateQWom1Mo(long j, float f) {
        return this.orientation == androidx.compose.foundation.gestures.Orientation.Horizontal ? androidx.compose.ui.unit.Velocity.m6026copyOhffZ5M$default(j, f, 0.0f, 2, null) : androidx.compose.ui.unit.Velocity.m6026copyOhffZ5M$default(j, 0.0f, f, 1, null);
    }

    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m470reverseIfNeededMKHz9U(long j) {
        return this.reverseDirection ? androidx.compose.ui.geometry.Offset.m3240timestuRUvjQ(j, -1.0f) : j;
    }

    /* JADX INFO: renamed from: dispatchScroll-3eAAhYA, reason: not valid java name */
    public final long m466dispatchScroll3eAAhYA(final androidx.compose.foundation.gestures.ScrollScope scrollScope, long j, final int i) {
        kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset> function1 = new kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset>() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$dispatchScroll$performScroll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ androidx.compose.ui.geometry.Offset invoke(androidx.compose.ui.geometry.Offset offset) {
                return androidx.compose.ui.geometry.Offset.m3222boximpl(m477invokeMKHz9U(offset.getPackedValue()));
            }

            /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
            public final long m477invokeMKHz9U(long j2) {
                long jM4503dispatchPreScrollOzD1aCk = this.this$0.nestedScrollDispatcher.m4503dispatchPreScrollOzD1aCk(j2, i);
                long jM3237minusMKHz9U = androidx.compose.ui.geometry.Offset.m3237minusMKHz9U(j2, jM4503dispatchPreScrollOzD1aCk);
                androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic = this.this$0;
                float fM474toFloatk4lQ0M = scrollingLogic.m474toFloatk4lQ0M(scrollingLogic.m470reverseIfNeededMKHz9U(scrollingLogic.m471singleAxisOffsetMKHz9U(jM3237minusMKHz9U)));
                androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic2 = this.this$0;
                long jM470reverseIfNeededMKHz9U = scrollingLogic2.m470reverseIfNeededMKHz9U(scrollingLogic2.m475toOffsettuRUvjQ(scrollScope.scrollBy(fM474toFloatk4lQ0M)));
                return androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(androidx.compose.ui.geometry.Offset.m3238plusMKHz9U(jM4503dispatchPreScrollOzD1aCk, jM470reverseIfNeededMKHz9U), this.this$0.nestedScrollDispatcher.m4501dispatchPostScrollDzOQY0M(jM470reverseIfNeededMKHz9U, androidx.compose.ui.geometry.Offset.m3237minusMKHz9U(jM3237minusMKHz9U, jM470reverseIfNeededMKHz9U), i));
            }
        };
        androidx.compose.foundation.OverscrollEffect overscrollEffect = this.overscrollEffect;
        if (androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4507equalsimpl0(i, androidx.compose.ui.input.nestedscroll.NestedScrollSource.INSTANCE.m4515getWheelWNlRxjI())) {
            return function1.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(j)).getPackedValue();
        }
        if (overscrollEffect != null && getShouldDispatchOverscroll()) {
            return overscrollEffect.mo254applyToScrollRhakbz0(j, i, function1);
        }
        return function1.invoke(androidx.compose.ui.geometry.Offset.m3222boximpl(j)).getPackedValue();
    }

    private final boolean getShouldDispatchOverscroll() {
        return this.scrollableState.getCanScrollForward() || this.scrollableState.getCanScrollBackward();
    }

    /* JADX INFO: renamed from: performRawScroll-MK-Hz9U, reason: not valid java name */
    public final long m469performRawScrollMKHz9U(long scroll) {
        if (this.scrollableState.isScrollInProgress()) {
            return androidx.compose.ui.geometry.Offset.INSTANCE.m3249getZeroF1C5BW0();
        }
        return m475toOffsettuRUvjQ(reverseIfNeeded(this.scrollableState.dispatchRawDelta(reverseIfNeeded(m474toFloatk4lQ0M(scroll)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: onDragStopped-sF-c-tU, reason: not valid java name */
    public final java.lang.Object m468onDragStoppedsFctU(long j, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 scrollingLogic$onDragStopped$1;
        androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic;
        if (continuation instanceof androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1) {
            scrollingLogic$onDragStopped$1 = (androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1) continuation;
            if ((scrollingLogic$onDragStopped$1.label & Integer.MIN_VALUE) != 0) {
                scrollingLogic$onDragStopped$1.label -= Integer.MIN_VALUE;
            } else {
                scrollingLogic$onDragStopped$1 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1(this, continuation);
            }
        } else {
            scrollingLogic$onDragStopped$1 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1(this, continuation);
        }
        java.lang.Object obj = scrollingLogic$onDragStopped$1.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = scrollingLogic$onDragStopped$1.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            registerNestedFling(true);
            long jM472singleAxisVelocityAH228Gc = m472singleAxisVelocityAH228Gc(j);
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1(this, null);
            androidx.compose.foundation.OverscrollEffect overscrollEffect = this.overscrollEffect;
            if (overscrollEffect != null && getShouldDispatchOverscroll()) {
                scrollingLogic$onDragStopped$1.L$0 = this;
                scrollingLogic$onDragStopped$1.label = 1;
                if (overscrollEffect.mo253applyToFlingBMRW4eQ(jM472singleAxisVelocityAH228Gc, scrollingLogic$onDragStopped$performFling$1, scrollingLogic$onDragStopped$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                androidx.compose.ui.unit.Velocity velocityM6021boximpl = androidx.compose.ui.unit.Velocity.m6021boximpl(jM472singleAxisVelocityAH228Gc);
                scrollingLogic$onDragStopped$1.L$0 = this;
                scrollingLogic$onDragStopped$1.label = 2;
                if (scrollingLogic$onDragStopped$performFling$1.invoke(velocityM6021boximpl, scrollingLogic$onDragStopped$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            scrollingLogic = this;
        } else {
            if (i != 1 && i != 2) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            scrollingLogic = (androidx.compose.foundation.gestures.ScrollingLogic) scrollingLogic$onDragStopped$1.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
        }
        scrollingLogic.registerNestedFling(false);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: doFlingAnimation-QWom1Mo, reason: not valid java name */
    public final java.lang.Object m467doFlingAnimationQWom1Mo(long j, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$1;
        kotlin.jvm.internal.Ref.LongRef longRef;
        if (continuation instanceof androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1) {
            scrollingLogic$doFlingAnimation$1 = (androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1) continuation;
            if ((scrollingLogic$doFlingAnimation$1.label & Integer.MIN_VALUE) != 0) {
                scrollingLogic$doFlingAnimation$1.label -= Integer.MIN_VALUE;
            } else {
                scrollingLogic$doFlingAnimation$1 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1(this, continuation);
            }
        } else {
            scrollingLogic$doFlingAnimation$1 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1(this, continuation);
        }
        androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 scrollingLogic$doFlingAnimation$2 = scrollingLogic$doFlingAnimation$1;
        java.lang.Object obj = scrollingLogic$doFlingAnimation$2.result;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = scrollingLogic$doFlingAnimation$2.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.Ref.LongRef longRef2 = new kotlin.jvm.internal.Ref.LongRef();
            longRef2.element = j;
            androidx.compose.foundation.gestures.ScrollableState scrollableState = this.scrollableState;
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$3 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2(this, longRef2, j, null);
            scrollingLogic$doFlingAnimation$2.L$0 = longRef2;
            scrollingLogic$doFlingAnimation$2.label = 1;
            if (androidx.compose.foundation.gestures.ScrollableState.scroll$default(scrollableState, null, scrollingLogic$doFlingAnimation$3, scrollingLogic$doFlingAnimation$2, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            longRef = longRef2;
        } else {
            if (i != 1) {
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            longRef = (kotlin.jvm.internal.Ref.LongRef) scrollingLogic$doFlingAnimation$2.L$0;
            kotlin.ResultKt.throwOnFailure(obj);
        }
        return androidx.compose.ui.unit.Velocity.m6021boximpl(longRef.element);
    }

    public final boolean shouldScrollImmediately() {
        androidx.compose.foundation.OverscrollEffect overscrollEffect;
        return this.scrollableState.isScrollInProgress() || this.isNestedFlinging.getValue().booleanValue() || ((overscrollEffect = this.overscrollEffect) != null && overscrollEffect.isInProgress());
    }

    public final void registerNestedFling(boolean isFlinging) {
        this.isNestedFlinging.setValue(java.lang.Boolean.valueOf(isFlinging));
    }
}
