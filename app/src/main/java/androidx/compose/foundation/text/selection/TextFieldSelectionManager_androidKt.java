package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\b²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u008e\u0002"}, d2 = {"isShiftPressed", "", "Landroidx/compose/ui/input/pointer/PointerEvent;", "(Landroidx/compose/ui/input/pointer/PointerEvent;)Z", "textFieldMagnifier", "Landroidx/compose/ui/Modifier;", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "foundation_release", "magnifierSize", "Landroidx/compose/ui/unit/IntSize;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldSelectionManager_androidKt {
    public static final boolean isShiftPressed(androidx.compose.ui.input.pointer.PointerEvent pointerEvent) {
        return false;
    }

    public static final androidx.compose.ui.Modifier textFieldMagnifier(androidx.compose.ui.Modifier modifier, androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager) {
        return !androidx.compose.foundation.Magnifier_androidKt.isPlatformMagnifierSupported$default(0, 1, null) ? modifier : androidx.compose.ui.ComposedModifierKt.composed$default(modifier, null, new androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.AnonymousClass1(textFieldSelectionManager), 1, null);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1, reason: invalid class name */
    /* JADX INFO: compiled from: TextFieldSelectionManager.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.ui.Modifier> {
        final /* synthetic */ androidx.compose.foundation.text.selection.TextFieldSelectionManager $manager;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager) {
            super(3);
            this.$manager = textFieldSelectionManager;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier modifier, androidx.compose.runtime.Composer composer, java.lang.Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier modifier, androidx.compose.runtime.Composer composer, int i) {
            composer.startReplaceableGroup(1980580247);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C45@1877L7,46@1914L41:TextFieldSelectionManager.android.kt#eksfi3");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1980580247, i, -1, "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:45)");
            }
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume = composer.consume(localDensity);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
            final androidx.compose.ui.unit.Density density = (androidx.compose.ui.unit.Density) objConsume;
            composer.startReplaceableGroup(-492369756);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
            java.lang.Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(androidx.compose.ui.unit.IntSize.m5957boximpl(androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g()), null, 2, null);
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            final androidx.compose.runtime.MutableState mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
            final androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager = this.$manager;
            kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> function0 = new kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.textFieldMagnifier.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ androidx.compose.ui.geometry.Offset invoke() {
                    return androidx.compose.ui.geometry.Offset.m3222boximpl(m1130invokeF1C5BW0());
                }

                /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
                public final long m1130invokeF1C5BW0() {
                    return androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.m1129calculateSelectionMagnifierCenterAndroidO0kMr_c(textFieldSelectionManager, androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.AnonymousClass1.invoke$lambda$1(mutableState));
                }
            };
            composer.startReplaceableGroup(-233457119);
            boolean zChanged = composer.changed(mutableState) | composer.changed(density);
            java.lang.Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<? extends androidx.compose.ui.geometry.Offset>, androidx.compose.ui.Modifier>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier invoke(kotlin.jvm.functions.Function0<? extends androidx.compose.ui.geometry.Offset> function1) {
                        return invoke2((kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>) function1);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final androidx.compose.ui.Modifier invoke2(final kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> function1) {
                        androidx.compose.ui.Modifier.Companion companion = androidx.compose.ui.Modifier.INSTANCE;
                        kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> function2 = new kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ androidx.compose.ui.geometry.Offset invoke(androidx.compose.ui.unit.Density density2) {
                                return androidx.compose.ui.geometry.Offset.m3222boximpl(m1131invoketuRUvjQ(density2));
                            }

                            /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
                            public final long m1131invoketuRUvjQ(androidx.compose.ui.unit.Density density2) {
                                return function1.invoke().getPackedValue();
                            }
                        };
                        final androidx.compose.ui.unit.Density density2 = density;
                        final androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntSize> mutableState2 = mutableState;
                        return androidx.compose.foundation.Magnifier_androidKt.m344magnifierjPUL71Q$default(companion, function2, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.unit.DpSize, kotlin.Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.unit.DpSize dpSize) {
                                m1132invokeEaSLcWc(dpSize.getPackedValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke-EaSLcWc, reason: not valid java name */
                            public final void m1132invokeEaSLcWc(long j) {
                                androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntSize> mutableState3 = mutableState2;
                                androidx.compose.ui.unit.Density density3 = density2;
                                androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.AnonymousClass1.invoke$lambda$2(mutableState3, androidx.compose.ui.unit.IntSizeKt.IntSize(density3.mo371roundToPx0680j_4(androidx.compose.ui.unit.DpSize.m5893getWidthD9Ej5fM(j)), density3.mo371roundToPx0680j_4(androidx.compose.ui.unit.DpSize.m5891getHeightD9Ej5fM(j))));
                            }
                        }, 0.0f, true, 0L, 0.0f, 0.0f, false, androidx.compose.foundation.PlatformMagnifierFactory.INSTANCE.getForCurrentPlatform(), 490, null);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            composer.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierAnimatedSelectionMagnifier = androidx.compose.foundation.text.selection.SelectionMagnifierKt.animatedSelectionMagnifier(modifier, function0, (kotlin.jvm.functions.Function1) objRememberedValue2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return modifierAnimatedSelectionMagnifier;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invoke$lambda$1(androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntSize> mutableState) {
            return mutableState.getValue().getPackedValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(androidx.compose.runtime.MutableState<androidx.compose.ui.unit.IntSize> mutableState, long j) {
            mutableState.setValue(androidx.compose.ui.unit.IntSize.m5957boximpl(j));
        }
    }
}
