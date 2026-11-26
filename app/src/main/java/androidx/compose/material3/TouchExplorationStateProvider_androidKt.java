package androidx.compose.material3;

/* JADX INFO: compiled from: TouchExplorationStateProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0001¢\u0006\u0002\u0010\u0003\u001a7\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"touchExplorationState", "Landroidx/compose/runtime/State;", "", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "ObserveState", "", "Landroidx/lifecycle/Lifecycle;", "handleEvent", "Lkotlin/Function1;", "Landroidx/lifecycle/Lifecycle$Event;", "onDispose", "Lkotlin/Function0;", "(Landroidx/lifecycle/Lifecycle;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TouchExplorationStateProvider_androidKt {
    public static final androidx.compose.runtime.State<java.lang.Boolean> touchExplorationState(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-906157724);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(touchExplorationState)40@1640L7,41@1679L104,45@1804L23,47@1853L7,48@1907L144,53@2073L65,47@1871L273:TouchExplorationStateProvider.android.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-906157724, i, -1, "androidx.compose.material3.touchExplorationState (TouchExplorationStateProvider.android.kt:39)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<android.content.Context> localContext = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localContext);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        android.content.Context context = (android.content.Context) objConsume;
        composer.startReplaceableGroup(-1014858715);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):TouchExplorationStateProvider.android.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            java.lang.Object systemService = context.getSystemService("accessibility");
            kotlin.jvm.internal.Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            objRememberedValue = (android.view.accessibility.AccessibilityManager) systemService;
            composer.updateRememberedValue(objRememberedValue);
        }
        final android.view.accessibility.AccessibilityManager accessibilityManager = (android.view.accessibility.AccessibilityManager) objRememberedValue;
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(-1014858590);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):TouchExplorationStateProvider.android.kt#9igjgp");
        java.lang.Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new androidx.compose.material3.Listener();
            composer.updateRememberedValue(objRememberedValue2);
        }
        final androidx.compose.material3.Listener listener = (androidx.compose.material3.Listener) objRememberedValue2;
        composer.endReplaceableGroup();
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume2 = composer.consume(localLifecycleOwner);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        androidx.lifecycle.Lifecycle lifecycle = ((androidx.lifecycle.LifecycleOwner) objConsume2).getLifecycle();
        composer.startReplaceableGroup(-1014858487);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):TouchExplorationStateProvider.android.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(accessibilityManager);
        java.lang.Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.lifecycle.Lifecycle.Event, kotlin.Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$touchExplorationState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.lifecycle.Lifecycle.Event event) {
                    invoke2(event);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(androidx.lifecycle.Lifecycle.Event event) {
                    if (event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                        listener.register(accessibilityManager);
                    }
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) objRememberedValue3;
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(-1014858321);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):TouchExplorationStateProvider.android.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(accessibilityManager);
        java.lang.Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt$touchExplorationState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    invoke2();
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    listener.unregister(accessibilityManager);
                }
            };
            composer.updateRememberedValue(objRememberedValue4);
        }
        composer.endReplaceableGroup();
        ObserveState(lifecycle, function1, (kotlin.jvm.functions.Function0) objRememberedValue4, composer, 0, 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ObserveState(final androidx.lifecycle.Lifecycle lifecycle, kotlin.jvm.functions.Function1<? super androidx.lifecycle.Lifecycle.Event, kotlin.Unit> function1, kotlin.jvm.functions.Function0<kotlin.Unit> function0, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1703772404);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(ObserveState)66@2328L265,66@2305L288:TouchExplorationStateProvider.android.kt#uh7d8r");
        if ((Integer.MIN_VALUE & i2) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(lifecycle) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                function1 = new kotlin.jvm.functions.Function1<androidx.lifecycle.Lifecycle.Event, kotlin.Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt.ObserveState.1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.lifecycle.Lifecycle.Event event) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.lifecycle.Lifecycle.Event event) {
                        invoke2(event);
                        return kotlin.Unit.INSTANCE;
                    }
                };
            }
            if (i5 != 0) {
                function0 = new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt.ObserveState.2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        invoke2();
                        return kotlin.Unit.INSTANCE;
                    }
                };
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1703772404, i3, -1, "androidx.compose.material3.ObserveState (TouchExplorationStateProvider.android.kt:65)");
            }
            composerStartRestartGroup.startReplaceableGroup(-1018043936);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):TouchExplorationStateProvider.android.kt#9igjgp");
            boolean zChangedInstance = ((i3 & 112) == 32) | composerStartRestartGroup.changedInstance(lifecycle) | ((i3 & 896) == 256);
            androidx.compose.material3.TouchExplorationStateProvider_androidKt$ObserveState$3$1 touchExplorationStateProvider_androidKt$ObserveState$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || touchExplorationStateProvider_androidKt$ObserveState$3$1RememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                touchExplorationStateProvider_androidKt$ObserveState$3$1RememberedValue = new androidx.compose.material3.TouchExplorationStateProvider_androidKt$ObserveState$3$1(lifecycle, function1, function0);
                composerStartRestartGroup.updateRememberedValue(touchExplorationStateProvider_androidKt$ObserveState$3$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.DisposableEffect(lifecycle, (kotlin.jvm.functions.Function1<? super androidx.compose.runtime.DisposableEffectScope, ? extends androidx.compose.runtime.DisposableEffectResult>) touchExplorationStateProvider_androidKt$ObserveState$3$1RememberedValue, composerStartRestartGroup, i3 & 14);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        final kotlin.jvm.functions.Function1<? super androidx.lifecycle.Lifecycle.Event, kotlin.Unit> function2 = function1;
        final kotlin.jvm.functions.Function0<kotlin.Unit> function3 = function0;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TouchExplorationStateProvider_androidKt.ObserveState.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i6) {
                    androidx.compose.material3.TouchExplorationStateProvider_androidKt.ObserveState(lifecycle, function2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
