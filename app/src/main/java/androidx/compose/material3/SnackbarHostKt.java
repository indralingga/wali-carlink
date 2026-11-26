package androidx.compose.material3;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a:\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\fH\u0003¢\u0006\u0002\u0010\r\u001a:\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\b\u001a\u00020\t2\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\u0012\u001a9\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bH\u0003¢\u0006\u0002\u0010\u001c\u001a)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010\u001e\u001a\u001e\u0010\u001f\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010$H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000*b\b\u0002\u0010%\"-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\f2-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\f¨\u0006("}, d2 = {"SnackbarFadeInMillis", "", "SnackbarFadeOutMillis", "SnackbarInBetweenDelayMillis", "FadeInFadeOutWithScale", "", "current", "Landroidx/compose/material3/SnackbarData;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/material3/SnackbarData;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SnackbarHost", "hostState", "Landroidx/compose/material3/SnackbarHostState;", "snackbar", "(Landroidx/compose/material3/SnackbarHostState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "animatedOpacity", "Landroidx/compose/runtime/State;", "", "animation", "Landroidx/compose/animation/core/AnimationSpec;", "visible", "", "onAnimationFinish", "Lkotlin/Function0;", "(Landroidx/compose/animation/core/AnimationSpec;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animatedScale", "(Landroidx/compose/animation/core/AnimationSpec;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "toMillis", "", "Landroidx/compose/material3/SnackbarDuration;", "hasAction", "accessibilityManager", "Landroidx/compose/ui/platform/AccessibilityManager;", "FadeInFadeOutTransition", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SnackbarHostKt {
    private static final int SnackbarFadeInMillis = 150;
    private static final int SnackbarFadeOutMillis = 75;
    private static final int SnackbarInBetweenDelayMillis = 0;

    /* JADX INFO: compiled from: SnackbarHost.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.compose.material3.SnackbarDuration.values().length];
            try {
                iArr[androidx.compose.material3.SnackbarDuration.Indefinite.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.material3.SnackbarDuration.Long.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.material3.SnackbarDuration.Short.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void SnackbarHost(final androidx.compose.material3.SnackbarHostState snackbarHostState, androidx.compose.ui.Modifier modifier, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SnackbarData, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(464178177);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(SnackbarHost)226@9442L7,227@9490L320,227@9454L356,237@9815L134:SnackbarHost.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(snackbarHostState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                modifier = androidx.compose.ui.Modifier.INSTANCE;
            }
            if (i5 != 0) {
                function3 = androidx.compose.material3.ComposableSingletons$SnackbarHostKt.INSTANCE.m1498getLambda1$material3_release();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(464178177, i3, -1, "androidx.compose.material3.SnackbarHost (SnackbarHost.kt:224)");
            }
            androidx.compose.material3.SnackbarData currentSnackbarData = snackbarHostState.getCurrentSnackbarData();
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.platform.AccessibilityManager> localAccessibilityManager = androidx.compose.ui.platform.CompositionLocalsKt.getLocalAccessibilityManager();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume = composerStartRestartGroup.consume(localAccessibilityManager);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.ui.platform.AccessibilityManager accessibilityManager = (androidx.compose.ui.platform.AccessibilityManager) objConsume;
            composerStartRestartGroup.startReplaceableGroup(-1401194142);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SnackbarHost.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(currentSnackbarData) | composerStartRestartGroup.changedInstance(accessibilityManager);
            androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1 snackbarHostKt$SnackbarHost$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || snackbarHostKt$SnackbarHost$1$1RememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                snackbarHostKt$SnackbarHost$1$1RememberedValue = new androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1(currentSnackbarData, accessibilityManager, null);
                composerStartRestartGroup.updateRememberedValue(snackbarHostKt$SnackbarHost$1$1RememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(currentSnackbarData, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) snackbarHostKt$SnackbarHost$1$1RememberedValue, composerStartRestartGroup, 0);
            FadeInFadeOutWithScale(snackbarHostState.getCurrentSnackbarData(), modifier, function3, composerStartRestartGroup, (i3 & 112) | (i3 & 896), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        final androidx.compose.ui.Modifier modifier2 = modifier;
        final kotlin.jvm.functions.Function3<? super androidx.compose.material3.SnackbarData, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4 = function3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt.SnackbarHost.2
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
                    androidx.compose.material3.SnackbarHostKt.SnackbarHost(snackbarHostState, modifier2, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    public static final long toMillis(androidx.compose.material3.SnackbarDuration snackbarDuration, boolean z, androidx.compose.ui.platform.AccessibilityManager accessibilityManager) {
        long j;
        int i = androidx.compose.material3.SnackbarHostKt.WhenMappings.$EnumSwitchMapping$0[snackbarDuration.ordinal()];
        if (i == 1) {
            j = Long.MAX_VALUE;
        } else if (i == 2) {
            j = 10000;
        } else {
            if (i != 3) {
                throw new kotlin.NoWhenBranchMatchedException();
            }
            j = 4000;
        }
        long j2 = j;
        return accessibilityManager == null ? j2 : accessibilityManager.calculateRecommendedTimeoutMillis(j2, true, true, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cb A[LOOP:0: B:52:0x00c9->B:53:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x0109 A[LOOP:1: B:58:0x0107->B:59:0x0109, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x017a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0186  */
    /* JADX WARN: Code duplicated, block: B:66:0x018a  */
    /* JADX WARN: Code duplicated, block: B:69:0x01af  */
    /* JADX WARN: Code duplicated, block: B:71:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x0216 A[LOOP:2: B:73:0x0214->B:74:0x0216, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0265  */
    /* JADX WARN: Code duplicated, block: B:80:0x026e  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void FadeInFadeOutWithScale(final androidx.compose.material3.SnackbarData snackbarData, androidx.compose.ui.Modifier modifier, final kotlin.jvm.functions.Function3<? super androidx.compose.material3.SnackbarData, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        int i4;
        androidx.compose.ui.Modifier.Companion companion;
        java.lang.Object objRememberedValue;
        final androidx.compose.material3.FadeInFadeOutState fadeInFadeOutState;
        int currentCompositeKeyHash;
        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor;
        androidx.compose.runtime.Composer composerM3004constructorimpl;
        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash;
        java.util.List items;
        int size;
        int i5;
        java.util.List items2;
        java.util.ArrayList arrayList;
        int size2;
        int i6;
        final java.util.List mutableList;
        java.util.List listFastFilterNotNull;
        java.util.List items3;
        int size3;
        int i7;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final androidx.compose.material3.SnackbarData snackbarData2 = snackbarData;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1316639904);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(FadeInFadeOutWithScale)P(1,2)347@12740L48,405@15083L246:SnackbarHost.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(snackbarData2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i3 & 147) != 146 && composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.skipToGroupEnd();
                companion = modifier2;
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1316639904, i3, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:346)");
                }
                composerStartRestartGroup.startReplaceableGroup(-733279506);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SnackbarHost.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new androidx.compose.material3.FadeInFadeOutState();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                fadeInFadeOutState = (androidx.compose.material3.FadeInFadeOutState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(snackbarData2, fadeInFadeOutState.getCurrent())) {
                    fadeInFadeOutState.setCurrent(snackbarData2);
                    items2 = fadeInFadeOutState.getItems();
                    arrayList = new java.util.ArrayList(items2.size());
                    size2 = items2.size();
                    for (i6 = 0; i6 < size2; i6++) {
                        arrayList.add((androidx.compose.material3.SnackbarData) ((androidx.compose.material3.FadeInFadeOutAnimationItem) items2.get(i6)).getKey());
                    }
                    mutableList = kotlin.collections.CollectionsKt.toMutableList((java.util.Collection) arrayList);
                    if (!mutableList.contains(snackbarData2)) {
                        mutableList.add(snackbarData2);
                    }
                    fadeInFadeOutState.getItems().clear();
                    listFastFilterNotNull = androidx.compose.ui.util.ListUtilsKt.fastFilterNotNull(mutableList);
                    items3 = fadeInFadeOutState.getItems();
                    size3 = listFastFilterNotNull.size();
                    i7 = 0;
                    while (i7 < size3) {
                        final androidx.compose.material3.SnackbarData snackbarData3 = (androidx.compose.material3.SnackbarData) listFastFilterNotNull.get(i7);
                        items3.add(new androidx.compose.material3.FadeInFadeOutAnimationItem(snackbarData3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1654683077, true, new kotlin.jvm.functions.Function3<kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends kotlin.Unit>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends kotlin.Unit> function2, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke((kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>) function2, composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, androidx.compose.runtime.Composer composer2, int i9) {
                                int i10;
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C372@13899L289,365@13588L618,380@14235L292,395@14829L150,388@14544L504:SnackbarHost.kt#uh7d8r");
                                if ((i9 & 6) == 0) {
                                    i10 = i9 | (composer2.changedInstance(function2) ? 4 : 2);
                                } else {
                                    i10 = i9;
                                }
                                if ((i10 & 19) != 18 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1654683077, i10, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:357)");
                                    }
                                    boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(snackbarData3, snackbarData2);
                                    int i11 = zAreEqual ? 150 : 75;
                                    int i12 = (!zAreEqual || androidx.compose.ui.util.ListUtilsKt.fastFilterNotNull(mutableList).size() == 1) ? 0 : 75;
                                    androidx.compose.animation.core.TweenSpec tweenSpecTween = androidx.compose.animation.core.AnimationSpecKt.tween(i11, i12, androidx.compose.animation.core.EasingKt.getLinearEasing());
                                    composer2.startReplaceableGroup(870026295);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):SnackbarHost.kt#9igjgp");
                                    boolean zChanged = composer2.changed(snackbarData3) | composer2.changedInstance(fadeInFadeOutState);
                                    final androidx.compose.material3.SnackbarData snackbarData4 = snackbarData3;
                                    final androidx.compose.material3.FadeInFadeOutState<androidx.compose.material3.SnackbarData> fadeInFadeOutState2 = fadeInFadeOutState;
                                    java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                    if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1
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
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(snackbarData4, fadeInFadeOutState2.getCurrent())) {
                                                    return;
                                                }
                                                java.util.List<androidx.compose.material3.FadeInFadeOutAnimationItem<androidx.compose.material3.SnackbarData>> items4 = fadeInFadeOutState2.getItems();
                                                final androidx.compose.material3.SnackbarData snackbarData5 = snackbarData4;
                                                kotlin.collections.CollectionsKt.removeAll((java.util.List) items4, (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.material3.FadeInFadeOutAnimationItem<androidx.compose.material3.SnackbarData>, java.lang.Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1.1
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final java.lang.Boolean invoke(androidx.compose.material3.FadeInFadeOutAnimationItem<androidx.compose.material3.SnackbarData> fadeInFadeOutAnimationItem) {
                                                        return java.lang.Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(fadeInFadeOutAnimationItem.getKey(), snackbarData5));
                                                    }
                                                });
                                                androidx.compose.runtime.RecomposeScope scope = fadeInFadeOutState2.getScope();
                                                if (scope != null) {
                                                    scope.invalidate();
                                                }
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue2);
                                    }
                                    composer2.endReplaceableGroup();
                                    androidx.compose.runtime.State stateAnimatedOpacity = androidx.compose.material3.SnackbarHostKt.animatedOpacity(tweenSpecTween, zAreEqual, (kotlin.jvm.functions.Function0) objRememberedValue2, composer2, 0, 0);
                                    androidx.compose.runtime.State stateAnimatedScale = androidx.compose.material3.SnackbarHostKt.animatedScale(androidx.compose.animation.core.AnimationSpecKt.tween(i11, i12, androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()), zAreEqual, composer2, 0);
                                    androidx.compose.ui.Modifier modifierM3635graphicsLayerAp8cVGQ$default = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m3635graphicsLayerAp8cVGQ$default(androidx.compose.ui.Modifier.INSTANCE, ((java.lang.Number) stateAnimatedScale.getValue()).floatValue(), ((java.lang.Number) stateAnimatedScale.getValue()).floatValue(), ((java.lang.Number) stateAnimatedOpacity.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
                                    composer2.startReplaceableGroup(870027225);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):SnackbarHost.kt#9igjgp");
                                    boolean zChanged2 = composer2.changed(snackbarData3);
                                    final androidx.compose.material3.SnackbarData snackbarData5 = snackbarData3;
                                    java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                    if (zChanged2 || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                invoke2(semanticsPropertyReceiver);
                                                return kotlin.Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                androidx.compose.ui.semantics.SemanticsPropertiesKt.m5138setLiveRegionhR3wRGc(semanticsPropertyReceiver, androidx.compose.ui.semantics.LiveRegionMode.INSTANCE.m5115getPolite0phEisY());
                                                final androidx.compose.material3.SnackbarData snackbarData6 = snackbarData5;
                                                androidx.compose.ui.semantics.SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1.1
                                                    {
                                                        super(0);
                                                    }

                                                    /* JADX WARN: Can't rename method to resolve collision */
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final java.lang.Boolean invoke() {
                                                        snackbarData6.dismiss();
                                                        return true;
                                                    }
                                                }, 1, null);
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue3);
                                    }
                                    composer2.endReplaceableGroup();
                                    androidx.compose.ui.Modifier modifierSemantics$default = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM3635graphicsLayerAp8cVGQ$default, false, (kotlin.jvm.functions.Function1) objRememberedValue3, 1, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierSemantics$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor2);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1581584569, "C400@15020L10:SnackbarHost.kt#uh7d8r");
                                    function2.invoke(composer2, java.lang.Integer.valueOf(i10 & 14));
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        })));
                        i7++;
                        snackbarData2 = snackbarData;
                    }
                }
                int i9 = (i3 >> 3) & 14;
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                int i10 = i9 >> 3;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i10 & 112) | (i10 & 14));
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companion);
                int i11 = ((((i9 << 3) & 112) << 9) & 7168) | 6;
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i11 >> 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1606178994, "C406@15121L21:SnackbarHost.kt#uh7d8r");
                fadeInFadeOutState.setScope(androidx.compose.runtime.ComposablesKt.getCurrentRecomposeScope(composerStartRestartGroup, 0));
                composerStartRestartGroup.startReplaceableGroup(-733277083);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
                items = fadeInFadeOutState.getItems();
                size = items.size();
                for (i5 = 0; i5 < size; i5++) {
                    androidx.compose.material3.FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (androidx.compose.material3.FadeInFadeOutAnimationItem) items.get(i5);
                    final androidx.compose.material3.SnackbarData snackbarData4 = (androidx.compose.material3.SnackbarData) fadeInFadeOutAnimationItem.component1();
                    kotlin.jvm.functions.Function3<kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3Component2 = fadeInFadeOutAnimationItem.component2();
                    composerStartRestartGroup.startMovableGroup(870027604, snackbarData4);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "409@15236L63");
                    function3Component2.invoke(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1135367807, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$2$1$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C410@15266L15:SnackbarHost.kt#uh7d8r");
                            if ((i12 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1135367807, i12, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:410)");
                            }
                            kotlin.jvm.functions.Function3<androidx.compose.material3.SnackbarData, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                            androidx.compose.material3.SnackbarData snackbarData5 = snackbarData4;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(snackbarData5);
                            function4.invoke(snackbarData5, composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endMovableGroup();
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier3 = companion;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt.FadeInFadeOutWithScale.3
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i12) {
                        androidx.compose.material3.SnackbarHostKt.FadeInFadeOutWithScale(snackbarData, modifier3, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i3 & 147) != 146) {
            if (i8 != 0) {
                companion = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1316639904, i3, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:346)");
            }
            composerStartRestartGroup.startReplaceableGroup(-733279506);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SnackbarHost.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new androidx.compose.material3.FadeInFadeOutState();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            fadeInFadeOutState = (androidx.compose.material3.FadeInFadeOutState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(snackbarData2, fadeInFadeOutState.getCurrent())) {
                fadeInFadeOutState.setCurrent(snackbarData2);
                items2 = fadeInFadeOutState.getItems();
                arrayList = new java.util.ArrayList(items2.size());
                size2 = items2.size();
                while (i6 < size2) {
                    arrayList.add((androidx.compose.material3.SnackbarData) ((androidx.compose.material3.FadeInFadeOutAnimationItem) items2.get(i6)).getKey());
                }
                mutableList = kotlin.collections.CollectionsKt.toMutableList((java.util.Collection) arrayList);
                if (!mutableList.contains(snackbarData2)) {
                    mutableList.add(snackbarData2);
                }
                fadeInFadeOutState.getItems().clear();
                listFastFilterNotNull = androidx.compose.ui.util.ListUtilsKt.fastFilterNotNull(mutableList);
                items3 = fadeInFadeOutState.getItems();
                size3 = listFastFilterNotNull.size();
                i7 = 0;
                while (i7 < size3) {
                    final androidx.compose.material3.SnackbarData snackbarData5 = (androidx.compose.material3.SnackbarData) listFastFilterNotNull.get(i7);
                    items3.add(new androidx.compose.material3.FadeInFadeOutAnimationItem(snackbarData5, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1654683077, true, new kotlin.jvm.functions.Function3<kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends kotlin.Unit>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends kotlin.Unit> function2, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke((kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>) function2, composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, androidx.compose.runtime.Composer composer2, int i12) {
                            int i13;
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C372@13899L289,365@13588L618,380@14235L292,395@14829L150,388@14544L504:SnackbarHost.kt#uh7d8r");
                            if ((i12 & 6) == 0) {
                                i13 = i12 | (composer2.changedInstance(function2) ? 4 : 2);
                            } else {
                                i13 = i12;
                            }
                            if ((i13 & 19) != 18 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1654683077, i13, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:357)");
                                }
                                boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(snackbarData5, snackbarData2);
                                int i14 = zAreEqual ? 150 : 75;
                                int i15 = (!zAreEqual || androidx.compose.ui.util.ListUtilsKt.fastFilterNotNull(mutableList).size() == 1) ? 0 : 75;
                                androidx.compose.animation.core.TweenSpec tweenSpecTween = androidx.compose.animation.core.AnimationSpecKt.tween(i14, i15, androidx.compose.animation.core.EasingKt.getLinearEasing());
                                composer2.startReplaceableGroup(870026295);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):SnackbarHost.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData5) | composer2.changedInstance(fadeInFadeOutState);
                                final androidx.compose.material3.SnackbarData snackbarData6 = snackbarData5;
                                final androidx.compose.material3.FadeInFadeOutState<androidx.compose.material3.SnackbarData> fadeInFadeOutState2 = fadeInFadeOutState;
                                java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1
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
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(snackbarData6, fadeInFadeOutState2.getCurrent())) {
                                                return;
                                            }
                                            java.util.List<androidx.compose.material3.FadeInFadeOutAnimationItem<androidx.compose.material3.SnackbarData>> items4 = fadeInFadeOutState2.getItems();
                                            final androidx.compose.material3.SnackbarData snackbarData7 = snackbarData6;
                                            kotlin.collections.CollectionsKt.removeAll((java.util.List) items4, (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.material3.FadeInFadeOutAnimationItem<androidx.compose.material3.SnackbarData>, java.lang.Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1.1
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final java.lang.Boolean invoke(androidx.compose.material3.FadeInFadeOutAnimationItem<androidx.compose.material3.SnackbarData> fadeInFadeOutAnimationItem2) {
                                                    return java.lang.Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(fadeInFadeOutAnimationItem2.getKey(), snackbarData7));
                                                }
                                            });
                                            androidx.compose.runtime.RecomposeScope scope = fadeInFadeOutState2.getScope();
                                            if (scope != null) {
                                                scope.invalidate();
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.runtime.State stateAnimatedOpacity = androidx.compose.material3.SnackbarHostKt.animatedOpacity(tweenSpecTween, zAreEqual, (kotlin.jvm.functions.Function0) objRememberedValue2, composer2, 0, 0);
                                androidx.compose.runtime.State stateAnimatedScale = androidx.compose.material3.SnackbarHostKt.animatedScale(androidx.compose.animation.core.AnimationSpecKt.tween(i14, i15, androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()), zAreEqual, composer2, 0);
                                androidx.compose.ui.Modifier modifierM3635graphicsLayerAp8cVGQ$default = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m3635graphicsLayerAp8cVGQ$default(androidx.compose.ui.Modifier.INSTANCE, ((java.lang.Number) stateAnimatedScale.getValue()).floatValue(), ((java.lang.Number) stateAnimatedScale.getValue()).floatValue(), ((java.lang.Number) stateAnimatedOpacity.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
                                composer2.startReplaceableGroup(870027225);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):SnackbarHost.kt#9igjgp");
                                boolean zChanged2 = composer2.changed(snackbarData5);
                                final androidx.compose.material3.SnackbarData snackbarData7 = snackbarData5;
                                java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                if (zChanged2 || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            invoke2(semanticsPropertyReceiver);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            androidx.compose.ui.semantics.SemanticsPropertiesKt.m5138setLiveRegionhR3wRGc(semanticsPropertyReceiver, androidx.compose.ui.semantics.LiveRegionMode.INSTANCE.m5115getPolite0phEisY());
                                            final androidx.compose.material3.SnackbarData snackbarData8 = snackbarData7;
                                            androidx.compose.ui.semantics.SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1.1
                                                {
                                                    super(0);
                                                }

                                                /* JADX WARN: Can't rename method to resolve collision */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final java.lang.Boolean invoke() {
                                                    snackbarData8.dismiss();
                                                    return true;
                                                }
                                            }, 1, null);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierSemantics$default = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM3635graphicsLayerAp8cVGQ$default, false, (kotlin.jvm.functions.Function1) objRememberedValue3, 1, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierSemantics$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1581584569, "C400@15020L10:SnackbarHost.kt#uh7d8r");
                                function2.invoke(composer2, java.lang.Integer.valueOf(i13 & 14));
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    })));
                    i7++;
                    snackbarData2 = snackbarData;
                }
            }
            int i12 = (i3 >> 3) & 14;
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            int i13 = i12 >> 3;
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i13 & 112) | (i13 & 14));
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companion);
            int i14 = ((((i12 << 3) & 112) << 9) & 7168) | 6;
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3004constructorimpl.getInserting()) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i14 >> 3) & 112));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1606178994, "C406@15121L21:SnackbarHost.kt#uh7d8r");
            fadeInFadeOutState.setScope(androidx.compose.runtime.ComposablesKt.getCurrentRecomposeScope(composerStartRestartGroup, 0));
            composerStartRestartGroup.startReplaceableGroup(-733277083);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
            items = fadeInFadeOutState.getItems();
            size = items.size();
            while (i5 < size) {
                androidx.compose.material3.FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem2 = (androidx.compose.material3.FadeInFadeOutAnimationItem) items.get(i5);
                final androidx.compose.material3.SnackbarData snackbarData6 = (androidx.compose.material3.SnackbarData) fadeInFadeOutAnimationItem2.component1();
                kotlin.jvm.functions.Function3<kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3Component3 = fadeInFadeOutAnimationItem2.component2();
                composerStartRestartGroup.startMovableGroup(870027604, snackbarData6);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "409@15236L63");
                function3Component3.invoke(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1135367807, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$2$1$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C410@15266L15:SnackbarHost.kt#uh7d8r");
                        if ((i15 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1135367807, i15, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:410)");
                        }
                        kotlin.jvm.functions.Function3<androidx.compose.material3.SnackbarData, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                        androidx.compose.material3.SnackbarData snackbarData7 = snackbarData6;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(snackbarData7);
                        function4.invoke(snackbarData7, composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composerStartRestartGroup, 6);
                composerStartRestartGroup.endMovableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            if (i8 != 0) {
                companion = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1316639904, i3, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:346)");
            }
            composerStartRestartGroup.startReplaceableGroup(-733279506);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):SnackbarHost.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new androidx.compose.material3.FadeInFadeOutState();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            fadeInFadeOutState = (androidx.compose.material3.FadeInFadeOutState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(snackbarData2, fadeInFadeOutState.getCurrent())) {
                fadeInFadeOutState.setCurrent(snackbarData2);
                items2 = fadeInFadeOutState.getItems();
                arrayList = new java.util.ArrayList(items2.size());
                size2 = items2.size();
                while (i6 < size2) {
                    arrayList.add((androidx.compose.material3.SnackbarData) ((androidx.compose.material3.FadeInFadeOutAnimationItem) items2.get(i6)).getKey());
                }
                mutableList = kotlin.collections.CollectionsKt.toMutableList((java.util.Collection) arrayList);
                if (!mutableList.contains(snackbarData2)) {
                    mutableList.add(snackbarData2);
                }
                fadeInFadeOutState.getItems().clear();
                listFastFilterNotNull = androidx.compose.ui.util.ListUtilsKt.fastFilterNotNull(mutableList);
                items3 = fadeInFadeOutState.getItems();
                size3 = listFastFilterNotNull.size();
                i7 = 0;
                while (i7 < size3) {
                    final androidx.compose.material3.SnackbarData snackbarData7 = (androidx.compose.material3.SnackbarData) listFastFilterNotNull.get(i7);
                    items3.add(new androidx.compose.material3.FadeInFadeOutAnimationItem(snackbarData7, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1654683077, true, new kotlin.jvm.functions.Function3<kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends kotlin.Unit>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends kotlin.Unit> function2, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke((kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>) function2, composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, androidx.compose.runtime.Composer composer2, int i15) {
                            int i16;
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C372@13899L289,365@13588L618,380@14235L292,395@14829L150,388@14544L504:SnackbarHost.kt#uh7d8r");
                            if ((i15 & 6) == 0) {
                                i16 = i15 | (composer2.changedInstance(function2) ? 4 : 2);
                            } else {
                                i16 = i15;
                            }
                            if ((i16 & 19) != 18 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1654683077, i16, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:357)");
                                }
                                boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(snackbarData7, snackbarData2);
                                int i17 = zAreEqual ? 150 : 75;
                                int i18 = (!zAreEqual || androidx.compose.ui.util.ListUtilsKt.fastFilterNotNull(mutableList).size() == 1) ? 0 : 75;
                                androidx.compose.animation.core.TweenSpec tweenSpecTween = androidx.compose.animation.core.AnimationSpecKt.tween(i17, i18, androidx.compose.animation.core.EasingKt.getLinearEasing());
                                composer2.startReplaceableGroup(870026295);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):SnackbarHost.kt#9igjgp");
                                boolean zChanged = composer2.changed(snackbarData7) | composer2.changedInstance(fadeInFadeOutState);
                                final androidx.compose.material3.SnackbarData snackbarData8 = snackbarData7;
                                final androidx.compose.material3.FadeInFadeOutState<androidx.compose.material3.SnackbarData> fadeInFadeOutState2 = fadeInFadeOutState;
                                java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1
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
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(snackbarData8, fadeInFadeOutState2.getCurrent())) {
                                                return;
                                            }
                                            java.util.List<androidx.compose.material3.FadeInFadeOutAnimationItem<androidx.compose.material3.SnackbarData>> items4 = fadeInFadeOutState2.getItems();
                                            final androidx.compose.material3.SnackbarData snackbarData9 = snackbarData8;
                                            kotlin.collections.CollectionsKt.removeAll((java.util.List) items4, (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.material3.FadeInFadeOutAnimationItem<androidx.compose.material3.SnackbarData>, java.lang.Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1.1
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public final java.lang.Boolean invoke(androidx.compose.material3.FadeInFadeOutAnimationItem<androidx.compose.material3.SnackbarData> fadeInFadeOutAnimationItem3) {
                                                    return java.lang.Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(fadeInFadeOutAnimationItem3.getKey(), snackbarData9));
                                                }
                                            });
                                            androidx.compose.runtime.RecomposeScope scope = fadeInFadeOutState2.getScope();
                                            if (scope != null) {
                                                scope.invalidate();
                                            }
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.runtime.State stateAnimatedOpacity = androidx.compose.material3.SnackbarHostKt.animatedOpacity(tweenSpecTween, zAreEqual, (kotlin.jvm.functions.Function0) objRememberedValue2, composer2, 0, 0);
                                androidx.compose.runtime.State stateAnimatedScale = androidx.compose.material3.SnackbarHostKt.animatedScale(androidx.compose.animation.core.AnimationSpecKt.tween(i17, i18, androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()), zAreEqual, composer2, 0);
                                androidx.compose.ui.Modifier modifierM3635graphicsLayerAp8cVGQ$default = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m3635graphicsLayerAp8cVGQ$default(androidx.compose.ui.Modifier.INSTANCE, ((java.lang.Number) stateAnimatedScale.getValue()).floatValue(), ((java.lang.Number) stateAnimatedScale.getValue()).floatValue(), ((java.lang.Number) stateAnimatedOpacity.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
                                composer2.startReplaceableGroup(870027225);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):SnackbarHost.kt#9igjgp");
                                boolean zChanged2 = composer2.changed(snackbarData7);
                                final androidx.compose.material3.SnackbarData snackbarData9 = snackbarData7;
                                java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                if (zChanged2 || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            invoke2(semanticsPropertyReceiver);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            androidx.compose.ui.semantics.SemanticsPropertiesKt.m5138setLiveRegionhR3wRGc(semanticsPropertyReceiver, androidx.compose.ui.semantics.LiveRegionMode.INSTANCE.m5115getPolite0phEisY());
                                            final androidx.compose.material3.SnackbarData snackbarData10 = snackbarData9;
                                            androidx.compose.ui.semantics.SemanticsPropertiesKt.dismiss$default(semanticsPropertyReceiver, null, new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1.1
                                                {
                                                    super(0);
                                                }

                                                /* JADX WARN: Can't rename method to resolve collision */
                                                @Override // kotlin.jvm.functions.Function0
                                                public final java.lang.Boolean invoke() {
                                                    snackbarData10.dismiss();
                                                    return true;
                                                }
                                            }, 1, null);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierSemantics$default = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(modifierM3635graphicsLayerAp8cVGQ$default, false, (kotlin.jvm.functions.Function1) objRememberedValue3, 1, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierSemantics$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1581584569, "C400@15020L10:SnackbarHost.kt#uh7d8r");
                                function2.invoke(composer2, java.lang.Integer.valueOf(i16 & 14));
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    })));
                    i7++;
                    snackbarData2 = snackbarData;
                }
            }
            int i15 = (i3 >> 3) & 14;
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            int i16 = i15 >> 3;
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i16 & 112) | (i16 & 14));
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companion);
            int i17 = ((((i15 << 3) & 112) << 9) & 7168) | 6;
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3004constructorimpl.getInserting()) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i17 >> 3) & 112));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1606178994, "C406@15121L21:SnackbarHost.kt#uh7d8r");
            fadeInFadeOutState.setScope(androidx.compose.runtime.ComposablesKt.getCurrentRecomposeScope(composerStartRestartGroup, 0));
            composerStartRestartGroup.startReplaceableGroup(-733277083);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
            items = fadeInFadeOutState.getItems();
            size = items.size();
            while (i5 < size) {
                androidx.compose.material3.FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem3 = (androidx.compose.material3.FadeInFadeOutAnimationItem) items.get(i5);
                final androidx.compose.material3.SnackbarData snackbarData8 = (androidx.compose.material3.SnackbarData) fadeInFadeOutAnimationItem3.component1();
                kotlin.jvm.functions.Function3<kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3Component4 = fadeInFadeOutAnimationItem3.component2();
                composerStartRestartGroup.startMovableGroup(870027604, snackbarData8);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "409@15236L63");
                function3Component4.invoke(androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1135367807, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$2$1$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C410@15266L15:SnackbarHost.kt#uh7d8r");
                        if ((i18 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1135367807, i18, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:410)");
                        }
                        kotlin.jvm.functions.Function3<androidx.compose.material3.SnackbarData, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                        androidx.compose.material3.SnackbarData snackbarData9 = snackbarData8;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(snackbarData9);
                        function4.invoke(snackbarData9, composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), composerStartRestartGroup, 6);
                composerStartRestartGroup.endMovableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier4 = companion;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt.FadeInFadeOutWithScale.3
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                    androidx.compose.material3.SnackbarHostKt.FadeInFadeOutWithScale(snackbarData, modifier4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.State<java.lang.Float> animatedOpacity(androidx.compose.animation.core.AnimationSpec<java.lang.Float> animationSpec, boolean z, kotlin.jvm.functions.Function0<kotlin.Unit> function0, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1431889134);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(animatedOpacity)P(!1,2)437@15977L49,438@16055L145,438@16031L169:SnackbarHost.kt#uh7d8r");
        if ((i2 & 4) != 0) {
            function0 = new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.SnackbarHostKt.animatedOpacity.1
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
        kotlin.jvm.functions.Function0<kotlin.Unit> function1 = function0;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1431889134, i, -1, "androidx.compose.material3.animatedOpacity (SnackbarHost.kt:436)");
        }
        composer.startReplaceableGroup(1730440772);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):SnackbarHost.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = androidx.compose.animation.core.AnimatableKt.Animatable$default(!z ? 1.0f : 0.0f, 0.0f, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.animation.core.Animatable animatable = (androidx.compose.animation.core.Animatable) objRememberedValue;
        composer.endReplaceableGroup();
        java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(z);
        composer.startReplaceableGroup(1730440850);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):SnackbarHost.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(animatable) | ((((i & 112) ^ 48) > 32 && composer.changed(z)) || (i & 48) == 32) | composer.changedInstance(animationSpec) | ((((i & 896) ^ 384) > 256 && composer.changed(function1)) || (i & 384) == 256);
        java.lang.Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = (kotlin.jvm.functions.Function2) new androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1(animatable, z, animationSpec, function1, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(boolValueOf, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) objRememberedValue2, composer, (i >> 3) & 14);
        androidx.compose.runtime.State<java.lang.Float> stateAsState = animatable.asState();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateAsState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.State<java.lang.Float> animatedScale(androidx.compose.animation.core.AnimationSpec<java.lang.Float> animationSpec, boolean z, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(1966809761);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(animatedScale)450@16352L51,451@16432L119,451@16408L143:SnackbarHost.kt#uh7d8r");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1966809761, i, -1, "androidx.compose.material3.animatedScale (SnackbarHost.kt:449)");
        }
        composer.startReplaceableGroup(-92311588);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):SnackbarHost.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = androidx.compose.animation.core.AnimatableKt.Animatable$default(!z ? 1.0f : 0.8f, 0.0f, 2, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.animation.core.Animatable animatable = (androidx.compose.animation.core.Animatable) objRememberedValue;
        composer.endReplaceableGroup();
        java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(z);
        composer.startReplaceableGroup(-92311508);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):SnackbarHost.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(animatable) | ((((i & 112) ^ 48) > 32 && composer.changed(z)) || (i & 48) == 32) | composer.changedInstance(animationSpec);
        java.lang.Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = (kotlin.jvm.functions.Function2) new androidx.compose.material3.SnackbarHostKt$animatedScale$1$1(animatable, z, animationSpec, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(boolValueOf, (kotlin.jvm.functions.Function2<? super kotlinx.coroutines.CoroutineScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>) objRememberedValue2, composer, (i >> 3) & 14);
        androidx.compose.runtime.State<java.lang.Float> stateAsState = animatable.asState();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateAsState;
    }
}
