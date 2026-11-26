package androidx.compose.foundation.lazy.grid;

/* JADX INFO: compiled from: LazyGrid.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a~\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u0015¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0002\u0010\u0018\u001av\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001a¢\u0006\u0002\b\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010!\u001a\u00020\"H\u0003¢\u0006\u0002\u0010#¨\u0006$"}, d2 = {"LazyGrid", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "slots", "Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "isVertical", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "rememberLazyGridMeasurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/lazy/grid/LazyGridSlotsProvider;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function2;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyGridKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0131  */
    /* JADX WARN: Code duplicated, block: B:109:0x013c  */
    /* JADX WARN: Code duplicated, block: B:110:0x013f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0143  */
    /* JADX WARN: Code duplicated, block: B:114:0x0149  */
    /* JADX WARN: Code duplicated, block: B:115:0x014b  */
    /* JADX WARN: Code duplicated, block: B:117:0x014f  */
    /* JADX WARN: Code duplicated, block: B:120:0x015b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0173  */
    /* JADX WARN: Code duplicated, block: B:128:0x017b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0196 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0198  */
    /* JADX WARN: Code duplicated, block: B:137:0x019d  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:144:0x01af  */
    /* JADX WARN: Code duplicated, block: B:147:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:155:0x021c  */
    /* JADX WARN: Code duplicated, block: B:158:0x027c  */
    /* JADX WARN: Code duplicated, block: B:159:0x027f  */
    /* JADX WARN: Code duplicated, block: B:162:0x033c  */
    /* JADX WARN: Code duplicated, block: B:166:0x034b  */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:90:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x010f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0121  */
    public static final void LazyGrid(androidx.compose.ui.Modifier modifier, final androidx.compose.foundation.lazy.grid.LazyGridState lazyGridState, final androidx.compose.foundation.lazy.grid.LazyGridSlotsProvider lazyGridSlotsProvider, androidx.compose.foundation.layout.PaddingValues paddingValues, boolean z, final boolean z2, androidx.compose.foundation.gestures.FlingBehavior flingBehavior, final boolean z3, final androidx.compose.foundation.layout.Arrangement.Vertical vertical, final androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, final kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.grid.LazyGridScope, kotlin.Unit> function1, androidx.compose.runtime.Composer composer, final int i, final int i2, final int i3) {
        androidx.compose.ui.Modifier modifier2;
        int i4;
        androidx.compose.foundation.layout.PaddingValues paddingValues2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        androidx.compose.ui.Modifier.Companion companion;
        androidx.compose.foundation.layout.PaddingValues paddingValuesM619PaddingValues0680j_4;
        boolean z4;
        androidx.compose.foundation.gestures.FlingBehavior flingBehavior2;
        int i13;
        java.lang.Object objRememberedValue;
        androidx.compose.foundation.gestures.Orientation orientation;
        androidx.compose.runtime.Composer composer2;
        final boolean z5;
        final androidx.compose.ui.Modifier modifier3;
        final androidx.compose.foundation.layout.PaddingValues paddingValues3;
        final androidx.compose.foundation.gestures.FlingBehavior flingBehavior3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        int i14;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-649686062);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(LazyGrid)P(5,8,7,1,6,4,2,9,10,3)68@3230L15,78@3671L18,80@3720L50,82@3796L51,84@3874L24,85@3923L244,104@4440L277,113@4837L48,116@5048L7,112@4781L376,124@5381L7,100@4295L1571:LazyGrid.kt#7791vq");
        int i15 = i3 & 1;
        if (i15 != 0) {
            i4 = i | 6;
            modifier2 = modifier;
        } else if ((i & 14) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 112) == 0) {
            i4 |= composerStartRestartGroup.changed(lazyGridState) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 896) == 0) {
            i4 |= composerStartRestartGroup.changed(lazyGridSlotsProvider) ? 256 : 128;
        }
        int i16 = i3 & 8;
        if (i16 == 0) {
            if ((i & 7168) == 0) {
                paddingValues2 = paddingValues;
                i4 |= composerStartRestartGroup.changed(paddingValues2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                i4 |= 24576;
            } else if ((i & 57344) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((i3 & 32) != 0) {
                if ((i & 458752) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                }
                if ((i & 3670016) != 0) {
                    if ((i3 & 64) == 0 || !composerStartRestartGroup.changed(flingBehavior)) {
                        i14 = 524288;
                    } else {
                        i14 = 1048576;
                    }
                    i4 |= i14;
                }
                if ((i3 & 128) != 0) {
                    if ((i & 29360128) == 0) {
                        if (composerStartRestartGroup.changed(z3)) {
                            i8 = 8388608;
                        } else {
                            i8 = 4194304;
                        }
                        i4 |= i8;
                    }
                    if ((i3 & 256) != 0) {
                        if ((234881024 & i) == 0) {
                            if (composerStartRestartGroup.changed(vertical)) {
                                i9 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                            } else {
                                i9 = 33554432;
                            }
                            i4 |= i9;
                        }
                        if ((i3 & 512) != 0) {
                            if ((1879048192 & i) == 0) {
                                if (composerStartRestartGroup.changed(horizontal)) {
                                    i10 = 536870912;
                                } else {
                                    i10 = 268435456;
                                }
                                i4 |= i10;
                            }
                            if ((i3 & 1024) != 0) {
                                i11 = i2 | 6;
                            } else if ((i2 & 14) == 0) {
                                if (composerStartRestartGroup.changedInstance(function1)) {
                                    i12 = 4;
                                } else {
                                    i12 = 2;
                                }
                                i11 = i2 | i12;
                            } else {
                                i11 = i2;
                            }
                            if ((i4 & 1533916891) == 306783378 || (i11 & 11) != 2 || !composerStartRestartGroup.getSkipping()) {
                                composerStartRestartGroup.startDefaults();
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i15 != 0) {
                                        companion = androidx.compose.ui.Modifier.INSTANCE;
                                    } else {
                                        companion = modifier2;
                                    }
                                    if (i16 != 0) {
                                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                    } else {
                                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                    }
                                    z4 = i5 == 0 ? z : false;
                                    if ((i3 & 64) != 0) {
                                        i4 &= -3670017;
                                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                    } else {
                                        flingBehavior2 = flingBehavior;
                                    }
                                    i13 = i4;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 64) != 0) {
                                        i4 &= -3670017;
                                    }
                                    flingBehavior2 = flingBehavior;
                                    companion = modifier2;
                                    i13 = i4;
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                    z4 = z;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                                }
                                androidx.compose.foundation.OverscrollEffect overscrollEffect = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                                int i17 = i13 >> 3;
                                int i18 = i17 & 14;
                                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i18);
                                int i19 = i13 >> 9;
                                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i19 & 112) | i18);
                                composerStartRestartGroup.startReplaceableGroup(773894976);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                                composerStartRestartGroup.startReplaceableGroup(-492369756);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                    objRememberedValue = compositionScopedCoroutineScopeCanceller;
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                kotlinx.coroutines.CoroutineScope coroutineScope = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                                composerStartRestartGroup.endReplaceableGroup();
                                int i20 = i13;
                                boolean z6 = z4;
                                androidx.compose.ui.Modifier modifier4 = companion;
                                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i19 & 3670016) | (i17 & 29360128));
                                lazyGridState.setVertical$foundation_release(z2);
                                if (z2) {
                                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                                } else {
                                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                                }
                                androidx.compose.foundation.gestures.Orientation orientation2 = orientation;
                                androidx.compose.ui.Modifier modifierClipScrollableContainer = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier4.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda, lazyLayoutSemanticStateRememberLazyGridSemanticState, orientation2, z3, z6, composerStartRestartGroup, (i19 & 57344) | ((i20 << 3) & 458752)), orientation2);
                                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i18);
                                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release = lazyGridState.getBeyondBoundsInfo();
                                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                java.lang.Object objConsume = composerStartRestartGroup.consume(localLayoutDirection);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                composer2 = composerStartRestartGroup;
                                androidx.compose.ui.Modifier modifierOverscroll = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState, beyondBoundsInfo$foundation_release, z6, (androidx.compose.ui.unit.LayoutDirection) objConsume, orientation2, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i17 & 7168) | (i17 & 3670016)), overscrollEffect);
                                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                                java.lang.Object objConsume2 = composer2.consume(localLayoutDirection2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll, lazyGridState, orientation2, overscrollEffect, z3, scrollableDefaults.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume2, orientation2, z6), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy, composer2, 0, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                                z5 = z6;
                                modifier3 = modifier4;
                                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                                flingBehavior3 = flingBehavior2;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                z5 = z;
                                modifier3 = modifier2;
                                paddingValues3 = paddingValues2;
                                composer2 = composerStartRestartGroup;
                                flingBehavior3 = flingBehavior;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                        invoke(composer3, num.intValue());
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.runtime.Composer composer3, int i21) {
                                        androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 14) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 1533916891) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i110 = i13 >> 3;
                            int i111 = i110 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda2 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111);
                            int i112 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState2 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i112 & 112) | i111);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller2 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller2);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller2;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope2 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i21 = i13;
                            boolean z7 = z4;
                            androidx.compose.ui.Modifier modifier5 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy2 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda2, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope2, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i112 & 3670016) | (i110 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation3 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer2 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier5.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda2, lazyLayoutSemanticStateRememberLazyGridSemanticState2, orientation3, z3, z7, composerStartRestartGroup, (i112 & 57344) | ((i21 << 3) & 458752)), orientation3);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState2 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release2 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume3 = composerStartRestartGroup.consume(localLayoutDirection3);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll2 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer2, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState2, beyondBoundsInfo$foundation_release2, z7, (androidx.compose.ui.unit.LayoutDirection) objConsume3, orientation3, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i110 & 7168) | (i110 & 3670016)), overscrollEffect2);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume4 = composer2.consume(localLayoutDirection4);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda2, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll2, lazyGridState, orientation3, overscrollEffect2, z3, scrollableDefaults2.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume4, orientation3, z7), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy2, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z7;
                            modifier3 = modifier5;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect3 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i113 = i13 >> 3;
                            int i114 = i113 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda3 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i114);
                            int i115 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState3 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i115 & 112) | i114);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller3 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller3);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller3;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope3 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i22 = i13;
                            boolean z8 = z4;
                            androidx.compose.ui.Modifier modifier6 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy3 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda3, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope3, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i115 & 3670016) | (i113 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation4 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer3 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier6.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda3, lazyLayoutSemanticStateRememberLazyGridSemanticState3, orientation4, z3, z8, composerStartRestartGroup, (i115 & 57344) | ((i22 << 3) & 458752)), orientation4);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState3 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i114);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release3 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume5 = composerStartRestartGroup.consume(localLayoutDirection5);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll3 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer3, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState3, beyondBoundsInfo$foundation_release3, z8, (androidx.compose.ui.unit.LayoutDirection) objConsume5, orientation4, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i113 & 7168) | (i113 & 3670016)), overscrollEffect3);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults3 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume6 = composer2.consume(localLayoutDirection6);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda3, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll3, lazyGridState, orientation4, overscrollEffect3, z3, scrollableDefaults3.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume6, orientation4, z8), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy3, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z8;
                            modifier3 = modifier6;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i23) {
                                    androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                                }
                            });
                        }
                    }
                    i4 |= 100663296;
                    if ((i3 & 512) != 0) {
                        if ((1879048192 & i) == 0) {
                            if (composerStartRestartGroup.changed(horizontal)) {
                                i10 = 536870912;
                            } else {
                                i10 = 268435456;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 14) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 1533916891) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect4 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i116 = i13 >> 3;
                            int i117 = i116 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda4 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i117);
                            int i118 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState4 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i118 & 112) | i117);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller4 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller4);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller4;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope4 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i23 = i13;
                            boolean z9 = z4;
                            androidx.compose.ui.Modifier modifier7 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy4 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda4, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope4, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i118 & 3670016) | (i116 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation5 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer4 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier7.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda4, lazyLayoutSemanticStateRememberLazyGridSemanticState4, orientation5, z3, z9, composerStartRestartGroup, (i118 & 57344) | ((i23 << 3) & 458752)), orientation5);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState4 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i117);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release4 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume7 = composerStartRestartGroup.consume(localLayoutDirection7);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll4 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer4, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState4, beyondBoundsInfo$foundation_release4, z9, (androidx.compose.ui.unit.LayoutDirection) objConsume7, orientation5, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i116 & 7168) | (i116 & 3670016)), overscrollEffect4);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults4 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume8 = composer2.consume(localLayoutDirection8);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda4, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll4, lazyGridState, orientation5, overscrollEffect4, z3, scrollableDefaults4.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume8, orientation5, z9), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy4, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z9;
                            modifier3 = modifier7;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect5 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i119 = i13 >> 3;
                            int i1110 = i119 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda5 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1110);
                            int i1111 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState5 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111 & 112) | i1110);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller5 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller5);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller5;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope5 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i24 = i13;
                            boolean z10 = z4;
                            androidx.compose.ui.Modifier modifier8 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy5 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda5, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope5, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111 & 3670016) | (i119 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation6 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer5 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier8.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda5, lazyLayoutSemanticStateRememberLazyGridSemanticState5, orientation6, z3, z10, composerStartRestartGroup, (i1111 & 57344) | ((i24 << 3) & 458752)), orientation6);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState5 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1110);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release5 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume9 = composerStartRestartGroup.consume(localLayoutDirection9);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll5 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer5, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState5, beyondBoundsInfo$foundation_release5, z10, (androidx.compose.ui.unit.LayoutDirection) objConsume9, orientation6, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i119 & 7168) | (i119 & 3670016)), overscrollEffect5);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults5 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection10 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume10 = composer2.consume(localLayoutDirection10);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda5, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll5, lazyGridState, orientation6, overscrollEffect5, z3, scrollableDefaults5.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume10, orientation6, z10), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy5, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z10;
                            modifier3 = modifier8;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i25) {
                                    androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect6 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i1112 = i13 >> 3;
                        int i1113 = i1112 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda6 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1113);
                        int i1114 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState6 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1114 & 112) | i1113);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller6 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller6);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller6;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope6 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i25 = i13;
                        boolean z11 = z4;
                        androidx.compose.ui.Modifier modifier9 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy6 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda6, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope6, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1114 & 3670016) | (i1112 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation7 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer6 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier9.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda6, lazyLayoutSemanticStateRememberLazyGridSemanticState6, orientation7, z3, z11, composerStartRestartGroup, (i1114 & 57344) | ((i25 << 3) & 458752)), orientation7);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState6 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1113);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release6 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11 = composerStartRestartGroup.consume(localLayoutDirection11);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll6 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer6, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState6, beyondBoundsInfo$foundation_release6, z11, (androidx.compose.ui.unit.LayoutDirection) objConsume11, orientation7, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1112 & 7168) | (i1112 & 3670016)), overscrollEffect6);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults6 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection12 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume12 = composer2.consume(localLayoutDirection12);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda6, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll6, lazyGridState, orientation7, overscrollEffect6, z3, scrollableDefaults6.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume12, orientation7, z11), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy6, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z11;
                        modifier3 = modifier9;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect7 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i1115 = i13 >> 3;
                        int i1116 = i1115 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda7 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1116);
                        int i1117 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState7 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1117 & 112) | i1116);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller7 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller7);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller7;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope7 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i26 = i13;
                        boolean z12 = z4;
                        androidx.compose.ui.Modifier modifier10 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy7 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda7, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope7, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1117 & 3670016) | (i1115 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation8 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer7 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier10.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda7, lazyLayoutSemanticStateRememberLazyGridSemanticState7, orientation8, z3, z12, composerStartRestartGroup, (i1117 & 57344) | ((i26 << 3) & 458752)), orientation8);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState7 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1116);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release7 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection13 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume13 = composerStartRestartGroup.consume(localLayoutDirection13);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll7 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer7, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState7, beyondBoundsInfo$foundation_release7, z12, (androidx.compose.ui.unit.LayoutDirection) objConsume13, orientation8, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1115 & 7168) | (i1115 & 3670016)), overscrollEffect7);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults7 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume14 = composer2.consume(localLayoutDirection14);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda7, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll7, lazyGridState, orientation8, overscrollEffect7, z3, scrollableDefaults7.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume14, orientation8, z12), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy7, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z12;
                        modifier3 = modifier10;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i27) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 12582912;
                if ((i3 & 256) != 0) {
                    if ((234881024 & i) == 0) {
                        if (composerStartRestartGroup.changed(vertical)) {
                            i9 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i9 = 33554432;
                        }
                        i4 |= i9;
                    }
                    if ((i3 & 512) != 0) {
                        if ((1879048192 & i) == 0) {
                            if (composerStartRestartGroup.changed(horizontal)) {
                                i10 = 536870912;
                            } else {
                                i10 = 268435456;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 14) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 1533916891) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect8 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i1118 = i13 >> 3;
                            int i1119 = i1118 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda8 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1119);
                            int i11110 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState8 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11110 & 112) | i1119);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller8 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller8);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller8;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope8 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i27 = i13;
                            boolean z13 = z4;
                            androidx.compose.ui.Modifier modifier11 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy8 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda8, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope8, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11110 & 3670016) | (i1118 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation9 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer8 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda8, lazyLayoutSemanticStateRememberLazyGridSemanticState8, orientation9, z3, z13, composerStartRestartGroup, (i11110 & 57344) | ((i27 << 3) & 458752)), orientation9);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState8 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1119);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release8 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection15 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume15 = composerStartRestartGroup.consume(localLayoutDirection15);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll8 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer8, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState8, beyondBoundsInfo$foundation_release8, z13, (androidx.compose.ui.unit.LayoutDirection) objConsume15, orientation9, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1118 & 7168) | (i1118 & 3670016)), overscrollEffect8);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults8 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection16 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume16 = composer2.consume(localLayoutDirection16);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda8, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll8, lazyGridState, orientation9, overscrollEffect8, z3, scrollableDefaults8.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume16, orientation9, z13), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy8, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z13;
                            modifier3 = modifier11;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect9 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i11111 = i13 >> 3;
                            int i11112 = i11111 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda9 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11112);
                            int i11113 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState9 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11113 & 112) | i11112);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller9 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller9);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller9;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope9 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i28 = i13;
                            boolean z14 = z4;
                            androidx.compose.ui.Modifier modifier12 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy9 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda9, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope9, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11113 & 3670016) | (i11111 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation10 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer9 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier12.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda9, lazyLayoutSemanticStateRememberLazyGridSemanticState9, orientation10, z3, z14, composerStartRestartGroup, (i11113 & 57344) | ((i28 << 3) & 458752)), orientation10);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState9 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11112);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release9 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection17 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume17 = composerStartRestartGroup.consume(localLayoutDirection17);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll9 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer9, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState9, beyondBoundsInfo$foundation_release9, z14, (androidx.compose.ui.unit.LayoutDirection) objConsume17, orientation10, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111 & 7168) | (i11111 & 3670016)), overscrollEffect9);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults9 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection18 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume18 = composer2.consume(localLayoutDirection18);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda9, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll9, lazyGridState, orientation10, overscrollEffect9, z3, scrollableDefaults9.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume18, orientation10, z14), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy9, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z14;
                            modifier3 = modifier12;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i29) {
                                    androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect10 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i11114 = i13 >> 3;
                        int i11115 = i11114 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda10 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11115);
                        int i11116 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState10 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11116 & 112) | i11115);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller10 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller10);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller10;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope10 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i29 = i13;
                        boolean z15 = z4;
                        androidx.compose.ui.Modifier modifier13 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy10 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda10, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope10, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11116 & 3670016) | (i11114 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation11 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer10 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier13.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda10, lazyLayoutSemanticStateRememberLazyGridSemanticState10, orientation11, z3, z15, composerStartRestartGroup, (i11116 & 57344) | ((i29 << 3) & 458752)), orientation11);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState10 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11115);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release10 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection19 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume19 = composerStartRestartGroup.consume(localLayoutDirection19);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll10 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer10, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState10, beyondBoundsInfo$foundation_release10, z15, (androidx.compose.ui.unit.LayoutDirection) objConsume19, orientation11, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11114 & 7168) | (i11114 & 3670016)), overscrollEffect10);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults10 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume110 = composer2.consume(localLayoutDirection110);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda10, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll10, lazyGridState, orientation11, overscrollEffect10, z3, scrollableDefaults10.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume110, orientation11, z15), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy10, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z15;
                        modifier3 = modifier13;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect11 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i11117 = i13 >> 3;
                        int i11118 = i11117 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11118);
                        int i11119 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11119 & 112) | i11118);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller11;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope11 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i210 = i13;
                        boolean z16 = z4;
                        androidx.compose.ui.Modifier modifier14 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11119 & 3670016) | (i11117 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation12 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer11 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier14.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11, lazyLayoutSemanticStateRememberLazyGridSemanticState11, orientation12, z3, z16, composerStartRestartGroup, (i11119 & 57344) | ((i210 << 3) & 458752)), orientation12);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11118);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume111 = composerStartRestartGroup.consume(localLayoutDirection111);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll11 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11, beyondBoundsInfo$foundation_release11, z16, (androidx.compose.ui.unit.LayoutDirection) objConsume111, orientation12, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11117 & 7168) | (i11117 & 3670016)), overscrollEffect11);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume112 = composer2.consume(localLayoutDirection112);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11, lazyGridState, orientation12, overscrollEffect11, z3, scrollableDefaults11.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume112, orientation12, z16), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z16;
                        modifier3 = modifier14;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i211) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 100663296;
                if ((i3 & 512) != 0) {
                    if ((1879048192 & i) == 0) {
                        if (composerStartRestartGroup.changed(horizontal)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect12 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i111110 = i13 >> 3;
                        int i111111 = i111110 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda12 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111);
                        int i111112 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState12 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111112 & 112) | i111111);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller12 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller12);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller12;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope12 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i211 = i13;
                        boolean z17 = z4;
                        androidx.compose.ui.Modifier modifier15 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy12 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda12, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope12, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111112 & 3670016) | (i111110 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation13 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer12 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier15.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda12, lazyLayoutSemanticStateRememberLazyGridSemanticState12, orientation13, z3, z17, composerStartRestartGroup, (i111112 & 57344) | ((i211 << 3) & 458752)), orientation13);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState12 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release12 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume113 = composerStartRestartGroup.consume(localLayoutDirection113);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll12 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer12, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState12, beyondBoundsInfo$foundation_release12, z17, (androidx.compose.ui.unit.LayoutDirection) objConsume113, orientation13, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111110 & 7168) | (i111110 & 3670016)), overscrollEffect12);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults12 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume114 = composer2.consume(localLayoutDirection114);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda12, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll12, lazyGridState, orientation13, overscrollEffect12, z3, scrollableDefaults12.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume114, orientation13, z17), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy12, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z17;
                        modifier3 = modifier15;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect13 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i111113 = i13 >> 3;
                        int i111114 = i111113 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda13 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111114);
                        int i111115 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState13 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111115 & 112) | i111114);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller13 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller13);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller13;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope13 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i212 = i13;
                        boolean z18 = z4;
                        androidx.compose.ui.Modifier modifier16 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy13 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda13, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope13, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111115 & 3670016) | (i111113 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation14 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer13 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier16.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda13, lazyLayoutSemanticStateRememberLazyGridSemanticState13, orientation14, z3, z18, composerStartRestartGroup, (i111115 & 57344) | ((i212 << 3) & 458752)), orientation14);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState13 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111114);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release13 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume115 = composerStartRestartGroup.consume(localLayoutDirection115);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll13 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer13, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState13, beyondBoundsInfo$foundation_release13, z18, (androidx.compose.ui.unit.LayoutDirection) objConsume115, orientation14, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111113 & 7168) | (i111113 & 3670016)), overscrollEffect13);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults13 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume116 = composer2.consume(localLayoutDirection116);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda13, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll13, lazyGridState, orientation14, overscrollEffect13, z3, scrollableDefaults13.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume116, orientation14, z18), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy13, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z18;
                        modifier3 = modifier16;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i213) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect14 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111116 = i13 >> 3;
                    int i111117 = i111116 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda14 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111117);
                    int i111118 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState14 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111118 & 112) | i111117);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller14 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller14);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller14;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope14 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i213 = i13;
                    boolean z19 = z4;
                    androidx.compose.ui.Modifier modifier17 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy14 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda14, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope14, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111118 & 3670016) | (i111116 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation15 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer14 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier17.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda14, lazyLayoutSemanticStateRememberLazyGridSemanticState14, orientation15, z3, z19, composerStartRestartGroup, (i111118 & 57344) | ((i213 << 3) & 458752)), orientation15);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState14 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111117);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release14 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume117 = composerStartRestartGroup.consume(localLayoutDirection117);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll14 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer14, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState14, beyondBoundsInfo$foundation_release14, z19, (androidx.compose.ui.unit.LayoutDirection) objConsume117, orientation15, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111116 & 7168) | (i111116 & 3670016)), overscrollEffect14);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults14 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume118 = composer2.consume(localLayoutDirection118);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda14, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll14, lazyGridState, orientation15, overscrollEffect14, z3, scrollableDefaults14.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume118, orientation15, z19), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy14, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z19;
                    modifier3 = modifier17;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect15 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111119 = i13 >> 3;
                    int i1111110 = i111119 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda15 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111110);
                    int i1111111 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState15 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111 & 112) | i1111110);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller15 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller15);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller15;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope15 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i214 = i13;
                    boolean z110 = z4;
                    androidx.compose.ui.Modifier modifier18 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy15 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda15, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope15, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111 & 3670016) | (i111119 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation16 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer15 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier18.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda15, lazyLayoutSemanticStateRememberLazyGridSemanticState15, orientation16, z3, z110, composerStartRestartGroup, (i1111111 & 57344) | ((i214 << 3) & 458752)), orientation16);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState15 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111110);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release15 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume119 = composerStartRestartGroup.consume(localLayoutDirection119);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll15 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer15, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState15, beyondBoundsInfo$foundation_release15, z110, (androidx.compose.ui.unit.LayoutDirection) objConsume119, orientation16, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111119 & 7168) | (i111119 & 3670016)), overscrollEffect15);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults15 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1110 = composer2.consume(localLayoutDirection1110);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda15, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll15, lazyGridState, orientation16, overscrollEffect15, z3, scrollableDefaults15.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1110, orientation16, z110), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy15, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z110;
                    modifier3 = modifier18;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i215) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i7 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i4 |= i7;
            if ((i & 3670016) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 524288;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            if ((i3 & 128) != 0) {
                if ((i & 29360128) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((i3 & 256) != 0) {
                    if ((234881024 & i) == 0) {
                        if (composerStartRestartGroup.changed(vertical)) {
                            i9 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i9 = 33554432;
                        }
                        i4 |= i9;
                    }
                    if ((i3 & 512) != 0) {
                        if ((1879048192 & i) == 0) {
                            if (composerStartRestartGroup.changed(horizontal)) {
                                i10 = 536870912;
                            } else {
                                i10 = 268435456;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 14) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 1533916891) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect16 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i1111112 = i13 >> 3;
                            int i1111113 = i1111112 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda16 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111113);
                            int i1111114 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState16 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111114 & 112) | i1111113);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller16 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller16);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller16;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope16 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i215 = i13;
                            boolean z111 = z4;
                            androidx.compose.ui.Modifier modifier19 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy16 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda16, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope16, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111114 & 3670016) | (i1111112 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation17 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer16 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier19.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda16, lazyLayoutSemanticStateRememberLazyGridSemanticState16, orientation17, z3, z111, composerStartRestartGroup, (i1111114 & 57344) | ((i215 << 3) & 458752)), orientation17);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState16 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111113);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release16 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume1111 = composerStartRestartGroup.consume(localLayoutDirection1111);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll16 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer16, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState16, beyondBoundsInfo$foundation_release16, z111, (androidx.compose.ui.unit.LayoutDirection) objConsume1111, orientation17, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111112 & 7168) | (i1111112 & 3670016)), overscrollEffect16);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults16 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume1112 = composer2.consume(localLayoutDirection1112);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda16, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll16, lazyGridState, orientation17, overscrollEffect16, z3, scrollableDefaults16.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1112, orientation17, z111), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy16, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z111;
                            modifier3 = modifier19;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect17 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i1111115 = i13 >> 3;
                            int i1111116 = i1111115 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda17 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111116);
                            int i1111117 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState17 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111117 & 112) | i1111116);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller17 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller17);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller17;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope17 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i216 = i13;
                            boolean z112 = z4;
                            androidx.compose.ui.Modifier modifier110 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy17 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda17, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope17, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111117 & 3670016) | (i1111115 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation18 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer17 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier110.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda17, lazyLayoutSemanticStateRememberLazyGridSemanticState17, orientation18, z3, z112, composerStartRestartGroup, (i1111117 & 57344) | ((i216 << 3) & 458752)), orientation18);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState17 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111116);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release17 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume1113 = composerStartRestartGroup.consume(localLayoutDirection1113);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll17 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer17, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState17, beyondBoundsInfo$foundation_release17, z112, (androidx.compose.ui.unit.LayoutDirection) objConsume1113, orientation18, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111115 & 7168) | (i1111115 & 3670016)), overscrollEffect17);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults17 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume1114 = composer2.consume(localLayoutDirection1114);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda17, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll17, lazyGridState, orientation18, overscrollEffect17, z3, scrollableDefaults17.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1114, orientation18, z112), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy17, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z112;
                            modifier3 = modifier110;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i217) {
                                    androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect18 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i1111118 = i13 >> 3;
                        int i1111119 = i1111118 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda18 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111119);
                        int i11111110 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState18 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111110 & 112) | i1111119);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller18 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller18);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller18;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope18 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i217 = i13;
                        boolean z113 = z4;
                        androidx.compose.ui.Modifier modifier111 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy18 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda18, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope18, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111110 & 3670016) | (i1111118 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation19 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer18 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda18, lazyLayoutSemanticStateRememberLazyGridSemanticState18, orientation19, z3, z113, composerStartRestartGroup, (i11111110 & 57344) | ((i217 << 3) & 458752)), orientation19);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState18 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111119);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release18 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1115 = composerStartRestartGroup.consume(localLayoutDirection1115);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll18 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer18, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState18, beyondBoundsInfo$foundation_release18, z113, (androidx.compose.ui.unit.LayoutDirection) objConsume1115, orientation19, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111118 & 7168) | (i1111118 & 3670016)), overscrollEffect18);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults18 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1116 = composer2.consume(localLayoutDirection1116);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda18, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll18, lazyGridState, orientation19, overscrollEffect18, z3, scrollableDefaults18.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1116, orientation19, z113), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy18, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z113;
                        modifier3 = modifier111;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect19 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i11111111 = i13 >> 3;
                        int i11111112 = i11111111 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda19 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111112);
                        int i11111113 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState19 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111113 & 112) | i11111112);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller19 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller19);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller19;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope19 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i218 = i13;
                        boolean z114 = z4;
                        androidx.compose.ui.Modifier modifier112 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy19 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda19, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope19, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111113 & 3670016) | (i11111111 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation110 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer19 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier112.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda19, lazyLayoutSemanticStateRememberLazyGridSemanticState19, orientation110, z3, z114, composerStartRestartGroup, (i11111113 & 57344) | ((i218 << 3) & 458752)), orientation110);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState19 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111112);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release19 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1117 = composerStartRestartGroup.consume(localLayoutDirection1117);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll19 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer19, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState19, beyondBoundsInfo$foundation_release19, z114, (androidx.compose.ui.unit.LayoutDirection) objConsume1117, orientation110, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111 & 7168) | (i11111111 & 3670016)), overscrollEffect19);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults19 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1118 = composer2.consume(localLayoutDirection1118);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda19, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll19, lazyGridState, orientation110, overscrollEffect19, z3, scrollableDefaults19.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1118, orientation110, z114), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy19, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z114;
                        modifier3 = modifier112;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i219) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 100663296;
                if ((i3 & 512) != 0) {
                    if ((1879048192 & i) == 0) {
                        if (composerStartRestartGroup.changed(horizontal)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i11111114 = i13 >> 3;
                        int i11111115 = i11111114 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda110 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111115);
                        int i11111116 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState110 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111116 & 112) | i11111115);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller110 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller110);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller110;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope110 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i219 = i13;
                        boolean z115 = z4;
                        androidx.compose.ui.Modifier modifier113 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy110 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda110, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope110, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111116 & 3670016) | (i11111114 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation111 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer110 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier113.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda110, lazyLayoutSemanticStateRememberLazyGridSemanticState110, orientation111, z3, z115, composerStartRestartGroup, (i11111116 & 57344) | ((i219 << 3) & 458752)), orientation111);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState110 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111115);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release110 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1119 = composerStartRestartGroup.consume(localLayoutDirection1119);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll110 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer110, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState110, beyondBoundsInfo$foundation_release110, z115, (androidx.compose.ui.unit.LayoutDirection) objConsume1119, orientation111, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111114 & 7168) | (i11111114 & 3670016)), overscrollEffect110);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11110 = composer2.consume(localLayoutDirection11110);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda110, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll110, lazyGridState, orientation111, overscrollEffect110, z3, scrollableDefaults110.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11110, orientation111, z115), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy110, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z115;
                        modifier3 = modifier113;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i11111117 = i13 >> 3;
                        int i11111118 = i11111117 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111118);
                        int i11111119 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111119 & 112) | i11111118);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller111;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope111 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i2110 = i13;
                        boolean z116 = z4;
                        androidx.compose.ui.Modifier modifier114 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111119 & 3670016) | (i11111117 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation112 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer111 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier114.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111, lazyLayoutSemanticStateRememberLazyGridSemanticState111, orientation112, z3, z116, composerStartRestartGroup, (i11111119 & 57344) | ((i2110 << 3) & 458752)), orientation112);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111118);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11111 = composerStartRestartGroup.consume(localLayoutDirection11111);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll111 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111, beyondBoundsInfo$foundation_release111, z116, (androidx.compose.ui.unit.LayoutDirection) objConsume11111, orientation112, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111117 & 7168) | (i11111117 & 3670016)), overscrollEffect111);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11112 = composer2.consume(localLayoutDirection11112);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111, lazyGridState, orientation112, overscrollEffect111, z3, scrollableDefaults111.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11112, orientation112, z116), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z116;
                        modifier3 = modifier114;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i2111) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111111110 = i13 >> 3;
                    int i111111111 = i111111110 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda112 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111);
                    int i111111112 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState112 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111112 & 112) | i111111111);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller112 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller112);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller112;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope112 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2111 = i13;
                    boolean z117 = z4;
                    androidx.compose.ui.Modifier modifier115 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy112 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda112, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope112, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111112 & 3670016) | (i111111110 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation113 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer112 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier115.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda112, lazyLayoutSemanticStateRememberLazyGridSemanticState112, orientation113, z3, z117, composerStartRestartGroup, (i111111112 & 57344) | ((i2111 << 3) & 458752)), orientation113);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState112 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release112 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11113 = composerStartRestartGroup.consume(localLayoutDirection11113);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll112 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer112, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState112, beyondBoundsInfo$foundation_release112, z117, (androidx.compose.ui.unit.LayoutDirection) objConsume11113, orientation113, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111110 & 7168) | (i111111110 & 3670016)), overscrollEffect112);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11114 = composer2.consume(localLayoutDirection11114);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda112, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll112, lazyGridState, orientation113, overscrollEffect112, z3, scrollableDefaults112.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11114, orientation113, z117), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy112, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z117;
                    modifier3 = modifier115;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111111113 = i13 >> 3;
                    int i111111114 = i111111113 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda113 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111114);
                    int i111111115 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState113 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111115 & 112) | i111111114);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller113 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller113);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller113;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope113 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2112 = i13;
                    boolean z118 = z4;
                    androidx.compose.ui.Modifier modifier116 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy113 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda113, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope113, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111115 & 3670016) | (i111111113 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation114 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer113 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier116.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda113, lazyLayoutSemanticStateRememberLazyGridSemanticState113, orientation114, z3, z118, composerStartRestartGroup, (i111111115 & 57344) | ((i2112 << 3) & 458752)), orientation114);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState113 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111114);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release113 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11115 = composerStartRestartGroup.consume(localLayoutDirection11115);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll113 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer113, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState113, beyondBoundsInfo$foundation_release113, z118, (androidx.compose.ui.unit.LayoutDirection) objConsume11115, orientation114, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111113 & 7168) | (i111111113 & 3670016)), overscrollEffect113);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11116 = composer2.consume(localLayoutDirection11116);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda113, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll113, lazyGridState, orientation114, overscrollEffect113, z3, scrollableDefaults113.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11116, orientation114, z118), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy113, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z118;
                    modifier3 = modifier116;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i2113) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= 12582912;
            if ((i3 & 256) != 0) {
                if ((234881024 & i) == 0) {
                    if (composerStartRestartGroup.changed(vertical)) {
                        i9 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i9 = 33554432;
                    }
                    i4 |= i9;
                }
                if ((i3 & 512) != 0) {
                    if ((1879048192 & i) == 0) {
                        if (composerStartRestartGroup.changed(horizontal)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect114 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i111111116 = i13 >> 3;
                        int i111111117 = i111111116 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda114 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111117);
                        int i111111118 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState114 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111118 & 112) | i111111117);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller114 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller114);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller114;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope114 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i2113 = i13;
                        boolean z119 = z4;
                        androidx.compose.ui.Modifier modifier117 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy114 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda114, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope114, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111118 & 3670016) | (i111111116 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation115 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer114 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier117.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda114, lazyLayoutSemanticStateRememberLazyGridSemanticState114, orientation115, z3, z119, composerStartRestartGroup, (i111111118 & 57344) | ((i2113 << 3) & 458752)), orientation115);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState114 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111117);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release114 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11117 = composerStartRestartGroup.consume(localLayoutDirection11117);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll114 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer114, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState114, beyondBoundsInfo$foundation_release114, z119, (androidx.compose.ui.unit.LayoutDirection) objConsume11117, orientation115, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111116 & 7168) | (i111111116 & 3670016)), overscrollEffect114);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults114 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11118 = composer2.consume(localLayoutDirection11118);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda114, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll114, lazyGridState, orientation115, overscrollEffect114, z3, scrollableDefaults114.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11118, orientation115, z119), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy114, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z119;
                        modifier3 = modifier117;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect115 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i111111119 = i13 >> 3;
                        int i1111111110 = i111111119 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda115 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111110);
                        int i1111111111 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState115 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111 & 112) | i1111111110);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller115 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller115);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller115;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope115 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i2114 = i13;
                        boolean z1110 = z4;
                        androidx.compose.ui.Modifier modifier118 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy115 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda115, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope115, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111 & 3670016) | (i111111119 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation116 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer115 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier118.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda115, lazyLayoutSemanticStateRememberLazyGridSemanticState115, orientation116, z3, z1110, composerStartRestartGroup, (i1111111111 & 57344) | ((i2114 << 3) & 458752)), orientation116);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState115 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111110);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release115 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11119 = composerStartRestartGroup.consume(localLayoutDirection11119);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll115 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer115, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState115, beyondBoundsInfo$foundation_release115, z1110, (androidx.compose.ui.unit.LayoutDirection) objConsume11119, orientation116, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111119 & 7168) | (i111111119 & 3670016)), overscrollEffect115);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults115 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume111110 = composer2.consume(localLayoutDirection111110);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda115, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll115, lazyGridState, orientation116, overscrollEffect115, z3, scrollableDefaults115.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111110, orientation116, z1110), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy115, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z1110;
                        modifier3 = modifier118;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i2115) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect116 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i1111111112 = i13 >> 3;
                    int i1111111113 = i1111111112 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda116 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111113);
                    int i1111111114 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState116 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111114 & 112) | i1111111113);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller116 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller116);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller116;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope116 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2115 = i13;
                    boolean z1111 = z4;
                    androidx.compose.ui.Modifier modifier119 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy116 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda116, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope116, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111114 & 3670016) | (i1111111112 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation117 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer116 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier119.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda116, lazyLayoutSemanticStateRememberLazyGridSemanticState116, orientation117, z3, z1111, composerStartRestartGroup, (i1111111114 & 57344) | ((i2115 << 3) & 458752)), orientation117);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState116 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111113);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release116 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111 = composerStartRestartGroup.consume(localLayoutDirection111111);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll116 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer116, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState116, beyondBoundsInfo$foundation_release116, z1111, (androidx.compose.ui.unit.LayoutDirection) objConsume111111, orientation117, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111112 & 7168) | (i1111111112 & 3670016)), overscrollEffect116);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults116 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111112 = composer2.consume(localLayoutDirection111112);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda116, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll116, lazyGridState, orientation117, overscrollEffect116, z3, scrollableDefaults116.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111112, orientation117, z1111), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy116, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z1111;
                    modifier3 = modifier119;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect117 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i1111111115 = i13 >> 3;
                    int i1111111116 = i1111111115 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda117 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111116);
                    int i1111111117 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState117 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111117 & 112) | i1111111116);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller117 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller117);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller117;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope117 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2116 = i13;
                    boolean z1112 = z4;
                    androidx.compose.ui.Modifier modifier1110 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy117 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda117, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope117, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111117 & 3670016) | (i1111111115 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation118 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer117 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1110.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda117, lazyLayoutSemanticStateRememberLazyGridSemanticState117, orientation118, z3, z1112, composerStartRestartGroup, (i1111111117 & 57344) | ((i2116 << 3) & 458752)), orientation118);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState117 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111116);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release117 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111113 = composerStartRestartGroup.consume(localLayoutDirection111113);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll117 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer117, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState117, beyondBoundsInfo$foundation_release117, z1112, (androidx.compose.ui.unit.LayoutDirection) objConsume111113, orientation118, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111115 & 7168) | (i1111111115 & 3670016)), overscrollEffect117);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults117 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111114 = composer2.consume(localLayoutDirection111114);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda117, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll117, lazyGridState, orientation118, overscrollEffect117, z3, scrollableDefaults117.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111114, orientation118, z1112), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy117, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z1112;
                    modifier3 = modifier1110;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i2117) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= 100663296;
            if ((i3 & 512) != 0) {
                if ((1879048192 & i) == 0) {
                    if (composerStartRestartGroup.changed(horizontal)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect118 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i1111111118 = i13 >> 3;
                    int i1111111119 = i1111111118 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda118 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111119);
                    int i11111111110 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState118 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111110 & 112) | i1111111119);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller118 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller118);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller118;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope118 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2117 = i13;
                    boolean z1113 = z4;
                    androidx.compose.ui.Modifier modifier1111 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy118 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda118, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope118, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111110 & 3670016) | (i1111111118 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation119 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer118 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1111.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda118, lazyLayoutSemanticStateRememberLazyGridSemanticState118, orientation119, z3, z1113, composerStartRestartGroup, (i11111111110 & 57344) | ((i2117 << 3) & 458752)), orientation119);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState118 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111119);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release118 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111115 = composerStartRestartGroup.consume(localLayoutDirection111115);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll118 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer118, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState118, beyondBoundsInfo$foundation_release118, z1113, (androidx.compose.ui.unit.LayoutDirection) objConsume111115, orientation119, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111118 & 7168) | (i1111111118 & 3670016)), overscrollEffect118);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults118 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111116 = composer2.consume(localLayoutDirection111116);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda118, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll118, lazyGridState, orientation119, overscrollEffect118, z3, scrollableDefaults118.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111116, orientation119, z1113), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy118, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z1113;
                    modifier3 = modifier1111;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect119 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i11111111111 = i13 >> 3;
                    int i11111111112 = i11111111111 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda119 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111112);
                    int i11111111113 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState119 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111113 & 112) | i11111111112);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller119 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller119);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller119;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope119 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2118 = i13;
                    boolean z1114 = z4;
                    androidx.compose.ui.Modifier modifier1112 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy119 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda119, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope119, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111113 & 3670016) | (i11111111111 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation1110 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer119 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1112.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda119, lazyLayoutSemanticStateRememberLazyGridSemanticState119, orientation1110, z3, z1114, composerStartRestartGroup, (i11111111113 & 57344) | ((i2118 << 3) & 458752)), orientation1110);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState119 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111112);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release119 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111117 = composerStartRestartGroup.consume(localLayoutDirection111117);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll119 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer119, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState119, beyondBoundsInfo$foundation_release119, z1114, (androidx.compose.ui.unit.LayoutDirection) objConsume111117, orientation1110, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111 & 7168) | (i11111111111 & 3670016)), overscrollEffect119);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults119 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111118 = composer2.consume(localLayoutDirection111118);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda119, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll119, lazyGridState, orientation1110, overscrollEffect119, z3, scrollableDefaults119.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111118, orientation1110, z1114), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy119, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z1114;
                    modifier3 = modifier1112;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i2119) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 1533916891) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect1110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i11111111114 = i13 >> 3;
                int i11111111115 = i11111111114 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1110 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111115);
                int i11111111116 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1110 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111116 & 112) | i11111111115);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1110 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1110);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller1110;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope1110 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i2119 = i13;
                boolean z1115 = z4;
                androidx.compose.ui.Modifier modifier1113 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1110 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1110, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1110, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111116 & 3670016) | (i11111111114 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation1111 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer1110 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1113.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1110, lazyLayoutSemanticStateRememberLazyGridSemanticState1110, orientation1111, z3, z1115, composerStartRestartGroup, (i11111111116 & 57344) | ((i2119 << 3) & 458752)), orientation1111);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1110 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111115);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1110 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111119 = composerStartRestartGroup.consume(localLayoutDirection111119);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll1110 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1110, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1110, beyondBoundsInfo$foundation_release1110, z1115, (androidx.compose.ui.unit.LayoutDirection) objConsume111119, orientation1111, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111114 & 7168) | (i11111111114 & 3670016)), overscrollEffect1110);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111110 = composer2.consume(localLayoutDirection1111110);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1110, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1110, lazyGridState, orientation1111, overscrollEffect1110, z3, scrollableDefaults1110.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111110, orientation1111, z1115), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1110, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z1115;
                modifier3 = modifier1113;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect1111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i11111111117 = i13 >> 3;
                int i11111111118 = i11111111117 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1111 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111118);
                int i11111111119 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1111 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111119 & 112) | i11111111118);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1111);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller1111;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope1111 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i21110 = i13;
                boolean z1116 = z4;
                androidx.compose.ui.Modifier modifier1114 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1111 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1111, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1111, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111119 & 3670016) | (i11111111117 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation1112 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer1111 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1114.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1111, lazyLayoutSemanticStateRememberLazyGridSemanticState1111, orientation1112, z3, z1116, composerStartRestartGroup, (i11111111119 & 57344) | ((i21110 << 3) & 458752)), orientation1112);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111118);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1111 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111 = composerStartRestartGroup.consume(localLayoutDirection1111111);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll1111 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1111, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111, beyondBoundsInfo$foundation_release1111, z1116, (androidx.compose.ui.unit.LayoutDirection) objConsume1111111, orientation1112, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111117 & 7168) | (i11111111117 & 3670016)), overscrollEffect1111);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111112 = composer2.consume(localLayoutDirection1111112);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1111, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1111, lazyGridState, orientation1112, overscrollEffect1111, z3, scrollableDefaults1111.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111112, orientation1112, z1116), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1111, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z1116;
                modifier3 = modifier1114;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i21111) {
                        androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= 3072;
        paddingValues2 = paddingValues;
        i5 = i3 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i & 57344) == 0) {
            if (composerStartRestartGroup.changed(z)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i4 |= i6;
        }
        if ((i3 & 32) != 0) {
            if ((i & 458752) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
            }
            if ((i & 3670016) != 0) {
                if ((i3 & 64) == 0) {
                    i14 = 524288;
                } else {
                    i14 = 524288;
                }
                i4 |= i14;
            }
            if ((i3 & 128) != 0) {
                if ((i & 29360128) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((i3 & 256) != 0) {
                    if ((234881024 & i) == 0) {
                        if (composerStartRestartGroup.changed(vertical)) {
                            i9 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i9 = 33554432;
                        }
                        i4 |= i9;
                    }
                    if ((i3 & 512) != 0) {
                        if ((1879048192 & i) == 0) {
                            if (composerStartRestartGroup.changed(horizontal)) {
                                i10 = 536870912;
                            } else {
                                i10 = 268435456;
                            }
                            i4 |= i10;
                        }
                        if ((i3 & 1024) != 0) {
                            i11 = i2 | 6;
                        } else if ((i2 & 14) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i12 = 4;
                            } else {
                                i12 = 2;
                            }
                            i11 = i2 | i12;
                        } else {
                            i11 = i2;
                        }
                        if ((i4 & 1533916891) == 306783378) {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect1112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i111111111110 = i13 >> 3;
                            int i111111111111 = i111111111110 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1112 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111111);
                            int i111111111112 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1112 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111112 & 112) | i111111111111);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1112 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1112);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller1112;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope1112 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i21111 = i13;
                            boolean z1117 = z4;
                            androidx.compose.ui.Modifier modifier1115 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1112 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1112, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1112, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111112 & 3670016) | (i111111111110 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation1113 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer1112 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1115.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1112, lazyLayoutSemanticStateRememberLazyGridSemanticState1112, orientation1113, z3, z1117, composerStartRestartGroup, (i111111111112 & 57344) | ((i21111 << 3) & 458752)), orientation1113);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1112 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111111);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1112 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume1111113 = composerStartRestartGroup.consume(localLayoutDirection1111113);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll1112 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1112, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1112, beyondBoundsInfo$foundation_release1112, z1117, (androidx.compose.ui.unit.LayoutDirection) objConsume1111113, orientation1113, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111110 & 7168) | (i111111111110 & 3670016)), overscrollEffect1112);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume1111114 = composer2.consume(localLayoutDirection1111114);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1112, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1112, lazyGridState, orientation1113, overscrollEffect1112, z3, scrollableDefaults1112.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111114, orientation1113, z1117), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1112, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z1117;
                            modifier3 = modifier1115;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        } else {
                            composerStartRestartGroup.startDefaults();
                            if ((i & 1) != 0) {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            } else {
                                if (i15 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i16 != 0) {
                                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                                } else {
                                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                                }
                                if (i5 == 0) {
                                }
                                if ((i3 & 64) != 0) {
                                    i4 &= -3670017;
                                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                                } else {
                                    flingBehavior2 = flingBehavior;
                                }
                                i13 = i4;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                            }
                            androidx.compose.foundation.OverscrollEffect overscrollEffect1113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                            int i111111111113 = i13 >> 3;
                            int i111111111114 = i111111111113 & 14;
                            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1113 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111114);
                            int i111111111115 = i13 >> 9;
                            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1113 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111115 & 112) | i111111111114);
                            composerStartRestartGroup.startReplaceableGroup(773894976);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                            composerStartRestartGroup.startReplaceableGroup(-492369756);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1113 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1113);
                                objRememberedValue = compositionScopedCoroutineScopeCanceller1113;
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            kotlinx.coroutines.CoroutineScope coroutineScope1113 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                            composerStartRestartGroup.endReplaceableGroup();
                            int i21112 = i13;
                            boolean z1118 = z4;
                            androidx.compose.ui.Modifier modifier1116 = companion;
                            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1113 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1113, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1113, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111115 & 3670016) | (i111111111113 & 29360128));
                            lazyGridState.setVertical$foundation_release(z2);
                            if (z2) {
                                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                            } else {
                                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                            }
                            androidx.compose.foundation.gestures.Orientation orientation1114 = orientation;
                            androidx.compose.ui.Modifier modifierClipScrollableContainer1113 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1116.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1113, lazyLayoutSemanticStateRememberLazyGridSemanticState1113, orientation1114, z3, z1118, composerStartRestartGroup, (i111111111115 & 57344) | ((i21112 << 3) & 458752)), orientation1114);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1113 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111114);
                            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1113 = lazyGridState.getBeyondBoundsInfo();
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume1111115 = composerStartRestartGroup.consume(localLayoutDirection1111115);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composer2 = composerStartRestartGroup;
                            androidx.compose.ui.Modifier modifierOverscroll1113 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1113, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1113, beyondBoundsInfo$foundation_release1113, z1118, (androidx.compose.ui.unit.LayoutDirection) objConsume1111115, orientation1114, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111113 & 7168) | (i111111111113 & 3670016)), overscrollEffect1113);
                            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                            java.lang.Object objConsume1111116 = composer2.consume(localLayoutDirection1111116);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1113, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1113, lazyGridState, orientation1114, overscrollEffect1113, z3, scrollableDefaults1113.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111116, orientation1114, z1118), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1113, composer2, 0, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            z5 = z1118;
                            modifier3 = modifier1116;
                            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                            flingBehavior3 = flingBehavior2;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                    invoke(composer3, num.intValue());
                                    return kotlin.Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.Composer composer3, int i21113) {
                                    androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect1114 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i111111111116 = i13 >> 3;
                        int i111111111117 = i111111111116 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1114 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111117);
                        int i111111111118 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1114 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111118 & 112) | i111111111117);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1114 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1114);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller1114;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope1114 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i21113 = i13;
                        boolean z1119 = z4;
                        androidx.compose.ui.Modifier modifier1117 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1114 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1114, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1114, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111118 & 3670016) | (i111111111116 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation1115 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer1114 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1117.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1114, lazyLayoutSemanticStateRememberLazyGridSemanticState1114, orientation1115, z3, z1119, composerStartRestartGroup, (i111111111118 & 57344) | ((i21113 << 3) & 458752)), orientation1115);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1114 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111117);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1114 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111117 = composerStartRestartGroup.consume(localLayoutDirection1111117);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll1114 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1114, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1114, beyondBoundsInfo$foundation_release1114, z1119, (androidx.compose.ui.unit.LayoutDirection) objConsume1111117, orientation1115, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111116 & 7168) | (i111111111116 & 3670016)), overscrollEffect1114);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1114 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111118 = composer2.consume(localLayoutDirection1111118);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1114, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1114, lazyGridState, orientation1115, overscrollEffect1114, z3, scrollableDefaults1114.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111118, orientation1115, z1119), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1114, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z1119;
                        modifier3 = modifier1117;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect1115 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i111111111119 = i13 >> 3;
                        int i1111111111110 = i111111111119 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1115 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111110);
                        int i1111111111111 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1115 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111111 & 112) | i1111111111110);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1115 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1115);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller1115;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope1115 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i21114 = i13;
                        boolean z11110 = z4;
                        androidx.compose.ui.Modifier modifier1118 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1115 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1115, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1115, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111111 & 3670016) | (i111111111119 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation1116 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer1115 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1118.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1115, lazyLayoutSemanticStateRememberLazyGridSemanticState1115, orientation1116, z3, z11110, composerStartRestartGroup, (i1111111111111 & 57344) | ((i21114 << 3) & 458752)), orientation1116);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1115 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111110);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1115 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111119 = composerStartRestartGroup.consume(localLayoutDirection1111119);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll1115 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1115, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1115, beyondBoundsInfo$foundation_release1115, z11110, (androidx.compose.ui.unit.LayoutDirection) objConsume1111119, orientation1116, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111119 & 7168) | (i111111111119 & 3670016)), overscrollEffect1115);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1115 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11111110 = composer2.consume(localLayoutDirection11111110);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1115, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1115, lazyGridState, orientation1116, overscrollEffect1115, z3, scrollableDefaults1115.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111110, orientation1116, z11110), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1115, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z11110;
                        modifier3 = modifier1118;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i21115) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 100663296;
                if ((i3 & 512) != 0) {
                    if ((1879048192 & i) == 0) {
                        if (composerStartRestartGroup.changed(horizontal)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect1116 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i1111111111112 = i13 >> 3;
                        int i1111111111113 = i1111111111112 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1116 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111113);
                        int i1111111111114 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1116 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111114 & 112) | i1111111111113);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1116 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1116);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller1116;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope1116 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i21115 = i13;
                        boolean z11111 = z4;
                        androidx.compose.ui.Modifier modifier1119 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1116 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1116, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1116, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111114 & 3670016) | (i1111111111112 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation1117 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer1116 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1119.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1116, lazyLayoutSemanticStateRememberLazyGridSemanticState1116, orientation1117, z3, z11111, composerStartRestartGroup, (i1111111111114 & 57344) | ((i21115 << 3) & 458752)), orientation1117);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1116 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111113);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1116 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11111111 = composerStartRestartGroup.consume(localLayoutDirection11111111);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll1116 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1116, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1116, beyondBoundsInfo$foundation_release1116, z11111, (androidx.compose.ui.unit.LayoutDirection) objConsume11111111, orientation1117, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111111112 & 7168) | (i1111111111112 & 3670016)), overscrollEffect1116);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1116 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11111112 = composer2.consume(localLayoutDirection11111112);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1116, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1116, lazyGridState, orientation1117, overscrollEffect1116, z3, scrollableDefaults1116.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111112, orientation1117, z11111), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1116, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z11111;
                        modifier3 = modifier1119;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect1117 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i1111111111115 = i13 >> 3;
                        int i1111111111116 = i1111111111115 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1117 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111116);
                        int i1111111111117 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1117 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111117 & 112) | i1111111111116);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1117 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1117);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller1117;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope1117 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i21116 = i13;
                        boolean z11112 = z4;
                        androidx.compose.ui.Modifier modifier11110 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1117 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1117, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1117, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111117 & 3670016) | (i1111111111115 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation1118 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer1117 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11110.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1117, lazyLayoutSemanticStateRememberLazyGridSemanticState1117, orientation1118, z3, z11112, composerStartRestartGroup, (i1111111111117 & 57344) | ((i21116 << 3) & 458752)), orientation1118);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1117 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111116);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1117 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11111113 = composerStartRestartGroup.consume(localLayoutDirection11111113);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll1117 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1117, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1117, beyondBoundsInfo$foundation_release1117, z11112, (androidx.compose.ui.unit.LayoutDirection) objConsume11111113, orientation1118, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111111115 & 7168) | (i1111111111115 & 3670016)), overscrollEffect1117);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1117 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11111114 = composer2.consume(localLayoutDirection11111114);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1117, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1117, lazyGridState, orientation1118, overscrollEffect1117, z3, scrollableDefaults1117.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111114, orientation1118, z11112), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1117, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z11112;
                        modifier3 = modifier11110;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i21117) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect1118 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i1111111111118 = i13 >> 3;
                    int i1111111111119 = i1111111111118 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1118 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111119);
                    int i11111111111110 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1118 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111110 & 112) | i1111111111119);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1118 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1118);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller1118;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope1118 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i21117 = i13;
                    boolean z11113 = z4;
                    androidx.compose.ui.Modifier modifier11111 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1118 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1118, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1118, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111110 & 3670016) | (i1111111111118 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation1119 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer1118 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11111.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1118, lazyLayoutSemanticStateRememberLazyGridSemanticState1118, orientation1119, z3, z11113, composerStartRestartGroup, (i11111111111110 & 57344) | ((i21117 << 3) & 458752)), orientation1119);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1118 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111119);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1118 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111115 = composerStartRestartGroup.consume(localLayoutDirection11111115);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll1118 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1118, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1118, beyondBoundsInfo$foundation_release1118, z11113, (androidx.compose.ui.unit.LayoutDirection) objConsume11111115, orientation1119, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111111118 & 7168) | (i1111111111118 & 3670016)), overscrollEffect1118);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1118 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111116 = composer2.consume(localLayoutDirection11111116);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1118, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1118, lazyGridState, orientation1119, overscrollEffect1118, z3, scrollableDefaults1118.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111116, orientation1119, z11113), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1118, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z11113;
                    modifier3 = modifier11111;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect1119 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i11111111111111 = i13 >> 3;
                    int i11111111111112 = i11111111111111 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1119 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111111112);
                    int i11111111111113 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1119 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111113 & 112) | i11111111111112);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1119 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1119);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller1119;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope1119 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i21118 = i13;
                    boolean z11114 = z4;
                    androidx.compose.ui.Modifier modifier11112 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1119 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1119, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1119, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111113 & 3670016) | (i11111111111111 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation11110 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer1119 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11112.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1119, lazyLayoutSemanticStateRememberLazyGridSemanticState1119, orientation11110, z3, z11114, composerStartRestartGroup, (i11111111111113 & 57344) | ((i21118 << 3) & 458752)), orientation11110);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1119 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111111112);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1119 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111117 = composerStartRestartGroup.consume(localLayoutDirection11111117);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll1119 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1119, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1119, beyondBoundsInfo$foundation_release1119, z11114, (androidx.compose.ui.unit.LayoutDirection) objConsume11111117, orientation11110, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111111 & 7168) | (i11111111111111 & 3670016)), overscrollEffect1119);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1119 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111118 = composer2.consume(localLayoutDirection11111118);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1119, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1119, lazyGridState, orientation11110, overscrollEffect1119, z3, scrollableDefaults1119.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111118, orientation11110, z11114), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1119, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z11114;
                    modifier3 = modifier11112;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i21119) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= 12582912;
            if ((i3 & 256) != 0) {
                if ((234881024 & i) == 0) {
                    if (composerStartRestartGroup.changed(vertical)) {
                        i9 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i9 = 33554432;
                    }
                    i4 |= i9;
                }
                if ((i3 & 512) != 0) {
                    if ((1879048192 & i) == 0) {
                        if (composerStartRestartGroup.changed(horizontal)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect11110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i11111111111114 = i13 >> 3;
                        int i11111111111115 = i11111111111114 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11110 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111111115);
                        int i11111111111116 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11110 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111116 & 112) | i11111111111115);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11110 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11110);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller11110;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope11110 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i21119 = i13;
                        boolean z11115 = z4;
                        androidx.compose.ui.Modifier modifier11113 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11110 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11110, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11110, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111116 & 3670016) | (i11111111111114 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation11111 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer11110 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11113.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11110, lazyLayoutSemanticStateRememberLazyGridSemanticState11110, orientation11111, z3, z11115, composerStartRestartGroup, (i11111111111116 & 57344) | ((i21119 << 3) & 458752)), orientation11111);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11110 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111111115);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11110 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume11111119 = composerStartRestartGroup.consume(localLayoutDirection11111119);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll11110 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11110, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11110, beyondBoundsInfo$foundation_release11110, z11115, (androidx.compose.ui.unit.LayoutDirection) objConsume11111119, orientation11111, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111114 & 7168) | (i11111111111114 & 3670016)), overscrollEffect11110);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume111111110 = composer2.consume(localLayoutDirection111111110);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11110, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11110, lazyGridState, orientation11111, overscrollEffect11110, z3, scrollableDefaults11110.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111110, orientation11111, z11115), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11110, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z11115;
                        modifier3 = modifier11113;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect11111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i11111111111117 = i13 >> 3;
                        int i11111111111118 = i11111111111117 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11111 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111111118);
                        int i11111111111119 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11111 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111119 & 112) | i11111111111118);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11111 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11111);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller11111;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope11111 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i211110 = i13;
                        boolean z11116 = z4;
                        androidx.compose.ui.Modifier modifier11114 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11111 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11111, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11111, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111119 & 3670016) | (i11111111111117 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation11112 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer11111 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11114.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11111, lazyLayoutSemanticStateRememberLazyGridSemanticState11111, orientation11112, z3, z11116, composerStartRestartGroup, (i11111111111119 & 57344) | ((i211110 << 3) & 458752)), orientation11112);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11111 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111111118);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11111 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume111111111 = composerStartRestartGroup.consume(localLayoutDirection111111111);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll11111 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11111, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11111, beyondBoundsInfo$foundation_release11111, z11116, (androidx.compose.ui.unit.LayoutDirection) objConsume111111111, orientation11112, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111117 & 7168) | (i11111111111117 & 3670016)), overscrollEffect11111);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume111111112 = composer2.consume(localLayoutDirection111111112);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11111, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11111, lazyGridState, orientation11112, overscrollEffect11111, z3, scrollableDefaults11111.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111112, orientation11112, z11116), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11111, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z11116;
                        modifier3 = modifier11114;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i211111) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect11112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111111111111110 = i13 >> 3;
                    int i111111111111111 = i111111111111110 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11112 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111111111);
                    int i111111111111112 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11112 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111111112 & 112) | i111111111111111);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11112 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11112);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller11112;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope11112 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i211111 = i13;
                    boolean z11117 = z4;
                    androidx.compose.ui.Modifier modifier11115 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11112 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11112, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11112, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111111112 & 3670016) | (i111111111111110 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation11113 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer11112 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11115.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11112, lazyLayoutSemanticStateRememberLazyGridSemanticState11112, orientation11113, z3, z11117, composerStartRestartGroup, (i111111111111112 & 57344) | ((i211111 << 3) & 458752)), orientation11113);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11112 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111111111);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11112 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111113 = composerStartRestartGroup.consume(localLayoutDirection111111113);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll11112 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11112, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11112, beyondBoundsInfo$foundation_release11112, z11117, (androidx.compose.ui.unit.LayoutDirection) objConsume111111113, orientation11113, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111110 & 7168) | (i111111111111110 & 3670016)), overscrollEffect11112);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111114 = composer2.consume(localLayoutDirection111111114);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11112, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11112, lazyGridState, orientation11113, overscrollEffect11112, z3, scrollableDefaults11112.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111114, orientation11113, z11117), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11112, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z11117;
                    modifier3 = modifier11115;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect11113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111111111111113 = i13 >> 3;
                    int i111111111111114 = i111111111111113 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11113 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111111114);
                    int i111111111111115 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11113 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111111115 & 112) | i111111111111114);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11113 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11113);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller11113;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope11113 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i211112 = i13;
                    boolean z11118 = z4;
                    androidx.compose.ui.Modifier modifier11116 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11113 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11113, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11113, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111111115 & 3670016) | (i111111111111113 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation11114 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer11113 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11116.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11113, lazyLayoutSemanticStateRememberLazyGridSemanticState11113, orientation11114, z3, z11118, composerStartRestartGroup, (i111111111111115 & 57344) | ((i211112 << 3) & 458752)), orientation11114);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11113 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111111114);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11113 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111115 = composerStartRestartGroup.consume(localLayoutDirection111111115);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll11113 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11113, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11113, beyondBoundsInfo$foundation_release11113, z11118, (androidx.compose.ui.unit.LayoutDirection) objConsume111111115, orientation11114, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111113 & 7168) | (i111111111111113 & 3670016)), overscrollEffect11113);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111116 = composer2.consume(localLayoutDirection111111116);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11113, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11113, lazyGridState, orientation11114, overscrollEffect11113, z3, scrollableDefaults11113.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111116, orientation11114, z11118), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11113, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z11118;
                    modifier3 = modifier11116;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i211113) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= 100663296;
            if ((i3 & 512) != 0) {
                if ((1879048192 & i) == 0) {
                    if (composerStartRestartGroup.changed(horizontal)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect11114 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111111111111116 = i13 >> 3;
                    int i111111111111117 = i111111111111116 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11114 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111111117);
                    int i111111111111118 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11114 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111111118 & 112) | i111111111111117);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11114 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11114);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller11114;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope11114 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i211113 = i13;
                    boolean z11119 = z4;
                    androidx.compose.ui.Modifier modifier11117 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11114 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11114, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11114, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111111118 & 3670016) | (i111111111111116 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation11115 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer11114 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11117.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11114, lazyLayoutSemanticStateRememberLazyGridSemanticState11114, orientation11115, z3, z11119, composerStartRestartGroup, (i111111111111118 & 57344) | ((i211113 << 3) & 458752)), orientation11115);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11114 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111111117);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11114 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111117 = composerStartRestartGroup.consume(localLayoutDirection111111117);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll11114 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11114, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11114, beyondBoundsInfo$foundation_release11114, z11119, (androidx.compose.ui.unit.LayoutDirection) objConsume111111117, orientation11115, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111116 & 7168) | (i111111111111116 & 3670016)), overscrollEffect11114);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11114 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111118 = composer2.consume(localLayoutDirection111111118);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11114, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11114, lazyGridState, orientation11115, overscrollEffect11114, z3, scrollableDefaults11114.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111118, orientation11115, z11119), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11114, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z11119;
                    modifier3 = modifier11117;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect11115 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111111111111119 = i13 >> 3;
                    int i1111111111111110 = i111111111111119 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11115 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111111110);
                    int i1111111111111111 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11115 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111111111 & 112) | i1111111111111110);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11115 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11115);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller11115;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope11115 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i211114 = i13;
                    boolean z111110 = z4;
                    androidx.compose.ui.Modifier modifier11118 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11115 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11115, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11115, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111111111 & 3670016) | (i111111111111119 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation11116 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer11115 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11118.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11115, lazyLayoutSemanticStateRememberLazyGridSemanticState11115, orientation11116, z3, z111110, composerStartRestartGroup, (i1111111111111111 & 57344) | ((i211114 << 3) & 458752)), orientation11116);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11115 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111111110);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11115 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111119 = composerStartRestartGroup.consume(localLayoutDirection111111119);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll11115 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11115, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11115, beyondBoundsInfo$foundation_release11115, z111110, (androidx.compose.ui.unit.LayoutDirection) objConsume111111119, orientation11116, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111119 & 7168) | (i111111111111119 & 3670016)), overscrollEffect11115);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11115 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111111110 = composer2.consume(localLayoutDirection1111111110);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11115, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11115, lazyGridState, orientation11116, overscrollEffect11115, z3, scrollableDefaults11115.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111111110, orientation11116, z111110), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11115, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z111110;
                    modifier3 = modifier11118;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i211115) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 1533916891) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect11116 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i1111111111111112 = i13 >> 3;
                int i1111111111111113 = i1111111111111112 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11116 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111111113);
                int i1111111111111114 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11116 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111111114 & 112) | i1111111111111113);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11116 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11116);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller11116;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope11116 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i211115 = i13;
                boolean z111111 = z4;
                androidx.compose.ui.Modifier modifier11119 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11116 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11116, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11116, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111111114 & 3670016) | (i1111111111111112 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation11117 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer11116 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier11119.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11116, lazyLayoutSemanticStateRememberLazyGridSemanticState11116, orientation11117, z3, z111111, composerStartRestartGroup, (i1111111111111114 & 57344) | ((i211115 << 3) & 458752)), orientation11117);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11116 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111111113);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11116 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111111 = composerStartRestartGroup.consume(localLayoutDirection1111111111);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll11116 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11116, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11116, beyondBoundsInfo$foundation_release11116, z111111, (androidx.compose.ui.unit.LayoutDirection) objConsume1111111111, orientation11117, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111111111112 & 7168) | (i1111111111111112 & 3670016)), overscrollEffect11116);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11116 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111112 = composer2.consume(localLayoutDirection1111111112);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11116, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11116, lazyGridState, orientation11117, overscrollEffect11116, z3, scrollableDefaults11116.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111111112, orientation11117, z111111), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11116, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z111111;
                modifier3 = modifier11119;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect11117 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i1111111111111115 = i13 >> 3;
                int i1111111111111116 = i1111111111111115 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11117 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111111116);
                int i1111111111111117 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11117 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111111117 & 112) | i1111111111111116);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11117 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11117);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller11117;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope11117 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i211116 = i13;
                boolean z111112 = z4;
                androidx.compose.ui.Modifier modifier111110 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11117 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11117, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11117, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111111117 & 3670016) | (i1111111111111115 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation11118 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer11117 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111110.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11117, lazyLayoutSemanticStateRememberLazyGridSemanticState11117, orientation11118, z3, z111112, composerStartRestartGroup, (i1111111111111117 & 57344) | ((i211116 << 3) & 458752)), orientation11118);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11117 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111111116);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11117 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111113 = composerStartRestartGroup.consume(localLayoutDirection1111111113);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll11117 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11117, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11117, beyondBoundsInfo$foundation_release11117, z111112, (androidx.compose.ui.unit.LayoutDirection) objConsume1111111113, orientation11118, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111111111115 & 7168) | (i1111111111111115 & 3670016)), overscrollEffect11117);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11117 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111114 = composer2.consume(localLayoutDirection1111111114);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11117, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11117, lazyGridState, orientation11118, overscrollEffect11117, z3, scrollableDefaults11117.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111111114, orientation11118, z111112), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11117, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z111112;
                modifier3 = modifier111110;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i211117) {
                        androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i7 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i4 |= i7;
        if ((i & 3670016) != 0) {
            if ((i3 & 64) == 0) {
                i14 = 524288;
            } else {
                i14 = 524288;
            }
            i4 |= i14;
        }
        if ((i3 & 128) != 0) {
            if ((i & 29360128) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            if ((i3 & 256) != 0) {
                if ((234881024 & i) == 0) {
                    if (composerStartRestartGroup.changed(vertical)) {
                        i9 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i9 = 33554432;
                    }
                    i4 |= i9;
                }
                if ((i3 & 512) != 0) {
                    if ((1879048192 & i) == 0) {
                        if (composerStartRestartGroup.changed(horizontal)) {
                            i10 = 536870912;
                        } else {
                            i10 = 268435456;
                        }
                        i4 |= i10;
                    }
                    if ((i3 & 1024) != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 14) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i4 & 1533916891) == 306783378) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect11118 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i1111111111111118 = i13 >> 3;
                        int i1111111111111119 = i1111111111111118 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11118 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111111119);
                        int i11111111111111110 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11118 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111111110 & 112) | i1111111111111119);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11118 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11118);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller11118;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope11118 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i211117 = i13;
                        boolean z111113 = z4;
                        androidx.compose.ui.Modifier modifier111111 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11118 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11118, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11118, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111111110 & 3670016) | (i1111111111111118 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation11119 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer11118 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111111.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11118, lazyLayoutSemanticStateRememberLazyGridSemanticState11118, orientation11119, z3, z111113, composerStartRestartGroup, (i11111111111111110 & 57344) | ((i211117 << 3) & 458752)), orientation11119);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11118 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111111119);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11118 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111111115 = composerStartRestartGroup.consume(localLayoutDirection1111111115);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll11118 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11118, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11118, beyondBoundsInfo$foundation_release11118, z111113, (androidx.compose.ui.unit.LayoutDirection) objConsume1111111115, orientation11119, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111111111118 & 7168) | (i1111111111111118 & 3670016)), overscrollEffect11118);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11118 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111111116 = composer2.consume(localLayoutDirection1111111116);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11118, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11118, lazyGridState, orientation11119, overscrollEffect11118, z3, scrollableDefaults11118.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111111116, orientation11119, z111113), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11118, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z111113;
                        modifier3 = modifier111111;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        } else {
                            if (i15 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i16 != 0) {
                                paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                            } else {
                                paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                            }
                            if (i5 == 0) {
                            }
                            if ((i3 & 64) != 0) {
                                i4 &= -3670017;
                                flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                            } else {
                                flingBehavior2 = flingBehavior;
                            }
                            i13 = i4;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                        }
                        androidx.compose.foundation.OverscrollEffect overscrollEffect11119 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                        int i11111111111111111 = i13 >> 3;
                        int i11111111111111112 = i11111111111111111 & 14;
                        kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda11119 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111111111112);
                        int i11111111111111113 = i13 >> 9;
                        androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState11119 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111111113 & 112) | i11111111111111112);
                        composerStartRestartGroup.startReplaceableGroup(773894976);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                        composerStartRestartGroup.startReplaceableGroup(-492369756);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller11119 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                            composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller11119);
                            objRememberedValue = compositionScopedCoroutineScopeCanceller11119;
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        kotlinx.coroutines.CoroutineScope coroutineScope11119 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                        composerStartRestartGroup.endReplaceableGroup();
                        int i211118 = i13;
                        boolean z111114 = z4;
                        androidx.compose.ui.Modifier modifier111112 = companion;
                        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy11119 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda11119, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope11119, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111111113 & 3670016) | (i11111111111111111 & 29360128));
                        lazyGridState.setVertical$foundation_release(z2);
                        if (z2) {
                            orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                        } else {
                            orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                        }
                        androidx.compose.foundation.gestures.Orientation orientation111110 = orientation;
                        androidx.compose.ui.Modifier modifierClipScrollableContainer11119 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111112.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda11119, lazyLayoutSemanticStateRememberLazyGridSemanticState11119, orientation111110, z3, z111114, composerStartRestartGroup, (i11111111111111113 & 57344) | ((i211118 << 3) & 458752)), orientation111110);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11119 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111111111112);
                        androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release11119 = lazyGridState.getBeyondBoundsInfo();
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111111117 = composerStartRestartGroup.consume(localLayoutDirection1111111117);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composer2 = composerStartRestartGroup;
                        androidx.compose.ui.Modifier modifierOverscroll11119 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer11119, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState11119, beyondBoundsInfo$foundation_release11119, z111114, (androidx.compose.ui.unit.LayoutDirection) objConsume1111111117, orientation111110, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111111111 & 7168) | (i11111111111111111 & 3670016)), overscrollEffect11119);
                        androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults11119 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume1111111118 = composer2.consume(localLayoutDirection1111111118);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda11119, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll11119, lazyGridState, orientation111110, overscrollEffect11119, z3, scrollableDefaults11119.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111111118, orientation111110, z111114), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy11119, composer2, 0, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        z5 = z111114;
                        modifier3 = modifier111112;
                        paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                        flingBehavior3 = flingBehavior2;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                                invoke(composer3, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer3, int i211119) {
                                androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                            }
                        });
                    }
                }
                i4 |= 805306368;
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect111110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i11111111111111114 = i13 >> 3;
                    int i11111111111111115 = i11111111111111114 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111110 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111111111115);
                    int i11111111111111116 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111110 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111111116 & 112) | i11111111111111115);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111110 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111110);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller111110;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope111110 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i211119 = i13;
                    boolean z111115 = z4;
                    androidx.compose.ui.Modifier modifier111113 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111110 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111110, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111110, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111111116 & 3670016) | (i11111111111111114 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation111111 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer111110 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111113.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111110, lazyLayoutSemanticStateRememberLazyGridSemanticState111110, orientation111111, z3, z111115, composerStartRestartGroup, (i11111111111111116 & 57344) | ((i211119 << 3) & 458752)), orientation111111);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111110 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111111111115);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111110 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume1111111119 = composerStartRestartGroup.consume(localLayoutDirection1111111119);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll111110 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111110, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111110, beyondBoundsInfo$foundation_release111110, z111115, (androidx.compose.ui.unit.LayoutDirection) objConsume1111111119, orientation111111, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111111114 & 7168) | (i11111111111111114 & 3670016)), overscrollEffect111110);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111111110 = composer2.consume(localLayoutDirection11111111110);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111110, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111110, lazyGridState, orientation111111, overscrollEffect111110, z3, scrollableDefaults111110.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111111110, orientation111111, z111115), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111110, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z111115;
                    modifier3 = modifier111113;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect111111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i11111111111111117 = i13 >> 3;
                    int i11111111111111118 = i11111111111111117 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111111 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111111111118);
                    int i11111111111111119 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111111 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111111119 & 112) | i11111111111111118);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111111 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111111);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller111111;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope111111 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2111110 = i13;
                    boolean z111116 = z4;
                    androidx.compose.ui.Modifier modifier111114 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111111 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111111, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111111, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111111119 & 3670016) | (i11111111111111117 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation111112 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer111111 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111114.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111111, lazyLayoutSemanticStateRememberLazyGridSemanticState111111, orientation111112, z3, z111116, composerStartRestartGroup, (i11111111111111119 & 57344) | ((i2111110 << 3) & 458752)), orientation111112);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111111 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111111111118);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111111 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111111111 = composerStartRestartGroup.consume(localLayoutDirection11111111111);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll111111 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111111, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111111, beyondBoundsInfo$foundation_release111111, z111116, (androidx.compose.ui.unit.LayoutDirection) objConsume11111111111, orientation111112, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111111117 & 7168) | (i11111111111111117 & 3670016)), overscrollEffect111111);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111111112 = composer2.consume(localLayoutDirection11111111112);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111111, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111111, lazyGridState, orientation111112, overscrollEffect111111, z3, scrollableDefaults111111.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111111112, orientation111112, z111116), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111111, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z111116;
                    modifier3 = modifier111114;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i2111111) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= 100663296;
            if ((i3 & 512) != 0) {
                if ((1879048192 & i) == 0) {
                    if (composerStartRestartGroup.changed(horizontal)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect111112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111111111111111110 = i13 >> 3;
                    int i111111111111111111 = i111111111111111110 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111112 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111111111111);
                    int i111111111111111112 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111112 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111111111112 & 112) | i111111111111111111);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111112 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111112);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller111112;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope111112 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2111111 = i13;
                    boolean z111117 = z4;
                    androidx.compose.ui.Modifier modifier111115 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111112 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111112, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111112, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111111111112 & 3670016) | (i111111111111111110 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation111113 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer111112 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111115.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111112, lazyLayoutSemanticStateRememberLazyGridSemanticState111112, orientation111113, z3, z111117, composerStartRestartGroup, (i111111111111111112 & 57344) | ((i2111111 << 3) & 458752)), orientation111113);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111112 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111111111111);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111112 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111111113 = composerStartRestartGroup.consume(localLayoutDirection11111111113);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll111112 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111112, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111112, beyondBoundsInfo$foundation_release111112, z111117, (androidx.compose.ui.unit.LayoutDirection) objConsume11111111113, orientation111113, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111111110 & 7168) | (i111111111111111110 & 3670016)), overscrollEffect111112);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111111114 = composer2.consume(localLayoutDirection11111111114);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111112, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111112, lazyGridState, orientation111113, overscrollEffect111112, z3, scrollableDefaults111112.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111111114, orientation111113, z111117), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111112, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z111117;
                    modifier3 = modifier111115;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect111113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i111111111111111113 = i13 >> 3;
                    int i111111111111111114 = i111111111111111113 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111113 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111111111114);
                    int i111111111111111115 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111113 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111111111115 & 112) | i111111111111111114);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111113 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111113);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller111113;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope111113 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2111112 = i13;
                    boolean z111118 = z4;
                    androidx.compose.ui.Modifier modifier111116 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111113 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111113, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111113, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111111111115 & 3670016) | (i111111111111111113 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation111114 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer111113 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111116.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111113, lazyLayoutSemanticStateRememberLazyGridSemanticState111113, orientation111114, z3, z111118, composerStartRestartGroup, (i111111111111111115 & 57344) | ((i2111112 << 3) & 458752)), orientation111114);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111113 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111111111114);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111113 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111111115 = composerStartRestartGroup.consume(localLayoutDirection11111111115);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll111113 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111113, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111113, beyondBoundsInfo$foundation_release111113, z111118, (androidx.compose.ui.unit.LayoutDirection) objConsume11111111115, orientation111114, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111111113 & 7168) | (i111111111111111113 & 3670016)), overscrollEffect111113);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume11111111116 = composer2.consume(localLayoutDirection11111111116);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111113, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111113, lazyGridState, orientation111114, overscrollEffect111113, z3, scrollableDefaults111113.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111111116, orientation111114, z111118), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111113, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z111118;
                    modifier3 = modifier111116;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i2111113) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 1533916891) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect111114 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i111111111111111116 = i13 >> 3;
                int i111111111111111117 = i111111111111111116 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111114 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111111111117);
                int i111111111111111118 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111114 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111111111118 & 112) | i111111111111111117);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111114 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111114);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller111114;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope111114 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i2111113 = i13;
                boolean z111119 = z4;
                androidx.compose.ui.Modifier modifier111117 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111114 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111114, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111114, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111111111118 & 3670016) | (i111111111111111116 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation111115 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer111114 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111117.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111114, lazyLayoutSemanticStateRememberLazyGridSemanticState111114, orientation111115, z3, z111119, composerStartRestartGroup, (i111111111111111118 & 57344) | ((i2111113 << 3) & 458752)), orientation111115);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111114 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111111111117);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111114 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111117 = composerStartRestartGroup.consume(localLayoutDirection11111111117);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll111114 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111114, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111114, beyondBoundsInfo$foundation_release111114, z111119, (androidx.compose.ui.unit.LayoutDirection) objConsume11111111117, orientation111115, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111111116 & 7168) | (i111111111111111116 & 3670016)), overscrollEffect111114);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111114 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111118 = composer2.consume(localLayoutDirection11111111118);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111114, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111114, lazyGridState, orientation111115, overscrollEffect111114, z3, scrollableDefaults111114.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume11111111118, orientation111115, z111119), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111114, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z111119;
                modifier3 = modifier111117;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect111115 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i111111111111111119 = i13 >> 3;
                int i1111111111111111110 = i111111111111111119 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111115 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111111111110);
                int i1111111111111111111 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111115 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111111111111 & 112) | i1111111111111111110);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111115 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111115);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller111115;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope111115 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i2111114 = i13;
                boolean z1111110 = z4;
                androidx.compose.ui.Modifier modifier111118 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111115 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111115, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111115, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111111111111 & 3670016) | (i111111111111111119 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation111116 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer111115 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111118.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111115, lazyLayoutSemanticStateRememberLazyGridSemanticState111115, orientation111116, z3, z1111110, composerStartRestartGroup, (i1111111111111111111 & 57344) | ((i2111114 << 3) & 458752)), orientation111116);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111115 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111111111110);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111115 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11111111119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11111111119 = composerStartRestartGroup.consume(localLayoutDirection11111111119);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll111115 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111115, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111115, beyondBoundsInfo$foundation_release111115, z1111110, (androidx.compose.ui.unit.LayoutDirection) objConsume11111111119, orientation111116, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111111119 & 7168) | (i111111111111111119 & 3670016)), overscrollEffect111115);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111115 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111110 = composer2.consume(localLayoutDirection111111111110);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111115, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111115, lazyGridState, orientation111116, overscrollEffect111115, z3, scrollableDefaults111115.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111111110, orientation111116, z1111110), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111115, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z1111110;
                modifier3 = modifier111118;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i2111115) {
                        androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= 12582912;
        if ((i3 & 256) != 0) {
            if ((234881024 & i) == 0) {
                if (composerStartRestartGroup.changed(vertical)) {
                    i9 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i9 = 33554432;
                }
                i4 |= i9;
            }
            if ((i3 & 512) != 0) {
                if ((1879048192 & i) == 0) {
                    if (composerStartRestartGroup.changed(horizontal)) {
                        i10 = 536870912;
                    } else {
                        i10 = 268435456;
                    }
                    i4 |= i10;
                }
                if ((i3 & 1024) != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i4 & 1533916891) == 306783378) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect111116 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i1111111111111111112 = i13 >> 3;
                    int i1111111111111111113 = i1111111111111111112 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111116 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111111111113);
                    int i1111111111111111114 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111116 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111111111114 & 112) | i1111111111111111113);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111116 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111116);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller111116;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope111116 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2111115 = i13;
                    boolean z1111111 = z4;
                    androidx.compose.ui.Modifier modifier111119 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111116 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111116, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111116, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111111111114 & 3670016) | (i1111111111111111112 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation111117 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer111116 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier111119.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111116, lazyLayoutSemanticStateRememberLazyGridSemanticState111116, orientation111117, z3, z1111111, composerStartRestartGroup, (i1111111111111111114 & 57344) | ((i2111115 << 3) & 458752)), orientation111117);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111116 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111111111113);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111116 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111111111 = composerStartRestartGroup.consume(localLayoutDirection111111111111);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll111116 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111116, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111116, beyondBoundsInfo$foundation_release111116, z1111111, (androidx.compose.ui.unit.LayoutDirection) objConsume111111111111, orientation111117, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111111111111112 & 7168) | (i1111111111111111112 & 3670016)), overscrollEffect111116);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111116 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111111112 = composer2.consume(localLayoutDirection111111111112);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111116, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111116, lazyGridState, orientation111117, overscrollEffect111116, z3, scrollableDefaults111116.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111111112, orientation111117, z1111111), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111116, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z1111111;
                    modifier3 = modifier111119;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    } else {
                        if (i15 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i16 != 0) {
                            paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                        } else {
                            paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                        }
                        if (i5 == 0) {
                        }
                        if ((i3 & 64) != 0) {
                            i4 &= -3670017;
                            flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                        } else {
                            flingBehavior2 = flingBehavior;
                        }
                        i13 = i4;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                    }
                    androidx.compose.foundation.OverscrollEffect overscrollEffect111117 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                    int i1111111111111111115 = i13 >> 3;
                    int i1111111111111111116 = i1111111111111111115 & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111117 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111111111116);
                    int i1111111111111111117 = i13 >> 9;
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111117 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i1111111111111111117 & 112) | i1111111111111111116);
                    composerStartRestartGroup.startReplaceableGroup(773894976);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                    composerStartRestartGroup.startReplaceableGroup(-492369756);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111117 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                        composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111117);
                        objRememberedValue = compositionScopedCoroutineScopeCanceller111117;
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    kotlinx.coroutines.CoroutineScope coroutineScope111117 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                    composerStartRestartGroup.endReplaceableGroup();
                    int i2111116 = i13;
                    boolean z1111112 = z4;
                    androidx.compose.ui.Modifier modifier1111110 = companion;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111117 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111117, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111117, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i1111111111111111117 & 3670016) | (i1111111111111111115 & 29360128));
                    lazyGridState.setVertical$foundation_release(z2);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation111118 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer111117 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1111110.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111117, lazyLayoutSemanticStateRememberLazyGridSemanticState111117, orientation111118, z3, z1111112, composerStartRestartGroup, (i1111111111111111117 & 57344) | ((i2111116 << 3) & 458752)), orientation111118);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111117 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111111111116);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111117 = lazyGridState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111111113 = composerStartRestartGroup.consume(localLayoutDirection111111111113);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composer2 = composerStartRestartGroup;
                    androidx.compose.ui.Modifier modifierOverscroll111117 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111117, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111117, beyondBoundsInfo$foundation_release111117, z1111112, (androidx.compose.ui.unit.LayoutDirection) objConsume111111111113, orientation111118, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111111111111115 & 7168) | (i1111111111111111115 & 3670016)), overscrollEffect111117);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111117 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume111111111114 = composer2.consume(localLayoutDirection111111111114);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111117, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111117, lazyGridState, orientation111118, overscrollEffect111117, z3, scrollableDefaults111117.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111111114, orientation111118, z1111112), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111117, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    z5 = z1111112;
                    modifier3 = modifier1111110;
                    paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                    flingBehavior3 = flingBehavior2;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                            invoke(composer3, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i2111117) {
                            androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                        }
                    });
                }
            }
            i4 |= 805306368;
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 1533916891) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect111118 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i1111111111111111118 = i13 >> 3;
                int i1111111111111111119 = i1111111111111111118 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111118 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i1111111111111111119);
                int i11111111111111111110 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111118 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111111111110 & 112) | i1111111111111111119);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111118 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111118);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller111118;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope111118 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i2111117 = i13;
                boolean z1111113 = z4;
                androidx.compose.ui.Modifier modifier1111111 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111118 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111118, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111118, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111111111110 & 3670016) | (i1111111111111111118 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation111119 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer111118 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1111111.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111118, lazyLayoutSemanticStateRememberLazyGridSemanticState111118, orientation111119, z3, z1111113, composerStartRestartGroup, (i11111111111111111110 & 57344) | ((i2111117 << 3) & 458752)), orientation111119);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111118 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i1111111111111111119);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111118 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111115 = composerStartRestartGroup.consume(localLayoutDirection111111111115);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll111118 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111118, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111118, beyondBoundsInfo$foundation_release111118, z1111113, (androidx.compose.ui.unit.LayoutDirection) objConsume111111111115, orientation111119, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i1111111111111111118 & 7168) | (i1111111111111111118 & 3670016)), overscrollEffect111118);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111118 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111116 = composer2.consume(localLayoutDirection111111111116);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111118, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111118, lazyGridState, orientation111119, overscrollEffect111118, z3, scrollableDefaults111118.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111111116, orientation111119, z1111113), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111118, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z1111113;
                modifier3 = modifier1111111;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect111119 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i11111111111111111111 = i13 >> 3;
                int i11111111111111111112 = i11111111111111111111 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda111119 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111111111111112);
                int i11111111111111111113 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState111119 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111111111113 & 112) | i11111111111111111112);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller111119 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller111119);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller111119;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope111119 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i2111118 = i13;
                boolean z1111114 = z4;
                androidx.compose.ui.Modifier modifier1111112 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy111119 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda111119, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope111119, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111111111113 & 3670016) | (i11111111111111111111 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation1111110 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer111119 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1111112.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda111119, lazyLayoutSemanticStateRememberLazyGridSemanticState111119, orientation1111110, z3, z1111114, composerStartRestartGroup, (i11111111111111111113 & 57344) | ((i2111118 << 3) & 458752)), orientation1111110);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111119 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111111111111112);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release111119 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111117 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111117 = composerStartRestartGroup.consume(localLayoutDirection111111111117);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll111119 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer111119, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState111119, beyondBoundsInfo$foundation_release111119, z1111114, (androidx.compose.ui.unit.LayoutDirection) objConsume111111111117, orientation1111110, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111111111111 & 7168) | (i11111111111111111111 & 3670016)), overscrollEffect111119);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults111119 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111118 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111118 = composer2.consume(localLayoutDirection111111111118);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda111119, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll111119, lazyGridState, orientation1111110, overscrollEffect111119, z3, scrollableDefaults111119.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume111111111118, orientation1111110, z1111114), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy111119, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z1111114;
                modifier3 = modifier1111112;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i2111119) {
                        androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= 100663296;
        if ((i3 & 512) != 0) {
            if ((1879048192 & i) == 0) {
                if (composerStartRestartGroup.changed(horizontal)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i4 |= i10;
            }
            if ((i3 & 1024) != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 14) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i4 & 1533916891) == 306783378) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect1111110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i11111111111111111114 = i13 >> 3;
                int i11111111111111111115 = i11111111111111111114 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1111110 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111111111111115);
                int i11111111111111111116 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1111110 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111111111116 & 112) | i11111111111111111115);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111110 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1111110);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller1111110;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope1111110 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i2111119 = i13;
                boolean z1111115 = z4;
                androidx.compose.ui.Modifier modifier1111113 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1111110 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1111110, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1111110, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111111111116 & 3670016) | (i11111111111111111114 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation1111111 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer1111110 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1111113.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1111110, lazyLayoutSemanticStateRememberLazyGridSemanticState1111110, orientation1111111, z3, z1111115, composerStartRestartGroup, (i11111111111111111116 & 57344) | ((i2111119 << 3) & 458752)), orientation1111111);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111110 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111111111111115);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1111110 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection111111111119 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume111111111119 = composerStartRestartGroup.consume(localLayoutDirection111111111119);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll1111110 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1111110, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111110, beyondBoundsInfo$foundation_release1111110, z1111115, (androidx.compose.ui.unit.LayoutDirection) objConsume111111111119, orientation1111111, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111111111114 & 7168) | (i11111111111111111114 & 3670016)), overscrollEffect1111110);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1111110 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111111110 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111111110 = composer2.consume(localLayoutDirection1111111111110);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1111110, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1111110, lazyGridState, orientation1111111, overscrollEffect1111110, z3, scrollableDefaults1111110.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111111111110, orientation1111111, z1111115), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1111110, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z1111115;
                modifier3 = modifier1111113;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                } else {
                    if (i15 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i16 != 0) {
                        paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                    } else {
                        paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                    }
                    if (i5 == 0) {
                    }
                    if ((i3 & 64) != 0) {
                        i4 &= -3670017;
                        flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                    } else {
                        flingBehavior2 = flingBehavior;
                    }
                    i13 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
                }
                androidx.compose.foundation.OverscrollEffect overscrollEffect1111111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
                int i11111111111111111117 = i13 >> 3;
                int i11111111111111111118 = i11111111111111111117 & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1111111 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i11111111111111111118);
                int i11111111111111111119 = i13 >> 9;
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1111111 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i11111111111111111119 & 112) | i11111111111111111118);
                composerStartRestartGroup.startReplaceableGroup(773894976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
                composerStartRestartGroup.startReplaceableGroup(-492369756);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111111 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                    composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1111111);
                    objRememberedValue = compositionScopedCoroutineScopeCanceller1111111;
                }
                composerStartRestartGroup.endReplaceableGroup();
                kotlinx.coroutines.CoroutineScope coroutineScope1111111 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
                composerStartRestartGroup.endReplaceableGroup();
                int i21111110 = i13;
                boolean z1111116 = z4;
                androidx.compose.ui.Modifier modifier1111114 = companion;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1111111 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1111111, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1111111, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i11111111111111111119 & 3670016) | (i11111111111111111117 & 29360128));
                lazyGridState.setVertical$foundation_release(z2);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation1111112 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer1111111 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1111114.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1111111, lazyLayoutSemanticStateRememberLazyGridSemanticState1111111, orientation1111112, z3, z1111116, composerStartRestartGroup, (i11111111111111111119 & 57344) | ((i21111110 << 3) & 458752)), orientation1111112);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111111 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i11111111111111111118);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1111111 = lazyGridState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111111111 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111111111 = composerStartRestartGroup.consume(localLayoutDirection1111111111111);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composer2 = composerStartRestartGroup;
                androidx.compose.ui.Modifier modifierOverscroll1111111 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1111111, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111111, beyondBoundsInfo$foundation_release1111111, z1111116, (androidx.compose.ui.unit.LayoutDirection) objConsume1111111111111, orientation1111112, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i11111111111111111117 & 7168) | (i11111111111111111117 & 3670016)), overscrollEffect1111111);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1111111 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111111112 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume1111111111112 = composer2.consume(localLayoutDirection1111111111112);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1111111, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1111111, lazyGridState, orientation1111112, overscrollEffect1111111, z3, scrollableDefaults1111111.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111111111112, orientation1111112, z1111116), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1111111, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z5 = z1111116;
                modifier3 = modifier1111114;
                paddingValues3 = paddingValuesM619PaddingValues0680j_4;
                flingBehavior3 = flingBehavior2;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                        invoke(composer3, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i21111111) {
                        androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                    }
                });
            }
        }
        i4 |= 805306368;
        if ((i3 & 1024) != 0) {
            i11 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i11 = i2 | i12;
        } else {
            i11 = i2;
        }
        if ((i4 & 1533916891) == 306783378) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i15 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i16 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i13 = i4;
            } else {
                if (i15 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i16 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i13 = i4;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
            }
            androidx.compose.foundation.OverscrollEffect overscrollEffect1111112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
            int i111111111111111111110 = i13 >> 3;
            int i111111111111111111111 = i111111111111111111110 & 14;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1111112 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111111111111111);
            int i111111111111111111112 = i13 >> 9;
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1111112 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111111111111112 & 112) | i111111111111111111111);
            composerStartRestartGroup.startReplaceableGroup(773894976);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111112 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1111112);
                objRememberedValue = compositionScopedCoroutineScopeCanceller1111112;
            }
            composerStartRestartGroup.endReplaceableGroup();
            kotlinx.coroutines.CoroutineScope coroutineScope1111112 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            composerStartRestartGroup.endReplaceableGroup();
            int i21111111 = i13;
            boolean z1111117 = z4;
            androidx.compose.ui.Modifier modifier1111115 = companion;
            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1111112 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1111112, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1111112, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111111111111112 & 3670016) | (i111111111111111111110 & 29360128));
            lazyGridState.setVertical$foundation_release(z2);
            if (z2) {
                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
            } else {
                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
            }
            androidx.compose.foundation.gestures.Orientation orientation1111113 = orientation;
            androidx.compose.ui.Modifier modifierClipScrollableContainer1111112 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1111115.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1111112, lazyLayoutSemanticStateRememberLazyGridSemanticState1111112, orientation1111113, z3, z1111117, composerStartRestartGroup, (i111111111111111111112 & 57344) | ((i21111111 << 3) & 458752)), orientation1111113);
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111112 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111111111111111);
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1111112 = lazyGridState.getBeyondBoundsInfo();
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111111113 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume1111111111113 = composerStartRestartGroup.consume(localLayoutDirection1111111111113);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            androidx.compose.ui.Modifier modifierOverscroll1111112 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1111112, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111112, beyondBoundsInfo$foundation_release1111112, z1111117, (androidx.compose.ui.unit.LayoutDirection) objConsume1111111111113, orientation1111113, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111111111110 & 7168) | (i111111111111111111110 & 3670016)), overscrollEffect1111112);
            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1111112 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111111114 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume1111111111114 = composer2.consume(localLayoutDirection1111111111114);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1111112, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1111112, lazyGridState, orientation1111113, overscrollEffect1111112, z3, scrollableDefaults1111112.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111111111114, orientation1111113, z1111117), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1111112, composer2, 0, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            z5 = z1111117;
            modifier3 = modifier1111115;
            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
            flingBehavior3 = flingBehavior2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i15 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i16 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i13 = i4;
            } else {
                if (i15 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i16 != 0) {
                    paddingValuesM619PaddingValues0680j_4 = androidx.compose.foundation.layout.PaddingKt.m619PaddingValues0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(0));
                } else {
                    paddingValuesM619PaddingValues0680j_4 = paddingValues2;
                }
                if (i5 == 0) {
                }
                if ((i3 & 64) != 0) {
                    i4 &= -3670017;
                    flingBehavior2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.flingBehavior(composerStartRestartGroup, 6);
                } else {
                    flingBehavior2 = flingBehavior;
                }
                i13 = i4;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-649686062, i13, i11, "androidx.compose.foundation.lazy.grid.LazyGrid (LazyGrid.kt:77)");
            }
            androidx.compose.foundation.OverscrollEffect overscrollEffect1111113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composerStartRestartGroup, 6);
            int i111111111111111111113 = i13 >> 3;
            int i111111111111111111114 = i111111111111111111113 & 14;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0RememberLazyGridItemProviderLambda1111113 = androidx.compose.foundation.lazy.grid.LazyGridItemProviderKt.rememberLazyGridItemProviderLambda(lazyGridState, function1, composerStartRestartGroup, ((i11 << 3) & 112) | i111111111111111111114);
            int i111111111111111111115 = i13 >> 9;
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyGridSemanticState1111113 = androidx.compose.foundation.lazy.grid.LazySemanticsKt.rememberLazyGridSemanticState(lazyGridState, z4, composerStartRestartGroup, (i111111111111111111115 & 112) | i111111111111111111114);
            composerStartRestartGroup.startReplaceableGroup(773894976);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
            composerStartRestartGroup.startReplaceableGroup(-492369756);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Composables.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller1111113 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composerStartRestartGroup));
                composerStartRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller1111113);
                objRememberedValue = compositionScopedCoroutineScopeCanceller1111113;
            }
            composerStartRestartGroup.endReplaceableGroup();
            kotlinx.coroutines.CoroutineScope coroutineScope1111113 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
            composerStartRestartGroup.endReplaceableGroup();
            int i21111112 = i13;
            boolean z1111118 = z4;
            androidx.compose.ui.Modifier modifier1111116 = companion;
            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyGridMeasurePolicy1111113 = rememberLazyGridMeasurePolicy(function0RememberLazyGridItemProviderLambda1111113, lazyGridState, lazyGridSlotsProvider, paddingValuesM619PaddingValues0680j_4, z4, z2, horizontal, vertical, coroutineScope1111113, composerStartRestartGroup, (i13 & 112) | 134217728 | (i13 & 896) | (i13 & 7168) | (i13 & 57344) | (i13 & 458752) | (i111111111111111111115 & 3670016) | (i111111111111111111113 & 29360128));
            lazyGridState.setVertical$foundation_release(z2);
            if (z2) {
                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
            } else {
                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
            }
            androidx.compose.foundation.gestures.Orientation orientation1111114 = orientation;
            androidx.compose.ui.Modifier modifierClipScrollableContainer1111113 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier1111116.then(lazyGridState.getRemeasurementModifier()).then(lazyGridState.getAwaitLayoutModifier()), function0RememberLazyGridItemProviderLambda1111113, lazyLayoutSemanticStateRememberLazyGridSemanticState1111113, orientation1111114, z3, z1111118, composerStartRestartGroup, (i111111111111111111115 & 57344) | ((i21111112 << 3) & 458752)), orientation1111114);
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111113 = androidx.compose.foundation.lazy.grid.LazyGridBeyondBoundsModifierKt.rememberLazyGridBeyondBoundsState(lazyGridState, composerStartRestartGroup, i111111111111111111114);
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo$foundation_release1111113 = lazyGridState.getBeyondBoundsInfo();
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111111115 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume1111111111115 = composerStartRestartGroup.consume(localLayoutDirection1111111111115);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            androidx.compose.ui.Modifier modifierOverscroll1111113 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer1111113, lazyLayoutBeyondBoundsStateRememberLazyGridBeyondBoundsState1111113, beyondBoundsInfo$foundation_release1111113, z1111118, (androidx.compose.ui.unit.LayoutDirection) objConsume1111111111115, orientation1111114, z3, composerStartRestartGroup, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | (i111111111111111111113 & 7168) | (i111111111111111111113 & 3670016)), overscrollEffect1111113);
            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults1111113 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection1111111111116 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume1111111111116 = composer2.consume(localLayoutDirection1111111111116);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyGridItemProviderLambda1111113, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll1111113, lazyGridState, orientation1111114, overscrollEffect1111113, z3, scrollableDefaults1111113.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume1111111111116, orientation1111114, z1111118), flingBehavior2, lazyGridState.getInternalInteractionSource(), null, 128, null), lazyGridState.getPrefetchState(), function2RememberLazyGridMeasurePolicy1111113, composer2, 0, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            z5 = z1111118;
            modifier3 = modifier1111116;
            paddingValues3 = paddingValuesM619PaddingValues0680j_4;
            flingBehavior3 = flingBehavior2;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer3, java.lang.Integer num) {
                    invoke(composer3, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer3, int i21111113) {
                    androidx.compose.foundation.lazy.grid.LazyGridKt.LazyGrid(modifier3, lazyGridState, lazyGridSlotsProvider, paddingValues3, z5, z2, flingBehavior3, z3, vertical, horizontal, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                }
            });
        }
    }

    private static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> rememberLazyGridMeasurePolicy(final kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.grid.LazyGridItemProvider> function0, final androidx.compose.foundation.lazy.grid.LazyGridState lazyGridState, final androidx.compose.foundation.lazy.grid.LazyGridSlotsProvider lazyGridSlotsProvider, final androidx.compose.foundation.layout.PaddingValues paddingValues, final boolean z, final boolean z2, final androidx.compose.foundation.layout.Arrangement.Horizontal horizontal, final androidx.compose.foundation.layout.Arrangement.Vertical vertical, final kotlinx.coroutines.CoroutineScope coroutineScope, androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-2068958445);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberLazyGridMeasurePolicy)P(4,7,6!1,5,3,2,8)167@6903L8834:LazyGrid.kt#7791vq");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2068958445, i, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridMeasurePolicy (LazyGrid.kt:167)");
        }
        java.lang.Object[] objArr = {lazyGridState, lazyGridSlotsProvider, paddingValues, java.lang.Boolean.valueOf(z), java.lang.Boolean.valueOf(z2), horizontal, vertical};
        composer.startReplaceableGroup(-568225417);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = false;
        for (int i2 = 0; i2 < 7; i2++) {
            zChanged |= composer.changed(objArr[i2]);
        }
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.grid.LazyGridMeasureResult>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.grid.LazyGridMeasureResult invoke(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints constraints) {
                    return m762invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                }

                /* JADX WARN: Type inference failed for: r18v0, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1] */
                /* JADX WARN: Type inference failed for: r2v13, types: [androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1] */
                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final androidx.compose.foundation.lazy.grid.LazyGridMeasureResult m762invoke0kLqBqw(final androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, final long j) {
                    int i3;
                    int i4;
                    int i5;
                    float spacing;
                    int iM5751getMaxWidthimpl;
                    long jIntOffset;
                    int firstVisibleItemScrollOffset;
                    int lineIndexOfItem;
                    androidx.compose.foundation.CheckScrollableContainerConstraintsKt.m302checkScrollableContainerConstraintsK40F9xA(j, z2 ? androidx.compose.foundation.gestures.Orientation.Vertical : androidx.compose.foundation.gestures.Orientation.Horizontal);
                    if (z2) {
                        i3 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.mo577calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection()));
                    } else {
                        i3 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    }
                    if (z2) {
                        i4 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.mo578calculateRightPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection()));
                    } else {
                        i4 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    }
                    int i6 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.getTop());
                    int i7 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.getBottom());
                    final int i8 = i6 + i7;
                    final int i9 = i3 + i4;
                    boolean z3 = z2;
                    int i10 = z3 ? i8 : i9;
                    if (z3 && !z) {
                        i5 = i6;
                    } else if (z3 && z) {
                        i5 = i7;
                    } else {
                        i5 = (z3 || z) ? i4 : i3;
                    }
                    final int i11 = i10 - i5;
                    long jM5767offsetNN6EwU = androidx.compose.ui.unit.ConstraintsKt.m5767offsetNN6EwU(j, -i9, -i8);
                    final androidx.compose.foundation.lazy.grid.LazyGridItemProvider lazyGridItemProviderInvoke = function0.invoke();
                    final androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider spanLayoutProvider = lazyGridItemProviderInvoke.getSpanLayoutProvider();
                    androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                    final androidx.compose.foundation.lazy.grid.LazyGridSlots lazyGridSlotsMo751invoke0kLqBqw = lazyGridSlotsProvider.mo751invoke0kLqBqw(lazyLayoutMeasureScope2, j);
                    int length = lazyGridSlotsMo751invoke0kLqBqw.getSizes().length;
                    spanLayoutProvider.setSlotsPerLine(length);
                    lazyGridState.setDensity$foundation_release(lazyLayoutMeasureScope2);
                    lazyGridState.setSlotsPerLine$foundation_release(length);
                    if (z2) {
                        androidx.compose.foundation.layout.Arrangement.Vertical vertical2 = vertical;
                        if (vertical2 == null) {
                            throw new java.lang.IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
                        }
                        spacing = vertical2.getSpacing();
                    } else {
                        androidx.compose.foundation.layout.Arrangement.Horizontal horizontal2 = horizontal;
                        if (horizontal2 == null) {
                            throw new java.lang.IllegalArgumentException("null horizontalArrangement when isVertical == false".toString());
                        }
                        spacing = horizontal2.getSpacing();
                    }
                    final int i12 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(spacing);
                    final int itemCount = lazyGridItemProviderInvoke.getItemCount();
                    if (z2) {
                        iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j) - i8;
                    } else {
                        iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j) - i9;
                    }
                    int i13 = iM5751getMaxWidthimpl;
                    if (!z || i13 > 0) {
                        jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(i3, i6);
                    } else {
                        boolean z4 = z2;
                        if (!z4) {
                            i3 += i13;
                        }
                        if (z4) {
                            i6 += i13;
                        }
                        jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(i3, i6);
                    }
                    final long j2 = jIntOffset;
                    final androidx.compose.foundation.lazy.grid.LazyGridState lazyGridState2 = lazyGridState;
                    final boolean z5 = z2;
                    final boolean z6 = z;
                    final int i14 = i5;
                    final ?? r18 = new androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider(lazyGridItemProviderInvoke, lazyLayoutMeasureScope, i12, lazyGridState2, z5, z6, i14, i11, j2) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1
                        final /* synthetic */ int $afterContentPadding;
                        final /* synthetic */ int $beforeContentPadding;
                        final /* synthetic */ boolean $isVertical;
                        final /* synthetic */ boolean $reverseLayout;
                        final /* synthetic */ androidx.compose.foundation.lazy.grid.LazyGridState $state;
                        final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope $this_null;
                        final /* synthetic */ long $visualItemOffset;

                        {
                            this.$this_null = lazyLayoutMeasureScope;
                            this.$state = lazyGridState2;
                            this.$isVertical = z5;
                            this.$reverseLayout = z6;
                            this.$beforeContentPadding = i14;
                            this.$afterContentPadding = i11;
                            this.$visualItemOffset = j2;
                        }

                        @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider
                        public androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem createItem(int index, java.lang.Object key, java.lang.Object contentType, int crossAxisSize, int mainAxisSpacing, java.util.List<? extends androidx.compose.ui.layout.Placeable> placeables) {
                            return new androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem(index, key, this.$isVertical, crossAxisSize, mainAxisSpacing, this.$reverseLayout, this.$this_null.getLayoutDirection(), this.$beforeContentPadding, this.$afterContentPadding, placeables, this.$visualItemOffset, contentType, this.$state.getPlacementAnimator(), null);
                        }
                    };
                    final boolean z7 = z2;
                    final ?? r2 = new androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider(z7, lazyGridSlotsMo751invoke0kLqBqw, itemCount, i12, r18, spanLayoutProvider) { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1
                        final /* synthetic */ boolean $isVertical;
                        final /* synthetic */ androidx.compose.foundation.lazy.grid.LazyGridSlots $resolvedSlots;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(z7, lazyGridSlotsMo751invoke0kLqBqw, itemCount, i12, r18, spanLayoutProvider);
                            this.$isVertical = z7;
                            this.$resolvedSlots = lazyGridSlotsMo751invoke0kLqBqw;
                        }

                        @Override // androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider
                        public androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine createLine(int index, androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem[] items, java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> spans, int mainAxisSpacing) {
                            return new androidx.compose.foundation.lazy.grid.LazyGridMeasuredLine(index, items, this.$resolvedSlots, spans, this.$isVertical, mainAxisSpacing);
                        }
                    };
                    lazyGridState.setPrefetchInfoRetriever$foundation_release(new kotlin.jvm.functions.Function1<java.lang.Integer, java.util.ArrayList<kotlin.Pair<? extends java.lang.Integer, ? extends androidx.compose.ui.unit.Constraints>>>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ java.util.ArrayList<kotlin.Pair<? extends java.lang.Integer, ? extends androidx.compose.ui.unit.Constraints>> invoke(java.lang.Integer num) {
                            return invoke(num.intValue());
                        }

                        public final java.util.ArrayList<kotlin.Pair<java.lang.Integer, androidx.compose.ui.unit.Constraints>> invoke(int i15) {
                            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LineConfiguration lineConfiguration = spanLayoutProvider.getLineConfiguration(i15);
                            int firstItemIndex = lineConfiguration.getFirstItemIndex();
                            java.util.ArrayList<kotlin.Pair<java.lang.Integer, androidx.compose.ui.unit.Constraints>> arrayList = new java.util.ArrayList<>(lineConfiguration.getSpans().size());
                            java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> spans = lineConfiguration.getSpans();
                            androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 = r2;
                            int size = spans.size();
                            int i16 = 0;
                            for (int i17 = 0; i17 < size; i17++) {
                                int iM747getCurrentLineSpanimpl = androidx.compose.foundation.lazy.grid.GridItemSpan.m747getCurrentLineSpanimpl(spans.get(i17).getPackedValue());
                                arrayList.add(kotlin.TuplesKt.to(java.lang.Integer.valueOf(firstItemIndex), androidx.compose.ui.unit.Constraints.m5739boximpl(lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1.m769childConstraintsJhjzzOo$foundation_release(i16, iM747getCurrentLineSpanimpl))));
                                firstItemIndex++;
                                i16 += iM747getCurrentLineSpanimpl;
                            }
                            return arrayList;
                        }
                    });
                    androidx.compose.runtime.snapshots.Snapshot.Companion companion = androidx.compose.runtime.snapshots.Snapshot.INSTANCE;
                    androidx.compose.foundation.lazy.grid.LazyGridState lazyGridState3 = lazyGridState;
                    androidx.compose.runtime.snapshots.Snapshot snapshotCreateNonObservableSnapshot = companion.createNonObservableSnapshot();
                    try {
                        androidx.compose.runtime.snapshots.Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
                        try {
                            int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyGridState3.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyGridItemProviderInvoke, lazyGridState3.getFirstVisibleItemIndex());
                            if (iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release < itemCount || itemCount <= 0) {
                                int lineIndexOfItem2 = spanLayoutProvider.getLineIndexOfItem(iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release);
                                firstVisibleItemScrollOffset = lazyGridState3.getFirstVisibleItemScrollOffset();
                                lineIndexOfItem = lineIndexOfItem2;
                            } else {
                                lineIndexOfItem = spanLayoutProvider.getLineIndexOfItem(itemCount - 1);
                                firstVisibleItemScrollOffset = 0;
                            }
                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                            snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                            snapshotCreateNonObservableSnapshot.dispose();
                            androidx.compose.foundation.lazy.grid.LazyGridMeasureResult lazyGridMeasureResultM764measureLazyGridW2FL7xs = androidx.compose.foundation.lazy.grid.LazyGridMeasureKt.m764measureLazyGridW2FL7xs(itemCount, (androidx.compose.foundation.lazy.grid.LazyGridMeasuredLineProvider) r2, (androidx.compose.foundation.lazy.grid.LazyGridMeasuredItemProvider) r18, i13, i5, i11, i12, lineIndexOfItem, firstVisibleItemScrollOffset, lazyGridState.getScrollToBeConsumed(), jM5767offsetNN6EwU, z2, vertical, horizontal, z, lazyLayoutMeasureScope2, lazyGridState.getPlacementAnimator(), spanLayoutProvider, androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(lazyGridItemProviderInvoke, lazyGridState.getPinnedItems(), lazyGridState.getBeyondBoundsInfo()), coroutineScope, lazyGridState.m771getPlacementScopeInvalidatorzYiylxw$foundation_release(), new kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.Integer, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? extends kotlin.Unit>, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridKt$rememberLazyGridMeasurePolicy$1$1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(java.lang.Integer num, java.lang.Integer num2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? extends kotlin.Unit> function1) {
                                    return invoke(num.intValue(), num2.intValue(), (kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>) function1);
                                }

                                public final androidx.compose.ui.layout.MeasureResult invoke(int i15, int i16, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> function1) {
                                    return lazyLayoutMeasureScope.layout(androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, i15 + i9), androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, i16 + i8), kotlin.collections.MapsKt.emptyMap(), function1);
                                }
                            });
                            androidx.compose.foundation.lazy.grid.LazyGridState.applyMeasureResult$foundation_release$default(lazyGridState, lazyGridMeasureResultM764measureLazyGridW2FL7xs, false, 2, null);
                            return lazyGridMeasureResultM764measureLazyGridW2FL7xs;
                        } catch (java.lang.Throwable th) {
                            snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                            throw th;
                        }
                    } catch (java.lang.Throwable th2) {
                        snapshotCreateNonObservableSnapshot.dispose();
                        throw th2;
                    }
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2 = (kotlin.jvm.functions.Function2) objRememberedValue;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return function2;
    }
}
