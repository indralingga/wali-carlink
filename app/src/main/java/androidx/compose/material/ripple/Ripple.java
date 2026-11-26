package androidx.compose.material.ripple;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0015\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0014JF\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0007H'ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\u00020\u0005X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"Landroidx/compose/material/ripple/Ripple;", "Landroidx/compose/foundation/Indication;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "(ZFLandroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "equals", "other", "", "hashCode", "", "rememberUpdatedInstance", "Landroidx/compose/foundation/IndicationInstance;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/IndicationInstance;", "rememberUpdatedRippleInstance", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "rememberUpdatedRippleInstance-942rkJo", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleIndicationInstance;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Ripple implements androidx.compose.foundation.Indication {
    public static final int $stable = 0;
    private final boolean bounded;
    private final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> color;
    private final float radius;

    public /* synthetic */ Ripple(boolean z, float f, androidx.compose.runtime.State state, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(z, f, state);
    }

    /* JADX INFO: renamed from: rememberUpdatedRippleInstance-942rkJo */
    public abstract androidx.compose.material.ripple.RippleIndicationInstance mo1268rememberUpdatedRippleInstance942rkJo(androidx.compose.foundation.interaction.InteractionSource interactionSource, boolean z, float f, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state, androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> state2, androidx.compose.runtime.Composer composer, int i);

    private Ripple(boolean z, float f, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
        this.bounded = z;
        this.radius = f;
        this.color = state;
    }

    @Override // androidx.compose.foundation.Indication
    public final androidx.compose.foundation.IndicationInstance rememberUpdatedInstance(androidx.compose.foundation.interaction.InteractionSource interactionSource, androidx.compose.runtime.Composer composer, int i) {
        long jMo1270defaultColorWaAFU9c;
        composer.startReplaceableGroup(988743187);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberUpdatedInstance)116@5361L7,117@5389L174,124@5617L13,124@5590L41,126@5656L155,134@5821L535:Ripple.kt#vhb33q");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(988743187, i, -1, "androidx.compose.material.ripple.Ripple.rememberUpdatedInstance (Ripple.kt:115)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material.ripple.RippleTheme> localRippleTheme = androidx.compose.material.ripple.RippleThemeKt.getLocalRippleTheme();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localRippleTheme);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        androidx.compose.material.ripple.RippleTheme rippleTheme = (androidx.compose.material.ripple.RippleTheme) objConsume;
        composer.startReplaceableGroup(-1524341038);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "121@5525L14");
        if (this.color.getValue().m3484unboximpl() != androidx.compose.ui.graphics.Color.INSTANCE.m3510getUnspecified0d7_KjU()) {
            jMo1270defaultColorWaAFU9c = this.color.getValue().m3484unboximpl();
        } else {
            jMo1270defaultColorWaAFU9c = rippleTheme.mo1270defaultColorWaAFU9c(composer, 0);
        }
        composer.endReplaceableGroup();
        androidx.compose.material.ripple.RippleIndicationInstance rippleIndicationInstanceMo1268rememberUpdatedRippleInstance942rkJo = mo1268rememberUpdatedRippleInstance942rkJo(interactionSource, this.bounded, this.radius, androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(androidx.compose.ui.graphics.Color.m3464boximpl(jMo1270defaultColorWaAFU9c), composer, 0), androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(rippleTheme.rippleAlpha(composer, 0), composer, 0), composer, (i & 14) | ((i << 12) & 458752));
        androidx.compose.runtime.EffectsKt.LaunchedEffect(rippleIndicationInstanceMo1268rememberUpdatedRippleInstance942rkJo, interactionSource, new androidx.compose.material.ripple.Ripple.AnonymousClass1(interactionSource, rippleIndicationInstanceMo1268rememberUpdatedRippleInstance942rkJo, null), composer, ((i << 3) & 112) | 520);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return rippleIndicationInstanceMo1268rememberUpdatedRippleInstance942rkJo;
    }

    /* JADX INFO: renamed from: androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1, reason: invalid class name */
    /* JADX INFO: compiled from: Ripple.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1", f = "Ripple.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.material.ripple.RippleIndicationInstance $instance;
        final /* synthetic */ androidx.compose.foundation.interaction.InteractionSource $interactionSource;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(androidx.compose.foundation.interaction.InteractionSource interactionSource, androidx.compose.material.ripple.RippleIndicationInstance rippleIndicationInstance, kotlin.coroutines.Continuation<? super androidx.compose.material.ripple.Ripple.AnonymousClass1> continuation) {
            super(2, continuation);
            this.$interactionSource = interactionSource;
            this.$instance = rippleIndicationInstance;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.material.ripple.Ripple.AnonymousClass1 anonymousClass1 = new androidx.compose.material.ripple.Ripple.AnonymousClass1(this.$interactionSource, this.$instance, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.material.ripple.Ripple.AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                final kotlinx.coroutines.CoroutineScope coroutineScope = (kotlinx.coroutines.CoroutineScope) this.L$0;
                kotlinx.coroutines.flow.Flow<androidx.compose.foundation.interaction.Interaction> interactions = this.$interactionSource.getInteractions();
                final androidx.compose.material.ripple.RippleIndicationInstance rippleIndicationInstance = this.$instance;
                this.label = 1;
                if (interactions.collect(new kotlinx.coroutines.flow.FlowCollector() { // from class: androidx.compose.material.ripple.Ripple.rememberUpdatedInstance.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object obj2, kotlin.coroutines.Continuation continuation) {
                        return emit((androidx.compose.foundation.interaction.Interaction) obj2, (kotlin.coroutines.Continuation<? super kotlin.Unit>) continuation);
                    }

                    public final java.lang.Object emit(androidx.compose.foundation.interaction.Interaction interaction, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                        if (interaction instanceof androidx.compose.foundation.interaction.PressInteraction.Press) {
                            rippleIndicationInstance.addRipple((androidx.compose.foundation.interaction.PressInteraction.Press) interaction, coroutineScope);
                        } else if (interaction instanceof androidx.compose.foundation.interaction.PressInteraction.Release) {
                            rippleIndicationInstance.removeRipple(((androidx.compose.foundation.interaction.PressInteraction.Release) interaction).getPress());
                        } else if (interaction instanceof androidx.compose.foundation.interaction.PressInteraction.Cancel) {
                            rippleIndicationInstance.removeRipple(((androidx.compose.foundation.interaction.PressInteraction.Cancel) interaction).getPress());
                        } else {
                            rippleIndicationInstance.updateStateLayer$material_ripple_release(interaction, coroutineScope);
                        }
                        return kotlin.Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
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

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof androidx.compose.material.ripple.Ripple)) {
            return false;
        }
        androidx.compose.material.ripple.Ripple ripple = (androidx.compose.material.ripple.Ripple) other;
        return this.bounded == ripple.bounded && androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.radius, ripple.radius) && kotlin.jvm.internal.Intrinsics.areEqual(this.color, ripple.color);
    }

    public int hashCode() {
        return (((java.lang.Boolean.hashCode(this.bounded) * 31) + androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.radius)) * 31) + this.color.hashCode();
    }
}
