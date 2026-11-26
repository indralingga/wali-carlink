package androidx.compose.material3;

/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\t\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JÇ\u0001\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u000b¢\u0006\u0002\b\f2\u0006\u0010\r\u001a\u00020\u000e2z\u0010\u000f\u001av\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0002\b\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b²\u0006\n\u0010\u0014\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\bX\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\bX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/TextFieldTransitionScope;", "", "()V", "Transition", "", "inputState", "Landroidx/compose/material3/InputPhase;", "focusedTextStyleColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextStyleColor", "contentColor", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "showLabel", "", "content", "Lkotlin/Function5;", "", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "labelProgress", "labelTextStyleColor", "labelContentColor", "placeholderOpacity", "prefixSuffixOpacity", "Transition-DTcfvLk", "(Landroidx/compose/material3/InputPhase;JJLkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function7;Landroidx/compose/runtime/Composer;I)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TextFieldTransitionScope {
    public static final androidx.compose.material3.TextFieldTransitionScope INSTANCE = new androidx.compose.material3.TextFieldTransitionScope();

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[androidx.compose.material3.InputPhase.values().length];
            try {
                iArr[androidx.compose.material3.InputPhase.Focused.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.material3.InputPhase.UnfocusedEmpty.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.material3.InputPhase.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private TextFieldTransitionScope() {
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:123:0x0239  */
    /* JADX INFO: renamed from: Transition-DTcfvLk, reason: not valid java name */
    public final void m2188TransitionDTcfvLk(final androidx.compose.material3.InputPhase inputPhase, final long j, final long j2, final kotlin.jvm.functions.Function3<? super androidx.compose.material3.InputPhase, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, androidx.compose.ui.graphics.Color> function3, final boolean z, final kotlin.jvm.functions.Function7<? super java.lang.Float, ? super androidx.compose.ui.graphics.Color, ? super androidx.compose.ui.graphics.Color, ? super java.lang.Float, ? super java.lang.Float, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7, androidx.compose.runtime.Composer composer, final int i) {
        int i2;
        float f;
        float f2;
        int i3;
        int i4;
        float f3;
        float f4;
        float f5;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-995111872);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(Transition)P(3,2:c#ui.graphics.Color,5:c#ui.graphics.Color,1,4)313@12767L59,315@12868L325,326@13240L1101,354@14389L354,365@14791L299,375@15136L186,381@15332L174:TextFieldImpl.kt#uh7d8r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(inputPhase) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function7) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-995111872, i2, -1, "androidx.compose.material3.TextFieldTransitionScope.Transition (TextFieldImpl.kt:309)");
            }
            androidx.compose.animation.core.Transition transitionUpdateTransition = androidx.compose.animation.core.TransitionKt.updateTransition(inputPhase, "TextFieldInputState", composerStartRestartGroup, (i2 & 14) | 48, 0);
            androidx.compose.material3.TextFieldTransitionScope$Transition$labelProgress$2 textFieldTransitionScope$Transition$labelProgress$2 = new kotlin.jvm.functions.Function3<androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase>, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>>() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$labelProgress$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, int i5) {
                    composer2.startReplaceableGroup(-4765522);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-4765522, i5, -1, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:317)");
                    }
                    androidx.compose.animation.core.TweenSpec tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceableGroup();
                    return tweenSpecTween$default;
                }
            };
            composerStartRestartGroup.startReplaceableGroup(-1338768149);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateFloat)P(2)1165@46369L78:Transition.kt#pdpnli");
            androidx.compose.animation.core.TwoWayConverter<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> vectorConverter = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
            composerStartRestartGroup.startReplaceableGroup(-142660079);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateValue)P(3,2)1082@42932L32,1083@42987L31,1084@43043L23,1086@43079L89:Transition.kt#pdpnli");
            androidx.compose.material3.InputPhase inputPhase2 = (androidx.compose.material3.InputPhase) transitionUpdateTransition.getCurrentState();
            composerStartRestartGroup.startReplaceableGroup(240378898);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C:TextFieldImpl.kt#uh7d8r");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(240378898, 0, -1, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:319)");
            }
            int i5 = androidx.compose.material3.TextFieldTransitionScope.WhenMappings.$EnumSwitchMapping$0[inputPhase2.ordinal()];
            float f6 = 1.0f;
            if (i5 == 1) {
                f = 1.0f;
            } else if (i5 != 2) {
                if (i5 != 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceableGroup();
            java.lang.Float fValueOf = java.lang.Float.valueOf(f);
            androidx.compose.material3.InputPhase inputPhase3 = (androidx.compose.material3.InputPhase) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceableGroup(240378898);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C:TextFieldImpl.kt#uh7d8r");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(240378898, 0, -1, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:319)");
            }
            int i6 = androidx.compose.material3.TextFieldTransitionScope.WhenMappings.$EnumSwitchMapping$0[inputPhase3.ordinal()];
            if (i6 == 1) {
                f2 = 1.0f;
            } else if (i6 != 2) {
                if (i6 != 3) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.State stateCreateTransitionAnimation = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(transitionUpdateTransition, fValueOf, java.lang.Float.valueOf(f2), textFieldTransitionScope$Transition$labelProgress$2.invoke(transitionUpdateTransition.getSegment(), composerStartRestartGroup, 0), vectorConverter, "LabelProgress", composerStartRestartGroup, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.material3.TextFieldTransitionScope$Transition$placeholderOpacity$2 textFieldTransitionScope$Transition$placeholderOpacity$2 = new kotlin.jvm.functions.Function3<androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase>, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>>() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$placeholderOpacity$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, int i7) {
                    androidx.compose.animation.core.TweenSpec tweenSpecTween;
                    composer2.startReplaceableGroup(-1635067817);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1635067817, i7, -1, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:329)");
                    }
                    if (segment.isTransitioningTo(androidx.compose.material3.InputPhase.Focused, androidx.compose.material3.InputPhase.UnfocusedEmpty)) {
                        tweenSpecTween = androidx.compose.animation.core.AnimationSpecKt.tween$default(67, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null);
                    } else if (segment.isTransitioningTo(androidx.compose.material3.InputPhase.UnfocusedEmpty, androidx.compose.material3.InputPhase.Focused) || segment.isTransitioningTo(androidx.compose.material3.InputPhase.UnfocusedNotEmpty, androidx.compose.material3.InputPhase.UnfocusedEmpty)) {
                        tweenSpecTween = androidx.compose.animation.core.AnimationSpecKt.tween(83, 67, androidx.compose.animation.core.EasingKt.getLinearEasing());
                    } else {
                        tweenSpecTween = androidx.compose.animation.core.AnimationSpecKt.spring$default(0.0f, 0.0f, null, 7, null);
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceableGroup();
                    return tweenSpecTween;
                }
            };
            composerStartRestartGroup.startReplaceableGroup(-1338768149);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateFloat)P(2)1165@46369L78:Transition.kt#pdpnli");
            androidx.compose.animation.core.TwoWayConverter<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> vectorConverter2 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
            composerStartRestartGroup.startReplaceableGroup(-142660079);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateValue)P(3,2)1082@42932L32,1083@42987L31,1084@43043L23,1086@43079L89:Transition.kt#pdpnli");
            androidx.compose.material3.InputPhase inputPhase4 = (androidx.compose.material3.InputPhase) transitionUpdateTransition.getCurrentState();
            composerStartRestartGroup.startReplaceableGroup(2067512179);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C:TextFieldImpl.kt#uh7d8r");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                i3 = 0;
                i4 = -1;
                androidx.compose.runtime.ComposerKt.traceEventStart(2067512179, 0, -1, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:347)");
            } else {
                i3 = 0;
                i4 = -1;
            }
            int i7 = androidx.compose.material3.TextFieldTransitionScope.WhenMappings.$EnumSwitchMapping$0[inputPhase4.ordinal()];
            if (i7 == 1) {
                f3 = 1.0f;
            } else {
                if (i7 != 2) {
                    if (i7 != 3) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                } else if (!z) {
                    f3 = 1.0f;
                }
                f3 = 0.0f;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceableGroup();
            java.lang.Float fValueOf2 = java.lang.Float.valueOf(f3);
            androidx.compose.material3.InputPhase inputPhase5 = (androidx.compose.material3.InputPhase) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceableGroup(2067512179);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C:TextFieldImpl.kt#uh7d8r");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2067512179, i3, i4, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:347)");
            }
            int i8 = androidx.compose.material3.TextFieldTransitionScope.WhenMappings.$EnumSwitchMapping$0[inputPhase5.ordinal()];
            if (i8 == 1) {
                f4 = 1.0f;
            } else {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                } else if (!z) {
                    f4 = 1.0f;
                }
                f4 = 0.0f;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.State stateCreateTransitionAnimation2 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(transitionUpdateTransition, fValueOf2, java.lang.Float.valueOf(f4), textFieldTransitionScope$Transition$placeholderOpacity$2.invoke(transitionUpdateTransition.getSegment(), composerStartRestartGroup, java.lang.Integer.valueOf(i3)), vectorConverter2, "PlaceholderOpacity", composerStartRestartGroup, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.material3.TextFieldTransitionScope$Transition$prefixSuffixOpacity$2 textFieldTransitionScope$Transition$prefixSuffixOpacity$2 = new kotlin.jvm.functions.Function3<androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase>, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>>() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$prefixSuffixOpacity$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, int i9) {
                    composer2.startReplaceableGroup(1189967029);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1189967029, i9, -1, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:356)");
                    }
                    androidx.compose.animation.core.TweenSpec tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceableGroup();
                    return tweenSpecTween$default;
                }
            };
            composerStartRestartGroup.startReplaceableGroup(-1338768149);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateFloat)P(2)1165@46369L78:Transition.kt#pdpnli");
            androidx.compose.animation.core.TwoWayConverter<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> vectorConverter3 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
            composerStartRestartGroup.startReplaceableGroup(-142660079);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateValue)P(3,2)1082@42932L32,1083@42987L31,1084@43043L23,1086@43079L89:Transition.kt#pdpnli");
            androidx.compose.material3.InputPhase inputPhase6 = (androidx.compose.material3.InputPhase) transitionUpdateTransition.getCurrentState();
            composerStartRestartGroup.startReplaceableGroup(5829913);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C:TextFieldImpl.kt#uh7d8r");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(5829913, 0, i4, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:358)");
            }
            int i9 = androidx.compose.material3.TextFieldTransitionScope.WhenMappings.$EnumSwitchMapping$0[inputPhase6.ordinal()];
            if (i9 == 1) {
                f5 = 1.0f;
            } else {
                if (i9 != 2) {
                    if (i9 != 3) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                } else if (z) {
                    f5 = 0.0f;
                }
                f5 = 1.0f;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceableGroup();
            java.lang.Float fValueOf3 = java.lang.Float.valueOf(f5);
            androidx.compose.material3.InputPhase inputPhase7 = (androidx.compose.material3.InputPhase) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceableGroup(5829913);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C:TextFieldImpl.kt#uh7d8r");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(5829913, 0, i4, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:358)");
            }
            int i10 = androidx.compose.material3.TextFieldTransitionScope.WhenMappings.$EnumSwitchMapping$0[inputPhase7.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                } else if (z) {
                    f6 = 0.0f;
                }
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.State stateCreateTransitionAnimation3 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(transitionUpdateTransition, fValueOf3, java.lang.Float.valueOf(f6), textFieldTransitionScope$Transition$prefixSuffixOpacity$2.invoke(transitionUpdateTransition.getSegment(), composerStartRestartGroup, 0), vectorConverter3, "PrefixSuffixOpacity", composerStartRestartGroup, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.material3.TextFieldTransitionScope$Transition$labelTextStyleColor$2 textFieldTransitionScope$Transition$labelTextStyleColor$2 = new kotlin.jvm.functions.Function3<androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase>, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color>>() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$labelTextStyleColor$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, int i11) {
                    composer2.startReplaceableGroup(2041936647);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(2041936647, i11, -1, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:366)");
                    }
                    androidx.compose.animation.core.TweenSpec tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceableGroup();
                    return tweenSpecTween$default;
                }
            };
            composerStartRestartGroup.startReplaceableGroup(-1939694975);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateColor)P(2)68@3220L31,69@3287L70,73@3370L70:Transition.kt#xbi5r1");
            androidx.compose.material3.InputPhase inputPhase8 = (androidx.compose.material3.InputPhase) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceableGroup(-1468066062);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C:TextFieldImpl.kt#uh7d8r");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1468066062, 0, i4, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:369)");
            }
            long j3 = androidx.compose.material3.TextFieldTransitionScope.WhenMappings.$EnumSwitchMapping$0[inputPhase8.ordinal()] == 1 ? j : j2;
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.graphics.colorspace.ColorSpace colorSpaceM3478getColorSpaceimpl = androidx.compose.ui.graphics.Color.m3478getColorSpaceimpl(j3);
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(colorSpaceM3478getColorSpaceimpl);
            java.lang.Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (androidx.compose.animation.core.TwoWayConverter) androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(androidx.compose.ui.graphics.Color.INSTANCE).invoke(colorSpaceM3478getColorSpaceimpl);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.animation.core.TwoWayConverter twoWayConverter = (androidx.compose.animation.core.TwoWayConverter) objRememberedValue;
            composerStartRestartGroup.startReplaceableGroup(-142660079);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateValue)P(3,2)1082@42932L32,1083@42987L31,1084@43043L23,1086@43079L89:Transition.kt#pdpnli");
            androidx.compose.material3.InputPhase inputPhase9 = (androidx.compose.material3.InputPhase) transitionUpdateTransition.getCurrentState();
            composerStartRestartGroup.startReplaceableGroup(-1468066062);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C:TextFieldImpl.kt#uh7d8r");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1468066062, 0, i4, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:369)");
            }
            long j4 = androidx.compose.material3.TextFieldTransitionScope.WhenMappings.$EnumSwitchMapping$0[inputPhase9.ordinal()] == 1 ? j : j2;
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.graphics.Color colorM3464boximpl = androidx.compose.ui.graphics.Color.m3464boximpl(j4);
            androidx.compose.material3.InputPhase inputPhase10 = (androidx.compose.material3.InputPhase) transitionUpdateTransition.getTargetState();
            composerStartRestartGroup.startReplaceableGroup(-1468066062);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C:TextFieldImpl.kt#uh7d8r");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1468066062, 0, i4, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:369)");
            }
            long j5 = androidx.compose.material3.TextFieldTransitionScope.WhenMappings.$EnumSwitchMapping$0[inputPhase10.ordinal()] == 1 ? j : j2;
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.State stateCreateTransitionAnimation4 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(transitionUpdateTransition, colorM3464boximpl, androidx.compose.ui.graphics.Color.m3464boximpl(j5), textFieldTransitionScope$Transition$labelTextStyleColor$2.invoke(transitionUpdateTransition.getSegment(), composerStartRestartGroup, 0), twoWayConverter, "LabelTextStyleColor", composerStartRestartGroup, 229376);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.material3.TextFieldTransitionScope$Transition$labelContentColor$2 textFieldTransitionScope$Transition$labelContentColor$2 = new kotlin.jvm.functions.Function3<androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase>, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color>>() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$labelContentColor$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    return invoke(segment, composer2, num.intValue());
                }

                public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.InputPhase> segment, androidx.compose.runtime.Composer composer2, int i11) {
                    composer2.startReplaceableGroup(766065458);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(766065458, i11, -1, "androidx.compose.material3.TextFieldTransitionScope.Transition.<anonymous> (TextFieldImpl.kt:376)");
                    }
                    androidx.compose.animation.core.TweenSpec tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    composer2.endReplaceableGroup();
                    return tweenSpecTween$default;
                }
            };
            int i11 = (i2 & 7168) | 384;
            composerStartRestartGroup.startReplaceableGroup(-1939694975);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateColor)P(2)68@3220L31,69@3287L70,73@3370L70:Transition.kt#xbi5r1");
            androidx.compose.ui.graphics.colorspace.ColorSpace colorSpaceM3478getColorSpaceimpl2 = androidx.compose.ui.graphics.Color.m3478getColorSpaceimpl(function3.invoke(transitionUpdateTransition.getTargetState(), composerStartRestartGroup, java.lang.Integer.valueOf((i11 >> 6) & 112)).m3484unboximpl());
            composerStartRestartGroup.startReplaceableGroup(1157296644);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember)P(1):Composables.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(colorSpaceM3478getColorSpaceimpl2);
            java.lang.Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = (androidx.compose.animation.core.TwoWayConverter) androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(androidx.compose.ui.graphics.Color.INSTANCE).invoke(colorSpaceM3478getColorSpaceimpl2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            int i12 = (i11 & 14) | 64;
            int i13 = i11 << 3;
            int i14 = (i13 & 57344) | i12 | (i13 & 896) | (i13 & 7168);
            composerStartRestartGroup.startReplaceableGroup(-142660079);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(animateValue)P(3,2)1082@42932L32,1083@42987L31,1084@43043L23,1086@43079L89:Transition.kt#pdpnli");
            int i15 = (i14 >> 9) & 112;
            androidx.compose.runtime.State stateCreateTransitionAnimation5 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(transitionUpdateTransition, function3.invoke(transitionUpdateTransition.getCurrentState(), composerStartRestartGroup, java.lang.Integer.valueOf(i15)), function3.invoke(transitionUpdateTransition.getTargetState(), composerStartRestartGroup, java.lang.Integer.valueOf(i15)), textFieldTransitionScope$Transition$labelContentColor$2.invoke(transitionUpdateTransition.getSegment(), composerStartRestartGroup, java.lang.Integer.valueOf((i14 >> 3) & 112)), (androidx.compose.animation.core.TwoWayConverter) objRememberedValue2, "LabelContentColor", composerStartRestartGroup, (i14 & 14) | ((i14 << 9) & 57344) | (458752 & (i14 << 6)));
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            function7.invoke(java.lang.Float.valueOf(Transition_DTcfvLk$lambda$1(stateCreateTransitionAnimation)), androidx.compose.ui.graphics.Color.m3464boximpl(Transition_DTcfvLk$lambda$7(stateCreateTransitionAnimation4)), androidx.compose.ui.graphics.Color.m3464boximpl(Transition_DTcfvLk$lambda$8(stateCreateTransitionAnimation5)), java.lang.Float.valueOf(Transition_DTcfvLk$lambda$3(stateCreateTransitionAnimation2)), java.lang.Float.valueOf(Transition_DTcfvLk$lambda$5(stateCreateTransitionAnimation3)), composerStartRestartGroup, java.lang.Integer.valueOf(458752 & i2));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TextFieldTransitionScope$Transition$1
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
                    this.$tmp0_rcvr.m2188TransitionDTcfvLk(inputPhase, j, j2, function3, z, function7, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    private static final float Transition_DTcfvLk$lambda$1(androidx.compose.runtime.State<java.lang.Float> state) {
        return state.getValue().floatValue();
    }

    private static final float Transition_DTcfvLk$lambda$3(androidx.compose.runtime.State<java.lang.Float> state) {
        return state.getValue().floatValue();
    }

    private static final float Transition_DTcfvLk$lambda$5(androidx.compose.runtime.State<java.lang.Float> state) {
        return state.getValue().floatValue();
    }

    private static final long Transition_DTcfvLk$lambda$7(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
        return state.getValue().m3484unboximpl();
    }

    private static final long Transition_DTcfvLk$lambda$8(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
        return state.getValue().m3484unboximpl();
    }
}
