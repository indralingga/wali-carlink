package androidx.compose.material3;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u001d\u0010\u0017\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0007\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0006\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0016\u0010\u0004\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/material3/ButtonElevation;", "", "defaultElevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "disabledElevation", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "animateElevation", "Landroidx/compose/runtime/State;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "shadowElevation", "shadowElevation$material3_release", "tonalElevation", "tonalElevation-u2uoSUM$material3_release", "(Z)F", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ButtonElevation {
    public static final int $stable = 0;
    private final float defaultElevation;
    private final float disabledElevation;
    private final float focusedElevation;
    private final float hoveredElevation;
    private final float pressedElevation;

    public /* synthetic */ ButtonElevation(float f, float f2, float f3, float f4, float f5, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5);
    }

    /* JADX INFO: renamed from: tonalElevation-u2uoSUM$material3_release, reason: not valid java name */
    public final float m1343tonalElevationu2uoSUM$material3_release(boolean enabled) {
        return enabled ? this.defaultElevation : this.disabledElevation;
    }

    private ButtonElevation(float f, float f2, float f3, float f4, float f5) {
        this.defaultElevation = f;
        this.pressedElevation = f2;
        this.focusedElevation = f3;
        this.hoveredElevation = f4;
        this.disabledElevation = f5;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> shadowElevation$material3_release(boolean z, androidx.compose.foundation.interaction.InteractionSource interactionSource, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-2045116089);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(shadowElevation)890@42214L74:Button.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2045116089, i, -1, "androidx.compose.material3.ButtonElevation.shadowElevation (Button.kt:889)");
        }
        androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> stateAnimateElevation = animateElevation(z, interactionSource, composer, (i & 896) | (i & 14) | (i & 112));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateAnimateElevation;
    }

    private final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> animateElevation(boolean z, androidx.compose.foundation.interaction.InteractionSource interactionSource, androidx.compose.runtime.Composer composer, int i) {
        float f;
        composer.startReplaceableGroup(-1312510462);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(animateElevation)898@42463L46,899@42552L1083,899@42518L1117,947@44132L51,949@44216L819,949@44193L842:Button.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1312510462, i, -1, "androidx.compose.material3.ButtonElevation.animateElevation (Button.kt:897)");
        }
        composer.startReplaceableGroup(-719928451);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Button.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(-719928362);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Button.kt#9igjgp");
        boolean z2 = true;
        boolean z3 = (((i & 112) ^ 48) > 32 && composer.changed(interactionSource)) || (i & 48) == 32;
        java.lang.Object objRememberedValue2 = composer.rememberedValue();
        if (z3 || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = (kotlin.jvm.functions.Function2) new androidx.compose.material3.ButtonElevation$animateElevation$1$1(interactionSource, snapshotStateList, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(interactionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) objRememberedValue2, composer, (i >> 3) & 14);
        androidx.compose.foundation.interaction.Interaction interaction = (androidx.compose.foundation.interaction.Interaction) kotlin.collections.CollectionsKt.lastOrNull((java.util.List) snapshotStateList);
        if (!z) {
            f = this.disabledElevation;
        } else if (interaction instanceof androidx.compose.foundation.interaction.PressInteraction.Press) {
            f = this.pressedElevation;
        } else if (interaction instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter) {
            f = this.hoveredElevation;
        } else {
            f = interaction instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus ? this.focusedElevation : this.defaultElevation;
        }
        float f2 = f;
        composer.startReplaceableGroup(-719926782);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Button.kt#9igjgp");
        java.lang.Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new androidx.compose.animation.core.Animatable(androidx.compose.ui.unit.Dp.m5793boximpl(f2), androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(androidx.compose.ui.unit.Dp.INSTANCE), null, null, 12, null);
            composer.updateRememberedValue(objRememberedValue3);
        }
        androidx.compose.animation.core.Animatable animatable = (androidx.compose.animation.core.Animatable) objRememberedValue3;
        composer.endReplaceableGroup();
        androidx.compose.ui.unit.Dp dpM5793boximpl = androidx.compose.ui.unit.Dp.m5793boximpl(f2);
        composer.startReplaceableGroup(-719926698);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Button.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(animatable) | composer.changed(f2) | ((((i & 14) ^ 6) > 4 && composer.changed(z)) || (i & 6) == 4);
        if ((((i & 896) ^ 384) <= 256 || !composer.changed(this)) && (i & 384) != 256) {
            z2 = false;
        }
        boolean zChangedInstance2 = zChangedInstance | z2 | composer.changedInstance(interaction);
        java.lang.Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = (kotlin.jvm.functions.Function2) new androidx.compose.material3.ButtonElevation$animateElevation$2$1(animatable, f2, z, this, interaction, null);
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(dpM5793boximpl, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) objRememberedValue4, composer, 0);
        androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> stateAsState = animatable.asState();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateAsState;
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof androidx.compose.material3.ButtonElevation)) {
            return false;
        }
        androidx.compose.material3.ButtonElevation buttonElevation = (androidx.compose.material3.ButtonElevation) other;
        return androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.defaultElevation, buttonElevation.defaultElevation) && androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.pressedElevation, buttonElevation.pressedElevation) && androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.focusedElevation, buttonElevation.focusedElevation) && androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.hoveredElevation, buttonElevation.hoveredElevation) && androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.disabledElevation, buttonElevation.disabledElevation);
    }

    public int hashCode() {
        return (((((((androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.defaultElevation) * 31) + androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.pressedElevation)) * 31) + androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.focusedElevation)) * 31) + androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.hoveredElevation)) * 31) + androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.disabledElevation);
    }
}
