package androidx.compose.material3;

/* JADX INFO: compiled from: ExposedDropdownMenu.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aQ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0002\u0010\u000f\u001a+\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0003¢\u0006\u0002\u0010\u0017\u001a\"\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0019H\u0002\u001a2\u0010\u001e\u001a\u00020\n*\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002\u001a\u000e\u0010\"\u001a\u00020\u001b*\u0004\u0018\u00010#H\u0002\u001a\f\u0010$\u001a\u00020\u001b*\u00020\u0012H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006%²\u0006\f\u0010&\u001a\u0004\u0018\u00010#X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0019X\u008a\u008e\u0002"}, d2 = {"ExposedDropdownMenuItemHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "ExposedDropdownMenuBox", "", "expanded", "", "onExpandedChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Landroidx/compose/material3/ExposedDropdownMenuBoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SoftKeyboardListener", "view", "Landroid/view/View;", "density", "Landroidx/compose/ui/unit/Density;", "onKeyboardVisibilityChange", "Lkotlin/Function0;", "(Landroid/view/View;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "calculateMaxHeight", "", "windowBounds", "Landroidx/compose/ui/geometry/Rect;", "anchorBounds", "verticalMargin", "expandable", "expandedDescription", "", "collapsedDescription", "getAnchorBounds", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getWindowBounds", "material3_release", "anchorCoordinates", "anchorWidth", "menuMaxHeight"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ExposedDropdownMenu_androidKt {
    private static final float ExposedDropdownMenuItemHorizontalPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(16);

    /* JADX WARN: Code duplicated, block: B:101:0x032f  */
    /* JADX WARN: Code duplicated, block: B:105:0x035a  */
    /* JADX WARN: Code duplicated, block: B:106:0x035d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0364  */
    /* JADX WARN: Code duplicated, block: B:111:0x036c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0387  */
    /* JADX WARN: Code duplicated, block: B:118:0x0392  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0101  */
    /* JADX WARN: Code duplicated, block: B:61:0x0125  */
    /* JADX WARN: Code duplicated, block: B:64:0x0148  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x0265  */
    /* JADX WARN: Code duplicated, block: B:88:0x0271  */
    /* JADX WARN: Code duplicated, block: B:89:0x0275  */
    /* JADX WARN: Code duplicated, block: B:92:0x029a  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:97:0x030b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0327  */
    public static final void ExposedDropdownMenuBox(final boolean z, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1, androidx.compose.ui.Modifier modifier, final kotlin.jvm.functions.Function3<? super androidx.compose.material3.ExposedDropdownMenuBoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        int i4;
        int i5;
        androidx.compose.ui.Modifier modifier3;
        final android.view.View view;
        androidx.compose.ui.unit.Density density;
        final int iMo371roundToPx0680j_4;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.MutableState mutableState;
        java.lang.Object objRememberedValue2;
        final androidx.compose.runtime.MutableIntState mutableIntState;
        java.lang.Object objRememberedValue3;
        androidx.compose.runtime.MutableIntState mutableIntState2;
        java.lang.Object objRememberedValue4;
        final androidx.compose.ui.focus.FocusRequester focusRequester;
        final java.lang.String strM2032getStringNWtq28;
        final java.lang.String strM2032getStringNWtq29;
        int i6;
        boolean z2;
        int i7;
        boolean z3;
        boolean zChanged;
        java.lang.Object objRememberedValue5;
        final androidx.compose.runtime.MutableIntState mutableIntState3;
        final androidx.compose.runtime.MutableState mutableState2;
        int currentCompositeKeyHash;
        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor;
        androidx.compose.runtime.Composer composerM3004constructorimpl;
        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash;
        boolean z4;
        java.lang.Object objRememberedValue6;
        final androidx.compose.ui.Modifier modifier4;
        boolean zChangedInstance;
        java.lang.Object objRememberedValue7;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(2067579792);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(ExposedDropdownMenuBox)P(1,3,2)116@5545L7,117@5578L7,118@5617L7,122@5730L53,123@5807L33,124@5866L33,126@5926L29,127@5986L31,128@6049L32,130@6099L1761,166@7866L45,180@8254L59,180@8243L70:ExposedDropdownMenu.android.kt#uh7d8r");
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
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            if ((i2 & 8) != 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            i5 = i3;
            if ((i5 & 1171) == 1170 || !composerStartRestartGroup.getSkipping()) {
                if (i8 != 0) {
                    modifier3 = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(2067579792, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:115)");
                }
                androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume = composerStartRestartGroup.consume(localConfiguration);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                android.content.res.Configuration configuration = (android.content.res.Configuration) objConsume;
                androidx.compose.runtime.ProvidableCompositionLocal<android.view.View> localView = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume2 = composerStartRestartGroup.consume(localView);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                view = (android.view.View) objConsume2;
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume3 = composerStartRestartGroup.consume(localDensity);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                density = (androidx.compose.ui.unit.Density) objConsume3;
                iMo371roundToPx0680j_4 = density.mo371roundToPx0680j_4(androidx.compose.material3.MenuKt.getMenuVerticalMargin());
                composerStartRestartGroup.startReplaceableGroup(983580452);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(983580529);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableIntState = (androidx.compose.runtime.MutableIntState) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(983580588);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableIntState2 = (androidx.compose.runtime.MutableIntState) objRememberedValue3;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(983580648);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new androidx.compose.ui.focus.FocusRequester();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                focusRequester = (androidx.compose.ui.focus.FocusRequester) objRememberedValue4;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.material3.Strings.Companion companion = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_dropdown_menu_expanded), composerStartRestartGroup, 0);
                androidx.compose.material3.Strings.Companion companion2 = androidx.compose.material3.Strings.INSTANCE;
                strM2032getStringNWtq29 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_dropdown_menu_collapsed), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(983580821);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                i6 = i5 & 14;
                if (i6 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i7 = i6;
                if ((i5 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zChanged = composerStartRestartGroup.changed(configuration) | z3 | z2 | composerStartRestartGroup.changed(view) | composerStartRestartGroup.changed(density);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue5 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    mutableIntState3 = mutableIntState2;
                    mutableState2 = mutableState;
                    i7 = i7;
                    androidx.compose.material3.ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope = new androidx.compose.material3.ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                        @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                        public androidx.compose.ui.Modifier menuAnchor(androidx.compose.ui.Modifier modifier5) {
                            final android.view.View view2 = view;
                            final int i9 = iMo371roundToPx0680j_4;
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState3 = mutableState2;
                            final androidx.compose.runtime.MutableIntState mutableIntState4 = mutableIntState;
                            final androidx.compose.runtime.MutableIntState mutableIntState5 = mutableIntState3;
                            androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(modifier5, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                    invoke2(layoutCoordinates);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                    mutableState3.setValue(layoutCoordinates);
                                    mutableIntState4.setIntValue(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(layoutCoordinates.mo4751getSizeYbymL2g()));
                                    mutableIntState5.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view2.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState3)), i9));
                                }
                            });
                            boolean z5 = z;
                            final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> function2 = function1;
                            final boolean z6 = z;
                            return androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable(modifierOnGloballyPositioned, z5, new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                    invoke2();
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    function2.invoke(java.lang.Boolean.valueOf(!z6));
                                }
                            }, strM2032getStringNWtq28, strM2032getStringNWtq29), focusRequester);
                        }

                        @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                        public androidx.compose.ui.Modifier exposedDropdownSize(androidx.compose.ui.Modifier modifier5, final boolean z5) {
                            final androidx.compose.runtime.MutableIntState mutableIntState4 = mutableIntState;
                            final androidx.compose.runtime.MutableIntState mutableIntState5 = mutableIntState3;
                            return androidx.compose.ui.layout.LayoutModifierKt.layout(modifier5, new kotlin.jvm.functions.Function3<androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(3);
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, androidx.compose.ui.unit.Constraints constraints) {
                                    return m1612invoke3p2s80s(measureScope, measurable, constraints.getValue());
                                }

                                /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                                public final androidx.compose.ui.layout.MeasureResult m1612invoke3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
                                    int iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$5(mutableIntState4));
                                    int iM5764constrainHeightK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$8(mutableIntState5));
                                    int iM5753getMinWidthimpl = z5 ? iM5765constrainWidthK40F9xA : androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j);
                                    if (!z5) {
                                        iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j);
                                    }
                                    final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j, iM5753getMinWidthimpl, iM5765constrainWidthK40F9xA, 0, iM5764constrainHeightK40F9xA, 4, null));
                                    return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, placeableMo4744measureBRTryo0.getWidth(), placeableMo4744measureBRTryo0.getHeight(), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                            invoke2(placementScope);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                            androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placementScope, placeableMo4744measureBRTryo0, 0, 0, 0.0f, 4, null);
                                        }
                                    }, 4, null);
                                }
                            });
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(exposedDropdownMenuBoxScope);
                    objRememberedValue5 = exposedDropdownMenuBoxScope;
                } else {
                    mutableState2 = mutableState;
                    mutableIntState3 = mutableIntState2;
                }
                androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1 exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1 = (androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) objRememberedValue5;
                composerStartRestartGroup.endReplaceableGroup();
                int i9 = i5 >> 6;
                int i10 = i9 & 14;
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                int i11 = i10 >> 3;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i11 & 112) | (i11 & 14));
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier3);
                int i12 = ((((i10 << 3) & 112) << 9) & 7168) | 6;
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
                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i12 >> 3) & 112));
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1004943029, "C167@7896L9:ExposedDropdownMenu.android.kt#uh7d8r");
                function3.invoke(exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1, composerStartRestartGroup, java.lang.Integer.valueOf(i9 & 112));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(983582639);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "171@7977L254,171@7941L290");
                if (z) {
                    composerStartRestartGroup.startReplaceableGroup(983582699);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                    zChangedInstance = composerStartRestartGroup.changedInstance(view) | composerStartRestartGroup.changed(iMo371roundToPx0680j_4);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance || objRememberedValue7 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        final androidx.compose.runtime.MutableIntState mutableIntState4 = mutableIntState3;
                        final androidx.compose.runtime.MutableState mutableState3 = mutableState2;
                        objRememberedValue7 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                invoke2();
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                mutableIntState4.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState3)), iMo371roundToPx0680j_4));
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    SoftKeyboardListener(view, density, (kotlin.jvm.functions.Function0) objRememberedValue7, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(983582976);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, r5);
                if (i7 == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!z4 || objRememberedValue6 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                            invoke2();
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            if (z) {
                                focusRequester.requestFocus();
                            }
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.runtime.EffectsKt.SideEffect((kotlin.jvm.functions.Function0) objRememberedValue6, composerStartRestartGroup, 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier4 = modifier3;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                modifier4 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox.4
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
                        androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox(z, function1, modifier4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        i5 = i3;
        if ((i5 & 1171) == 1170) {
            if (i8 != 0) {
                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2067579792, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:115)");
            }
            androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume4 = composerStartRestartGroup.consume(localConfiguration2);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            android.content.res.Configuration configuration2 = (android.content.res.Configuration) objConsume4;
            androidx.compose.runtime.ProvidableCompositionLocal<android.view.View> localView2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume5 = composerStartRestartGroup.consume(localView2);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            view = (android.view.View) objConsume5;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume6 = composerStartRestartGroup.consume(localDensity2);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (androidx.compose.ui.unit.Density) objConsume6;
            iMo371roundToPx0680j_4 = density.mo371roundToPx0680j_4(androidx.compose.material3.MenuKt.getMenuVerticalMargin());
            composerStartRestartGroup.startReplaceableGroup(983580452);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983580529);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableIntState = (androidx.compose.runtime.MutableIntState) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983580588);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableIntState2 = (androidx.compose.runtime.MutableIntState) objRememberedValue3;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983580648);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new androidx.compose.ui.focus.FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            focusRequester = (androidx.compose.ui.focus.FocusRequester) objRememberedValue4;
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.material3.Strings.Companion companion3 = androidx.compose.material3.Strings.INSTANCE;
            strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_dropdown_menu_expanded), composerStartRestartGroup, 0);
            androidx.compose.material3.Strings.Companion companion4 = androidx.compose.material3.Strings.INSTANCE;
            strM2032getStringNWtq29 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_dropdown_menu_collapsed), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(983580821);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            i6 = i5 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            i7 = i6;
            if ((i5 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            zChanged = composerStartRestartGroup.changed(configuration2) | z3 | z2 | composerStartRestartGroup.changed(view) | composerStartRestartGroup.changed(density);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                mutableIntState3 = mutableIntState2;
                mutableState2 = mutableState;
                i7 = i7;
                androidx.compose.material3.ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope2 = new androidx.compose.material3.ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    public androidx.compose.ui.Modifier menuAnchor(androidx.compose.ui.Modifier modifier5) {
                        final android.view.View view2 = view;
                        final int i13 = iMo371roundToPx0680j_4;
                        final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState4 = mutableState2;
                        final androidx.compose.runtime.MutableIntState mutableIntState5 = mutableIntState;
                        final androidx.compose.runtime.MutableIntState mutableIntState6 = mutableIntState3;
                        androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(modifier5, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                invoke2(layoutCoordinates);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                mutableState4.setValue(layoutCoordinates);
                                mutableIntState5.setIntValue(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(layoutCoordinates.mo4751getSizeYbymL2g()));
                                mutableIntState6.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view2.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState4)), i13));
                            }
                        });
                        boolean z5 = z;
                        final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function2 = function1;
                        final boolean z6 = z;
                        return androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable(modifierOnGloballyPositioned, z5, new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                invoke2();
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function2.invoke(java.lang.Boolean.valueOf(!z6));
                            }
                        }, strM2032getStringNWtq28, strM2032getStringNWtq29), focusRequester);
                    }

                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    public androidx.compose.ui.Modifier exposedDropdownSize(androidx.compose.ui.Modifier modifier5, final boolean z5) {
                        final androidx.compose.runtime.MutableIntState mutableIntState5 = mutableIntState;
                        final androidx.compose.runtime.MutableIntState mutableIntState6 = mutableIntState3;
                        return androidx.compose.ui.layout.LayoutModifierKt.layout(modifier5, new kotlin.jvm.functions.Function3<androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, androidx.compose.ui.unit.Constraints constraints) {
                                return m1612invoke3p2s80s(measureScope, measurable, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                            public final androidx.compose.ui.layout.MeasureResult m1612invoke3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
                                int iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$5(mutableIntState5));
                                int iM5764constrainHeightK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$8(mutableIntState6));
                                int iM5753getMinWidthimpl = z5 ? iM5765constrainWidthK40F9xA : androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j);
                                if (!z5) {
                                    iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j);
                                }
                                final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j, iM5753getMinWidthimpl, iM5765constrainWidthK40F9xA, 0, iM5764constrainHeightK40F9xA, 4, null));
                                return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, placeableMo4744measureBRTryo0.getWidth(), placeableMo4744measureBRTryo0.getHeight(), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                        androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placementScope, placeableMo4744measureBRTryo0, 0, 0, 0.0f, 4, null);
                                    }
                                }, 4, null);
                            }
                        });
                    }
                };
                composerStartRestartGroup.updateRememberedValue(exposedDropdownMenuBoxScope2);
                objRememberedValue5 = exposedDropdownMenuBoxScope2;
            } else {
                mutableIntState3 = mutableIntState2;
                mutableState2 = mutableState;
                i7 = i7;
                androidx.compose.material3.ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope3 = new androidx.compose.material3.ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    public androidx.compose.ui.Modifier menuAnchor(androidx.compose.ui.Modifier modifier5) {
                        final android.view.View view2 = view;
                        final int i13 = iMo371roundToPx0680j_4;
                        final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState4 = mutableState2;
                        final androidx.compose.runtime.MutableIntState mutableIntState5 = mutableIntState;
                        final androidx.compose.runtime.MutableIntState mutableIntState6 = mutableIntState3;
                        androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(modifier5, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                invoke2(layoutCoordinates);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                mutableState4.setValue(layoutCoordinates);
                                mutableIntState5.setIntValue(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(layoutCoordinates.mo4751getSizeYbymL2g()));
                                mutableIntState6.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view2.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState4)), i13));
                            }
                        });
                        boolean z5 = z;
                        final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function2 = function1;
                        final boolean z6 = z;
                        return androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable(modifierOnGloballyPositioned, z5, new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                invoke2();
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function2.invoke(java.lang.Boolean.valueOf(!z6));
                            }
                        }, strM2032getStringNWtq28, strM2032getStringNWtq29), focusRequester);
                    }

                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    public androidx.compose.ui.Modifier exposedDropdownSize(androidx.compose.ui.Modifier modifier5, final boolean z5) {
                        final androidx.compose.runtime.MutableIntState mutableIntState5 = mutableIntState;
                        final androidx.compose.runtime.MutableIntState mutableIntState6 = mutableIntState3;
                        return androidx.compose.ui.layout.LayoutModifierKt.layout(modifier5, new kotlin.jvm.functions.Function3<androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, androidx.compose.ui.unit.Constraints constraints) {
                                return m1612invoke3p2s80s(measureScope, measurable, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                            public final androidx.compose.ui.layout.MeasureResult m1612invoke3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
                                int iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$5(mutableIntState5));
                                int iM5764constrainHeightK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$8(mutableIntState6));
                                int iM5753getMinWidthimpl = z5 ? iM5765constrainWidthK40F9xA : androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j);
                                if (!z5) {
                                    iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j);
                                }
                                final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j, iM5753getMinWidthimpl, iM5765constrainWidthK40F9xA, 0, iM5764constrainHeightK40F9xA, 4, null));
                                return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, placeableMo4744measureBRTryo0.getWidth(), placeableMo4744measureBRTryo0.getHeight(), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                        androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placementScope, placeableMo4744measureBRTryo0, 0, 0, 0.0f, 4, null);
                                    }
                                }, 4, null);
                            }
                        });
                    }
                };
                composerStartRestartGroup.updateRememberedValue(exposedDropdownMenuBoxScope3);
                objRememberedValue5 = exposedDropdownMenuBoxScope3;
            }
            androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1 exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$2 = (androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) objRememberedValue5;
            composerStartRestartGroup.endReplaceableGroup();
            int i13 = i5 >> 6;
            int i14 = i13 & 14;
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            int i15 = i14 >> 3;
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i15 & 112) | (i15 & 14));
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier3);
            int i16 = ((((i14 << 3) & 112) << 9) & 7168) | 6;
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
            function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, java.lang.Integer.valueOf((i16 >> 3) & 112));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1004943029, "C167@7896L9:ExposedDropdownMenu.android.kt#uh7d8r");
            function3.invoke(exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$2, composerStartRestartGroup, java.lang.Integer.valueOf(i13 & 112));
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983582639);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "171@7977L254,171@7941L290");
            if (z) {
                composerStartRestartGroup.startReplaceableGroup(983582699);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(view) | composerStartRestartGroup.changed(iMo371roundToPx0680j_4);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    final androidx.compose.runtime.MutableIntState mutableIntState5 = mutableIntState3;
                    final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState4 = mutableState2;
                    objRememberedValue7 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                            invoke2();
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableIntState5.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState4)), iMo371roundToPx0680j_4));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    final androidx.compose.runtime.MutableIntState mutableIntState6 = mutableIntState3;
                    final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState5 = mutableState2;
                    objRememberedValue7 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                            invoke2();
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableIntState6.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState5)), iMo371roundToPx0680j_4));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceableGroup();
                SoftKeyboardListener(view, density, (kotlin.jvm.functions.Function0) objRememberedValue7, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983582976);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, r5);
            if (i7 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                objRememberedValue6 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        invoke2();
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (z) {
                            focusRequester.requestFocus();
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        invoke2();
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (z) {
                            focusRequester.requestFocus();
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.SideEffect((kotlin.jvm.functions.Function0) objRememberedValue6, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        } else {
            if (i8 != 0) {
                modifier3 = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2067579792, i5, -1, "androidx.compose.material3.ExposedDropdownMenuBox (ExposedDropdownMenu.android.kt:115)");
            }
            androidx.compose.runtime.ProvidableCompositionLocal<android.content.res.Configuration> localConfiguration3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume7 = composerStartRestartGroup.consume(localConfiguration3);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            android.content.res.Configuration configuration3 = (android.content.res.Configuration) objConsume7;
            androidx.compose.runtime.ProvidableCompositionLocal<android.view.View> localView3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume8 = composerStartRestartGroup.consume(localView3);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            view = (android.view.View) objConsume8;
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume9 = composerStartRestartGroup.consume(localDensity3);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            density = (androidx.compose.ui.unit.Density) objConsume9;
            iMo371roundToPx0680j_4 = density.mo371roundToPx0680j_4(androidx.compose.material3.MenuKt.getMenuVerticalMargin());
            composerStartRestartGroup.startReplaceableGroup(983580452);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983580529);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableIntState = (androidx.compose.runtime.MutableIntState) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983580588);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableIntState2 = (androidx.compose.runtime.MutableIntState) objRememberedValue3;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983580648);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new androidx.compose.ui.focus.FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            focusRequester = (androidx.compose.ui.focus.FocusRequester) objRememberedValue4;
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.material3.Strings.Companion companion5 = androidx.compose.material3.Strings.INSTANCE;
            strM2032getStringNWtq28 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_dropdown_menu_expanded), composerStartRestartGroup, 0);
            androidx.compose.material3.Strings.Companion companion6 = androidx.compose.material3.Strings.INSTANCE;
            strM2032getStringNWtq29 = androidx.compose.material3.Strings_androidKt.m2032getStringNWtq28(androidx.compose.material3.Strings.m1963constructorimpl(androidx.compose.material3.R.string.m3c_dropdown_menu_collapsed), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(983580821);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            i6 = i5 & 14;
            if (i6 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            i7 = i6;
            if ((i5 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            zChanged = composerStartRestartGroup.changed(configuration3) | z3 | z2 | composerStartRestartGroup.changed(view) | composerStartRestartGroup.changed(density);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                mutableIntState3 = mutableIntState2;
                mutableState2 = mutableState;
                i7 = i7;
                androidx.compose.material3.ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope4 = new androidx.compose.material3.ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    public androidx.compose.ui.Modifier menuAnchor(androidx.compose.ui.Modifier modifier5) {
                        final android.view.View view2 = view;
                        final int i17 = iMo371roundToPx0680j_4;
                        final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState6 = mutableState2;
                        final androidx.compose.runtime.MutableIntState mutableIntState7 = mutableIntState;
                        final androidx.compose.runtime.MutableIntState mutableIntState8 = mutableIntState3;
                        androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(modifier5, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                invoke2(layoutCoordinates);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                mutableState6.setValue(layoutCoordinates);
                                mutableIntState7.setIntValue(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(layoutCoordinates.mo4751getSizeYbymL2g()));
                                mutableIntState8.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view2.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState6)), i17));
                            }
                        });
                        boolean z5 = z;
                        final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function2 = function1;
                        final boolean z6 = z;
                        return androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable(modifierOnGloballyPositioned, z5, new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                invoke2();
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function2.invoke(java.lang.Boolean.valueOf(!z6));
                            }
                        }, strM2032getStringNWtq28, strM2032getStringNWtq29), focusRequester);
                    }

                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    public androidx.compose.ui.Modifier exposedDropdownSize(androidx.compose.ui.Modifier modifier5, final boolean z5) {
                        final androidx.compose.runtime.MutableIntState mutableIntState7 = mutableIntState;
                        final androidx.compose.runtime.MutableIntState mutableIntState8 = mutableIntState3;
                        return androidx.compose.ui.layout.LayoutModifierKt.layout(modifier5, new kotlin.jvm.functions.Function3<androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, androidx.compose.ui.unit.Constraints constraints) {
                                return m1612invoke3p2s80s(measureScope, measurable, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                            public final androidx.compose.ui.layout.MeasureResult m1612invoke3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
                                int iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$5(mutableIntState7));
                                int iM5764constrainHeightK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$8(mutableIntState8));
                                int iM5753getMinWidthimpl = z5 ? iM5765constrainWidthK40F9xA : androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j);
                                if (!z5) {
                                    iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j);
                                }
                                final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j, iM5753getMinWidthimpl, iM5765constrainWidthK40F9xA, 0, iM5764constrainHeightK40F9xA, 4, null));
                                return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, placeableMo4744measureBRTryo0.getWidth(), placeableMo4744measureBRTryo0.getHeight(), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                        androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placementScope, placeableMo4744measureBRTryo0, 0, 0, 0.0f, 4, null);
                                    }
                                }, 4, null);
                            }
                        });
                    }
                };
                composerStartRestartGroup.updateRememberedValue(exposedDropdownMenuBoxScope4);
                objRememberedValue5 = exposedDropdownMenuBoxScope4;
            } else {
                mutableIntState3 = mutableIntState2;
                mutableState2 = mutableState;
                i7 = i7;
                androidx.compose.material3.ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope5 = new androidx.compose.material3.ExposedDropdownMenuBoxScope() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1
                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    public androidx.compose.ui.Modifier menuAnchor(androidx.compose.ui.Modifier modifier5) {
                        final android.view.View view2 = view;
                        final int i17 = iMo371roundToPx0680j_4;
                        final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState6 = mutableState2;
                        final androidx.compose.runtime.MutableIntState mutableIntState7 = mutableIntState;
                        final androidx.compose.runtime.MutableIntState mutableIntState8 = mutableIntState3;
                        androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(modifier5, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                invoke2(layoutCoordinates);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
                                mutableState6.setValue(layoutCoordinates);
                                mutableIntState7.setIntValue(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(layoutCoordinates.mo4751getSizeYbymL2g()));
                                mutableIntState8.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view2.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState6)), i17));
                            }
                        });
                        boolean z5 = z;
                        final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function2 = function1;
                        final boolean z6 = z;
                        return androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable(modifierOnGloballyPositioned, z5, new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                                invoke2();
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function2.invoke(java.lang.Boolean.valueOf(!z6));
                            }
                        }, strM2032getStringNWtq28, strM2032getStringNWtq29), focusRequester);
                    }

                    @Override // androidx.compose.material3.ExposedDropdownMenuBoxScope
                    public androidx.compose.ui.Modifier exposedDropdownSize(androidx.compose.ui.Modifier modifier5, final boolean z5) {
                        final androidx.compose.runtime.MutableIntState mutableIntState7 = mutableIntState;
                        final androidx.compose.runtime.MutableIntState mutableIntState8 = mutableIntState3;
                        return androidx.compose.ui.layout.LayoutModifierKt.layout(modifier5, new kotlin.jvm.functions.Function3<androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ androidx.compose.ui.layout.MeasureResult invoke(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, androidx.compose.ui.unit.Constraints constraints) {
                                return m1612invoke3p2s80s(measureScope, measurable, constraints.getValue());
                            }

                            /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
                            public final androidx.compose.ui.layout.MeasureResult m1612invoke3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, androidx.compose.ui.layout.Measurable measurable, long j) {
                                int iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$5(mutableIntState7));
                                int iM5764constrainHeightK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$8(mutableIntState8));
                                int iM5753getMinWidthimpl = z5 ? iM5765constrainWidthK40F9xA : androidx.compose.ui.unit.Constraints.m5753getMinWidthimpl(j);
                                if (!z5) {
                                    iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.Constraints.m5751getMaxWidthimpl(j);
                                }
                                final androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0 = measurable.mo4744measureBRTryo0(androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j, iM5753getMinWidthimpl, iM5765constrainWidthK40F9xA, 0, iM5764constrainHeightK40F9xA, 4, null));
                                return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, placeableMo4744measureBRTryo0.getWidth(), placeableMo4744measureBRTryo0.getHeight(), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1.1
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                        invoke2(placementScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.layout.Placeable.PlacementScope placementScope) {
                                        androidx.compose.ui.layout.Placeable.PlacementScope.place$default(placementScope, placeableMo4744measureBRTryo0, 0, 0, 0.0f, 4, null);
                                    }
                                }, 4, null);
                            }
                        });
                    }
                };
                composerStartRestartGroup.updateRememberedValue(exposedDropdownMenuBoxScope5);
                objRememberedValue5 = exposedDropdownMenuBoxScope5;
            }
            androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1 exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$3 = (androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1) objRememberedValue5;
            composerStartRestartGroup.endReplaceableGroup();
            int i17 = i5 >> 6;
            int i18 = i17 & 14;
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            int i19 = i18 >> 3;
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, (i19 & 112) | (i19 & 14));
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifier3);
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
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1004943029, "C167@7896L9:ExposedDropdownMenu.android.kt#uh7d8r");
            function3.invoke(exposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$3, composerStartRestartGroup, java.lang.Integer.valueOf(i17 & 112));
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983582639);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "171@7977L254,171@7941L290");
            if (z) {
                composerStartRestartGroup.startReplaceableGroup(983582699);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(view) | composerStartRestartGroup.changed(iMo371roundToPx0680j_4);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance) {
                    final androidx.compose.runtime.MutableIntState mutableIntState7 = mutableIntState3;
                    final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState6 = mutableState2;
                    objRememberedValue7 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                            invoke2();
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableIntState7.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState6)), iMo371roundToPx0680j_4));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    final androidx.compose.runtime.MutableIntState mutableIntState8 = mutableIntState3;
                    final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState7 = mutableState2;
                    objRememberedValue7 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                            invoke2();
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableIntState8.setIntValue(androidx.compose.material3.ExposedDropdownMenu_androidKt.calculateMaxHeight(androidx.compose.material3.ExposedDropdownMenu_androidKt.getWindowBounds(view.getRootView()), androidx.compose.material3.ExposedDropdownMenu_androidKt.getAnchorBounds(androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox$lambda$2(mutableState7)), iMo371roundToPx0680j_4));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                composerStartRestartGroup.endReplaceableGroup();
                SoftKeyboardListener(view, density, (kotlin.jvm.functions.Function0) objRememberedValue7, composerStartRestartGroup, 0);
            }
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(983582976);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, r5);
            if (i7 == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                objRememberedValue6 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        invoke2();
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (z) {
                            focusRequester.requestFocus();
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                objRememberedValue6 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        invoke2();
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (z) {
                            focusRequester.requestFocus();
                        }
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.SideEffect((kotlin.jvm.functions.Function0) objRememberedValue6, composerStartRestartGroup, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox.4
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
                    androidx.compose.material3.ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox(z, function1, modifier4, function3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.LayoutCoordinates ExposedDropdownMenuBox$lambda$2(androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ExposedDropdownMenuBox$lambda$5(androidx.compose.runtime.MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ExposedDropdownMenuBox$lambda$8(androidx.compose.runtime.MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SoftKeyboardListener(final android.view.View view, final androidx.compose.ui.unit.Density density, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, androidx.compose.runtime.Composer composer, final int i) {
        int i2;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1319522472);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(SoftKeyboardListener)P(2)193@8669L1413,193@8637L1445:ExposedDropdownMenu.android.kt#uh7d8r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(view) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(density) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerStartRestartGroup.getSkipping()) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1319522472, i2, -1, "androidx.compose.material3.SoftKeyboardListener (ExposedDropdownMenu.android.kt:190)");
            }
            composerStartRestartGroup.startReplaceableGroup(-491766155);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):ExposedDropdownMenu.android.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(view) | ((i2 & 896) == 256);
            java.lang.Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.runtime.DisposableEffectScope, androidx.compose.runtime.DisposableEffectResult>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final androidx.compose.runtime.DisposableEffectResult invoke(androidx.compose.runtime.DisposableEffectScope disposableEffectScope) {
                        final androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1 exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1 = new androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1(view, function0);
                        return new androidx.compose.runtime.DisposableEffectResult() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                exposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1.dispose();
                            }
                        };
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.DisposableEffect(view, density, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, (i2 & 14) | (i2 & 112));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt.SoftKeyboardListener.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i3) {
                    androidx.compose.material3.ExposedDropdownMenu_androidKt.SoftKeyboardListener(view, density, function0, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExposedDropdownMenu.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1", f = "ExposedDropdownMenu.android.kt", i = {}, l = {1041}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.PointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onExpandedChange;
        private /* synthetic */ java.lang.Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.coroutines.Continuation<? super androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onExpandedChange = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
            androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1 anonymousClass1 = new androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1(this.$onExpandedChange, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final java.lang.Object invoke(androidx.compose.ui.input.pointer.PointerInputScope pointerInputScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
            return ((androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1) create(pointerInputScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ExposedDropdownMenu.android.kt */
        @kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$1$1", f = "ExposedDropdownMenu.android.kt", i = {0}, l = {1044, 1045}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"})
        static final class C01021 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<androidx.compose.ui.input.pointer.AwaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onExpandedChange;
            private /* synthetic */ java.lang.Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01021(kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.coroutines.Continuation<? super androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1.C01021> continuation) {
                super(2, continuation);
                this.$onExpandedChange = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object obj, kotlin.coroutines.Continuation<?> continuation) {
                androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1.C01021 c01021 = new androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1.C01021(this.$onExpandedChange, continuation);
                c01021.L$0 = obj;
                return c01021;
            }

            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope, kotlin.coroutines.Continuation<? super kotlin.Unit> continuation) {
                return ((androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1.C01021) create(awaitPointerEventScope, continuation)).invokeSuspend(kotlin.Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x0053  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object obj) {
                androidx.compose.ui.input.pointer.AwaitPointerEventScope awaitPointerEventScope;
                java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        awaitPointerEventScope = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                        kotlin.ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.ResultKt.throwOnFailure(obj);
                    }
                    if (((androidx.compose.ui.input.pointer.PointerInputChange) obj) != null) {
                        this.$onExpandedChange.invoke();
                    }
                    return kotlin.Unit.INSTANCE;
                }
                kotlin.ResultKt.throwOnFailure(obj);
                awaitPointerEventScope = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.L$0;
                this.L$0 = awaitPointerEventScope;
                this.label = 1;
                if (androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, androidx.compose.ui.input.pointer.PointerEventPass.Initial, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.L$0 = null;
                this.label = 2;
                obj = androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation(awaitPointerEventScope, androidx.compose.ui.input.pointer.PointerEventPass.Initial, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((androidx.compose.ui.input.pointer.PointerInputChange) obj) != null) {
                    this.$onExpandedChange.invoke();
                }
                return kotlin.Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            java.lang.Object coroutine_suspended = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                kotlin.ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture((androidx.compose.ui.input.pointer.PointerInputScope) this.L$0, new androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1.C01021(this.$onExpandedChange, null), this) == coroutine_suspended) {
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
    public static final androidx.compose.ui.Modifier expandable(androidx.compose.ui.Modifier modifier, final boolean z, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, final java.lang.String str, final java.lang.String str2) {
        return androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(modifier, function0, new androidx.compose.material3.ExposedDropdownMenu_androidKt.AnonymousClass1(function0, null)), false, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                invoke2(semanticsPropertyReceiver);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                androidx.compose.ui.semantics.SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, z ? str : str2);
                androidx.compose.ui.semantics.SemanticsPropertiesKt.m5139setRolekuIjeqM(semanticsPropertyReceiver, androidx.compose.ui.semantics.Role.INSTANCE.m5125getDropdownListo7Vup1c());
                final kotlin.jvm.functions.Function0<kotlin.Unit> function1 = function0;
                androidx.compose.ui.semantics.SemanticsPropertiesKt.onClick$default(semanticsPropertyReceiver, null, new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.ExposedDropdownMenu_androidKt.expandable.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Boolean invoke() {
                        function1.invoke();
                        return true;
                    }
                }, 1, null);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int calculateMaxHeight(androidx.compose.ui.geometry.Rect rect, androidx.compose.ui.geometry.Rect rect2, int i) {
        int iRoundToInt;
        if (rect2 == null) {
            return 0;
        }
        float f = i;
        float top = rect.getTop() + f;
        float bottom = rect.getBottom() - f;
        if (rect2.getTop() > rect.getBottom() || rect2.getBottom() < rect.getTop()) {
            iRoundToInt = kotlin.math.MathKt.roundToInt(bottom - top);
        } else {
            iRoundToInt = kotlin.math.MathKt.roundToInt(java.lang.Math.max(rect2.getTop() - top, bottom - rect2.getBottom()));
        }
        return java.lang.Math.max(iRoundToInt, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.geometry.Rect getWindowBounds(android.view.View view) {
        android.graphics.Rect rect = new android.graphics.Rect();
        view.getWindowVisibleDisplayFrame(rect);
        return androidx.compose.ui.graphics.RectHelper_androidKt.toComposeRect(rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.geometry.Rect getAnchorBounds(androidx.compose.ui.layout.LayoutCoordinates layoutCoordinates) {
        return layoutCoordinates == null ? androidx.compose.ui.geometry.Rect.INSTANCE.getZero() : androidx.compose.ui.geometry.RectKt.m3273Recttz77jQw(androidx.compose.ui.layout.LayoutCoordinatesKt.positionInWindow(layoutCoordinates), androidx.compose.ui.unit.IntSizeKt.m5975toSizeozmzZPI(layoutCoordinates.mo4751getSizeYbymL2g()));
    }
}
