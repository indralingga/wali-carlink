package androidx.compose.material3;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aH\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0003ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0004X\u008a\u0084\u0002"}, d2 = {"animateBorderStrokeAsState", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/BorderStroke;", "enabled", "", "isError", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "colors", "Landroidx/compose/material3/TextFieldColors;", "focusedBorderThickness", "Landroidx/compose/ui/unit/Dp;", "unfocusedBorderThickness", "animateBorderStrokeAsState-NuRrP5Q", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;FFLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "material3_release", "focused"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldDefaultsKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: animateBorderStrokeAsState-NuRrP5Q, reason: not valid java name */
    public static final androidx.compose.runtime.State<androidx.compose.foundation.BorderStroke> m2179animateBorderStrokeAsStateNuRrP5Q(boolean z, boolean z2, androidx.compose.foundation.interaction.InteractionSource interactionSource, androidx.compose.material3.TextFieldColors textFieldColors, float f, float f2, androidx.compose.runtime.Composer composer, int i) {
        androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> stateRememberUpdatedState;
        composer.startReplaceableGroup(-1633063017);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(animateBorderStrokeAsState)P(1,4,3!1,2:c#ui.unit.Dp,5:c#ui.unit.Dp)2387@128548L25,2388@128606L51,2395@128963L107:TextFieldDefaults.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1633063017, i, -1, "androidx.compose.material3.animateBorderStrokeAsState (TextFieldDefaults.kt:2386)");
        }
        androidx.compose.runtime.State<java.lang.Boolean> stateCollectIsFocusedAsState = androidx.compose.foundation.interaction.FocusInteractionKt.collectIsFocusedAsState(interactionSource, composer, (i >> 6) & 14);
        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIndicatorColor$material3_release = textFieldColors.indicatorColor$material3_release(z, z2, interactionSource, composer, (i & 14) | (i & 112) | (i & 896) | (i & 7168));
        float f3 = animateBorderStrokeAsState_NuRrP5Q$lambda$0(stateCollectIsFocusedAsState) ? f : f2;
        if (z) {
            composer.startReplaceableGroup(-1927721478);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "2391@128801L76");
            stateRememberUpdatedState = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(f3, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), null, null, composer, 48, 12);
            composer.endReplaceableGroup();
        } else {
            composer.startReplaceableGroup(-1927721380);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "2393@128899L46");
            stateRememberUpdatedState = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(androidx.compose.ui.unit.Dp.m5793boximpl(f2), composer, (i >> 15) & 14);
            composer.endReplaceableGroup();
        }
        androidx.compose.runtime.State<androidx.compose.foundation.BorderStroke> stateRememberUpdatedState2 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(new androidx.compose.foundation.BorderStroke(stateRememberUpdatedState.getValue().m5809unboximpl(), new androidx.compose.ui.graphics.SolidColor(stateIndicatorColor$material3_release.getValue().m3484unboximpl(), null), null), composer, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateRememberUpdatedState2;
    }

    private static final boolean animateBorderStrokeAsState_NuRrP5Q$lambda$0(androidx.compose.runtime.State<java.lang.Boolean> state) {
        return state.getValue().booleanValue();
    }
}
