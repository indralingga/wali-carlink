package androidx.compose.material3;

/* JADX INFO: compiled from: TouchExplorationStateProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/DisposableEffectResult;", "Landroidx/compose/runtime/DisposableEffectScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class TouchExplorationStateProvider_androidKt$ObserveState$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<androidx.compose.runtime.DisposableEffectScope, androidx.compose.runtime.DisposableEffectResult> {
    final /* synthetic */ kotlin.jvm.functions.Function1<androidx.lifecycle.Lifecycle.Event, kotlin.Unit> $handleEvent;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onDispose;
    final /* synthetic */ androidx.lifecycle.Lifecycle $this_ObserveState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TouchExplorationStateProvider_androidKt$ObserveState$3$1(androidx.lifecycle.Lifecycle lifecycle, kotlin.jvm.functions.Function1<? super androidx.lifecycle.Lifecycle.Event, kotlin.Unit> function1, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        super(1);
        this.$this_ObserveState = lifecycle;
        this.$handleEvent = function1;
        this.$onDispose = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final androidx.compose.runtime.DisposableEffectResult invoke(androidx.compose.runtime.DisposableEffectScope disposableEffectScope) {
        final kotlin.jvm.functions.Function1<androidx.lifecycle.Lifecycle.Event, kotlin.Unit> function1 = this.$handleEvent;
        final androidx.lifecycle.LifecycleEventObserver lifecycleEventObserver = new androidx.lifecycle.LifecycleEventObserver() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$ObserveState$3$1$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.lifecycle.Lifecycle.Event event) {
                function1.invoke(event);
            }
        };
        this.$this_ObserveState.addObserver(lifecycleEventObserver);
        final kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.$onDispose;
        final androidx.lifecycle.Lifecycle lifecycle = this.$this_ObserveState;
        return new androidx.compose.runtime.DisposableEffectResult() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$ObserveState$3$1$invoke$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                function0.invoke();
                lifecycle.removeObserver(lifecycleEventObserver);
            }
        };
    }
}
