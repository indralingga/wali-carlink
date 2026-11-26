package androidx.compose.ui.viewinterop;

/* JADX INFO: compiled from: AndroidView.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ay\u0010\u0007\u001a\u00020\u0003\"\b\b\u0000\u0010\b*\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\b0\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00030\u00012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00030\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001aK\u0010\u0007\u001a\u00020\u0003\"\b\b\u0000\u0010\b*\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\b0\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00030\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\"\b\b\u0000\u0010\b*\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\b0\u0001H\u0003¢\u0006\u0002\u0010\u0015\u001a\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\b0\u0017\"\b\b\u0000\u0010\b*\u00020\u0002*\u00020\u0014H\u0002\u001a^\u0010\u0018\u001a\u00020\u0003\"\b\b\u0000\u0010\b*\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00140\u00192\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'\"\"\u0010\u0000\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"NoOpUpdate", "Lkotlin/Function1;", "Landroid/view/View;", "", "Lkotlin/ExtensionFunctionType;", "getNoOpUpdate", "()Lkotlin/jvm/functions/Function1;", "AndroidView", "T", "factory", "Landroid/content/Context;", "modifier", "Landroidx/compose/ui/Modifier;", "onReset", "onRelease", "update", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "createAndroidViewNodeFactory", "Lkotlin/Function0;", "Landroidx/compose/ui/node/LayoutNode;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "requireViewFactoryHolder", "Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "updateViewHolderParams", "Landroidx/compose/runtime/Updater;", "compositeKeyHash", "", "density", "Landroidx/compose/ui/unit/Density;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "savedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "compositionLocalMap", "Landroidx/compose/runtime/CompositionLocalMap;", "updateViewHolderParams-6NefGtU", "(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;ILandroidx/compose/ui/unit/Density;Landroidx/lifecycle/LifecycleOwner;Landroidx/savedstate/SavedStateRegistryOwner;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/runtime/CompositionLocalMap;)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidView_androidKt {
    private static final kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> NoOpUpdate = new kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$NoOpUpdate$1
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(android.view.View view) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.View view) {
            invoke2(view);
            return kotlin.Unit.INSTANCE;
        }
    };

    public static final kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> getNoOpUpdate() {
        return NoOpUpdate;
    }

    public static final <T extends android.view.View> void AndroidView(final kotlin.jvm.functions.Function1<? super android.content.Context, ? extends T> function1, androidx.compose.ui.Modifier modifier, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function2, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1783766393);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(AndroidView)107@5478L130:AndroidView.android.kt#z33iqn");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if ((i3 & 731) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                modifier = androidx.compose.ui.Modifier.INSTANCE;
            }
            if (i5 != 0) {
                function2 = NoOpUpdate;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1783766393, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:106)");
            }
            AndroidView(function1, modifier, null, NoOpUpdate, function2, composerStartRestartGroup, (i3 & 14) | 3072 | (i3 & 112) | ((i3 << 6) & 57344), 4);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        final androidx.compose.ui.Modifier modifier2 = modifier;
        final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function3 = function2;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.1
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
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x0138  */
    /* JADX WARN: Code duplicated, block: B:80:0x015c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0168  */
    /* JADX WARN: Code duplicated, block: B:84:0x0173  */
    /* JADX WARN: Code duplicated, block: B:86:0x019d  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0200  */
    /* JADX WARN: Code duplicated, block: B:99:0x020b  */
    public static final <T extends android.view.View> void AndroidView(final kotlin.jvm.functions.Function1<? super android.content.Context, ? extends T> function1, androidx.compose.ui.Modifier modifier, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function2, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function3, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function4, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        int i4;
        kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function5;
        int i5;
        int i6;
        kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function6;
        int i7;
        int i8;
        kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function7;
        int i9;
        androidx.compose.ui.Modifier.Companion companion;
        int currentCompositeKeyHash;
        androidx.compose.ui.Modifier modifierMaterializeModifier;
        androidx.compose.ui.unit.Density density;
        androidx.compose.ui.unit.LayoutDirection layoutDirection;
        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap;
        androidx.lifecycle.LifecycleOwner lifecycleOwner;
        androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner;
        final kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode> function0CreateAndroidViewNodeFactory;
        final kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode> function0CreateAndroidViewNodeFactory2;
        final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function8;
        final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function9;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-180024211);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(AndroidView)P(!2,3)211@11894L23,213@12018L7,214@12073L7,221@12529L7,222@12600L7:AndroidView.android.kt#z33iqn");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 112) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 896) == 0) {
                    function5 = function2;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 7168) == 0) {
                        function6 = function3;
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((57344 & i) == 0) {
                            function7 = function4;
                            if (composerStartRestartGroup.changedInstance(function7)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((46811 & i3) == 9362 || !composerStartRestartGroup.getSkipping()) {
                            if (i10 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i4 != 0) {
                                function5 = null;
                            }
                            if (i6 != 0) {
                                function6 = NoOpUpdate;
                            }
                            if (i8 != 0) {
                                function7 = NoOpUpdate;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                            }
                            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                            modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume = composerStartRestartGroup.consume(localDensity);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            density = (androidx.compose.ui.unit.Density) objConsume;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume2 = composerStartRestartGroup.consume(localLayoutDirection);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume2;
                            currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume3 = composerStartRestartGroup.consume(localLifecycleOwner);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume3;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume4 = composerStartRestartGroup.consume(localSavedStateRegistryOwner);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume4;
                            if (function5 != null) {
                                composerStartRestartGroup.startReplaceableGroup(-88753355);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                                function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                                composerStartRestartGroup.startReplaceableGroup(1405779621);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startReusableNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                        @Override // kotlin.jvm.functions.Function0
                                        public final androidx.compose.ui.node.LayoutNode invoke() {
                                            return function0CreateAndroidViewNodeFactory2.invoke();
                                        }
                                    });
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                                m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function10) {
                                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function10);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function10) {
                                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function10);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function10) {
                                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function10);
                                    }
                                });
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                composerStartRestartGroup.startReplaceableGroup(-88752490);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                                function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                                composerStartRestartGroup.startReplaceableGroup(1886828752);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composerStartRestartGroup.startNode();
                                if (composerStartRestartGroup.getInserting()) {
                                    composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                        {
                                            super(0);
                                        }

                                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                        @Override // kotlin.jvm.functions.Function0
                                        public final androidx.compose.ui.node.LayoutNode invoke() {
                                            return function0CreateAndroidViewNodeFactory.invoke();
                                        }
                                    });
                                } else {
                                    composerStartRestartGroup.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                                m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl2, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function10) {
                                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function10);
                                    }
                                });
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function10) {
                                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function10);
                                    }
                                });
                                composerStartRestartGroup.endNode();
                                composerStartRestartGroup.endReplaceableGroup();
                                composerStartRestartGroup.endReplaceableGroup();
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            companion = modifier2;
                        }
                        function8 = function5;
                        function9 = function7;
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final androidx.compose.ui.Modifier modifier3 = companion;
                            final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function10 = function6;
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier3, function8, function10, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    function7 = function4;
                    if ((46811 & i3) == 9362) {
                        if (i10 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        }
                        if (i6 != 0) {
                            function6 = NoOpUpdate;
                        }
                        if (i8 != 0) {
                            function7 = NoOpUpdate;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                        }
                        currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume5 = composerStartRestartGroup.consume(localDensity2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume5;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume6 = composerStartRestartGroup.consume(localLayoutDirection2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume6;
                        currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume7 = composerStartRestartGroup.consume(localLifecycleOwner2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume7;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume8 = composerStartRestartGroup.consume(localSavedStateRegistryOwner2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume8;
                        if (function5 != null) {
                            composerStartRestartGroup.startReplaceableGroup(-88753355);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                            function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory2.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl3, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function11);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function11);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function11);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-88752490);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                            function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1886828752);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl4, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function11);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function11);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    } else {
                        if (i10 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        }
                        if (i6 != 0) {
                            function6 = NoOpUpdate;
                        }
                        if (i8 != 0) {
                            function7 = NoOpUpdate;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                        }
                        currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume9 = composerStartRestartGroup.consume(localDensity3);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume9;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume10 = composerStartRestartGroup.consume(localLayoutDirection3);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume10;
                        currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11 = composerStartRestartGroup.consume(localLifecycleOwner3);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume11;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume12 = composerStartRestartGroup.consume(localSavedStateRegistryOwner3);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume12;
                        if (function5 != null) {
                            composerStartRestartGroup.startReplaceableGroup(-88753355);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                            function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory2.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl5 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl5, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function11);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function11);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl5, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function11);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-88752490);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                            function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1886828752);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl6 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl6, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function11);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl6, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function11);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                    function8 = function5;
                    function9 = function7;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier4 = companion;
                        final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function11 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier4, function8, function11, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 3072;
                function6 = function3;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((57344 & i) == 0) {
                        function7 = function4;
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((46811 & i3) == 9362) {
                        if (i10 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        }
                        if (i6 != 0) {
                            function6 = NoOpUpdate;
                        }
                        if (i8 != 0) {
                            function7 = NoOpUpdate;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                        }
                        currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume13 = composerStartRestartGroup.consume(localDensity4);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume13;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume14 = composerStartRestartGroup.consume(localLayoutDirection4);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume14;
                        currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume15 = composerStartRestartGroup.consume(localLifecycleOwner4);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume15;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume16 = composerStartRestartGroup.consume(localSavedStateRegistryOwner4);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume16;
                        if (function5 != null) {
                            composerStartRestartGroup.startReplaceableGroup(-88753355);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                            function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory2.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl7 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl7, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function12);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function12);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl7, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function12);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-88752490);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                            function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1886828752);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl8 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl8, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function12);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl8, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function12);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    } else {
                        if (i10 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        }
                        if (i6 != 0) {
                            function6 = NoOpUpdate;
                        }
                        if (i8 != 0) {
                            function7 = NoOpUpdate;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                        }
                        currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume17 = composerStartRestartGroup.consume(localDensity5);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume17;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume18 = composerStartRestartGroup.consume(localLayoutDirection5);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume18;
                        currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume19 = composerStartRestartGroup.consume(localLifecycleOwner5);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume19;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume110 = composerStartRestartGroup.consume(localSavedStateRegistryOwner5);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume110;
                        if (function5 != null) {
                            composerStartRestartGroup.startReplaceableGroup(-88753355);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                            function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory2.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl9 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl9, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function12);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function12);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl9, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function12);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-88752490);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                            function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1886828752);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl10 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl10, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function12);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl10, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function12);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                    function8 = function5;
                    function9 = function7;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier5 = companion;
                        final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function12 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier5, function8, function12, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function7 = function4;
                if ((46811 & i3) == 9362) {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111 = composerStartRestartGroup.consume(localDensity6);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume111;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume112 = composerStartRestartGroup.consume(localLayoutDirection6);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume112;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume113 = composerStartRestartGroup.consume(localLifecycleOwner6);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume113;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume114 = composerStartRestartGroup.consume(localSavedStateRegistryOwner6);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume114;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl11 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function13);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function13);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function13);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl12 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl12, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function13);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl12, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function13);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume115 = composerStartRestartGroup.consume(localDensity7);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume115;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume116 = composerStartRestartGroup.consume(localLayoutDirection7);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume116;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume117 = composerStartRestartGroup.consume(localLifecycleOwner7);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume117;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume118 = composerStartRestartGroup.consume(localSavedStateRegistryOwner7);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume118;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl13 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl13, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function13);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function13);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl13, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function13);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl14 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl14, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function13);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl14, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function13);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier6 = companion;
                    final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function13 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier6, function8, function13, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            function5 = function2;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 7168) == 0) {
                    function6 = function3;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((57344 & i) == 0) {
                        function7 = function4;
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((46811 & i3) == 9362) {
                        if (i10 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        }
                        if (i6 != 0) {
                            function6 = NoOpUpdate;
                        }
                        if (i8 != 0) {
                            function7 = NoOpUpdate;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                        }
                        currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume119 = composerStartRestartGroup.consume(localDensity8);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume119;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1110 = composerStartRestartGroup.consume(localLayoutDirection8);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume1110;
                        currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111 = composerStartRestartGroup.consume(localLifecycleOwner8);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume1111;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1112 = composerStartRestartGroup.consume(localSavedStateRegistryOwner8);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume1112;
                        if (function5 != null) {
                            composerStartRestartGroup.startReplaceableGroup(-88753355);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                            function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory2.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl15 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl15, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function14);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function14);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl15, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function14);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-88752490);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                            function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1886828752);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl16 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl16, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function14);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl16, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function14);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    } else {
                        if (i10 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        }
                        if (i6 != 0) {
                            function6 = NoOpUpdate;
                        }
                        if (i8 != 0) {
                            function7 = NoOpUpdate;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                        }
                        currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1113 = composerStartRestartGroup.consume(localDensity9);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume1113;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1114 = composerStartRestartGroup.consume(localLayoutDirection9);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume1114;
                        currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1115 = composerStartRestartGroup.consume(localLifecycleOwner9);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume1115;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1116 = composerStartRestartGroup.consume(localSavedStateRegistryOwner9);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume1116;
                        if (function5 != null) {
                            composerStartRestartGroup.startReplaceableGroup(-88753355);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                            function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory2.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl17 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl17, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function14);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function14);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl17, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function14);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-88752490);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                            function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1886828752);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl18 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl18, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function14);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl18, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function14);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                    function8 = function5;
                    function9 = function7;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier7 = companion;
                        final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function14 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier7, function8, function14, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function7 = function4;
                if ((46811 & i3) == 9362) {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity10 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1117 = composerStartRestartGroup.consume(localDensity10);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume1117;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection10 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1118 = composerStartRestartGroup.consume(localLayoutDirection10);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume1118;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner10 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1119 = composerStartRestartGroup.consume(localLifecycleOwner10);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume1119;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner10 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11110 = composerStartRestartGroup.consume(localSavedStateRegistryOwner10);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume11110;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl19 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl19, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function15);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function15);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl19, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function15);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl110 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl110, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function15);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl110, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function15);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity11 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111 = composerStartRestartGroup.consume(localDensity11);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume11111;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11112 = composerStartRestartGroup.consume(localLayoutDirection11);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume11112;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11113 = composerStartRestartGroup.consume(localLifecycleOwner11);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume11113;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11114 = composerStartRestartGroup.consume(localSavedStateRegistryOwner11);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume11114;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl111 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function15);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function15);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function15);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl112 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl112, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function15);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl112, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function15);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier8 = companion;
                    final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function15 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier8, function8, function15, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            function6 = function3;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((57344 & i) == 0) {
                    function7 = function4;
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((46811 & i3) == 9362) {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity12 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11115 = composerStartRestartGroup.consume(localDensity12);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume11115;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection12 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11116 = composerStartRestartGroup.consume(localLayoutDirection12);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume11116;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner12 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11117 = composerStartRestartGroup.consume(localLifecycleOwner12);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume11117;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner12 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11118 = composerStartRestartGroup.consume(localSavedStateRegistryOwner12);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume11118;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl113 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl113, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function16);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function16);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl113, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function16);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl114 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl114, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function16);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl114, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function16);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity13 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11119 = composerStartRestartGroup.consume(localDensity13);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume11119;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection13 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111110 = composerStartRestartGroup.consume(localLayoutDirection13);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume111110;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner13 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111 = composerStartRestartGroup.consume(localLifecycleOwner13);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume111111;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner13 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111112 = composerStartRestartGroup.consume(localSavedStateRegistryOwner13);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume111112;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl115 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl115, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function16);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function16);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl115, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function16);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl116 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl116, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function16);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl116, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function16);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier9 = companion;
                    final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function16 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier9, function8, function16, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function7 = function4;
            if ((46811 & i3) == 9362) {
                if (i10 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    function5 = null;
                }
                if (i6 != 0) {
                    function6 = NoOpUpdate;
                }
                if (i8 != 0) {
                    function7 = NoOpUpdate;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                }
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111113 = composerStartRestartGroup.consume(localDensity14);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume111113;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111114 = composerStartRestartGroup.consume(localLayoutDirection14);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume111114;
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner14 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111115 = composerStartRestartGroup.consume(localLifecycleOwner14);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume111115;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner14 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111116 = composerStartRestartGroup.consume(localSavedStateRegistryOwner14);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume111116;
                if (function5 != null) {
                    composerStartRestartGroup.startReplaceableGroup(-88753355);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                    function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1405779621);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory2.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl117 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl117, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function17);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function17);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl117, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function17);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-88752490);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                    function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1886828752);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl118 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl118, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function17);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl118, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function17);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (i10 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    function5 = null;
                }
                if (i6 != 0) {
                    function6 = NoOpUpdate;
                }
                if (i8 != 0) {
                    function7 = NoOpUpdate;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                }
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity15 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111117 = composerStartRestartGroup.consume(localDensity15);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume111117;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection15 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111118 = composerStartRestartGroup.consume(localLayoutDirection15);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume111118;
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner15 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111119 = composerStartRestartGroup.consume(localLifecycleOwner15);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume111119;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner15 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111110 = composerStartRestartGroup.consume(localSavedStateRegistryOwner15);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume1111110;
                if (function5 != null) {
                    composerStartRestartGroup.startReplaceableGroup(-88753355);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                    function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1405779621);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory2.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl119 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl119, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function17);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function17);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl119, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function17);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-88752490);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                    function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1886828752);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl1110 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1110, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function17);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1110, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function17);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            function8 = function5;
            function9 = function7;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier10 = companion;
                final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function17 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier10, function8, function17, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 896) == 0) {
                function5 = function2;
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 7168) == 0) {
                    function6 = function3;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((57344 & i) == 0) {
                        function7 = function4;
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((46811 & i3) == 9362) {
                        if (i10 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        }
                        if (i6 != 0) {
                            function6 = NoOpUpdate;
                        }
                        if (i8 != 0) {
                            function7 = NoOpUpdate;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                        }
                        currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity16 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111111 = composerStartRestartGroup.consume(localDensity16);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume1111111;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection16 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111112 = composerStartRestartGroup.consume(localLayoutDirection16);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume1111112;
                        currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner16 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111113 = composerStartRestartGroup.consume(localLifecycleOwner16);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume1111113;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner16 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111114 = composerStartRestartGroup.consume(localSavedStateRegistryOwner16);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume1111114;
                        if (function5 != null) {
                            composerStartRestartGroup.startReplaceableGroup(-88753355);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                            function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory2.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl1111 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1111, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function18);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function18);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function18);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-88752490);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                            function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1886828752);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl1112 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1112, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function18);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1112, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function18);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    } else {
                        if (i10 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            function5 = null;
                        }
                        if (i6 != 0) {
                            function6 = NoOpUpdate;
                        }
                        if (i8 != 0) {
                            function7 = NoOpUpdate;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                        }
                        currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity17 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111115 = composerStartRestartGroup.consume(localDensity17);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume1111115;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection17 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111116 = composerStartRestartGroup.consume(localLayoutDirection17);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume1111116;
                        currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner17 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111117 = composerStartRestartGroup.consume(localLifecycleOwner17);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume1111117;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner17 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111118 = composerStartRestartGroup.consume(localSavedStateRegistryOwner17);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume1111118;
                        if (function5 != null) {
                            composerStartRestartGroup.startReplaceableGroup(-88753355);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                            function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1405779621);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory2.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl1113 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1113, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1113, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function18);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1113, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function18);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1113, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function18);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(-88752490);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                            function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                            composerStartRestartGroup.startReplaceableGroup(1886828752);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup.startNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                    {
                                        super(0);
                                    }

                                    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                    @Override // kotlin.jvm.functions.Function0
                                    public final androidx.compose.ui.node.LayoutNode invoke() {
                                        return function0CreateAndroidViewNodeFactory.invoke();
                                    }
                                });
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl1114 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                            m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1114, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1114, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function18);
                                }
                            });
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1114, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                    invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18) {
                                    androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function18);
                                }
                            });
                            composerStartRestartGroup.endNode();
                            composerStartRestartGroup.endReplaceableGroup();
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                    function8 = function5;
                    function9 = function7;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier11 = companion;
                        final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function18 = function6;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier11, function8, function18, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function7 = function4;
                if ((46811 & i3) == 9362) {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity18 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111119 = composerStartRestartGroup.consume(localDensity18);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume1111119;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection18 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111110 = composerStartRestartGroup.consume(localLayoutDirection18);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume11111110;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner18 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111111 = composerStartRestartGroup.consume(localLifecycleOwner18);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume11111111;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner18 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111112 = composerStartRestartGroup.consume(localSavedStateRegistryOwner18);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume11111112;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl1115 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1115, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1115, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function19);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1115, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function19);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1115, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function19);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl1116 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1116, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1116, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function19);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1116, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function19);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity19 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111113 = composerStartRestartGroup.consume(localDensity19);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume11111113;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection19 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111114 = composerStartRestartGroup.consume(localLayoutDirection19);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume11111114;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner19 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111115 = composerStartRestartGroup.consume(localLifecycleOwner19);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume11111115;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner19 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111116 = composerStartRestartGroup.consume(localSavedStateRegistryOwner19);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume11111116;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl1117 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1117, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1117, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function19);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1117, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function19);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1117, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function19);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl1118 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1118, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1118, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function19);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1118, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function19);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier12 = companion;
                    final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function19 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier12, function8, function19, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            function6 = function3;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((57344 & i) == 0) {
                    function7 = function4;
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((46811 & i3) == 9362) {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111117 = composerStartRestartGroup.consume(localDensity110);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume11111117;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111118 = composerStartRestartGroup.consume(localLayoutDirection110);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume11111118;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner110 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111119 = composerStartRestartGroup.consume(localLifecycleOwner110);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume11111119;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner110 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111110 = composerStartRestartGroup.consume(localSavedStateRegistryOwner110);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume111111110;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl1119 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1119, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1119, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function110);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1119, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function110);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1119, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function110);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl11110 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11110, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11110, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function110);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11110, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function110);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111111 = composerStartRestartGroup.consume(localDensity111);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume111111111;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111112 = composerStartRestartGroup.consume(localLayoutDirection111);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume111111112;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner111 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111113 = composerStartRestartGroup.consume(localLifecycleOwner111);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume111111113;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner111 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111114 = composerStartRestartGroup.consume(localSavedStateRegistryOwner111);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume111111114;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl11111 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11111, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11111, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function110);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11111, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function110);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11111, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function110);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl11112 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11112, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11112, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function110);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11112, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function110);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier13 = companion;
                    final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function110 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier13, function8, function110, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function7 = function4;
            if ((46811 & i3) == 9362) {
                if (i10 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    function5 = null;
                }
                if (i6 != 0) {
                    function6 = NoOpUpdate;
                }
                if (i8 != 0) {
                    function7 = NoOpUpdate;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                }
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111115 = composerStartRestartGroup.consume(localDensity112);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume111111115;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111116 = composerStartRestartGroup.consume(localLayoutDirection112);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume111111116;
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner112 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111117 = composerStartRestartGroup.consume(localLifecycleOwner112);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume111111117;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner112 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111118 = composerStartRestartGroup.consume(localSavedStateRegistryOwner112);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume111111118;
                if (function5 != null) {
                    composerStartRestartGroup.startReplaceableGroup(-88753355);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                    function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1405779621);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory2.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl11113 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11113, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11113, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function111);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11113, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function111);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11113, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function111);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-88752490);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                    function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1886828752);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl11114 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11114, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11114, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function111);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11114, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function111);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (i10 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    function5 = null;
                }
                if (i6 != 0) {
                    function6 = NoOpUpdate;
                }
                if (i8 != 0) {
                    function7 = NoOpUpdate;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                }
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111119 = composerStartRestartGroup.consume(localDensity113);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume111111119;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111110 = composerStartRestartGroup.consume(localLayoutDirection113);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume1111111110;
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner113 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111111 = composerStartRestartGroup.consume(localLifecycleOwner113);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume1111111111;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner113 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111112 = composerStartRestartGroup.consume(localSavedStateRegistryOwner113);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume1111111112;
                if (function5 != null) {
                    composerStartRestartGroup.startReplaceableGroup(-88753355);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                    function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1405779621);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory2.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl11115 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11115, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11115, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function111);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11115, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function111);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11115, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function111);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-88752490);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                    function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1886828752);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl11116 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11116, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11116, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function111);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11116, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function111);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            function8 = function5;
            function9 = function7;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier14 = companion;
                final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function111 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier14, function8, function111, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        function5 = function2;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 7168) == 0) {
                function6 = function3;
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((57344 & i) == 0) {
                    function7 = function4;
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((46811 & i3) == 9362) {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111111113 = composerStartRestartGroup.consume(localDensity114);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume1111111113;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111111114 = composerStartRestartGroup.consume(localLayoutDirection114);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume1111111114;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner114 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111111115 = composerStartRestartGroup.consume(localLifecycleOwner114);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume1111111115;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner114 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111111116 = composerStartRestartGroup.consume(localSavedStateRegistryOwner114);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume1111111116;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl11117 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11117, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11117, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function112);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11117, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function112);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11117, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function112);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl11118 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11118, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11118, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function112);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11118, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function112);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    if (i10 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        function5 = null;
                    }
                    if (i6 != 0) {
                        function6 = NoOpUpdate;
                    }
                    if (i8 != 0) {
                        function7 = NoOpUpdate;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                    }
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111111117 = composerStartRestartGroup.consume(localDensity115);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume1111111117;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111111118 = composerStartRestartGroup.consume(localLayoutDirection115);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume1111111118;
                    currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner115 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111111119 = composerStartRestartGroup.consume(localLifecycleOwner115);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume1111111119;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner115 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111111110 = composerStartRestartGroup.consume(localSavedStateRegistryOwner115);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume11111111110;
                    if (function5 != null) {
                        composerStartRestartGroup.startReplaceableGroup(-88753355);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                        function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1405779621);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startReusableNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory2.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl11119 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl11119, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11119, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function112);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11119, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function112);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl11119, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function112);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(-88752490);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                        function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                        composerStartRestartGroup.startReplaceableGroup(1886828752);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                        if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composerStartRestartGroup.startNode();
                        if (composerStartRestartGroup.getInserting()) {
                            composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                                @Override // kotlin.jvm.functions.Function0
                                public final androidx.compose.ui.node.LayoutNode invoke() {
                                    return function0CreateAndroidViewNodeFactory.invoke();
                                }
                            });
                        } else {
                            composerStartRestartGroup.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl111110 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                        m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111110, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111110, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function112);
                            }
                        });
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111110, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                                invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112) {
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function112);
                            }
                        });
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
                function8 = function5;
                function9 = function7;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier15 = companion;
                    final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function112 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier15, function8, function112, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function7 = function4;
            if ((46811 & i3) == 9362) {
                if (i10 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    function5 = null;
                }
                if (i6 != 0) {
                    function6 = NoOpUpdate;
                }
                if (i8 != 0) {
                    function7 = NoOpUpdate;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                }
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111111 = composerStartRestartGroup.consume(localDensity116);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume11111111111;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111112 = composerStartRestartGroup.consume(localLayoutDirection116);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume11111111112;
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner116 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111113 = composerStartRestartGroup.consume(localLifecycleOwner116);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume11111111113;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner116 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111114 = composerStartRestartGroup.consume(localSavedStateRegistryOwner116);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume11111111114;
                if (function5 != null) {
                    composerStartRestartGroup.startReplaceableGroup(-88753355);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                    function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1405779621);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory2.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl111111 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111111, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111111, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function113);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111111, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function113);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111111, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function113);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-88752490);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                    function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1886828752);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl111112 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111112, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111112, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function113);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111112, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function113);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (i10 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    function5 = null;
                }
                if (i6 != 0) {
                    function6 = NoOpUpdate;
                }
                if (i8 != 0) {
                    function7 = NoOpUpdate;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                }
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111115 = composerStartRestartGroup.consume(localDensity117);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume11111111115;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111116 = composerStartRestartGroup.consume(localLayoutDirection117);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume11111111116;
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner117 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111117 = composerStartRestartGroup.consume(localLifecycleOwner117);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume11111111117;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner117 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111118 = composerStartRestartGroup.consume(localSavedStateRegistryOwner117);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume11111111118;
                if (function5 != null) {
                    composerStartRestartGroup.startReplaceableGroup(-88753355);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                    function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1405779621);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory2.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl111113 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111113, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111113, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function113);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111113, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function113);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111113, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function113);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-88752490);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                    function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1886828752);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl111114 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111114, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111114, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function113);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111114, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function113);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            function8 = function5;
            function9 = function7;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier16 = companion;
                final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function113 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier16, function8, function113, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        function6 = function3;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((57344 & i) == 0) {
                function7 = function4;
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((46811 & i3) == 9362) {
                if (i10 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    function5 = null;
                }
                if (i6 != 0) {
                    function6 = NoOpUpdate;
                }
                if (i8 != 0) {
                    function7 = NoOpUpdate;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                }
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111119 = composerStartRestartGroup.consume(localDensity118);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume11111111119;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111110 = composerStartRestartGroup.consume(localLayoutDirection118);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume111111111110;
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner118 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111111 = composerStartRestartGroup.consume(localLifecycleOwner118);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume111111111111;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner118 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111112 = composerStartRestartGroup.consume(localSavedStateRegistryOwner118);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume111111111112;
                if (function5 != null) {
                    composerStartRestartGroup.startReplaceableGroup(-88753355);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                    function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1405779621);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory2.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl111115 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111115, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111115, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111115, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111115, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function114);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-88752490);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                    function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1886828752);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl111116 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111116, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111116, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111116, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function114);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                if (i10 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    function5 = null;
                }
                if (i6 != 0) {
                    function6 = NoOpUpdate;
                }
                if (i8 != 0) {
                    function7 = NoOpUpdate;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
                }
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111113 = composerStartRestartGroup.consume(localDensity119);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume111111111113;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111114 = composerStartRestartGroup.consume(localLayoutDirection119);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume111111111114;
                currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner119 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111115 = composerStartRestartGroup.consume(localLifecycleOwner119);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume111111111115;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner119 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111116 = composerStartRestartGroup.consume(localSavedStateRegistryOwner119);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume111111111116;
                if (function5 != null) {
                    composerStartRestartGroup.startReplaceableGroup(-88753355);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                    function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1405779621);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory2.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl111117 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111117, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111117, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111117, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111117, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function114);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(-88752490);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                    function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                    composerStartRestartGroup.startReplaceableGroup(1886828752);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                            @Override // kotlin.jvm.functions.Function0
                            public final androidx.compose.ui.node.LayoutNode invoke() {
                                return function0CreateAndroidViewNodeFactory.invoke();
                            }
                        });
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl111118 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                    m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111118, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111118, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function114);
                        }
                    });
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111118, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                            invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114) {
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function114);
                        }
                    });
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            function8 = function5;
            function9 = function7;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier17 = companion;
                final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function114 = function6;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier17, function8, function114, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        function7 = function4;
        if ((46811 & i3) == 9362) {
            if (i10 != 0) {
                companion = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                function5 = null;
            }
            if (i6 != 0) {
                function6 = NoOpUpdate;
            }
            if (i8 != 0) {
                function7 = NoOpUpdate;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
            }
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity1110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume111111111117 = composerStartRestartGroup.consume(localDensity1110);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (androidx.compose.ui.unit.Density) objConsume111111111117;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume111111111118 = composerStartRestartGroup.consume(localLayoutDirection1110);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume111111111118;
            currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner1110 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume111111111119 = composerStartRestartGroup.consume(localLifecycleOwner1110);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume111111111119;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner1110 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume1111111111110 = composerStartRestartGroup.consume(localSavedStateRegistryOwner1110);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume1111111111110;
            if (function5 != null) {
                composerStartRestartGroup.startReplaceableGroup(-88753355);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                composerStartRestartGroup.startReplaceableGroup(1405779621);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.node.LayoutNode invoke() {
                            return function0CreateAndroidViewNodeFactory2.invoke();
                        }
                    });
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl111119 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl111119, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111119, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function115);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111119, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function115);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl111119, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function115);
                    }
                });
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(-88752490);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                composerStartRestartGroup.startReplaceableGroup(1886828752);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.node.LayoutNode invoke() {
                            return function0CreateAndroidViewNodeFactory.invoke();
                        }
                    });
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl1111110 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1111110, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111110, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function115);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111110, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function115);
                    }
                });
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            if (i10 != 0) {
                companion = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                function5 = null;
            }
            if (i6 != 0) {
                function6 = NoOpUpdate;
            }
            if (i8 != 0) {
                function7 = NoOpUpdate;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-180024211, i3, -1, "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:210)");
            }
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            modifierMaterializeModifier = androidx.compose.ui.ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity1111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume1111111111111 = composerStartRestartGroup.consume(localDensity1111);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (androidx.compose.ui.unit.Density) objConsume1111111111111;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume1111111111112 = composerStartRestartGroup.consume(localLayoutDirection1111);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            layoutDirection = (androidx.compose.ui.unit.LayoutDirection) objConsume1111111111112;
            currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.lifecycle.LifecycleOwner> localLifecycleOwner1111 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume1111111111113 = composerStartRestartGroup.consume(localLifecycleOwner1111);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            lifecycleOwner = (androidx.lifecycle.LifecycleOwner) objConsume1111111111113;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.savedstate.SavedStateRegistryOwner> localSavedStateRegistryOwner1111 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume1111111111114 = composerStartRestartGroup.consume(localSavedStateRegistryOwner1111);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            savedStateRegistryOwner = (androidx.savedstate.SavedStateRegistryOwner) objConsume1111111111114;
            if (function5 != null) {
                composerStartRestartGroup.startReplaceableGroup(-88753355);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "226@12710L37,225@12644L843");
                function0CreateAndroidViewNodeFactory2 = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                composerStartRestartGroup.startReplaceableGroup(1405779621);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ReusableComposeNode):Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ReusableComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.node.LayoutNode invoke() {
                            return function0CreateAndroidViewNodeFactory2.invoke();
                        }
                    });
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl1111111 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1111111, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111111, function5, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setResetBlock(function115);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111111, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function115);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111111, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function115);
                    }
                });
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(-88752490);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "244@13567L37,243@13509L756");
                function0CreateAndroidViewNodeFactory = createAndroidViewNodeFactory(function1, composerStartRestartGroup, i3 & 14);
                composerStartRestartGroup.startReplaceableGroup(1886828752);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(ComposeNode):Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.ui.node.UiApplier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$$inlined$ComposeNode$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function0
                        public final androidx.compose.ui.node.LayoutNode invoke() {
                            return function0CreateAndroidViewNodeFactory.invoke();
                        }
                    });
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl1111112 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                m6043updateViewHolderParams6NefGtU(composerM3004constructorimpl1111112, modifierMaterializeModifier, currentCompositeKeyHash, density, lifecycleOwner, savedStateRegistryOwner, layoutDirection, currentCompositionLocalMap);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111112, function7, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setUpdateBlock(function115);
                    }
                });
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl1111112, function6, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, kotlin.jvm.functions.Function1<? super T, ? extends kotlin.Unit>, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, java.lang.Object obj) {
                        invoke(layoutNode, (kotlin.jvm.functions.Function1) obj);
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.ui.node.LayoutNode layoutNode, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115) {
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setReleaseBlock(function115);
                    }
                });
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        function8 = function5;
        function9 = function7;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier18 = companion;
            final kotlin.jvm.functions.Function1<? super T, kotlin.Unit> function115 = function6;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.4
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1, modifier18, function8, function115, function9, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    private static final <T extends android.view.View> kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode> createAndroidViewNodeFactory(final kotlin.jvm.functions.Function1<? super android.content.Context, ? extends T> function1, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(2030558801);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(createAndroidViewNodeFactory)266@14417L23,267@14472L7,268@14506L28,269@14586L7,270@14624L7:AndroidView.android.kt#z33iqn");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(2030558801, i, -1, "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:265)");
        }
        final int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        androidx.compose.runtime.ProvidableCompositionLocal<android.content.Context> localContext = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localContext);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        final android.content.Context context = (android.content.Context) objConsume;
        final androidx.compose.runtime.CompositionContext compositionContextRememberCompositionContext = androidx.compose.runtime.ComposablesKt.rememberCompositionContext(composer, 0);
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.runtime.saveable.SaveableStateRegistry> localSaveableStateRegistry = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume2 = composer.consume(localSaveableStateRegistry);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        final androidx.compose.runtime.saveable.SaveableStateRegistry saveableStateRegistry = (androidx.compose.runtime.saveable.SaveableStateRegistry) objConsume2;
        androidx.compose.runtime.ProvidableCompositionLocal<android.view.View> localView = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume3 = composer.consume(localView);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        final android.view.View view = (android.view.View) objConsume3;
        kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode> function0 = new kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.createAndroidViewNodeFactory.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final androidx.compose.ui.node.LayoutNode invoke() {
                android.content.Context context2 = context;
                kotlin.jvm.functions.Function1<android.content.Context, T> function2 = function1;
                androidx.compose.runtime.CompositionContext compositionContext = compositionContextRememberCompositionContext;
                androidx.compose.runtime.saveable.SaveableStateRegistry saveableStateRegistry2 = saveableStateRegistry;
                int i2 = currentCompositeKeyHash;
                android.view.KeyEvent.Callback callback = view;
                kotlin.jvm.internal.Intrinsics.checkNotNull(callback, "null cannot be cast to non-null type androidx.compose.ui.node.Owner");
                return new androidx.compose.ui.viewinterop.ViewFactoryHolder(context2, function2, compositionContext, saveableStateRegistry2, i2, (androidx.compose.ui.node.Owner) callback).getLayoutNode();
            }
        };
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return function0;
    }

    /* JADX INFO: renamed from: updateViewHolderParams-6NefGtU, reason: not valid java name */
    private static final <T extends android.view.View> void m6043updateViewHolderParams6NefGtU(androidx.compose.runtime.Composer composer, androidx.compose.ui.Modifier modifier, int i, androidx.compose.ui.unit.Density density, androidx.lifecycle.LifecycleOwner lifecycleOwner, androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner, androidx.compose.ui.unit.LayoutDirection layoutDirection, androidx.compose.runtime.CompositionLocalMap compositionLocalMap) {
        androidx.compose.runtime.Updater.m3011setimpl(composer, compositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        androidx.compose.runtime.Updater.m3011setimpl(composer, modifier, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.Modifier, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, androidx.compose.ui.Modifier modifier2) {
                invoke2(layoutNode, modifier2);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.node.LayoutNode layoutNode, androidx.compose.ui.Modifier modifier2) {
                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setModifier(modifier2);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composer, density, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.unit.Density, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, androidx.compose.ui.unit.Density density2) {
                invoke2(layoutNode, density2);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.node.LayoutNode layoutNode, androidx.compose.ui.unit.Density density2) {
                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setDensity(density2);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composer, lifecycleOwner, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.lifecycle.LifecycleOwner, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, androidx.lifecycle.LifecycleOwner lifecycleOwner2) {
                invoke2(layoutNode, lifecycleOwner2);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.node.LayoutNode layoutNode, androidx.lifecycle.LifecycleOwner lifecycleOwner2) {
                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setLifecycleOwner(lifecycleOwner2);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composer, savedStateRegistryOwner, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.savedstate.SavedStateRegistryOwner, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner2) {
                invoke2(layoutNode, savedStateRegistryOwner2);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.node.LayoutNode layoutNode, androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner2) {
                androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode).setSavedStateRegistryOwner(savedStateRegistryOwner2);
            }
        });
        androidx.compose.runtime.Updater.m3011setimpl(composer, layoutDirection, new kotlin.jvm.functions.Function2<androidx.compose.ui.node.LayoutNode, androidx.compose.ui.unit.LayoutDirection, kotlin.Unit>() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$5

            /* JADX INFO: compiled from: AndroidView.android.kt */
            @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[androidx.compose.ui.unit.LayoutDirection.values().length];
                    try {
                        iArr[androidx.compose.ui.unit.LayoutDirection.Ltr.ordinal()] = 1;
                    } catch (java.lang.NoSuchFieldError unused) {
                    }
                    try {
                        iArr[androidx.compose.ui.unit.LayoutDirection.Rtl.ordinal()] = 2;
                    } catch (java.lang.NoSuchFieldError unused2) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.node.LayoutNode layoutNode, androidx.compose.ui.unit.LayoutDirection layoutDirection2) {
                invoke2(layoutNode, layoutDirection2);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.node.LayoutNode layoutNode, androidx.compose.ui.unit.LayoutDirection layoutDirection2) {
                androidx.compose.ui.viewinterop.ViewFactoryHolder viewFactoryHolderRequireViewFactoryHolder = androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder(layoutNode);
                int i2 = androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$5.WhenMappings.$EnumSwitchMapping$0[layoutDirection2.ordinal()];
                int i3 = 1;
                if (i2 == 1) {
                    i3 = 0;
                } else if (i2 != 2) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                viewFactoryHolderRequireViewFactoryHolder.setLayoutDirection(i3);
            }
        });
        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (composer.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composer.rememberedValue(), java.lang.Integer.valueOf(i))) {
            composer.updateRememberedValue(java.lang.Integer.valueOf(i));
            composer.apply(java.lang.Integer.valueOf(i), setCompositeKeyHash);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends android.view.View> androidx.compose.ui.viewinterop.ViewFactoryHolder<T> requireViewFactoryHolder(androidx.compose.ui.node.LayoutNode layoutNode) {
        androidx.compose.ui.viewinterop.AndroidViewHolder interopViewFactoryHolder = layoutNode.getInteropViewFactoryHolder();
        if (interopViewFactoryHolder == null) {
            throw new java.lang.IllegalStateException("Required value was null.".toString());
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(interopViewFactoryHolder, "null cannot be cast to non-null type androidx.compose.ui.viewinterop.ViewFactoryHolder<T of androidx.compose.ui.viewinterop.AndroidView_androidKt.requireViewFactoryHolder>");
        return (androidx.compose.ui.viewinterop.ViewFactoryHolder) interopViewFactoryHolder;
    }
}
