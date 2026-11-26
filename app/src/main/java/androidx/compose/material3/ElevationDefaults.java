package androidx.compose.material3;

/* JADX INFO: compiled from: Elevation.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/material3/ElevationDefaults;", "", "()V", "incomingAnimationSpecForInteraction", "Landroidx/compose/animation/core/AnimationSpec;", "Landroidx/compose/ui/unit/Dp;", "interaction", "Landroidx/compose/foundation/interaction/Interaction;", "outgoingAnimationSpecForInteraction", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ElevationDefaults {
    public static final androidx.compose.material3.ElevationDefaults INSTANCE = new androidx.compose.material3.ElevationDefaults();

    private ElevationDefaults() {
    }

    public final androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.Dp> incomingAnimationSpecForInteraction(androidx.compose.foundation.interaction.Interaction interaction) {
        if ((interaction instanceof androidx.compose.foundation.interaction.PressInteraction.Press) || (interaction instanceof androidx.compose.foundation.interaction.DragInteraction.Start) || (interaction instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter) || (interaction instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus)) {
            return androidx.compose.material3.ElevationKt.DefaultIncomingSpec;
        }
        return null;
    }

    public final androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.unit.Dp> outgoingAnimationSpecForInteraction(androidx.compose.foundation.interaction.Interaction interaction) {
        if (!(interaction instanceof androidx.compose.foundation.interaction.PressInteraction.Press) && !(interaction instanceof androidx.compose.foundation.interaction.DragInteraction.Start)) {
            if (interaction instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter) {
                return androidx.compose.material3.ElevationKt.HoveredOutgoingSpec;
            }
            if (interaction instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus) {
                return androidx.compose.material3.ElevationKt.DefaultOutgoingSpec;
            }
            return null;
        }
        return androidx.compose.material3.ElevationKt.DefaultOutgoingSpec;
    }
}
