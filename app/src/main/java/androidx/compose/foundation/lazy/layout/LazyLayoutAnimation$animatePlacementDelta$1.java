package androidx.compose.foundation.lazy.layout;

/* JADX INFO: compiled from: LazyLayoutAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1", f = "LazyLayoutAnimation.kt", i = {0}, l = {127, 133}, m = "invokeSuspend", n = {"finalSpec"}, s = {"L$0"})
final class LazyLayoutAnimation$animatePlacementDelta$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> $spec;
    final /* synthetic */ long $totalDelta;
    java.lang.Object L$0;
    int label;
    final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyLayoutAnimation$animatePlacementDelta$1(androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> finiteAnimationSpec, long j, kotlin.coroutines.Continuation<? super androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1> continuation) {
        super(2, continuation);
        this.this$0 = lazyLayoutAnimation;
        this.$spec = finiteAnimationSpec;
        this.$totalDelta = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
        return new androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1(this.this$0, this.$spec, this.$totalDelta, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        return ((androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object obj) {
        androidx.compose.animation.core.SpringSpec springSpec;
        androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> finiteAnimationSpec;
        androidx.compose.animation.core.SpringSpec springSpec2;
        java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    finiteAnimationSpec = (androidx.compose.animation.core.FiniteAnimationSpec) this.L$0;
                    kotlin.ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.ResultKt.throwOnFailure(obj);
                }
                this.this$0.setPlacementAnimationInProgress(false);
                return kotlin.Unit.INSTANCE;
            }
            kotlin.ResultKt.throwOnFailure(obj);
            if (this.this$0.placementDeltaAnimation.isRunning()) {
                androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> finiteAnimationSpec2 = this.$spec;
                if (finiteAnimationSpec2 instanceof androidx.compose.animation.core.SpringSpec) {
                    springSpec2 = (androidx.compose.animation.core.SpringSpec) finiteAnimationSpec2;
                } else {
                    springSpec2 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimationKt.InterruptionSpec;
                }
                springSpec = springSpec2;
            } else {
                springSpec = this.$spec;
            }
            finiteAnimationSpec = springSpec;
            if (!this.this$0.placementDeltaAnimation.isRunning()) {
                this.L$0 = finiteAnimationSpec;
                this.label = 1;
                if (this.this$0.placementDeltaAnimation.snapTo(androidx.compose.ui.unit.IntOffset.m5914boximpl(this.$totalDelta), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            long packedValue = ((androidx.compose.ui.unit.IntOffset) this.this$0.placementDeltaAnimation.getValue()).getPackedValue();
            long j = this.$totalDelta;
            final long jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(packedValue) - androidx.compose.ui.unit.IntOffset.m5923getXimpl(j), androidx.compose.ui.unit.IntOffset.m5924getYimpl(packedValue) - androidx.compose.ui.unit.IntOffset.m5924getYimpl(j));
            androidx.compose.animation.core.Animatable animatable = this.this$0.placementDeltaAnimation;
            androidx.compose.ui.unit.IntOffset intOffsetM5914boximpl = androidx.compose.ui.unit.IntOffset.m5914boximpl(jIntOffset);
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> finiteAnimationSpec3 = finiteAnimationSpec;
            final androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation = this.this$0;
            this.L$0 = null;
            this.label = 2;
            if (androidx.compose.animation.core.Animatable.animateTo$default(animatable, intOffsetM5914boximpl, finiteAnimationSpec3, null, new kotlin.jvm.functions.Function1<androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D>, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animatePlacementDelta$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> animatable2) {
                    invoke2(animatable2);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> animatable2) {
                    androidx.compose.foundation.lazy.layout.LazyLayoutAnimation lazyLayoutAnimation2 = lazyLayoutAnimation;
                    long packedValue2 = animatable2.getValue().getPackedValue();
                    long j2 = jIntOffset;
                    lazyLayoutAnimation2.m773setPlacementDeltagyyYBs(androidx.compose.ui.unit.IntOffsetKt.IntOffset(androidx.compose.ui.unit.IntOffset.m5923getXimpl(packedValue2) - androidx.compose.ui.unit.IntOffset.m5923getXimpl(j2), androidx.compose.ui.unit.IntOffset.m5924getYimpl(packedValue2) - androidx.compose.ui.unit.IntOffset.m5924getYimpl(j2)));
                }
            }, this, 4, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.this$0.setPlacementAnimationInProgress(false);
        } catch (java.util.concurrent.CancellationException unused) {
        }
        return kotlin.Unit.INSTANCE;
    }
}
