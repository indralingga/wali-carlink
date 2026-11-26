package androidx.compose.material3;

/* JADX INFO: compiled from: AndroidMenu.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001an\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001ad\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u008e\u0001\u0010\u0017\u001a\u00020\u00012\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00112\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005¢\u0006\u0002\b\u00112\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"H\u0007¢\u0006\u0002\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"DropdownMenu", "", "expanded", "", "onDismissRequest", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", androidx.constraintlayout.core.motion.utils.TypedValues.CycleType.S_WAVE_OFFSET, "Landroidx/compose/ui/unit/DpOffset;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "properties", "Landroidx/compose/ui/window/PopupProperties;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "DropdownMenu-4kj-_NE", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DropdownMenu-ILWXrKs", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "DropdownMenuItem", "text", "onClick", "leadingIcon", "trailingIcon", "enabled", "colors", "Landroidx/compose/material3/MenuItemColors;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidMenu_androidKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0132  */
    /* JADX WARN: Code duplicated, block: B:102:0x0136  */
    /* JADX WARN: Code duplicated, block: B:103:0x0153  */
    /* JADX WARN: Code duplicated, block: B:106:0x0161  */
    /* JADX WARN: Code duplicated, block: B:109:0x0181  */
    /* JADX WARN: Code duplicated, block: B:110:0x018f  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:120:0x0208  */
    /* JADX WARN: Code duplicated, block: B:121:0x020b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0219  */
    /* JADX WARN: Code duplicated, block: B:126:0x0221  */
    /* JADX WARN: Code duplicated, block: B:130:0x027f  */
    /* JADX WARN: Code duplicated, block: B:134:0x028d  */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a  */
    /* JADX WARN: Code duplicated, block: B:99:0x012c  */
    /* JADX INFO: renamed from: DropdownMenu-4kj-_NE, reason: not valid java name */
    public static final void m1290DropdownMenu4kj_NE(final boolean z, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, androidx.compose.ui.Modifier modifier, long j, androidx.compose.foundation.ScrollState scrollState, androidx.compose.ui.window.PopupProperties popupProperties, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        int i4;
        long jM5816DpOffsetYgX7TsA;
        int i5;
        int i6;
        androidx.compose.ui.window.PopupProperties popupProperties2;
        int i7;
        int i8;
        androidx.compose.ui.Modifier.Companion companion;
        androidx.compose.foundation.ScrollState scrollStateRememberScrollState;
        long j2;
        androidx.compose.ui.window.PopupProperties popupProperties3;
        androidx.compose.ui.Modifier modifier3;
        androidx.compose.foundation.ScrollState scrollState2;
        java.lang.Object objRememberedValue;
        final androidx.compose.animation.core.MutableTransitionState mutableTransitionState;
        java.lang.Object objRememberedValue2;
        final androidx.compose.runtime.MutableState mutableState;
        androidx.compose.ui.unit.Density density;
        boolean z2;
        boolean zChanged;
        java.lang.Object objRememberedValue3;
        final androidx.compose.ui.Modifier modifier4;
        final long j3;
        final androidx.compose.foundation.ScrollState scrollState3;
        final androidx.compose.ui.window.PopupProperties popupProperties4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1137929566);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(DropdownMenu)P(1,4,2,3:c#ui.unit.DpOffset,6,5)88@4529L21,92@4697L42,96@4884L51,97@4971L7,98@5015L281,107@5306L441:AndroidMenu.android.kt#uh7d8r");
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
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 3072;
                jM5816DpOffsetYgX7TsA = j;
            } else {
                jM5816DpOffsetYgX7TsA = j;
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changed(jM5816DpOffsetYgX7TsA)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
            }
            if ((i & 24576) != 0) {
                i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(scrollState)) ? 8192 : 16384;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerStartRestartGroup.changed(popupProperties2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((i3 & 599187) == 599186 || !composerStartRestartGroup.getSkipping()) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if (i9 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            float f = 0;
                            jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f), androidx.compose.ui.unit.Dp.m5795constructorimpl(f));
                        }
                        if ((i2 & 16) != 0) {
                            scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                            i3 &= -57345;
                        } else {
                            scrollStateRememberScrollState = scrollState;
                        }
                        if (i6 != 0) {
                            popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                            scrollState2 = scrollStateRememberScrollState;
                            j2 = jM5816DpOffsetYgX7TsA;
                            modifier3 = companion;
                        } else {
                            j2 = jM5816DpOffsetYgX7TsA;
                            popupProperties3 = popupProperties2;
                            modifier3 = companion;
                            scrollState2 = scrollStateRememberScrollState;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        j2 = jM5816DpOffsetYgX7TsA;
                        popupProperties3 = popupProperties2;
                        scrollState2 = scrollState;
                        modifier3 = modifier2;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1137929566, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:91)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(463006278);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                    if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue() || ((java.lang.Boolean) mutableTransitionState.getTargetState()).booleanValue()) {
                        composerStartRestartGroup.startReplaceableGroup(463006465);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                        composerStartRestartGroup.startReplaceableGroup(463006596);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        zChanged = z2 | composerStartRestartGroup.changed(density);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                        final androidx.compose.foundation.ScrollState scrollState4 = scrollState2;
                        final androidx.compose.ui.Modifier modifier5 = modifier3;
                        androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                                if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                                    }
                                    androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState4, modifier5, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier4 = modifier3;
                    j3 = j2;
                    scrollState3 = scrollState2;
                    popupProperties4 = popupProperties3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    scrollState3 = scrollState;
                    modifier4 = modifier2;
                    j3 = jM5816DpOffsetYgX7TsA;
                    popupProperties4 = popupProperties2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.material3.AndroidMenu_androidKt.m1290DropdownMenu4kj_NE(z, function0, modifier4, j3, scrollState3, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            popupProperties2 = popupProperties;
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((i3 & 599187) == 599186) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        float f2 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f2), androidx.compose.ui.unit.Dp.m5795constructorimpl(f2));
                    }
                    if ((i2 & 16) != 0) {
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        i3 &= -57345;
                    } else {
                        scrollStateRememberScrollState = scrollState;
                    }
                    if (i6 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        scrollState2 = scrollStateRememberScrollState;
                        j2 = jM5816DpOffsetYgX7TsA;
                        modifier3 = companion;
                    } else {
                        j2 = jM5816DpOffsetYgX7TsA;
                        popupProperties3 = popupProperties2;
                        modifier3 = companion;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        float f3 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f3), androidx.compose.ui.unit.Dp.m5795constructorimpl(f3));
                    }
                    if ((i2 & 16) != 0) {
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        i3 &= -57345;
                    } else {
                        scrollStateRememberScrollState = scrollState;
                    }
                    if (i6 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        scrollState2 = scrollStateRememberScrollState;
                        j2 = jM5816DpOffsetYgX7TsA;
                        modifier3 = companion;
                    } else {
                        j2 = jM5816DpOffsetYgX7TsA;
                        popupProperties3 = popupProperties2;
                        modifier3 = companion;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1137929566, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:91)");
                }
                composerStartRestartGroup.startReplaceableGroup(463006278);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                    composerStartRestartGroup.startReplaceableGroup(463006465);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                    composerStartRestartGroup.startReplaceableGroup(463006596);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    final androidx.compose.foundation.ScrollState scrollState5 = scrollState2;
                    final androidx.compose.ui.Modifier modifier6 = modifier3;
                    androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState5, modifier6, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(463006465);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                    composerStartRestartGroup.startReplaceableGroup(463006596);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    final androidx.compose.foundation.ScrollState scrollState6 = scrollState2;
                    final androidx.compose.ui.Modifier modifier7 = modifier3;
                    androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState6, modifier7, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
                j3 = j2;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        float f4 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f4), androidx.compose.ui.unit.Dp.m5795constructorimpl(f4));
                    }
                    if ((i2 & 16) != 0) {
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        i3 &= -57345;
                    } else {
                        scrollStateRememberScrollState = scrollState;
                    }
                    if (i6 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        scrollState2 = scrollStateRememberScrollState;
                        j2 = jM5816DpOffsetYgX7TsA;
                        modifier3 = companion;
                    } else {
                        j2 = jM5816DpOffsetYgX7TsA;
                        popupProperties3 = popupProperties2;
                        modifier3 = companion;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        float f5 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f5), androidx.compose.ui.unit.Dp.m5795constructorimpl(f5));
                    }
                    if ((i2 & 16) != 0) {
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        i3 &= -57345;
                    } else {
                        scrollStateRememberScrollState = scrollState;
                    }
                    if (i6 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        scrollState2 = scrollStateRememberScrollState;
                        j2 = jM5816DpOffsetYgX7TsA;
                        modifier3 = companion;
                    } else {
                        j2 = jM5816DpOffsetYgX7TsA;
                        popupProperties3 = popupProperties2;
                        modifier3 = companion;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1137929566, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:91)");
                }
                composerStartRestartGroup.startReplaceableGroup(463006278);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                    composerStartRestartGroup.startReplaceableGroup(463006465);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                    composerStartRestartGroup.startReplaceableGroup(463006596);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    final androidx.compose.foundation.ScrollState scrollState7 = scrollState2;
                    final androidx.compose.ui.Modifier modifier8 = modifier3;
                    androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState7, modifier8, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(463006465);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                    composerStartRestartGroup.startReplaceableGroup(463006596);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    final androidx.compose.foundation.ScrollState scrollState8 = scrollState2;
                    final androidx.compose.ui.Modifier modifier9 = modifier3;
                    androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState8, modifier9, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
                j3 = j2;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                        androidx.compose.material3.AndroidMenu_androidKt.m1290DropdownMenu4kj_NE(z, function0, modifier4, j3, scrollState3, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
            jM5816DpOffsetYgX7TsA = j;
        } else {
            jM5816DpOffsetYgX7TsA = j;
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changed(jM5816DpOffsetYgX7TsA)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
        }
        if ((i & 24576) != 0) {
            i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(scrollState)) ? 8192 : 16384;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                popupProperties2 = popupProperties;
                if (composerStartRestartGroup.changed(popupProperties2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((i3 & 599187) == 599186) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        float f6 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f6), androidx.compose.ui.unit.Dp.m5795constructorimpl(f6));
                    }
                    if ((i2 & 16) != 0) {
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        i3 &= -57345;
                    } else {
                        scrollStateRememberScrollState = scrollState;
                    }
                    if (i6 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        scrollState2 = scrollStateRememberScrollState;
                        j2 = jM5816DpOffsetYgX7TsA;
                        modifier3 = companion;
                    } else {
                        j2 = jM5816DpOffsetYgX7TsA;
                        popupProperties3 = popupProperties2;
                        modifier3 = companion;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        float f7 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f7), androidx.compose.ui.unit.Dp.m5795constructorimpl(f7));
                    }
                    if ((i2 & 16) != 0) {
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        i3 &= -57345;
                    } else {
                        scrollStateRememberScrollState = scrollState;
                    }
                    if (i6 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        scrollState2 = scrollStateRememberScrollState;
                        j2 = jM5816DpOffsetYgX7TsA;
                        modifier3 = companion;
                    } else {
                        j2 = jM5816DpOffsetYgX7TsA;
                        popupProperties3 = popupProperties2;
                        modifier3 = companion;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1137929566, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:91)");
                }
                composerStartRestartGroup.startReplaceableGroup(463006278);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                    composerStartRestartGroup.startReplaceableGroup(463006465);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                    composerStartRestartGroup.startReplaceableGroup(463006596);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    final androidx.compose.foundation.ScrollState scrollState9 = scrollState2;
                    final androidx.compose.ui.Modifier modifier10 = modifier3;
                    androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState9, modifier10, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(463006465);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                    composerStartRestartGroup.startReplaceableGroup(463006596);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    final androidx.compose.foundation.ScrollState scrollState10 = scrollState2;
                    final androidx.compose.ui.Modifier modifier11 = modifier3;
                    androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState10, modifier11, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
                j3 = j2;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        float f8 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f8), androidx.compose.ui.unit.Dp.m5795constructorimpl(f8));
                    }
                    if ((i2 & 16) != 0) {
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        i3 &= -57345;
                    } else {
                        scrollStateRememberScrollState = scrollState;
                    }
                    if (i6 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        scrollState2 = scrollStateRememberScrollState;
                        j2 = jM5816DpOffsetYgX7TsA;
                        modifier3 = companion;
                    } else {
                        j2 = jM5816DpOffsetYgX7TsA;
                        popupProperties3 = popupProperties2;
                        modifier3 = companion;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        float f9 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f9), androidx.compose.ui.unit.Dp.m5795constructorimpl(f9));
                    }
                    if ((i2 & 16) != 0) {
                        scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                        i3 &= -57345;
                    } else {
                        scrollStateRememberScrollState = scrollState;
                    }
                    if (i6 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        scrollState2 = scrollStateRememberScrollState;
                        j2 = jM5816DpOffsetYgX7TsA;
                        modifier3 = companion;
                    } else {
                        j2 = jM5816DpOffsetYgX7TsA;
                        popupProperties3 = popupProperties2;
                        modifier3 = companion;
                        scrollState2 = scrollStateRememberScrollState;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1137929566, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:91)");
                }
                composerStartRestartGroup.startReplaceableGroup(463006278);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
                if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                    composerStartRestartGroup.startReplaceableGroup(463006465);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                    composerStartRestartGroup.startReplaceableGroup(463006596);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    final androidx.compose.foundation.ScrollState scrollState11 = scrollState2;
                    final androidx.compose.ui.Modifier modifier12 = modifier3;
                    androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState11, modifier12, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
                } else {
                    composerStartRestartGroup.startReplaceableGroup(463006465);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                    composerStartRestartGroup.startReplaceableGroup(463006596);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(density);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                        objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    final androidx.compose.foundation.ScrollState scrollState12 = scrollState2;
                    final androidx.compose.ui.Modifier modifier13 = modifier3;
                    androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState12, modifier13, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
                j3 = j2;
                scrollState3 = scrollState2;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                        androidx.compose.material3.AndroidMenu_androidKt.m1290DropdownMenu4kj_NE(z, function0, modifier4, j3, scrollState3, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        popupProperties2 = popupProperties;
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        }
        if ((i3 & 599187) == 599186) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    float f10 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f10), androidx.compose.ui.unit.Dp.m5795constructorimpl(f10));
                }
                if ((i2 & 16) != 0) {
                    scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    i3 &= -57345;
                } else {
                    scrollStateRememberScrollState = scrollState;
                }
                if (i6 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    scrollState2 = scrollStateRememberScrollState;
                    j2 = jM5816DpOffsetYgX7TsA;
                    modifier3 = companion;
                } else {
                    j2 = jM5816DpOffsetYgX7TsA;
                    popupProperties3 = popupProperties2;
                    modifier3 = companion;
                    scrollState2 = scrollStateRememberScrollState;
                }
            } else {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    float f11 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f11), androidx.compose.ui.unit.Dp.m5795constructorimpl(f11));
                }
                if ((i2 & 16) != 0) {
                    scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    i3 &= -57345;
                } else {
                    scrollStateRememberScrollState = scrollState;
                }
                if (i6 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    scrollState2 = scrollStateRememberScrollState;
                    j2 = jM5816DpOffsetYgX7TsA;
                    modifier3 = companion;
                } else {
                    j2 = jM5816DpOffsetYgX7TsA;
                    popupProperties3 = popupProperties2;
                    modifier3 = companion;
                    scrollState2 = scrollStateRememberScrollState;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1137929566, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:91)");
            }
            composerStartRestartGroup.startReplaceableGroup(463006278);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
            if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                composerStartRestartGroup.startReplaceableGroup(463006465);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                composerStartRestartGroup.startReplaceableGroup(463006596);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerStartRestartGroup.changed(density);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                final androidx.compose.foundation.ScrollState scrollState13 = scrollState2;
                final androidx.compose.ui.Modifier modifier14 = modifier3;
                androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState13, modifier14, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
            } else {
                composerStartRestartGroup.startReplaceableGroup(463006465);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                composerStartRestartGroup.startReplaceableGroup(463006596);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerStartRestartGroup.changed(density);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                final androidx.compose.foundation.ScrollState scrollState14 = scrollState2;
                final androidx.compose.ui.Modifier modifier15 = modifier3;
                androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState14, modifier15, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
            j3 = j2;
            scrollState3 = scrollState2;
            popupProperties4 = popupProperties3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    float f12 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f12), androidx.compose.ui.unit.Dp.m5795constructorimpl(f12));
                }
                if ((i2 & 16) != 0) {
                    scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    i3 &= -57345;
                } else {
                    scrollStateRememberScrollState = scrollState;
                }
                if (i6 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    scrollState2 = scrollStateRememberScrollState;
                    j2 = jM5816DpOffsetYgX7TsA;
                    modifier3 = companion;
                } else {
                    j2 = jM5816DpOffsetYgX7TsA;
                    popupProperties3 = popupProperties2;
                    modifier3 = companion;
                    scrollState2 = scrollStateRememberScrollState;
                }
            } else {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    float f13 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f13), androidx.compose.ui.unit.Dp.m5795constructorimpl(f13));
                }
                if ((i2 & 16) != 0) {
                    scrollStateRememberScrollState = androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1);
                    i3 &= -57345;
                } else {
                    scrollStateRememberScrollState = scrollState;
                }
                if (i6 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    scrollState2 = scrollStateRememberScrollState;
                    j2 = jM5816DpOffsetYgX7TsA;
                    modifier3 = companion;
                } else {
                    j2 = jM5816DpOffsetYgX7TsA;
                    popupProperties3 = popupProperties2;
                    modifier3 = companion;
                    scrollState2 = scrollStateRememberScrollState;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1137929566, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:91)");
            }
            composerStartRestartGroup.startReplaceableGroup(463006278);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new androidx.compose.animation.core.MutableTransitionState(false);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableTransitionState = (androidx.compose.animation.core.MutableTransitionState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            mutableTransitionState.setTargetState(java.lang.Boolean.valueOf(z));
            if (!((java.lang.Boolean) mutableTransitionState.getCurrentState()).booleanValue()) {
                composerStartRestartGroup.startReplaceableGroup(463006465);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                composerStartRestartGroup.startReplaceableGroup(463006596);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerStartRestartGroup.changed(density);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                final androidx.compose.foundation.ScrollState scrollState15 = scrollState2;
                final androidx.compose.ui.Modifier modifier16 = modifier3;
                androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState15, modifier16, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
            } else {
                composerStartRestartGroup.startReplaceableGroup(463006465);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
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
                composerStartRestartGroup.startReplaceableGroup(463006596);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerStartRestartGroup.changed(density);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                    objRememberedValue3 = new androidx.compose.material3.DropdownMenuPositionProvider(j2, density, 0, new kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntRect, androidx.compose.ui.unit.IntRect, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$popupPositionProvider$1$1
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
                final androidx.compose.foundation.ScrollState scrollState16 = scrollState2;
                final androidx.compose.ui.Modifier modifier17 = modifier3;
                androidx.compose.ui.window.AndroidPopup_androidKt.Popup((androidx.compose.material3.DropdownMenuPositionProvider) objRememberedValue3, function0, popupProperties3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -848116919, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C112@5481L256:AndroidMenu.android.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-848116919, i10, -1, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:112)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuContent(mutableTransitionState, mutableState, scrollState16, modifier17, function3, composer2, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 112) | 3072 | ((i3 >> 9) & 896), 0);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
            j3 = j2;
            scrollState3 = scrollState2;
            popupProperties4 = popupProperties3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$2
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                    androidx.compose.material3.AndroidMenu_androidKt.m1290DropdownMenu4kj_NE(z, function0, modifier4, j3, scrollState3, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:81:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0143  */
    /* JADX WARN: Code duplicated, block: B:91:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Replaced by a DropdownMenu function with a ScrollState parameter", replaceWith = @kotlin.ReplaceWith(expression = "DropdownMenu(expanded,onDismissRequest, modifier, offset, rememberScrollState(), properties, content)", imports = {"androidx.compose.foundation.rememberScrollState"}))
    /* JADX INFO: renamed from: DropdownMenu-ILWXrKs, reason: not valid java name */
    public static final /* synthetic */ void m1291DropdownMenuILWXrKs(final boolean z, final kotlin.jvm.functions.Function0 function0, androidx.compose.ui.Modifier modifier, long j, androidx.compose.ui.window.PopupProperties popupProperties, final kotlin.jvm.functions.Function3 function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        androidx.compose.ui.Modifier modifier2;
        int i5;
        int i6;
        long jM5816DpOffsetYgX7TsA;
        int i7;
        int i8;
        androidx.compose.ui.window.PopupProperties popupProperties2;
        int i9;
        int i10;
        androidx.compose.ui.window.PopupProperties popupProperties3;
        final androidx.compose.ui.Modifier modifier3;
        final androidx.compose.ui.window.PopupProperties popupProperties4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(354826666);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(DropdownMenu)P(1,4,2,3:c#ui.unit.DpOffset,5)146@6601L21,141@6457L219:AndroidMenu.android.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    modifier2 = modifier;
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        jM5816DpOffsetYgX7TsA = j;
                        if (composerStartRestartGroup.changed(jM5816DpOffsetYgX7TsA)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            popupProperties2 = popupProperties;
                            if (composerStartRestartGroup.changed(popupProperties2)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i2 & 32) != 0) {
                            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            if (composerStartRestartGroup.changedInstance(function3)) {
                                i10 = 131072;
                            } else {
                                i10 = 65536;
                            }
                            i3 |= i10;
                        }
                        if ((74899 & i3) == 74898 || !composerStartRestartGroup.getSkipping()) {
                            if (i4 != 0) {
                                modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                            }
                            if (i6 != 0) {
                                float f = 0;
                                jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f), androidx.compose.ui.unit.Dp.m5795constructorimpl(f));
                            }
                            long j2 = jM5816DpOffsetYgX7TsA;
                            if (i8 != 0) {
                                popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                            }
                            int i11 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                            int i12 = i3 << 3;
                            m1290DropdownMenu4kj_NE(z, function0, modifier2, j2, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i11 | (458752 & i12) | (i12 & 3670016), 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier3 = modifier2;
                            popupProperties4 = popupProperties3;
                            jM5816DpOffsetYgX7TsA = j2;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            modifier3 = modifier2;
                            popupProperties4 = popupProperties2;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final long j3 = jM5816DpOffsetYgX7TsA;
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i13) {
                                    androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j3, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    popupProperties2 = popupProperties;
                    if ((i2 & 32) != 0) {
                        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i4 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            float f2 = 0;
                            jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f2), androidx.compose.ui.unit.Dp.m5795constructorimpl(f2));
                        }
                        long j4 = jM5816DpOffsetYgX7TsA;
                        if (i8 != 0) {
                            popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                        }
                        int i13 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                        int i14 = i3 << 3;
                        m1290DropdownMenu4kj_NE(z, function0, modifier2, j4, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i13 | (458752 & i14) | (i14 & 3670016), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM5816DpOffsetYgX7TsA = j4;
                    } else {
                        if (i4 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            float f3 = 0;
                            jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f3), androidx.compose.ui.unit.Dp.m5795constructorimpl(f3));
                        }
                        long j5 = jM5816DpOffsetYgX7TsA;
                        if (i8 != 0) {
                            popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                        }
                        int i15 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                        int i16 = i3 << 3;
                        m1290DropdownMenu4kj_NE(z, function0, modifier2, j5, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i15 | (458752 & i16) | (i16 & 3670016), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM5816DpOffsetYgX7TsA = j5;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final long j6 = jM5816DpOffsetYgX7TsA;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j6, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 3072;
                jM5816DpOffsetYgX7TsA = j;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        popupProperties2 = popupProperties;
                        if (composerStartRestartGroup.changed(popupProperties2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i4 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            float f4 = 0;
                            jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f4), androidx.compose.ui.unit.Dp.m5795constructorimpl(f4));
                        }
                        long j7 = jM5816DpOffsetYgX7TsA;
                        if (i8 != 0) {
                            popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                        }
                        int i17 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                        int i18 = i3 << 3;
                        m1290DropdownMenu4kj_NE(z, function0, modifier2, j7, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i17 | (458752 & i18) | (i18 & 3670016), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM5816DpOffsetYgX7TsA = j7;
                    } else {
                        if (i4 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            float f5 = 0;
                            jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f5), androidx.compose.ui.unit.Dp.m5795constructorimpl(f5));
                        }
                        long j8 = jM5816DpOffsetYgX7TsA;
                        if (i8 != 0) {
                            popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                        }
                        int i19 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                        int i110 = i3 << 3;
                        m1290DropdownMenu4kj_NE(z, function0, modifier2, j8, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i19 | (458752 & i110) | (i110 & 3670016), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM5816DpOffsetYgX7TsA = j8;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final long j9 = jM5816DpOffsetYgX7TsA;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i111) {
                                androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j9, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                popupProperties2 = popupProperties;
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f6 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f6), androidx.compose.ui.unit.Dp.m5795constructorimpl(f6));
                    }
                    long j10 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i111 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i112 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j10, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i111 | (458752 & i112) | (i112 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j10;
                } else {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f7 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f7), androidx.compose.ui.unit.Dp.m5795constructorimpl(f7));
                    }
                    long j11 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i113 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i114 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j11, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i113 | (458752 & i114) | (i114 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final long j12 = jM5816DpOffsetYgX7TsA;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i115) {
                            androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j12, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            modifier2 = modifier;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    jM5816DpOffsetYgX7TsA = j;
                    if (composerStartRestartGroup.changed(jM5816DpOffsetYgX7TsA)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        popupProperties2 = popupProperties;
                        if (composerStartRestartGroup.changed(popupProperties2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i4 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            float f8 = 0;
                            jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f8), androidx.compose.ui.unit.Dp.m5795constructorimpl(f8));
                        }
                        long j13 = jM5816DpOffsetYgX7TsA;
                        if (i8 != 0) {
                            popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                        }
                        int i115 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                        int i116 = i3 << 3;
                        m1290DropdownMenu4kj_NE(z, function0, modifier2, j13, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i115 | (458752 & i116) | (i116 & 3670016), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM5816DpOffsetYgX7TsA = j13;
                    } else {
                        if (i4 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            float f9 = 0;
                            jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f9), androidx.compose.ui.unit.Dp.m5795constructorimpl(f9));
                        }
                        long j14 = jM5816DpOffsetYgX7TsA;
                        if (i8 != 0) {
                            popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                        }
                        int i117 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                        int i118 = i3 << 3;
                        m1290DropdownMenu4kj_NE(z, function0, modifier2, j14, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i117 | (458752 & i118) | (i118 & 3670016), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM5816DpOffsetYgX7TsA = j14;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final long j15 = jM5816DpOffsetYgX7TsA;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i119) {
                                androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j15, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                popupProperties2 = popupProperties;
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f10 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f10), androidx.compose.ui.unit.Dp.m5795constructorimpl(f10));
                    }
                    long j16 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i119 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i1110 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j16, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i119 | (458752 & i1110) | (i1110 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j16;
                } else {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f11 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f11), androidx.compose.ui.unit.Dp.m5795constructorimpl(f11));
                    }
                    long j17 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i1111 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i1112 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j17, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1111 | (458752 & i1112) | (i1112 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j17;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final long j18 = jM5816DpOffsetYgX7TsA;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1113) {
                            androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j18, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            jM5816DpOffsetYgX7TsA = j;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerStartRestartGroup.changed(popupProperties2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f12 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f12), androidx.compose.ui.unit.Dp.m5795constructorimpl(f12));
                    }
                    long j19 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i1113 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i1114 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j19, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1113 | (458752 & i1114) | (i1114 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j19;
                } else {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f13 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f13), androidx.compose.ui.unit.Dp.m5795constructorimpl(f13));
                    }
                    long j110 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i1115 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i1116 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j110, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1115 | (458752 & i1116) | (i1116 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j110;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final long j111 = jM5816DpOffsetYgX7TsA;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1117) {
                            androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j111, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            popupProperties2 = popupProperties;
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i4 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    float f14 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f14), androidx.compose.ui.unit.Dp.m5795constructorimpl(f14));
                }
                long j112 = jM5816DpOffsetYgX7TsA;
                if (i8 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                }
                int i1117 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i1118 = i3 << 3;
                m1290DropdownMenu4kj_NE(z, function0, modifier2, j112, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1117 | (458752 & i1118) | (i1118 & 3670016), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM5816DpOffsetYgX7TsA = j112;
            } else {
                if (i4 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    float f15 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f15), androidx.compose.ui.unit.Dp.m5795constructorimpl(f15));
                }
                long j113 = jM5816DpOffsetYgX7TsA;
                if (i8 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                }
                int i1119 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i11110 = i3 << 3;
                m1290DropdownMenu4kj_NE(z, function0, modifier2, j113, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1119 | (458752 & i11110) | (i11110 & 3670016), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM5816DpOffsetYgX7TsA = j113;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final long j114 = jM5816DpOffsetYgX7TsA;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11111) {
                        androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j114, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                if (composerStartRestartGroup.changed(modifier2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    jM5816DpOffsetYgX7TsA = j;
                    if (composerStartRestartGroup.changed(jM5816DpOffsetYgX7TsA)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        popupProperties2 = popupProperties;
                        if (composerStartRestartGroup.changed(popupProperties2)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 32) != 0) {
                        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i3 |= i10;
                    }
                    if ((74899 & i3) == 74898) {
                        if (i4 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            float f16 = 0;
                            jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f16), androidx.compose.ui.unit.Dp.m5795constructorimpl(f16));
                        }
                        long j115 = jM5816DpOffsetYgX7TsA;
                        if (i8 != 0) {
                            popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                        }
                        int i11111 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                        int i11112 = i3 << 3;
                        m1290DropdownMenu4kj_NE(z, function0, modifier2, j115, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i11111 | (458752 & i11112) | (i11112 & 3670016), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM5816DpOffsetYgX7TsA = j115;
                    } else {
                        if (i4 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i6 != 0) {
                            float f17 = 0;
                            jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f17), androidx.compose.ui.unit.Dp.m5795constructorimpl(f17));
                        }
                        long j116 = jM5816DpOffsetYgX7TsA;
                        if (i8 != 0) {
                            popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                        }
                        int i11113 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                        int i11114 = i3 << 3;
                        m1290DropdownMenu4kj_NE(z, function0, modifier2, j116, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i11113 | (458752 & i11114) | (i11114 & 3670016), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier2;
                        popupProperties4 = popupProperties3;
                        jM5816DpOffsetYgX7TsA = j116;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final long j117 = jM5816DpOffsetYgX7TsA;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11115) {
                                androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j117, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                popupProperties2 = popupProperties;
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f18 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f18), androidx.compose.ui.unit.Dp.m5795constructorimpl(f18));
                    }
                    long j118 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i11115 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i11116 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j118, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i11115 | (458752 & i11116) | (i11116 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j118;
                } else {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f19 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f19), androidx.compose.ui.unit.Dp.m5795constructorimpl(f19));
                    }
                    long j119 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i11117 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i11118 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j119, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i11117 | (458752 & i11118) | (i11118 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j119;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final long j1110 = jM5816DpOffsetYgX7TsA;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11119) {
                            androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j1110, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            jM5816DpOffsetYgX7TsA = j;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerStartRestartGroup.changed(popupProperties2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f110 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f110), androidx.compose.ui.unit.Dp.m5795constructorimpl(f110));
                    }
                    long j1111 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i11119 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i111110 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j1111, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i11119 | (458752 & i111110) | (i111110 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j1111;
                } else {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f111 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f111), androidx.compose.ui.unit.Dp.m5795constructorimpl(f111));
                    }
                    long j1112 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i111111 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i111112 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j1112, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i111111 | (458752 & i111112) | (i111112 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j1112;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final long j1113 = jM5816DpOffsetYgX7TsA;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i111113) {
                            androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j1113, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            popupProperties2 = popupProperties;
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i4 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    float f112 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f112), androidx.compose.ui.unit.Dp.m5795constructorimpl(f112));
                }
                long j1114 = jM5816DpOffsetYgX7TsA;
                if (i8 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                }
                int i111113 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i111114 = i3 << 3;
                m1290DropdownMenu4kj_NE(z, function0, modifier2, j1114, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i111113 | (458752 & i111114) | (i111114 & 3670016), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM5816DpOffsetYgX7TsA = j1114;
            } else {
                if (i4 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    float f113 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f113), androidx.compose.ui.unit.Dp.m5795constructorimpl(f113));
                }
                long j1115 = jM5816DpOffsetYgX7TsA;
                if (i8 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                }
                int i111115 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i111116 = i3 << 3;
                m1290DropdownMenu4kj_NE(z, function0, modifier2, j1115, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i111115 | (458752 & i111116) | (i111116 & 3670016), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM5816DpOffsetYgX7TsA = j1115;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final long j1116 = jM5816DpOffsetYgX7TsA;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i111117) {
                        androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j1116, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                jM5816DpOffsetYgX7TsA = j;
                if (composerStartRestartGroup.changed(jM5816DpOffsetYgX7TsA)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerStartRestartGroup.changed(popupProperties2)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i2 & 32) != 0) {
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i3 |= i10;
                }
                if ((74899 & i3) == 74898) {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f114 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f114), androidx.compose.ui.unit.Dp.m5795constructorimpl(f114));
                    }
                    long j1117 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i111117 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i111118 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j1117, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i111117 | (458752 & i111118) | (i111118 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j1117;
                } else {
                    if (i4 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i6 != 0) {
                        float f115 = 0;
                        jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f115), androidx.compose.ui.unit.Dp.m5795constructorimpl(f115));
                    }
                    long j1118 = jM5816DpOffsetYgX7TsA;
                    if (i8 != 0) {
                        popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                    }
                    int i111119 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                    int i1111110 = i3 << 3;
                    m1290DropdownMenu4kj_NE(z, function0, modifier2, j1118, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i111119 | (458752 & i1111110) | (i1111110 & 3670016), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier2;
                    popupProperties4 = popupProperties3;
                    jM5816DpOffsetYgX7TsA = j1118;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final long j1119 = jM5816DpOffsetYgX7TsA;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i1111111) {
                            androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j1119, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            popupProperties2 = popupProperties;
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i4 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    float f116 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f116), androidx.compose.ui.unit.Dp.m5795constructorimpl(f116));
                }
                long j11110 = jM5816DpOffsetYgX7TsA;
                if (i8 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                }
                int i1111111 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i1111112 = i3 << 3;
                m1290DropdownMenu4kj_NE(z, function0, modifier2, j11110, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1111111 | (458752 & i1111112) | (i1111112 & 3670016), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM5816DpOffsetYgX7TsA = j11110;
            } else {
                if (i4 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    float f117 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f117), androidx.compose.ui.unit.Dp.m5795constructorimpl(f117));
                }
                long j11111 = jM5816DpOffsetYgX7TsA;
                if (i8 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                }
                int i1111113 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i1111114 = i3 << 3;
                m1290DropdownMenu4kj_NE(z, function0, modifier2, j11111, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1111113 | (458752 & i1111114) | (i1111114 & 3670016), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM5816DpOffsetYgX7TsA = j11111;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final long j11112 = jM5816DpOffsetYgX7TsA;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i1111115) {
                        androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j11112, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        jM5816DpOffsetYgX7TsA = j;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                popupProperties2 = popupProperties;
                if (composerStartRestartGroup.changed(popupProperties2)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i3 |= i10;
            }
            if ((74899 & i3) == 74898) {
                if (i4 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    float f118 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f118), androidx.compose.ui.unit.Dp.m5795constructorimpl(f118));
                }
                long j11113 = jM5816DpOffsetYgX7TsA;
                if (i8 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                }
                int i1111115 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i1111116 = i3 << 3;
                m1290DropdownMenu4kj_NE(z, function0, modifier2, j11113, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1111115 | (458752 & i1111116) | (i1111116 & 3670016), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM5816DpOffsetYgX7TsA = j11113;
            } else {
                if (i4 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i6 != 0) {
                    float f119 = 0;
                    jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f119), androidx.compose.ui.unit.Dp.m5795constructorimpl(f119));
                }
                long j11114 = jM5816DpOffsetYgX7TsA;
                if (i8 != 0) {
                    popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
                }
                int i1111117 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
                int i1111118 = i3 << 3;
                m1290DropdownMenu4kj_NE(z, function0, modifier2, j11114, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1111117 | (458752 & i1111118) | (i1111118 & 3670016), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier2;
                popupProperties4 = popupProperties3;
                jM5816DpOffsetYgX7TsA = j11114;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final long j11115 = jM5816DpOffsetYgX7TsA;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i1111119) {
                        androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j11115, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        popupProperties2 = popupProperties;
        if ((i2 & 32) != 0) {
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i3 |= i10;
        }
        if ((74899 & i3) == 74898) {
            if (i4 != 0) {
                modifier2 = androidx.compose.ui.Modifier.INSTANCE;
            }
            if (i6 != 0) {
                float f1110 = 0;
                jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f1110), androidx.compose.ui.unit.Dp.m5795constructorimpl(f1110));
            }
            long j11116 = jM5816DpOffsetYgX7TsA;
            if (i8 != 0) {
                popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
            } else {
                popupProperties3 = popupProperties2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
            }
            int i1111119 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
            int i11111110 = i3 << 3;
            m1290DropdownMenu4kj_NE(z, function0, modifier2, j11116, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i1111119 | (458752 & i11111110) | (i11111110 & 3670016), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            popupProperties4 = popupProperties3;
            jM5816DpOffsetYgX7TsA = j11116;
        } else {
            if (i4 != 0) {
                modifier2 = androidx.compose.ui.Modifier.INSTANCE;
            }
            if (i6 != 0) {
                float f1111 = 0;
                jM5816DpOffsetYgX7TsA = androidx.compose.ui.unit.DpKt.m5816DpOffsetYgX7TsA(androidx.compose.ui.unit.Dp.m5795constructorimpl(f1111), androidx.compose.ui.unit.Dp.m5795constructorimpl(f1111));
            }
            long j11117 = jM5816DpOffsetYgX7TsA;
            if (i8 != 0) {
                popupProperties3 = new androidx.compose.ui.window.PopupProperties(true, false, false, null, false, false, 62, null);
            } else {
                popupProperties3 = popupProperties2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(354826666, i3, -1, "androidx.compose.material3.DropdownMenu (AndroidMenu.android.kt:141)");
            }
            int i11111111 = (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168);
            int i11111112 = i3 << 3;
            m1290DropdownMenu4kj_NE(z, function0, modifier2, j11117, androidx.compose.foundation.ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), popupProperties3, function3, composerStartRestartGroup, i11111111 | (458752 & i11111112) | (i11111112 & 3670016), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier3 = modifier2;
            popupProperties4 = popupProperties3;
            jM5816DpOffsetYgX7TsA = j11117;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final long j11118 = jM5816DpOffsetYgX7TsA;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt$DropdownMenu$3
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i11111113) {
                    androidx.compose.material3.AndroidMenu_androidKt.m1291DropdownMenuILWXrKs(z, function0, modifier3, j11118, popupProperties4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0135  */
    /* JADX WARN: Code duplicated, block: B:107:0x013f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x015a  */
    /* JADX WARN: Code duplicated, block: B:116:0x015f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0164  */
    /* JADX WARN: Code duplicated, block: B:122:0x0168  */
    /* JADX WARN: Code duplicated, block: B:124:0x016b  */
    /* JADX WARN: Code duplicated, block: B:125:0x016d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0172  */
    /* JADX WARN: Code duplicated, block: B:129:0x017b  */
    /* JADX WARN: Code duplicated, block: B:131:0x017e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0185  */
    /* JADX WARN: Code duplicated, block: B:134:0x0189  */
    /* JADX WARN: Code duplicated, block: B:136:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:144:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:148:0x020c  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00df  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:96:0x010e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    public static final void DropdownMenuItem(final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, androidx.compose.ui.Modifier modifier, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, boolean z, androidx.compose.material3.MenuItemColors menuItemColors, androidx.compose.foundation.layout.PaddingValues paddingValues, androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5;
        int i7;
        int i8;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function6;
        int i9;
        int i10;
        boolean z2;
        int i11;
        androidx.compose.material3.MenuItemColors menuItemColors2;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.Modifier.Companion companion;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7;
        boolean z3;
        androidx.compose.material3.MenuItemColors menuItemColorsItemColors;
        androidx.compose.foundation.layout.PaddingValues dropdownMenuItemContentPadding;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource2;
        java.lang.Object objRememberedValue;
        final androidx.compose.ui.Modifier modifier2;
        final boolean z4;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function8;
        final androidx.compose.material3.MenuItemColors menuItemColors3;
        final androidx.compose.foundation.layout.PaddingValues paddingValues2;
        final androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(1826340448);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(DropdownMenuItem)P(7,6,5,4,8,2)186@8615L12,188@8760L39,190@8809L319:AndroidMenu.android.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    if (composerStartRestartGroup.changed(modifier)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function5 = function3;
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            function6 = function4;
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        i10 = i2 & 32;
                        if (i10 != 0) {
                            if ((196608 & i) == 0) {
                                z2 = z;
                                if (composerStartRestartGroup.changed(z2)) {
                                    i11 = 131072;
                                } else {
                                    i11 = 65536;
                                }
                                i3 |= i11;
                            }
                            if ((1572864 & i) == 0) {
                                if ((i2 & 64) == 0) {
                                    menuItemColors2 = menuItemColors;
                                    int i16 = composerStartRestartGroup.changed(menuItemColors2) ? 1048576 : 524288;
                                    i3 |= i16;
                                } else {
                                    menuItemColors2 = menuItemColors;
                                }
                                i3 |= i16;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i12 = i2 & 128;
                            if (i12 != 0) {
                                i3 |= 12582912;
                            } else if ((i & 12582912) == 0) {
                                if (composerStartRestartGroup.changed(paddingValues)) {
                                    i13 = 8388608;
                                } else {
                                    i13 = 4194304;
                                }
                                i3 |= i13;
                            }
                            i14 = i2 & 256;
                            if (i14 != 0) {
                                i3 |= 100663296;
                            } else if ((i & 100663296) == 0) {
                                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                    i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                                } else {
                                    i15 = 33554432;
                                }
                                i3 |= i15;
                            }
                            if ((i3 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.startDefaults();
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i4 != 0) {
                                        companion = androidx.compose.ui.Modifier.INSTANCE;
                                    } else {
                                        companion = modifier;
                                    }
                                    if (i6 != 0) {
                                        function5 = null;
                                    }
                                    function7 = i8 == 0 ? function6 : null;
                                    if (i10 != 0) {
                                        z3 = true;
                                    } else {
                                        z3 = z2;
                                    }
                                    if ((i2 & 64) != 0) {
                                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                        i3 &= -3670017;
                                    } else {
                                        menuItemColorsItemColors = menuItemColors2;
                                    }
                                    if (i12 != 0) {
                                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                    } else {
                                        dropdownMenuItemContentPadding = paddingValues;
                                    }
                                    if (i14 != 0) {
                                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                        }
                                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                        composerStartRestartGroup.endReplaceableGroup();
                                    } else {
                                        mutableInteractionSource2 = mutableInteractionSource;
                                    }
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i2 & 64) != 0) {
                                        i3 &= -3670017;
                                    }
                                    companion = modifier;
                                    dropdownMenuItemContentPadding = paddingValues;
                                    mutableInteractionSource2 = mutableInteractionSource;
                                    function7 = function6;
                                    z3 = z2;
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                                }
                                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                                modifier2 = companion;
                                z4 = z3;
                                function8 = function5;
                                menuItemColors3 = menuItemColorsItemColors;
                                paddingValues2 = dropdownMenuItemContentPadding;
                                mutableInteractionSource3 = mutableInteractionSource2;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                modifier2 = modifier;
                                mutableInteractionSource3 = mutableInteractionSource;
                                function8 = function5;
                                function7 = function6;
                                z4 = z2;
                                menuItemColors3 = menuItemColors2;
                                paddingValues2 = paddingValues;
                            }
                            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                                    public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                        androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                    }
                                });
                            }
                        }
                        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        z2 = z;
                        if ((1572864 & i) == 0) {
                            if ((i2 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerStartRestartGroup.changed(menuItemColors2)) {
                                }
                                i3 |= i16;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(paddingValues)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i3 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                            } else {
                                i15 = 33554432;
                            }
                            i3 |= i15;
                        }
                        if ((i3 & 38347923) == 38347922) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                    androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    function6 = function4;
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z2 = z;
                            if (composerStartRestartGroup.changed(z2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i3 |= i11;
                        }
                        if ((1572864 & i) == 0) {
                            if ((i2 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerStartRestartGroup.changed(menuItemColors2)) {
                                }
                                i3 |= i16;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(paddingValues)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i3 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                            } else {
                                i15 = 33554432;
                            }
                            i3 |= i15;
                        }
                        if ((i3 & 38347923) == 38347922) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                    androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    z2 = z;
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 3072;
                function5 = function3;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function6 = function4;
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z2 = z;
                            if (composerStartRestartGroup.changed(z2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i3 |= i11;
                        }
                        if ((1572864 & i) == 0) {
                            if ((i2 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerStartRestartGroup.changed(menuItemColors2)) {
                                }
                                i3 |= i16;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(paddingValues)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i3 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                            } else {
                                i15 = 33554432;
                            }
                            i3 |= i15;
                        }
                        if ((i3 & 38347923) == 38347922) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                    androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    z2 = z;
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function6 = function4;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z2 = z;
                        if (composerStartRestartGroup.changed(z2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z2 = z;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function5 = function3;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function6 = function4;
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z2 = z;
                            if (composerStartRestartGroup.changed(z2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i3 |= i11;
                        }
                        if ((1572864 & i) == 0) {
                            if ((i2 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerStartRestartGroup.changed(menuItemColors2)) {
                                }
                                i3 |= i16;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(paddingValues)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i3 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                            } else {
                                i15 = 33554432;
                            }
                            i3 |= i15;
                        }
                        if ((i3 & 38347923) == 38347922) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                    androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    z2 = z;
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function6 = function4;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z2 = z;
                        if (composerStartRestartGroup.changed(z2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z2 = z;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            function5 = function3;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function6 = function4;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z2 = z;
                        if (composerStartRestartGroup.changed(z2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z2 = z;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function6 = function4;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z2 = z;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerStartRestartGroup.changed(menuItemColors2)) {
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i3 |= i16;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(paddingValues)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i14 = i2 & 256;
            if (i14 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i15 = 33554432;
                }
                i3 |= i15;
            }
            if ((i3 & 38347923) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                        androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changed(modifier)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function5 = function3;
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function6 = function4;
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 32;
                    if (i10 != 0) {
                        if ((196608 & i) == 0) {
                            z2 = z;
                            if (composerStartRestartGroup.changed(z2)) {
                                i11 = 131072;
                            } else {
                                i11 = 65536;
                            }
                            i3 |= i11;
                        }
                        if ((1572864 & i) == 0) {
                            if ((i2 & 64) == 0) {
                                menuItemColors2 = menuItemColors;
                                if (composerStartRestartGroup.changed(menuItemColors2)) {
                                }
                                i3 |= i16;
                            } else {
                                menuItemColors2 = menuItemColors;
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i12 = i2 & 128;
                        if (i12 != 0) {
                            i3 |= 12582912;
                        } else if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(paddingValues)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i14 = i2 & 256;
                        if (i14 != 0) {
                            i3 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                                i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                            } else {
                                i15 = 33554432;
                            }
                            i3 |= i15;
                        }
                        if ((i3 & 38347923) == 38347922) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            } else {
                                if (i4 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier;
                                }
                                if (i6 != 0) {
                                    function5 = null;
                                }
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                    z3 = true;
                                } else {
                                    z3 = z2;
                                }
                                if ((i2 & 64) != 0) {
                                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                    i3 &= -3670017;
                                } else {
                                    menuItemColorsItemColors = menuItemColors2;
                                }
                                if (i12 != 0) {
                                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                                } else {
                                    dropdownMenuItemContentPadding = paddingValues;
                                }
                                if (i14 != 0) {
                                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                    }
                                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                    composerStartRestartGroup.endReplaceableGroup();
                                } else {
                                    mutableInteractionSource2 = mutableInteractionSource;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                            }
                            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = companion;
                            z4 = z3;
                            function8 = function5;
                            menuItemColors3 = menuItemColorsItemColors;
                            paddingValues2 = dropdownMenuItemContentPadding;
                            mutableInteractionSource3 = mutableInteractionSource2;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                                public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                    androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                                }
                            });
                        }
                    }
                    i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    z2 = z;
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 24576;
                function6 = function4;
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z2 = z;
                        if (composerStartRestartGroup.changed(z2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z2 = z;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            function5 = function3;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function6 = function4;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z2 = z;
                        if (composerStartRestartGroup.changed(z2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z2 = z;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function6 = function4;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z2 = z;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerStartRestartGroup.changed(menuItemColors2)) {
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i3 |= i16;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(paddingValues)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i14 = i2 & 256;
            if (i14 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i15 = 33554432;
                }
                i3 |= i15;
            }
            if ((i3 & 38347923) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                        androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function5 = function3;
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function6 = function4;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 32;
                if (i10 != 0) {
                    if ((196608 & i) == 0) {
                        z2 = z;
                        if (composerStartRestartGroup.changed(z2)) {
                            i11 = 131072;
                        } else {
                            i11 = 65536;
                        }
                        i3 |= i11;
                    }
                    if ((1572864 & i) == 0) {
                        if ((i2 & 64) == 0) {
                            menuItemColors2 = menuItemColors;
                            if (composerStartRestartGroup.changed(menuItemColors2)) {
                            }
                            i3 |= i16;
                        } else {
                            menuItemColors2 = menuItemColors;
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i12 = i2 & 128;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(paddingValues)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i2 & 256;
                    if (i14 != 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                            i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i15 = 33554432;
                        }
                        i3 |= i15;
                    }
                    if ((i3 & 38347923) == 38347922) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        } else {
                            if (i4 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i6 != 0) {
                                function5 = null;
                            }
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                                z3 = true;
                            } else {
                                z3 = z2;
                            }
                            if ((i2 & 64) != 0) {
                                menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                                i3 &= -3670017;
                            } else {
                                menuItemColorsItemColors = menuItemColors2;
                            }
                            if (i12 != 0) {
                                dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                            } else {
                                dropdownMenuItemContentPadding = paddingValues;
                            }
                            if (i14 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(1989948114);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                                composerStartRestartGroup.endReplaceableGroup();
                            } else {
                                mutableInteractionSource2 = mutableInteractionSource;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                        }
                        androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z4 = z3;
                        function8 = function5;
                        menuItemColors3 = menuItemColorsItemColors;
                        paddingValues2 = dropdownMenuItemContentPadding;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                                androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z2 = z;
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            function6 = function4;
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z2 = z;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerStartRestartGroup.changed(menuItemColors2)) {
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i3 |= i16;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(paddingValues)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i14 = i2 & 256;
            if (i14 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i15 = 33554432;
                }
                i3 |= i15;
            }
            if ((i3 & 38347923) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                        androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        function5 = function3;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                function6 = function4;
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            i10 = i2 & 32;
            if (i10 != 0) {
                if ((196608 & i) == 0) {
                    z2 = z;
                    if (composerStartRestartGroup.changed(z2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i3 |= i11;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        menuItemColors2 = menuItemColors;
                        if (composerStartRestartGroup.changed(menuItemColors2)) {
                        }
                        i3 |= i16;
                    } else {
                        menuItemColors2 = menuItemColors;
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i12 = i2 & 128;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(paddingValues)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i2 & 256;
                if (i14 != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                        i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i15 = 33554432;
                    }
                    i3 |= i15;
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    } else {
                        if (i4 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i6 != 0) {
                            function5 = null;
                        }
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                            z3 = true;
                        } else {
                            z3 = z2;
                        }
                        if ((i2 & 64) != 0) {
                            menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                            i3 &= -3670017;
                        } else {
                            menuItemColorsItemColors = menuItemColors2;
                        }
                        if (i12 != 0) {
                            dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                        } else {
                            dropdownMenuItemContentPadding = paddingValues;
                        }
                        if (i14 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(1989948114);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                    }
                    androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z4 = z3;
                    function8 = function5;
                    menuItemColors3 = menuItemColorsItemColors;
                    paddingValues2 = dropdownMenuItemContentPadding;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                            androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z2 = z;
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerStartRestartGroup.changed(menuItemColors2)) {
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i3 |= i16;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(paddingValues)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i14 = i2 & 256;
            if (i14 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i15 = 33554432;
                }
                i3 |= i15;
            }
            if ((i3 & 38347923) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                        androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        function6 = function4;
        i10 = i2 & 32;
        if (i10 != 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                if (composerStartRestartGroup.changed(z2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i3 |= i11;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    menuItemColors2 = menuItemColors;
                    if (composerStartRestartGroup.changed(menuItemColors2)) {
                    }
                    i3 |= i16;
                } else {
                    menuItemColors2 = menuItemColors;
                }
                i3 |= i16;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i12 = i2 & 128;
            if (i12 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(paddingValues)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i14 = i2 & 256;
            if (i14 != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                    i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i15 = 33554432;
                }
                i3 |= i15;
            }
            if ((i3 & 38347923) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                } else {
                    if (i4 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i6 != 0) {
                        function5 = null;
                    }
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    if ((i2 & 64) != 0) {
                        menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                        i3 &= -3670017;
                    } else {
                        menuItemColorsItemColors = menuItemColors2;
                    }
                    if (i12 != 0) {
                        dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                    } else {
                        dropdownMenuItemContentPadding = paddingValues;
                    }
                    if (i14 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(1989948114);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
                }
                androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z4 = z3;
                function8 = function5;
                menuItemColors3 = menuItemColorsItemColors;
                paddingValues2 = dropdownMenuItemContentPadding;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                        androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        z2 = z;
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                menuItemColors2 = menuItemColors;
                if (composerStartRestartGroup.changed(menuItemColors2)) {
                }
                i3 |= i16;
            } else {
                menuItemColors2 = menuItemColors;
            }
            i3 |= i16;
        } else {
            menuItemColors2 = menuItemColors;
        }
        i12 = i2 & 128;
        if (i12 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(paddingValues)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i3 |= i13;
        }
        i14 = i2 & 256;
        if (i14 != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(mutableInteractionSource)) {
                i15 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            } else {
                i15 = 33554432;
            }
            i3 |= i15;
        }
        if ((i3 & 38347923) == 38347922) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 == 0) {
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i2 & 64) != 0) {
                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    menuItemColorsItemColors = menuItemColors2;
                }
                if (i12 != 0) {
                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                } else {
                    dropdownMenuItemContentPadding = paddingValues;
                }
                if (i14 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i4 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 == 0) {
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i2 & 64) != 0) {
                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    menuItemColorsItemColors = menuItemColors2;
                }
                if (i12 != 0) {
                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                } else {
                    dropdownMenuItemContentPadding = paddingValues;
                }
                if (i14 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
            }
            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
            z4 = z3;
            function8 = function5;
            menuItemColors3 = menuItemColorsItemColors;
            paddingValues2 = dropdownMenuItemContentPadding;
            mutableInteractionSource3 = mutableInteractionSource2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 == 0) {
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i2 & 64) != 0) {
                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    menuItemColorsItemColors = menuItemColors2;
                }
                if (i12 != 0) {
                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                } else {
                    dropdownMenuItemContentPadding = paddingValues;
                }
                if (i14 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            } else {
                if (i4 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i6 != 0) {
                    function5 = null;
                }
                if (i8 == 0) {
                }
                if (i10 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if ((i2 & 64) != 0) {
                    menuItemColorsItemColors = androidx.compose.material3.MenuDefaults.INSTANCE.itemColors(composerStartRestartGroup, 6);
                    i3 &= -3670017;
                } else {
                    menuItemColorsItemColors = menuItemColors2;
                }
                if (i12 != 0) {
                    dropdownMenuItemContentPadding = androidx.compose.material3.MenuDefaults.INSTANCE.getDropdownMenuItemContentPadding();
                } else {
                    dropdownMenuItemContentPadding = paddingValues;
                }
                if (i14 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(1989948114);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):AndroidMenu.android.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableInteractionSource2 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1826340448, i3, -1, "androidx.compose.material3.DropdownMenuItem (AndroidMenu.android.kt:189)");
            }
            androidx.compose.material3.MenuKt.DropdownMenuItemContent(function2, function0, companion, function5, function7, z3, menuItemColorsItemColors, dropdownMenuItemContentPadding, mutableInteractionSource2, composerStartRestartGroup, (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (458752 & i3) | (3670016 & i3) | (29360128 & i3) | (i3 & 234881024));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
            z4 = z3;
            function8 = function5;
            menuItemColors3 = menuItemColorsItemColors;
            paddingValues2 = dropdownMenuItemContentPadding;
            mutableInteractionSource3 = mutableInteractionSource2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem.2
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i17) {
                    androidx.compose.material3.AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier2, function8, function7, z4, menuItemColors3, paddingValues2, mutableInteractionSource3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
