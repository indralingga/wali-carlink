package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: SelectionMagnifier.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0003¢\u0006\u0002\u0010\u0013\u001aC\u0010\u0014\u001a\u00020\u0015*\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122'\u0010\u0017\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00020\u0012¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00150\u0018H\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0016\u0010\u0005\u001a\u00020\u0002X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\"\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c²\u0006\n\u0010\u001b\u001a\u00020\u0002X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0002X\u008a\u0084\u0002"}, d2 = {"MagnifierSpringSpec", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/ui/geometry/Offset;", "getMagnifierSpringSpec", "()Landroidx/compose/animation/core/SpringSpec;", "OffsetDisplacementThreshold", "getOffsetDisplacementThreshold", "()J", "J", "UnspecifiedAnimationVector2D", "Landroidx/compose/animation/core/AnimationVector2D;", "UnspecifiedSafeOffsetVectorConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "getUnspecifiedSafeOffsetVectorConverter", "()Landroidx/compose/animation/core/TwoWayConverter;", "rememberAnimatedMagnifierPosition", "Landroidx/compose/runtime/State;", "targetCalculation", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "animatedSelectionMagnifier", "Landroidx/compose/ui/Modifier;", "magnifierCenter", "platformMagnifier", "Lkotlin/Function1;", "Lkotlin/ParameterName;", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "animatedCenter", "foundation_release", "targetValue"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionMagnifierKt {
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Offset> MagnifierSpringSpec;
    private static final long OffsetDisplacementThreshold;
    private static final androidx.compose.animation.core.AnimationVector2D UnspecifiedAnimationVector2D = new androidx.compose.animation.core.AnimationVector2D(Float.NaN, Float.NaN);
    private static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> UnspecifiedSafeOffsetVectorConverter = androidx.compose.animation.core.VectorConvertersKt.TwoWayConverter(new kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.AnimationVector2D invoke(androidx.compose.ui.geometry.Offset offset) {
            return m1072invokek4lQ0M(offset.getPackedValue());
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final androidx.compose.animation.core.AnimationVector2D m1072invokek4lQ0M(long j) {
            if (androidx.compose.ui.geometry.OffsetKt.m3252isSpecifiedk4lQ0M(j)) {
                return new androidx.compose.animation.core.AnimationVector2D(androidx.compose.ui.geometry.Offset.m3233getXimpl(j), androidx.compose.ui.geometry.Offset.m3234getYimpl(j));
            }
            return androidx.compose.foundation.text.selection.SelectionMagnifierKt.UnspecifiedAnimationVector2D;
        }
    }, new kotlin.jvm.functions.Function1<androidx.compose.animation.core.AnimationVector2D, androidx.compose.ui.geometry.Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.geometry.Offset invoke(androidx.compose.animation.core.AnimationVector2D animationVector2D) {
            return androidx.compose.ui.geometry.Offset.m3222boximpl(m1073invoketuRUvjQ(animationVector2D));
        }

        /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
        public final long m1073invoketuRUvjQ(androidx.compose.animation.core.AnimationVector2D animationVector2D) {
            return androidx.compose.ui.geometry.OffsetKt.Offset(animationVector2D.getV1(), animationVector2D.getV2());
        }
    });

    public static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Offset> getMagnifierSpringSpec() {
        return MagnifierSpringSpec;
    }

    public static final long getOffsetDisplacementThreshold() {
        return OffsetDisplacementThreshold;
    }

    public static final androidx.compose.animation.core.TwoWayConverter<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> getUnspecifiedSafeOffsetVectorConverter() {
        return UnspecifiedSafeOffsetVectorConverter;
    }

    static {
        long jOffset = androidx.compose.ui.geometry.OffsetKt.Offset(0.01f, 0.01f);
        OffsetDisplacementThreshold = jOffset;
        MagnifierSpringSpec = new androidx.compose.animation.core.SpringSpec<>(0.0f, 0.0f, androidx.compose.ui.geometry.Offset.m3222boximpl(jOffset), 3, null);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelectionMagnifier.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroidx/compose/ui/Modifier;", "invoke", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.ui.Modifier> {
        final /* synthetic */ kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> $magnifierCenter;
        final /* synthetic */ kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>, androidx.compose.ui.Modifier> $platformMagnifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> function0, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>, ? extends androidx.compose.ui.Modifier> function1) {
            super(3);
            this.$magnifierCenter = function0;
            this.$platformMagnifier = function1;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier modifier, androidx.compose.runtime.Composer composer, java.lang.Integer num) {
            return invoke(modifier, composer, num.intValue());
        }

        public final androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier modifier, androidx.compose.runtime.Composer composer, int i) {
            composer.startReplaceableGroup(759876635);
            androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C65@2502L70:SelectionMagnifier.kt#eksfi3");
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(759876635, i, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:65)");
            }
            final androidx.compose.runtime.State stateRememberAnimatedMagnifierPosition = androidx.compose.foundation.text.selection.SelectionMagnifierKt.rememberAnimatedMagnifierPosition(this.$magnifierCenter, composer, 0);
            kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>, androidx.compose.ui.Modifier> function1 = this.$platformMagnifier;
            composer.startReplaceableGroup(1227294510);
            boolean zChanged = composer.changed(stateRememberAnimatedMagnifierPosition);
            java.lang.Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ androidx.compose.ui.geometry.Offset invoke() {
                        return androidx.compose.ui.geometry.Offset.m3222boximpl(m1074invokeF1C5BW0());
                    }

                    /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
                    public final long m1074invokeF1C5BW0() {
                        return androidx.compose.foundation.text.selection.SelectionMagnifierKt.AnonymousClass1.invoke$lambda$0(stateRememberAnimatedMagnifierPosition);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            composer.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierInvoke = function1.invoke((kotlin.jvm.functions.Function0) objRememberedValue);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            composer.endReplaceableGroup();
            return modifierInvoke;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> state) {
            return state.getValue().getPackedValue();
        }
    }

    public static final androidx.compose.ui.Modifier animatedSelectionMagnifier(androidx.compose.ui.Modifier modifier, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> function0, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>, ? extends androidx.compose.ui.Modifier> function1) {
        return androidx.compose.ui.ComposedModifierKt.composed$default(modifier, null, new androidx.compose.foundation.text.selection.SelectionMagnifierKt.AnonymousClass1(function0, function1), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> rememberAnimatedMagnifierPosition(kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset> function0, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1589795249);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberAnimatedMagnifierPosition)77@2973L46,78@3041L208,82@3254L1186:SelectionMagnifier.kt#eksfi3");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1589795249, i, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:76)");
        }
        composer.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(function0);
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        androidx.compose.runtime.State state = (androidx.compose.runtime.State) objRememberedValue;
        composer.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
        java.lang.Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new androidx.compose.animation.core.Animatable(androidx.compose.ui.geometry.Offset.m3222boximpl(rememberAnimatedMagnifierPosition$lambda$1(state)), getUnspecifiedSafeOffsetVectorConverter(), androidx.compose.ui.geometry.Offset.m3222boximpl(getOffsetDisplacementThreshold()), null, 8, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        androidx.compose.animation.core.Animatable animatable = (androidx.compose.animation.core.Animatable) objRememberedValue2;
        androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new androidx.compose.foundation.text.selection.SelectionMagnifierKt.C03171(state, animatable, null), composer, 70);
        androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> stateAsState = animatable.asState();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return stateAsState;
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectionMagnifier.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1", f = "SelectionMagnifier.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
    static final class C03171 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ androidx.compose.animation.core.Animatable<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> $animatable;
        final /* synthetic */ androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> $targetValue$delegate;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03171(androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> state, androidx.compose.animation.core.Animatable<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> animatable, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.SelectionMagnifierKt.C03171> continuation) {
            super(2, continuation);
            this.$targetValue$delegate = state;
            this.$animatable = animatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.foundation.text.selection.SelectionMagnifierKt.C03171 c03171 = new androidx.compose.foundation.text.selection.SelectionMagnifierKt.C03171(this.$targetValue$delegate, this.$animatable, continuation);
            c03171.L$0 = obj;
            return c03171;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.foundation.text.selection.SelectionMagnifierKt.C03171) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                final kotlinx.coroutines.CoroutineScope coroutineScope = (kotlinx.coroutines.CoroutineScope) this.L$0;
                final androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> state = this.$targetValue$delegate;
                kotlinx.coroutines.flow.Flow flowSnapshotFlow = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(new kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ androidx.compose.ui.geometry.Offset invoke() {
                        return androidx.compose.ui.geometry.Offset.m3222boximpl(m1075invokeF1C5BW0());
                    }

                    /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
                    public final long m1075invokeF1C5BW0() {
                        return androidx.compose.foundation.text.selection.SelectionMagnifierKt.rememberAnimatedMagnifierPosition$lambda$1(state);
                    }
                });
                final androidx.compose.animation.core.Animatable<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> animatable = this.$animatable;
                this.label = 1;
                if (flowSnapshotFlow.collect(new kotlinx.coroutines.flow.FlowCollector() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt.rememberAnimatedMagnifierPosition.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object obj2, kotlin.coroutines.Continuation continuation) {
                        return m1076emit3MmeM6k(((androidx.compose.ui.geometry.Offset) obj2).getPackedValue(), continuation);
                    }

                    /* JADX INFO: renamed from: emit-3MmeM6k, reason: not valid java name */
                    public final java.lang.Object m1076emit3MmeM6k(long j, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                        if (androidx.compose.ui.geometry.OffsetKt.m3252isSpecifiedk4lQ0M(animatable.getValue().getPackedValue()) && androidx.compose.ui.geometry.OffsetKt.m3252isSpecifiedk4lQ0M(j) && androidx.compose.ui.geometry.Offset.m3234getYimpl(animatable.getValue().getPackedValue()) != androidx.compose.ui.geometry.Offset.m3234getYimpl(j)) {
                            kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new androidx.compose.foundation.text.selection.SelectionMagnifierKt.C03171.AnonymousClass2.C00591(animatable, j, null), 3, null);
                            return kotlin.Unit.INSTANCE;
                        }
                        java.lang.Object objSnapTo = animatable.snapTo(androidx.compose.ui.geometry.Offset.m3222boximpl(j), continuation);
                        return objSnapTo == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSnapTo : kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$2$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: SelectionMagnifier.kt */
                    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
                    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$2$1", f = "SelectionMagnifier.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
                    static final class C00591 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
                        final /* synthetic */ androidx.compose.animation.core.Animatable<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> $animatable;
                        final /* synthetic */ long $targetValue;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C00591(androidx.compose.animation.core.Animatable<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> animatable, long j, kotlin.coroutines.Continuation<? super androidx.compose.foundation.text.selection.SelectionMagnifierKt.C03171.AnonymousClass2.C00591> continuation) {
                            super(2, continuation);
                            this.$animatable = animatable;
                            this.$targetValue = j;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                            return new androidx.compose.foundation.text.selection.SelectionMagnifierKt.C03171.AnonymousClass2.C00591(this.$animatable, this.$targetValue, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final java.lang.Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                            return ((androidx.compose.foundation.text.selection.SelectionMagnifierKt.C03171.AnonymousClass2.C00591) create(coroutineScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                kotlin.ResultKt.throwOnFailure(obj);
                                this.label = 1;
                                if (androidx.compose.animation.core.Animatable.animateTo$default(this.$animatable, androidx.compose.ui.geometry.Offset.m3222boximpl(this.$targetValue), androidx.compose.foundation.text.selection.SelectionMagnifierKt.getMagnifierSpringSpec(), null, null, this, 12, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                kotlin.ResultKt.throwOnFailure(obj);
                            }
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.ResultKt.throwOnFailure(obj);
            }
            return kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long rememberAnimatedMagnifierPosition$lambda$1(androidx.compose.runtime.State<androidx.compose.ui.geometry.Offset> state) {
        return state.getValue().getPackedValue();
    }
}
