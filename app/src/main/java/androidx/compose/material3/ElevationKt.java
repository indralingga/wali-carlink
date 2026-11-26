package androidx.compose.material3;

/* JADX INFO: compiled from: Elevation.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\u0007\u001a\u00020\b*\f\u0012\u0004\u0012\u00020\u0002\u0012\u0002\b\u00030\t2\u0006\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, d2 = {"DefaultIncomingSpec", "Landroidx/compose/animation/core/TweenSpec;", "Landroidx/compose/ui/unit/Dp;", "DefaultOutgoingSpec", "HoveredOutgoingSpec", "OutgoingSpecEasing", "Landroidx/compose/animation/core/Easing;", "animateElevation", "", "Landroidx/compose/animation/core/Animatable;", androidx.constraintlayout.core.motion.utils.TypedValues.AttributesType.S_TARGET, androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_FROM, "Landroidx/compose/foundation/interaction/Interaction;", androidx.constraintlayout.core.motion.utils.TypedValues.TransitionType.S_TO, "animateElevation-rAjV9yQ", "(Landroidx/compose/animation/core/Animatable;FLandroidx/compose/foundation/interaction/Interaction;Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ElevationKt {
    private static final androidx.compose.animation.core.TweenSpec<androidx.compose.ui.unit.Dp> DefaultIncomingSpec;
    private static final androidx.compose.animation.core.TweenSpec<androidx.compose.ui.unit.Dp> DefaultOutgoingSpec;
    private static final androidx.compose.animation.core.TweenSpec<androidx.compose.ui.unit.Dp> HoveredOutgoingSpec;
    private static final androidx.compose.animation.core.Easing OutgoingSpecEasing;

    /* JADX INFO: renamed from: animateElevation-rAjV9yQ$default, reason: not valid java name */
    public static /* synthetic */ java.lang.Object m1605animateElevationrAjV9yQ$default(androidx.compose.animation.core.Animatable animatable, float f, androidx.compose.foundation.interaction.Interaction interaction, androidx.compose.foundation.interaction.Interaction interaction2, kotlin.coroutines.Continuation continuation, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            interaction = null;
        }
        if ((i & 4) != 0) {
            interaction2 = null;
        }
        return m1604animateElevationrAjV9yQ(animatable, f, interaction, interaction2, continuation);
    }

    /* JADX INFO: renamed from: animateElevation-rAjV9yQ, reason: not valid java name */
    public static final java.lang.Object m1604animateElevationrAjV9yQ(androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.Dp, ?> animatable, float f, androidx.compose.foundation.interaction.Interaction interaction, androidx.compose.foundation.interaction.Interaction interaction2, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
        androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.Dp> animationSpecOutgoingAnimationSpecForInteraction;
        if (interaction2 != null) {
            animationSpecOutgoingAnimationSpecForInteraction = androidx.compose.material3.ElevationDefaults.INSTANCE.incomingAnimationSpecForInteraction(interaction2);
        } else {
            animationSpecOutgoingAnimationSpecForInteraction = interaction != null ? androidx.compose.material3.ElevationDefaults.INSTANCE.outgoingAnimationSpecForInteraction(interaction) : null;
        }
        androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.Dp> animationSpec = animationSpecOutgoingAnimationSpecForInteraction;
        if (animationSpec != null) {
            java.lang.Object objAnimateTo$default = androidx.compose.animation.core.Animatable.animateTo$default(animatable, androidx.compose.ui.unit.Dp.m5793boximpl(f), animationSpec, null, null, continuation, 12, null);
            return objAnimateTo$default == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo$default : kotlin.Unit.INSTANCE;
        }
        java.lang.Object objSnapTo = animatable.snapTo(androidx.compose.ui.unit.Dp.m5793boximpl(f), continuation);
        return objSnapTo == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : kotlin.Unit.INSTANCE;
    }

    static {
        androidx.compose.animation.core.CubicBezierEasing cubicBezierEasing = new androidx.compose.animation.core.CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f);
        OutgoingSpecEasing = cubicBezierEasing;
        DefaultIncomingSpec = new androidx.compose.animation.core.TweenSpec<>(androidx.compose.material3.MenuKt.InTransitionDuration, 0, androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing(), 2, null);
        DefaultOutgoingSpec = new androidx.compose.animation.core.TweenSpec<>(150, 0, cubicBezierEasing, 2, null);
        HoveredOutgoingSpec = new androidx.compose.animation.core.TweenSpec<>(androidx.compose.material3.MenuKt.InTransitionDuration, 0, cubicBezierEasing, 2, null);
    }
}
