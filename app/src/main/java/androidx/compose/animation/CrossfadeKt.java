package androidx.compose.animation;

/* JADX INFO: compiled from: Crossfade.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aN\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\f\u001aX\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\u000f\u001a\u0086\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n2&\u0010\t\u001a\"\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\u0010\u0010\u0017\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002X\u008a\u0084\u0002"}, d2 = {"Crossfade", "", "T", "targetState", "modifier", "Landroidx/compose/ui/Modifier;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "content", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "label", "", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/animation/core/Transition;", "contentKey", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "animation_release", "alpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CrossfadeKt {
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public static final <T> void Crossfade(final T t, androidx.compose.ui.Modifier modifier, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> finiteAnimationSpec, java.lang.String str, final kotlin.jvm.functions.Function3<? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        int i4;
        int i5;
        java.lang.String str2;
        int i6;
        int i7;
        androidx.compose.ui.Modifier.Companion companion;
        androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> finiteAnimationSpecTween$default;
        java.lang.String str3;
        final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> finiteAnimationSpec2;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-310686752);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Crossfade)P(4,3!1,2)55@2280L36,56@2332L53:Crossfade.kt#xbi5r1");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(t) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 112) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                i3 |= 128;
            }
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 7168) == 0) {
                    str2 = str;
                    if (composerStartRestartGroup.changed(str2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else if ((i & 57344) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if (i4 == 4 || (46811 & i3) != 9362 || !composerStartRestartGroup.getSkipping()) {
                    if (i8 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        finiteAnimationSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                    } else {
                        finiteAnimationSpecTween$default = finiteAnimationSpec;
                    }
                    if (i5 != 0) {
                        str3 = "Crossfade";
                    } else {
                        str3 = str2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:54)");
                    }
                    androidx.compose.animation.core.Transition transitionUpdateTransition = androidx.compose.animation.core.TransitionKt.updateTransition(t, str3, composerStartRestartGroup, (i3 & 8) | (i3 & 14) | ((i3 >> 6) & 112), 0);
                    int i9 = (i3 & 112) | 512 | (i3 & 57344);
                    java.lang.String str4 = str3;
                    Crossfade(transitionUpdateTransition, companion, finiteAnimationSpecTween$default, (kotlin.jvm.functions.Function1) null, function3, composerStartRestartGroup, i9, 4);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    str2 = str4;
                    finiteAnimationSpec2 = finiteAnimationSpecTween$default;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    finiteAnimationSpec2 = finiteAnimationSpec;
                    companion = modifier2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = companion;
                    final java.lang.String str5 = str2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.1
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
                            androidx.compose.animation.CrossfadeKt.Crossfade(t, modifier3, finiteAnimationSpec2, str5, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            str2 = str;
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 57344) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if (i4 == 4) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    finiteAnimationSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecTween$default = finiteAnimationSpec;
                }
                if (i5 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:54)");
                }
                androidx.compose.animation.core.Transition transitionUpdateTransition2 = androidx.compose.animation.core.TransitionKt.updateTransition(t, str3, composerStartRestartGroup, (i3 & 8) | (i3 & 14) | ((i3 >> 6) & 112), 0);
                int i10 = (i3 & 112) | 512 | (i3 & 57344);
                java.lang.String str6 = str3;
                Crossfade(transitionUpdateTransition2, companion, finiteAnimationSpecTween$default, (kotlin.jvm.functions.Function1) null, function3, composerStartRestartGroup, i10, 4);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                str2 = str6;
                finiteAnimationSpec2 = finiteAnimationSpecTween$default;
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    finiteAnimationSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecTween$default = finiteAnimationSpec;
                }
                if (i5 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:54)");
                }
                androidx.compose.animation.core.Transition transitionUpdateTransition3 = androidx.compose.animation.core.TransitionKt.updateTransition(t, str3, composerStartRestartGroup, (i3 & 8) | (i3 & 14) | ((i3 >> 6) & 112), 0);
                int i11 = (i3 & 112) | 512 | (i3 & 57344);
                java.lang.String str7 = str3;
                Crossfade(transitionUpdateTransition3, companion, finiteAnimationSpecTween$default, (kotlin.jvm.functions.Function1) null, function3, composerStartRestartGroup, i11, 4);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                str2 = str7;
                finiteAnimationSpec2 = finiteAnimationSpecTween$default;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier4 = companion;
                final java.lang.String str8 = str2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.1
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
                        androidx.compose.animation.CrossfadeKt.Crossfade(t, modifier4, finiteAnimationSpec2, str8, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 128;
        }
        i5 = i2 & 8;
        if (i5 != 0) {
            if ((i & 7168) == 0) {
                str2 = str;
                if (composerStartRestartGroup.changed(str2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((i & 57344) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if (i4 == 4) {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    finiteAnimationSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecTween$default = finiteAnimationSpec;
                }
                if (i5 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:54)");
                }
                androidx.compose.animation.core.Transition transitionUpdateTransition4 = androidx.compose.animation.core.TransitionKt.updateTransition(t, str3, composerStartRestartGroup, (i3 & 8) | (i3 & 14) | ((i3 >> 6) & 112), 0);
                int i12 = (i3 & 112) | 512 | (i3 & 57344);
                java.lang.String str9 = str3;
                Crossfade(transitionUpdateTransition4, companion, finiteAnimationSpecTween$default, (kotlin.jvm.functions.Function1) null, function3, composerStartRestartGroup, i12, 4);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                str2 = str9;
                finiteAnimationSpec2 = finiteAnimationSpecTween$default;
            } else {
                if (i8 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    finiteAnimationSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                } else {
                    finiteAnimationSpecTween$default = finiteAnimationSpec;
                }
                if (i5 != 0) {
                    str3 = "Crossfade";
                } else {
                    str3 = str2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:54)");
                }
                androidx.compose.animation.core.Transition transitionUpdateTransition5 = androidx.compose.animation.core.TransitionKt.updateTransition(t, str3, composerStartRestartGroup, (i3 & 8) | (i3 & 14) | ((i3 >> 6) & 112), 0);
                int i13 = (i3 & 112) | 512 | (i3 & 57344);
                java.lang.String str10 = str3;
                Crossfade(transitionUpdateTransition5, companion, finiteAnimationSpecTween$default, (kotlin.jvm.functions.Function1) null, function3, composerStartRestartGroup, i13, 4);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                str2 = str10;
                finiteAnimationSpec2 = finiteAnimationSpecTween$default;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = companion;
                final java.lang.String str11 = str2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i14) {
                        androidx.compose.animation.CrossfadeKt.Crossfade(t, modifier5, finiteAnimationSpec2, str11, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        str2 = str;
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((i & 57344) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        if (i4 == 4) {
            if (i8 != 0) {
                companion = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                finiteAnimationSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
            } else {
                finiteAnimationSpecTween$default = finiteAnimationSpec;
            }
            if (i5 != 0) {
                str3 = "Crossfade";
            } else {
                str3 = str2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:54)");
            }
            androidx.compose.animation.core.Transition transitionUpdateTransition6 = androidx.compose.animation.core.TransitionKt.updateTransition(t, str3, composerStartRestartGroup, (i3 & 8) | (i3 & 14) | ((i3 >> 6) & 112), 0);
            int i14 = (i3 & 112) | 512 | (i3 & 57344);
            java.lang.String str12 = str3;
            Crossfade(transitionUpdateTransition6, companion, finiteAnimationSpecTween$default, (kotlin.jvm.functions.Function1) null, function3, composerStartRestartGroup, i14, 4);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            str2 = str12;
            finiteAnimationSpec2 = finiteAnimationSpecTween$default;
        } else {
            if (i8 != 0) {
                companion = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                finiteAnimationSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
            } else {
                finiteAnimationSpecTween$default = finiteAnimationSpec;
            }
            if (i5 != 0) {
                str3 = "Crossfade";
            } else {
                str3 = str2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-310686752, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:54)");
            }
            androidx.compose.animation.core.Transition transitionUpdateTransition7 = androidx.compose.animation.core.TransitionKt.updateTransition(t, str3, composerStartRestartGroup, (i3 & 8) | (i3 & 14) | ((i3 >> 6) & 112), 0);
            int i15 = (i3 & 112) | 512 | (i3 & 57344);
            java.lang.String str13 = str3;
            Crossfade(transitionUpdateTransition7, companion, finiteAnimationSpecTween$default, (kotlin.jvm.functions.Function1) null, function3, composerStartRestartGroup, i15, 4);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            str2 = str13;
            finiteAnimationSpec2 = finiteAnimationSpecTween$default;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier6 = companion;
            final java.lang.String str14 = str2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.1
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i16) {
                    androidx.compose.animation.CrossfadeKt.Crossfade(t, modifier6, finiteAnimationSpec2, str14, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Crossfade API now has a new label parameter added.")
    public static final /* synthetic */ void Crossfade(final java.lang.Object obj, androidx.compose.ui.Modifier modifier, androidx.compose.animation.core.FiniteAnimationSpec finiteAnimationSpec, final kotlin.jvm.functions.Function3 function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(523603005);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Crossfade)P(3,2)71@2743L29,72@2788L53:Crossfade.kt#xbi5r1");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(obj) ? 4 : 2) | i;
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
            i3 |= 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if (i5 != 4 || (i3 & 5851) != 1170 || !composerStartRestartGroup.getSkipping()) {
            if (i4 != 0) {
                modifier = androidx.compose.ui.Modifier.INSTANCE;
            }
            if (i5 != 0) {
                finiteAnimationSpec = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(523603005, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:70)");
            }
            Crossfade(androidx.compose.animation.core.TransitionKt.updateTransition(obj, (java.lang.String) null, composerStartRestartGroup, (i3 & 8) | (i3 & 14), 2), modifier, (androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>) finiteAnimationSpec, (kotlin.jvm.functions.Function1) null, function3, composerStartRestartGroup, (i3 & 112) | 512 | ((i3 << 3) & 57344), 4);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        final androidx.compose.ui.Modifier modifier2 = modifier;
        final androidx.compose.animation.core.FiniteAnimationSpec finiteAnimationSpec2 = finiteAnimationSpec;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.2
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
                    androidx.compose.animation.CrossfadeKt.Crossfade(obj, modifier2, finiteAnimationSpec2, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b6 A[LOOP:1: B:99:0x01b4->B:100:0x01b6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x021f  */
    /* JADX WARN: Code duplicated, block: B:106:0x022b  */
    /* JADX WARN: Code duplicated, block: B:107:0x022f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0254  */
    /* JADX WARN: Code duplicated, block: B:112:0x0262  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:126:0x0301  */
    /* JADX WARN: Code duplicated, block: B:128:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x019b A[EDGE_INSN: B:129:0x019b->B:95:0x019b BREAK  A[LOOP:0: B:88:0x0178->B:93:0x0195], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x02d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:49:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00de  */
    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
    /* JADX WARN: Code duplicated, block: B:75:0x0121  */
    /* JADX WARN: Code duplicated, block: B:81:0x0148  */
    /* JADX WARN: Code duplicated, block: B:83:0x0150  */
    /* JADX WARN: Code duplicated, block: B:87:0x0170  */
    /* JADX WARN: Code duplicated, block: B:90:0x017e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0195 A[LOOP:0: B:88:0x0178->B:93:0x0195, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x019d  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a5  */
    public static final <T> void Crossfade(final androidx.compose.animation.core.Transition<T> transition, androidx.compose.ui.Modifier modifier, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> finiteAnimationSpec, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> function1, final kotlin.jvm.functions.Function3<? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        int i4;
        int i5;
        kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> function2;
        int i6;
        int i7;
        androidx.compose.animation.core.TweenSpec tweenSpecTween$default;
        androidx.compose.animation.CrossfadeKt.AnonymousClass3 anonymousClass3;
        java.lang.Object objRememberedValue;
        java.lang.Object obj;
        androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList;
        java.util.LinkedHashMap linkedHashMapRememberedValue;
        java.util.Map map;
        int currentCompositeKeyHash;
        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor;
        androidx.compose.runtime.Composer composerM3004constructorimpl;
        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash;
        androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList2;
        int size;
        int i8;
        final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> finiteAnimationSpec2;
        final kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> function4;
        kotlin.jvm.functions.Function2 function5;
        androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList3;
        java.util.Iterator<T> it;
        int i9;
        int size2;
        int i10;
        boolean zChanged;
        java.lang.Object objRememberedValue2;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final androidx.compose.animation.core.Transition<T> transition2 = transition;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(679005231);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Crossfade)P(3!1,2)103@4375L64,104@4461L66,138@5750L159:Crossfade.kt#xbi5r1");
        if ((i2 & Integer.MIN_VALUE) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerStartRestartGroup.changed(transition2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 1;
        if (i11 == 0) {
            if ((i & 112) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 2;
            if (i4 != 0) {
                i3 |= 128;
            }
            i5 = i2 & 4;
            if (i5 != 0) {
                if ((i & 7168) == 0) {
                    function2 = function1;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                if ((i2 & 8) != 0) {
                    i3 |= 24576;
                } else if ((57344 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if (i4 == 2 || (46811 & i3) != 9362 || !composerStartRestartGroup.getSkipping()) {
                    if (i11 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                    } else {
                        tweenSpecTween$default = finiteAnimationSpec;
                    }
                    if (i5 != 0) {
                        anonymousClass3 = new kotlin.jvm.functions.Function1<T, T>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.3
                            @Override // kotlin.jvm.functions.Function1
                            public final T invoke(T t) {
                                return t;
                            }
                        };
                    } else {
                        anonymousClass3 = function2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    obj = objRememberedValue;
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateListMutableStateListOf = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                        snapshotStateListMutableStateListOf.add(transition.getCurrentState());
                        composerStartRestartGroup.updateRememberedValue(snapshotStateListMutableStateListOf);
                        obj = snapshotStateListMutableStateListOf;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) obj;
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    linkedHashMapRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (linkedHashMapRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        linkedHashMapRememberedValue = new java.util.LinkedHashMap();
                        composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    map = (java.util.Map) linkedHashMapRememberedValue;
                    if (kotlin.jvm.internal.Intrinsics.areEqual(transition.getCurrentState(), transition.getTargetState()) && (snapshotStateList.size() != 1 || !kotlin.jvm.internal.Intrinsics.areEqual(snapshotStateList.get(0), transition.getTargetState()))) {
                        androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList4 = snapshotStateList;
                        composerStartRestartGroup.startReplaceableGroup(317053314);
                        zChanged = composerStartRestartGroup.changed(transition2);
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (!zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function1
                                public final java.lang.Boolean invoke(T t) {
                                    return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t, transition2.getTargetState()));
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlin.collections.CollectionsKt.removeAll((java.util.List) snapshotStateList4, (kotlin.jvm.functions.Function1) objRememberedValue2);
                        map.clear();
                    }
                    if (!map.containsKey(transition.getTargetState())) {
                        snapshotStateList3 = snapshotStateList;
                        it = snapshotStateList3.iterator();
                        i9 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i9 = -1;
                                break;
                            } else if (kotlin.jvm.internal.Intrinsics.areEqual(anonymousClass3.invoke(it.next()), anonymousClass3.invoke(transition.getTargetState()))) {
                                break;
                            } else {
                                i9++;
                            }
                        }
                        if (i9 == -1) {
                            snapshotStateList.add(transition.getTargetState());
                        } else {
                            snapshotStateList.set(i9, transition.getTargetState());
                        }
                        map.clear();
                        size2 = snapshotStateList3.size();
                        i10 = 0;
                        while (i10 < size2) {
                            T t = snapshotStateList3.get(i10);
                            map.put(t, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1426421288, true, new androidx.compose.animation.CrossfadeKt$Crossfade$5$1(transition2, tweenSpecTween$default, t, function3)));
                            i10++;
                            transition2 = transition;
                        }
                    }
                    int i12 = (i3 >> 3) & 14;
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    int i13 = i12 >> 3;
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i13 & 112) | (i13 & 14));
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier2);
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
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i14 >> 3) & 112));
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2072161918, "C:Crossfade.kt#xbi5r1");
                    composerStartRestartGroup.startReplaceableGroup(-1621447954);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    snapshotStateList2 = snapshotStateList;
                    size = snapshotStateList2.size();
                    for (i8 = 0; i8 < size; i8++) {
                        java.lang.Object obj2 = snapshotStateList2.get(i8);
                        composerStartRestartGroup.startMovableGroup(-450541366, anonymousClass3.invoke(obj2));
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "141@5871L8");
                        function5 = (kotlin.jvm.functions.Function2) map.get(obj2);
                        if (function5 != null) {
                            function5.invoke(composerStartRestartGroup, 0);
                        }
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
                    finiteAnimationSpec2 = tweenSpecTween$default;
                    function4 = anonymousClass3;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    finiteAnimationSpec2 = finiteAnimationSpec;
                    function4 = function2;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier3 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.7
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
                            androidx.compose.animation.CrossfadeKt.Crossfade(transition, modifier3, finiteAnimationSpec2, function4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            function2 = function1;
            if ((i2 & 8) != 0) {
                i3 |= 24576;
            } else if ((57344 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if (i4 == 2) {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                } else {
                    tweenSpecTween$default = finiteAnimationSpec;
                }
                if (i5 != 0) {
                    anonymousClass3 = new kotlin.jvm.functions.Function1<T, T>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.3
                        @Override // kotlin.jvm.functions.Function1
                        public final T invoke(T t2) {
                            return t2;
                        }
                    };
                } else {
                    anonymousClass3 = function2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                obj = objRememberedValue;
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateListMutableStateListOf2 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    snapshotStateListMutableStateListOf2.add(transition.getCurrentState());
                    composerStartRestartGroup.updateRememberedValue(snapshotStateListMutableStateListOf2);
                    obj = snapshotStateListMutableStateListOf2;
                }
                composerStartRestartGroup.endReplaceableGroup();
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) obj;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                linkedHashMapRememberedValue = composerStartRestartGroup.rememberedValue();
                if (linkedHashMapRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    linkedHashMapRememberedValue = new java.util.LinkedHashMap();
                    composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                map = (java.util.Map) linkedHashMapRememberedValue;
                if (kotlin.jvm.internal.Intrinsics.areEqual(transition.getCurrentState(), transition.getTargetState())) {
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList5 = snapshotStateList;
                    composerStartRestartGroup.startReplaceableGroup(317053314);
                    zChanged = composerStartRestartGroup.changed(transition2);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function1
                            public final java.lang.Boolean invoke(T t2) {
                                return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t2, transition2.getTargetState()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function1
                            public final java.lang.Boolean invoke(T t2) {
                                return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t2, transition2.getTargetState()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlin.collections.CollectionsKt.removeAll((java.util.List) snapshotStateList5, (kotlin.jvm.functions.Function1) objRememberedValue2);
                    map.clear();
                }
                if (!map.containsKey(transition.getTargetState())) {
                    snapshotStateList3 = snapshotStateList;
                    it = snapshotStateList3.iterator();
                    i9 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i9 = -1;
                            break;
                        } else {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(anonymousClass3.invoke(it.next()), anonymousClass3.invoke(transition.getTargetState()))) {
                                break;
                                break;
                            }
                            i9++;
                        }
                    }
                    if (i9 == -1) {
                        snapshotStateList.add(transition.getTargetState());
                    } else {
                        snapshotStateList.set(i9, transition.getTargetState());
                    }
                    map.clear();
                    size2 = snapshotStateList3.size();
                    i10 = 0;
                    while (i10 < size2) {
                        T t2 = snapshotStateList3.get(i10);
                        map.put(t2, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1426421288, true, new androidx.compose.animation.CrossfadeKt$Crossfade$5$1(transition2, tweenSpecTween$default, t2, function3)));
                        i10++;
                        transition2 = transition;
                    }
                }
                int i15 = (i3 >> 3) & 14;
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                int i16 = i15 >> 3;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i16 & 112) | (i16 & 14));
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier2);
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
                function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i17 >> 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2072161918, "C:Crossfade.kt#xbi5r1");
                composerStartRestartGroup.startReplaceableGroup(-1621447954);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
                snapshotStateList2 = snapshotStateList;
                size = snapshotStateList2.size();
                while (i8 < size) {
                    java.lang.Object obj3 = snapshotStateList2.get(i8);
                    composerStartRestartGroup.startMovableGroup(-450541366, anonymousClass3.invoke(obj3));
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "141@5871L8");
                    function5 = (kotlin.jvm.functions.Function2) map.get(obj3);
                    if (function5 != null) {
                        function5.invoke(composerStartRestartGroup, 0);
                    }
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
                finiteAnimationSpec2 = tweenSpecTween$default;
                function4 = anonymousClass3;
            } else {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                } else {
                    tweenSpecTween$default = finiteAnimationSpec;
                }
                if (i5 != 0) {
                    anonymousClass3 = new kotlin.jvm.functions.Function1<T, T>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.3
                        @Override // kotlin.jvm.functions.Function1
                        public final T invoke(T t3) {
                            return t3;
                        }
                    };
                } else {
                    anonymousClass3 = function2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                obj = objRememberedValue;
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateListMutableStateListOf3 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    snapshotStateListMutableStateListOf3.add(transition.getCurrentState());
                    composerStartRestartGroup.updateRememberedValue(snapshotStateListMutableStateListOf3);
                    obj = snapshotStateListMutableStateListOf3;
                }
                composerStartRestartGroup.endReplaceableGroup();
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) obj;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                linkedHashMapRememberedValue = composerStartRestartGroup.rememberedValue();
                if (linkedHashMapRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    linkedHashMapRememberedValue = new java.util.LinkedHashMap();
                    composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                map = (java.util.Map) linkedHashMapRememberedValue;
                if (kotlin.jvm.internal.Intrinsics.areEqual(transition.getCurrentState(), transition.getTargetState())) {
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList6 = snapshotStateList;
                    composerStartRestartGroup.startReplaceableGroup(317053314);
                    zChanged = composerStartRestartGroup.changed(transition2);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function1
                            public final java.lang.Boolean invoke(T t3) {
                                return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t3, transition2.getTargetState()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function1
                            public final java.lang.Boolean invoke(T t3) {
                                return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t3, transition2.getTargetState()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlin.collections.CollectionsKt.removeAll((java.util.List) snapshotStateList6, (kotlin.jvm.functions.Function1) objRememberedValue2);
                    map.clear();
                }
                if (!map.containsKey(transition.getTargetState())) {
                    snapshotStateList3 = snapshotStateList;
                    it = snapshotStateList3.iterator();
                    i9 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i9 = -1;
                            break;
                        } else {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(anonymousClass3.invoke(it.next()), anonymousClass3.invoke(transition.getTargetState()))) {
                                break;
                                break;
                            }
                            i9++;
                        }
                    }
                    if (i9 == -1) {
                        snapshotStateList.add(transition.getTargetState());
                    } else {
                        snapshotStateList.set(i9, transition.getTargetState());
                    }
                    map.clear();
                    size2 = snapshotStateList3.size();
                    i10 = 0;
                    while (i10 < size2) {
                        T t3 = snapshotStateList3.get(i10);
                        map.put(t3, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1426421288, true, new androidx.compose.animation.CrossfadeKt$Crossfade$5$1(transition2, tweenSpecTween$default, t3, function3)));
                        i10++;
                        transition2 = transition;
                    }
                }
                int i18 = (i3 >> 3) & 14;
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                int i19 = i18 >> 3;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i19 & 112) | (i19 & 14));
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier2);
                int i110 = ((((i18 << 3) & 112) << 9) & 7168) | 6;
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
                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i110 >> 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2072161918, "C:Crossfade.kt#xbi5r1");
                composerStartRestartGroup.startReplaceableGroup(-1621447954);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
                snapshotStateList2 = snapshotStateList;
                size = snapshotStateList2.size();
                while (i8 < size) {
                    java.lang.Object obj4 = snapshotStateList2.get(i8);
                    composerStartRestartGroup.startMovableGroup(-450541366, anonymousClass3.invoke(obj4));
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "141@5871L8");
                    function5 = (kotlin.jvm.functions.Function2) map.get(obj4);
                    if (function5 != null) {
                        function5.invoke(composerStartRestartGroup, 0);
                    }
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
                finiteAnimationSpec2 = tweenSpecTween$default;
                function4 = anonymousClass3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier4 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.7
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
                        androidx.compose.animation.CrossfadeKt.Crossfade(transition, modifier4, finiteAnimationSpec2, function4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 128;
        }
        i5 = i2 & 4;
        if (i5 != 0) {
            if ((i & 7168) == 0) {
                function2 = function1;
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i2 & 8) != 0) {
                i3 |= 24576;
            } else if ((57344 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if (i4 == 2) {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                } else {
                    tweenSpecTween$default = finiteAnimationSpec;
                }
                if (i5 != 0) {
                    anonymousClass3 = new kotlin.jvm.functions.Function1<T, T>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.3
                        @Override // kotlin.jvm.functions.Function1
                        public final T invoke(T t4) {
                            return t4;
                        }
                    };
                } else {
                    anonymousClass3 = function2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                obj = objRememberedValue;
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateListMutableStateListOf4 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    snapshotStateListMutableStateListOf4.add(transition.getCurrentState());
                    composerStartRestartGroup.updateRememberedValue(snapshotStateListMutableStateListOf4);
                    obj = snapshotStateListMutableStateListOf4;
                }
                composerStartRestartGroup.endReplaceableGroup();
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) obj;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                linkedHashMapRememberedValue = composerStartRestartGroup.rememberedValue();
                if (linkedHashMapRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    linkedHashMapRememberedValue = new java.util.LinkedHashMap();
                    composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                map = (java.util.Map) linkedHashMapRememberedValue;
                if (kotlin.jvm.internal.Intrinsics.areEqual(transition.getCurrentState(), transition.getTargetState())) {
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList7 = snapshotStateList;
                    composerStartRestartGroup.startReplaceableGroup(317053314);
                    zChanged = composerStartRestartGroup.changed(transition2);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function1
                            public final java.lang.Boolean invoke(T t4) {
                                return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t4, transition2.getTargetState()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function1
                            public final java.lang.Boolean invoke(T t4) {
                                return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t4, transition2.getTargetState()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlin.collections.CollectionsKt.removeAll((java.util.List) snapshotStateList7, (kotlin.jvm.functions.Function1) objRememberedValue2);
                    map.clear();
                }
                if (!map.containsKey(transition.getTargetState())) {
                    snapshotStateList3 = snapshotStateList;
                    it = snapshotStateList3.iterator();
                    i9 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i9 = -1;
                            break;
                        } else {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(anonymousClass3.invoke(it.next()), anonymousClass3.invoke(transition.getTargetState()))) {
                                break;
                                break;
                            }
                            i9++;
                        }
                    }
                    if (i9 == -1) {
                        snapshotStateList.add(transition.getTargetState());
                    } else {
                        snapshotStateList.set(i9, transition.getTargetState());
                    }
                    map.clear();
                    size2 = snapshotStateList3.size();
                    i10 = 0;
                    while (i10 < size2) {
                        T t4 = snapshotStateList3.get(i10);
                        map.put(t4, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1426421288, true, new androidx.compose.animation.CrossfadeKt$Crossfade$5$1(transition2, tweenSpecTween$default, t4, function3)));
                        i10++;
                        transition2 = transition;
                    }
                }
                int i111 = (i3 >> 3) & 14;
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                int i112 = i111 >> 3;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i112 & 112) | (i112 & 14));
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier2);
                int i113 = ((((i111 << 3) & 112) << 9) & 7168) | 6;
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
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3004constructorimpl.getInserting()) {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i113 >> 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance4 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2072161918, "C:Crossfade.kt#xbi5r1");
                composerStartRestartGroup.startReplaceableGroup(-1621447954);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
                snapshotStateList2 = snapshotStateList;
                size = snapshotStateList2.size();
                while (i8 < size) {
                    java.lang.Object obj5 = snapshotStateList2.get(i8);
                    composerStartRestartGroup.startMovableGroup(-450541366, anonymousClass3.invoke(obj5));
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "141@5871L8");
                    function5 = (kotlin.jvm.functions.Function2) map.get(obj5);
                    if (function5 != null) {
                        function5.invoke(composerStartRestartGroup, 0);
                    }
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
                finiteAnimationSpec2 = tweenSpecTween$default;
                function4 = anonymousClass3;
            } else {
                if (i11 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
                } else {
                    tweenSpecTween$default = finiteAnimationSpec;
                }
                if (i5 != 0) {
                    anonymousClass3 = new kotlin.jvm.functions.Function1<T, T>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.3
                        @Override // kotlin.jvm.functions.Function1
                        public final T invoke(T t5) {
                            return t5;
                        }
                    };
                } else {
                    anonymousClass3 = function2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
                }
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                obj = objRememberedValue;
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateListMutableStateListOf5 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                    snapshotStateListMutableStateListOf5.add(transition.getCurrentState());
                    composerStartRestartGroup.updateRememberedValue(snapshotStateListMutableStateListOf5);
                    obj = snapshotStateListMutableStateListOf5;
                }
                composerStartRestartGroup.endReplaceableGroup();
                snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) obj;
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                linkedHashMapRememberedValue = composerStartRestartGroup.rememberedValue();
                if (linkedHashMapRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    linkedHashMapRememberedValue = new java.util.LinkedHashMap();
                    composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                map = (java.util.Map) linkedHashMapRememberedValue;
                if (kotlin.jvm.internal.Intrinsics.areEqual(transition.getCurrentState(), transition.getTargetState())) {
                    androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList8 = snapshotStateList;
                    composerStartRestartGroup.startReplaceableGroup(317053314);
                    zChanged = composerStartRestartGroup.changed(transition2);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function1
                            public final java.lang.Boolean invoke(T t5) {
                                return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t5, transition2.getTargetState()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function1
                            public final java.lang.Boolean invoke(T t5) {
                                return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t5, transition2.getTargetState()));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlin.collections.CollectionsKt.removeAll((java.util.List) snapshotStateList8, (kotlin.jvm.functions.Function1) objRememberedValue2);
                    map.clear();
                }
                if (!map.containsKey(transition.getTargetState())) {
                    snapshotStateList3 = snapshotStateList;
                    it = snapshotStateList3.iterator();
                    i9 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i9 = -1;
                            break;
                        } else {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(anonymousClass3.invoke(it.next()), anonymousClass3.invoke(transition.getTargetState()))) {
                                break;
                                break;
                            }
                            i9++;
                        }
                    }
                    if (i9 == -1) {
                        snapshotStateList.add(transition.getTargetState());
                    } else {
                        snapshotStateList.set(i9, transition.getTargetState());
                    }
                    map.clear();
                    size2 = snapshotStateList3.size();
                    i10 = 0;
                    while (i10 < size2) {
                        T t5 = snapshotStateList3.get(i10);
                        map.put(t5, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1426421288, true, new androidx.compose.animation.CrossfadeKt$Crossfade$5$1(transition2, tweenSpecTween$default, t5, function3)));
                        i10++;
                        transition2 = transition;
                    }
                }
                int i114 = (i3 >> 3) & 14;
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                int i115 = i114 >> 3;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i115 & 112) | (i115 & 14));
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf5 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier2);
                int i116 = ((((i114 << 3) & 112) << 9) & 7168) | 6;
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
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy5, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap5, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!composerM3004constructorimpl.getInserting()) {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf5.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i116 >> 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance5 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2072161918, "C:Crossfade.kt#xbi5r1");
                composerStartRestartGroup.startReplaceableGroup(-1621447954);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
                snapshotStateList2 = snapshotStateList;
                size = snapshotStateList2.size();
                while (i8 < size) {
                    java.lang.Object obj6 = snapshotStateList2.get(i8);
                    composerStartRestartGroup.startMovableGroup(-450541366, anonymousClass3.invoke(obj6));
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "141@5871L8");
                    function5 = (kotlin.jvm.functions.Function2) map.get(obj6);
                    if (function5 != null) {
                        function5.invoke(composerStartRestartGroup, 0);
                    }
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
                finiteAnimationSpec2 = tweenSpecTween$default;
                function4 = anonymousClass3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier5 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.7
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i117) {
                        androidx.compose.animation.CrossfadeKt.Crossfade(transition, modifier5, finiteAnimationSpec2, function4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        function2 = function1;
        if ((i2 & 8) != 0) {
            i3 |= 24576;
        } else if ((57344 & i) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        if (i4 == 2) {
            if (i11 != 0) {
                modifier2 = androidx.compose.ui.Modifier.INSTANCE;
            }
            if (i4 != 0) {
                tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
            } else {
                tweenSpecTween$default = finiteAnimationSpec;
            }
            if (i5 != 0) {
                anonymousClass3 = new kotlin.jvm.functions.Function1<T, T>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.3
                    @Override // kotlin.jvm.functions.Function1
                    public final T invoke(T t6) {
                        return t6;
                    }
                };
            } else {
                anonymousClass3 = function2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
            }
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            obj = objRememberedValue;
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateListMutableStateListOf6 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                snapshotStateListMutableStateListOf6.add(transition.getCurrentState());
                composerStartRestartGroup.updateRememberedValue(snapshotStateListMutableStateListOf6);
                obj = snapshotStateListMutableStateListOf6;
            }
            composerStartRestartGroup.endReplaceableGroup();
            snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) obj;
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            linkedHashMapRememberedValue = composerStartRestartGroup.rememberedValue();
            if (linkedHashMapRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                linkedHashMapRememberedValue = new java.util.LinkedHashMap();
                composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            map = (java.util.Map) linkedHashMapRememberedValue;
            if (kotlin.jvm.internal.Intrinsics.areEqual(transition.getCurrentState(), transition.getTargetState())) {
                androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList9 = snapshotStateList;
                composerStartRestartGroup.startReplaceableGroup(317053314);
                zChanged = composerStartRestartGroup.changed(transition2);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function1
                        public final java.lang.Boolean invoke(T t6) {
                            return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t6, transition2.getTargetState()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function1
                        public final java.lang.Boolean invoke(T t6) {
                            return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t6, transition2.getTargetState()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlin.collections.CollectionsKt.removeAll((java.util.List) snapshotStateList9, (kotlin.jvm.functions.Function1) objRememberedValue2);
                map.clear();
            }
            if (!map.containsKey(transition.getTargetState())) {
                snapshotStateList3 = snapshotStateList;
                it = snapshotStateList3.iterator();
                i9 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i9 = -1;
                        break;
                    } else {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(anonymousClass3.invoke(it.next()), anonymousClass3.invoke(transition.getTargetState()))) {
                            break;
                            break;
                        }
                        i9++;
                    }
                }
                if (i9 == -1) {
                    snapshotStateList.add(transition.getTargetState());
                } else {
                    snapshotStateList.set(i9, transition.getTargetState());
                }
                map.clear();
                size2 = snapshotStateList3.size();
                i10 = 0;
                while (i10 < size2) {
                    T t6 = snapshotStateList3.get(i10);
                    map.put(t6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1426421288, true, new androidx.compose.animation.CrossfadeKt$Crossfade$5$1(transition2, tweenSpecTween$default, t6, function3)));
                    i10++;
                    transition2 = transition;
                }
            }
            int i117 = (i3 >> 3) & 14;
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            int i118 = i117 >> 3;
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i118 & 112) | (i118 & 14));
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf6 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier2);
            int i119 = ((((i117 << 3) & 112) << 9) & 7168) | 6;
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
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy6, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap6, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3004constructorimpl.getInserting()) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf6.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i119 >> 3) & 112));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance6 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2072161918, "C:Crossfade.kt#xbi5r1");
            composerStartRestartGroup.startReplaceableGroup(-1621447954);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
            snapshotStateList2 = snapshotStateList;
            size = snapshotStateList2.size();
            while (i8 < size) {
                java.lang.Object obj7 = snapshotStateList2.get(i8);
                composerStartRestartGroup.startMovableGroup(-450541366, anonymousClass3.invoke(obj7));
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "141@5871L8");
                function5 = (kotlin.jvm.functions.Function2) map.get(obj7);
                if (function5 != null) {
                    function5.invoke(composerStartRestartGroup, 0);
                }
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
            finiteAnimationSpec2 = tweenSpecTween$default;
            function4 = anonymousClass3;
        } else {
            if (i11 != 0) {
                modifier2 = androidx.compose.ui.Modifier.INSTANCE;
            }
            if (i4 != 0) {
                tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(0, 0, null, 7, null);
            } else {
                tweenSpecTween$default = finiteAnimationSpec;
            }
            if (i5 != 0) {
                anonymousClass3 = new kotlin.jvm.functions.Function1<T, T>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.3
                    @Override // kotlin.jvm.functions.Function1
                    public final T invoke(T t7) {
                        return t7;
                    }
                };
            } else {
                anonymousClass3 = function2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(679005231, i3, -1, "androidx.compose.animation.Crossfade (Crossfade.kt:102)");
            }
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            obj = objRememberedValue;
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateListMutableStateListOf7 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf();
                snapshotStateListMutableStateListOf7.add(transition.getCurrentState());
                composerStartRestartGroup.updateRememberedValue(snapshotStateListMutableStateListOf7);
                obj = snapshotStateListMutableStateListOf7;
            }
            composerStartRestartGroup.endReplaceableGroup();
            snapshotStateList = (androidx.compose.runtime.snapshots.SnapshotStateList) obj;
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            linkedHashMapRememberedValue = composerStartRestartGroup.rememberedValue();
            if (linkedHashMapRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                linkedHashMapRememberedValue = new java.util.LinkedHashMap();
                composerStartRestartGroup.updateRememberedValue(linkedHashMapRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            map = (java.util.Map) linkedHashMapRememberedValue;
            if (kotlin.jvm.internal.Intrinsics.areEqual(transition.getCurrentState(), transition.getTargetState())) {
                androidx.compose.runtime.snapshots.SnapshotStateList snapshotStateList10 = snapshotStateList;
                composerStartRestartGroup.startReplaceableGroup(317053314);
                zChanged = composerStartRestartGroup.changed(transition2);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function1
                        public final java.lang.Boolean invoke(T t7) {
                            return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t7, transition2.getTargetState()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<T, java.lang.Boolean>() { // from class: androidx.compose.animation.CrossfadeKt$Crossfade$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function1
                        public final java.lang.Boolean invoke(T t7) {
                            return java.lang.Boolean.valueOf(!kotlin.jvm.internal.Intrinsics.areEqual(t7, transition2.getTargetState()));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlin.collections.CollectionsKt.removeAll((java.util.List) snapshotStateList10, (kotlin.jvm.functions.Function1) objRememberedValue2);
                map.clear();
            }
            if (!map.containsKey(transition.getTargetState())) {
                snapshotStateList3 = snapshotStateList;
                it = snapshotStateList3.iterator();
                i9 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i9 = -1;
                        break;
                    } else {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(anonymousClass3.invoke(it.next()), anonymousClass3.invoke(transition.getTargetState()))) {
                            break;
                            break;
                        }
                        i9++;
                    }
                }
                if (i9 == -1) {
                    snapshotStateList.add(transition.getTargetState());
                } else {
                    snapshotStateList.set(i9, transition.getTargetState());
                }
                map.clear();
                size2 = snapshotStateList3.size();
                i10 = 0;
                while (i10 < size2) {
                    T t7 = snapshotStateList3.get(i10);
                    map.put(t7, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1426421288, true, new androidx.compose.animation.CrossfadeKt$Crossfade$5$1(transition2, tweenSpecTween$default, t7, function3)));
                    i10++;
                    transition2 = transition;
                }
            }
            int i1110 = (i3 >> 3) & 14;
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            int i1111 = i1110 >> 3;
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i1111 & 112) | (i1111 & 14));
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf7 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier2);
            int i1112 = ((((i1110 << 3) & 112) << 9) & 7168) | 6;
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
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy7, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap7, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!composerM3004constructorimpl.getInserting()) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf7.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i1112 >> 3) & 112));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance7 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2072161918, "C:Crossfade.kt#xbi5r1");
            composerStartRestartGroup.startReplaceableGroup(-1621447954);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "");
            snapshotStateList2 = snapshotStateList;
            size = snapshotStateList2.size();
            while (i8 < size) {
                java.lang.Object obj8 = snapshotStateList2.get(i8);
                composerStartRestartGroup.startMovableGroup(-450541366, anonymousClass3.invoke(obj8));
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "141@5871L8");
                function5 = (kotlin.jvm.functions.Function2) map.get(obj8);
                if (function5 != null) {
                    function5.invoke(composerStartRestartGroup, 0);
                }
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
            finiteAnimationSpec2 = tweenSpecTween$default;
            function4 = anonymousClass3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier6 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.animation.CrossfadeKt.Crossfade.7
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
                    androidx.compose.animation.CrossfadeKt.Crossfade(transition, modifier6, finiteAnimationSpec2, function4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
