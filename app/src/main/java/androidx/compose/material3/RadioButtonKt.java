package androidx.compose.material3;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aM\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0014\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004¨\u0006\u0015"}, d2 = {"RadioAnimationDuration", "", "RadioButtonDotSize", "Landroidx/compose/ui/unit/Dp;", "F", "RadioButtonPadding", "RadioStrokeWidth", "RadioButton", "", "selected", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "colors", "Landroidx/compose/material3/RadioButtonColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/RadioButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RadioButtonKt {
    private static final int RadioAnimationDuration = 100;
    private static final float RadioButtonDotSize = androidx.compose.ui.unit.Dp.m5795constructorimpl(12);
    private static final float RadioButtonPadding;
    private static final float RadioStrokeWidth;

    /* JADX WARN: Code duplicated, block: B:102:0x0144  */
    /* JADX WARN: Code duplicated, block: B:103:0x014d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0190  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:114:0x0232  */
    /* JADX WARN: Code duplicated, block: B:116:0x023a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0253  */
    /* JADX WARN: Code duplicated, block: B:123:0x0261  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0109  */
    /* JADX WARN: Code duplicated, block: B:94:0x011e  */
    /* JADX WARN: Code duplicated, block: B:96:0x012e  */
    /* JADX WARN: Code duplicated, block: B:99:0x013b  */
    public static final void RadioButton(final boolean z, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, androidx.compose.ui.Modifier modifier, boolean z2, androidx.compose.material3.RadioButtonColors radioButtonColors, androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.Modifier modifier2;
        int i4;
        boolean z3;
        int i5;
        androidx.compose.material3.RadioButtonColors radioButtonColorsColors;
        int i6;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource2;
        int i7;
        androidx.compose.ui.Modifier.Companion companion;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource3;
        androidx.compose.ui.Modifier modifier3;
        java.lang.Object objRememberedValue;
        boolean z4;
        float fM5795constructorimpl;
        final androidx.compose.runtime.State<androidx.compose.ui.unit.Dp> stateM177animateDpAsStateAjpBEmI;
        final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateRadioColor$material3_release;
        boolean z5;
        androidx.compose.ui.Modifier.Companion companionM867selectableO2vRcR0;
        androidx.compose.ui.Modifier.Companion companionMinimumInteractiveComponentSize;
        boolean zChanged;
        java.lang.Object objRememberedValue2;
        final androidx.compose.material3.RadioButtonColors radioButtonColors2;
        final boolean z6;
        final androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(408580840);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(RadioButton)P(5,4,3,1)77@3753L8,78@3813L39,80@3877L164,84@4070L29,115@5122L415,102@4704L833:RadioButton.kt#uh7d8r");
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
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z2;
                    if (composerStartRestartGroup.changed(z3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        radioButtonColorsColors = radioButtonColors;
                        int i9 = composerStartRestartGroup.changed(radioButtonColorsColors) ? 16384 : 8192;
                        i3 |= i9;
                    } else {
                        radioButtonColorsColors = radioButtonColors;
                    }
                    i3 |= i9;
                } else {
                    radioButtonColorsColors = radioButtonColors;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((74899 & i3) == 74898 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i8 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i4 != 0) {
                                z3 = true;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                                radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            }
                            if (i6 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(735546075);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                modifier3 = companion;
                                mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                                modifier3 = companion;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                            }
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = modifier2;
                        }
                        z4 = z3;
                        androidx.compose.material3.RadioButtonColors radioButtonColors3 = radioButtonColorsColors;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                        }
                        if (z) {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                        } else {
                            fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                        }
                        stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                        stateRadioColor$material3_release = radioButtonColors3.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                        composerStartRestartGroup.startReplaceableGroup(735546399);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                        if (function0 != null) {
                            z5 = z4;
                            companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                        } else {
                            z5 = z4;
                            companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        if (function0 != null) {
                            companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                        } else {
                            companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                        composerStartRestartGroup.startReplaceableGroup(735547384);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    invoke2(drawScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                    float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                    float f2 = 2;
                                    float f3 = f / f2;
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                    if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                        androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                    }
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier3;
                        radioButtonColors2 = radioButtonColors3;
                        z6 = z5;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        composerStartRestartGroup = composerStartRestartGroup;
                        z6 = z3;
                        radioButtonColors2 = radioButtonColorsColors;
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt.RadioButton.3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                                androidx.compose.material3.RadioButtonKt.RadioButton(z, function0, modifier2, z6, radioButtonColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((74899 & i3) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    } else {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    }
                    z4 = z3;
                    androidx.compose.material3.RadioButtonColors radioButtonColors4 = radioButtonColorsColors;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                    }
                    if (z) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                    } else {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                    stateRadioColor$material3_release = radioButtonColors4.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                    composerStartRestartGroup.startReplaceableGroup(735546399);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                    if (function0 != null) {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                    } else {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function0 != null) {
                        companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                    } else {
                        companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs2 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                    composerStartRestartGroup.startReplaceableGroup(735547384);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs2, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                    radioButtonColors2 = radioButtonColors4;
                    z6 = z5;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    } else {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    }
                    z4 = z3;
                    androidx.compose.material3.RadioButtonColors radioButtonColors5 = radioButtonColorsColors;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                    }
                    if (z) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                    } else {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                    stateRadioColor$material3_release = radioButtonColors5.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                    composerStartRestartGroup.startReplaceableGroup(735546399);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                    if (function0 != null) {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                    } else {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function0 != null) {
                        companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                    } else {
                        companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs3 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                    composerStartRestartGroup.startReplaceableGroup(735547384);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs3, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                    radioButtonColors2 = radioButtonColors5;
                    z6 = z5;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt.RadioButton.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.material3.RadioButtonKt.RadioButton(z, function0, modifier2, z6, radioButtonColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            z3 = z2;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    radioButtonColorsColors = radioButtonColors;
                    if (composerStartRestartGroup.changed(radioButtonColorsColors)) {
                    }
                    i3 |= i9;
                } else {
                    radioButtonColorsColors = radioButtonColors;
                }
                i3 |= i9;
            } else {
                radioButtonColorsColors = radioButtonColors;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    } else {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    }
                    z4 = z3;
                    androidx.compose.material3.RadioButtonColors radioButtonColors6 = radioButtonColorsColors;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                    }
                    if (z) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                    } else {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                    stateRadioColor$material3_release = radioButtonColors6.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                    composerStartRestartGroup.startReplaceableGroup(735546399);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                    if (function0 != null) {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                    } else {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function0 != null) {
                        companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                    } else {
                        companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs4 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                    composerStartRestartGroup.startReplaceableGroup(735547384);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs4, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                    radioButtonColors2 = radioButtonColors6;
                    z6 = z5;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    } else {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    }
                    z4 = z3;
                    androidx.compose.material3.RadioButtonColors radioButtonColors7 = radioButtonColorsColors;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                    }
                    if (z) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                    } else {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                    stateRadioColor$material3_release = radioButtonColors7.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                    composerStartRestartGroup.startReplaceableGroup(735546399);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                    if (function0 != null) {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                    } else {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function0 != null) {
                        companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                    } else {
                        companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs5 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                    composerStartRestartGroup.startReplaceableGroup(735547384);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs5, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                    radioButtonColors2 = radioButtonColors7;
                    z6 = z5;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt.RadioButton.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.material3.RadioButtonKt.RadioButton(z, function0, modifier2, z6, radioButtonColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((74899 & i3) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                }
                z4 = z3;
                androidx.compose.material3.RadioButtonColors radioButtonColors8 = radioButtonColorsColors;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                }
                if (z) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                } else {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                stateRadioColor$material3_release = radioButtonColors8.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(735546399);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                if (function0 != null) {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                } else {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                }
                composerStartRestartGroup.endReplaceableGroup();
                if (function0 != null) {
                    companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                } else {
                    companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                }
                androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs6 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                composerStartRestartGroup.startReplaceableGroup(735547384);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs6, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                radioButtonColors2 = radioButtonColors8;
                z6 = z5;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                }
                z4 = z3;
                androidx.compose.material3.RadioButtonColors radioButtonColors9 = radioButtonColorsColors;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                }
                if (z) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                } else {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                stateRadioColor$material3_release = radioButtonColors9.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(735546399);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                if (function0 != null) {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                } else {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                }
                composerStartRestartGroup.endReplaceableGroup();
                if (function0 != null) {
                    companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                } else {
                    companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                }
                androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs7 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                composerStartRestartGroup.startReplaceableGroup(735547384);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs7, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                radioButtonColors2 = radioButtonColors9;
                z6 = z5;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt.RadioButton.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                        androidx.compose.material3.RadioButtonKt.RadioButton(z, function0, modifier2, z6, radioButtonColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                if (composerStartRestartGroup.changed(z3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    radioButtonColorsColors = radioButtonColors;
                    if (composerStartRestartGroup.changed(radioButtonColorsColors)) {
                    }
                    i3 |= i9;
                } else {
                    radioButtonColorsColors = radioButtonColors;
                }
                i3 |= i9;
            } else {
                radioButtonColorsColors = radioButtonColors;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    } else {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    }
                    z4 = z3;
                    androidx.compose.material3.RadioButtonColors radioButtonColors10 = radioButtonColorsColors;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                    }
                    if (z) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                    } else {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                    stateRadioColor$material3_release = radioButtonColors10.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                    composerStartRestartGroup.startReplaceableGroup(735546399);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                    if (function0 != null) {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                    } else {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function0 != null) {
                        companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                    } else {
                        companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs8 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                    composerStartRestartGroup.startReplaceableGroup(735547384);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs8, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                    radioButtonColors2 = radioButtonColors10;
                    z6 = z5;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    } else {
                        if (i8 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z3 = true;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                            radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        }
                        if (i6 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(735546075);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            modifier3 = companion;
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                            modifier3 = companion;
                        }
                    }
                    z4 = z3;
                    androidx.compose.material3.RadioButtonColors radioButtonColors11 = radioButtonColorsColors;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                    }
                    if (z) {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                    } else {
                        fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                    }
                    stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                    stateRadioColor$material3_release = radioButtonColors11.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                    composerStartRestartGroup.startReplaceableGroup(735546399);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                    if (function0 != null) {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                    } else {
                        z5 = z4;
                        companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function0 != null) {
                        companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                    } else {
                        companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs9 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                    composerStartRestartGroup.startReplaceableGroup(735547384);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                invoke2(drawScope);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                                float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                                float f2 = 2;
                                float f3 = f / f2;
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                    androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                                }
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs9, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier3;
                    radioButtonColors2 = radioButtonColors11;
                    z6 = z5;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt.RadioButton.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                            androidx.compose.material3.RadioButtonKt.RadioButton(z, function0, modifier2, z6, radioButtonColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((74899 & i3) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                }
                z4 = z3;
                androidx.compose.material3.RadioButtonColors radioButtonColors12 = radioButtonColorsColors;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                }
                if (z) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                } else {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                stateRadioColor$material3_release = radioButtonColors12.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(735546399);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                if (function0 != null) {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                } else {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                }
                composerStartRestartGroup.endReplaceableGroup();
                if (function0 != null) {
                    companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                } else {
                    companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                }
                androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs10 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                composerStartRestartGroup.startReplaceableGroup(735547384);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs10, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                radioButtonColors2 = radioButtonColors12;
                z6 = z5;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                }
                z4 = z3;
                androidx.compose.material3.RadioButtonColors radioButtonColors13 = radioButtonColorsColors;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                }
                if (z) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                } else {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                stateRadioColor$material3_release = radioButtonColors13.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(735546399);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                if (function0 != null) {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                } else {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                }
                composerStartRestartGroup.endReplaceableGroup();
                if (function0 != null) {
                    companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                } else {
                    companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                }
                androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs11 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                composerStartRestartGroup.startReplaceableGroup(735547384);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs11, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                radioButtonColors2 = radioButtonColors13;
                z6 = z5;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt.RadioButton.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                        androidx.compose.material3.RadioButtonKt.RadioButton(z, function0, modifier2, z6, radioButtonColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                radioButtonColorsColors = radioButtonColors;
                if (composerStartRestartGroup.changed(radioButtonColorsColors)) {
                }
                i3 |= i9;
            } else {
                radioButtonColorsColors = radioButtonColors;
            }
            i3 |= i9;
        } else {
            radioButtonColorsColors = radioButtonColors;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((74899 & i3) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                }
                z4 = z3;
                androidx.compose.material3.RadioButtonColors radioButtonColors14 = radioButtonColorsColors;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                }
                if (z) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                } else {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                stateRadioColor$material3_release = radioButtonColors14.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(735546399);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                if (function0 != null) {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                } else {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                }
                composerStartRestartGroup.endReplaceableGroup();
                if (function0 != null) {
                    companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                } else {
                    companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                }
                androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs12 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                composerStartRestartGroup.startReplaceableGroup(735547384);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs12, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                radioButtonColors2 = radioButtonColors14;
                z6 = z5;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                } else {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    }
                    if (i6 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(735546075);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        modifier3 = companion;
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                        modifier3 = companion;
                    }
                }
                z4 = z3;
                androidx.compose.material3.RadioButtonColors radioButtonColors15 = radioButtonColorsColors;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
                }
                if (z) {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
                } else {
                    fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
                }
                stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
                stateRadioColor$material3_release = radioButtonColors15.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(735546399);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
                if (function0 != null) {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
                } else {
                    z5 = z4;
                    companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
                }
                composerStartRestartGroup.endReplaceableGroup();
                if (function0 != null) {
                    companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
                } else {
                    companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
                }
                androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs13 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
                composerStartRestartGroup.startReplaceableGroup(735547384);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            invoke2(drawScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                            float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                            float f2 = 2;
                            float f3 = f / f2;
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                                androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs13, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
                radioButtonColors2 = radioButtonColors15;
                z6 = z5;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt.RadioButton.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                        androidx.compose.material3.RadioButtonKt.RadioButton(z, function0, modifier2, z6, radioButtonColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((74899 & i3) == 74898) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(735546075);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    modifier3 = companion;
                    mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                    modifier3 = companion;
                }
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(735546075);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    modifier3 = companion;
                    mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                    modifier3 = companion;
                }
            }
            z4 = z3;
            androidx.compose.material3.RadioButtonColors radioButtonColors16 = radioButtonColorsColors;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
            }
            if (z) {
                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
            } else {
                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
            }
            stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
            stateRadioColor$material3_release = radioButtonColors16.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
            composerStartRestartGroup.startReplaceableGroup(735546399);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
            if (function0 != null) {
                z5 = z4;
                companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
            } else {
                z5 = z4;
                companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
            }
            composerStartRestartGroup.endReplaceableGroup();
            if (function0 != null) {
                companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
            } else {
                companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
            }
            androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs14 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
            composerStartRestartGroup.startReplaceableGroup(735547384);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                        float f2 = 2;
                        float f3 = f / f2;
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                        if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                        float f2 = 2;
                        float f3 = f / f2;
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                        if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs14, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
            radioButtonColors2 = radioButtonColors16;
            z6 = z5;
            mutableInteractionSource4 = mutableInteractionSource3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(735546075);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    modifier3 = companion;
                    mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                    modifier3 = companion;
                }
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z3 = true;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    radioButtonColorsColors = androidx.compose.material3.RadioButtonDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                }
                if (i6 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(735546075);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    modifier3 = companion;
                    mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                    modifier3 = companion;
                }
            }
            z4 = z3;
            androidx.compose.material3.RadioButtonColors radioButtonColors17 = radioButtonColorsColors;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(408580840, i3, -1, "androidx.compose.material3.RadioButton (RadioButton.kt:79)");
            }
            if (z) {
                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(RadioButtonDotSize / 2);
            } else {
                fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(0);
            }
            stateM177animateDpAsStateAjpBEmI = androidx.compose.animation.core.AnimateAsStateKt.m177animateDpAsStateAjpBEmI(fM5795constructorimpl, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, null, 6, null), null, null, composerStartRestartGroup, 48, 12);
            stateRadioColor$material3_release = radioButtonColors17.radioColor$material3_release(z4, z, composerStartRestartGroup, ((i3 >> 6) & 896) | ((i3 >> 9) & 14) | ((i3 << 3) & 112));
            composerStartRestartGroup.startReplaceableGroup(735546399);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "94@4501L136");
            if (function0 != null) {
                z5 = z4;
                companionM867selectableO2vRcR0 = androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(androidx.compose.ui.Modifier.INSTANCE, z, mutableInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2835getStateLayerSizeD9Ej5fM() / 2), 0L, composerStartRestartGroup, 54, 4), z5, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5127getRadioButtono7Vup1c()), function0);
            } else {
                z5 = z4;
                companionM867selectableO2vRcR0 = androidx.compose.ui.Modifier.INSTANCE;
            }
            composerStartRestartGroup.endReplaceableGroup();
            if (function0 != null) {
                companionMinimumInteractiveComponentSize = androidx.compose.material3.InteractiveComponentSizeKt.minimumInteractiveComponentSize(androidx.compose.ui.Modifier.INSTANCE);
            } else {
                companionMinimumInteractiveComponentSize = androidx.compose.ui.Modifier.INSTANCE;
            }
            androidx.compose.ui.Modifier modifierM667requiredSize3ABfNKs15 = androidx.compose.foundation.layout.SizeKt.m667requiredSize3ABfNKs(androidx.compose.foundation.layout.PaddingKt.m626padding3ABfNKs(androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(modifier3.then(companionMinimumInteractiveComponentSize).then(companionM867selectableO2vRcR0), androidx.compose.ui.Alignment.INSTANCE.getCenter(), r0, 2, null), RadioButtonPadding), androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM());
            composerStartRestartGroup.startReplaceableGroup(735547384);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):RadioButton.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateRadioColor$material3_release) | composerStartRestartGroup.changed(stateM177animateDpAsStateAjpBEmI);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                        float f2 = 2;
                        float f3 = f / f2;
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                        if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt$RadioButton$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        invoke2(drawScope);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(androidx.compose.ui.graphics.drawscope.DrawScope drawScope) {
                        float f = drawScope.mo377toPx0680j_4(androidx.compose.material3.RadioButtonKt.RadioStrokeWidth);
                        float f2 = 2;
                        float f3 = f / f2;
                        androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.RadioButtonTokens.INSTANCE.m2834getIconSizeD9Ej5fM() / f2)) - f3, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                        if (androidx.compose.ui.unit.Dp.m5794compareTo0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl(), androidx.compose.ui.unit.Dp.m5795constructorimpl(0)) > 0) {
                            androidx.compose.ui.graphics.drawscope.DrawScope.m4005drawCircleVaOC9Bg$default(drawScope, stateRadioColor$material3_release.getValue().m3484unboximpl(), drawScope.mo377toPx0680j_4(stateM177animateDpAsStateAjpBEmI.getValue().m5809unboximpl()) - f3, 0L, 0.0f, androidx.compose.ui.graphics.drawscope.Fill.INSTANCE, null, 0, androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM667requiredSize3ABfNKs15, (kotlin.jvm.functions.Function1) objRememberedValue2, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
            radioButtonColors2 = radioButtonColors17;
            z6 = z5;
            mutableInteractionSource4 = mutableInteractionSource3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.RadioButtonKt.RadioButton.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i10) {
                    androidx.compose.material3.RadioButtonKt.RadioButton(z, function0, modifier2, z6, radioButtonColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    static {
        float f = 2;
        RadioButtonPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
        RadioStrokeWidth = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
    }
}
