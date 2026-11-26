package androidx.compose.material3.pulltorefresh;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0002H\u0002\u001a(\u0010\u0018\u001a\u00020\u00192\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0003ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a]\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\u0019\b\u0002\u0010$\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00190%¢\u0006\u0002\b&2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020\u001c2\b\b\u0002\u0010*\u001a\u00020\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a*\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020\u00022\b\b\u0002\u0010/\u001a\u0002002\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001aH\u0007\u001a,\u00102\u001a\u00020!2\b\b\u0002\u00103\u001a\u00020\u00042\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u0002000\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001aF\u00106\u001a\u00020\u0019*\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u001a>\u0010A\u001a\u00020\u0019*\u0002072\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u00162\u0006\u0010B\u001a\u00020;2\u0006\u0010>\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010D\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\f\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0002X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u000f\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0010\u0010\u0011\"\u0016\u0010\u0012\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0013\u0010\u0011\"\u0010\u0010\u0014\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E²\u0006\n\u0010F\u001a\u00020\u0002X\u008a\u0084\u0002"}, d2 = {"AlphaTween", "Landroidx/compose/animation/core/TweenSpec;", "", "ArcRadius", "Landroidx/compose/ui/unit/Dp;", "F", "ArrowHeight", "ArrowWidth", "CrossfadeDurationMs", "", "DragMultiplier", "Elevation", "MaxAlpha", "MaxProgressArc", "MinAlpha", "SpinnerContainerSize", "getSpinnerContainerSize", "()F", "SpinnerSize", "getSpinnerSize", "StrokeWidth", "ArrowValues", "Landroidx/compose/material3/pulltorefresh/ArrowValues;", "progress", "CircularArrowProgressIndicator", "", "Lkotlin/Function0;", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "CircularArrowProgressIndicator-RPmYEkk", "(Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/Composer;I)V", "PullToRefreshContainer", "state", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "modifier", "Landroidx/compose/ui/Modifier;", "indicator", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "contentColor", "PullToRefreshContainer-wBJOh4Y", "(Landroidx/compose/material3/pulltorefresh/PullToRefreshState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/runtime/Composer;II)V", "PullToRefreshState", "positionalThresholdPx", "initialRefreshing", "", "enabled", "rememberPullToRefreshState", "positionalThreshold", "rememberPullToRefreshState--orJrPs", "(FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "drawArrow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "arrow", "Landroidx/compose/ui/graphics/Path;", "bounds", "Landroidx/compose/ui/geometry/Rect;", "alpha", "values", "strokeWidth", "drawArrow-uDrxG_w", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/geometry/Rect;JFLandroidx/compose/material3/pulltorefresh/ArrowValues;F)V", "drawCircularIndicator", "arcBounds", "drawCircularIndicator-KzyDr3Q", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JFLandroidx/compose/material3/pulltorefresh/ArrowValues;Landroidx/compose/ui/geometry/Rect;F)V", "material3_release", "targetAlpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PullToRefreshKt {
    private static final int CrossfadeDurationMs = 100;
    private static final float DragMultiplier = 0.5f;
    private static final float MaxAlpha = 1.0f;
    private static final float MaxProgressArc = 0.8f;
    private static final float MinAlpha = 0.3f;
    private static final float StrokeWidth = androidx.compose.ui.unit.Dp.m5795constructorimpl((float) 2.5d);
    private static final float ArcRadius = androidx.compose.ui.unit.Dp.m5795constructorimpl((float) 5.5d);
    private static final float SpinnerSize = androidx.compose.ui.unit.Dp.m5795constructorimpl(16);
    private static final float SpinnerContainerSize = androidx.compose.ui.unit.Dp.m5795constructorimpl(40);
    private static final float Elevation = androidx.compose.material3.tokens.ElevationTokens.INSTANCE.m2540getLevel2D9Ej5fM();
    private static final float ArrowWidth = androidx.compose.ui.unit.Dp.m5795constructorimpl(10);
    private static final float ArrowHeight = androidx.compose.ui.unit.Dp.m5795constructorimpl(5);
    private static final androidx.compose.animation.core.TweenSpec<java.lang.Float> AlphaTween = androidx.compose.animation.core.AnimationSpecKt.tween$default(300, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, null);

    public static final float getSpinnerContainerSize() {
        return SpinnerContainerSize;
    }

    public static final float getSpinnerSize() {
        return SpinnerSize;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0129  */
    /* JADX WARN: Code duplicated, block: B:103:0x0149  */
    /* JADX WARN: Code duplicated, block: B:106:0x0192  */
    /* JADX WARN: Code duplicated, block: B:109:0x019d  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0119  */
    /* JADX INFO: renamed from: PullToRefreshContainer-wBJOh4Y, reason: not valid java name */
    public static final void m2359PullToRefreshContainerwBJOh4Y(final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState, androidx.compose.ui.Modifier modifier, kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3, androidx.compose.ui.graphics.Shape shape, long j, long j2, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        int i3;
        androidx.compose.ui.Modifier modifier2;
        int i4;
        kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function3M2355getLambda1$material3_release;
        int i5;
        int i6;
        androidx.compose.ui.graphics.Shape shape2;
        int i7;
        long containerColor;
        long contentColor;
        java.lang.Object objRememberedValue;
        final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function4;
        final androidx.compose.ui.graphics.Shape shape3;
        final long j3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-801976958);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(PullToRefreshContainer)P(5,3,2,4,0:c#ui.graphics.Color,1:c#ui.graphics.Color)113@4939L14,114@5003L12,118@5222L91,121@5318L650:PullToRefresh.kt#djiw08");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(pullToRefreshState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function3M2355getLambda1$material3_release = function3;
                    if (composerStartRestartGroup.changedInstance(function3M2355getLambda1$material3_release)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        shape2 = shape;
                        if (composerStartRestartGroup.changed(shape2)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i & 24576) == 0) {
                        if ((i2 & 16) == 0) {
                            containerColor = j;
                            int i9 = composerStartRestartGroup.changed(containerColor) ? 16384 : 8192;
                            i3 |= i9;
                        } else {
                            containerColor = j;
                        }
                        i3 |= i9;
                    } else {
                        containerColor = j;
                    }
                    if ((196608 & i) == 0) {
                        if ((i2 & 32) == 0) {
                            contentColor = j2;
                            int i10 = composerStartRestartGroup.changed(contentColor) ? 131072 : 65536;
                            i3 |= i10;
                        } else {
                            contentColor = j2;
                        }
                        i3 |= i10;
                    } else {
                        contentColor = j2;
                    }
                    if ((74899 & i3) == 74898 || !composerStartRestartGroup.getSkipping()) {
                        composerStartRestartGroup.startDefaults();
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i8 != 0) {
                                modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                            }
                            if (i4 != 0) {
                                function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                            }
                            if (i6 != 0) {
                                shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                            }
                            if ((i2 & 16) != 0) {
                                containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                                i3 &= -57345;
                            }
                            if ((i2 & 32) != 0) {
                                contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                                i3 &= -458753;
                            }
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 16) != 0) {
                                i3 &= -57345;
                            }
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                        }
                        composerStartRestartGroup.startReplaceableGroup(751291370);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                                {
                                    super(0);
                                }

                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // kotlin.jvm.functions.Function0
                                public final java.lang.Boolean invoke() {
                                    return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                                }
                            });
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        final androidx.compose.runtime.State state = (androidx.compose.runtime.State) objRememberedValue;
                        composerStartRestartGroup.endReplaceableGroup();
                        final androidx.compose.ui.Modifier modifier3 = modifier2;
                        final androidx.compose.ui.graphics.Shape shape4 = shape2;
                        final long j4 = containerColor;
                        final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function5 = function3M2355getLambda1$material3_release;
                        androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                                if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                        androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                                    }
                                    androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier3, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                                    composer2.startReplaceableGroup(-1737250521);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                                    boolean zChanged = composer2.changed(pullToRefreshState);
                                    final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                                    java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                    if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                        objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                                graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                            }
                                        };
                                        composer2.updateRememberedValue(objRememberedValue2);
                                    }
                                    composer2.endReplaceableGroup();
                                    androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape4, true, 0L, 0L, 24, null), j4, shape4);
                                    kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function6 = function5;
                                    androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                                    composer2.startReplaceableGroup(733328855);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                    androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                    composer2.startReplaceableGroup(-1323940314);
                                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                    int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                    androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                    kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                    kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                                    androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                                    function6.invoke(pullToRefreshState3, composer2, 0);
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
                        }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                    }
                    function4 = function3M2355getLambda1$material3_release;
                    shape3 = shape2;
                    j3 = contentColor;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier4 = modifier2;
                        final long j5 = containerColor;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$2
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

                            public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                                androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2359PullToRefreshContainerwBJOh4Y(pullToRefreshState, modifier4, function4, shape3, j5, j3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                            }
                        });
                    }
                }
                i3 |= 3072;
                shape2 = shape;
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        containerColor = j;
                        if (composerStartRestartGroup.changed(containerColor)) {
                        }
                        i3 |= i9;
                    } else {
                        containerColor = j;
                    }
                    i3 |= i9;
                } else {
                    containerColor = j;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        contentColor = j2;
                        if (composerStartRestartGroup.changed(contentColor)) {
                        }
                        i3 |= i10;
                    } else {
                        contentColor = j2;
                    }
                    i3 |= i10;
                } else {
                    contentColor = j2;
                }
                if ((74899 & i3) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    } else {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(751291370);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Boolean invoke() {
                                return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final androidx.compose.runtime.State<java.lang.Boolean> state2 = (androidx.compose.runtime.State) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.ui.Modifier modifier5 = modifier2;
                    final androidx.compose.ui.graphics.Shape shape5 = shape2;
                    final long j6 = containerColor;
                    final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function6 = function3M2355getLambda1$material3_release;
                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                            if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                                }
                                androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier5, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                                composer2.startReplaceableGroup(-1737250521);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                                boolean zChanged = composer2.changed(pullToRefreshState);
                                final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                                java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                            graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state2.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape5, true, 0L, 0L, 24, null), j6, shape5);
                                kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function7 = function6;
                                androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                                function7.invoke(pullToRefreshState3, composer2, 0);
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
                    }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    } else {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(751291370);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Boolean invoke() {
                                return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final androidx.compose.runtime.State<java.lang.Boolean> state3 = (androidx.compose.runtime.State) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.ui.Modifier modifier6 = modifier2;
                    final androidx.compose.ui.graphics.Shape shape6 = shape2;
                    final long j7 = containerColor;
                    final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function7 = function3M2355getLambda1$material3_release;
                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                            if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                                }
                                androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier6, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                                composer2.startReplaceableGroup(-1737250521);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                                boolean zChanged = composer2.changed(pullToRefreshState);
                                final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                                java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                            graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state3.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape6, true, 0L, 0L, 24, null), j7, shape6);
                                kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function8 = function7;
                                androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                                function8.invoke(pullToRefreshState3, composer2, 0);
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
                    }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
                function4 = function3M2355getLambda1$material3_release;
                shape3 = shape2;
                j3 = contentColor;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier7 = modifier2;
                    final long j8 = containerColor;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2359PullToRefreshContainerwBJOh4Y(pullToRefreshState, modifier7, function4, shape3, j8, j3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 384;
            function3M2355getLambda1$material3_release = function3;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        containerColor = j;
                        if (composerStartRestartGroup.changed(containerColor)) {
                        }
                        i3 |= i9;
                    } else {
                        containerColor = j;
                    }
                    i3 |= i9;
                } else {
                    containerColor = j;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        contentColor = j2;
                        if (composerStartRestartGroup.changed(contentColor)) {
                        }
                        i3 |= i10;
                    } else {
                        contentColor = j2;
                    }
                    i3 |= i10;
                } else {
                    contentColor = j2;
                }
                if ((74899 & i3) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    } else {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(751291370);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Boolean invoke() {
                                return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final androidx.compose.runtime.State<java.lang.Boolean> state4 = (androidx.compose.runtime.State) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.ui.Modifier modifier8 = modifier2;
                    final androidx.compose.ui.graphics.Shape shape7 = shape2;
                    final long j9 = containerColor;
                    final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function8 = function3M2355getLambda1$material3_release;
                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                            if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                                }
                                androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier8, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                                composer2.startReplaceableGroup(-1737250521);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                                boolean zChanged = composer2.changed(pullToRefreshState);
                                final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                                java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                            graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state4.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape7, true, 0L, 0L, 24, null), j9, shape7);
                                kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function9 = function8;
                                androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                                function9.invoke(pullToRefreshState3, composer2, 0);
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
                    }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    } else {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(751291370);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Boolean invoke() {
                                return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final androidx.compose.runtime.State<java.lang.Boolean> state5 = (androidx.compose.runtime.State) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.ui.Modifier modifier9 = modifier2;
                    final androidx.compose.ui.graphics.Shape shape8 = shape2;
                    final long j10 = containerColor;
                    final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function9 = function3M2355getLambda1$material3_release;
                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                            if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                                }
                                androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier9, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                                composer2.startReplaceableGroup(-1737250521);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                                boolean zChanged = composer2.changed(pullToRefreshState);
                                final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                                java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                            graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state5.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape8, true, 0L, 0L, 24, null), j10, shape8);
                                kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function10 = function9;
                                androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                                function10.invoke(pullToRefreshState3, composer2, 0);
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
                    }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
                function4 = function3M2355getLambda1$material3_release;
                shape3 = shape2;
                j3 = contentColor;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier10 = modifier2;
                    final long j11 = containerColor;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2359PullToRefreshContainerwBJOh4Y(pullToRefreshState, modifier10, function4, shape3, j11, j3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            shape2 = shape;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    containerColor = j;
                    if (composerStartRestartGroup.changed(containerColor)) {
                    }
                    i3 |= i9;
                } else {
                    containerColor = j;
                }
                i3 |= i9;
            } else {
                containerColor = j;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    contentColor = j2;
                    if (composerStartRestartGroup.changed(contentColor)) {
                    }
                    i3 |= i10;
                } else {
                    contentColor = j2;
                }
                i3 |= i10;
            } else {
                contentColor = j2;
            }
            if ((74899 & i3) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                }
                composerStartRestartGroup.startReplaceableGroup(751291370);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Boolean invoke() {
                            return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final androidx.compose.runtime.State<java.lang.Boolean> state6 = (androidx.compose.runtime.State) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.ui.Modifier modifier11 = modifier2;
                final androidx.compose.ui.graphics.Shape shape9 = shape2;
                final long j12 = containerColor;
                final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function10 = function3M2355getLambda1$material3_release;
                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                        if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                            }
                            androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier11, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                            composer2.startReplaceableGroup(-1737250521);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                            boolean zChanged = composer2.changed(pullToRefreshState);
                            final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                            java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                        graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state6.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape9, true, 0L, 0L, 24, null), j12, shape9);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function11 = function10;
                            androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                            function11.invoke(pullToRefreshState3, composer2, 0);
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
                }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                }
                composerStartRestartGroup.startReplaceableGroup(751291370);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Boolean invoke() {
                            return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final androidx.compose.runtime.State<java.lang.Boolean> state7 = (androidx.compose.runtime.State) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.ui.Modifier modifier12 = modifier2;
                final androidx.compose.ui.graphics.Shape shape10 = shape2;
                final long j13 = containerColor;
                final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function11 = function3M2355getLambda1$material3_release;
                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                        if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                            }
                            androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier12, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                            composer2.startReplaceableGroup(-1737250521);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                            boolean zChanged = composer2.changed(pullToRefreshState);
                            final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                            java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                        graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state7.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape10, true, 0L, 0L, 24, null), j13, shape10);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function12 = function11;
                            androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                            function12.invoke(pullToRefreshState3, composer2, 0);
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
                }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            function4 = function3M2355getLambda1$material3_release;
            shape3 = shape2;
            j3 = contentColor;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier13 = modifier2;
                final long j14 = containerColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2359PullToRefreshContainerwBJOh4Y(pullToRefreshState, modifier13, function4, shape3, j14, j3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function3M2355getLambda1$material3_release = function3;
                if (composerStartRestartGroup.changedInstance(function3M2355getLambda1$material3_release)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        containerColor = j;
                        if (composerStartRestartGroup.changed(containerColor)) {
                        }
                        i3 |= i9;
                    } else {
                        containerColor = j;
                    }
                    i3 |= i9;
                } else {
                    containerColor = j;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        contentColor = j2;
                        if (composerStartRestartGroup.changed(contentColor)) {
                        }
                        i3 |= i10;
                    } else {
                        contentColor = j2;
                    }
                    i3 |= i10;
                } else {
                    contentColor = j2;
                }
                if ((74899 & i3) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    } else {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(751291370);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Boolean invoke() {
                                return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final androidx.compose.runtime.State<java.lang.Boolean> state8 = (androidx.compose.runtime.State) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.ui.Modifier modifier14 = modifier2;
                    final androidx.compose.ui.graphics.Shape shape11 = shape2;
                    final long j15 = containerColor;
                    final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function12 = function3M2355getLambda1$material3_release;
                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                            if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                                }
                                androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier14, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                                composer2.startReplaceableGroup(-1737250521);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                                boolean zChanged = composer2.changed(pullToRefreshState);
                                final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                                java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                            graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state8.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape11, true, 0L, 0L, 24, null), j15, shape11);
                                kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function13 = function12;
                                androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                                function13.invoke(pullToRefreshState3, composer2, 0);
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
                    }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    } else {
                        if (i8 != 0) {
                            modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                        }
                        if (i4 != 0) {
                            function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                        }
                        if (i6 != 0) {
                            shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                        }
                        if ((i2 & 16) != 0) {
                            containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                            i3 &= -458753;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                    }
                    composerStartRestartGroup.startReplaceableGroup(751291370);
                    androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                            {
                                super(0);
                            }

                            /* JADX WARN: Can't rename method to resolve collision */
                            @Override // kotlin.jvm.functions.Function0
                            public final java.lang.Boolean invoke() {
                                return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                            }
                        });
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final androidx.compose.runtime.State<java.lang.Boolean> state9 = (androidx.compose.runtime.State) objRememberedValue;
                    composerStartRestartGroup.endReplaceableGroup();
                    final androidx.compose.ui.Modifier modifier15 = modifier2;
                    final androidx.compose.ui.graphics.Shape shape12 = shape2;
                    final long j16 = containerColor;
                    final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function13 = function3M2355getLambda1$material3_release;
                    androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                            if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                                }
                                androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier15, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                                composer2.startReplaceableGroup(-1737250521);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                                boolean zChanged = composer2.changed(pullToRefreshState);
                                final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                                java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                                if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                            graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                        }
                                    };
                                    composer2.updateRememberedValue(objRememberedValue2);
                                }
                                composer2.endReplaceableGroup();
                                androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state9.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape12, true, 0L, 0L, 24, null), j16, shape12);
                                kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function14 = function13;
                                androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                                composer2.startReplaceableGroup(733328855);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                                androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                                composer2.startReplaceableGroup(-1323940314);
                                androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                                int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                                androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                                kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                                kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                                androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                                function14.invoke(pullToRefreshState3, composer2, 0);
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
                    }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                }
                function4 = function3M2355getLambda1$material3_release;
                shape3 = shape2;
                j3 = contentColor;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier16 = modifier2;
                    final long j17 = containerColor;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$2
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

                        public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                            androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2359PullToRefreshContainerwBJOh4Y(pullToRefreshState, modifier16, function4, shape3, j17, j3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                        }
                    });
                }
            }
            i3 |= 3072;
            shape2 = shape;
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    containerColor = j;
                    if (composerStartRestartGroup.changed(containerColor)) {
                    }
                    i3 |= i9;
                } else {
                    containerColor = j;
                }
                i3 |= i9;
            } else {
                containerColor = j;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    contentColor = j2;
                    if (composerStartRestartGroup.changed(contentColor)) {
                    }
                    i3 |= i10;
                } else {
                    contentColor = j2;
                }
                i3 |= i10;
            } else {
                contentColor = j2;
            }
            if ((74899 & i3) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                }
                composerStartRestartGroup.startReplaceableGroup(751291370);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Boolean invoke() {
                            return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final androidx.compose.runtime.State<java.lang.Boolean> state10 = (androidx.compose.runtime.State) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.ui.Modifier modifier17 = modifier2;
                final androidx.compose.ui.graphics.Shape shape13 = shape2;
                final long j18 = containerColor;
                final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function14 = function3M2355getLambda1$material3_release;
                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                        if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                            }
                            androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier17, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                            composer2.startReplaceableGroup(-1737250521);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                            boolean zChanged = composer2.changed(pullToRefreshState);
                            final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                            java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                        graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state10.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape13, true, 0L, 0L, 24, null), j18, shape13);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function15 = function14;
                            androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                            function15.invoke(pullToRefreshState3, composer2, 0);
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
                }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                }
                composerStartRestartGroup.startReplaceableGroup(751291370);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Boolean invoke() {
                            return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final androidx.compose.runtime.State<java.lang.Boolean> state11 = (androidx.compose.runtime.State) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.ui.Modifier modifier18 = modifier2;
                final androidx.compose.ui.graphics.Shape shape14 = shape2;
                final long j19 = containerColor;
                final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function15 = function3M2355getLambda1$material3_release;
                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                        if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                            }
                            androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier18, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                            composer2.startReplaceableGroup(-1737250521);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                            boolean zChanged = composer2.changed(pullToRefreshState);
                            final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                            java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                        graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state11.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape14, true, 0L, 0L, 24, null), j19, shape14);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function16 = function15;
                            androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                            function16.invoke(pullToRefreshState3, composer2, 0);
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
                }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            function4 = function3M2355getLambda1$material3_release;
            shape3 = shape2;
            j3 = contentColor;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier19 = modifier2;
                final long j110 = containerColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2359PullToRefreshContainerwBJOh4Y(pullToRefreshState, modifier19, function4, shape3, j110, j3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 384;
        function3M2355getLambda1$material3_release = function3;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                shape2 = shape;
                if (composerStartRestartGroup.changed(shape2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    containerColor = j;
                    if (composerStartRestartGroup.changed(containerColor)) {
                    }
                    i3 |= i9;
                } else {
                    containerColor = j;
                }
                i3 |= i9;
            } else {
                containerColor = j;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    contentColor = j2;
                    if (composerStartRestartGroup.changed(contentColor)) {
                    }
                    i3 |= i10;
                } else {
                    contentColor = j2;
                }
                i3 |= i10;
            } else {
                contentColor = j2;
            }
            if ((74899 & i3) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                }
                composerStartRestartGroup.startReplaceableGroup(751291370);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Boolean invoke() {
                            return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final androidx.compose.runtime.State<java.lang.Boolean> state12 = (androidx.compose.runtime.State) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.ui.Modifier modifier110 = modifier2;
                final androidx.compose.ui.graphics.Shape shape15 = shape2;
                final long j111 = containerColor;
                final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function16 = function3M2355getLambda1$material3_release;
                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                        if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                            }
                            androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier110, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                            composer2.startReplaceableGroup(-1737250521);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                            boolean zChanged = composer2.changed(pullToRefreshState);
                            final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                            java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                        graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state12.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape15, true, 0L, 0L, 24, null), j111, shape15);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function17 = function16;
                            androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                            function17.invoke(pullToRefreshState3, composer2, 0);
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
                }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                } else {
                    if (i8 != 0) {
                        modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                    }
                    if (i6 != 0) {
                        shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                    }
                    if ((i2 & 16) != 0) {
                        containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
                }
                composerStartRestartGroup.startReplaceableGroup(751291370);
                androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final java.lang.Boolean invoke() {
                            return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                        }
                    });
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final androidx.compose.runtime.State<java.lang.Boolean> state13 = (androidx.compose.runtime.State) objRememberedValue;
                composerStartRestartGroup.endReplaceableGroup();
                final androidx.compose.ui.Modifier modifier111 = modifier2;
                final androidx.compose.ui.graphics.Shape shape16 = shape2;
                final long j112 = containerColor;
                final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function17 = function3M2355getLambda1$material3_release;
                androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                        if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                            }
                            androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier111, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                            composer2.startReplaceableGroup(-1737250521);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                            boolean zChanged = composer2.changed(pullToRefreshState);
                            final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                            java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                        graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            composer2.endReplaceableGroup();
                            androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state13.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape16, true, 0L, 0L, 24, null), j112, shape16);
                            kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function18 = function17;
                            androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                            composer2.startReplaceableGroup(733328855);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                            composer2.startReplaceableGroup(-1323940314);
                            androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                            int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                            androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                            kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                            kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                            function18.invoke(pullToRefreshState3, composer2, 0);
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
                }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            }
            function4 = function3M2355getLambda1$material3_release;
            shape3 = shape2;
            j3 = contentColor;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier112 = modifier2;
                final long j113 = containerColor;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$2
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

                    public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                        androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2359PullToRefreshContainerwBJOh4Y(pullToRefreshState, modifier112, function4, shape3, j113, j3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 3072;
        shape2 = shape;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                containerColor = j;
                if (composerStartRestartGroup.changed(containerColor)) {
                }
                i3 |= i9;
            } else {
                containerColor = j;
            }
            i3 |= i9;
        } else {
            containerColor = j;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                contentColor = j2;
                if (composerStartRestartGroup.changed(contentColor)) {
                }
                i3 |= i10;
            } else {
                contentColor = j2;
            }
            i3 |= i10;
        } else {
            contentColor = j2;
        }
        if ((74899 & i3) == 74898) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                }
                if (i6 != 0) {
                    shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                }
                if ((i2 & 16) != 0) {
                    containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
            } else {
                if (i8 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                }
                if (i6 != 0) {
                    shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                }
                if ((i2 & 16) != 0) {
                    containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
            }
            composerStartRestartGroup.startReplaceableGroup(751291370);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Boolean invoke() {
                        return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final androidx.compose.runtime.State<java.lang.Boolean> state14 = (androidx.compose.runtime.State) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            final androidx.compose.ui.Modifier modifier113 = modifier2;
            final androidx.compose.ui.graphics.Shape shape17 = shape2;
            final long j114 = containerColor;
            final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function18 = function3M2355getLambda1$material3_release;
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                    if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                        }
                        androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier113, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                        composer2.startReplaceableGroup(-1737250521);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                        boolean zChanged = composer2.changed(pullToRefreshState);
                        final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                        java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                        if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                    graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state14.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape17, true, 0L, 0L, 24, null), j114, shape17);
                        kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function19 = function18;
                        androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                        function19.invoke(pullToRefreshState3, composer2, 0);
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
            }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i8 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                }
                if (i6 != 0) {
                    shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                }
                if ((i2 & 16) != 0) {
                    containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
            } else {
                if (i8 != 0) {
                    modifier2 = androidx.compose.ui.Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    function3M2355getLambda1$material3_release = androidx.compose.material3.pulltorefresh.ComposableSingletons$PullToRefreshKt.INSTANCE.m2355getLambda1$material3_release();
                }
                if (i6 != 0) {
                    shape2 = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getShape();
                }
                if ((i2 & 16) != 0) {
                    containerColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContainerColor(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    contentColor = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.getContentColor(composerStartRestartGroup, 6);
                    i3 &= -458753;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-801976958, i3, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer (PullToRefresh.kt:115)");
            }
            composerStartRestartGroup.startReplaceableGroup(751291370);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$showElevation$1$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Boolean invoke() {
                        return java.lang.Boolean.valueOf(pullToRefreshState.getVerticalOffset() > 1.0f || pullToRefreshState.isRefreshing());
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final androidx.compose.runtime.State<java.lang.Boolean> state15 = (androidx.compose.runtime.State) objRememberedValue;
            composerStartRestartGroup.endReplaceableGroup();
            final androidx.compose.ui.Modifier modifier114 = modifier2;
            final androidx.compose.ui.graphics.Shape shape18 = shape2;
            final long j115 = containerColor;
            final kotlin.jvm.functions.Function3<? super androidx.compose.material3.pulltorefresh.PullToRefreshState, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> function19 = function3M2355getLambda1$material3_release;
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(androidx.compose.material3.ContentColorKt.getLocalContentColor().provides(androidx.compose.ui.graphics.Color.m3464boximpl(contentColor)), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(composerStartRestartGroup, 935555266, true, new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                    androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "C125@5506L89,122@5394L568:PullToRefresh.kt#djiw08");
                    if ((i11 & 3) != 2 || !composer2.getSkipping()) {
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(935555266, i11, -1, "androidx.compose.material3.pulltorefresh.PullToRefreshContainer.<anonymous> (PullToRefresh.kt:122)");
                        }
                        androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(modifier114, androidx.compose.material3.pulltorefresh.PullToRefreshKt.getSpinnerContainerSize());
                        composer2.startReplaceableGroup(-1737250521);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(remember):PullToRefresh.kt#9igjgp");
                        boolean zChanged = composer2.changed(pullToRefreshState);
                        final androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState2 = pullToRefreshState;
                        java.lang.Object objRememberedValue2 = composer2.rememberedValue();
                        if (zChanged || objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$1$1$1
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
                                    graphicsLayerScope.setTranslationY(pullToRefreshState2.getVerticalOffset() - androidx.compose.ui.geometry.Size.m3299getHeightimpl(graphicsLayerScope.getSize()));
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        composer2.endReplaceableGroup();
                        androidx.compose.ui.Modifier modifierM272backgroundbw27NRU = androidx.compose.foundation.BackgroundKt.m272backgroundbw27NRU(androidx.compose.ui.draw.ShadowKt.m3146shadows4CzXII$default(androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue2), state15.getValue().booleanValue() ? androidx.compose.material3.pulltorefresh.PullToRefreshKt.Elevation : androidx.compose.ui.unit.Dp.m5795constructorimpl(0), shape18, true, 0L, 0L, 24, null), j115, shape18);
                        kotlin.jvm.functions.Function3<androidx.compose.material3.pulltorefresh.PullToRefreshState, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function110 = function19;
                        androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState3 = pullToRefreshState;
                        composer2.startReplaceableGroup(733328855);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        androidx.compose.ui.layout.MeasurePolicy measurePolicyRememberBoxMeasurePolicy = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.INSTANCE.getTopStart(), false, composer2, 0);
                        composer2.startReplaceableGroup(-1323940314);
                        androidx.compose.runtime.ComposerKt.sourceInformation(composer2, "CC(Layout)P(!1,2)77@3132L23,79@3222L420:Layout.kt#80mrfh");
                        int currentCompositeKeyHash = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                        androidx.compose.runtime.CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        kotlin.jvm.functions.Function0<androidx.compose.ui.node.ComposeUiNode> constructor = androidx.compose.ui.node.ComposeUiNode.INSTANCE.getConstructor();
                        kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> function3ModifierMaterializerOf = androidx.compose.ui.layout.LayoutKt.modifierMaterializerOf(modifierM272backgroundbw27NRU);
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
                        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer2, 874077558, "C136@5936L16:PullToRefresh.kt#djiw08");
                        function110.invoke(pullToRefreshState3, composer2, 0);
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
            }), composerStartRestartGroup, androidx.compose.runtime.ProvidedValue.$stable | 48);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        function4 = function3M2355getLambda1$material3_release;
        shape3 = shape2;
        j3 = contentColor;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier115 = modifier2;
            final long j116 = containerColor;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$PullToRefreshContainer$2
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

                public final void invoke(androidx.compose.runtime.Composer composer2, int i11) {
                    androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2359PullToRefreshContainerwBJOh4Y(pullToRefreshState, modifier115, function4, shape3, j116, j3, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: rememberPullToRefreshState--orJrPs, reason: not valid java name */
    public static final androidx.compose.material3.pulltorefresh.PullToRefreshState m2365rememberPullToRefreshStateorJrPs(float f, final kotlin.jvm.functions.Function0<java.lang.Boolean> function0, androidx.compose.runtime.Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1935213334);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberPullToRefreshState)P(1:c#ui.unit.Dp)253@9584L7,261@9888L176,255@9680L384:PullToRefresh.kt#djiw08");
        if ((i2 & 1) != 0) {
            f = androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.INSTANCE.m2357getPositionalThresholdD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            function0 = new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$rememberPullToRefreshState$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final java.lang.Boolean invoke() {
                    return true;
                }
            };
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1935213334, i, -1, "androidx.compose.material3.pulltorefresh.rememberPullToRefreshState (PullToRefresh.kt:252)");
        }
        androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.ui.unit.Density> localDensity = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity();
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
        java.lang.Object objConsume = composer.consume(localDensity);
        androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(composer);
        final float fMo377toPx0680j_4 = ((androidx.compose.ui.unit.Density) objConsume).mo377toPx0680j_4(f);
        java.lang.Object[] objArr = {java.lang.Float.valueOf(fMo377toPx0680j_4), function0};
        androidx.compose.runtime.saveable.Saver<androidx.compose.material3.pulltorefresh.PullToRefreshState, java.lang.Boolean> Saver = androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.INSTANCE.Saver(fMo377toPx0680j_4, function0);
        composer.startReplaceableGroup(804873447);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):PullToRefresh.kt#9igjgp");
        boolean zChanged = ((((i & 112) ^ 48) > 32 && composer.changed(function0)) || (i & 48) == 32) | composer.changed(fMo377toPx0680j_4);
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (kotlin.jvm.functions.Function0) new kotlin.jvm.functions.Function0<androidx.compose.material3.pulltorefresh.PullToRefreshState>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$rememberPullToRefreshState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final androidx.compose.material3.pulltorefresh.PullToRefreshState invoke() {
                    return new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl(false, fMo377toPx0680j_4, function0);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        composer.endReplaceableGroup();
        androidx.compose.material3.pulltorefresh.PullToRefreshState pullToRefreshState = (androidx.compose.material3.pulltorefresh.PullToRefreshState) androidx.compose.runtime.saveable.RememberSaveableKt.m3091rememberSaveable(objArr, (androidx.compose.runtime.saveable.Saver) Saver, (java.lang.String) null, (kotlin.jvm.functions.Function0) objRememberedValue, composer, 0, 4);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return pullToRefreshState;
    }

    public static /* synthetic */ androidx.compose.material3.pulltorefresh.PullToRefreshState PullToRefreshState$default(float f, boolean z, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function0 = new kotlin.jvm.functions.Function0<java.lang.Boolean>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt.PullToRefreshState.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final java.lang.Boolean invoke() {
                    return true;
                }
            };
        }
        return PullToRefreshState(f, z, function0);
    }

    public static final androidx.compose.material3.pulltorefresh.PullToRefreshState PullToRefreshState(float f, boolean z, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
        return new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl(z, f, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: CircularArrowProgressIndicator-RPmYEkk, reason: not valid java name */
    public static final void m2358CircularArrowProgressIndicatorRPmYEkk(final kotlin.jvm.functions.Function0<java.lang.Float> function0, final long j, androidx.compose.runtime.Composer composer, final int i) {
        int i2;
        androidx.compose.runtime.Composer composer2;
        androidx.compose.runtime.Composer composer3;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(-569718810);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(CircularArrowProgressIndicator)P(1,0:c#ui.graphics.Color)428@15876L61,430@16038L88,433@16148L74,436@16300L118,441@16456L443,434@16227L672:PullToRefresh.kt#djiw08");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerStartRestartGroup.getSkipping()) {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-569718810, i2, -1, "androidx.compose.material3.pulltorefresh.CircularArrowProgressIndicator (PullToRefresh.kt:427)");
            }
            composerStartRestartGroup.startReplaceableGroup(-656076138);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
            java.lang.Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            java.lang.Object obj = objRememberedValue;
            if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                androidx.compose.ui.graphics.Path Path = androidx.compose.ui.graphics.AndroidPath_androidKt.Path();
                Path.mo3367setFillTypeoQ8Xj4U(androidx.compose.ui.graphics.PathFillType.INSTANCE.m3756getEvenOddRgk1Os());
                composerStartRestartGroup.updateRememberedValue(Path);
                obj = Path;
            }
            final androidx.compose.ui.graphics.Path path = (androidx.compose.ui.graphics.Path) obj;
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.startReplaceableGroup(-656075976);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
            java.lang.Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new kotlin.jvm.functions.Function0<java.lang.Float>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$targetAlpha$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final java.lang.Float invoke() {
                        return java.lang.Float.valueOf(function0.invoke().floatValue() < 1.0f ? 0.3f : 1.0f);
                    }
                });
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceableGroup();
            final androidx.compose.runtime.State<java.lang.Float> stateAnimateFloatAsState = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(CircularArrowProgressIndicator_RPmYEkk$lambda$6((androidx.compose.runtime.State) objRememberedValue2), AlphaTween, 0.0f, null, null, composerStartRestartGroup, 48, 28);
            androidx.compose.ui.Modifier.Companion companion = androidx.compose.ui.Modifier.INSTANCE;
            composerStartRestartGroup.startReplaceableGroup(-656075714);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            java.lang.Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue3 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.semantics.SemanticsPropertyReceiver, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$1$1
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
                        androidx.compose.ui.semantics.SemanticsPropertiesKt.setProgressBarRangeInfo(semanticsPropertyReceiver, new androidx.compose.ui.semantics.ProgressBarRangeInfo(function0.invoke().floatValue(), kotlin.ranges.RangesKt.rangeTo(0.0f, 1.0f), 0));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.Modifier modifierM675size3ABfNKs = androidx.compose.foundation.layout.SizeKt.m675size3ABfNKs(androidx.compose.ui.semantics.SemanticsModifierKt.semantics(companion, true, (kotlin.jvm.functions.Function1) objRememberedValue3), SpinnerSize);
            composerStartRestartGroup.startReplaceableGroup(-656075558);
            androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):PullToRefresh.kt#9igjgp");
            boolean zChanged = (i3 == 4) | composerStartRestartGroup.changed(stateAnimateFloatAsState) | ((i2 & 112) == 32) | composerStartRestartGroup.changedInstance(path);
            java.lang.Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue4 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                androidx.compose.runtime.Composer composer4 = composerStartRestartGroup;
                objRememberedValue4 = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$2$1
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
                        androidx.compose.material3.pulltorefresh.ArrowValues ArrowValues = androidx.compose.material3.pulltorefresh.PullToRefreshKt.ArrowValues(function0.invoke().floatValue());
                        float fFloatValue = stateAnimateFloatAsState.getValue().floatValue();
                        float rotation = ArrowValues.getRotation();
                        long j2 = j;
                        androidx.compose.ui.graphics.Path path2 = path;
                        long jMo4022getCenterF1C5BW0 = drawScope.mo4022getCenterF1C5BW0();
                        androidx.compose.ui.graphics.drawscope.DrawContext drawContext = drawScope.getDrawContext();
                        long jMo3948getSizeNHjbRc = drawContext.mo3948getSizeNHjbRc();
                        drawContext.getCanvas().save();
                        drawContext.getTransform().mo3954rotateUv8p0NA(rotation, jMo4022getCenterF1C5BW0);
                        androidx.compose.ui.geometry.Rect rectM3272Rect3MmeM6k = androidx.compose.ui.geometry.RectKt.m3272Rect3MmeM6k(androidx.compose.ui.geometry.SizeKt.m3312getCenteruvyYCjk(drawScope.mo4023getSizeNHjbRc()), drawScope.mo377toPx0680j_4(androidx.compose.material3.pulltorefresh.PullToRefreshKt.ArcRadius) + (drawScope.mo377toPx0680j_4(androidx.compose.material3.pulltorefresh.PullToRefreshKt.StrokeWidth) / 2.0f));
                        androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2364drawCircularIndicatorKzyDr3Q(drawScope, j2, fFloatValue, ArrowValues, rectM3272Rect3MmeM6k, androidx.compose.material3.pulltorefresh.PullToRefreshKt.StrokeWidth);
                        androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2363drawArrowuDrxG_w(drawScope, path2, rectM3272Rect3MmeM6k, j2, fFloatValue, ArrowValues, androidx.compose.material3.pulltorefresh.PullToRefreshKt.StrokeWidth);
                        drawContext.getCanvas().restore();
                        drawContext.mo3949setSizeuvyYCjk(jMo3948getSizeNHjbRc);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue4);
                composer2 = composer4;
            } else {
                composer2 = composerStartRestartGroup;
            }
            composer2.endReplaceableGroup();
            androidx.compose.foundation.CanvasKt.Canvas(modifierM675size3ABfNKs, (kotlin.jvm.functions.Function1) objRememberedValue4, composer2, 0);
            composer3 = composer2;
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
                composer3 = composer2;
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            composer3 = composerStartRestartGroup;
        }
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.material3.pulltorefresh.PullToRefreshKt$CircularArrowProgressIndicator$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer composer5, java.lang.Integer num) {
                    invoke(composer5, num.intValue());
                    return kotlin.Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.Composer composer5, int i4) {
                    androidx.compose.material3.pulltorefresh.PullToRefreshKt.m2358CircularArrowProgressIndicatorRPmYEkk(function0, j, composer5, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawCircularIndicator-KzyDr3Q, reason: not valid java name */
    public static final void m2364drawCircularIndicatorKzyDr3Q(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, long j, float f, androidx.compose.material3.pulltorefresh.ArrowValues arrowValues, androidx.compose.ui.geometry.Rect rect, float f2) {
        androidx.compose.ui.graphics.drawscope.DrawScope.m4003drawArcyD3GUKo$default(drawScope, j, arrowValues.getStartAngle(), arrowValues.getEndAngle() - arrowValues.getStartAngle(), false, rect.m3268getTopLeftF1C5BW0(), rect.m3266getSizeNHjbRc(), f, new androidx.compose.ui.graphics.drawscope.Stroke(drawScope.mo377toPx0680j_4(f2), 0.0f, androidx.compose.ui.graphics.StrokeCap.INSTANCE.m3826getButtKaPHkGw(), 0, null, 26, null), null, 0, com.google.android.material.internal.ViewUtils.EDGE_TO_EDGE_FLAGS, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.material3.pulltorefresh.ArrowValues ArrowValues(float f) {
        float fMax = (java.lang.Math.max(java.lang.Math.min(1.0f, f) - 0.4f, 0.0f) * 5) / 3;
        float fCoerceIn = kotlin.ranges.RangesKt.coerceIn(java.lang.Math.abs(f) - 1.0f, 0.0f, 2.0f);
        float fPow = (((0.4f * fMax) - 0.25f) + (fCoerceIn - (((float) java.lang.Math.pow(fCoerceIn, 2)) / 4))) * 0.5f;
        float f2 = 360;
        return new androidx.compose.material3.pulltorefresh.ArrowValues(fPow, fPow * f2, ((0.8f * fMax) + fPow) * f2, java.lang.Math.min(1.0f, fMax));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: drawArrow-uDrxG_w, reason: not valid java name */
    public static final void m2363drawArrowuDrxG_w(androidx.compose.ui.graphics.drawscope.DrawScope drawScope, androidx.compose.ui.graphics.Path path, androidx.compose.ui.geometry.Rect rect, long j, float f, androidx.compose.material3.pulltorefresh.ArrowValues arrowValues, float f2) {
        path.reset();
        path.moveTo(0.0f, 0.0f);
        float f3 = ArrowWidth;
        path.lineTo((drawScope.mo377toPx0680j_4(f3) * arrowValues.getScale()) / 2, drawScope.mo377toPx0680j_4(ArrowHeight) * arrowValues.getScale());
        path.lineTo(drawScope.mo377toPx0680j_4(f3) * arrowValues.getScale(), 0.0f);
        path.mo3369translatek4lQ0M(androidx.compose.ui.geometry.OffsetKt.Offset(((java.lang.Math.min(rect.getWidth(), rect.getHeight()) / 2.0f) + androidx.compose.ui.geometry.Offset.m3233getXimpl(rect.m3263getCenterF1C5BW0())) - ((drawScope.mo377toPx0680j_4(f3) * arrowValues.getScale()) / 2.0f), androidx.compose.ui.geometry.Offset.m3234getYimpl(rect.m3263getCenterF1C5BW0()) - drawScope.mo377toPx0680j_4(f2)));
        float endAngle = arrowValues.getEndAngle() - drawScope.mo377toPx0680j_4(f2);
        long jMo4022getCenterF1C5BW0 = drawScope.mo4022getCenterF1C5BW0();
        androidx.compose.ui.graphics.drawscope.DrawContext drawContext = drawScope.getDrawContext();
        long jMo3948getSizeNHjbRc = drawContext.mo3948getSizeNHjbRc();
        drawContext.getCanvas().save();
        drawContext.getTransform().mo3954rotateUv8p0NA(endAngle, jMo4022getCenterF1C5BW0);
        androidx.compose.ui.graphics.drawscope.DrawScope.m4014drawPathLG529CI$default(drawScope, path, j, f, new androidx.compose.ui.graphics.drawscope.Stroke(drawScope.mo377toPx0680j_4(f2), 0.0f, 0, 0, null, 30, null), null, 0, 48, null);
        drawContext.getCanvas().restore();
        drawContext.mo3949setSizeuvyYCjk(jMo3948getSizeNHjbRc);
    }

    private static final float CircularArrowProgressIndicator_RPmYEkk$lambda$6(androidx.compose.runtime.State<java.lang.Float> state) {
        return state.getValue().floatValue();
    }
}
