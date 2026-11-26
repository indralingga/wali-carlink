package androidx.compose.material3;

/* JADX INFO: compiled from: Snackbar.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$SnackbarKt {
    public static final androidx.compose.material3.ComposableSingletons$SnackbarKt INSTANCE = new androidx.compose.material3.ComposableSingletons$SnackbarKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> f37lambda1 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-505750804, false, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ComposableSingletons$SnackbarKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer, java.lang.Integer num) {
            invoke(composer, num.intValue());
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.Composer composer, int i) {
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C230@10700L34,228@10597L164:Snackbar.kt#uh7d8r");
            if ((i & 3) != 2 || !composer.getSkipping()) {
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-505750804, i, -1, "androidx.compose.material3.ComposableSingletons$SnackbarKt.lambda-1.<anonymous> (Snackbar.kt:228)");
                }
                androidx.compose.ui.graphics.vector.ImageVector close = androidx.compose.material.icons.filled.CloseKt.getClose(androidx.compose.material.icons.Icons.Filled.INSTANCE);
                androidx.compose.material3.Strings.Companion companion = androidx.compose.material3.Strings.INSTANCE;
                androidx.compose.material3.IconKt.m1662Iconww6aTOc(close, androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_snackbar_dismiss), composer, 0), (androidx.compose.ui.Modifier) null, 0L, composer, 0, 12);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: getLambda-1$material3_release, reason: not valid java name */
    public final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> m1499getLambda1$material3_release() {
        return f37lambda1;
    }
}
