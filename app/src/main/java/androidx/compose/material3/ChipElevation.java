package androidx.compose.material3;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u001d\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\"²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/material3/ChipElevation;", "", "elevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDisabledElevation-D9Ej5fM", "()F", "F", "getDraggedElevation-D9Ej5fM", "getElevation-D9Ej5fM", "getFocusedElevation-D9Ej5fM", "getHoveredElevation-D9Ej5fM", "getPressedElevation-D9Ej5fM", "animateElevation", "Landroidx/compose/runtime/State;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "shadowElevation", "shadowElevation$material3_release", "tonalElevation", "tonalElevation-u2uoSUM$material3_release", "(Z)F", "material3_release", "lastInteraction", "Landroidx/compose/foundation/interaction/Interaction;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChipElevation {
    public static final int $stable = 0;
    private final float disabledElevation;
    private final float draggedElevation;
    private final float elevation;
    private final float focusedElevation;
    private final float hoveredElevation;
    private final float pressedElevation;

    public /* synthetic */ ChipElevation(float f, float f2, float f3, float f4, float f5, float f6, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: getDisabledElevation-D9Ej5fM, reason: not valid java name and from getter */
    public final float getDisabledElevation() {
        return this.disabledElevation;
    }

    /* JADX INFO: renamed from: getDraggedElevation-D9Ej5fM, reason: not valid java name and from getter */
    public final float getDraggedElevation() {
        return this.draggedElevation;
    }

    /* JADX INFO: renamed from: getElevation-D9Ej5fM, reason: not valid java name and from getter */
    public final float getElevation() {
        return this.elevation;
    }

    /* JADX INFO: renamed from: getFocusedElevation-D9Ej5fM, reason: not valid java name and from getter */
    public final float getFocusedElevation() {
        return this.focusedElevation;
    }

    /* JADX INFO: renamed from: getHoveredElevation-D9Ej5fM, reason: not valid java name and from getter */
    public final float getHoveredElevation() {
        return this.hoveredElevation;
    }

    /* JADX INFO: renamed from: getPressedElevation-D9Ej5fM, reason: not valid java name and from getter */
    public final float getPressedElevation() {
        return this.pressedElevation;
    }

    /* JADX INFO: renamed from: tonalElevation-u2uoSUM$material3_release, reason: not valid java name */
    public final float m1404tonalElevationu2uoSUM$material3_release(boolean enabled) {
        return enabled ? this.elevation : this.disabledElevation;
    }

    private ChipElevation(float f, float f2, float f3, float f4, float f5, float f6) {
        this.elevation = f;
        this.pressedElevation = f2;
        this.focusedElevation = f3;
        this.hoveredElevation = f4;
        this.draggedElevation = f5;
        this.disabledElevation = f6;
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> shadowElevation$material3_release(boolean z, androidx.compose.foundation.interaction.InteractionSource interactionSource, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1881877139);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(shadowElevation)2086@101914L74:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1881877139, i, -1, "androidx.compose.material3.ChipElevation.shadowElevation (Chip.kt:2085)");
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
        composer.startReplaceableGroup(-2071499570);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(animateElevation)2094@102163L46,2095@102241L47,2096@102331L1482,2096@102297L1516,2156@104316L51,2158@104400L466,2158@104377L489:Chip.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2071499570, i, -1, "androidx.compose.material3.ChipElevation.animateElevation (Chip.kt:2093)");
        }
        composer.startReplaceableGroup(-1373742441);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Chip.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) objRememberedValue;
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(-1373742363);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Chip.kt#9igjgp");
        java.lang.Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        androidx.compose.runtime.MutableState mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(-1373742273);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Chip.kt#9igjgp");
        boolean z2 = true;
        boolean z3 = (((i & 112) ^ 48) > 32 && composer.changed(interactionSource)) || (i & 48) == 32;
        java.lang.Object objRememberedValue3 = composer.rememberedValue();
        if (z3 || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = (kotlin.jvm.functions.Function2) new androidx.compose.material3.ChipElevation$animateElevation$1$1(interactionSource, snapshotStateList, null);
            composer.updateRememberedValue(objRememberedValue3);
        }
        composer.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(interactionSource, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) objRememberedValue3, composer, (i >> 3) & 14);
        androidx.compose.foundation.interaction.Interaction interaction = (androidx.compose.foundation.interaction.Interaction) kotlin.collections.CollectionsKt.lastOrNull((java.util.List) snapshotStateList);
        if (!z) {
            f = this.disabledElevation;
        } else if (interaction instanceof androidx.compose.foundation.interaction.PressInteraction.Press) {
            f = this.pressedElevation;
        } else if (interaction instanceof androidx.compose.foundation.interaction.HoverInteraction.Enter) {
            f = this.hoveredElevation;
        } else if (interaction instanceof androidx.compose.foundation.interaction.FocusInteraction.Focus) {
            f = this.focusedElevation;
        } else {
            f = interaction instanceof androidx.compose.foundation.interaction.DragInteraction.Start ? this.draggedElevation : this.elevation;
        }
        float f2 = f;
        composer.startReplaceableGroup(-1373740288);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Chip.kt#9igjgp");
        java.lang.Object objRememberedValue4 = composer.rememberedValue();
        if (objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = new androidx.compose.animation.core.Animatable(androidx.compose.ui.unit.Dp.m5793boximpl(f2), androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(androidx.compose.ui.unit.Dp.INSTANCE), null, null, 12, null);
            composer.updateRememberedValue(objRememberedValue4);
        }
        androidx.compose.animation.core.Animatable animatable = (androidx.compose.animation.core.Animatable) objRememberedValue4;
        composer.endReplaceableGroup();
        androidx.compose.ui.unit.Dp dpM5793boximpl = androidx.compose.ui.unit.Dp.m5793boximpl(f2);
        composer.startReplaceableGroup(-1373740204);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Chip.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(animatable) | composer.changed(f2);
        if ((((i & 14) ^ 6) <= 4 || !composer.changed(z)) && (i & 6) != 4) {
            z2 = false;
        }
        boolean zChangedInstance2 = zChangedInstance | z2 | composer.changedInstance(interaction);
        java.lang.Object objRememberedValue5 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue5 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue5 = (kotlin.jvm.functions.Function2) new androidx.compose.material3.ChipElevation$animateElevation$2$1(animatable, f2, z, interaction, mutableState, null);
            composer.updateRememberedValue(objRememberedValue5);
        }
        composer.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(dpM5793boximpl, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) objRememberedValue5, composer, 0);
        androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> stateAsState = animatable.asState();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateAsState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.foundation.interaction.Interaction animateElevation$lambda$2(androidx.compose.runtime.MutableState<androidx.compose.foundation.interaction.Interaction> mutableState) {
        return mutableState.getValue();
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof androidx.compose.material3.ChipElevation)) {
            return false;
        }
        androidx.compose.material3.ChipElevation chipElevation = (androidx.compose.material3.ChipElevation) other;
        return androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.elevation, chipElevation.elevation) && androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.pressedElevation, chipElevation.pressedElevation) && androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.focusedElevation, chipElevation.focusedElevation) && androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.hoveredElevation, chipElevation.hoveredElevation) && androidx.compose.ui.unit.Dp.m5800equalsimpl0(this.disabledElevation, chipElevation.disabledElevation);
    }

    public int hashCode() {
        return (((((((androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.elevation) * 31) + androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.pressedElevation)) * 31) + androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.focusedElevation)) * 31) + androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.hoveredElevation)) * 31) + androidx.compose.ui.unit.Dp.m5801hashCodeimpl(this.disabledElevation);
    }
}
