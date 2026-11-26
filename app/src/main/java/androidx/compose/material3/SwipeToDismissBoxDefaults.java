package androidx.compose.material3;

/* JADX INFO: compiled from: SwipeToDismissBox.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R,\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00050\u00048G¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/SwipeToDismissBoxDefaults;", "", "()V", "positionalThreshold", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "totalDistance", "getPositionalThreshold", "(Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function1;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SwipeToDismissBoxDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.SwipeToDismissBoxDefaults INSTANCE = new androidx.compose.material3.SwipeToDismissBoxDefaults();

    private SwipeToDismissBoxDefaults() {
    }

    public final kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> getPositionalThreshold(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1545861529);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C*325@12458L7,326@12481L16:SwipeToDismissBox.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1545861529, i, -1, "androidx.compose.material3.SwipeToDismissBoxDefaults.<get-positionalThreshold> (SwipeToDismissBox.kt:325)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localDensity);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        final androidx.compose.ui.unit.Density density = (androidx.compose.ui.unit.Density) objConsume;
        composer.startReplaceableGroup(308181361);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):SwipeToDismissBox.kt#9igjgp");
        boolean zChanged = composer.changed(density);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float>() { // from class: androidx.compose.material3.SwipeToDismissBoxDefaults$positionalThreshold$1$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ java.lang.Float invoke(java.lang.Float f) {
                    return invoke(f.floatValue());
                }

                public final java.lang.Float invoke(float f) {
                    return java.lang.Float.valueOf(density.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(56)));
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        kotlin.jvm.functions.Function1<java.lang.Float, java.lang.Float> function1 = (kotlin.jvm.functions.Function1) objRememberedValue;
        composer.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return function1;
    }
}
