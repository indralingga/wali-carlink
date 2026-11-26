package androidx.compose.material3;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001az\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2 \b\u0002\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001e¢\u0006\u0002\b ¢\u0006\u0002\b!2\b\b\u0002\u0010\"\u001a\u00020#2\u001c\u0010$\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00170\u001e¢\u0006\u0002\b ¢\u0006\u0002\b!H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a\u007f\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170+2\u0011\u0010,\u001a\r\u0012\u0004\u0012\u00020\u00170+¢\u0006\u0002\b 2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010-\u001a\u00020)2\u0015\b\u0002\u0010.\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010+¢\u0006\u0002\b 2\b\b\u0002\u0010/\u001a\u00020)2\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u000203H\u0007¢\u0006\u0002\u00104\u001aq\u00105\u001a\u00020\u00172\u0011\u00106\u001a\r\u0012\u0004\u0012\u00020\u00170+¢\u0006\u0002\b 2\u0011\u00107\u001a\r\u0012\u0004\u0012\u00020\u00170+¢\u0006\u0002\b 2\u0011\u0010,\u001a\r\u0012\u0004\u0012\u00020\u00170+¢\u0006\u0002\b 2\u0013\u0010.\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010+¢\u0006\u0002\b 2\u0006\u0010/\u001a\u00020)2\f\u00108\u001a\b\u0012\u0004\u0012\u0002090+H\u0003¢\u0006\u0002\u0010:\u001a8\u0010;\u001a\u00020<*\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010?2\u0006\u0010B\u001a\u00020CH\u0002ø\u0001\u0000¢\u0006\u0004\bD\u0010E\u001aP\u0010F\u001a\u00020<*\u00020=2\u0006\u0010G\u001a\u00020?2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010?2\u0006\u0010B\u001a\u00020C2\u0006\u0010/\u001a\u00020)2\u0006\u00108\u001a\u000209H\u0002ø\u0001\u0000¢\u0006\u0004\bH\u0010I\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0016\u0010\r\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u000f\"\u0016\u0010\u0010\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0011\u0010\u000f\"\u0016\u0010\u0012\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0013\u0010\u000f\"\u0016\u0010\u0014\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0015\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006J²\u0006\n\u0010K\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010L\u001a\u00020\u001bX\u008a\u0084\u0002"}, d2 = {"IconLayoutIdTag", "", "IndicatorHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "IndicatorLayoutIdTag", "IndicatorRippleLayoutIdTag", "IndicatorVerticalPaddingNoLabel", "IndicatorVerticalPaddingWithLabel", "ItemAnimationDurationMillis", "", "LabelLayoutIdTag", "NavigationRailHeaderPadding", "NavigationRailItemHeight", "getNavigationRailItemHeight", "()F", "NavigationRailItemVerticalPadding", "getNavigationRailItemVerticalPadding", "NavigationRailItemWidth", "getNavigationRailItemWidth", "NavigationRailVerticalPadding", "getNavigationRailVerticalPadding", "NavigationRail", "", "modifier", "Landroidx/compose/ui/Modifier;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "header", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "content", "NavigationRail-qi6gXK8", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NavigationRailItem", "selected", "", "onClick", "Lkotlin/Function0;", androidx.compose.material3.NavigationRailKt.IconLayoutIdTag, "enabled", androidx.compose.material3.NavigationRailKt.LabelLayoutIdTag, "alwaysShowLabel", "colors", "Landroidx/compose/material3/NavigationRailItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/NavigationRailItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "NavigationRailItemLayout", androidx.compose.material3.NavigationRailKt.IndicatorRippleLayoutIdTag, androidx.compose.material3.NavigationRailKt.IndicatorLayoutIdTag, "animationProgress", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "placeIcon", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "iconPlaceable", "Landroidx/compose/ui/layout/Placeable;", "indicatorRipplePlaceable", "indicatorPlaceable", androidx.car.app.CarContext.CONSTRAINT_SERVICE, "Landroidx/compose/ui/unit/Constraints;", "placeIcon-X9ElhV4", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "placeLabelAndIcon", "labelPlaceable", "placeLabelAndIcon-zUg2_y0", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JZF)Landroidx/compose/ui/layout/MeasureResult;", "material3_release", "iconColor", "textColor"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class NavigationRailKt {
    private static final java.lang.String IconLayoutIdTag = "icon";
    private static final float IndicatorHorizontalPadding;
    private static final java.lang.String IndicatorLayoutIdTag = "indicator";
    private static final java.lang.String IndicatorRippleLayoutIdTag = "indicatorRipple";
    private static final float IndicatorVerticalPaddingNoLabel;
    private static final float IndicatorVerticalPaddingWithLabel;
    private static final int ItemAnimationDurationMillis = 150;
    private static final java.lang.String LabelLayoutIdTag = "label";
    private static final float NavigationRailItemVerticalPadding;
    private static final float NavigationRailVerticalPadding;
    private static final float NavigationRailHeaderPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(8);
    private static final float NavigationRailItemWidth = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2700getContainerWidthD9Ej5fM();
    private static final float NavigationRailItemHeight = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2703getNoLabelActiveIndicatorHeightD9Ej5fM();

    public static final float getNavigationRailItemHeight() {
        return NavigationRailItemHeight;
    }

    public static final float getNavigationRailItemVerticalPadding() {
        return NavigationRailItemVerticalPadding;
    }

    public static final float getNavigationRailItemWidth() {
        return NavigationRailItemWidth;
    }

    public static final float getNavigationRailVerticalPadding() {
        return NavigationRailVerticalPadding;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0124  */
    /* JADX WARN: Code duplicated, block: B:105:0x0137  */
    /* JADX WARN: Code duplicated, block: B:108:0x0174  */
    /* JADX WARN: Code duplicated, block: B:112:0x017f  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f0 A[PHI: r2 r4 r5 r10 r12
  0x00f0: PHI (r2v7 androidx.compose.ui.Modifier) = (r2v3 androidx.compose.ui.Modifier), (r2v11 androidx.compose.ui.Modifier) binds: [B:101:0x0122, B:86:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x00f0: PHI (r4v20 int) = (r4v15 int), (r4v23 int) binds: [B:101:0x0122, B:86:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x00f0: PHI (r5v6 long) = (r5v3 long), (r5v2 long) binds: [B:101:0x0122, B:86:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x00f0: PHI (r10v11 long) = (r10v2 long), (r10v1 long) binds: [B:101:0x0122, B:86:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x00f0: PHI (r12v10 kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>) = 
  (r12v3 kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
  (r12v2 kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>)
 binds: [B:101:0x0122, B:86:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:94:0x0105  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e  */
    /* JADX INFO: renamed from: NavigationRail-qi6gXK8, reason: not valid java name */
    public static final void m1785NavigationRailqi6gXK8(androidx.compose.ui.Modifier modifier, long j, long j2, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.foundation.layout.WindowInsets windowInsets, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        androidx.compose.ui.Modifier modifier2;
        int i3;
        long containerColor;
        long jM1457contentColorForek8zF_U;
        kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5;
        androidx.compose.foundation.layout.WindowInsets windowInsets2;
        int i4;
        androidx.compose.ui.Modifier.Companion companion;
        final androidx.compose.foundation.layout.WindowInsets windowInsets3;
        final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function6;
        int i5;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(118552648);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavigationRail)P(4,0:c#ui.graphics.Color,2:c#ui.graphics.Color,3,5)106@4973L14,107@5015L31,109@5162L12,112@5232L748:NavigationRail.kt#uh7d8r");
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                containerColor = j;
                int i7 = composerStartRestartGroup.changed(containerColor) ? 32 : 16;
                i3 |= i7;
            } else {
                containerColor = j;
            }
            i3 |= i7;
        } else {
            containerColor = j;
        }
        if ((i & 384) == 0) {
            jM1457contentColorForek8zF_U = j2;
            i3 |= ((i2 & 4) == 0 && composerStartRestartGroup.changed(jM1457contentColorForek8zF_U)) ? 256 : 128;
        } else {
            jM1457contentColorForek8zF_U = j2;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                function5 = function3;
                i3 |= composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    windowInsets2 = windowInsets;
                    int i9 = composerStartRestartGroup.changed(windowInsets2) ? 16384 : 8192;
                    i3 |= i9;
                } else {
                    windowInsets2 = windowInsets;
                }
                i3 |= i9;
            } else {
                windowInsets2 = windowInsets;
            }
            if ((i2 & 32) != 0) {
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i3 |= i4;
            }
            if ((74899 & i3) == 74898 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) == 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    companion = modifier2;
                } else {
                    if (i6 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 2) != 0) {
                        containerColor = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        jM1457contentColorForek8zF_U = androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                        i3 &= -897;
                    }
                    if (i8 != 0) {
                        function5 = null;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        windowInsets3 = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                        function6 = function5;
                    }
                    long j3 = jM1457contentColorForek8zF_U;
                    i5 = i3;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(118552648, i5, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:111)");
                    }
                    int i10 = (i5 & 14) | 12582912;
                    int i11 = i5 << 3;
                    int i12 = i10 | (i11 & 896) | (i11 & 7168);
                    androidx.compose.foundation.layout.WindowInsets windowInsets4 = windowInsets3;
                    androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, null, containerColor, j3, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2092683357, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C117@5355L619:NavigationRail.kt#uh7d8r");
                            if ((i13 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-2092683357, i13, -1, "androidx.compose.material3.NavigationRail.<anonymous> (NavigationRail.kt:117)");
                                }
                                androidx.compose.ui.Modifier modifierSelectableGroup = androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(androidx.compose.foundation.layout.WindowInsetsPaddingKt.windowInsetsPadding(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(androidx.compose.ui.Modifier.INSTANCE, 0.0f, 1, null), windowInsets3), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2700getContainerWidthD9Ej5fM(), 0.0f, 2, null), 0.0f, androidx.compose.material3.NavigationRailKt.getNavigationRailVerticalPadding(), 1, null));
                                androidx.compose.ui.Alignment.Horizontal centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                                androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.material3.NavigationRailKt.getNavigationRailVerticalPadding());
                                kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function7 = function6;
                                kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function8 = function4;
                                composer2.startReplaceableGroup(-483455358);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(horizontalOrVerticalM535spacedBy0680j_4, centerHorizontally, composer2, 54);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierSelectableGroup);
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
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 716053806, "C131@5955L9:NavigationRail.kt#uh7d8r");
                                composer2.startReplaceableGroup(716053806);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "128@5851L8,129@5876L52");
                                if (function7 != null) {
                                    function7.invoke(columnScopeInstance, composer2, 6);
                                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.NavigationRailKt.NavigationRailHeaderPadding), composer2, 6);
                                }
                                composer2.endReplaceableGroup();
                                function8.invoke(columnScopeInstance, composer2, 6);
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
                    }), composerStartRestartGroup, i12, 114);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    windowInsets2 = windowInsets4;
                    jM1457contentColorForek8zF_U = j3;
                }
                function6 = function5;
                windowInsets3 = windowInsets2;
                long j4 = jM1457contentColorForek8zF_U;
                i5 = i3;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(118552648, i5, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:111)");
                }
                int i13 = (i5 & 14) | 12582912;
                int i14 = i5 << 3;
                int i15 = i13 | (i14 & 896) | (i14 & 7168);
                androidx.compose.foundation.layout.WindowInsets windowInsets5 = windowInsets3;
                androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, null, containerColor, j4, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2092683357, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C117@5355L619:NavigationRail.kt#uh7d8r");
                        if ((i16 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-2092683357, i16, -1, "androidx.compose.material3.NavigationRail.<anonymous> (NavigationRail.kt:117)");
                            }
                            androidx.compose.ui.Modifier modifierSelectableGroup = androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(androidx.compose.foundation.layout.WindowInsetsPaddingKt.windowInsetsPadding(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(androidx.compose.ui.Modifier.INSTANCE, 0.0f, 1, null), windowInsets3), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2700getContainerWidthD9Ej5fM(), 0.0f, 2, null), 0.0f, androidx.compose.material3.NavigationRailKt.getNavigationRailVerticalPadding(), 1, null));
                            androidx.compose.ui.Alignment.Horizontal centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                            androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.material3.NavigationRailKt.getNavigationRailVerticalPadding());
                            kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function7 = function6;
                            kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function8 = function4;
                            composer2.startReplaceableGroup(-483455358);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(horizontalOrVerticalM535spacedBy0680j_4, centerHorizontally, composer2, 54);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierSelectableGroup);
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
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 716053806, "C131@5955L9:NavigationRail.kt#uh7d8r");
                            composer2.startReplaceableGroup(716053806);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "128@5851L8,129@5876L52");
                            if (function7 != null) {
                                function7.invoke(columnScopeInstance, composer2, 6);
                                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.NavigationRailKt.NavigationRailHeaderPadding), composer2, 6);
                            }
                            composer2.endReplaceableGroup();
                            function8.invoke(columnScopeInstance, composer2, 6);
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
                }), composerStartRestartGroup, i15, 114);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                windowInsets2 = windowInsets5;
                jM1457contentColorForek8zF_U = j4;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                companion = modifier2;
                function6 = function5;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier3 = companion;
                final long j5 = containerColor;
                final long j6 = jM1457contentColorForek8zF_U;
                final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7 = function6;
                final androidx.compose.foundation.layout.WindowInsets windowInsets6 = windowInsets2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$2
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
                        androidx.compose.material3.NavigationRailKt.m1785NavigationRailqi6gXK8(modifier3, j5, j6, function7, windowInsets6, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        function5 = function3;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                windowInsets2 = windowInsets;
                if (composerStartRestartGroup.changed(windowInsets2)) {
                }
                i3 |= i9;
            } else {
                windowInsets2 = windowInsets;
            }
            i3 |= i9;
        } else {
            windowInsets2 = windowInsets;
        }
        if ((i2 & 32) != 0) {
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changedInstance(function4)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i3 |= i4;
        }
        if ((74899 & i3) == 74898) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    containerColor = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    jM1457contentColorForek8zF_U = androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                    i3 &= -897;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    windowInsets3 = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                    function6 = function5;
                } else {
                    function6 = function5;
                    windowInsets3 = windowInsets2;
                }
            } else {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    containerColor = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    jM1457contentColorForek8zF_U = androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                    i3 &= -897;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    windowInsets3 = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                    function6 = function5;
                } else {
                    function6 = function5;
                    windowInsets3 = windowInsets2;
                }
            }
            long j7 = jM1457contentColorForek8zF_U;
            i5 = i3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(118552648, i5, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:111)");
            }
            int i16 = (i5 & 14) | 12582912;
            int i17 = i5 << 3;
            int i18 = i16 | (i17 & 896) | (i17 & 7168);
            androidx.compose.foundation.layout.WindowInsets windowInsets7 = windowInsets3;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, null, containerColor, j7, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2092683357, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C117@5355L619:NavigationRail.kt#uh7d8r");
                    if ((i19 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-2092683357, i19, -1, "androidx.compose.material3.NavigationRail.<anonymous> (NavigationRail.kt:117)");
                        }
                        androidx.compose.ui.Modifier modifierSelectableGroup = androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(androidx.compose.foundation.layout.WindowInsetsPaddingKt.windowInsetsPadding(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(androidx.compose.ui.Modifier.INSTANCE, 0.0f, 1, null), windowInsets3), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2700getContainerWidthD9Ej5fM(), 0.0f, 2, null), 0.0f, androidx.compose.material3.NavigationRailKt.getNavigationRailVerticalPadding(), 1, null));
                        androidx.compose.ui.Alignment.Horizontal centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.material3.NavigationRailKt.getNavigationRailVerticalPadding());
                        kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function8 = function6;
                        kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function9 = function4;
                        composer2.startReplaceableGroup(-483455358);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(horizontalOrVerticalM535spacedBy0680j_4, centerHorizontally, composer2, 54);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierSelectableGroup);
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
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 716053806, "C131@5955L9:NavigationRail.kt#uh7d8r");
                        composer2.startReplaceableGroup(716053806);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "128@5851L8,129@5876L52");
                        if (function8 != null) {
                            function8.invoke(columnScopeInstance, composer2, 6);
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.NavigationRailKt.NavigationRailHeaderPadding), composer2, 6);
                        }
                        composer2.endReplaceableGroup();
                        function9.invoke(columnScopeInstance, composer2, 6);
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
            }), composerStartRestartGroup, i18, 114);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            windowInsets2 = windowInsets7;
            jM1457contentColorForek8zF_U = j7;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0) {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    containerColor = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    jM1457contentColorForek8zF_U = androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                    i3 &= -897;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    windowInsets3 = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                    function6 = function5;
                } else {
                    function6 = function5;
                    windowInsets3 = windowInsets2;
                }
            } else {
                if (i6 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 2) != 0) {
                    containerColor = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    jM1457contentColorForek8zF_U = androidx.compose.material3.ColorSchemeKt.m1457contentColorForek8zF_U(containerColor, composerStartRestartGroup, (i3 >> 3) & 14);
                    i3 &= -897;
                }
                if (i8 != 0) {
                    function5 = null;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    windowInsets3 = androidx.compose.material3.NavigationRailDefaults.INSTANCE.getWindowInsets(composerStartRestartGroup, 6);
                    function6 = function5;
                } else {
                    function6 = function5;
                    windowInsets3 = windowInsets2;
                }
            }
            long j8 = jM1457contentColorForek8zF_U;
            i5 = i3;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(118552648, i5, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:111)");
            }
            int i19 = (i5 & 14) | 12582912;
            int i110 = i5 << 3;
            int i111 = i19 | (i110 & 896) | (i110 & 7168);
            androidx.compose.foundation.layout.WindowInsets windowInsets8 = windowInsets3;
            androidx.compose.material3.SurfaceKt.m2042SurfaceT9BRK9s(companion, null, containerColor, j8, 0.0f, 0.0f, null, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -2092683357, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C117@5355L619:NavigationRail.kt#uh7d8r");
                    if ((i112 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-2092683357, i112, -1, "androidx.compose.material3.NavigationRail.<anonymous> (NavigationRail.kt:117)");
                        }
                        androidx.compose.ui.Modifier modifierSelectableGroup = androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(androidx.compose.foundation.layout.PaddingKt.m628paddingVpY3zN4$default(androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(androidx.compose.foundation.layout.WindowInsetsPaddingKt.windowInsetsPadding(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(androidx.compose.ui.Modifier.INSTANCE, 0.0f, 1, null), windowInsets3), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2700getContainerWidthD9Ej5fM(), 0.0f, 2, null), 0.0f, androidx.compose.material3.NavigationRailKt.getNavigationRailVerticalPadding(), 1, null));
                        androidx.compose.ui.Alignment.Horizontal centerHorizontally = androidx.compose.ui.Alignment.INSTANCE.getCenterHorizontally();
                        androidx.compose.foundation.layout.Arrangement.HorizontalOrVertical horizontalOrVerticalM535spacedBy0680j_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE.m535spacedBy0680j_4(androidx.compose.material3.NavigationRailKt.getNavigationRailVerticalPadding());
                        kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function8 = function6;
                        kotlin.jvm.functions.Function3<androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function9 = function4;
                        composer2.startReplaceableGroup(-483455358);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyColumnMeasurePolicy = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(horizontalOrVerticalM535spacedBy0680j_4, centerHorizontally, composer2, 54);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierSelectableGroup);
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
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 716053806, "C131@5955L9:NavigationRail.kt#uh7d8r");
                        composer2.startReplaceableGroup(716053806);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "128@5851L8,129@5876L52");
                        if (function8 != null) {
                            function8.invoke(columnScopeInstance, composer2, 6);
                            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.m661height3ABfNKs(androidx.compose.ui.Modifier.INSTANCE, androidx.compose.material3.NavigationRailKt.NavigationRailHeaderPadding), composer2, 6);
                        }
                        composer2.endReplaceableGroup();
                        function9.invoke(columnScopeInstance, composer2, 6);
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
            }), composerStartRestartGroup, i111, 114);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            windowInsets2 = windowInsets8;
            jM1457contentColorForek8zF_U = j8;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier4 = companion;
            final long j9 = containerColor;
            final long j10 = jM1457contentColorForek8zF_U;
            final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function8 = function6;
            final androidx.compose.foundation.layout.WindowInsets windowInsets9 = windowInsets2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRail$2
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
                    androidx.compose.material3.NavigationRailKt.m1785NavigationRailqi6gXK8(modifier4, j9, j10, function8, windowInsets9, function4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x012f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0139  */
    /* JADX WARN: Code duplicated, block: B:112:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x015b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0160  */
    /* JADX WARN: Code duplicated, block: B:116:0x0164  */
    /* JADX WARN: Code duplicated, block: B:117:0x0166  */
    /* JADX WARN: Code duplicated, block: B:119:0x016a  */
    /* JADX WARN: Code duplicated, block: B:120:0x016c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0170  */
    /* JADX WARN: Code duplicated, block: B:125:0x0175  */
    /* JADX WARN: Code duplicated, block: B:126:0x0181  */
    /* JADX WARN: Code duplicated, block: B:128:0x0185  */
    /* JADX WARN: Code duplicated, block: B:130:0x019a  */
    /* JADX WARN: Code duplicated, block: B:132:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:139:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:143:0x0262  */
    /* JADX WARN: Code duplicated, block: B:146:0x026e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0272  */
    /* JADX WARN: Code duplicated, block: B:150:0x0297  */
    /* JADX WARN: Code duplicated, block: B:152:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:155:0x02df  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:159:0x0361  */
    /* JADX WARN: Code duplicated, block: B:160:0x0363  */
    /* JADX WARN: Code duplicated, block: B:163:0x0370  */
    /* JADX WARN: Code duplicated, block: B:165:0x0378  */
    /* JADX WARN: Code duplicated, block: B:168:0x038c  */
    /* JADX WARN: Code duplicated, block: B:169:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:172:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:177:0x0438  */
    /* JADX WARN: Code duplicated, block: B:181:0x044c  */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:94:0x0108  */
    /* JADX WARN: Code duplicated, block: B:95:0x010b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void NavigationRailItem(final boolean z, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, androidx.compose.ui.Modifier modifier, boolean z2, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, boolean z3, androidx.compose.material3.NavigationRailItemColors navigationRailItemColors, androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z4;
        int i9;
        int i10;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource2;
        int i11;
        androidx.compose.ui.Modifier.Companion companion;
        boolean z5;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4;
        final androidx.compose.material3.NavigationRailItemColors navigationRailItemColorsColors;
        androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource3;
        androidx.compose.ui.Modifier modifier2;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5;
        boolean z6;
        int i12;
        final boolean z7;
        java.lang.Object objRememberedValue;
        androidx.compose.runtime.internal.ComposableLambda composableLambda;
        int i13;
        int currentCompositeKeyHash;
        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor;
        androidx.compose.runtime.Composer composerM3004constructorimpl;
        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash;
        float f;
        kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function6;
        final androidx.compose.runtime.State<java.lang.Float> stateAnimateFloatAsState;
        long jOffset;
        boolean z8;
        boolean zChanged;
        java.lang.Object objRememberedValue2;
        final androidx.compose.ui.graphics.Shape value;
        boolean zChanged2;
        java.lang.Object objRememberedValue3;
        final androidx.compose.ui.Modifier modifier3;
        final boolean z9;
        final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors2;
        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7;
        final boolean z10;
        final androidx.compose.foundation.interaction.MutableInteractionSource mutableInteractionSource4;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-1533971045);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavigationRailItem)P(8,7,3,6,2,5)172@7762L8,173@7822L39,196@8797L2874:NavigationRail.kt#uh7d8r");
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
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        int i14 = i2 & 8;
        if (i14 == 0) {
            if ((i & 3072) == 0) {
                i3 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(z2)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((196608 & i) == 0) {
                        if (composerStartRestartGroup.changedInstance(function3)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 64;
                    if (i8 != 0) {
                        i3 |= 1572864;
                        z4 = z3;
                    } else {
                        z4 = z3;
                        if ((i & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(z4)) {
                                i9 = 1048576;
                            } else {
                                i9 = 524288;
                            }
                            i3 |= i9;
                        }
                    }
                    if ((i & 12582912) != 0) {
                        i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                    }
                    i10 = i2 & 256;
                    if (i10 != 0) {
                        i3 |= 100663296;
                        mutableInteractionSource2 = mutableInteractionSource;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                                i11 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                            } else {
                                i11 = 33554432;
                            }
                            i3 |= i11;
                        }
                    }
                    if ((i3 & 38347923) == 38347922 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i14 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier;
                            }
                            if (i4 != 0) {
                                z5 = true;
                            } else {
                                z5 = z2;
                            }
                            if (i6 != 0) {
                                function4 = null;
                            } else {
                                function4 = function3;
                            }
                            if (i8 != 0) {
                                z4 = true;
                            }
                            if ((i2 & 128) != 0) {
                                navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                                i3 &= -29360129;
                            } else {
                                navigationRailItemColorsColors = navigationRailItemColors;
                            }
                            if (i10 != 0) {
                                composerStartRestartGroup.startReplaceableGroup(-1687813390);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                            } else {
                                mutableInteractionSource3 = mutableInteractionSource;
                            }
                            modifier2 = companion;
                            function5 = function4;
                            z6 = z4;
                            i12 = i3;
                            z7 = z5;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 128) != 0) {
                                i3 &= -29360129;
                            }
                            modifier2 = modifier;
                            function5 = function3;
                            navigationRailItemColorsColors = navigationRailItemColors;
                            mutableInteractionSource3 = mutableInteractionSource;
                            i12 = i3;
                            z6 = z4;
                            z7 = z2;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                        }
                        final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors3 = navigationRailItemColorsColors;
                        final boolean z11 = z7;
                        final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function8 = function5;
                        final boolean z12 = z6;
                        androidx.compose.runtime.internal.ComposableLambda composableLambda2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                                if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                                    }
                                    androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors3.iconColor$material3_release(z, z11, composer2, 0);
                                    androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function8 == null || !(z12 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            invoke2(semanticsPropertyReceiver);
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    });
                                    kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function9 = function2;
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                        composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                        composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                    }
                                    function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                    composer2.startReplaceableGroup(2058660585);
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function9, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                            private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                                return state.getValue().m3484unboximpl();
                            }
                        });
                        if (function5 != null) {
                            composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                                    if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                        }
                                        androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }

                                private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                                    return state.getValue().m3484unboximpl();
                                }
                            });
                        } else {
                            composableLambda = null;
                        }
                        androidx.compose.ui.Modifier modifier4 = modifier2;
                        androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier4, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                        float f2 = NavigationRailItemWidth;
                        androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default, f2, 0.0f, 2, null);
                        androidx.compose.ui.Alignment center = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                        composerStartRestartGroup.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        i13 = i12;
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center, true, composerStartRestartGroup, 54);
                        composerStartRestartGroup.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default);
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
                        if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                            composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                            composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                        }
                        function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                        composerStartRestartGroup.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.0f;
                        }
                        final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors4 = navigationRailItemColorsColors;
                        function6 = function5;
                        stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                        java.lang.Object objConsume = composerStartRestartGroup.consume(localDensity);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        androidx.compose.ui.unit.Density density = (androidx.compose.ui.unit.Density) objConsume;
                        jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density.mo371roundToPx0680j_4(f2) - density.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        composerStartRestartGroup.startReplaceableGroup(1104517079);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        if ((i13 & 234881024) == 67108864) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                        objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                        }
                        final androidx.compose.material3.MappedInteractionSource mappedInteractionSource = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                        composerStartRestartGroup.endReplaceableGroup();
                        if (function6 != null) {
                            composerStartRestartGroup.startReplaceableGroup(1104517249);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                            value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceableGroup();
                        } else {
                            composerStartRestartGroup.startReplaceableGroup(1104517326);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                            value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                            composerStartRestartGroup.endReplaceableGroup();
                        }
                        androidx.compose.runtime.internal.ComposableLambda composableLambda3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                                if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                                    }
                                    androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        });
                        androidx.compose.runtime.internal.ComposableLambda composableLambda4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                                invoke(composer2, num.intValue());
                                return kotlin.Unit.INSTANCE;
                            }

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                                if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                                    }
                                    androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                                    composer2.startReplaceableGroup(540475060);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                                    boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                                    final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                                    java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                                    if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                                invoke2(graphicsLayerScope);
                                                return kotlin.Unit.INSTANCE;
                                            }

                                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                                graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue4);
                                    }
                                    composer2.endReplaceableGroup();
                                    androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors4.getSelectedIndicatorColor(), value), composer2, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        });
                        composerStartRestartGroup.startReplaceableGroup(1104518640);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (zChanged2 || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final java.lang.Float invoke() {
                                    return stateAnimateFloatAsState.getValue();
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        NavigationRailItemLayout(composableLambda3, composableLambda4, composableLambda2, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endNode();
                        composerStartRestartGroup.endReplaceableGroup();
                        composerStartRestartGroup.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        modifier3 = modifier4;
                        z9 = z7;
                        navigationRailItemColors2 = navigationRailItemColors4;
                        function7 = function6;
                        z10 = z6;
                        mutableInteractionSource4 = mutableInteractionSource3;
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier;
                        z9 = z2;
                        function7 = function3;
                        mutableInteractionSource4 = mutableInteractionSource2;
                        z10 = z4;
                        navigationRailItemColors2 = navigationRailItemColors;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt.NavigationRailItem.3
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
                                androidx.compose.material3.NavigationRailKt.NavigationRailItem(z, function0, function2, modifier3, z9, function7, z10, navigationRailItemColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    z4 = z3;
                } else {
                    z4 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z4)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    i3 |= 100663296;
                    mutableInteractionSource2 = mutableInteractionSource;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                            i11 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i11 = 33554432;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    } else {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors5 = navigationRailItemColorsColors;
                    final boolean z13 = z7;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function9 = function5;
                    final boolean z14 = z6;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda5 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                                }
                                androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors5.iconColor$material3_release(z, z13, composer2, 0);
                                androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function9 == null || !(z14 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        invoke2(semanticsPropertyReceiver);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                });
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function10 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function10, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                    if (function5 != null) {
                        composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                                if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                    }
                                    androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }

                            private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                                return state.getValue().m3484unboximpl();
                            }
                        });
                    } else {
                        composableLambda = null;
                    }
                    androidx.compose.ui.Modifier modifier5 = modifier2;
                    androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default2 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier5, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                    float f3 = NavigationRailItemWidth;
                    androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default2 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default2, f3, 0.0f, 2, null);
                    androidx.compose.ui.Alignment center2 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    i13 = i12;
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center2, true, composerStartRestartGroup, 54);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default2);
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
                    if (composerM3004constructorimpl.getInserting()) {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors6 = navigationRailItemColorsColors;
                    function6 = function5;
                    stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume2 = composerStartRestartGroup.consume(localDensity2);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.ui.unit.Density density2 = (androidx.compose.ui.unit.Density) objConsume2;
                    jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density2.mo371roundToPx0680j_4(f3) - density2.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(1104517079);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    if ((i13 & 234881024) == 67108864) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.MappedInteractionSource mappedInteractionSource2 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function6 != null) {
                        composerStartRestartGroup.startReplaceableGroup(1104517249);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1104517326);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    androidx.compose.runtime.internal.ComposableLambda composableLambda6 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                                }
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource2, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    androidx.compose.runtime.internal.ComposableLambda composableLambda7 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                                }
                                androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                                composer2.startReplaceableGroup(540475060);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                                boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                                final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                                java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            invoke2(graphicsLayerScope);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors6.getSelectedIndicatorColor(), value), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    composerStartRestartGroup.startReplaceableGroup(1104518640);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    NavigationRailItemLayout(composableLambda6, composableLambda7, composableLambda5, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier5;
                    z9 = z7;
                    navigationRailItemColors2 = navigationRailItemColors6;
                    function7 = function6;
                    z10 = z6;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    } else {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors7 = navigationRailItemColorsColors;
                    final boolean z15 = z7;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function10 = function5;
                    final boolean z16 = z6;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda8 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                                }
                                androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors7.iconColor$material3_release(z, z15, composer2, 0);
                                androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function10 == null || !(z16 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        invoke2(semanticsPropertyReceiver);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                });
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function11 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function11, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                    if (function5 != null) {
                        composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                                if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                    }
                                    androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }

                            private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                                return state.getValue().m3484unboximpl();
                            }
                        });
                    } else {
                        composableLambda = null;
                    }
                    androidx.compose.ui.Modifier modifier6 = modifier2;
                    androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default3 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier6, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                    float f4 = NavigationRailItemWidth;
                    androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default3 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default3, f4, 0.0f, 2, null);
                    androidx.compose.ui.Alignment center3 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    i13 = i12;
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center3, true, composerStartRestartGroup, 54);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default3);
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
                    if (composerM3004constructorimpl.getInserting()) {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors8 = navigationRailItemColorsColors;
                    function6 = function5;
                    stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume3 = composerStartRestartGroup.consume(localDensity3);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.ui.unit.Density density3 = (androidx.compose.ui.unit.Density) objConsume3;
                    jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density3.mo371roundToPx0680j_4(f4) - density3.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(1104517079);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    if ((i13 & 234881024) == 67108864) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.MappedInteractionSource mappedInteractionSource3 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function6 != null) {
                        composerStartRestartGroup.startReplaceableGroup(1104517249);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1104517326);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    androidx.compose.runtime.internal.ComposableLambda composableLambda9 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                                }
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource3, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    androidx.compose.runtime.internal.ComposableLambda composableLambda10 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                                }
                                androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                                composer2.startReplaceableGroup(540475060);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                                boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                                final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                                java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            invoke2(graphicsLayerScope);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors8.getSelectedIndicatorColor(), value), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    composerStartRestartGroup.startReplaceableGroup(1104518640);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    NavigationRailItemLayout(composableLambda9, composableLambda10, composableLambda8, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier6;
                    z9 = z7;
                    navigationRailItemColors2 = navigationRailItemColors8;
                    function7 = function6;
                    z10 = z6;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt.NavigationRailItem.3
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
                            androidx.compose.material3.NavigationRailKt.NavigationRailItem(z, function0, function2, modifier3, z9, function7, z10, navigationRailItemColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 24576;
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    z4 = z3;
                } else {
                    z4 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z4)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    i3 |= 100663296;
                    mutableInteractionSource2 = mutableInteractionSource;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                            i11 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i11 = 33554432;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    } else {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors9 = navigationRailItemColorsColors;
                    final boolean z17 = z7;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11 = function5;
                    final boolean z18 = z6;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda11 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                                }
                                androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors9.iconColor$material3_release(z, z17, composer2, 0);
                                androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function11 == null || !(z18 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        invoke2(semanticsPropertyReceiver);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                });
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function12 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap4, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance4 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function12, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                    if (function5 != null) {
                        composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                                if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                    }
                                    androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }

                            private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                                return state.getValue().m3484unboximpl();
                            }
                        });
                    } else {
                        composableLambda = null;
                    }
                    androidx.compose.ui.Modifier modifier7 = modifier2;
                    androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default4 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier7, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                    float f5 = NavigationRailItemWidth;
                    androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default4 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default4, f5, 0.0f, 2, null);
                    androidx.compose.ui.Alignment center4 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    i13 = i12;
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center4, true, composerStartRestartGroup, 54);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf4 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default4);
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
                    if (composerM3004constructorimpl.getInserting()) {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf4.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance4 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors10 = navigationRailItemColorsColors;
                    function6 = function5;
                    stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume4 = composerStartRestartGroup.consume(localDensity4);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.ui.unit.Density density4 = (androidx.compose.ui.unit.Density) objConsume4;
                    jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density4.mo371roundToPx0680j_4(f5) - density4.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                    kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(1104517079);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    if ((i13 & 234881024) == 67108864) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.MappedInteractionSource mappedInteractionSource4 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function6 != null) {
                        composerStartRestartGroup.startReplaceableGroup(1104517249);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1104517326);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    androidx.compose.runtime.internal.ComposableLambda composableLambda12 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                                }
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource4, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    androidx.compose.runtime.internal.ComposableLambda composableLambda13 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                                }
                                androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                                composer2.startReplaceableGroup(540475060);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                                boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                                final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                                java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            invoke2(graphicsLayerScope);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors10.getSelectedIndicatorColor(), value), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    composerStartRestartGroup.startReplaceableGroup(1104518640);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    NavigationRailItemLayout(composableLambda12, composableLambda13, composableLambda11, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier7;
                    z9 = z7;
                    navigationRailItemColors2 = navigationRailItemColors10;
                    function7 = function6;
                    z10 = z6;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    } else {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors11 = navigationRailItemColorsColors;
                    final boolean z19 = z7;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function12 = function5;
                    final boolean z110 = z6;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda14 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                                }
                                androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors11.iconColor$material3_release(z, z19, composer2, 0);
                                androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function12 == null || !(z110 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        invoke2(semanticsPropertyReceiver);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                });
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function13 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf5 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy5, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap5, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf5.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance5 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function13, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                    if (function5 != null) {
                        composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                                if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                    }
                                    androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }

                            private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                                return state.getValue().m3484unboximpl();
                            }
                        });
                    } else {
                        composableLambda = null;
                    }
                    androidx.compose.ui.Modifier modifier8 = modifier2;
                    androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default5 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier8, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                    float f6 = NavigationRailItemWidth;
                    androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default5 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default5, f6, 0.0f, 2, null);
                    androidx.compose.ui.Alignment center5 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    i13 = i12;
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center5, true, composerStartRestartGroup, 54);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf5 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default5);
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
                    if (composerM3004constructorimpl.getInserting()) {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf5.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance5 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors12 = navigationRailItemColorsColors;
                    function6 = function5;
                    stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity5 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume5 = composerStartRestartGroup.consume(localDensity5);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.ui.unit.Density density5 = (androidx.compose.ui.unit.Density) objConsume5;
                    jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density5.mo371roundToPx0680j_4(f6) - density5.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                    kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(1104517079);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    if ((i13 & 234881024) == 67108864) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.MappedInteractionSource mappedInteractionSource5 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function6 != null) {
                        composerStartRestartGroup.startReplaceableGroup(1104517249);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1104517326);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    androidx.compose.runtime.internal.ComposableLambda composableLambda15 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                                }
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource5, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    androidx.compose.runtime.internal.ComposableLambda composableLambda16 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                                }
                                androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                                composer2.startReplaceableGroup(540475060);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                                boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                                final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                                java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            invoke2(graphicsLayerScope);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors12.getSelectedIndicatorColor(), value), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    composerStartRestartGroup.startReplaceableGroup(1104518640);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    NavigationRailItemLayout(composableLambda15, composableLambda16, composableLambda14, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier8;
                    z9 = z7;
                    navigationRailItemColors2 = navigationRailItemColors12;
                    function7 = function6;
                    z10 = z6;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt.NavigationRailItem.3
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
                            androidx.compose.material3.NavigationRailKt.NavigationRailItem(z, function0, function2, modifier3, z9, function7, z10, navigationRailItemColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                i3 |= 100663296;
                mutableInteractionSource2 = mutableInteractionSource;
            } else {
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i11 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 38347923) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors13 = navigationRailItemColorsColors;
                final boolean z111 = z7;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function13 = function5;
                final boolean z112 = z6;
                androidx.compose.runtime.internal.ComposableLambda composableLambda17 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                            }
                            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors13.iconColor$material3_release(z, z111, composer2, 0);
                            androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function13 == null || !(z112 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return kotlin.Unit.INSTANCE;
                                }
                            });
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function14 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf6 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy6, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap6, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf6.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance6 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function14, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                    private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                        return state.getValue().m3484unboximpl();
                    }
                });
                if (function5 != null) {
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                }
                                androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                } else {
                    composableLambda = null;
                }
                androidx.compose.ui.Modifier modifier9 = modifier2;
                androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default6 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier9, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                float f7 = NavigationRailItemWidth;
                androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default6 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default6, f7, 0.0f, 2, null);
                androidx.compose.ui.Alignment center6 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                i13 = i12;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy6 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center6, true, composerStartRestartGroup, 54);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf6 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default6);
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
                if (composerM3004constructorimpl.getInserting()) {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf6.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance6 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors14 = navigationRailItemColorsColors;
                function6 = function5;
                stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume6 = composerStartRestartGroup.consume(localDensity6);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.ui.unit.Density density6 = (androidx.compose.ui.unit.Density) objConsume6;
                jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density6.mo371roundToPx0680j_4(f7) - density6.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                kotlin.Unit unit6 = kotlin.Unit.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(1104517079);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                if ((i13 & 234881024) == 67108864) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.MappedInteractionSource mappedInteractionSource6 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                if (function6 != null) {
                    composerStartRestartGroup.startReplaceableGroup(1104517249);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1104517326);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                androidx.compose.runtime.internal.ComposableLambda composableLambda18 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource6, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                androidx.compose.runtime.internal.ComposableLambda composableLambda19 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                            }
                            androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                            composer2.startReplaceableGroup(540475060);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                            boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                            final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                            java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        invoke2(graphicsLayerScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors14.getSelectedIndicatorColor(), value), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                composerStartRestartGroup.startReplaceableGroup(1104518640);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                NavigationRailItemLayout(composableLambda18, composableLambda19, composableLambda17, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier9;
                z9 = z7;
                navigationRailItemColors2 = navigationRailItemColors14;
                function7 = function6;
                z10 = z6;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors15 = navigationRailItemColorsColors;
                final boolean z113 = z7;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function14 = function5;
                final boolean z114 = z6;
                androidx.compose.runtime.internal.ComposableLambda composableLambda110 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                            }
                            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors15.iconColor$material3_release(z, z113, composer2, 0);
                            androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function14 == null || !(z114 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return kotlin.Unit.INSTANCE;
                                }
                            });
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function15 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf7 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy7, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap7, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf7.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance7 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function15, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                    private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                        return state.getValue().m3484unboximpl();
                    }
                });
                if (function5 != null) {
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                }
                                androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                } else {
                    composableLambda = null;
                }
                androidx.compose.ui.Modifier modifier10 = modifier2;
                androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default7 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier10, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                float f8 = NavigationRailItemWidth;
                androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default7 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default7, f8, 0.0f, 2, null);
                androidx.compose.ui.Alignment center7 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                i13 = i12;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center7, true, composerStartRestartGroup, 54);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf7 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default7);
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
                if (composerM3004constructorimpl.getInserting()) {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf7.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance7 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors16 = navigationRailItemColorsColors;
                function6 = function5;
                stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume7 = composerStartRestartGroup.consume(localDensity7);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.ui.unit.Density density7 = (androidx.compose.ui.unit.Density) objConsume7;
                jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density7.mo371roundToPx0680j_4(f8) - density7.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                kotlin.Unit unit7 = kotlin.Unit.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(1104517079);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                if ((i13 & 234881024) == 67108864) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.MappedInteractionSource mappedInteractionSource7 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                if (function6 != null) {
                    composerStartRestartGroup.startReplaceableGroup(1104517249);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1104517326);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                androidx.compose.runtime.internal.ComposableLambda composableLambda111 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource7, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                androidx.compose.runtime.internal.ComposableLambda composableLambda112 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                            }
                            androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                            composer2.startReplaceableGroup(540475060);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                            boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                            final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                            java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        invoke2(graphicsLayerScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors16.getSelectedIndicatorColor(), value), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                composerStartRestartGroup.startReplaceableGroup(1104518640);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                NavigationRailItemLayout(composableLambda111, composableLambda112, composableLambda110, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier10;
                z9 = z7;
                navigationRailItemColors2 = navigationRailItemColors16;
                function7 = function6;
                z10 = z6;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt.NavigationRailItem.3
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
                        androidx.compose.material3.NavigationRailKt.NavigationRailItem(z, function0, function2, modifier3, z9, function7, z10, navigationRailItemColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(z2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    z4 = z3;
                } else {
                    z4 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z4)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                if ((i & 12582912) != 0) {
                    i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
                }
                i10 = i2 & 256;
                if (i10 != 0) {
                    i3 |= 100663296;
                    mutableInteractionSource2 = mutableInteractionSource;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                            i11 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        } else {
                            i11 = 33554432;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 38347923) == 38347922) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    } else {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors17 = navigationRailItemColorsColors;
                    final boolean z115 = z7;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function15 = function5;
                    final boolean z116 = z6;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda113 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                                }
                                androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors17.iconColor$material3_release(z, z115, composer2, 0);
                                androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function15 == null || !(z116 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        invoke2(semanticsPropertyReceiver);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                });
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function16 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf8 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy8, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap8, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf8.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance8 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function16, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                    if (function5 != null) {
                        composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                                if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                    }
                                    androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }

                            private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                                return state.getValue().m3484unboximpl();
                            }
                        });
                    } else {
                        composableLambda = null;
                    }
                    androidx.compose.ui.Modifier modifier11 = modifier2;
                    androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default8 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier11, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                    float f9 = NavigationRailItemWidth;
                    androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default8 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default8, f9, 0.0f, 2, null);
                    androidx.compose.ui.Alignment center8 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    i13 = i12;
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center8, true, composerStartRestartGroup, 54);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf8 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default8);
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
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy8, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap8, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3004constructorimpl.getInserting()) {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf8.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance8 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors18 = navigationRailItemColorsColors;
                    function6 = function5;
                    stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume8 = composerStartRestartGroup.consume(localDensity8);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.ui.unit.Density density8 = (androidx.compose.ui.unit.Density) objConsume8;
                    jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density8.mo371roundToPx0680j_4(f9) - density8.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                    kotlin.Unit unit8 = kotlin.Unit.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(1104517079);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    if ((i13 & 234881024) == 67108864) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.MappedInteractionSource mappedInteractionSource8 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function6 != null) {
                        composerStartRestartGroup.startReplaceableGroup(1104517249);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1104517326);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    androidx.compose.runtime.internal.ComposableLambda composableLambda114 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                                }
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource8, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    androidx.compose.runtime.internal.ComposableLambda composableLambda115 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                                }
                                androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                                composer2.startReplaceableGroup(540475060);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                                boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                                final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                                java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            invoke2(graphicsLayerScope);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors18.getSelectedIndicatorColor(), value), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    composerStartRestartGroup.startReplaceableGroup(1104518640);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    NavigationRailItemLayout(composableLambda114, composableLambda115, composableLambda113, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier11;
                    z9 = z7;
                    navigationRailItemColors2 = navigationRailItemColors18;
                    function7 = function6;
                    z10 = z6;
                    mutableInteractionSource4 = mutableInteractionSource3;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    } else {
                        if (i14 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier;
                        }
                        if (i4 != 0) {
                            z5 = true;
                        } else {
                            z5 = z2;
                        }
                        if (i6 != 0) {
                            function4 = null;
                        } else {
                            function4 = function3;
                        }
                        if (i8 != 0) {
                            z4 = true;
                        }
                        if ((i2 & 128) != 0) {
                            navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                            i3 &= -29360129;
                        } else {
                            navigationRailItemColorsColors = navigationRailItemColors;
                        }
                        if (i10 != 0) {
                            composerStartRestartGroup.startReplaceableGroup(-1687813390);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource;
                        }
                        modifier2 = companion;
                        function5 = function4;
                        z6 = z4;
                        i12 = i3;
                        z7 = z5;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors19 = navigationRailItemColorsColors;
                    final boolean z117 = z7;
                    final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function16 = function5;
                    final boolean z118 = z6;
                    androidx.compose.runtime.internal.ComposableLambda composableLambda116 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                                }
                                androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors19.iconColor$material3_release(z, z117, composer2, 0);
                                androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function16 == null || !(z118 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        invoke2(semanticsPropertyReceiver);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                });
                                kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function17 = function2;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap9 = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf9 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy9, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap9, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                    composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                    composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                                }
                                function3ModifierMaterializerOf9.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                                composer2.startReplaceableGroup(2058660585);
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance9 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function17, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                    if (function5 != null) {
                        composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                                if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                    }
                                    androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }

                            private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                                return state.getValue().m3484unboximpl();
                            }
                        });
                    } else {
                        composableLambda = null;
                    }
                    androidx.compose.ui.Modifier modifier12 = modifier2;
                    androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default9 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier12, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                    float f10 = NavigationRailItemWidth;
                    androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default9 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default9, f10, 0.0f, 2, null);
                    androidx.compose.ui.Alignment center9 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                    composerStartRestartGroup.startReplaceableGroup(733328855);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    i13 = i12;
                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center9, true, composerStartRestartGroup, 54);
                    composerStartRestartGroup.startReplaceableGroup(-1323940314);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                    currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf9 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default9);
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
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy9, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap9, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (composerM3004constructorimpl.getInserting()) {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    } else {
                        composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                        composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf9.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                    composerStartRestartGroup.startReplaceableGroup(2058660585);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance9 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors110 = navigationRailItemColorsColors;
                    function6 = function5;
                    stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                    androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity9 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    java.lang.Object objConsume9 = composerStartRestartGroup.consume(localDensity9);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.ui.unit.Density density9 = (androidx.compose.ui.unit.Density) objConsume9;
                    jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density9.mo371roundToPx0680j_4(f10) - density9.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                    kotlin.Unit unit9 = kotlin.Unit.INSTANCE;
                    composerStartRestartGroup.startReplaceableGroup(1104517079);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    if ((i13 & 234881024) == 67108864) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    } else {
                        objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    final androidx.compose.material3.MappedInteractionSource mappedInteractionSource9 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                    composerStartRestartGroup.endReplaceableGroup();
                    if (function6 != null) {
                        composerStartRestartGroup.startReplaceableGroup(1104517249);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    } else {
                        composerStartRestartGroup.startReplaceableGroup(1104517326);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                        value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                        composerStartRestartGroup.endReplaceableGroup();
                    }
                    androidx.compose.runtime.internal.ComposableLambda composableLambda117 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                                }
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource9, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    androidx.compose.runtime.internal.ComposableLambda composableLambda118 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                            invoke(composer2, num.intValue());
                            return kotlin.Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                                }
                                androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                                composer2.startReplaceableGroup(540475060);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                                boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                                final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                                java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                                if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            invoke2(graphicsLayerScope);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                            graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue4);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors110.getSelectedIndicatorColor(), value), composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    });
                    composerStartRestartGroup.startReplaceableGroup(1104518640);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (zChanged2) {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    } else {
                        objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Float invoke() {
                                return stateAnimateFloatAsState.getValue();
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    NavigationRailItemLayout(composableLambda117, composableLambda118, composableLambda116, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceableGroup();
                    composerStartRestartGroup.endReplaceableGroup();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier12;
                    z9 = z7;
                    navigationRailItemColors2 = navigationRailItemColors110;
                    function7 = function6;
                    z10 = z6;
                    mutableInteractionSource4 = mutableInteractionSource3;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt.NavigationRailItem.3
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
                            androidx.compose.material3.NavigationRailKt.NavigationRailItem(z, function0, function2, modifier3, z9, function7, z10, navigationRailItemColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                i3 |= 100663296;
                mutableInteractionSource2 = mutableInteractionSource;
            } else {
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i11 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 38347923) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors111 = navigationRailItemColorsColors;
                final boolean z119 = z7;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function17 = function5;
                final boolean z1110 = z6;
                androidx.compose.runtime.internal.ComposableLambda composableLambda119 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                            }
                            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors111.iconColor$material3_release(z, z119, composer2, 0);
                            androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function17 == null || !(z1110 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return kotlin.Unit.INSTANCE;
                                }
                            });
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function18 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap10 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf10 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy10, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap10, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf10.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance10 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function18, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                    private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                        return state.getValue().m3484unboximpl();
                    }
                });
                if (function5 != null) {
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                }
                                androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                } else {
                    composableLambda = null;
                }
                androidx.compose.ui.Modifier modifier13 = modifier2;
                androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default10 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier13, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                float f11 = NavigationRailItemWidth;
                androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default10 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default10, f11, 0.0f, 2, null);
                androidx.compose.ui.Alignment center10 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                i13 = i12;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center10, true, composerStartRestartGroup, 54);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf10 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default10);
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
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy10, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap10, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3004constructorimpl.getInserting()) {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf10.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance10 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors112 = navigationRailItemColorsColors;
                function6 = function5;
                stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity10 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume10 = composerStartRestartGroup.consume(localDensity10);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.ui.unit.Density density10 = (androidx.compose.ui.unit.Density) objConsume10;
                jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density10.mo371roundToPx0680j_4(f11) - density10.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                kotlin.Unit unit10 = kotlin.Unit.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(1104517079);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                if ((i13 & 234881024) == 67108864) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.MappedInteractionSource mappedInteractionSource10 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                if (function6 != null) {
                    composerStartRestartGroup.startReplaceableGroup(1104517249);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1104517326);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                androidx.compose.runtime.internal.ComposableLambda composableLambda1110 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource10, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                androidx.compose.runtime.internal.ComposableLambda composableLambda1111 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                            }
                            androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                            composer2.startReplaceableGroup(540475060);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                            boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                            final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                            java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        invoke2(graphicsLayerScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors112.getSelectedIndicatorColor(), value), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                composerStartRestartGroup.startReplaceableGroup(1104518640);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                NavigationRailItemLayout(composableLambda1110, composableLambda1111, composableLambda119, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier13;
                z9 = z7;
                navigationRailItemColors2 = navigationRailItemColors112;
                function7 = function6;
                z10 = z6;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors113 = navigationRailItemColorsColors;
                final boolean z1111 = z7;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function18 = function5;
                final boolean z1112 = z6;
                androidx.compose.runtime.internal.ComposableLambda composableLambda1112 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                            }
                            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors113.iconColor$material3_release(z, z1111, composer2, 0);
                            androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function18 == null || !(z1112 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return kotlin.Unit.INSTANCE;
                                }
                            });
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function19 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy11 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap11 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf11 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy11, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap11, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf11.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance11 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function19, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                    private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                        return state.getValue().m3484unboximpl();
                    }
                });
                if (function5 != null) {
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                }
                                androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                } else {
                    composableLambda = null;
                }
                androidx.compose.ui.Modifier modifier14 = modifier2;
                androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default11 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier14, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                float f12 = NavigationRailItemWidth;
                androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default11 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default11, f12, 0.0f, 2, null);
                androidx.compose.ui.Alignment center11 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                i13 = i12;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy11 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center11, true, composerStartRestartGroup, 54);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf11 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default11);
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
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy11, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap11, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3004constructorimpl.getInserting()) {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf11.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance11 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors114 = navigationRailItemColorsColors;
                function6 = function5;
                stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity11 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume11 = composerStartRestartGroup.consume(localDensity11);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.ui.unit.Density density11 = (androidx.compose.ui.unit.Density) objConsume11;
                jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density11.mo371roundToPx0680j_4(f12) - density11.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                kotlin.Unit unit11 = kotlin.Unit.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(1104517079);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                if ((i13 & 234881024) == 67108864) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.MappedInteractionSource mappedInteractionSource11 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                if (function6 != null) {
                    composerStartRestartGroup.startReplaceableGroup(1104517249);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1104517326);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                androidx.compose.runtime.internal.ComposableLambda composableLambda1113 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource11, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                androidx.compose.runtime.internal.ComposableLambda composableLambda1114 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                            }
                            androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                            composer2.startReplaceableGroup(540475060);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                            boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                            final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                            java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        invoke2(graphicsLayerScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors114.getSelectedIndicatorColor(), value), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                composerStartRestartGroup.startReplaceableGroup(1104518640);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                NavigationRailItemLayout(composableLambda1113, composableLambda1114, composableLambda1112, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier14;
                z9 = z7;
                navigationRailItemColors2 = navigationRailItemColors114;
                function7 = function6;
                z10 = z6;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt.NavigationRailItem.3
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
                        androidx.compose.material3.NavigationRailKt.NavigationRailItem(z, function0, function2, modifier3, z9, function7, z10, navigationRailItemColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 24576;
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                z4 = z3;
            } else {
                z4 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z4)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            if ((i & 12582912) != 0) {
                i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
            }
            i10 = i2 & 256;
            if (i10 != 0) {
                i3 |= 100663296;
                mutableInteractionSource2 = mutableInteractionSource;
            } else {
                mutableInteractionSource2 = mutableInteractionSource;
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i11 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                    } else {
                        i11 = 33554432;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 38347923) == 38347922) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors115 = navigationRailItemColorsColors;
                final boolean z1113 = z7;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function19 = function5;
                final boolean z1114 = z6;
                androidx.compose.runtime.internal.ComposableLambda composableLambda1115 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                            }
                            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors115.iconColor$material3_release(z, z1113, composer2, 0);
                            androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function19 == null || !(z1114 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return kotlin.Unit.INSTANCE;
                                }
                            });
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function110 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap12 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf12 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy12, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap12, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf12.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance12 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function110, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                    private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                        return state.getValue().m3484unboximpl();
                    }
                });
                if (function5 != null) {
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                }
                                androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                } else {
                    composableLambda = null;
                }
                androidx.compose.ui.Modifier modifier15 = modifier2;
                androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default12 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier15, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                float f13 = NavigationRailItemWidth;
                androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default12 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default12, f13, 0.0f, 2, null);
                androidx.compose.ui.Alignment center12 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                i13 = i12;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center12, true, composerStartRestartGroup, 54);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf12 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default12);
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
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy12, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap12, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3004constructorimpl.getInserting()) {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf12.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance12 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors116 = navigationRailItemColorsColors;
                function6 = function5;
                stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity12 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume12 = composerStartRestartGroup.consume(localDensity12);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.ui.unit.Density density12 = (androidx.compose.ui.unit.Density) objConsume12;
                jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density12.mo371roundToPx0680j_4(f13) - density12.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                kotlin.Unit unit12 = kotlin.Unit.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(1104517079);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                if ((i13 & 234881024) == 67108864) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.MappedInteractionSource mappedInteractionSource12 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                if (function6 != null) {
                    composerStartRestartGroup.startReplaceableGroup(1104517249);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1104517326);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                androidx.compose.runtime.internal.ComposableLambda composableLambda1116 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource12, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                androidx.compose.runtime.internal.ComposableLambda composableLambda1117 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                            }
                            androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                            composer2.startReplaceableGroup(540475060);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                            boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                            final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                            java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        invoke2(graphicsLayerScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors116.getSelectedIndicatorColor(), value), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                composerStartRestartGroup.startReplaceableGroup(1104518640);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                NavigationRailItemLayout(composableLambda1116, composableLambda1117, composableLambda1115, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier15;
                z9 = z7;
                navigationRailItemColors2 = navigationRailItemColors116;
                function7 = function6;
                z10 = z6;
                mutableInteractionSource4 = mutableInteractionSource3;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                } else {
                    if (i14 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier;
                    }
                    if (i4 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    } else {
                        function4 = function3;
                    }
                    if (i8 != 0) {
                        z4 = true;
                    }
                    if ((i2 & 128) != 0) {
                        navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                        i3 &= -29360129;
                    } else {
                        navigationRailItemColorsColors = navigationRailItemColors;
                    }
                    if (i10 != 0) {
                        composerStartRestartGroup.startReplaceableGroup(-1687813390);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource;
                    }
                    modifier2 = companion;
                    function5 = function4;
                    z6 = z4;
                    i12 = i3;
                    z7 = z5;
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors117 = navigationRailItemColorsColors;
                final boolean z1115 = z7;
                final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function110 = function5;
                final boolean z1116 = z6;
                androidx.compose.runtime.internal.ComposableLambda composableLambda1118 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                            }
                            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors117.iconColor$material3_release(z, z1115, composer2, 0);
                            androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function110 == null || !(z1116 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    invoke2(semanticsPropertyReceiver);
                                    return kotlin.Unit.INSTANCE;
                                }
                            });
                            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function111 = function2;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap13 = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf13 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy13, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap13, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                            }
                            function3ModifierMaterializerOf13.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                            composer2.startReplaceableGroup(2058660585);
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance13 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function111, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                    private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                        return state.getValue().m3484unboximpl();
                    }
                });
                if (function5 != null) {
                    composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                            if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                                }
                                androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }

                        private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                            return state.getValue().m3484unboximpl();
                        }
                    });
                } else {
                    composableLambda = null;
                }
                androidx.compose.ui.Modifier modifier16 = modifier2;
                androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default13 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier16, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
                float f14 = NavigationRailItemWidth;
                androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default13 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default13, f14, 0.0f, 2, null);
                androidx.compose.ui.Alignment center13 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                i13 = i12;
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center13, true, composerStartRestartGroup, 54);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf13 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default13);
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
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy13, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap13, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3004constructorimpl.getInserting()) {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                } else {
                    composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                    composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                function3ModifierMaterializerOf13.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance13 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors118 = navigationRailItemColorsColors;
                function6 = function5;
                stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
                androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity13 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                java.lang.Object objConsume13 = composerStartRestartGroup.consume(localDensity13);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.ui.unit.Density density13 = (androidx.compose.ui.unit.Density) objConsume13;
                jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density13.mo371roundToPx0680j_4(f14) - density13.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
                kotlin.Unit unit13 = kotlin.Unit.INSTANCE;
                composerStartRestartGroup.startReplaceableGroup(1104517079);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                if ((i13 & 234881024) == 67108864) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zChanged = composerStartRestartGroup.changed(jOffset) | z8;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                final androidx.compose.material3.MappedInteractionSource mappedInteractionSource13 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
                composerStartRestartGroup.endReplaceableGroup();
                if (function6 != null) {
                    composerStartRestartGroup.startReplaceableGroup(1104517249);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                } else {
                    composerStartRestartGroup.startReplaceableGroup(1104517326);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                    value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                    composerStartRestartGroup.endReplaceableGroup();
                }
                androidx.compose.runtime.internal.ComposableLambda composableLambda1119 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                            }
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource13, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                androidx.compose.runtime.internal.ComposableLambda composableLambda11110 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                        invoke(composer2, num.intValue());
                        return kotlin.Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                            }
                            androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                            composer2.startReplaceableGroup(540475060);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                            boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                            final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                            java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                            if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        invoke2(graphicsLayerScope);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                        graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue4);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors118.getSelectedIndicatorColor(), value), composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                composerStartRestartGroup.startReplaceableGroup(1104518640);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                } else {
                    objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Float invoke() {
                            return stateAnimateFloatAsState.getValue();
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                composerStartRestartGroup.endReplaceableGroup();
                NavigationRailItemLayout(composableLambda1119, composableLambda11110, composableLambda1118, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                modifier3 = modifier16;
                z9 = z7;
                navigationRailItemColors2 = navigationRailItemColors118;
                function7 = function6;
                z10 = z6;
                mutableInteractionSource4 = mutableInteractionSource3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt.NavigationRailItem.3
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
                        androidx.compose.material3.NavigationRailKt.NavigationRailItem(z, function0, function2, modifier3, z9, function7, z10, navigationRailItemColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
            z4 = z3;
        } else {
            z4 = z3;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z4)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
        }
        if ((i & 12582912) != 0) {
            i3 |= ((i2 & 128) == 0 || !composerStartRestartGroup.changed(navigationRailItemColors)) ? 4194304 : 8388608;
        }
        i10 = i2 & 256;
        if (i10 != 0) {
            i3 |= 100663296;
            mutableInteractionSource2 = mutableInteractionSource;
        } else {
            mutableInteractionSource2 = mutableInteractionSource;
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                    i11 = androidx.core.view.accessibility.AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                } else {
                    i11 = 33554432;
                }
                i3 |= i11;
            }
        }
        if ((i3 & 38347923) == 38347922) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i14 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if ((i2 & 128) != 0) {
                    navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    navigationRailItemColorsColors = navigationRailItemColors;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-1687813390);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                modifier2 = companion;
                function5 = function4;
                z6 = z4;
                i12 = i3;
                z7 = z5;
            } else {
                if (i14 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if ((i2 & 128) != 0) {
                    navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    navigationRailItemColorsColors = navigationRailItemColors;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-1687813390);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                modifier2 = companion;
                function5 = function4;
                z6 = z4;
                i12 = i3;
                z7 = z5;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
            }
            final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors119 = navigationRailItemColorsColors;
            final boolean z1117 = z7;
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function111 = function5;
            final boolean z1118 = z6;
            androidx.compose.runtime.internal.ComposableLambda composableLambda11111 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                    if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                        }
                        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors119.iconColor$material3_release(z, z1117, composer2, 0);
                        androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function111 == null || !(z1118 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return kotlin.Unit.INSTANCE;
                            }
                        });
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function112 = function2;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap14 = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf14 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy14, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap14, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                            composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        function3ModifierMaterializerOf14.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance14 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function112, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                    return state.getValue().m3484unboximpl();
                }
            });
            if (function5 != null) {
                composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                            }
                            androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }

                    private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                        return state.getValue().m3484unboximpl();
                    }
                });
            } else {
                composableLambda = null;
            }
            androidx.compose.ui.Modifier modifier17 = modifier2;
            androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default14 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier17, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
            float f15 = NavigationRailItemWidth;
            androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default14 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default14, f15, 0.0f, 2, null);
            androidx.compose.ui.Alignment center14 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            i13 = i12;
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center14, true, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf14 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default14);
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
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy14, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap14, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl.getInserting()) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf14.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance14 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors1110 = navigationRailItemColorsColors;
            function6 = function5;
            stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity14 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume14 = composerStartRestartGroup.consume(localDensity14);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.ui.unit.Density density14 = (androidx.compose.ui.unit.Density) objConsume14;
            jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density14.mo371roundToPx0680j_4(f15) - density14.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
            kotlin.Unit unit14 = kotlin.Unit.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(1104517079);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
            if ((i13 & 234881024) == 67108864) {
                z8 = true;
            } else {
                z8 = false;
            }
            zChanged = composerStartRestartGroup.changed(jOffset) | z8;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final androidx.compose.material3.MappedInteractionSource mappedInteractionSource14 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            if (function6 != null) {
                composerStartRestartGroup.startReplaceableGroup(1104517249);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(1104517326);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceableGroup();
            }
            androidx.compose.runtime.internal.ComposableLambda composableLambda11112 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                    if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                        }
                        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource14, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            });
            androidx.compose.runtime.internal.ComposableLambda composableLambda11113 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                    if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                        }
                        androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                        composer2.startReplaceableGroup(540475060);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                        boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                        final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                        java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                    invoke2(graphicsLayerScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors1110.getSelectedIndicatorColor(), value), composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            });
            composerStartRestartGroup.startReplaceableGroup(1104518640);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return stateAnimateFloatAsState.getValue();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return stateAnimateFloatAsState.getValue();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            NavigationRailItemLayout(composableLambda11112, composableLambda11113, composableLambda11111, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier3 = modifier17;
            z9 = z7;
            navigationRailItemColors2 = navigationRailItemColors1110;
            function7 = function6;
            z10 = z6;
            mutableInteractionSource4 = mutableInteractionSource3;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i14 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if ((i2 & 128) != 0) {
                    navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    navigationRailItemColorsColors = navigationRailItemColors;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-1687813390);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                modifier2 = companion;
                function5 = function4;
                z6 = z4;
                i12 = i3;
                z7 = z5;
            } else {
                if (i14 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier;
                }
                if (i4 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function3;
                }
                if (i8 != 0) {
                    z4 = true;
                }
                if ((i2 & 128) != 0) {
                    navigationRailItemColorsColors = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE.colors(composerStartRestartGroup, 6);
                    i3 &= -29360129;
                } else {
                    navigationRailItemColorsColors = navigationRailItemColors;
                }
                if (i10 != 0) {
                    composerStartRestartGroup.startReplaceableGroup(-1687813390);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    mutableInteractionSource3 = (androidx.compose.foundation.interaction.MutableInteractionSource) objRememberedValue;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource;
                }
                modifier2 = companion;
                function5 = function4;
                z6 = z4;
                i12 = i3;
                z7 = z5;
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1533971045, i12, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:174)");
            }
            final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors1111 = navigationRailItemColorsColors;
            final boolean z1119 = z7;
            final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function112 = function5;
            final boolean z11110 = z6;
            androidx.compose.runtime.internal.ComposableLambda composableLambda11114 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1023357515, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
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
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C176@7934L49,179@8153L185:NavigationRail.kt#uh7d8r");
                    if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1023357515, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:176)");
                        }
                        androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> stateIconColor$material3_release = navigationRailItemColors1111.iconColor$material3_release(z, z1119, composer2, 0);
                        androidx.compose.ui.Modifier.Companion companionClearAndSetSemantics = (function112 == null || !(z11110 || z)) ? androidx.compose.ui.Modifier.INSTANCE : androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(androidx.compose.ui.Modifier.INSTANCE, new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1.1
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.semantics.SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                invoke2(semanticsPropertyReceiver);
                                return kotlin.Unit.INSTANCE;
                            }
                        });
                        kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function113 = function2;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap15 = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf15 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companionClearAndSetSemantics);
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
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy15, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap15, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                            composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                            composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                        }
                        function3ModifierMaterializerOf15.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composer2)), composer2, 0);
                        composer2.startReplaceableGroup(2058660585);
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance15 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 540472160, "C180@8250L78:NavigationRail.kt#uh7d8r");
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(invoke$lambda$0(stateIconColor$material3_release))), function113, composer2, androidx.compose.runtime.ProvidedValue.$stable);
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

                private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                    return state.getValue().m3484unboximpl();
                }
            });
            if (function5 != null) {
                composableLambda = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -105269599, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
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
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C186@8468L10,187@8561L49,188@8623L152:NavigationRail.kt#uh7d8r");
                        if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(-105269599, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:186)");
                            }
                            androidx.compose.material3.ProvideContentColorTextStyleKt.m1829ProvideContentColorTextStyle3JVO9M(invoke$lambda$0(navigationRailItemColorsColors.textColor$material3_release(z, z7, composer2, 0)), androidx.compose.material3.TypographyKt.fromToken(androidx.compose.material3.MaterialTheme.INSTANCE.getTypography(composer2, 6), androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getLabelTextFont()), function5, composer2, 0);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }

                    private static final long invoke$lambda$0(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> state) {
                        return state.getValue().m3484unboximpl();
                    }
                });
            } else {
                composableLambda = null;
            }
            androidx.compose.ui.Modifier modifier18 = modifier2;
            androidx.compose.ui.Modifier modifierM660defaultMinSizeVpY3zN4$default15 = androidx.compose.foundation.layout.SizeKt.m660defaultMinSizeVpY3zN4$default(androidx.compose.foundation.selection.SelectableKt.m867selectableO2vRcR0(modifier18, z, mutableInteractionSource3, null, z7, androidx.compose.ui.semantics.Role.m5116boximpl(androidx.compose.ui.semantics.Role.INSTANCE.m5129getTabo7Vup1c()), function0), 0.0f, NavigationRailItemHeight, 1, null);
            float f16 = NavigationRailItemWidth;
            androidx.compose.ui.Modifier modifierM682widthInVpY3zN4$default15 = androidx.compose.foundation.layout.SizeKt.m682widthInVpY3zN4$default(modifierM660defaultMinSizeVpY3zN4$default15, f16, 0.0f, 2, null);
            androidx.compose.ui.Alignment center15 = androidx.compose.ui.Alignment.INSTANCE.getCenter();
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            i13 = i12;
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(center15, true, composerStartRestartGroup, 54);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf15 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM682widthInVpY3zN4$default15);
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
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicyRememberBoxMeasurePolicy15, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap15, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl.getInserting()) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            } else {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf15.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance15 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1104516321, "C211@9346L145,*220@9775L7,225@10066L120,267@11627L27,261@11376L289:NavigationRail.kt#uh7d8r");
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            final androidx.compose.material3.NavigationRailItemColors navigationRailItemColors1112 = navigationRailItemColorsColors;
            function6 = function5;
            stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(f, androidx.compose.animation.core.AnimationSpecKt.tween$default(150, 0, null, 6, null), 0.0f, null, null, composerStartRestartGroup, 48, 28);
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity15 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            java.lang.Object objConsume15 = composerStartRestartGroup.consume(localDensity15);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.ui.unit.Density density15 = (androidx.compose.ui.unit.Density) objConsume15;
            jOffset = androidx.compose.ui.geometry.OffsetKt.Offset((density15.mo371roundToPx0680j_4(f16) - density15.mo371roundToPx0680j_4(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM())) / 2, 0.0f);
            kotlin.Unit unit15 = kotlin.Unit.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(1104517079);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
            if ((i13 & 234881024) == 67108864) {
                z8 = true;
            } else {
                z8 = false;
            }
            zChanged = composerStartRestartGroup.changed(jOffset) | z8;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new androidx.compose.material3.MappedInteractionSource(mutableInteractionSource3, jOffset, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final androidx.compose.material3.MappedInteractionSource mappedInteractionSource15 = (androidx.compose.material3.MappedInteractionSource) objRememberedValue2;
            composerStartRestartGroup.endReplaceableGroup();
            if (function6 != null) {
                composerStartRestartGroup.startReplaceableGroup(1104517249);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "230@10292L5");
                value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getActiveIndicatorShape(), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceableGroup();
            } else {
                composerStartRestartGroup.startReplaceableGroup(1104517326);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "232@10376L5");
                value = androidx.compose.material3.ShapesKt.getValue(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.getNoLabelActiveIndicatorShape(), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceableGroup();
            }
            androidx.compose.runtime.internal.ComposableLambda composableLambda11115 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 211026382, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicatorRipple$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C245@10920L16,239@10651L321:NavigationRail.kt#uh7d8r");
                    if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(211026382, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:238)");
                        }
                        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.IndicationKt.indication(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicatorRipple"), value), mappedInteractionSource15, androidx.compose.material.ripple.RippleKt.m1278rememberRipple9IZ8Weo(false, 0.0f, 0L, composer2, 0, 7)), composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            });
            androidx.compose.runtime.internal.ComposableLambda composableLambda11116 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, -1862011490, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer2, java.lang.Integer num) {
                    invoke(composer2, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer2, int i15) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C253@11150L35,250@11033L323:NavigationRail.kt#uh7d8r");
                    if ((i15 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-1862011490, i15, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:250)");
                        }
                        androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, "indicator");
                        composer2.startReplaceableGroup(540475060);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):NavigationRail.kt#9igjgp");
                        boolean zChanged3 = composer2.changed(stateAnimateFloatAsState);
                        final androidx.compose.runtime.State<java.lang.Float> state = stateAnimateFloatAsState;
                        java.lang.Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChanged3 || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$indicator$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                    invoke2(graphicsLayerScope);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                                    graphicsLayerScope.setAlpha(state.getValue().floatValue());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId, (kotlin.jvm.functions.Function1) objRememberedValue4), navigationRailItemColors1112.getSelectedIndicatorColor(), value), composer2, 0);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            });
            composerStartRestartGroup.startReplaceableGroup(1104518640);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(stateAnimateFloatAsState);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return stateAnimateFloatAsState.getValue();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItem$2$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return stateAnimateFloatAsState.getValue();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            NavigationRailItemLayout(composableLambda11115, composableLambda11116, composableLambda11114, composableLambda, z6, (kotlin.jvm.functions.Function0) objRememberedValue3, composerStartRestartGroup, (57344 & (i13 >> 6)) | 438);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            modifier3 = modifier18;
            z9 = z7;
            navigationRailItemColors2 = navigationRailItemColors1112;
            function7 = function6;
            z10 = z6;
            mutableInteractionSource4 = mutableInteractionSource3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt.NavigationRailItem.3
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
                    androidx.compose.material3.NavigationRailKt.NavigationRailItem(z, function0, function2, modifier3, z9, function7, z10, navigationRailItemColors2, mutableInteractionSource4, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NavigationRailItemLayout(final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function2, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5, final boolean z, final kotlin.jvm.functions.Function0<java.lang.Float> function0, androidx.compose.runtime.Composer composer, final int i) {
        int i2;
        java.lang.Object obj;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(1498399348);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(NavigationRailItemLayout)P(4,3,2,5)516@22576L2124,503@22202L2498:NavigationRail.kt#uh7d8r");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function5) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 131072 : 65536;
        }
        if ((74899 & i2) != 74898 || !composerStartRestartGroup.getSkipping()) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1498399348, i2, -1, "androidx.compose.material3.NavigationRailItemLayout (NavigationRail.kt:502)");
            }
            composerStartRestartGroup.startReplaceableGroup(-753441910);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
            int i3 = 458752 & i2;
            int i4 = 57344 & i2;
            boolean z2 = (i3 == 131072) | ((i2 & 7168) == 2048) | (i4 == 16384);
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || measurePolicyRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                measurePolicyRememberedValue = new androidx.compose.ui.layout.MeasurePolicy() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$2$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: measure-3p2s80s */
                    public final androidx.compose.ui.layout.MeasureResult mo98measure3p2s80s(androidx.compose.ui.layout.MeasureScope measureScope, java.util.List<? extends androidx.compose.ui.layout.Measurable> list, long j) {
                        float f;
                        androidx.compose.ui.layout.Measurable measurable;
                        androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo0;
                        float fFloatValue = function0.invoke().floatValue();
                        long jM5742copyZbe2FdA$default = androidx.compose.ui.unit.Constraints.m5742copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
                        int size = list.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            androidx.compose.ui.layout.Measurable measurable2 = list.get(i5);
                            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable2), "icon")) {
                                androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo1 = measurable2.mo4744measureBRTryo0(jM5742copyZbe2FdA$default);
                                float f2 = 2;
                                int width = placeableMo4744measureBRTryo1.getWidth() + measureScope.mo371roundToPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.NavigationRailKt.IndicatorHorizontalPadding * f2));
                                int iRoundToInt = kotlin.math.MathKt.roundToInt(width * fFloatValue);
                                if (function5 == null) {
                                    f = androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingNoLabel;
                                } else {
                                    f = androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingWithLabel;
                                }
                                int height = placeableMo4744measureBRTryo1.getHeight() + measureScope.mo371roundToPx0680j_4(androidx.compose.ui.unit.Dp.m5795constructorimpl(f * f2));
                                int size2 = list.size();
                                for (int i6 = 0; i6 < size2; i6++) {
                                    androidx.compose.ui.layout.Measurable measurable3 = list.get(i6);
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable3), "indicatorRipple")) {
                                        androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo2 = measurable3.mo4744measureBRTryo0(androidx.compose.ui.unit.Constraints.INSTANCE.m5759fixedJhjzzOo(width, height));
                                        int size3 = list.size();
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 >= size3) {
                                                measurable = null;
                                                break;
                                            }
                                            measurable = list.get(i7);
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable), "indicator")) {
                                                break;
                                            }
                                            i7++;
                                        }
                                        androidx.compose.ui.layout.Measurable measurable4 = measurable;
                                        androidx.compose.ui.layout.Placeable placeableMo4744measureBRTryo3 = measurable4 != null ? measurable4.mo4744measureBRTryo0(androidx.compose.ui.unit.Constraints.INSTANCE.m5759fixedJhjzzOo(iRoundToInt, height)) : null;
                                        if (function5 != null) {
                                            int size4 = list.size();
                                            int i8 = 0;
                                            while (true) {
                                                if (i8 < size4) {
                                                    androidx.compose.ui.layout.Measurable measurable5 = list.get(i8);
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(androidx.compose.ui.layout.LayoutIdKt.getLayoutId(measurable5), "label")) {
                                                        placeableMo4744measureBRTryo0 = measurable5.mo4744measureBRTryo0(jM5742copyZbe2FdA$default);
                                                        break;
                                                    }
                                                    i8++;
                                                } else {
                                                    throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
                                                }
                                            }
                                        } else {
                                            placeableMo4744measureBRTryo0 = null;
                                        }
                                        if (function5 == null) {
                                            return androidx.compose.material3.NavigationRailKt.m1788placeIconX9ElhV4(measureScope, placeableMo4744measureBRTryo1, placeableMo4744measureBRTryo2, placeableMo4744measureBRTryo3, j);
                                        }
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(placeableMo4744measureBRTryo0);
                                        return androidx.compose.material3.NavigationRailKt.m1789placeLabelAndIconzUg2_y0(measureScope, placeableMo4744measureBRTryo0, placeableMo4744measureBRTryo1, placeableMo4744measureBRTryo2, placeableMo4744measureBRTryo3, j, z, fFloatValue);
                                    }
                                }
                                throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                };
                composerStartRestartGroup.updateRememberedValue(measurePolicyRememberedValue);
            }
            androidx.compose.ui.layout.MeasurePolicy measurePolicy = (androidx.compose.ui.layout.MeasurePolicy) measurePolicyRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            androidx.compose.ui.Modifier.Companion companion = androidx.compose.ui.Modifier.INSTANCE;
            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(companion);
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, measurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl, currentCompositionLocalMap, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash))) {
                composerM3004constructorimpl.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash));
                composerM3004constructorimpl.apply(java.lang.Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 484846918, "C504@22219L17,505@22245L11,507@22266L50:NavigationRail.kt#uh7d8r");
            function2.invoke(composerStartRestartGroup, java.lang.Integer.valueOf(i2 & 14));
            function3.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i2 >> 3) & 14));
            androidx.compose.ui.Modifier modifierLayoutId = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, IconLayoutIdTag);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf2 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierLayoutId);
            if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            androidx.compose.runtime.Composer composerM3004constructorimpl2 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, measurePolicyRememberBoxMeasurePolicy, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl2, currentCompositionLocalMap2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash2 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (composerM3004constructorimpl2.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl2.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash2))) {
                composerM3004constructorimpl2.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash2));
                composerM3004constructorimpl2.apply(java.lang.Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -960475328, "C507@22308L6:NavigationRail.kt#uh7d8r");
            function4.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i2 >> 6) & 14));
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-753442160);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "513@22472L60,510@22359L199");
            if (function5 != null) {
                androidx.compose.ui.Modifier modifierLayoutId2 = androidx.compose.ui.layout.LayoutIdKt.layoutId(androidx.compose.ui.Modifier.INSTANCE, LabelLayoutIdTag);
                composerStartRestartGroup.startReplaceableGroup(484847171);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):NavigationRail.kt#9igjgp");
                boolean z3 = (i4 == 16384) | (i3 == 131072);
                java.lang.Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3 || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    obj = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                            invoke2(graphicsLayerScope);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(androidx.compose.ui.graphics.GraphicsLayerScope graphicsLayerScope) {
                            graphicsLayerScope.setAlpha(z ? 1.0f : function0.invoke().floatValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue;
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.Modifier modifierGraphicsLayer = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierLayoutId2, (kotlin.jvm.functions.Function1) obj);
                composerStartRestartGroup.startReplaceableGroup(733328855);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(-1323940314);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                int currentCompositeKeyHash3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf3 = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierGraphicsLayer);
                if (!(composerStartRestartGroup.getApplier() instanceof androidx.compose.runtime.Applier)) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                androidx.compose.runtime.Composer composerM3004constructorimpl3 = androidx.compose.runtime.Updater.m3004constructorimpl(composerStartRestartGroup);
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, measurePolicyRememberBoxMeasurePolicy2, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.m3011setimpl(composerM3004constructorimpl3, currentCompositionLocalMap3, androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                kotlin.jvm.functions.Function2<androidx.compose.ui.node.ComposeUiNode, java.lang.Integer, kotlin.Unit> setCompositeKeyHash3 = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (composerM3004constructorimpl3.getInserting() || !kotlin.jvm.internal.Intrinsics.areEqual(composerM3004constructorimpl3.rememberedValue(), java.lang.Integer.valueOf(currentCompositeKeyHash3))) {
                    composerM3004constructorimpl3.updateRememberedValue(java.lang.Integer.valueOf(currentCompositeKeyHash3));
                    composerM3004constructorimpl3.apply(java.lang.Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(androidx.compose.runtime.SkippableUpdater.m2995boximpl(androidx.compose.runtime.SkippableUpdater.m2996constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
                composerStartRestartGroup.startReplaceableGroup(2058660585);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                androidx.compose.foundation.layout.BoxScopeInstance boxScopeInstance2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -960475087, "C514@22549L7:NavigationRail.kt#uh7d8r");
                function5.invoke(composerStartRestartGroup, java.lang.Integer.valueOf((i2 >> 9) & 14));
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceableGroup();
                composerStartRestartGroup.endReplaceableGroup();
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt.NavigationRailItemLayout.3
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i5) {
                    androidx.compose.material3.NavigationRailKt.NavigationRailItemLayout(function2, function3, function4, function5, z, function0, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: placeIcon-X9ElhV4, reason: not valid java name */
    public static final androidx.compose.ui.layout.MeasureResult m1788placeIconX9ElhV4(androidx.compose.ui.layout.MeasureScope measureScope, final androidx.compose.ui.layout.Placeable placeable, final androidx.compose.ui.layout.Placeable placeable2, final androidx.compose.ui.layout.Placeable placeable3, long j) {
        final int iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, java.lang.Math.max(placeable.getWidth(), java.lang.Math.max(placeable2.getWidth(), placeable3 != null ? placeable3.getWidth() : 0)));
        final int iM5764constrainHeightK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5764constrainHeightK40F9xA(j, measureScope.mo371roundToPx0680j_4(NavigationRailItemHeight));
        final int width = (iM5765constrainWidthK40F9xA - placeable.getWidth()) / 2;
        final int height = (iM5764constrainHeightK40F9xA - placeable.getHeight()) / 2;
        final int width2 = (iM5765constrainWidthK40F9xA - placeable2.getWidth()) / 2;
        final int height2 = (iM5764constrainHeightK40F9xA - placeable2.getHeight()) / 2;
        return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, iM5765constrainWidthK40F9xA, iM5764constrainHeightK40F9xA, null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$placeIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                androidx.compose.ui.layout.Placeable placeable4 = placeable3;
                if (placeable4 != null) {
                    androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, (iM5765constrainWidthK40F9xA - placeable4.getWidth()) / 2, (iM5764constrainHeightK40F9xA - placeable4.getHeight()) / 2, 0.0f, 4, null);
                }
                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeable, width, height, 0.0f, 4, null);
                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, width2, height2, 0.0f, 4, null);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: placeLabelAndIcon-zUg2_y0, reason: not valid java name */
    public static final androidx.compose.ui.layout.MeasureResult m1789placeLabelAndIconzUg2_y0(final androidx.compose.ui.layout.MeasureScope measureScope, final androidx.compose.ui.layout.Placeable placeable, final androidx.compose.ui.layout.Placeable placeable2, final androidx.compose.ui.layout.Placeable placeable3, final androidx.compose.ui.layout.Placeable placeable4, long j, final boolean z, final float f) {
        float height = placeable2.getHeight();
        float f2 = IndicatorVerticalPaddingWithLabel;
        float f3 = height + measureScope.mo377toPx0680j_4(f2);
        float f4 = NavigationRailItemVerticalPadding;
        float f5 = f3 + measureScope.mo377toPx0680j_4(f4) + placeable.getHeight();
        float f6 = 2;
        final float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((androidx.compose.ui.unit.Constraints.m5752getMinHeightimpl(j) - f5) / f6, measureScope.mo377toPx0680j_4(f2));
        float f7 = f5 + (fCoerceAtLeast * f6);
        final float height2 = ((z ? fCoerceAtLeast : (f7 - placeable2.getHeight()) / f6) - fCoerceAtLeast) * (1 - f);
        final float height3 = placeable2.getHeight() + fCoerceAtLeast + measureScope.mo377toPx0680j_4(f2) + measureScope.mo377toPx0680j_4(f4);
        final int iM5765constrainWidthK40F9xA = androidx.compose.ui.unit.ConstraintsKt.m5765constrainWidthK40F9xA(j, java.lang.Math.max(placeable2.getWidth(), java.lang.Math.max(placeable.getWidth(), placeable4 != null ? placeable4.getWidth() : 0)));
        final int width = (iM5765constrainWidthK40F9xA - placeable.getWidth()) / 2;
        final int width2 = (iM5765constrainWidthK40F9xA - placeable2.getWidth()) / 2;
        final int width3 = (iM5765constrainWidthK40F9xA - placeable3.getWidth()) / 2;
        final float f8 = fCoerceAtLeast - measureScope.mo377toPx0680j_4(f2);
        return androidx.compose.ui.layout.MeasureScope.layout$default(measureScope, iM5765constrainWidthK40F9xA, kotlin.math.MathKt.roundToInt(f7), null, new kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit>() { // from class: androidx.compose.material3.NavigationRailKt$placeLabelAndIcon$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                androidx.compose.ui.layout.Placeable placeable5 = placeable4;
                if (placeable5 != null) {
                    int i = iM5765constrainWidthK40F9xA;
                    float f9 = fCoerceAtLeast;
                    androidx.compose.ui.layout.MeasureScope measureScope2 = measureScope;
                    androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, (i - placeable5.getWidth()) / 2, kotlin.math.MathKt.roundToInt((f9 - measureScope2.mo377toPx0680j_4(androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingWithLabel)) + height2), 0.0f, 4, null);
                }
                if (z || f != 0.0f) {
                    androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeable, width, kotlin.math.MathKt.roundToInt(height3 + height2), 0.0f, 4, null);
                }
                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, width2, kotlin.math.MathKt.roundToInt(fCoerceAtLeast + height2), 0.0f, 4, null);
                androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, width3, kotlin.math.MathKt.roundToInt(f8 + height2), 0.0f, 4, null);
            }
        }, 4, null);
    }

    static {
        float f = 4;
        NavigationRailVerticalPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
        NavigationRailItemVerticalPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(f);
        float f2 = 2;
        IndicatorHorizontalPadding = androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2698getActiveIndicatorWidthD9Ej5fM() - androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2701getIconSizeD9Ej5fM()) / f2);
        IndicatorVerticalPaddingWithLabel = androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2697getActiveIndicatorHeightD9Ej5fM() - androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2701getIconSizeD9Ej5fM()) / f2);
        IndicatorVerticalPaddingNoLabel = androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.ui.unit.Dp.m5795constructorimpl(androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2703getNoLabelActiveIndicatorHeightD9Ej5fM() - androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE.m2701getIconSizeD9Ej5fM()) / f2);
    }
}
