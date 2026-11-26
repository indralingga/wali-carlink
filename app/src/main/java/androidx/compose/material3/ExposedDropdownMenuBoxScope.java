package androidx.compose.material3;

/* JADX INFO: compiled from: ExposedDropdownMenu.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JU\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\n*\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0006H&J\f\u0010\u0015\u001a\u00020\n*\u00020\nH&¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/ExposedDropdownMenuBoxScope;", "", "()V", "ExposedDropdownMenu", "", "expanded", "", "onDismissRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "exposedDropdownSize", "matchTextFieldWidth", "menuAnchor", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ExposedDropdownMenuBoxScope {
    public static final int $stable = 0;

    public abstract androidx.compose.ui.Modifier exposedDropdownSize(androidx.compose.ui.Modifier modifier, boolean z);

    public abstract androidx.compose.ui.Modifier menuAnchor(androidx.compose.ui.Modifier modifier);

    public static /* synthetic */ androidx.compose.ui.Modifier exposedDropdownSize$default(androidx.compose.material3.ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope, androidx.compose.ui.Modifier modifier, boolean z, int i, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exposedDropdownSize");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        return exposedDropdownMenuBoxScope.exposedDropdownSize(modifier, z);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016e  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:110:0x020e  */
    /* JADX WARN: Code duplicated, block: B:114:0x021b  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:97:0x014d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0159  */
    public final void ExposedDropdownMenu(final boolean z, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, androidx.compose.ui.Modifier modifier, androidx.compose.foundation.ScrollState scrollState, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.Modifier modifier2;
        final androidx.compose.foundation.ScrollState scrollState2;
        int i4;
        int i5;
        androidx.compose.ui.Modifier.Companion companion;
        androidx.compose.ui.Modifier modifier3;
        androidx.compose.foundation.ScrollState scrollStateRememberScrollState;
        java.lang.Object objRememberedValue;
        final androidx.compose.animation.core.MutableTransitionState mutableTransitionState;
        java.lang.Object objRememberedValue2;
        final androidx.compose.runtime.MutableState mutableState;
        androidx.compose.ui.unit.Density density;
        boolean zChanged;
        java.lang.Object objRememberedValue3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(1729549851);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(ExposedDropdownMenu)P(1,3,2,4)266@12013L21,278@12512L42,282@12711L51,283@12802L7,284@12850L309,293@13173L489:ExposedDropdownMenu.android.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    scrollState2 = scrollState;
                    int i7 = composerStartRestartGroup.changed(scrollState2) ? 2048 : 1024;
                    i3 |= i7;
                } else {
                    scrollState2 = scrollState;
                }
                i3 |= i7;
            } else {
                scrollState2 = scrollState;
            }
            if ((i2 & 16) != 0) {
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i4 = 16384;
                    } else {
                        i4 = 8192;
                    }
                    i3 |= i4;
                }
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                if ((74899 & i3) == 74898 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        modifier3 = modifier2;
                    } else {
                        if (i6 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            modifier3 = companion;
                            scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        } else {
                            modifier3 = companion;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1729549851, i3, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:268)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(1950029224);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                        if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue() || ((java.lang.Boolean) mutableTransitionState.getTargetState()).booleanValue()) {
                            composerStartRestartGroup.startReplaceableGroup(1950029423);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                            }
                            mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                            composerStartRestartGroup.endReplaceableGroup();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume = composerStartRestartGroup.consume(localDensity);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            density = (androidx.compose.ui.unit.Density) objConsume;
                            composerStartRestartGroup.startReplaceableGroup(1950029562);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(density);
                            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                        invoke2(intRect, intRect2);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                        mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                                    }
                                }, 4, null);
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            final androidx.compose.foundation.ScrollState scrollState3 = scrollStateRememberScrollState;
                            final androidx.compose.ui.Modifier modifier4 = modifier3;
                            androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                                    if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                        }
                                        androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState3, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier4, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier3;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                    scrollStateRememberScrollState = scrollState2;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1729549851, i3, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:268)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(1950029224);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                    if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                        composerStartRestartGroup.startReplaceableGroup(1950029423);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume2;
                        composerStartRestartGroup.startReplaceableGroup(1950029562);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(density);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                    invoke2(intRect, intRect2);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                    mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                                }
                            }, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                    invoke2(intRect, intRect2);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                    mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                                }
                            }, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        final androidx.compose.foundation.ScrollState scrollState4 = scrollStateRememberScrollState;
                        final androidx.compose.ui.Modifier modifier5 = modifier3;
                        androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                                if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                    }
                                    androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState4, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier5, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1950029423);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        density = (androidx.compose.ui.unit.Density) objConsume3;
                        composerStartRestartGroup.startReplaceableGroup(1950029562);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(density);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                    invoke2(intRect, intRect2);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                    mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                                }
                            }, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        } else {
                            objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                    invoke2(intRect, intRect2);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                    mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                                }
                            }, 4, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        final androidx.compose.foundation.ScrollState scrollState5 = scrollStateRememberScrollState;
                        final androidx.compose.ui.Modifier modifier6 = modifier3;
                        androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                                if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                    }
                                    androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState5, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier6, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                    scrollState2 = scrollStateRememberScrollState;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.material3.ExposedDropdownMenuBoxScope.this.ExposedDropdownMenu(z, function0, modifier2, scrollState2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((74899 & i3) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        modifier3 = companion;
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    } else {
                        modifier3 = companion;
                        scrollStateRememberScrollState = scrollState2;
                    }
                } else {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        modifier3 = companion;
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    } else {
                        modifier3 = companion;
                        scrollStateRememberScrollState = scrollState2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1729549851, i3, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:268)");
                }
                composerStartRestartGroup.startReplaceableGroup(1950029224);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                    composerStartRestartGroup.startReplaceableGroup(1950029423);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume4;
                    composerStartRestartGroup.startReplaceableGroup(1950029562);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.foundation.ScrollState scrollState6 = scrollStateRememberScrollState;
                    final androidx.compose.ui.Modifier modifier7 = modifier3;
                    androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                            if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState6, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier7, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1950029423);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume5 = composerStartRestartGroup.consume(localDensity5);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume5;
                    composerStartRestartGroup.startReplaceableGroup(1950029562);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.foundation.ScrollState scrollState7 = scrollStateRememberScrollState;
                    final androidx.compose.ui.Modifier modifier8 = modifier3;
                    androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                            if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState7, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier8, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                scrollState2 = scrollStateRememberScrollState;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        modifier3 = companion;
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    } else {
                        modifier3 = companion;
                        scrollStateRememberScrollState = scrollState2;
                    }
                } else {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        modifier3 = companion;
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    } else {
                        modifier3 = companion;
                        scrollStateRememberScrollState = scrollState2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1729549851, i3, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:268)");
                }
                composerStartRestartGroup.startReplaceableGroup(1950029224);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                    composerStartRestartGroup.startReplaceableGroup(1950029423);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume6 = composerStartRestartGroup.consume(localDensity6);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume6;
                    composerStartRestartGroup.startReplaceableGroup(1950029562);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.foundation.ScrollState scrollState8 = scrollStateRememberScrollState;
                    final androidx.compose.ui.Modifier modifier9 = modifier3;
                    androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                            if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState8, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier9, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1950029423);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume7 = composerStartRestartGroup.consume(localDensity7);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume7;
                    composerStartRestartGroup.startReplaceableGroup(1950029562);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.foundation.ScrollState scrollState9 = scrollStateRememberScrollState;
                    final androidx.compose.ui.Modifier modifier10 = modifier3;
                    androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                            if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState9, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier10, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                scrollState2 = scrollStateRememberScrollState;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                        androidx.compose.material3.ExposedDropdownMenuBoxScope.this.ExposedDropdownMenu(z, function0, modifier2, scrollState2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                scrollState2 = scrollState;
                if (composerStartRestartGroup.changed(scrollState2)) {
                }
                i3 |= i7;
            } else {
                scrollState2 = scrollState;
            }
            i3 |= i7;
        } else {
            scrollState2 = scrollState;
        }
        if ((i2 & 16) != 0) {
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((74899 & i3) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        modifier3 = companion;
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    } else {
                        modifier3 = companion;
                        scrollStateRememberScrollState = scrollState2;
                    }
                } else {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        modifier3 = companion;
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    } else {
                        modifier3 = companion;
                        scrollStateRememberScrollState = scrollState2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1729549851, i3, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:268)");
                }
                composerStartRestartGroup.startReplaceableGroup(1950029224);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                    composerStartRestartGroup.startReplaceableGroup(1950029423);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume8 = composerStartRestartGroup.consume(localDensity8);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume8;
                    composerStartRestartGroup.startReplaceableGroup(1950029562);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.foundation.ScrollState scrollState10 = scrollStateRememberScrollState;
                    final androidx.compose.ui.Modifier modifier11 = modifier3;
                    androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                            if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState10, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier11, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1950029423);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume9 = composerStartRestartGroup.consume(localDensity9);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume9;
                    composerStartRestartGroup.startReplaceableGroup(1950029562);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.foundation.ScrollState scrollState11 = scrollStateRememberScrollState;
                    final androidx.compose.ui.Modifier modifier12 = modifier3;
                    androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                            if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState11, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier12, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                scrollState2 = scrollStateRememberScrollState;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        modifier3 = companion;
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    } else {
                        modifier3 = companion;
                        scrollStateRememberScrollState = scrollState2;
                    }
                } else {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        modifier3 = companion;
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    } else {
                        modifier3 = companion;
                        scrollStateRememberScrollState = scrollState2;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1729549851, i3, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:268)");
                }
                composerStartRestartGroup.startReplaceableGroup(1950029224);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                    composerStartRestartGroup.startReplaceableGroup(1950029423);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity10 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume10 = composerStartRestartGroup.consume(localDensity10);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume10;
                    composerStartRestartGroup.startReplaceableGroup(1950029562);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.foundation.ScrollState scrollState12 = scrollStateRememberScrollState;
                    final androidx.compose.ui.Modifier modifier13 = modifier3;
                    androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                            if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState12, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier13, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1950029423);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity11 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11 = composerStartRestartGroup.consume(localDensity11);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    density = (androidx.compose.ui.unit.Density) objConsume11;
                    composerStartRestartGroup.startReplaceableGroup(1950029562);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                invoke2(intRect, intRect2);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                                mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                            }
                        }, 4, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.foundation.ScrollState scrollState13 = scrollStateRememberScrollState;
                    final androidx.compose.ui.Modifier modifier14 = modifier3;
                    androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                            if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState13, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier14, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                scrollState2 = scrollStateRememberScrollState;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                        androidx.compose.material3.ExposedDropdownMenuBoxScope.this.ExposedDropdownMenu(z, function0, modifier2, scrollState2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        if ((i2 & 32) != 0) {
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i3 |= i5;
        }
        if ((74899 & i3) == 74898) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    modifier3 = companion;
                    scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                } else {
                    modifier3 = companion;
                    scrollStateRememberScrollState = scrollState2;
                }
            } else {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    modifier3 = companion;
                    scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                } else {
                    modifier3 = companion;
                    scrollStateRememberScrollState = scrollState2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1729549851, i3, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:268)");
            }
            composerStartRestartGroup.startReplaceableGroup(1950029224);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
            if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                composerStartRestartGroup.startReplaceableGroup(1950029423);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity12 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume12 = composerStartRestartGroup.consume(localDensity12);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume12;
                composerStartRestartGroup.startReplaceableGroup(1950029562);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(density);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            invoke2(intRect, intRect2);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                        }
                    }, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            invoke2(intRect, intRect2);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                        }
                    }, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.foundation.ScrollState scrollState14 = scrollStateRememberScrollState;
                final androidx.compose.ui.Modifier modifier15 = modifier3;
                androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                        if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState14, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier15, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
            } else {
                composerStartRestartGroup.startReplaceableGroup(1950029423);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity13 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume13 = composerStartRestartGroup.consume(localDensity13);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume13;
                composerStartRestartGroup.startReplaceableGroup(1950029562);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(density);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            invoke2(intRect, intRect2);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                        }
                    }, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            invoke2(intRect, intRect2);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                        }
                    }, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.foundation.ScrollState scrollState15 = scrollStateRememberScrollState;
                final androidx.compose.ui.Modifier modifier16 = modifier3;
                androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                        if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState15, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier16, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
            scrollState2 = scrollStateRememberScrollState;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    modifier3 = companion;
                    scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                } else {
                    modifier3 = companion;
                    scrollStateRememberScrollState = scrollState2;
                }
            } else {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    modifier3 = companion;
                    scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                } else {
                    modifier3 = companion;
                    scrollStateRememberScrollState = scrollState2;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1729549851, i3, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu (ExposedDropdownMenu.android.kt:268)");
            }
            composerStartRestartGroup.startReplaceableGroup(1950029224);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
            if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                composerStartRestartGroup.startReplaceableGroup(1950029423);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume14 = composerStartRestartGroup.consume(localDensity14);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume14;
                composerStartRestartGroup.startReplaceableGroup(1950029562);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(density);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            invoke2(intRect, intRect2);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                        }
                    }, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            invoke2(intRect, intRect2);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                        }
                    }, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.foundation.ScrollState scrollState16 = scrollStateRememberScrollState;
                final androidx.compose.ui.Modifier modifier17 = modifier3;
                androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                        if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState16, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier17, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
            } else {
                composerStartRestartGroup.startReplaceableGroup(1950029423);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.ui.graphics.TransformOrigin.INSTANCE.m3864getCenterSzJe1aQ()), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity15 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume15 = composerStartRestartGroup.consume(localDensity15);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume15;
                composerStartRestartGroup.startReplaceableGroup(1950029562);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(density);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            invoke2(intRect, intRect2);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                        }
                    }, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(androidx.compose.ui.unit.DpOffset.INSTANCE.m5866getZeroRKDOV3M(), density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            invoke2(intRect, intRect2);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.unit.IntRect intRect, androidx.compose.ui.unit.IntRect intRect2) {
                            mutableState.setValue(androidx.compose.ui.graphics.TransformOrigin.m3851boximpl(androidx.compose.material3.MenuKt.calculateTransformOrigin(intRect, intRect2)));
                        }
                    }, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.foundation.ScrollState scrollState17 = scrollStateRememberScrollState;
                final androidx.compose.ui.Modifier modifier18 = modifier3;
                androidx.compose.material3.internal.ExposedDropdownMenuPopup_androidKt.ExposedDropdownMenuPopup(function0, (androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 723773237, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C297@13346L302:ExposedDropdownMenu.android.kt#uh7d8r");
                        if ((i8 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(723773237, i8, -1, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.android.kt:297)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState17, androidx.compose.material3.ExposedDropdownMenuBoxScope.exposedDropdownSize$default(this, modifier18, false, 1, null), function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, ((i3 >> 3) & 14) | 384, 0);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
            scrollState2 = scrollStateRememberScrollState;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.2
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i8) {
                    androidx.compose.material3.ExposedDropdownMenuBoxScope.this.ExposedDropdownMenu(z, function0, modifier2, scrollState2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
