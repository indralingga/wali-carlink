package androidx.activity.compose;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001aM\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"rememberLauncherForActivityResult", "Landroidx/activity/compose/ManagedActivityResultLauncher;", "I", "O", "contract", "Landroidx/activity/result/contract/ActivityResultContract;", "onResult", "Lkotlin/Function1;", "", "(Landroidx/activity/result/contract/ActivityResultContract;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Landroidx/activity/compose/ManagedActivityResultLauncher;", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ActivityResultRegistryKt {
    public static final <I, O> androidx.activity.compose.ManagedActivityResultLauncher<I, O> rememberLauncherForActivityResult(androidx.activity.result.contract.ActivityResultContract<I, O> activityResultContract, kotlin.jvm.functions.Function1<? super O, kotlin.Unit> function1, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1408504823);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberLauncherForActivityResult)86@3568L30,87@3625L30,91@3794L49,*93@3924L7,96@4078L46,97@4152L85,103@4364L260:ActivityResultRegistry.kt#q1dkbc");
        androidx.compose.runtime.State stateRememberUpdatedState = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(activityResultContract, composer, 8);
        androidx.compose.runtime.State stateRememberUpdatedState2 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(function1, composer, (i >> 3) & 14);
        java.lang.String str = (java.lang.String) androidx.compose.runtime.saveable.RememberSaveableKt.m3091rememberSaveable(new java.lang.Object[0], (androidx.compose.runtime.saveable.Saver) null, (java.lang.String) null, (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.String>() { // from class: androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$key$1
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.String invoke() {
                return java.util.UUID.randomUUID().toString();
            }
        }, composer, 3080, 6);
        androidx.activity.result.ActivityResultRegistryOwner current = androidx.activity.compose.LocalActivityResultRegistryOwner.INSTANCE.getCurrent(composer, 6);
        if (current == null) {
            throw new java.lang.IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner".toString());
        }
        androidx.activity.result.ActivityResultRegistry activityResultRegistry = current.getActivityResultRegistry();
        composer.startReplaceableGroup(-3687241);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new androidx.activity.compose.ActivityResultLauncherHolder();
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        androidx.activity.compose.ActivityResultLauncherHolder activityResultLauncherHolder = (androidx.activity.compose.ActivityResultLauncherHolder) objRememberedValue;
        composer.startReplaceableGroup(-3687241);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        java.lang.Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new androidx.activity.compose.ManagedActivityResultLauncher(activityResultLauncherHolder, stateRememberUpdatedState);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        androidx.activity.compose.ManagedActivityResultLauncher<I, O> managedActivityResultLauncher = (androidx.activity.compose.ManagedActivityResultLauncher) objRememberedValue2;
        androidx.compose.runtime.EffectsKt.DisposableEffect(activityResultRegistry, str, activityResultContract, new androidx.activity.compose.ActivityResultRegistryKt.AnonymousClass1(activityResultLauncherHolder, activityResultRegistry, str, activityResultContract, stateRememberUpdatedState2), composer, 520);
        composer.endReplaceableGroup();
        return managedActivityResultLauncher;
    }

    /* JADX INFO: renamed from: androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Landroidx/compose/runtime/DisposableEffectResult;", "I", "O", "Landroidx/compose/runtime/DisposableEffectScope;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1<androidx.compose.runtime.DisposableEffectScope, androidx.compose.runtime.DisposableEffectResult> {
        final /* synthetic */ androidx.activity.result.ActivityResultRegistry $activityResultRegistry;
        final /* synthetic */ androidx.activity.result.contract.ActivityResultContract<I, O> $contract;
        final /* synthetic */ androidx.compose.runtime.State<kotlin.jvm.functions.Function1<O, kotlin.Unit>> $currentOnResult;
        final /* synthetic */ java.lang.String $key;
        final /* synthetic */ androidx.activity.compose.ActivityResultLauncherHolder<I> $realLauncher;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(androidx.activity.compose.ActivityResultLauncherHolder<I> activityResultLauncherHolder, androidx.activity.result.ActivityResultRegistry activityResultRegistry, java.lang.String str, androidx.activity.result.contract.ActivityResultContract<I, O> activityResultContract, androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function1<? super O, kotlin.Unit>> state) {
            super(1);
            this.$realLauncher = activityResultLauncherHolder;
            this.$activityResultRegistry = activityResultRegistry;
            this.$key = str;
            this.$contract = activityResultContract;
            this.$currentOnResult = state;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.DisposableEffectResult invoke(androidx.compose.runtime.DisposableEffectScope disposableEffectScope) {
            androidx.activity.compose.ActivityResultLauncherHolder<I> activityResultLauncherHolder = this.$realLauncher;
            androidx.activity.result.ActivityResultRegistry activityResultRegistry = this.$activityResultRegistry;
            java.lang.String str = this.$key;
            androidx.activity.result.contract.ActivityResultContract<I, O> activityResultContract = this.$contract;
            final androidx.compose.runtime.State<kotlin.jvm.functions.Function1<O, kotlin.Unit>> state = this.$currentOnResult;
            activityResultLauncherHolder.setLauncher((androidx.activity.result.ActivityResultLauncher<I>) activityResultRegistry.register(str, activityResultContract, new androidx.activity.result.ActivityResultCallback() { // from class: androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$1$$ExternalSyntheticLambda0
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(java.lang.Object obj) {
                    androidx.activity.compose.ActivityResultRegistryKt.AnonymousClass1.invoke$lambda$0(state, obj);
                }
            }));
            final androidx.activity.compose.ActivityResultLauncherHolder<I> activityResultLauncherHolder2 = this.$realLauncher;
            return new androidx.compose.runtime.DisposableEffectResult() { // from class: androidx.activity.compose.ActivityResultRegistryKt$rememberLauncherForActivityResult$1$invoke$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                    activityResultLauncherHolder2.unregister();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(androidx.compose.runtime.State state, java.lang.Object obj) {
            ((kotlin.jvm.functions.Function1) state.getValue()).invoke(obj);
        }
    }
}
