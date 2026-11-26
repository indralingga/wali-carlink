package androidx.compose.foundation.lazy.grid;

/* JADX INFO: compiled from: LazyGridBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"rememberLazyGridBeyondBoundsState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "state", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyGridBeyondBoundsModifierKt {
    public static final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState rememberLazyGridBeyondBoundsState(androidx.compose.foundation.lazy.grid.LazyGridState lazyGridState, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(2004349821);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberLazyGridBeyondBoundsState)24@947L64:LazyGridBeyondBoundsModifier.kt#7791vq");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(2004349821, i, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridBeyondBoundsState (LazyGridBeyondBoundsModifier.kt:23)");
        }
        composer.startReplaceableGroup(1157296644);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = composer.changed(lazyGridState);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsState(lazyGridState);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsState lazyGridBeyondBoundsState = (androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsState) objRememberedValue;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return lazyGridBeyondBoundsState;
    }
}
