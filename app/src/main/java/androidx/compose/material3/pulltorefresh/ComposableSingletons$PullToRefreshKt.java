package androidx.compose.material3.pulltorefresh;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public final class ComposableSingletons$PullToRefreshKt {
    public static final androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt INSTANCE = new androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> f48lambda1 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1116780789, false, new kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState, androidx.compose.runtime.Composer composer, java.lang.Integer num) {
            invoke(pullToRefreshState, composer, num.intValue());
            return kotlin.Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState, androidx.compose.runtime.Composer composer, int i) {
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C110@4798L35:PullToRefresh.kt#djiw08");
            if ((i & 6) == 0) {
                i |= composer.changed(pullToRefreshState) ? 4 : 2;
            }
            if ((i & 19) == 18 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1116780789, i, -1, "androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.lambda-1.<anonymous> (PullToRefresh.kt:110)");
            }
            androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.m2356IndicatorFNF3uiM(pullToRefreshState, null, 0L, composer, (i & 14) | 3072, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$material3_release, reason: not valid java name */
    public final kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> m2355getLambda1$material3_release() {
        return f48lambda1;
    }
}
