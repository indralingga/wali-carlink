package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Landroidx/compose/ui/unit/Velocity;", "velocity"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1", f = "Scrollable.kt", i = {0, 1, 1, 2, 2}, l = {804, 807, 810}, m = "invokeSuspend", n = {"velocity", "velocity", "available", "velocity", "velocityLeft"}, s = {"J$0", "J$0", "J$1", "J$0", "J$1"})
final class ScrollingLogic$onDragStopped$performFling$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity>, java.lang.Object> {
    /* synthetic */ long J$0;
    long J$1;
    int label;
    final /* synthetic */ androidx.compose.foundation.gestures.ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollingLogic$onDragStopped$performFling$1(androidx.compose.foundation.gestures.ScrollingLogic scrollingLogic, kotlin.coroutines.Continuation<? super androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1> continuation) {
        super(2, continuation);
        this.this$0 = scrollingLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
        androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 scrollingLogic$onDragStopped$performFling$1 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1(this.this$0, continuation);
        scrollingLogic$onDragStopped$performFling$1.J$0 = ((androidx.compose.ui.unit.Velocity) obj).getPackedValue();
        return scrollingLogic$onDragStopped$performFling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(androidx.compose.ui.unit.Velocity velocity, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        return m479invokesFctU(velocity.getPackedValue(), continuation);
    }

    /* JADX INFO: renamed from: invoke-sF-c-tU, reason: not valid java name */
    public final java.lang.Object m479invokesFctU(long j, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> continuation) {
        return ((androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1) create(androidx.compose.ui.unit.Velocity.m6021boximpl(j), continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0097 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object obj) {
        java.lang.Object objM4502dispatchPreFlingQWom1Mo;
        long j;
        long jM6033minusAH228Gc;
        java.lang.Object objM467doFlingAnimationQWom1Mo;
        long j2;
        java.lang.Object objM4500dispatchPostFlingRZ2iAVY;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            kotlin.ResultKt.throwOnFailure(obj);
            long j3 = this.J$0;
            this.J$0 = j3;
            this.label = 1;
            objM4502dispatchPreFlingQWom1Mo = this.this$0.nestedScrollDispatcher.m4502dispatchPreFlingQWom1Mo(j3, this);
            if (objM4502dispatchPreFlingQWom1Mo == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = j3;
        } else {
            if (i == 1) {
                j = this.J$0;
                kotlin.ResultKt.throwOnFailure(obj);
                objM4502dispatchPreFlingQWom1Mo = obj;
            } else if (i == 2) {
                long j4 = this.J$1;
                long j5 = this.J$0;
                kotlin.ResultKt.throwOnFailure(obj);
                objM467doFlingAnimationQWom1Mo = obj;
                j = j5;
                jM6033minusAH228Gc = j4;
                long packedValue = ((androidx.compose.ui.unit.Velocity) objM467doFlingAnimationQWom1Mo).getPackedValue();
                this.J$0 = j;
                this.J$1 = packedValue;
                this.label = 3;
                j2 = packedValue;
                objM4500dispatchPostFlingRZ2iAVY = this.this$0.nestedScrollDispatcher.m4500dispatchPostFlingRZ2iAVY(androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(jM6033minusAH228Gc, packedValue), packedValue, this);
                if (objM4500dispatchPostFlingRZ2iAVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 3) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j6 = this.J$1;
                long j7 = this.J$0;
                kotlin.ResultKt.throwOnFailure(obj);
                j = j7;
                j2 = j6;
                objM4500dispatchPostFlingRZ2iAVY = obj;
            }
            return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j, androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j2, ((androidx.compose.ui.unit.Velocity) objM4500dispatchPostFlingRZ2iAVY).getPackedValue())));
        }
        jM6033minusAH228Gc = androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j, ((androidx.compose.ui.unit.Velocity) objM4502dispatchPreFlingQWom1Mo).getPackedValue());
        this.J$0 = j;
        this.J$1 = jM6033minusAH228Gc;
        this.label = 2;
        objM467doFlingAnimationQWom1Mo = this.this$0.m467doFlingAnimationQWom1Mo(jM6033minusAH228Gc, this);
        if (objM467doFlingAnimationQWom1Mo == coroutine_suspended) {
            return coroutine_suspended;
        }
        long packedValue2 = ((androidx.compose.ui.unit.Velocity) objM467doFlingAnimationQWom1Mo).getPackedValue();
        this.J$0 = j;
        this.J$1 = packedValue2;
        this.label = 3;
        j2 = packedValue2;
        objM4500dispatchPostFlingRZ2iAVY = this.this$0.nestedScrollDispatcher.m4500dispatchPostFlingRZ2iAVY(androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(jM6033minusAH228Gc, packedValue2), packedValue2, this);
        if (objM4500dispatchPostFlingRZ2iAVY == coroutine_suspended) {
            return coroutine_suspended;
        }
        return androidx.compose.ui.unit.Velocity.m6021boximpl(androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j, androidx.compose.ui.unit.Velocity.m6033minusAH228Gc(j2, ((androidx.compose.ui.unit.Velocity) objM4500dispatchPostFlingRZ2iAVY).getPackedValue())));
    }
}
