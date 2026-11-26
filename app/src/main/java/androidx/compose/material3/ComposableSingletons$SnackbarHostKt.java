package androidx.compose.material3;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$SnackbarHostKt {
    public static final androidx.compose.material3.ComposableSingletons$SnackbarHostKt INSTANCE = new androidx.compose.material3.ComposableSingletons$SnackbarHostKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static kotlin.jvm.functions.Function3<androidx.compose.material3.SnackbarData, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> f36lambda1 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(818736383, false, new kotlin.jvm.functions.Function3<androidx.compose.material3.SnackbarData, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ComposableSingletons$SnackbarHostKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.material3.SnackbarData snackbarData, androidx.compose.runtime.Composer composer, java.lang.Integer num) {
            invoke(snackbarData, composer, num.intValue());
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.material3.SnackbarData snackbarData, androidx.compose.runtime.Composer composer, int i) {
            int i2;
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C223@9306L12:SnackbarHost.kt#uh7d8r");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(snackbarData) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(818736383, i2, -1, "androidx.compose.material3.ComposableSingletons$SnackbarHostKt.lambda-1.<anonymous> (SnackbarHost.kt:223)");
            }
            androidx.compose.material3.SnackbarKt.m1959SnackbarsDKtq54(snackbarData, null, false, null, 0L, 0L, 0L, 0L, 0L, composer, i2 & 14, androidx.constraintlayout.core.motion.utils.TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$material3_release, reason: not valid java name */
    public final kotlin.jvm.functions.Function3<androidx.compose.material3.SnackbarData, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> m1498getLambda1$material3_release() {
        return f36lambda1;
    }
}
