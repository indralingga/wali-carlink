package androidx.compose.foundation.lazy;

/* JADX INFO: compiled from: LazyList.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0098\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00010\u0019¢\u0006\u0002\b\u001bH\u0001¢\u0006\u0002\u0010\u001c\u001a\u008a\u0001\u0010\u001d\u001a\u0019\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001e¢\u0006\u0002\b\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0002\u0010%¨\u0006&"}, d2 = {"LazyList", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "isVertical", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "userScrollEnabled", "beyondBoundsItemCount", "", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;ZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "rememberLazyListMeasurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZILandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/runtime/Composer;II)Lkotlin/jvm/functions/Function2;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyListKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0131  */
    /* JADX WARN: Code duplicated, block: B:102:0x0137  */
    /* JADX WARN: Code duplicated, block: B:103:0x013a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0142  */
    /* JADX WARN: Code duplicated, block: B:108:0x0147  */
    /* JADX WARN: Code duplicated, block: B:110:0x014d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0153  */
    /* JADX WARN: Code duplicated, block: B:113:0x0156  */
    /* JADX WARN: Code duplicated, block: B:115:0x015b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0161  */
    /* JADX WARN: Code duplicated, block: B:119:0x0164  */
    /* JADX WARN: Code duplicated, block: B:121:0x016a  */
    /* JADX WARN: Code duplicated, block: B:123:0x0170  */
    /* JADX WARN: Code duplicated, block: B:124:0x0173  */
    /* JADX WARN: Code duplicated, block: B:128:0x017d  */
    /* JADX WARN: Code duplicated, block: B:129:0x0180  */
    /* JADX WARN: Code duplicated, block: B:131:0x0184  */
    /* JADX WARN: Code duplicated, block: B:134:0x018b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0198  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:149:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:150:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:153:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:155:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:162:0x01df  */
    /* JADX WARN: Code duplicated, block: B:165:0x0221  */
    /* JADX WARN: Code duplicated, block: B:168:0x0291  */
    /* JADX WARN: Code duplicated, block: B:169:0x0294  */
    /* JADX WARN: Code duplicated, block: B:172:0x0350  */
    /* JADX WARN: Code duplicated, block: B:176:0x0361  */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:87:0x0104  */
    /* JADX WARN: Code duplicated, block: B:88:0x010b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0111  */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:93:0x011a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0122  */
    /* JADX WARN: Code duplicated, block: B:98:0x0129  */
    public static final void LazyList(final androidx.compose.ui.Modifier modifier, final androidx.compose.foundation.lazy.LazyListState lazyListState, final androidx.compose.foundation.layout.PaddingValues paddingValues, final boolean z, final boolean z2, final androidx.compose.foundation.gestures.FlingBehavior flingBehavior, final boolean z3, int i, androidx.compose.ui.Alignment.Horizontal horizontal, androidx.compose.foundation.layout.Arrangement.Vertical vertical, androidx.compose.ui.Alignment.Vertical vertical2, androidx.compose.foundation.layout.Arrangement.Horizontal horizontal2, final kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.LazyListScope, kotlin.Unit> function1, androidx.compose.runtime.Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        androidx.compose.ui.Alignment.Horizontal horizontal3;
        androidx.compose.foundation.layout.Arrangement.Vertical vertical3;
        androidx.compose.ui.Alignment.Vertical vertical4;
        androidx.compose.foundation.layout.Arrangement.Horizontal horizontal4;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.Composer composer2;
        androidx.compose.foundation.gestures.Orientation orientation;
        final androidx.compose.ui.Alignment.Horizontal horizontal5;
        final androidx.compose.foundation.layout.Arrangement.Vertical vertical5;
        final int i23;
        final androidx.compose.ui.Alignment.Vertical vertical6;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(620764179);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(LazyList)P(7,9,2,8,6,3,10!1,4,12,11,5)80@3813L50,82@3889L48,83@3954L24,86@4037L292,99@4377L18,105@4632L277,114@5029L153,120@5345L7,113@4973L481,128@5678L7,101@4487L1676:LazyList.kt#428nma");
        if ((i4 & 1) != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i2 & 112) == 0) {
            i5 |= composerStartRestartGroup.changed(lazyListState) ? 32 : 16;
        }
        if ((i4 & 4) == 0) {
            if ((i2 & 896) == 0) {
                i5 |= composerStartRestartGroup.changed(paddingValues) ? 256 : 128;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i2 & 7168) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i2 & 57344) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i5 |= i7;
            }
            if ((i4 & 32) != 0) {
                if ((i2 & 458752) == 0) {
                    if (composerStartRestartGroup.changed(flingBehavior)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
                }
                if ((i4 & 64) != 0) {
                    i5 |= 1572864;
                } else if ((i2 & 3670016) == 0) {
                    if (composerStartRestartGroup.changed(z3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 128;
                if (i10 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 29360128) == 0) {
                    if (composerStartRestartGroup.changed(i)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 234881024) == 0) {
                    if (composerStartRestartGroup.changed(horizontal)) {
                        i13 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                i14 = i4 & 512;
                if (i14 != 0) {
                    i5 |= 805306368;
                } else if ((i2 & 1879048192) == 0) {
                    if (composerStartRestartGroup.changed(vertical)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i5 |= i15;
                }
                i16 = i4 & 1024;
                if (i16 != 0) {
                    i17 = i3 | 6;
                } else if ((i3 & 14) == 0) {
                    if (composerStartRestartGroup.changed(vertical2)) {
                        i18 = 4;
                    } else {
                        i18 = 2;
                    }
                    i17 = i3 | i18;
                } else {
                    i17 = i3;
                }
                i19 = i4 & 2048;
                if (i19 != 0) {
                    i17 |= 48;
                } else if ((i3 & 112) == 0) {
                    if (composerStartRestartGroup.changed(horizontal2)) {
                        i20 = 32;
                    } else {
                        i20 = 16;
                    }
                    i17 |= i20;
                }
                i21 = i17;
                if ((i4 & 4096) != 0) {
                    i21 |= 384;
                } else if ((i3 & 896) == 0) {
                    i21 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
                }
                if ((1533916891 & i5) == 306783378 || (i21 & 731) != 146 || !composerStartRestartGroup.getSkipping()) {
                    if (i10 != 0) {
                        i22 = 0;
                    } else {
                        i22 = i;
                    }
                    if (i12 != 0) {
                        horizontal3 = null;
                    } else {
                        horizontal3 = horizontal;
                    }
                    if (i14 != 0) {
                        vertical3 = null;
                    } else {
                        vertical3 = vertical;
                    }
                    if (i16 != 0) {
                        vertical4 = null;
                    } else {
                        vertical4 = vertical2;
                    }
                    if (i19 != 0) {
                        horizontal4 = null;
                    } else {
                        horizontal4 = horizontal2;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:79)");
                    }
                    int i24 = (i5 >> 3) & 14;
                    kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.LazyListItemProvider> function0RememberLazyListItemProviderLambda = androidx.compose.foundation.lazy.LazyListItemProviderKt.rememberLazyListItemProviderLambda(lazyListState, function1, composerStartRestartGroup, i24 | ((i21 >> 3) & 112));
                    androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyListSemanticState = androidx.compose.foundation.lazy.LazyListSemanticsKt.rememberLazyListSemanticState(lazyListState, z2, composerStartRestartGroup, i24 | ((i5 >> 9) & 112));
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
                    lazyListState.setCoroutineScope$foundation_release(coroutineScope);
                    int i25 = i5 & 7168;
                    int i26 = i5 >> 6;
                    int i27 = i21 << 21;
                    int i28 = i5;
                    int i29 = i22;
                    composer2 = composerStartRestartGroup;
                    kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyListMeasurePolicy = rememberLazyListMeasurePolicy(function0RememberLazyListItemProviderLambda, lazyListState, paddingValues, z, z2, i22, horizontal3, vertical4, horizontal4, vertical3, composer2, (i5 & 112) | (i5 & 896) | i25 | (i5 & 57344) | (i26 & 458752) | (i26 & 3670016) | (i27 & 29360128) | (i27 & 234881024) | (1879048192 & i5), 0);
                    androidx.compose.foundation.OverscrollEffect overscrollEffect = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composer2, 6);
                    if (z2) {
                        orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                    } else {
                        orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                    }
                    androidx.compose.foundation.gestures.Orientation orientation2 = orientation;
                    androidx.compose.ui.Modifier modifierClipScrollableContainer = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0RememberLazyListItemProviderLambda, lazyLayoutSemanticStateRememberLazyListSemanticState, orientation2, z3, z, composer2, (i26 & 57344) | ((i28 << 6) & 458752)), orientation2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState = androidx.compose.foundation.lazy.LazyListBeyondBoundsModifierKt.rememberLazyListBeyondBoundsState(lazyListState, i29, composer2, i24 | ((i28 >> 18) & 112));
                    androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo = lazyListState.getBeyondBoundsInfo();
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume = composer2.consume(localLayoutDirection);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.ui.Modifier modifierOverscroll = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer, lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState, beyondBoundsInfo, z, (androidx.compose.ui.unit.LayoutDirection) objConsume, orientation2, z3, composer2, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | i25 | (i28 & 3670016)), overscrollEffect);
                    androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume2 = composer2.consume(localLayoutDirection2);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyListItemProviderLambda, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll, lazyListState, orientation2, overscrollEffect, z3, scrollableDefaults.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume2, orientation2, z), flingBehavior, lazyListState.getInternalInteractionSource(), null, 128, null), lazyListState.getPrefetchState(), function2RememberLazyListMeasurePolicy, composer2, 0, 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    horizontal5 = horizontal3;
                    vertical5 = vertical3;
                    i23 = i29;
                    vertical6 = vertical4;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    i23 = i;
                    vertical5 = vertical;
                    vertical6 = vertical2;
                    horizontal4 = horizontal2;
                    composer2 = composerStartRestartGroup;
                    horizontal5 = horizontal;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.foundation.layout.Arrangement.Horizontal horizontal6 = horizontal4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt.LazyList.1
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

                        public final void invoke(androidx.compose.runtime.Composer composer3, int i30) {
                            androidx.compose.foundation.lazy.LazyListKt.LazyList(modifier, lazyListState, paddingValues, z, z2, flingBehavior, z3, i23, horizontal5, vertical5, vertical6, horizontal6, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                        }
                    });
                }
            }
            i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i2 & 3670016) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 29360128) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 234881024) == 0) {
                if (composerStartRestartGroup.changed(horizontal)) {
                    i13 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            i14 = i4 & 512;
            if (i14 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 1879048192) == 0) {
                if (composerStartRestartGroup.changed(vertical)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i5 |= i15;
            }
            i16 = i4 & 1024;
            if (i16 != 0) {
                i17 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changed(vertical2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i3 | i18;
            } else {
                i17 = i3;
            }
            i19 = i4 & 2048;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i3 & 112) == 0) {
                if (composerStartRestartGroup.changed(horizontal2)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            if ((i4 & 4096) != 0) {
                i21 |= 384;
            } else if ((i3 & 896) == 0) {
                i21 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            if ((1533916891 & i5) == 306783378) {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i14 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i16 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i19 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:79)");
                }
                int i210 = (i5 >> 3) & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.LazyListItemProvider> function0RememberLazyListItemProviderLambda2 = androidx.compose.foundation.lazy.LazyListItemProviderKt.rememberLazyListItemProviderLambda(lazyListState, function1, composerStartRestartGroup, i210 | ((i21 >> 3) & 112));
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyListSemanticState2 = androidx.compose.foundation.lazy.LazyListSemanticsKt.rememberLazyListSemanticState(lazyListState, z2, composerStartRestartGroup, i210 | ((i5 >> 9) & 112));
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
                lazyListState.setCoroutineScope$foundation_release(coroutineScope2);
                int i211 = i5 & 7168;
                int i212 = i5 >> 6;
                int i213 = i21 << 21;
                int i214 = i5;
                int i215 = i22;
                composer2 = composerStartRestartGroup;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyListMeasurePolicy2 = rememberLazyListMeasurePolicy(function0RememberLazyListItemProviderLambda2, lazyListState, paddingValues, z, z2, i22, horizontal3, vertical4, horizontal4, vertical3, composer2, (i5 & 112) | (i5 & 896) | i211 | (i5 & 57344) | (i212 & 458752) | (i212 & 3670016) | (i213 & 29360128) | (i213 & 234881024) | (1879048192 & i5), 0);
                androidx.compose.foundation.OverscrollEffect overscrollEffect2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composer2, 6);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation3 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer2 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0RememberLazyListItemProviderLambda2, lazyLayoutSemanticStateRememberLazyListSemanticState2, orientation3, z3, z, composer2, (i212 & 57344) | ((i214 << 6) & 458752)), orientation3);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState2 = androidx.compose.foundation.lazy.LazyListBeyondBoundsModifierKt.rememberLazyListBeyondBoundsState(lazyListState, i215, composer2, i210 | ((i214 >> 18) & 112));
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo2 = lazyListState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume3 = composer2.consume(localLayoutDirection3);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.ui.Modifier modifierOverscroll2 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer2, lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState2, beyondBoundsInfo2, z, (androidx.compose.ui.unit.LayoutDirection) objConsume3, orientation3, z3, composer2, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | i211 | (i214 & 3670016)), overscrollEffect2);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults2 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume4 = composer2.consume(localLayoutDirection4);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyListItemProviderLambda2, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll2, lazyListState, orientation3, overscrollEffect2, z3, scrollableDefaults2.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume4, orientation3, z), flingBehavior, lazyListState.getInternalInteractionSource(), null, 128, null), lazyListState.getPrefetchState(), function2RememberLazyListMeasurePolicy2, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                i23 = i215;
                vertical6 = vertical4;
            } else {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i14 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i16 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i19 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:79)");
                }
                int i216 = (i5 >> 3) & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.LazyListItemProvider> function0RememberLazyListItemProviderLambda3 = androidx.compose.foundation.lazy.LazyListItemProviderKt.rememberLazyListItemProviderLambda(lazyListState, function1, composerStartRestartGroup, i216 | ((i21 >> 3) & 112));
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyListSemanticState3 = androidx.compose.foundation.lazy.LazyListSemanticsKt.rememberLazyListSemanticState(lazyListState, z2, composerStartRestartGroup, i216 | ((i5 >> 9) & 112));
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
                lazyListState.setCoroutineScope$foundation_release(coroutineScope3);
                int i217 = i5 & 7168;
                int i218 = i5 >> 6;
                int i219 = i21 << 21;
                int i2110 = i5;
                int i2111 = i22;
                composer2 = composerStartRestartGroup;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyListMeasurePolicy3 = rememberLazyListMeasurePolicy(function0RememberLazyListItemProviderLambda3, lazyListState, paddingValues, z, z2, i22, horizontal3, vertical4, horizontal4, vertical3, composer2, (i5 & 112) | (i5 & 896) | i217 | (i5 & 57344) | (i218 & 458752) | (i218 & 3670016) | (i219 & 29360128) | (i219 & 234881024) | (1879048192 & i5), 0);
                androidx.compose.foundation.OverscrollEffect overscrollEffect3 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composer2, 6);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation4 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer3 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0RememberLazyListItemProviderLambda3, lazyLayoutSemanticStateRememberLazyListSemanticState3, orientation4, z3, z, composer2, (i218 & 57344) | ((i2110 << 6) & 458752)), orientation4);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState3 = androidx.compose.foundation.lazy.LazyListBeyondBoundsModifierKt.rememberLazyListBeyondBoundsState(lazyListState, i2111, composer2, i216 | ((i2110 >> 18) & 112));
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo3 = lazyListState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume5 = composer2.consume(localLayoutDirection5);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.ui.Modifier modifierOverscroll3 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer3, lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState3, beyondBoundsInfo3, z, (androidx.compose.ui.unit.LayoutDirection) objConsume5, orientation4, z3, composer2, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | i217 | (i2110 & 3670016)), overscrollEffect3);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults3 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume6 = composer2.consume(localLayoutDirection6);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyListItemProviderLambda3, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll3, lazyListState, orientation4, overscrollEffect3, z3, scrollableDefaults3.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume6, orientation4, z), flingBehavior, lazyListState.getInternalInteractionSource(), null, 128, null), lazyListState.getPrefetchState(), function2RememberLazyListMeasurePolicy3, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                i23 = i2111;
                vertical6 = vertical4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.foundation.layout.Arrangement.Horizontal horizontal7 = horizontal4;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt.LazyList.1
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i30) {
                        androidx.compose.foundation.lazy.LazyListKt.LazyList(modifier, lazyListState, paddingValues, z, z2, flingBehavior, z3, i23, horizontal5, vertical5, vertical6, horizontal7, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= 384;
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i2 & 7168) == 0) {
            if (composerStartRestartGroup.changed(z)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i2 & 57344) == 0) {
            if (composerStartRestartGroup.changed(z2)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i5 |= i7;
        }
        if ((i4 & 32) != 0) {
            if ((i2 & 458752) == 0) {
                if (composerStartRestartGroup.changed(flingBehavior)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            if ((i4 & 64) != 0) {
                i5 |= 1572864;
            } else if ((i2 & 3670016) == 0) {
                if (composerStartRestartGroup.changed(z3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            i10 = i4 & 128;
            if (i10 != 0) {
                i5 |= 12582912;
            } else if ((i2 & 29360128) == 0) {
                if (composerStartRestartGroup.changed(i)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                i5 |= 100663296;
            } else if ((i2 & 234881024) == 0) {
                if (composerStartRestartGroup.changed(horizontal)) {
                    i13 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            i14 = i4 & 512;
            if (i14 != 0) {
                i5 |= 805306368;
            } else if ((i2 & 1879048192) == 0) {
                if (composerStartRestartGroup.changed(vertical)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i5 |= i15;
            }
            i16 = i4 & 1024;
            if (i16 != 0) {
                i17 = i3 | 6;
            } else if ((i3 & 14) == 0) {
                if (composerStartRestartGroup.changed(vertical2)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i3 | i18;
            } else {
                i17 = i3;
            }
            i19 = i4 & 2048;
            if (i19 != 0) {
                i17 |= 48;
            } else if ((i3 & 112) == 0) {
                if (composerStartRestartGroup.changed(horizontal2)) {
                    i20 = 32;
                } else {
                    i20 = 16;
                }
                i17 |= i20;
            }
            i21 = i17;
            if ((i4 & 4096) != 0) {
                i21 |= 384;
            } else if ((i3 & 896) == 0) {
                i21 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            if ((1533916891 & i5) == 306783378) {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i14 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i16 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i19 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:79)");
                }
                int i2112 = (i5 >> 3) & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.LazyListItemProvider> function0RememberLazyListItemProviderLambda4 = androidx.compose.foundation.lazy.LazyListItemProviderKt.rememberLazyListItemProviderLambda(lazyListState, function1, composerStartRestartGroup, i2112 | ((i21 >> 3) & 112));
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyListSemanticState4 = androidx.compose.foundation.lazy.LazyListSemanticsKt.rememberLazyListSemanticState(lazyListState, z2, composerStartRestartGroup, i2112 | ((i5 >> 9) & 112));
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
                lazyListState.setCoroutineScope$foundation_release(coroutineScope4);
                int i2113 = i5 & 7168;
                int i2114 = i5 >> 6;
                int i2115 = i21 << 21;
                int i2116 = i5;
                int i2117 = i22;
                composer2 = composerStartRestartGroup;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyListMeasurePolicy4 = rememberLazyListMeasurePolicy(function0RememberLazyListItemProviderLambda4, lazyListState, paddingValues, z, z2, i22, horizontal3, vertical4, horizontal4, vertical3, composer2, (i5 & 112) | (i5 & 896) | i2113 | (i5 & 57344) | (i2114 & 458752) | (i2114 & 3670016) | (i2115 & 29360128) | (i2115 & 234881024) | (1879048192 & i5), 0);
                androidx.compose.foundation.OverscrollEffect overscrollEffect4 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composer2, 6);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation5 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer4 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0RememberLazyListItemProviderLambda4, lazyLayoutSemanticStateRememberLazyListSemanticState4, orientation5, z3, z, composer2, (i2114 & 57344) | ((i2116 << 6) & 458752)), orientation5);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState4 = androidx.compose.foundation.lazy.LazyListBeyondBoundsModifierKt.rememberLazyListBeyondBoundsState(lazyListState, i2117, composer2, i2112 | ((i2116 >> 18) & 112));
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo4 = lazyListState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume7 = composer2.consume(localLayoutDirection7);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.ui.Modifier modifierOverscroll4 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer4, lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState4, beyondBoundsInfo4, z, (androidx.compose.ui.unit.LayoutDirection) objConsume7, orientation5, z3, composer2, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | i2113 | (i2116 & 3670016)), overscrollEffect4);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults4 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume8 = composer2.consume(localLayoutDirection8);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyListItemProviderLambda4, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll4, lazyListState, orientation5, overscrollEffect4, z3, scrollableDefaults4.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume8, orientation5, z), flingBehavior, lazyListState.getInternalInteractionSource(), null, 128, null), lazyListState.getPrefetchState(), function2RememberLazyListMeasurePolicy4, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                i23 = i2117;
                vertical6 = vertical4;
            } else {
                if (i10 != 0) {
                    i22 = 0;
                } else {
                    i22 = i;
                }
                if (i12 != 0) {
                    horizontal3 = null;
                } else {
                    horizontal3 = horizontal;
                }
                if (i14 != 0) {
                    vertical3 = null;
                } else {
                    vertical3 = vertical;
                }
                if (i16 != 0) {
                    vertical4 = null;
                } else {
                    vertical4 = vertical2;
                }
                if (i19 != 0) {
                    horizontal4 = null;
                } else {
                    horizontal4 = horizontal2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:79)");
                }
                int i2118 = (i5 >> 3) & 14;
                kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.LazyListItemProvider> function0RememberLazyListItemProviderLambda5 = androidx.compose.foundation.lazy.LazyListItemProviderKt.rememberLazyListItemProviderLambda(lazyListState, function1, composerStartRestartGroup, i2118 | ((i21 >> 3) & 112));
                androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyListSemanticState5 = androidx.compose.foundation.lazy.LazyListSemanticsKt.rememberLazyListSemanticState(lazyListState, z2, composerStartRestartGroup, i2118 | ((i5 >> 9) & 112));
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
                lazyListState.setCoroutineScope$foundation_release(coroutineScope5);
                int i2119 = i5 & 7168;
                int i21110 = i5 >> 6;
                int i21111 = i21 << 21;
                int i21112 = i5;
                int i21113 = i22;
                composer2 = composerStartRestartGroup;
                kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyListMeasurePolicy5 = rememberLazyListMeasurePolicy(function0RememberLazyListItemProviderLambda5, lazyListState, paddingValues, z, z2, i22, horizontal3, vertical4, horizontal4, vertical3, composer2, (i5 & 112) | (i5 & 896) | i2119 | (i5 & 57344) | (i21110 & 458752) | (i21110 & 3670016) | (i21111 & 29360128) | (i21111 & 234881024) | (1879048192 & i5), 0);
                androidx.compose.foundation.OverscrollEffect overscrollEffect5 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composer2, 6);
                if (z2) {
                    orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
                } else {
                    orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
                }
                androidx.compose.foundation.gestures.Orientation orientation6 = orientation;
                androidx.compose.ui.Modifier modifierClipScrollableContainer5 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0RememberLazyListItemProviderLambda5, lazyLayoutSemanticStateRememberLazyListSemanticState5, orientation6, z3, z, composer2, (i21110 & 57344) | ((i21112 << 6) & 458752)), orientation6);
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState5 = androidx.compose.foundation.lazy.LazyListBeyondBoundsModifierKt.rememberLazyListBeyondBoundsState(lazyListState, i21113, composer2, i2118 | ((i21112 >> 18) & 112));
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo5 = lazyListState.getBeyondBoundsInfo();
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume9 = composer2.consume(localLayoutDirection9);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.ui.Modifier modifierOverscroll5 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer5, lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState5, beyondBoundsInfo5, z, (androidx.compose.ui.unit.LayoutDirection) objConsume9, orientation6, z3, composer2, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | i2119 | (i21112 & 3670016)), overscrollEffect5);
                androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults5 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection10 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume10 = composer2.consume(localLayoutDirection10);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyListItemProviderLambda5, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll5, lazyListState, orientation6, overscrollEffect5, z3, scrollableDefaults5.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume10, orientation6, z), flingBehavior, lazyListState.getInternalInteractionSource(), null, 128, null), lazyListState.getPrefetchState(), function2RememberLazyListMeasurePolicy5, composer2, 0, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                horizontal5 = horizontal3;
                vertical5 = vertical3;
                i23 = i21113;
                vertical6 = vertical4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.foundation.layout.Arrangement.Horizontal horizontal8 = horizontal4;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt.LazyList.1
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

                    public final void invoke(androidx.compose.runtime.Composer composer3, int i30) {
                        androidx.compose.foundation.lazy.LazyListKt.LazyList(modifier, lazyListState, paddingValues, z, z2, flingBehavior, z3, i23, horizontal5, vertical5, vertical6, horizontal8, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                    }
                });
            }
        }
        i5 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        if ((i4 & 64) != 0) {
            i5 |= 1572864;
        } else if ((i2 & 3670016) == 0) {
            if (composerStartRestartGroup.changed(z3)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i5 |= i9;
        }
        i10 = i4 & 128;
        if (i10 != 0) {
            i5 |= 12582912;
        } else if ((i2 & 29360128) == 0) {
            if (composerStartRestartGroup.changed(i)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            i5 |= 100663296;
        } else if ((i2 & 234881024) == 0) {
            if (composerStartRestartGroup.changed(horizontal)) {
                i13 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
            } else {
                i13 = 33554432;
            }
            i5 |= i13;
        }
        i14 = i4 & 512;
        if (i14 != 0) {
            i5 |= 805306368;
        } else if ((i2 & 1879048192) == 0) {
            if (composerStartRestartGroup.changed(vertical)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i5 |= i15;
        }
        i16 = i4 & 1024;
        if (i16 != 0) {
            i17 = i3 | 6;
        } else if ((i3 & 14) == 0) {
            if (composerStartRestartGroup.changed(vertical2)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i3 | i18;
        } else {
            i17 = i3;
        }
        i19 = i4 & 2048;
        if (i19 != 0) {
            i17 |= 48;
        } else if ((i3 & 112) == 0) {
            if (composerStartRestartGroup.changed(horizontal2)) {
                i20 = 32;
            } else {
                i20 = 16;
            }
            i17 |= i20;
        }
        i21 = i17;
        if ((i4 & 4096) != 0) {
            i21 |= 384;
        } else if ((i3 & 896) == 0) {
            i21 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((1533916891 & i5) == 306783378) {
            if (i10 != 0) {
                i22 = 0;
            } else {
                i22 = i;
            }
            if (i12 != 0) {
                horizontal3 = null;
            } else {
                horizontal3 = horizontal;
            }
            if (i14 != 0) {
                vertical3 = null;
            } else {
                vertical3 = vertical;
            }
            if (i16 != 0) {
                vertical4 = null;
            } else {
                vertical4 = vertical2;
            }
            if (i19 != 0) {
                horizontal4 = null;
            } else {
                horizontal4 = horizontal2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:79)");
            }
            int i21114 = (i5 >> 3) & 14;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.LazyListItemProvider> function0RememberLazyListItemProviderLambda6 = androidx.compose.foundation.lazy.LazyListItemProviderKt.rememberLazyListItemProviderLambda(lazyListState, function1, composerStartRestartGroup, i21114 | ((i21 >> 3) & 112));
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyListSemanticState6 = androidx.compose.foundation.lazy.LazyListSemanticsKt.rememberLazyListSemanticState(lazyListState, z2, composerStartRestartGroup, i21114 | ((i5 >> 9) & 112));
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
            lazyListState.setCoroutineScope$foundation_release(coroutineScope6);
            int i21115 = i5 & 7168;
            int i21116 = i5 >> 6;
            int i21117 = i21 << 21;
            int i21118 = i5;
            int i21119 = i22;
            composer2 = composerStartRestartGroup;
            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyListMeasurePolicy6 = rememberLazyListMeasurePolicy(function0RememberLazyListItemProviderLambda6, lazyListState, paddingValues, z, z2, i22, horizontal3, vertical4, horizontal4, vertical3, composer2, (i5 & 112) | (i5 & 896) | i21115 | (i5 & 57344) | (i21116 & 458752) | (i21116 & 3670016) | (i21117 & 29360128) | (i21117 & 234881024) | (1879048192 & i5), 0);
            androidx.compose.foundation.OverscrollEffect overscrollEffect6 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composer2, 6);
            if (z2) {
                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
            } else {
                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
            }
            androidx.compose.foundation.gestures.Orientation orientation7 = orientation;
            androidx.compose.ui.Modifier modifierClipScrollableContainer6 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0RememberLazyListItemProviderLambda6, lazyLayoutSemanticStateRememberLazyListSemanticState6, orientation7, z3, z, composer2, (i21116 & 57344) | ((i21118 << 6) & 458752)), orientation7);
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState6 = androidx.compose.foundation.lazy.LazyListBeyondBoundsModifierKt.rememberLazyListBeyondBoundsState(lazyListState, i21119, composer2, i21114 | ((i21118 >> 18) & 112));
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo6 = lazyListState.getBeyondBoundsInfo();
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection11 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume11 = composer2.consume(localLayoutDirection11);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
            androidx.compose.ui.Modifier modifierOverscroll6 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer6, lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState6, beyondBoundsInfo6, z, (androidx.compose.ui.unit.LayoutDirection) objConsume11, orientation7, z3, composer2, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | i21115 | (i21118 & 3670016)), overscrollEffect6);
            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults6 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection12 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume12 = composer2.consume(localLayoutDirection12);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyListItemProviderLambda6, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll6, lazyListState, orientation7, overscrollEffect6, z3, scrollableDefaults6.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume12, orientation7, z), flingBehavior, lazyListState.getInternalInteractionSource(), null, 128, null), lazyListState.getPrefetchState(), function2RememberLazyListMeasurePolicy6, composer2, 0, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            horizontal5 = horizontal3;
            vertical5 = vertical3;
            i23 = i21119;
            vertical6 = vertical4;
        } else {
            if (i10 != 0) {
                i22 = 0;
            } else {
                i22 = i;
            }
            if (i12 != 0) {
                horizontal3 = null;
            } else {
                horizontal3 = horizontal;
            }
            if (i14 != 0) {
                vertical3 = null;
            } else {
                vertical3 = vertical;
            }
            if (i16 != 0) {
                vertical4 = null;
            } else {
                vertical4 = vertical2;
            }
            if (i19 != 0) {
                horizontal4 = null;
            } else {
                horizontal4 = horizontal2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(620764179, i5, i21, "androidx.compose.foundation.lazy.LazyList (LazyList.kt:79)");
            }
            int i211110 = (i5 >> 3) & 14;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.LazyListItemProvider> function0RememberLazyListItemProviderLambda7 = androidx.compose.foundation.lazy.LazyListItemProviderKt.rememberLazyListItemProviderLambda(lazyListState, function1, composerStartRestartGroup, i211110 | ((i21 >> 3) & 112));
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState lazyLayoutSemanticStateRememberLazyListSemanticState7 = androidx.compose.foundation.lazy.LazyListSemanticsKt.rememberLazyListSemanticState(lazyListState, z2, composerStartRestartGroup, i211110 | ((i5 >> 9) & 112));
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
            lazyListState.setCoroutineScope$foundation_release(coroutineScope7);
            int i211111 = i5 & 7168;
            int i211112 = i5 >> 6;
            int i211113 = i21 << 21;
            int i211114 = i5;
            int i211115 = i22;
            composer2 = composerStartRestartGroup;
            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> function2RememberLazyListMeasurePolicy7 = rememberLazyListMeasurePolicy(function0RememberLazyListItemProviderLambda7, lazyListState, paddingValues, z, z2, i22, horizontal3, vertical4, horizontal4, vertical3, composer2, (i5 & 112) | (i5 & 896) | i211111 | (i5 & 57344) | (i211112 & 458752) | (i211112 & 3670016) | (i211113 & 29360128) | (i211113 & 234881024) | (1879048192 & i5), 0);
            androidx.compose.foundation.OverscrollEffect overscrollEffect7 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE.overscrollEffect(composer2, 6);
            if (z2) {
                orientation = androidx.compose.foundation.gestures.Orientation.Vertical;
            } else {
                orientation = androidx.compose.foundation.gestures.Orientation.Horizontal;
            }
            androidx.compose.foundation.gestures.Orientation orientation8 = orientation;
            androidx.compose.ui.Modifier modifierClipScrollableContainer7 = androidx.compose.foundation.ClipScrollableContainerKt.clipScrollableContainer(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsKt.lazyLayoutSemantics(modifier.then(lazyListState.getRemeasurementModifier()).then(lazyListState.getAwaitLayoutModifier()), function0RememberLazyListItemProviderLambda7, lazyLayoutSemanticStateRememberLazyListSemanticState7, orientation8, z3, z, composer2, (i211112 & 57344) | ((i211114 << 6) & 458752)), orientation8);
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState7 = androidx.compose.foundation.lazy.LazyListBeyondBoundsModifierKt.rememberLazyListBeyondBoundsState(lazyListState, i211115, composer2, i211110 | ((i211114 >> 18) & 112));
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo beyondBoundsInfo7 = lazyListState.getBeyondBoundsInfo();
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection13 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume13 = composer2.consume(localLayoutDirection13);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
            androidx.compose.ui.Modifier modifierOverscroll7 = androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsModifierLocalKt.lazyLayoutBeyondBoundsModifier(modifierClipScrollableContainer7, lazyLayoutBeyondBoundsStateRememberLazyListBeyondBoundsState7, beyondBoundsInfo7, z, (androidx.compose.ui.unit.LayoutDirection) objConsume13, orientation8, z3, composer2, (androidx.compose.runtime.collection.MutableVector.$stable << 6) | i211111 | (i211114 & 3670016)), overscrollEffect7);
            androidx.compose.foundation.gestures.ScrollableDefaults scrollableDefaults7 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.LayoutDirection> localLayoutDirection14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume14 = composer2.consume(localLayoutDirection14);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
            androidx.compose.foundation.lazy.layout.LazyLayoutKt.LazyLayout(function0RememberLazyListItemProviderLambda7, androidx.compose.foundation.gestures.ScrollableKt.scrollable$default(modifierOverscroll7, lazyListState, orientation8, overscrollEffect7, z3, scrollableDefaults7.reverseDirection((androidx.compose.ui.unit.LayoutDirection) objConsume14, orientation8, z), flingBehavior, lazyListState.getInternalInteractionSource(), null, 128, null), lazyListState.getPrefetchState(), function2RememberLazyListMeasurePolicy7, composer2, 0, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            horizontal5 = horizontal3;
            vertical5 = vertical3;
            i23 = i211115;
            vertical6 = vertical4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.foundation.layout.Arrangement.Horizontal horizontal9 = horizontal4;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.lazy.LazyListKt.LazyList.1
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

                public final void invoke(androidx.compose.runtime.Composer composer3, int i30) {
                    androidx.compose.foundation.lazy.LazyListKt.LazyList(modifier, lazyListState, paddingValues, z, z2, flingBehavior, z3, i23, horizontal5, vertical5, vertical6, horizontal9, function1, composer3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                }
            });
        }
    }

    private static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> rememberLazyListMeasurePolicy(final kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.LazyListItemProvider> function0, final androidx.compose.foundation.lazy.LazyListState lazyListState, final androidx.compose.foundation.layout.PaddingValues paddingValues, final boolean z, final boolean z2, final int i, androidx.compose.ui.Alignment.Horizontal horizontal, androidx.compose.ui.Alignment.Vertical vertical, androidx.compose.foundation.layout.Arrangement.Horizontal horizontal2, androidx.compose.foundation.layout.Arrangement.Vertical vertical2, androidx.compose.runtime.Composer composer, int i2, int i3) {
        composer.startReplaceableGroup(183156450);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberLazyListMeasurePolicy)P(5,7,1,6,4!2,8)167@7348L7990:LazyList.kt#428nma");
        final androidx.compose.ui.Alignment.Horizontal horizontal3 = (i3 & 64) != 0 ? null : horizontal;
        final androidx.compose.ui.Alignment.Vertical vertical3 = (i3 & 128) != 0 ? null : vertical;
        androidx.compose.foundation.layout.Arrangement.Horizontal horizontal4 = (i3 & 256) != 0 ? null : horizontal2;
        androidx.compose.foundation.layout.Arrangement.Vertical vertical4 = (i3 & 512) == 0 ? vertical2 : null;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(183156450, i2, -1, "androidx.compose.foundation.lazy.rememberLazyListMeasurePolicy (LazyList.kt:167)");
        }
        java.lang.Object[] objArr = {lazyListState, paddingValues, java.lang.Boolean.valueOf(z), java.lang.Boolean.valueOf(z2), horizontal3, vertical3, horizontal4, vertical4};
        composer.startReplaceableGroup(-568225417);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember)P(1):Composables.kt#9igjgp");
        boolean zChanged = false;
        for (int i4 = 0; i4 < 8; i4++) {
            zChanged |= composer.changed(objArr[i4]);
        }
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            final androidx.compose.foundation.layout.Arrangement.Vertical vertical5 = vertical4;
            final androidx.compose.foundation.layout.Arrangement.Horizontal horizontal5 = horizontal4;
            objRememberedValue = (kotlin.jvm.functions.Function2) new kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.LazyListMeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.LazyListMeasureResult invoke(androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, androidx.compose.ui.unit.Constraints constraints) {
                    return m731invoke0kLqBqw(lazyLayoutMeasureScope, constraints.getValue());
                }

                /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
                public final androidx.compose.foundation.lazy.LazyListMeasureResult m731invoke0kLqBqw(final androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope, final long j) {
                    int i5;
                    int i6;
                    int i7;
                    float spacing;
                    int iM5751getMaxWidthimpl;
                    long jIntOffset;
                    float scrollToBeConsumed;
                    boolean z3 = lazyListState.getHasLookaheadPassOccurred() || lazyLayoutMeasureScope.isLookingAhead();
                    androidx.compose.foundation.CheckScrollableContainerConstraintsKt.m302checkScrollableContainerConstraintsK40F9xA(j, z2 ? androidx.compose.foundation.gestures.Orientation.Vertical : androidx.compose.foundation.gestures.Orientation.Horizontal);
                    if (z2) {
                        i5 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.mo577calculateLeftPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection()));
                    } else {
                        i5 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.foundation.layout.PaddingKt.calculateStartPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    }
                    if (z2) {
                        i6 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.mo578calculateRightPaddingu2uoSUM(lazyLayoutMeasureScope.getLayoutDirection()));
                    } else {
                        i6 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(androidx.compose.foundation.layout.PaddingKt.calculateEndPadding(paddingValues, lazyLayoutMeasureScope.getLayoutDirection()));
                    }
                    int i8 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.getTop());
                    int i9 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(paddingValues.getBottom());
                    final int i10 = i8 + i9;
                    final int i11 = i5 + i6;
                    boolean z4 = z2;
                    int i12 = z4 ? i10 : i11;
                    if (z4 && !z) {
                        i7 = i8;
                    } else if (z4 && z) {
                        i7 = i9;
                    } else {
                        i7 = (z4 || z) ? i6 : i5;
                    }
                    final int i13 = i12 - i7;
                    final long jM5767offsetNN6EwU = androidx.compose.ui.unit.ConstraintsKt.m5767offsetNN6EwU(j, -i11, -i10);
                    androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                    lazyListState.setDensity$foundation_release(lazyLayoutMeasureScope2);
                    final androidx.compose.foundation.lazy.LazyListItemProvider lazyListItemProviderInvoke = function0.invoke();
                    lazyListItemProviderInvoke.getItemScope().setMaxSize(androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(jM5767offsetNN6EwU), androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(jM5767offsetNN6EwU));
                    if (z2) {
                        androidx.compose.foundation.layout.Arrangement.Vertical vertical6 = vertical5;
                        if (vertical6 == null) {
                            throw new java.lang.IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
                        }
                        spacing = vertical6.getSpacing();
                    } else {
                        androidx.compose.foundation.layout.Arrangement.Horizontal horizontal6 = horizontal5;
                        if (horizontal6 == null) {
                            throw new java.lang.IllegalArgumentException("null horizontalAlignment when isVertical == false".toString());
                        }
                        spacing = horizontal6.getSpacing();
                    }
                    final int i14 = lazyLayoutMeasureScope.mo371roundToPx0680j_4(spacing);
                    final int itemCount = lazyListItemProviderInvoke.getItemCount();
                    if (z2) {
                        iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5750getMaxHeightimpl(j) - i10;
                    } else {
                        iM5751getMaxWidthimpl = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j) - i11;
                    }
                    int i15 = iM5751getMaxWidthimpl;
                    if (!z || i15 > 0) {
                        jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(i5, i8);
                    } else {
                        boolean z5 = z2;
                        if (!z5) {
                            i5 += i15;
                        }
                        if (z5) {
                            i8 += i15;
                        }
                        jIntOffset = androidx.compose.ui.unit.IntOffsetKt.IntOffset(i5, i8);
                    }
                    final long j2 = jIntOffset;
                    final boolean z6 = z2;
                    final androidx.compose.ui.Alignment.Horizontal horizontal7 = horizontal3;
                    final androidx.compose.ui.Alignment.Vertical vertical7 = vertical3;
                    final boolean z7 = z;
                    final androidx.compose.foundation.lazy.LazyListState lazyListState2 = lazyListState;
                    final int i16 = i7;
                    androidx.compose.foundation.lazy.LazyListMeasuredItemProvider lazyListMeasuredItemProvider = new androidx.compose.foundation.lazy.LazyListMeasuredItemProvider(jM5767offsetNN6EwU, z6, lazyListItemProviderInvoke, lazyLayoutMeasureScope, itemCount, i14, horizontal7, vertical7, z7, i16, i13, j2, lazyListState2) { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1
                        final /* synthetic */ int $afterContentPadding;
                        final /* synthetic */ int $beforeContentPadding;
                        final /* synthetic */ androidx.compose.ui.Alignment.Horizontal $horizontalAlignment;
                        final /* synthetic */ boolean $isVertical;
                        final /* synthetic */ int $itemsCount;
                        final /* synthetic */ boolean $reverseLayout;
                        final /* synthetic */ int $spaceBetweenItems;
                        final /* synthetic */ androidx.compose.foundation.lazy.LazyListState $state;
                        final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope $this_null;
                        final /* synthetic */ androidx.compose.ui.Alignment.Vertical $verticalAlignment;
                        final /* synthetic */ long $visualItemOffset;

                        {
                            this.$isVertical = z6;
                            this.$this_null = lazyLayoutMeasureScope;
                            this.$itemsCount = itemCount;
                            this.$spaceBetweenItems = i14;
                            this.$horizontalAlignment = horizontal7;
                            this.$verticalAlignment = vertical7;
                            this.$reverseLayout = z7;
                            this.$beforeContentPadding = i16;
                            this.$afterContentPadding = i13;
                            this.$visualItemOffset = j2;
                            this.$state = lazyListState2;
                        }

                        @Override // androidx.compose.foundation.lazy.LazyListMeasuredItemProvider
                        public androidx.compose.foundation.lazy.LazyListMeasuredItem createItem(int index, java.lang.Object key, java.lang.Object contentType, java.util.List<? extends androidx.compose.ui.layout.Placeable> placeables) {
                            return new androidx.compose.foundation.lazy.LazyListMeasuredItem(index, placeables, this.$isVertical, this.$horizontalAlignment, this.$verticalAlignment, this.$this_null.getLayoutDirection(), this.$reverseLayout, this.$beforeContentPadding, this.$afterContentPadding, index == this.$itemsCount + (-1) ? 0 : this.$spaceBetweenItems, this.$visualItemOffset, key, contentType, this.$state.getItemAnimator(), null);
                        }
                    };
                    lazyListState.m742setPremeasureConstraintsBRTryo0$foundation_release(lazyListMeasuredItemProvider.getChildConstraints());
                    androidx.compose.runtime.snapshots.Snapshot.Companion companion = androidx.compose.runtime.snapshots.Snapshot.INSTANCE;
                    androidx.compose.foundation.lazy.LazyListState lazyListState3 = lazyListState;
                    androidx.compose.runtime.snapshots.Snapshot snapshotCreateNonObservableSnapshot = companion.createNonObservableSnapshot();
                    try {
                        androidx.compose.runtime.snapshots.Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
                        try {
                            int iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyListState3.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyListItemProviderInvoke, lazyListState3.getFirstVisibleItemIndex());
                            int firstVisibleItemScrollOffset = lazyListState3.getFirstVisibleItemScrollOffset();
                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                            snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                            snapshotCreateNonObservableSnapshot.dispose();
                            java.util.List<java.lang.Integer> listCalculateLazyLayoutPinnedIndices = androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsStateKt.calculateLazyLayoutPinnedIndices(lazyListItemProviderInvoke, lazyListState.getPinnedItems(), lazyListState.getBeyondBoundsInfo());
                            if (lazyLayoutMeasureScope.isLookingAhead() || !z3) {
                                scrollToBeConsumed = lazyListState.getScrollToBeConsumed();
                            } else {
                                scrollToBeConsumed = lazyListState.getScrollDeltaBetweenPasses$foundation_release();
                            }
                            float f = scrollToBeConsumed;
                            androidx.compose.foundation.lazy.LazyListMeasuredItemProvider lazyListMeasuredItemProvider2 = lazyListMeasuredItemProvider;
                            boolean z8 = z2;
                            java.util.List<java.lang.Integer> headerIndexes = lazyListItemProviderInvoke.getHeaderIndexes();
                            androidx.compose.foundation.layout.Arrangement.Vertical vertical8 = vertical5;
                            androidx.compose.foundation.layout.Arrangement.Horizontal horizontal8 = horizontal5;
                            boolean z9 = z;
                            androidx.compose.foundation.lazy.LazyListItemAnimator itemAnimator = lazyListState.getItemAnimator();
                            int i17 = i;
                            boolean zIsLookingAhead = lazyLayoutMeasureScope.isLookingAhead();
                            androidx.compose.foundation.lazy.LazyListMeasureResult postLookaheadLayoutInfo = lazyListState.getPostLookaheadLayoutInfo();
                            kotlinx.coroutines.CoroutineScope coroutineScope = lazyListState.getCoroutineScope();
                            if (coroutineScope != null) {
                                androidx.compose.foundation.lazy.LazyListMeasureResult lazyListMeasureResultM735measureLazyList5IMabDg = androidx.compose.foundation.lazy.LazyListMeasureKt.m735measureLazyList5IMabDg(itemCount, lazyListMeasuredItemProvider2, i15, i7, i13, i14, iUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release, firstVisibleItemScrollOffset, f, jM5767offsetNN6EwU, z8, headerIndexes, vertical8, horizontal8, z9, lazyLayoutMeasureScope2, itemAnimator, i17, listCalculateLazyLayoutPinnedIndices, z3, zIsLookingAhead, postLookaheadLayoutInfo, coroutineScope, lazyListState.m740getPlacementScopeInvalidatorzYiylxw$foundation_release(), new kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.Integer, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? extends kotlin.Unit>, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(3);
                                    }

                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(java.lang.Integer num, java.lang.Integer num2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? extends kotlin.Unit> function1) {
                                        return invoke(num.intValue(), num2.intValue(), (kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>) function1);
                                    }

                                    public final androidx.compose.ui.layout.MeasureResult invoke(int i18, int i19, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> function1) {
                                        return lazyLayoutMeasureScope.layout(androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, i18 + i11), androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, i19 + i10), kotlin.collections.MapsKt.emptyMap(), function1);
                                    }
                                });
                                androidx.compose.foundation.lazy.LazyListState.applyMeasureResult$foundation_release$default(lazyListState, lazyListMeasureResultM735measureLazyList5IMabDg, lazyLayoutMeasureScope.isLookingAhead(), false, 4, null);
                                return lazyListMeasureResultM735measureLazyList5IMabDg;
                            }
                            throw new java.lang.IllegalArgumentException("coroutineScope should be not null".toString());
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
