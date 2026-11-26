package androidx.compose.material.ripple;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J$\u0010\u0015\u001a\u00020\u0011*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/material/ripple/StateLayer;", "", "bounded", "", "rippleAlpha", "Landroidx/compose/runtime/State;", "Landroidx/compose/material/ripple/RippleAlpha;", "(ZLandroidx/compose/runtime/State;)V", "animatedAlpha", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "currentInteraction", "Landroidx/compose/foundation/interaction/Interaction;", "interactions", "", "handleInteraction", "", "interaction", "scope", "Lkotlinx/coroutines/CoroutineScope;", "drawStateLayer", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "radius", "Landroidx/compose/ui/unit/Dp;", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "drawStateLayer-H2RKhps", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJ)V", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StateLayer {
    private final boolean bounded;
    private androidx.compose.foundation.interaction.Interaction currentInteraction;
    private final androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> rippleAlpha;
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> animatedAlpha = androidx.compose.animation.core.AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
    private final java.util.List<androidx.compose.foundation.interaction.Interaction> interactions = new java.util.ArrayList();

    public StateLayer(boolean z, androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> state) {
        this.bounded = z;
        this.rippleAlpha = state;
    }

    public final void handleInteraction(androidx.compose.foundation.interaction.Interaction interaction, kotlinx.coroutines.CoroutineScope scope) {
        float draggedAlpha;
        boolean z = interaction instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter;
        if (z) {
            this.interactions.add(interaction);
        } else if (interaction instanceof androidx.compose.foundation.interaction.HoverInteraction.Exit) {
            this.interactions.remove(((androidx.compose.foundation.interaction.HoverInteraction.Exit) interaction).getEnter());
        } else if (interaction instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus) {
            this.interactions.add(interaction);
        } else if (interaction instanceof androidx.compose.foundation.interaction.FocusInteraction.Unfocus) {
            this.interactions.remove(((androidx.compose.foundation.interaction.FocusInteraction.Unfocus) interaction).getFocus());
        } else if (interaction instanceof androidx.compose.foundation.interaction.DragInteraction.Start) {
            this.interactions.add(interaction);
        } else if (interaction instanceof androidx.compose.foundation.interaction.DragInteraction.Stop) {
            this.interactions.remove(((androidx.compose.foundation.interaction.DragInteraction.Stop) interaction).getStart());
        } else if (!(interaction instanceof androidx.compose.foundation.interaction.DragInteraction.Cancel)) {
            return;
        } else {
            this.interactions.remove(((androidx.compose.foundation.interaction.DragInteraction.Cancel) interaction).getStart());
        }
        androidx.compose.foundation.interaction.Interaction interaction2 = (androidx.compose.foundation.interaction.Interaction) kotlin.collections.CollectionsKt.lastOrNull((java.util.List) this.interactions);
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.currentInteraction, interaction2)) {
            return;
        }
        if (interaction2 != null) {
            if (z) {
                draggedAlpha = this.rippleAlpha.getValue().getHoveredAlpha();
            } else if (interaction instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus) {
                draggedAlpha = this.rippleAlpha.getValue().getFocusedAlpha();
            } else {
                draggedAlpha = interaction instanceof androidx.compose.foundation.interaction.DragInteraction.Start ? this.rippleAlpha.getValue().getDraggedAlpha() : 0.0f;
            }
            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(scope, null, null, new androidx.compose.material.ripple.StateLayer.AnonymousClass1(draggedAlpha, androidx.compose.material.ripple.RippleKt.incomingStateLayerAnimationSpecFor(interaction2), null), 3, null);
        } else {
            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(scope, null, null, new androidx.compose.material.ripple.StateLayer.AnonymousClass2(androidx.compose.material.ripple.RippleKt.outgoingStateLayerAnimationSpecFor(this.currentInteraction), null), 3, null);
        }
        this.currentInteraction = interaction2;
    }

    /* JADX INFO: renamed from: androidx.compose.material.ripple.StateLayer$handleInteraction$1, reason: invalid class name */
    /* JADX INFO: compiled from: Ripple.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$1", f = "Ripple.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.animation.core.AnimationSpec<java.lang.Float> $incomingAnimationSpec;
        final /* synthetic */ float $targetAlpha;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(float f, androidx.compose.animation.core.AnimationSpec<java.lang.Float> animationSpec, kotlin.coroutines.Continuation<? super androidx.compose.material.ripple.StateLayer.AnonymousClass1> continuation) {
            super(2, continuation);
            this.$targetAlpha = f;
            this.$incomingAnimationSpec = animationSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            return androidx.compose.material.ripple.StateLayer.this.new AnonymousClass1(this.$targetAlpha, this.$incomingAnimationSpec, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.material.ripple.StateLayer.AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (androidx.compose.animation.core.Animatable.animateTo$default(androidx.compose.material.ripple.StateLayer.this.animatedAlpha, kotlin.coroutines.jvm.internal.Boxing.boxFloat(this.$targetAlpha), this.$incomingAnimationSpec, null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
            }
            return kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material.ripple.StateLayer$handleInteraction$2, reason: invalid class name */
    /* JADX INFO: compiled from: Ripple.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material.ripple.StateLayer$handleInteraction$2", f = "Ripple.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.animation.core.AnimationSpec<java.lang.Float> $outgoingAnimationSpec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(androidx.compose.animation.core.AnimationSpec<java.lang.Float> animationSpec, kotlin.coroutines.Continuation<? super androidx.compose.material.ripple.StateLayer.AnonymousClass2> continuation) {
            super(2, continuation);
            this.$outgoingAnimationSpec = animationSpec;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            return androidx.compose.material.ripple.StateLayer.this.new AnonymousClass2(this.$outgoingAnimationSpec, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.material.ripple.StateLayer.AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (androidx.compose.animation.core.Animatable.animateTo$default(androidx.compose.material.ripple.StateLayer.this.animatedAlpha, kotlin.coroutines.jvm.internal.Boxing.boxFloat(0.0f), this.$outgoingAnimationSpec, null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
            }
            return kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: drawStateLayer-H2RKhps, reason: not valid java name */
    public final void m1281drawStateLayerH2RKhps(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, float f, long j) {
        float fM1272getRippleEndRadiuscSwnlzA;
        if (java.lang.Float.isNaN(f)) {
            fM1272getRippleEndRadiuscSwnlzA = androidx.compose.material.ripple.RippleAnimationKt.m1272getRippleEndRadiuscSwnlzA(drawScope, this.bounded, drawScope.mo4023getSizeNHjbRc());
        } else {
            fM1272getRippleEndRadiuscSwnlzA = drawScope.mo377toPx0680j_4(f);
        }
        float f2 = fM1272getRippleEndRadiuscSwnlzA;
        float fFloatValue = this.animatedAlpha.getValue().floatValue();
        if (fFloatValue > 0.0f) {
            long jM3473copywmQWz5c$default = androidx.compose.ui.graphics.Color.m3473copywmQWz5c$default(j, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
            if (!this.bounded) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, jM3473copywmQWz5c$default, f2, 0L, 0.0f, null, null, 0, 124, null);
                return;
            }
            float fM3302getWidthimpl = androidx.compose.ui.geometry.Size.m3302getWidthimpl(drawScope.mo4023getSizeNHjbRc());
            float fM3299getHeightimpl = androidx.compose.ui.geometry.Size.m3299getHeightimpl(drawScope.mo4023getSizeNHjbRc());
            int iM3463getIntersectrtfAjoo = androidx.compose.ui.graphics.ClipOp.INSTANCE.m3463getIntersectrtfAjoo();
            androidx.compose.ui.graphics.drawscope.DrawContext drawContext = drawScope.getDrawContext();
            long jMo3948getSizeNHjbRc = drawContext.mo3948getSizeNHjbRc();
            drawContext.getCanvas().save();
            drawContext.getTransform().mo3951clipRectN_I0leg(0.0f, 0.0f, fM3302getWidthimpl, fM3299getHeightimpl, iM3463getIntersectrtfAjoo);
            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, jM3473copywmQWz5c$default, f2, 0L, 0.0f, null, null, 0, 124, null);
            drawContext.getCanvas().restore();
            drawContext.mo3949setSizeuvyYCjk(jMo3948getSizeNHjbRc);
        }
    }
}
