package androidx.compose.material3;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\u0085\u0001\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\u0015\b\u0002\u0010 \u001a\u000f\u0012\u0004\u0012\u00020\u001d\u0018\u00010!¢\u0006\u0002\b\"2\u0015\b\u0002\u0010#\u001a\u000f\u0012\u0004\u0012\u00020\u001d\u0018\u00010!¢\u0006\u0002\b\"2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u00012\b\b\u0002\u0010)\u001a\u00020\u00012\u0011\u0010*\u001a\r\u0012\u0004\u0012\u00020\u001d0!¢\u0006\u0002\b\"H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001al\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/2\u001c\u00100\u001a\u0018\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020\u001d01¢\u0006\u0002\b\"¢\u0006\u0002\b32\u0006\u00104\u001a\u0002052\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u00108\u001a\u0002072\u0011\u00109\u001a\r\u0012\u0004\u0012\u00020\u001d0!¢\u0006\u0002\b\"H\u0007¢\u0006\u0002\u0010:\u001a&\u0010;\u001a\u0002052\b\b\u0002\u0010<\u001a\u0002072\b\b\u0002\u0010=\u001a\u0002072\b\b\u0002\u0010>\u001a\u00020?H\u0007\u001a+\u0010@\u001a\u0002052\b\b\u0002\u0010<\u001a\u0002072\b\b\u0002\u0010=\u001a\u0002072\b\b\u0002\u0010>\u001a\u00020?H\u0007¢\u0006\u0002\u0010A\u001a\u001a\u0010B\u001a\u00020\u001f*\u00020\u001f2\f\u0010C\u001a\b\u0012\u0004\u0012\u0002070DH\u0000\u001a\u001c\u0010E\u001a\u00020\u001f*\u00020\u001f2\u0006\u0010F\u001a\u0002072\u0006\u0010G\u001a\u000207H\u0003\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u0010\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u000b\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\f\u0010\r\"\u0010\u0010\u000e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u000f\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u0010\u0010\r\"\u0010\u0010\u0011\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u0012\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u0013\u0010\r\"\u0010\u0010\u0014\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0015\u001a\u00020\u0016X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0016X\u0080T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0018\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u0019\u0010\r\"\u0016\u0010\u001a\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u001b\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006H²\u0006\f\u0010I\u001a\u0004\u0018\u00010JX\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020LX\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u00020LX\u008a\u0084\u0002"}, d2 = {"ActionLabelBottomPadding", "Landroidx/compose/ui/unit/Dp;", "F", "ActionLabelMinHeight", "HeightFromSubheadToTextFirstLine", "HeightToSubheadFirstLine", "PlainTooltipContentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getPlainTooltipContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "PlainTooltipHorizontalPadding", "PlainTooltipMaxWidth", "getPlainTooltipMaxWidth", "()F", "PlainTooltipVerticalPadding", "RichTooltipHorizontalPadding", "getRichTooltipHorizontalPadding", "RichTooltipMaxWidth", "SpacingBetweenTooltipAndAnchor", "getSpacingBetweenTooltipAndAnchor", "TextBottomPadding", "TooltipFadeInDuration", "", "TooltipFadeOutDuration", "TooltipMinHeight", "getTooltipMinHeight", "TooltipMinWidth", "getTooltipMinWidth", "RichTooltip", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "action", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material3/RichTooltipColors;", "tonalElevation", "shadowElevation", "text", "RichTooltip-1tP8Re8", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/RichTooltipColors;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TooltipBox", "positionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "tooltip", "Lkotlin/Function1;", "Landroidx/compose/material3/CaretScope;", "Lkotlin/ExtensionFunctionType;", "state", "Landroidx/compose/material3/TooltipState;", "focusable", "", "enableUserInput", "content", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/TooltipState;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TooltipState", "initialIsVisible", "isPersistent", "mutatorMutex", "Landroidx/compose/foundation/MutatorMutex;", "rememberTooltipState", "(ZZLandroidx/compose/foundation/MutatorMutex;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TooltipState;", "animateTooltip", "transition", "Landroidx/compose/animation/core/Transition;", "textVerticalPadding", "subheadExists", "actionExists", "material3_release", "anchorBounds", "Landroidx/compose/ui/layout/LayoutCoordinates;", "scale", "", "alpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TooltipKt {
    private static final float ActionLabelBottomPadding;
    private static final float ActionLabelMinHeight;
    private static final float HeightFromSubheadToTextFirstLine;
    private static final float HeightToSubheadFirstLine;
    private static final androidx.compose.foundation.layout.PaddingValues PlainTooltipContentPadding;
    private static final float PlainTooltipHorizontalPadding;
    private static final float PlainTooltipVerticalPadding;
    private static final float RichTooltipHorizontalPadding;
    private static final float RichTooltipMaxWidth;
    private static final float SpacingBetweenTooltipAndAnchor;
    private static final float TextBottomPadding;
    public static final int TooltipFadeInDuration = 150;
    public static final int TooltipFadeOutDuration = 75;
    private static final float TooltipMinHeight;
    private static final float TooltipMinWidth = androidx.compose.ui.unit.Dp.m5795constructorimpl(40);
    private static final float PlainTooltipMaxWidth = androidx.compose.ui.unit.Dp.m5795constructorimpl(200);

    public static final androidx.compose.foundation.layout.PaddingValues getPlainTooltipContentPadding() {
        return PlainTooltipContentPadding;
    }

    public static final float getPlainTooltipMaxWidth() {
        return PlainTooltipMaxWidth;
    }

    public static final float getRichTooltipHorizontalPadding() {
        return RichTooltipHorizontalPadding;
    }

    public static final float getSpacingBetweenTooltipAndAnchor() {
        return SpacingBetweenTooltipAndAnchor;
    }

    public static final float getTooltipMinHeight() {
        return TooltipMinHeight;
    }

    public static final float getTooltipMinWidth() {
        return TooltipMinWidth;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0153  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0103  */
    /* JADX WARN: Code duplicated, block: B:97:0x0130  */
    public static final void TooltipBox(final androidx.compose.ui.window.PopupPositionProvider popupPositionProvider, final kotlin.jvm.functions.Function3<? super androidx.compose.material3.CaretScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, final androidx.compose.material3.TooltipState tooltipState, androidx.compose.ui.Modifier modifier, boolean z, boolean z2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        int i7;
        int i8;
        androidx.compose.ui.Modifier.Companion companion;
        boolean z5;
        boolean z6;
        java.lang.Object objRememberedValue;
        final androidx.compose.runtime.MutableState mutableState;
        java.lang.Object objRememberedValue2;
        final boolean z7;
        final boolean z8;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(1836749106);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(TooltipBox)P(4,6,5,3,2,1)120@5234L64,121@5343L33,122@5393L257,139@5846L310:Tooltip.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(popupPositionProvider) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(tooltipState) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    z3 = z;
                    if (composerStartRestartGroup.changed(z3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        z4 = z2;
                        if (composerStartRestartGroup.changed(z4)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((i2 & 64) != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function2)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i3 |= i8;
                    }
                    if ((599187 & i3) == 599186 || !composerStartRestartGroup.getSkipping()) {
                        if (i9 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z3;
                        }
                        if (i6 != 0) {
                            z6 = true;
                        } else {
                            z6 = z4;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                        }
                        final androidx.compose.animation.core.Transition transitionUpdateTransition = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                        composerStartRestartGroup.startReplaceableGroup(2029979988);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.startReplaceableGroup(2029980038);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                                @Override // androidx.compose.material3.CaretScope
                                public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier3, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                                    final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                    return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier3, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                            return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                        }
                                    });
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$1 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                                if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                    composer2.skipToGroupEnd();
                                    return;
                                }
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                                }
                                androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition);
                                kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                                androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$2 = tooltipKt$TooltipBox$scope$1$1;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                                function4.invoke(tooltipKt$TooltipBox$scope$1$2, composer2, 6);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                            }
                        }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                                if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                                    }
                                    androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                                    composer2.startReplaceableGroup(-1995831905);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                                    final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                    java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                    if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                                mutableState2.setValue(layoutCoordinates);
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue3);
                                    }
                                    composer2.endReplaceableGroup();
                                    androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                                    function4.invoke(composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = companion;
                        z7 = z5;
                        z8 = z6;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        z7 = z3;
                        z8 = z4;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier3 = modifier2;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.2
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
                                androidx.compose.material3.TooltipKt.TooltipBox(popupPositionProvider, function3, tooltipState, modifier3, z7, z8, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                z4 = z2;
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) == 599186) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                    }
                    final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition2 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                    composerStartRestartGroup.startReplaceableGroup(2029979988);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(2029980038);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            @Override // androidx.compose.material3.CaretScope
                            public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier4, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier4, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                        return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                    }
                                });
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$2 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                            }
                            androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition2);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                            androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$3 = tooltipKt$TooltipBox$scope$1$2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                            function4.invoke(tooltipKt$TooltipBox$scope$1$3, composer2, 6);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                                }
                                androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                                composer2.startReplaceableGroup(-1995831905);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                            mutableState2.setValue(layoutCoordinates);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                                function4.invoke(composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z7 = z5;
                    z8 = z6;
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                    }
                    final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition3 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                    composerStartRestartGroup.startReplaceableGroup(2029979988);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(2029980038);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            @Override // androidx.compose.material3.CaretScope
                            public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier4, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier4, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                        return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                    }
                                });
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$3 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                            }
                            androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition3);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                            androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$4 = tooltipKt$TooltipBox$scope$1$3;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                            function4.invoke(tooltipKt$TooltipBox$scope$1$4, composer2, 6);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                                }
                                androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                                composer2.startReplaceableGroup(-1995831905);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                            mutableState2.setValue(layoutCoordinates);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                                function4.invoke(composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z7 = z5;
                    z8 = z6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier4 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.2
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
                            androidx.compose.material3.TooltipKt.TooltipBox(popupPositionProvider, function3, tooltipState, modifier4, z7, z8, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            z3 = z;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) == 599186) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                    }
                    final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition4 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                    composerStartRestartGroup.startReplaceableGroup(2029979988);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(2029980038);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            @Override // androidx.compose.material3.CaretScope
                            public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier5, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier5, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                        return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                    }
                                });
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$4 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                            }
                            androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition4);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                            androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$5 = tooltipKt$TooltipBox$scope$1$4;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                            function4.invoke(tooltipKt$TooltipBox$scope$1$5, composer2, 6);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                                }
                                androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                                composer2.startReplaceableGroup(-1995831905);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                            mutableState2.setValue(layoutCoordinates);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                                function4.invoke(composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z7 = z5;
                    z8 = z6;
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                    }
                    final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition5 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                    composerStartRestartGroup.startReplaceableGroup(2029979988);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(2029980038);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            @Override // androidx.compose.material3.CaretScope
                            public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier5, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier5, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                        return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                    }
                                });
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$5 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                            }
                            androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition5);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                            androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$6 = tooltipKt$TooltipBox$scope$1$5;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                            function4.invoke(tooltipKt$TooltipBox$scope$1$6, composer2, 6);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                                }
                                androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                                composer2.startReplaceableGroup(-1995831905);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                            mutableState2.setValue(layoutCoordinates);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                                function4.invoke(composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z7 = z5;
                    z8 = z6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier5 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.2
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
                            androidx.compose.material3.TooltipKt.TooltipBox(popupPositionProvider, function3, tooltipState, modifier5, z7, z8, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z4 = z2;
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) == 599186) {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                }
                final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition6 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                composerStartRestartGroup.startReplaceableGroup(2029979988);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(2029980038);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        @Override // androidx.compose.material3.CaretScope
                        public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier6, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier6, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                    return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                }
                            });
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$6 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                        }
                        androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition6);
                        kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                        androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$7 = tooltipKt$TooltipBox$scope$1$6;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                        function4.invoke(tooltipKt$TooltipBox$scope$1$7, composer2, 6);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                            }
                            androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                            composer2.startReplaceableGroup(-1995831905);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                            if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                        mutableState2.setValue(layoutCoordinates);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                            function4.invoke(composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z7 = z5;
                z8 = z6;
            } else {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                }
                final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition7 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                composerStartRestartGroup.startReplaceableGroup(2029979988);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(2029980038);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        @Override // androidx.compose.material3.CaretScope
                        public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier6, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier6, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                    return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                }
                            });
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$7 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                        }
                        androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition7);
                        kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                        androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$8 = tooltipKt$TooltipBox$scope$1$7;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                        function4.invoke(tooltipKt$TooltipBox$scope$1$8, composer2, 6);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                            }
                            androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                            composer2.startReplaceableGroup(-1995831905);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                            if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                        mutableState2.setValue(layoutCoordinates);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                            function4.invoke(composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z7 = z5;
                z8 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier6 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.2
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
                        androidx.compose.material3.TooltipKt.TooltipBox(popupPositionProvider, function3, tooltipState, modifier6, z7, z8, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                z3 = z;
                if (composerStartRestartGroup.changed(z3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i2 & 64) != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i3 |= i8;
                }
                if ((599187 & i3) == 599186) {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                    }
                    final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition8 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                    composerStartRestartGroup.startReplaceableGroup(2029979988);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(2029980038);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            @Override // androidx.compose.material3.CaretScope
                            public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier7, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier7, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                        return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                    }
                                });
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$8 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                            }
                            androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition8);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                            androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$9 = tooltipKt$TooltipBox$scope$1$8;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                            function4.invoke(tooltipKt$TooltipBox$scope$1$9, composer2, 6);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                                }
                                androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                                composer2.startReplaceableGroup(-1995831905);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                            mutableState2.setValue(layoutCoordinates);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                                function4.invoke(composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z7 = z5;
                    z8 = z6;
                } else {
                    if (i9 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    if (i6 != 0) {
                        z6 = true;
                    } else {
                        z6 = z4;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                    }
                    final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition9 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                    composerStartRestartGroup.startReplaceableGroup(2029979988);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.startReplaceableGroup(2029980038);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                            @Override // androidx.compose.material3.CaretScope
                            public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier7, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier7, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                        return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                    }
                                });
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$9 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) == 2 && composer2.getSkipping()) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                            }
                            androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition9);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                            androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$10 = tooltipKt$TooltipBox$scope$1$9;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                            function4.invoke(tooltipKt$TooltipBox$scope$1$10, composer2, 6);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                        }
                    }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                            if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                                }
                                androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                                composer2.startReplaceableGroup(-1995831905);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                                final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                                java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                                if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                            mutableState2.setValue(layoutCoordinates);
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue3);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                                function4.invoke(composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = companion;
                    z7 = z5;
                    z8 = z6;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier7 = modifier2;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.2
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
                            androidx.compose.material3.TooltipKt.TooltipBox(popupPositionProvider, function3, tooltipState, modifier7, z7, z8, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z4 = z2;
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) == 599186) {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                }
                final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition10 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                composerStartRestartGroup.startReplaceableGroup(2029979988);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(2029980038);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        @Override // androidx.compose.material3.CaretScope
                        public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier8, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier8, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                    return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                }
                            });
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$10 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                        }
                        androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition10);
                        kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                        androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$11 = tooltipKt$TooltipBox$scope$1$10;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                        function4.invoke(tooltipKt$TooltipBox$scope$1$11, composer2, 6);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                            }
                            androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                            composer2.startReplaceableGroup(-1995831905);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                            if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                        mutableState2.setValue(layoutCoordinates);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                            function4.invoke(composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z7 = z5;
                z8 = z6;
            } else {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                }
                final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition11 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                composerStartRestartGroup.startReplaceableGroup(2029979988);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(2029980038);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        @Override // androidx.compose.material3.CaretScope
                        public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier8, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier8, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                    return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                }
                            });
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$11 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                        }
                        androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition11);
                        kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                        androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$12 = tooltipKt$TooltipBox$scope$1$11;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                        function4.invoke(tooltipKt$TooltipBox$scope$1$12, composer2, 6);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                            }
                            androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                            composer2.startReplaceableGroup(-1995831905);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                            if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                        mutableState2.setValue(layoutCoordinates);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                            function4.invoke(composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z7 = z5;
                z8 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier8 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.2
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
                        androidx.compose.material3.TooltipKt.TooltipBox(popupPositionProvider, function3, tooltipState, modifier8, z7, z8, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        z3 = z;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((i2 & 64) != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i3 |= i8;
            }
            if ((599187 & i3) == 599186) {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                }
                final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition12 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                composerStartRestartGroup.startReplaceableGroup(2029979988);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(2029980038);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        @Override // androidx.compose.material3.CaretScope
                        public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier9, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier9, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                    return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                }
                            });
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$12 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                        }
                        androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition12);
                        kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                        androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$13 = tooltipKt$TooltipBox$scope$1$12;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                        function4.invoke(tooltipKt$TooltipBox$scope$1$13, composer2, 6);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                            }
                            androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                            composer2.startReplaceableGroup(-1995831905);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                            if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                        mutableState2.setValue(layoutCoordinates);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                            function4.invoke(composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z7 = z5;
                z8 = z6;
            } else {
                if (i9 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z3;
                }
                if (i6 != 0) {
                    z6 = true;
                } else {
                    z6 = z4;
                }
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
                }
                final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition13 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
                composerStartRestartGroup.startReplaceableGroup(2029979988);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.startReplaceableGroup(2029980038);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                        @Override // androidx.compose.material3.CaretScope
                        public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier9, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier9, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                    return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                                }
                            });
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$13 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) == 2 && composer2.getSkipping()) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                        }
                        androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition13);
                        kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                        androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$14 = tooltipKt$TooltipBox$scope$1$13;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                        function4.invoke(tooltipKt$TooltipBox$scope$1$14, composer2, 6);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    }
                }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                        if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                            }
                            androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                            composer2.startReplaceableGroup(-1995831905);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                            final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                            java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                            if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                        mutableState2.setValue(layoutCoordinates);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                            function4.invoke(composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = companion;
                z7 = z5;
                z8 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier9 = modifier2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.2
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
                        androidx.compose.material3.TooltipKt.TooltipBox(popupPositionProvider, function3, tooltipState, modifier9, z7, z8, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        z4 = z2;
        if ((i2 & 64) != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function2)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i3 |= i8;
        }
        if ((599187 & i3) == 599186) {
            if (i9 != 0) {
                companion = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z3;
            }
            if (i6 != 0) {
                z6 = true;
            } else {
                z6 = z4;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
            }
            final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition14 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
            composerStartRestartGroup.startReplaceableGroup(2029979988);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(2029980038);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                    @Override // androidx.compose.material3.CaretScope
                    public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier10, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                        final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                        return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier10, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                            }
                        });
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$14 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                    if ((i10 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                    }
                    androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition14);
                    kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                    androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$15 = tooltipKt$TooltipBox$scope$1$14;
                    composer2.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                    function4.invoke(tooltipKt$TooltipBox$scope$1$15, composer2, 6);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                    if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                        }
                        androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                        composer2.startReplaceableGroup(-1995831905);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                        final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                        java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                        if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                    mutableState2.setValue(layoutCoordinates);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                        function4.invoke(composer2, 0);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
            z7 = z5;
            z8 = z6;
        } else {
            if (i9 != 0) {
                companion = androidx.compose.ui.Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i4 != 0) {
                z5 = true;
            } else {
                z5 = z3;
            }
            if (i6 != 0) {
                z6 = true;
            } else {
                z6 = z4;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1836749106, i3, -1, "androidx.compose.material3.TooltipBox (Tooltip.kt:118)");
            }
            final androidx.compose.animation.core.Transition<java.lang.Boolean> transitionUpdateTransition15 = androidx.compose.animation.core.TransitionKt.updateTransition((androidx.compose.animation.core.MutableTransitionState) tooltipState.getTransition(), "tooltip transition", composerStartRestartGroup, androidx.compose.animation.core.MutableTransitionState.$stable | 48, 0);
            composerStartRestartGroup.startReplaceableGroup(2029979988);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            mutableState = (androidx.compose.runtime.MutableState) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(2029980038);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):Tooltip.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new androidx.compose.material3.CaretScope() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1
                    @Override // androidx.compose.material3.CaretScope
                    public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier modifier10, final kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> function4) {
                        final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                        return androidx.compose.ui.draw.DrawModifierKt.drawWithCache(modifier10, new kotlin.jvm.functions.Function1<androidx.compose.ui.draw.CacheDrawScope, androidx.compose.ui.draw.DrawResult>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1$drawCaret$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final androidx.compose.ui.draw.DrawResult invoke(androidx.compose.ui.draw.CacheDrawScope cacheDrawScope) {
                                return function4.invoke(cacheDrawScope, androidx.compose.material3.TooltipKt.TooltipBox$lambda$1(mutableState2));
                            }
                        });
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$15 = (androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.material3.BasicTooltip_androidKt.BasicTooltipBox(popupPositionProvider, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -149611544, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C141@5928L60:Tooltip.kt#uh7d8r");
                    if ((i10 & 3) == 2 && composer2.getSkipping()) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-149611544, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:141)");
                    }
                    androidx.compose.ui.Modifier modifierAnimateTooltip = androidx.compose.material3.TooltipKt.animateTooltip(androidx.compose.ui.Modifier.INSTANCE, transitionUpdateTransition15);
                    kotlin.jvm.functions.Function3<androidx.compose.material3.CaretScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function3;
                    androidx.compose.material3.TooltipKt$TooltipBox$scope$1$1 tooltipKt$TooltipBox$scope$1$16 = tooltipKt$TooltipBox$scope$1$15;
                    composer2.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                    composer2.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierAnimateTooltip);
                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                    composer2.startReplaceableGroup(2058660585);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895606, "C141@5977L9:Tooltip.kt#uh7d8r");
                    function4.invoke(tooltipKt$TooltipBox$scope$1$16, composer2, 6);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceableGroup();
                    composer2.endNode();
                    composer2.endReplaceableGroup();
                    composer2.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
            }), tooltipState, companion, z5, z6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1130808188, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C133@5769L21,132@5711L123:Tooltip.kt#uh7d8r");
                    if ((i10 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1130808188, i10, -1, "androidx.compose.material3.TooltipBox.<anonymous> (Tooltip.kt:132)");
                        }
                        androidx.compose.ui.Modifier.Companion companion2 = androidx.compose.ui.Modifier.INSTANCE;
                        composer2.startReplaceableGroup(-1995831905);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):Tooltip.kt#9igjgp");
                        final androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState2 = mutableState;
                        java.lang.Object objRememberedValue3 = composer2.rememberedValue();
                        if (objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$TooltipBox$wrappedContent$1$1$1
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
                                    mutableState2.setValue(layoutCoordinates);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.ui.Modifier modifierOnGloballyPositioned = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(companion2, (kotlin.jvm.functions.Function1) objRememberedValue3);
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function4 = function2;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierOnGloballyPositioned);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -824895762, "C135@5815L9:Tooltip.kt#uh7d8r");
                        function4.invoke(composer2, 0);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            }), composerStartRestartGroup, (i3 & 14) | 1572912 | (i3 & 896) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
            z7 = z5;
            z8 = z6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier10 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt.TooltipBox.2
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
                    androidx.compose.material3.TooltipKt.TooltipBox(popupPositionProvider, function3, tooltipState, modifier10, z7, z8, function2, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.LayoutCoordinates TooltipBox$lambda$1(androidx.compose.runtime.MutableState<androidx.compose.ui.layout.LayoutCoordinates> mutableState) {
        return mutableState.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0131 A[PHI: r0 r4 r6 r11 r12 r13 r15
  0x0131: PHI (r0v23 androidx.compose.ui.Modifier) = (r0v12 androidx.compose.ui.Modifier), (r0v27 androidx.compose.ui.Modifier) binds: [B:124:0x016d, B:105:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r4v26 int) = (r4v20 int), (r4v28 int) binds: [B:124:0x016d, B:105:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r6v6 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>) = 
  (r6v3 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
  (r6v2 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
 binds: [B:124:0x016d, B:105:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r11v11 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>) = 
  (r11v3 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
  (r11v2 kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
 binds: [B:124:0x016d, B:105:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r12v15 androidx.compose.ui.graphics.Shape) = (r12v7 androidx.compose.ui.graphics.Shape), (r12v6 androidx.compose.ui.graphics.Shape) binds: [B:124:0x016d, B:105:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r13v9 androidx.compose.material3.RichTooltipColors) = (r13v3 androidx.compose.material3.RichTooltipColors), (r13v2 androidx.compose.material3.RichTooltipColors) binds: [B:124:0x016d, B:105:0x012f] A[DONT_GENERATE, DONT_INLINE]
  0x0131: PHI (r15v11 float) = (r15v4 float), (r15v3 float) binds: [B:124:0x016d, B:105:0x012f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:108:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:113:0x0145  */
    /* JADX WARN: Code duplicated, block: B:115:0x0148  */
    /* JADX WARN: Code duplicated, block: B:118:0x014e  */
    /* JADX WARN: Code duplicated, block: B:121:0x015b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0166  */
    /* JADX WARN: Code duplicated, block: B:125:0x016f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0180  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:94:0x0110  */
    /* JADX WARN: Code duplicated, block: B:96:0x011a  */
    /* JADX INFO: renamed from: RichTooltip-1tP8Re8, reason: not valid java name */
    public static final void m2333RichTooltip1tP8Re8(androidx.compose.ui.Modifier modifier, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.ui.graphics.Shape shape, androidx.compose.material3.RichTooltipColors richTooltipColors, float f, float f2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5;
        int i4;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function6;
        int i5;
        androidx.compose.ui.graphics.Shape richTooltipContainerShape;
        androidx.compose.material3.RichTooltipColors richTooltipColors2;
        int i6;
        float fM2836getContainerElevationD9Ej5fM;
        int i7;
        int i8;
        int i9;
        int i10;
        androidx.compose.ui.Modifier.Companion companion;
        final float fM2836getContainerElevationD9Ej5fM2;
        int i11;
        androidx.compose.ui.Modifier modifier2;
        final androidx.compose.material3.RichTooltipColors richTooltipColors3;
        final androidx.compose.ui.graphics.Shape shape2;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(1589779214);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(RichTooltip)P(2,6!1,4!1,7:c#ui.unit.Dp,3:c#ui.unit.Dp)230@9367L25,231@9442L19,236@9631L2169:Tooltip.kt#uh7d8r");
        int i12 = i2 & 1;
        if (i12 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 == 0) {
            if ((i & 48) == 0) {
                function5 = function2;
                i3 |= composerStartRestartGroup.changedInstance(function5) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function6 = function3;
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        richTooltipContainerShape = shape;
                        int i14 = composerStartRestartGroup.changed(richTooltipContainerShape) ? 2048 : 1024;
                        i3 |= i14;
                    } else {
                        richTooltipContainerShape = shape;
                    }
                    i3 |= i14;
                } else {
                    richTooltipContainerShape = shape;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        richTooltipColors2 = richTooltipColors;
                        int i15 = composerStartRestartGroup.changed(richTooltipColors2) ? 16384 : 8192;
                        i3 |= i15;
                    } else {
                        richTooltipColors2 = richTooltipColors;
                    }
                    i3 |= i15;
                } else {
                    richTooltipColors2 = richTooltipColors;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        fM2836getContainerElevationD9Ej5fM = f;
                        if (composerStartRestartGroup.changed(fM2836getContainerElevationD9Ej5fM)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(f2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                    if ((i2 & 128) != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i3 |= i10;
                    }
                    if ((4793491 & i3) == 4793490 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                            }
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                            }
                            companion = modifier;
                        } else {
                            if (i12 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i13 != 0) {
                                function5 = null;
                            }
                            if (i4 != 0) {
                                function6 = null;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                                richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                            }
                            if ((i2 & 16) != 0) {
                                richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                                i3 = (-57345) & i3;
                            }
                            if (i6 != 0) {
                                fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                            }
                            if (i8 != 0) {
                                fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                            }
                            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function8 = function6;
                            androidx.compose.ui.graphics.Shape shape3 = richTooltipContainerShape;
                            float f3 = fM2836getContainerElevationD9Ej5fM;
                            i11 = i3;
                            final androidx.compose.material3.RichTooltipColors richTooltipColors4 = richTooltipColors2;
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                            }
                            androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                            long containerColor = richTooltipColors4.getContainerColor();
                            androidx.compose.ui.Modifier modifier3 = companion;
                            androidx.compose.runtime.internal.ComposableLambda composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                                    if ((i16 & 3) != 2 || !composer2.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i16, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                                        }
                                        androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                                        androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                                        androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                                        androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function9 = function5;
                                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function10 = function8;
                                        androidx.compose.material3.RichTooltipColors richTooltipColors5 = richTooltipColors4;
                                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function11 = function4;
                                        composer2.startReplaceableGroup(-483455358);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                        androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                                        composer2.startReplaceableGroup(-1323940314);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                                        }
                                        composer2.startReusableNode();
                                        if (composer2.getInserting()) {
                                            composer2.createNode(constructor);
                                        } else {
                                            composer2.useNode();
                                        }
                                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                        }
                                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                        composer2.startReplaceableGroup(2058660585);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                        androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                                        composer2.startReplaceableGroup(-1216116120);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                                        if (function9 != null) {
                                            androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                            composer2.startReplaceableGroup(733328855);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                            composer2.startReplaceableGroup(-1323940314);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                                            }
                                            composer2.startReusableNode();
                                            if (composer2.getInserting()) {
                                                composer2.createNode(constructor2);
                                            } else {
                                                composer2.useNode();
                                            }
                                            androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                            }
                                            function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                            composer2.startReplaceableGroup(2058660585);
                                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors5.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function9, composer2, 0);
                                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                            composer2.endReplaceableGroup();
                                            composer2.endNode();
                                            composer2.endReplaceableGroup();
                                            composer2.endReplaceableGroup();
                                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                        }
                                        composer2.endReplaceableGroup();
                                        androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function9 != null, function10 != null);
                                        composer2.startReplaceableGroup(733328855);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                        composer2.startReplaceableGroup(-1323940314);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                                        }
                                        composer2.startReusableNode();
                                        if (composer2.getInserting()) {
                                            composer2.createNode(constructor3);
                                        } else {
                                            composer2.useNode();
                                        }
                                        androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                            composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                            composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                        }
                                        function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                        composer2.startReplaceableGroup(2058660585);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors5.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function11, composer2, 0);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                        composer2.endReplaceableGroup();
                                        composer2.endNode();
                                        composer2.endReplaceableGroup();
                                        composer2.endReplaceableGroup();
                                        composer2.startReplaceableGroup(-8196376);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                                        if (function10 != null) {
                                            androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                            composer2.startReplaceableGroup(733328855);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                            composer2.startReplaceableGroup(-1323940314);
                                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                            int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                                            }
                                            composer2.startReusableNode();
                                            if (composer2.getInserting()) {
                                                composer2.createNode(constructor4);
                                            } else {
                                                composer2.useNode();
                                            }
                                            androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                            if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                                composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                                composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                            }
                                            function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                            composer2.startReplaceableGroup(2058660585);
                                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors5.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function10, composer2, 0);
                                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                            composer2.endReplaceableGroup();
                                            composer2.endNode();
                                            composer2.endReplaceableGroup();
                                            composer2.endReplaceableGroup();
                                            kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                            kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                                        }
                                        composer2.endReplaceableGroup();
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                        composer2.endReplaceableGroup();
                                        composer2.endNode();
                                        composer2.endReplaceableGroup();
                                        composer2.endReplaceableGroup();
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            });
                            int i16 = i11 >> 3;
                            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default, shape3, containerColor, 0L, f3, fM2836getContainerElevationD9Ej5fM2, null, composableLambda, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i16) | (i16 & 458752), 72);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            modifier2 = modifier3;
                            fM2836getContainerElevationD9Ej5fM = f3;
                            richTooltipColors3 = richTooltipColors4;
                            shape2 = shape3;
                            function7 = function8;
                        }
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function9 = function6;
                        androidx.compose.ui.graphics.Shape shape4 = richTooltipContainerShape;
                        float f4 = fM2836getContainerElevationD9Ej5fM;
                        i11 = i3;
                        final androidx.compose.material3.RichTooltipColors richTooltipColors5 = richTooltipColors2;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                        }
                        androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default2 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                        long containerColor2 = richTooltipColors5.getContainerColor();
                        androidx.compose.ui.Modifier modifier4 = companion;
                        androidx.compose.runtime.internal.ComposableLambda composableLambda2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                                if ((i17 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i17, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                                    }
                                    androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                                    androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                                    androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                                    androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function10 = function5;
                                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function11 = function9;
                                    androidx.compose.material3.RichTooltipColors richTooltipColors6 = richTooltipColors5;
                                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function12 = function4;
                                    composer2.startReplaceableGroup(-483455358);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                    }
                                    function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                    androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                                    composer2.startReplaceableGroup(-1216116120);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                                    if (function10 != null) {
                                        androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                        composer2.startReplaceableGroup(733328855);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                        composer2.startReplaceableGroup(-1323940314);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                                        }
                                        composer2.startReusableNode();
                                        if (composer2.getInserting()) {
                                            composer2.createNode(constructor2);
                                        } else {
                                            composer2.useNode();
                                        }
                                        androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                            composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                            composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                        }
                                        function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                        composer2.startReplaceableGroup(2058660585);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors6.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function10, composer2, 0);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                        composer2.endReplaceableGroup();
                                        composer2.endNode();
                                        composer2.endReplaceableGroup();
                                        composer2.endReplaceableGroup();
                                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                    }
                                    composer2.endReplaceableGroup();
                                    androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function10 != null, function11 != null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor3);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                        composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                        composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                    }
                                    function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors6.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function12, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    composer2.startReplaceableGroup(-8196376);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                                    if (function11 != null) {
                                        androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                        composer2.startReplaceableGroup(733328855);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                        composer2.startReplaceableGroup(-1323940314);
                                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                        int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                                        }
                                        composer2.startReusableNode();
                                        if (composer2.getInserting()) {
                                            composer2.createNode(constructor4);
                                        } else {
                                            composer2.useNode();
                                        }
                                        androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                            composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                            composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                        }
                                        function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                        composer2.startReplaceableGroup(2058660585);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors6.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function11, composer2, 0);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                        composer2.endReplaceableGroup();
                                        composer2.endNode();
                                        composer2.endReplaceableGroup();
                                        composer2.endReplaceableGroup();
                                        kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                        kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                                    }
                                    composer2.endReplaceableGroup();
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        });
                        int i17 = i11 >> 3;
                        androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default2, shape4, containerColor2, 0L, f4, fM2836getContainerElevationD9Ej5fM2, null, composableLambda2, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i17) | (i17 & 458752), 72);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier2 = modifier4;
                        fM2836getContainerElevationD9Ej5fM = f4;
                        richTooltipColors3 = richTooltipColors5;
                        shape2 = shape4;
                        function7 = function9;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier2 = modifier;
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                        function7 = function6;
                        shape2 = richTooltipContainerShape;
                        richTooltipColors3 = richTooltipColors2;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier5 = modifier2;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function10 = function5;
                        final float f5 = fM2836getContainerElevationD9Ej5fM;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                                androidx.compose.material3.TooltipKt.m2333RichTooltip1tP8Re8(modifier5, function10, function7, shape2, richTooltipColors3, f5, fM2836getContainerElevationD9Ej5fM2, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                fM2836getContainerElevationD9Ej5fM = f;
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i2 & 128) != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i3 |= i10;
                }
                if ((4793491 & i3) == 4793490) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11 = function6;
                    androidx.compose.ui.graphics.Shape shape5 = richTooltipContainerShape;
                    float f6 = fM2836getContainerElevationD9Ej5fM;
                    i11 = i3;
                    final androidx.compose.material3.RichTooltipColors richTooltipColors6 = richTooltipColors2;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                    }
                    androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default3 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                    long containerColor3 = richTooltipColors6.getContainerColor();
                    androidx.compose.ui.Modifier modifier6 = companion;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i18) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                            if ((i18 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i18, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function12 = function5;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function13 = function11;
                                androidx.compose.material3.RichTooltipColors richTooltipColors7 = richTooltipColors6;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function14 = function4;
                                composer2.startReplaceableGroup(-483455358);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                                composer2.startReplaceableGroup(-1216116120);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                                if (function12 != null) {
                                    androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor2);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors7.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function12, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function12 != null, function13 != null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor3);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                    composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                    composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors7.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function14, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                composer2.startReplaceableGroup(-8196376);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                                if (function13 != null) {
                                    androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor4);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                        composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                        composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                    }
                                    function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors7.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function13, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    int i18 = i11 >> 3;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default3, shape5, containerColor3, 0L, f6, fM2836getContainerElevationD9Ej5fM2, null, composableLambda3, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i18) | (i18 & 458752), 72);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier6;
                    fM2836getContainerElevationD9Ej5fM = f6;
                    richTooltipColors3 = richTooltipColors6;
                    shape2 = shape5;
                    function7 = function11;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function12 = function6;
                    androidx.compose.ui.graphics.Shape shape6 = richTooltipContainerShape;
                    float f7 = fM2836getContainerElevationD9Ej5fM;
                    i11 = i3;
                    final androidx.compose.material3.RichTooltipColors richTooltipColors7 = richTooltipColors2;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                    }
                    androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default4 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                    long containerColor4 = richTooltipColors7.getContainerColor();
                    androidx.compose.ui.Modifier modifier7 = companion;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i19) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                            if ((i19 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i19, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function13 = function5;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function14 = function12;
                                androidx.compose.material3.RichTooltipColors richTooltipColors8 = richTooltipColors7;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function15 = function4;
                                composer2.startReplaceableGroup(-483455358);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                                composer2.startReplaceableGroup(-1216116120);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                                if (function13 != null) {
                                    androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor2);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors8.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function13, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function13 != null, function14 != null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor3);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                    composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                    composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors8.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function15, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                composer2.startReplaceableGroup(-8196376);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                                if (function14 != null) {
                                    androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor4);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                        composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                        composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                    }
                                    function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors8.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function14, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    int i19 = i11 >> 3;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default4, shape6, containerColor4, 0L, f7, fM2836getContainerElevationD9Ej5fM2, null, composableLambda4, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i19) | (i19 & 458752), 72);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier7;
                    fM2836getContainerElevationD9Ej5fM = f7;
                    richTooltipColors3 = richTooltipColors7;
                    shape2 = shape6;
                    function7 = function12;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier8 = modifier2;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function13 = function5;
                    final float f8 = fM2836getContainerElevationD9Ej5fM;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i110) {
                            androidx.compose.material3.TooltipKt.m2333RichTooltip1tP8Re8(modifier8, function13, function7, shape2, richTooltipColors3, f8, fM2836getContainerElevationD9Ej5fM2, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            function6 = function3;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    richTooltipContainerShape = shape;
                    if (composerStartRestartGroup.changed(richTooltipContainerShape)) {
                    }
                    i3 |= i14;
                } else {
                    richTooltipContainerShape = shape;
                }
                i3 |= i14;
            } else {
                richTooltipContainerShape = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    richTooltipColors2 = richTooltipColors;
                    if (composerStartRestartGroup.changed(richTooltipColors2)) {
                    }
                    i3 |= i15;
                } else {
                    richTooltipColors2 = richTooltipColors;
                }
                i3 |= i15;
            } else {
                richTooltipColors2 = richTooltipColors;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    fM2836getContainerElevationD9Ej5fM = f;
                    if (composerStartRestartGroup.changed(fM2836getContainerElevationD9Ej5fM)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i2 & 128) != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i3 |= i10;
                }
                if ((4793491 & i3) == 4793490) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function14 = function6;
                    androidx.compose.ui.graphics.Shape shape7 = richTooltipContainerShape;
                    float f9 = fM2836getContainerElevationD9Ej5fM;
                    i11 = i3;
                    final androidx.compose.material3.RichTooltipColors richTooltipColors8 = richTooltipColors2;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                    }
                    androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default5 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                    long containerColor5 = richTooltipColors8.getContainerColor();
                    androidx.compose.ui.Modifier modifier9 = companion;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda5 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i110) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                            if ((i110 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i110, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function15 = function5;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function16 = function14;
                                androidx.compose.material3.RichTooltipColors richTooltipColors9 = richTooltipColors8;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function17 = function4;
                                composer2.startReplaceableGroup(-483455358);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                                composer2.startReplaceableGroup(-1216116120);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                                if (function15 != null) {
                                    androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor2);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors9.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function15, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function15 != null, function16 != null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor3);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                    composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                    composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors9.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function17, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                composer2.startReplaceableGroup(-8196376);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                                if (function16 != null) {
                                    androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor4);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                        composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                        composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                    }
                                    function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors9.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function16, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    int i110 = i11 >> 3;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default5, shape7, containerColor5, 0L, f9, fM2836getContainerElevationD9Ej5fM2, null, composableLambda5, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i110) | (i110 & 458752), 72);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier9;
                    fM2836getContainerElevationD9Ej5fM = f9;
                    richTooltipColors3 = richTooltipColors8;
                    shape2 = shape7;
                    function7 = function14;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function15 = function6;
                    androidx.compose.ui.graphics.Shape shape8 = richTooltipContainerShape;
                    float f10 = fM2836getContainerElevationD9Ej5fM;
                    i11 = i3;
                    final androidx.compose.material3.RichTooltipColors richTooltipColors9 = richTooltipColors2;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                    }
                    androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default6 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                    long containerColor6 = richTooltipColors9.getContainerColor();
                    androidx.compose.ui.Modifier modifier10 = companion;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda6 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                            if ((i111 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i111, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function16 = function5;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function17 = function15;
                                androidx.compose.material3.RichTooltipColors richTooltipColors10 = richTooltipColors9;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function18 = function4;
                                composer2.startReplaceableGroup(-483455358);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                                composer2.startReplaceableGroup(-1216116120);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                                if (function16 != null) {
                                    androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor2);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors10.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function16, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function16 != null, function17 != null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor3);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                    composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                    composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors10.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function18, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                composer2.startReplaceableGroup(-8196376);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                                if (function17 != null) {
                                    androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor4);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                        composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                        composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                    }
                                    function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors10.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function17, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    int i111 = i11 >> 3;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default6, shape8, containerColor6, 0L, f10, fM2836getContainerElevationD9Ej5fM2, null, composableLambda6, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i111) | (i111 & 458752), 72);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier10;
                    fM2836getContainerElevationD9Ej5fM = f10;
                    richTooltipColors3 = richTooltipColors9;
                    shape2 = shape8;
                    function7 = function15;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier11 = modifier2;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function16 = function5;
                    final float f11 = fM2836getContainerElevationD9Ej5fM;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i112) {
                            androidx.compose.material3.TooltipKt.m2333RichTooltip1tP8Re8(modifier11, function16, function7, shape2, richTooltipColors3, f11, fM2836getContainerElevationD9Ej5fM2, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            fM2836getContainerElevationD9Ej5fM = f;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i2 & 128) != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i3 |= i10;
            }
            if ((4793491 & i3) == 4793490) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function17 = function6;
                androidx.compose.ui.graphics.Shape shape9 = richTooltipContainerShape;
                float f12 = fM2836getContainerElevationD9Ej5fM;
                i11 = i3;
                final androidx.compose.material3.RichTooltipColors richTooltipColors10 = richTooltipColors2;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                }
                androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default7 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                long containerColor7 = richTooltipColors10.getContainerColor();
                androidx.compose.ui.Modifier modifier12 = companion;
                androidx.compose.runtime.internal.ComposableLambda composableLambda7 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i112) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                        if ((i112 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i112, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                            androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function18 = function5;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function19 = function17;
                            androidx.compose.material3.RichTooltipColors richTooltipColors11 = richTooltipColors10;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function110 = function4;
                            composer2.startReplaceableGroup(-483455358);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                            composer2.startReplaceableGroup(-1216116120);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                            if (function18 != null) {
                                androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors11.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function18, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function18 != null, function19 != null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors11.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function110, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.startReplaceableGroup(-8196376);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                            if (function19 != null) {
                                androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor4);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                    composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                    composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                }
                                function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors11.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function19, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                int i112 = i11 >> 3;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default7, shape9, containerColor7, 0L, f12, fM2836getContainerElevationD9Ej5fM2, null, composableLambda7, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i112) | (i112 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier12;
                fM2836getContainerElevationD9Ej5fM = f12;
                richTooltipColors3 = richTooltipColors10;
                shape2 = shape9;
                function7 = function17;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function18 = function6;
                androidx.compose.ui.graphics.Shape shape10 = richTooltipContainerShape;
                float f13 = fM2836getContainerElevationD9Ej5fM;
                i11 = i3;
                final androidx.compose.material3.RichTooltipColors richTooltipColors11 = richTooltipColors2;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                }
                androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default8 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                long containerColor8 = richTooltipColors11.getContainerColor();
                androidx.compose.ui.Modifier modifier13 = companion;
                androidx.compose.runtime.internal.ComposableLambda composableLambda8 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i113) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                        if ((i113 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i113, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                            androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function19 = function5;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function110 = function18;
                            androidx.compose.material3.RichTooltipColors richTooltipColors12 = richTooltipColors11;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function111 = function4;
                            composer2.startReplaceableGroup(-483455358);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                            composer2.startReplaceableGroup(-1216116120);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                            if (function19 != null) {
                                androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors12.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function19, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function19 != null, function110 != null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors12.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function111, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.startReplaceableGroup(-8196376);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                            if (function110 != null) {
                                androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor4);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                    composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                    composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                }
                                function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors12.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function110, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                int i113 = i11 >> 3;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default8, shape10, containerColor8, 0L, f13, fM2836getContainerElevationD9Ej5fM2, null, composableLambda8, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i113) | (i113 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier13;
                fM2836getContainerElevationD9Ej5fM = f13;
                richTooltipColors3 = richTooltipColors11;
                shape2 = shape10;
                function7 = function18;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier14 = modifier2;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function19 = function5;
                final float f14 = fM2836getContainerElevationD9Ej5fM;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i114) {
                        androidx.compose.material3.TooltipKt.m2333RichTooltip1tP8Re8(modifier14, function19, function7, shape2, richTooltipColors3, f14, fM2836getContainerElevationD9Ej5fM2, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        function5 = function2;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function6 = function3;
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    richTooltipContainerShape = shape;
                    if (composerStartRestartGroup.changed(richTooltipContainerShape)) {
                    }
                    i3 |= i14;
                } else {
                    richTooltipContainerShape = shape;
                }
                i3 |= i14;
            } else {
                richTooltipContainerShape = shape;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    richTooltipColors2 = richTooltipColors;
                    if (composerStartRestartGroup.changed(richTooltipColors2)) {
                    }
                    i3 |= i15;
                } else {
                    richTooltipColors2 = richTooltipColors;
                }
                i3 |= i15;
            } else {
                richTooltipColors2 = richTooltipColors;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    fM2836getContainerElevationD9Ej5fM = f;
                    if (composerStartRestartGroup.changed(fM2836getContainerElevationD9Ej5fM)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(f2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
                if ((i2 & 128) != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i3 |= i10;
                }
                if ((4793491 & i3) == 4793490) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function110 = function6;
                    androidx.compose.ui.graphics.Shape shape11 = richTooltipContainerShape;
                    float f15 = fM2836getContainerElevationD9Ej5fM;
                    i11 = i3;
                    final androidx.compose.material3.RichTooltipColors richTooltipColors12 = richTooltipColors2;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                    }
                    androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default9 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                    long containerColor9 = richTooltipColors12.getContainerColor();
                    androidx.compose.ui.Modifier modifier15 = companion;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda9 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i114) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                            if ((i114 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i114, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function111 = function5;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function112 = function110;
                                androidx.compose.material3.RichTooltipColors richTooltipColors13 = richTooltipColors12;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function113 = function4;
                                composer2.startReplaceableGroup(-483455358);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                                composer2.startReplaceableGroup(-1216116120);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                                if (function111 != null) {
                                    androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor2);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors13.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function111, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function111 != null, function112 != null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor3);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                    composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                    composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors13.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function113, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                composer2.startReplaceableGroup(-8196376);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                                if (function112 != null) {
                                    androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor4);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                        composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                        composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                    }
                                    function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors13.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function112, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    int i114 = i11 >> 3;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default9, shape11, containerColor9, 0L, f15, fM2836getContainerElevationD9Ej5fM2, null, composableLambda9, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i114) | (i114 & 458752), 72);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier15;
                    fM2836getContainerElevationD9Ej5fM = f15;
                    richTooltipColors3 = richTooltipColors12;
                    shape2 = shape11;
                    function7 = function110;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) == 0) {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    } else {
                        if (i12 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i13 != 0) {
                            function5 = null;
                        }
                        if (i4 != 0) {
                            function6 = null;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                        }
                        if ((i2 & 16) != 0) {
                            richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                            i3 = (-57345) & i3;
                        }
                        if (i6 != 0) {
                            fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        }
                        if (i8 != 0) {
                            fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                        } else {
                            fM2836getContainerElevationD9Ej5fM2 = f2;
                        }
                    }
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111 = function6;
                    androidx.compose.ui.graphics.Shape shape12 = richTooltipContainerShape;
                    float f16 = fM2836getContainerElevationD9Ej5fM;
                    i11 = i3;
                    final androidx.compose.material3.RichTooltipColors richTooltipColors13 = richTooltipColors2;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                    }
                    androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default10 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                    long containerColor10 = richTooltipColors13.getContainerColor();
                    androidx.compose.ui.Modifier modifier16 = companion;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda10 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                            if ((i115 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i115, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                                }
                                androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                                androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                                androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function112 = function5;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function113 = function111;
                                androidx.compose.material3.RichTooltipColors richTooltipColors14 = richTooltipColors13;
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function114 = function4;
                                composer2.startReplaceableGroup(-483455358);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                                }
                                function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                                composer2.startReplaceableGroup(-1216116120);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                                if (function112 != null) {
                                    androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor2);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors14.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function112, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function112 != null, function113 != null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor3);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                    composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                    composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                                }
                                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors14.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function114, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                composer2.startReplaceableGroup(-8196376);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                                if (function113 != null) {
                                    androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                    if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                                    }
                                    composer2.startReusableNode();
                                    if (composer2.getInserting()) {
                                        composer2.createNode(constructor4);
                                    } else {
                                        composer2.useNode();
                                    }
                                    androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                        composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                        composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                    }
                                    function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors14.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function113, composer2, 0);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                    composer2.endReplaceableGroup();
                                    composer2.endNode();
                                    composer2.endReplaceableGroup();
                                    composer2.endReplaceableGroup();
                                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                    kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    int i115 = i11 >> 3;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default10, shape12, containerColor10, 0L, f16, fM2836getContainerElevationD9Ej5fM2, null, composableLambda10, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i115) | (i115 & 458752), 72);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier2 = modifier16;
                    fM2836getContainerElevationD9Ej5fM = f16;
                    richTooltipColors3 = richTooltipColors13;
                    shape2 = shape12;
                    function7 = function111;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier17 = modifier2;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function112 = function5;
                    final float f17 = fM2836getContainerElevationD9Ej5fM;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i116) {
                            androidx.compose.material3.TooltipKt.m2333RichTooltip1tP8Re8(modifier17, function112, function7, shape2, richTooltipColors3, f17, fM2836getContainerElevationD9Ej5fM2, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            fM2836getContainerElevationD9Ej5fM = f;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i2 & 128) != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i3 |= i10;
            }
            if ((4793491 & i3) == 4793490) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function113 = function6;
                androidx.compose.ui.graphics.Shape shape13 = richTooltipContainerShape;
                float f18 = fM2836getContainerElevationD9Ej5fM;
                i11 = i3;
                final androidx.compose.material3.RichTooltipColors richTooltipColors14 = richTooltipColors2;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                }
                androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default11 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                long containerColor11 = richTooltipColors14.getContainerColor();
                androidx.compose.ui.Modifier modifier18 = companion;
                androidx.compose.runtime.internal.ComposableLambda composableLambda11 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i116) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                        if ((i116 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i116, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                            androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function114 = function5;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function115 = function113;
                            androidx.compose.material3.RichTooltipColors richTooltipColors15 = richTooltipColors14;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function116 = function4;
                            composer2.startReplaceableGroup(-483455358);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                            composer2.startReplaceableGroup(-1216116120);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                            if (function114 != null) {
                                androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors15.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function114, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function114 != null, function115 != null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors15.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function116, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.startReplaceableGroup(-8196376);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                            if (function115 != null) {
                                androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor4);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                    composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                    composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                }
                                function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors15.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function115, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                int i116 = i11 >> 3;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default11, shape13, containerColor11, 0L, f18, fM2836getContainerElevationD9Ej5fM2, null, composableLambda11, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i116) | (i116 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier18;
                fM2836getContainerElevationD9Ej5fM = f18;
                richTooltipColors3 = richTooltipColors14;
                shape2 = shape13;
                function7 = function113;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function114 = function6;
                androidx.compose.ui.graphics.Shape shape14 = richTooltipContainerShape;
                float f19 = fM2836getContainerElevationD9Ej5fM;
                i11 = i3;
                final androidx.compose.material3.RichTooltipColors richTooltipColors15 = richTooltipColors2;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                }
                androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default12 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                long containerColor12 = richTooltipColors15.getContainerColor();
                androidx.compose.ui.Modifier modifier19 = companion;
                androidx.compose.runtime.internal.ComposableLambda composableLambda12 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                        if ((i117 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i117, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                            androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function115 = function5;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function116 = function114;
                            androidx.compose.material3.RichTooltipColors richTooltipColors16 = richTooltipColors15;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function117 = function4;
                            composer2.startReplaceableGroup(-483455358);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                            composer2.startReplaceableGroup(-1216116120);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                            if (function115 != null) {
                                androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors16.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function115, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function115 != null, function116 != null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors16.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function117, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.startReplaceableGroup(-8196376);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                            if (function116 != null) {
                                androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor4);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                    composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                    composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                }
                                function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors16.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function116, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                int i117 = i11 >> 3;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default12, shape14, containerColor12, 0L, f19, fM2836getContainerElevationD9Ej5fM2, null, composableLambda12, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i117) | (i117 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier19;
                fM2836getContainerElevationD9Ej5fM = f19;
                richTooltipColors3 = richTooltipColors15;
                shape2 = shape14;
                function7 = function114;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier110 = modifier2;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function115 = function5;
                final float f110 = fM2836getContainerElevationD9Ej5fM;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i118) {
                        androidx.compose.material3.TooltipKt.m2333RichTooltip1tP8Re8(modifier110, function115, function7, shape2, richTooltipColors3, f110, fM2836getContainerElevationD9Ej5fM2, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        function6 = function3;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                richTooltipContainerShape = shape;
                if (composerStartRestartGroup.changed(richTooltipContainerShape)) {
                }
                i3 |= i14;
            } else {
                richTooltipContainerShape = shape;
            }
            i3 |= i14;
        } else {
            richTooltipContainerShape = shape;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                richTooltipColors2 = richTooltipColors;
                if (composerStartRestartGroup.changed(richTooltipColors2)) {
                }
                i3 |= i15;
            } else {
                richTooltipColors2 = richTooltipColors;
            }
            i3 |= i15;
        } else {
            richTooltipColors2 = richTooltipColors;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                fM2836getContainerElevationD9Ej5fM = f;
                if (composerStartRestartGroup.changed(fM2836getContainerElevationD9Ej5fM)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(f2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
            if ((i2 & 128) != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i3 |= i10;
            }
            if ((4793491 & i3) == 4793490) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function116 = function6;
                androidx.compose.ui.graphics.Shape shape15 = richTooltipContainerShape;
                float f111 = fM2836getContainerElevationD9Ej5fM;
                i11 = i3;
                final androidx.compose.material3.RichTooltipColors richTooltipColors16 = richTooltipColors2;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                }
                androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default13 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                long containerColor13 = richTooltipColors16.getContainerColor();
                androidx.compose.ui.Modifier modifier111 = companion;
                androidx.compose.runtime.internal.ComposableLambda composableLambda13 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i118) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                        if ((i118 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i118, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                            androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function117 = function5;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function118 = function116;
                            androidx.compose.material3.RichTooltipColors richTooltipColors17 = richTooltipColors16;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function119 = function4;
                            composer2.startReplaceableGroup(-483455358);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                            composer2.startReplaceableGroup(-1216116120);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                            if (function117 != null) {
                                androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors17.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function117, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function117 != null, function118 != null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors17.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function119, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.startReplaceableGroup(-8196376);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                            if (function118 != null) {
                                androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor4);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                    composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                    composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                }
                                function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors17.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function118, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                int i118 = i11 >> 3;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default13, shape15, containerColor13, 0L, f111, fM2836getContainerElevationD9Ej5fM2, null, composableLambda13, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i118) | (i118 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier111;
                fM2836getContainerElevationD9Ej5fM = f111;
                richTooltipColors3 = richTooltipColors16;
                shape2 = shape15;
                function7 = function116;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0) {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                } else {
                    if (i12 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i13 != 0) {
                        function5 = null;
                    }
                    if (i4 != 0) {
                        function6 = null;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                    }
                    if ((i2 & 16) != 0) {
                        richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                        i3 = (-57345) & i3;
                    }
                    if (i6 != 0) {
                        fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    }
                    if (i8 != 0) {
                        fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                    } else {
                        fM2836getContainerElevationD9Ej5fM2 = f2;
                    }
                }
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function117 = function6;
                androidx.compose.ui.graphics.Shape shape16 = richTooltipContainerShape;
                float f112 = fM2836getContainerElevationD9Ej5fM;
                i11 = i3;
                final androidx.compose.material3.RichTooltipColors richTooltipColors17 = richTooltipColors2;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
                }
                androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default14 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
                long containerColor14 = richTooltipColors17.getContainerColor();
                androidx.compose.ui.Modifier modifier112 = companion;
                androidx.compose.runtime.internal.ComposableLambda composableLambda14 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                        if ((i119 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i119, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                            }
                            androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                            androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                            androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function118 = function5;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function119 = function117;
                            androidx.compose.material3.RichTooltipColors richTooltipColors18 = richTooltipColors17;
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function1110 = function4;
                            composer2.startReplaceableGroup(-483455358);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                            composer2.startReplaceableGroup(-1216116120);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                            if (function118 != null) {
                                androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor2);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors18.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function118, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function118 != null, function119 != null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor3);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                                composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                                composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                            }
                            function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors18.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function1110, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            composer2.startReplaceableGroup(-8196376);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                            if (function119 != null) {
                                androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                                if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                composer2.startReusableNode();
                                if (composer2.getInserting()) {
                                    composer2.createNode(constructor4);
                                } else {
                                    composer2.useNode();
                                }
                                androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                    composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                    composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                                }
                                function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors18.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function119, composer2, 0);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                                composer2.endReplaceableGroup();
                                composer2.endNode();
                                composer2.endReplaceableGroup();
                                composer2.endReplaceableGroup();
                                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                int i119 = i11 >> 3;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default14, shape16, containerColor14, 0L, f112, fM2836getContainerElevationD9Ej5fM2, null, composableLambda14, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i119) | (i119 & 458752), 72);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier2 = modifier112;
                fM2836getContainerElevationD9Ej5fM = f112;
                richTooltipColors3 = richTooltipColors17;
                shape2 = shape16;
                function7 = function117;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier113 = modifier2;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function118 = function5;
                final float f113 = fM2836getContainerElevationD9Ej5fM;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i1110) {
                        androidx.compose.material3.TooltipKt.m2333RichTooltip1tP8Re8(modifier113, function118, function7, shape2, richTooltipColors3, f113, fM2836getContainerElevationD9Ej5fM2, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        fM2836getContainerElevationD9Ej5fM = f;
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changed(f2)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i3 |= i9;
        }
        if ((i2 & 128) != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function4)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i3 |= i10;
        }
        if ((4793491 & i3) == 4793490) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i12 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i4 != 0) {
                    function6 = null;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                }
                if ((i2 & 16) != 0) {
                    richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                    i3 = (-57345) & i3;
                }
                if (i6 != 0) {
                    fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                }
                if (i8 != 0) {
                    fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                } else {
                    fM2836getContainerElevationD9Ej5fM2 = f2;
                }
            } else {
                if (i12 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i4 != 0) {
                    function6 = null;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                }
                if ((i2 & 16) != 0) {
                    richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                    i3 = (-57345) & i3;
                }
                if (i6 != 0) {
                    fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                }
                if (i8 != 0) {
                    fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                } else {
                    fM2836getContainerElevationD9Ej5fM2 = f2;
                }
            }
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function119 = function6;
            androidx.compose.ui.graphics.Shape shape17 = richTooltipContainerShape;
            float f114 = fM2836getContainerElevationD9Ej5fM;
            i11 = i3;
            final androidx.compose.material3.RichTooltipColors richTooltipColors18 = richTooltipColors2;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
            }
            androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default15 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
            long containerColor15 = richTooltipColors18.getContainerColor();
            androidx.compose.ui.Modifier modifier114 = companion;
            androidx.compose.runtime.internal.ComposableLambda composableLambda15 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i1110) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                    if ((i1110 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i1110, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                        }
                        androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                        androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                        androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                        androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function1110 = function5;
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function1111 = function119;
                        androidx.compose.material3.RichTooltipColors richTooltipColors19 = richTooltipColors18;
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function1112 = function4;
                        composer2.startReplaceableGroup(-483455358);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                        androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                        composer2.startReplaceableGroup(-1216116120);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                        if (function1110 != null) {
                            androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors19.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function1110, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function1110 != null, function1111 != null);
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                            composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors19.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function1112, composer2, 0);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.startReplaceableGroup(-8196376);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                        if (function1111 != null) {
                            androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor4);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            }
                            function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors19.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function1111, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                            kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            });
            int i1110 = i11 >> 3;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default15, shape17, containerColor15, 0L, f114, fM2836getContainerElevationD9Ej5fM2, null, composableLambda15, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i1110) | (i1110 & 458752), 72);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = modifier114;
            fM2836getContainerElevationD9Ej5fM = f114;
            richTooltipColors3 = richTooltipColors18;
            shape2 = shape17;
            function7 = function119;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i12 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i4 != 0) {
                    function6 = null;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                }
                if ((i2 & 16) != 0) {
                    richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                    i3 = (-57345) & i3;
                }
                if (i6 != 0) {
                    fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                }
                if (i8 != 0) {
                    fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                } else {
                    fM2836getContainerElevationD9Ej5fM2 = f2;
                }
            } else {
                if (i12 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i13 != 0) {
                    function5 = null;
                }
                if (i4 != 0) {
                    function6 = null;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    richTooltipContainerShape = androidx.compose.material3.TooltipDefaults.INSTANCE.getRichTooltipContainerShape(composerStartRestartGroup, 6);
                }
                if ((i2 & 16) != 0) {
                    richTooltipColors2 = androidx.compose.material3.TooltipDefaults.INSTANCE.richTooltipColors(composerStartRestartGroup, 6);
                    i3 = (-57345) & i3;
                }
                if (i6 != 0) {
                    fM2836getContainerElevationD9Ej5fM = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                }
                if (i8 != 0) {
                    fM2836getContainerElevationD9Ej5fM2 = androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.m2836getContainerElevationD9Ej5fM();
                } else {
                    fM2836getContainerElevationD9Ej5fM2 = f2;
                }
            }
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1110 = function6;
            androidx.compose.ui.graphics.Shape shape18 = richTooltipContainerShape;
            float f115 = fM2836getContainerElevationD9Ej5fM;
            i11 = i3;
            final androidx.compose.material3.RichTooltipColors richTooltipColors19 = richTooltipColors2;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1589779214, i11, -1, "androidx.compose.material3.RichTooltip (Tooltip.kt:235)");
            }
            androidx.compose.ui.Modifier modifierM679sizeInqDBjuR0$default16 = androidx.compose.foundation.layout.SizeKt.m679sizeInqDBjuR0$default(companion, TooltipMinWidth, TooltipMinHeight, RichTooltipMaxWidth, 0.0f, 8, null);
            long containerColor16 = richTooltipColors19.getContainerColor();
            androidx.compose.ui.Modifier modifier115 = companion;
            androidx.compose.runtime.internal.ComposableLambda composableLambda16 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 4342931, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$1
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i1111) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C249@10055L10,251@10172L10,253@10284L10,255@10352L1442:Tooltip.kt#uh7d8r");
                    if ((i1111 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(4342931, i1111, -1, "androidx.compose.material3.RichTooltip.<anonymous> (Tooltip.kt:248)");
                        }
                        androidx.compose.ui.text.TextStyle textStyleFromToken = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getActionLabelTextFont());
                        androidx.compose.ui.text.TextStyle textStyleFromToken2 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSubheadFont());
                        androidx.compose.ui.text.TextStyle textStyleFromToken3 = androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.RichTooltipTokens.INSTANCE.getSupportingTextFont());
                        androidx.compose.ui.Modifier modifierM628paddingVpY3zN4$default = androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.getRichTooltipHorizontalPadding(), 0.0f, 2, null);
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function1111 = function5;
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function1112 = function1110;
                        androidx.compose.material3.RichTooltipColors richTooltipColors110 = richTooltipColors19;
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function1113 = function4;
                        composer2.startReplaceableGroup(-483455358);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.INSTANCE.getStart(), composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM628paddingVpY3zN4$default);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyColumnMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                        androidx.compose.foundation.layout.ColumnScopeInstance columnScopeInstance = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1216116127, "C269@10905L349:Tooltip.kt#uh7d8r");
                        composer2.startReplaceableGroup(-1216116120);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*259@10496L382");
                        if (function1111 != null) {
                            androidx.compose.ui.Modifier modifierM510paddingFromBaselineVpY3zN4$default = androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.HeightToSubheadFirstLine, 0.0f, 2, null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM510paddingFromBaselineVpY3zN4$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor2);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137016375, "C262@10633L227:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors110.getTitleContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken2)}, function1111, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.ui.Modifier modifierTextVerticalPadding = androidx.compose.material3.TooltipKt.textVerticalPadding(androidx.compose.ui.Modifier.INSTANCE, function1111 != null, function1112 != null);
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierTextVerticalPadding);
                        if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor3);
                        } else {
                            composer2.useNode();
                        }
                        androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                            composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                            composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 1307460020, "C272@11029L211:Tooltip.kt#uh7d8r");
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors110.getContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken3)}, function1113, composer2, 0);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        composer2.startReplaceableGroup(-8196376);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "*279@11297L473");
                        if (function1112 != null) {
                            androidx.compose.ui.Modifier modifierM630paddingqDBjuR0$default = androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.SizeKt.m666requiredHeightInVpY3zN4$default(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.TooltipKt.ActionLabelMinHeight, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, androidx.compose.material3.TooltipKt.ActionLabelBottomPadding, 7, null);
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM630paddingqDBjuR0$default);
                            if (!(composer2.getApplier() instanceof androidx.compose.runtime.Applier)) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor4);
                            } else {
                                composer2.useNode();
                            }
                            androidx.compose.runtime.Composer composerM3004constructorimpl4 = androidx.compose.runtime.Updater.m3004constructorimpl(composer2);
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl4, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash4 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl4.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl4.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash4))) {
                                composerM3004constructorimpl4.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash4));
                                composerM3004constructorimpl4.apply(java.lang.Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
                            }
                            function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -137015488, "C284@11520L232:Tooltip.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider((androidx.compose.runtime.ProvidedValue<?>[]) new androidx.compose.runtime.ProvidedValue[]{androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(richTooltipColors110.getActionContentColor())), androidx.compose.material3.TextKt.getLocalTextStyle().provides(textStyleFromToken)}, function1112, composer2, 0);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceableGroup();
                            composer2.endNode();
                            composer2.endReplaceableGroup();
                            composer2.endReplaceableGroup();
                            kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                            kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceableGroup();
                        composer2.endNode();
                        composer2.endReplaceableGroup();
                        composer2.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            });
            int i1111 = i11 >> 3;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(modifierM679sizeInqDBjuR0$default16, shape18, containerColor16, 0L, f115, fM2836getContainerElevationD9Ej5fM2, null, composableLambda16, composerStartRestartGroup, ((i11 >> 6) & 112) | 12582912 | (57344 & i1111) | (i1111 & 458752), 72);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier2 = modifier115;
            fM2836getContainerElevationD9Ej5fM = f115;
            richTooltipColors3 = richTooltipColors19;
            shape2 = shape18;
            function7 = function1110;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier116 = modifier2;
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function1111 = function5;
            final float f116 = fM2836getContainerElevationD9Ej5fM;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$RichTooltip$2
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i1112) {
                    androidx.compose.material3.TooltipKt.m2333RichTooltip1tP8Re8(modifier116, function1111, function7, shape2, richTooltipColors3, f116, fM2836getContainerElevationD9Ej5fM2, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    public static final androidx.compose.material3.TooltipState rememberTooltipState(boolean z, boolean z2, androidx.compose.foundation.MutatorMutex mutatorMutex, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-1413230530);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberTooltipState)513@20571L232:Tooltip.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            mutatorMutex = androidx.compose.material3.BasicTooltipDefaults.INSTANCE.getGlobalMutatorMutex();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1413230530, i, -1, "androidx.compose.material3.rememberTooltipState (Tooltip.kt:513)");
        }
        composer.startReplaceableGroup(512858205);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Tooltip.kt#9igjgp");
        boolean z3 = ((((i & 112) ^ 48) > 32 && composer.changed(z2)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && composer.changed(mutatorMutex)) || (i & 384) == 256);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (z3 || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new androidx.compose.material3.TooltipStateImpl(z, z2, mutatorMutex);
            composer.updateRememberedValue(objRememberedValue);
        }
        androidx.compose.material3.TooltipStateImpl tooltipStateImpl = (androidx.compose.material3.TooltipStateImpl) objRememberedValue;
        composer.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return tooltipStateImpl;
    }

    public static /* synthetic */ androidx.compose.material3.TooltipState TooltipState$default(boolean z, boolean z2, androidx.compose.foundation.MutatorMutex mutatorMutex, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            mutatorMutex = androidx.compose.material3.BasicTooltipDefaults.INSTANCE.getGlobalMutatorMutex();
        }
        return TooltipState(z, z2, mutatorMutex);
    }

    public static final androidx.compose.material3.TooltipState TooltipState(boolean z, boolean z2, androidx.compose.foundation.MutatorMutex mutatorMutex) {
        return new androidx.compose.material3.TooltipStateImpl(z, z2, mutatorMutex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.Modifier textVerticalPadding(androidx.compose.ui.Modifier modifier, boolean z, boolean z2) {
        if (!z && !z2) {
            return androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(modifier, 0.0f, PlainTooltipVerticalPadding, 1, null);
        }
        return androidx.compose.foundation.layout.PaddingKt.m630paddingqDBjuR0$default(androidx.compose.foundation.layout.AlignmentLineKt.m510paddingFromBaselineVpY3zN4$default(modifier, HeightFromSubheadToTextFirstLine, 0.0f, 2, null), 0.0f, 0.0f, 0.0f, TextBottomPadding, 7, null);
    }

    public static final androidx.compose.ui.Modifier animateTooltip(androidx.compose.ui.Modifier modifier, final androidx.compose.animation.core.Transition<java.lang.Boolean> transition) {
        return androidx.compose.ui.ComposedModifierKt.composed(modifier, androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled() ? new kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit>() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.platform.InspectorInfo inspectorInfo) {
                invoke2(inspectorInfo);
                return kotlin.Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(androidx.compose.ui.platform.InspectorInfo inspectorInfo) {
                inspectorInfo.setName("animateTooltip");
                inspectorInfo.getProperties().set("transition", transition);
            }
        } : androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo(), new kotlin.jvm.functions.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.ui.Modifier>() { // from class: androidx.compose.material3.TooltipKt.animateTooltip.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier modifier2, androidx.compose.runtime.Composer composer, java.lang.Integer num) {
                return invoke(modifier2, composer, num.intValue());
            }

            public final androidx.compose.ui.Modifier invoke(androidx.compose.ui.Modifier modifier2, androidx.compose.runtime.Composer composer, int i) {
                composer.startReplaceableGroup(-1498516085);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C655@25162L583,674@25775L561:Tooltip.kt#uh7d8r");
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1498516085, i, -1, "androidx.compose.material3.animateTooltip.<anonymous> (Tooltip.kt:655)");
                }
                androidx.compose.animation.core.Transition<java.lang.Boolean> transition2 = transition;
                androidx.compose.material3.TooltipKt$animateTooltip$2$scale$2 tooltipKt$animateTooltip$2$scale$2 = new kotlin.jvm.functions.Function3<androidx.compose.animation.core.Transition.Segment<java.lang.Boolean>, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>>() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$2$scale$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<java.lang.Boolean> segment, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        return invoke(segment, composer2, num.intValue());
                    }

                    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<java.lang.Boolean> segment, androidx.compose.runtime.Composer composer2, int i2) {
                        androidx.compose.animation.core.TweenSpec tweenSpecTween$default;
                        composer2.startReplaceableGroup(386845748);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(386845748, i2, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:657)");
                        }
                        if (segment.isTransitioningTo(false, true)) {
                            tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, androidx.compose.animation.core.EasingKt.getLinearOutSlowInEasing(), 2, null);
                        } else {
                            tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(75, 0, androidx.compose.animation.core.EasingKt.getLinearOutSlowInEasing(), 2, null);
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        composer2.endReplaceableGroup();
                        return tweenSpecTween$default;
                    }
                };
                composer.startReplaceableGroup(-1338768149);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(animateFloat)P(2)1165@46369L78:Transition.kt#pdpnli");
                androidx.compose.animation.core.TwoWayConverter<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> vectorConverter = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
                composer.startReplaceableGroup(-142660079);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(animateValue)P(3,2)1082@42932L32,1083@42987L31,1084@43043L23,1086@43079L89:Transition.kt#pdpnli");
                boolean zBooleanValue = transition2.getCurrentState().booleanValue();
                composer.startReplaceableGroup(-1553362193);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C:Tooltip.kt#uh7d8r");
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:672)");
                }
                float f = zBooleanValue ? 1.0f : 0.8f;
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                composer.endReplaceableGroup();
                java.lang.Float fValueOf = java.lang.Float.valueOf(f);
                boolean zBooleanValue2 = transition2.getTargetState().booleanValue();
                composer.startReplaceableGroup(-1553362193);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C:Tooltip.kt#uh7d8r");
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1553362193, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:672)");
                }
                float f2 = zBooleanValue2 ? 1.0f : 0.8f;
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                composer.endReplaceableGroup();
                androidx.compose.runtime.State stateCreateTransitionAnimation = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(transition2, fValueOf, java.lang.Float.valueOf(f2), tooltipKt$animateTooltip$2$scale$2.invoke(transition2.getSegment(), composer, 0), vectorConverter, "tooltip transition: scaling", composer, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
                androidx.compose.animation.core.Transition<java.lang.Boolean> transition3 = transition;
                androidx.compose.material3.TooltipKt$animateTooltip$2$alpha$2 tooltipKt$animateTooltip$2$alpha$2 = new kotlin.jvm.functions.Function3<androidx.compose.animation.core.Transition.Segment<java.lang.Boolean>, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>>() { // from class: androidx.compose.material3.TooltipKt$animateTooltip$2$alpha$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<java.lang.Boolean> segment, androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        return invoke(segment, composer2, num.intValue());
                    }

                    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<java.lang.Boolean> segment, androidx.compose.runtime.Composer composer2, int i2) {
                        androidx.compose.animation.core.TweenSpec tweenSpecTween$default;
                        composer2.startReplaceableGroup(-281714272);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-281714272, i2, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:676)");
                        }
                        if (segment.isTransitioningTo(false, true)) {
                            tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null);
                        } else {
                            tweenSpecTween$default = androidx.compose.animation.core.AnimationSpecKt.tween$default(75, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null);
                        }
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        composer2.endReplaceableGroup();
                        return tweenSpecTween$default;
                    }
                };
                composer.startReplaceableGroup(-1338768149);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(animateFloat)P(2)1165@46369L78:Transition.kt#pdpnli");
                androidx.compose.animation.core.TwoWayConverter<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> vectorConverter2 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
                composer.startReplaceableGroup(-142660079);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(animateValue)P(3,2)1082@42932L32,1083@42987L31,1084@43043L23,1086@43079L89:Transition.kt#pdpnli");
                boolean zBooleanValue3 = transition3.getCurrentState().booleanValue();
                composer.startReplaceableGroup(2073045083);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C:Tooltip.kt#uh7d8r");
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:691)");
                }
                float f3 = zBooleanValue3 ? 1.0f : 0.0f;
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                composer.endReplaceableGroup();
                java.lang.Float fValueOf2 = java.lang.Float.valueOf(f3);
                boolean zBooleanValue4 = transition3.getTargetState().booleanValue();
                composer.startReplaceableGroup(2073045083);
                androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C:Tooltip.kt#uh7d8r");
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(2073045083, 0, -1, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:691)");
                }
                float f4 = zBooleanValue4 ? 1.0f : 0.0f;
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                composer.endReplaceableGroup();
                androidx.compose.runtime.State stateCreateTransitionAnimation2 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(transition3, fValueOf2, java.lang.Float.valueOf(f4), tooltipKt$animateTooltip$2$alpha$2.invoke(transition3.getSegment(), composer, 0), vectorConverter2, "tooltip transition: alpha", composer, androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE);
                composer.endReplaceableGroup();
                composer.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierM3635graphicsLayerAp8cVGQ$default = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m3635graphicsLayerAp8cVGQ$default(modifier2, invoke$lambda$1(stateCreateTransitionAnimation), invoke$lambda$1(stateCreateTransitionAnimation), invoke$lambda$3(stateCreateTransitionAnimation2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                composer.endReplaceableGroup();
                return modifierM3635graphicsLayerAp8cVGQ$default;
            }

            private static final float invoke$lambda$1(androidx.compose.runtime.State<java.lang.Float> state) {
                return state.getValue().floatValue();
            }

            private static final float invoke$lambda$3(androidx.compose.runtime.State<java.lang.Float> state) {
                return state.getValue().floatValue();
            }
        });
    }

    static {
        float f = 4;
        SpacingBetweenTooltipAndAnchor = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
        float f2 = 24;
        TooltipMinHeight = androidx.compose.ui.unit.Dp.m5795constructorimpl(f2);
        float fM5795constructorimpl = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
        PlainTooltipVerticalPadding = fM5795constructorimpl;
        float f3 = 8;
        float fM5795constructorimpl2 = androidx.compose.ui.unit.Dp.m5795constructorimpl(f3);
        PlainTooltipHorizontalPadding = fM5795constructorimpl2;
        PlainTooltipContentPadding = androidx.compose.foundation.layout.PaddingKt.m620PaddingValuesYgX7TsA(fM5795constructorimpl2, fM5795constructorimpl);
        RichTooltipMaxWidth = androidx.compose.ui.unit.Dp.m5795constructorimpl(320);
        float f4 = 16;
        RichTooltipHorizontalPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(f4);
        HeightToSubheadFirstLine = androidx.compose.ui.unit.Dp.m5795constructorimpl(28);
        HeightFromSubheadToTextFirstLine = androidx.compose.ui.unit.Dp.m5795constructorimpl(f2);
        TextBottomPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(f4);
        ActionLabelMinHeight = androidx.compose.ui.unit.Dp.m5795constructorimpl(36);
        ActionLabelBottomPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(f3);
    }
}
