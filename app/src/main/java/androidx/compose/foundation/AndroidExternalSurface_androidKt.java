package androidx.compose.foundation;

/* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a]\u0010\u0010\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0002\b\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\r\u0010\u0016\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010\u0018\u001a\r\u0010\u0019\u001a\u00020\u001aH\u0003¢\u0006\u0002\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"AndroidEmbeddedExternalSurface", "", "modifier", "Landroidx/compose/ui/Modifier;", "isOpaque", "", "surfaceSize", "Landroidx/compose/ui/unit/IntSize;", "transform", "Landroidx/compose/ui/graphics/Matrix;", "onInit", "Lkotlin/Function1;", "Landroidx/compose/foundation/AndroidExternalSurfaceScope;", "Lkotlin/ExtensionFunctionType;", "AndroidEmbeddedExternalSurface-sv6N_fY", "(Landroidx/compose/ui/Modifier;ZJ[FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "AndroidExternalSurface", "zOrder", "Landroidx/compose/foundation/AndroidExternalSurfaceZOrder;", "isSecure", "AndroidExternalSurface-58FFMhA", "(Landroidx/compose/ui/Modifier;ZJIZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "rememberAndroidEmbeddedExternalSurfaceState", "Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "rememberAndroidExternalSurfaceState", "Landroidx/compose/foundation/AndroidExternalSurfaceState;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/AndroidExternalSurfaceState;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidExternalSurface_androidKt {
    private static final androidx.compose.foundation.AndroidExternalSurfaceState rememberAndroidExternalSurfaceState(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-873615933);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberAndroidExternalSurfaceState)190@7150L24,191@7186L47:AndroidExternalSurface.android.kt#71ulvw");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-873615933, i, -1, "androidx.compose.foundation.rememberAndroidExternalSurfaceState (AndroidExternalSurface.android.kt:189)");
        }
        composer.startReplaceableGroup(773894976);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
        composer.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composer));
            composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            objRememberedValue = compositionScopedCoroutineScopeCanceller;
        }
        composer.endReplaceableGroup();
        kotlinx.coroutines.CoroutineScope coroutineScope = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
        java.lang.Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new androidx.compose.foundation.AndroidExternalSurfaceState(coroutineScope);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = (androidx.compose.foundation.AndroidExternalSurfaceState) objRememberedValue2;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return androidExternalSurfaceState;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0159  */
    /* JADX WARN: Code duplicated, block: B:104:0x0161  */
    /* JADX WARN: Code duplicated, block: B:107:0x0190  */
    /* JADX WARN: Code duplicated, block: B:111:0x019e  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec A[PHI: r0 r2 r4 r6 r12
  0x00ec: PHI (r0v8 androidx.compose.ui.Modifier) = (r0v4 androidx.compose.ui.Modifier), (r0v11 androidx.compose.ui.Modifier) binds: [B:95:0x0113, B:81:0x00ea] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r2v11 long) = (r2v3 long), (r2v12 long) binds: [B:95:0x0113, B:81:0x00ea] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r4v19 int) = (r4v15 int), (r4v20 int) binds: [B:95:0x0113, B:81:0x00ea] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r6v7 boolean) = (r6v3 boolean), (r6v2 boolean) binds: [B:95:0x0113, B:81:0x00ea] A[DONT_GENERATE, DONT_INLINE]
  0x00ec: PHI (r12v8 int) = (r12v3 int), (r12v2 int) binds: [B:95:0x0113, B:81:0x00ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:91:0x0100  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0115  */
    /* JADX WARN: Code duplicated, block: B:99:0x0120  */
    /* JADX INFO: renamed from: AndroidExternalSurface-58FFMhA, reason: not valid java name */
    public static final void m269AndroidExternalSurface58FFMhA(androidx.compose.ui.Modifier modifier, boolean z, long j, int i, boolean z2, final kotlin.jvm.functions.Function1<? super androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function1, androidx.compose.runtime.Composer composer, final int i2, final int i3) {
        androidx.compose.ui.Modifier modifier2;
        int i4;
        boolean z3;
        long jM5970getZeroYbymL2g;
        int i5;
        int iM265getBehindB_4ceCc;
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        androidx.compose.ui.Modifier.Companion companion;
        long j2;
        boolean z5;
        int i10;
        final int i11;
        boolean zChanged;
        java.lang.Object objRememberedValue;
        final boolean z6;
        final boolean z7;
        final int i12;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(640888974);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(AndroidExternalSurface)P(2!1,4:c#ui.unit.IntSize,5:c#foundation.AndroidExternalSurfaceZOrder)288@12167L37,290@12210L1032:AndroidExternalSurface.android.kt#71ulvw");
        int i13 = i3 & 1;
        if (i13 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 14) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 == 0) {
            if ((i2 & 112) == 0) {
                z3 = z;
                i4 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
            }
            if ((i2 & 896) == 0) {
                if ((i3 & 4) == 0) {
                    jM5970getZeroYbymL2g = j;
                    int i15 = composerStartRestartGroup.changed(jM5970getZeroYbymL2g) ? 256 : 128;
                    i4 |= i15;
                } else {
                    jM5970getZeroYbymL2g = j;
                }
                i4 |= i15;
            } else {
                jM5970getZeroYbymL2g = j;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 7168) == 0) {
                    iM265getBehindB_4ceCc = i;
                    if (composerStartRestartGroup.changed(iM265getBehindB_4ceCc)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((57344 & i2) == 0) {
                        z4 = z2;
                        if (composerStartRestartGroup.changed(z4)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i3 & 32) != 0) {
                        if ((458752 & i2) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                        }
                        if ((374491 & i4) == 74898 || !composerStartRestartGroup.getSkipping()) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                if (i13 != 0) {
                                    companion = androidx.compose.ui.Modifier.INSTANCE;
                                } else {
                                    companion = modifier2;
                                }
                                if (i14 != 0) {
                                    z3 = true;
                                }
                                if ((i3 & 4) != 0) {
                                    i4 &= -897;
                                    jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                                }
                                if (i5 != 0) {
                                    iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                                }
                                j2 = jM5970getZeroYbymL2g;
                                if (i7 != 0) {
                                    z5 = false;
                                }
                                i10 = i4;
                                i11 = iM265getBehindB_4ceCc;
                                composerStartRestartGroup.endDefaults();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                                }
                                final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                                kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function2 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final android.view.SurfaceView invoke(android.content.Context context) {
                                        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function3 = function1;
                                        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState;
                                        function3.invoke(androidExternalSurfaceState);
                                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                        return surfaceView;
                                    }
                                };
                                androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$2 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(android.view.SurfaceView surfaceView) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                        invoke2(surfaceView);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                };
                                composerStartRestartGroup.startReplaceableGroup(1187629681);
                                zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!zChanged || objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
                                    final long j3 = j2;
                                    final boolean z8 = z3;
                                    final boolean z9 = z5;
                                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                            invoke2(surfaceView);
                                            return kotlin.Unit.INSTANCE;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                        public final void invoke2(android.view.SurfaceView surfaceView) {
                                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j3, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j3), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j3));
                                            } else {
                                                surfaceView.getHolder().setSizeFromLayout();
                                            }
                                            surfaceView.getHolder().setFormat(z8 ? -1 : -3);
                                            int i16 = i11;
                                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                                surfaceView.setZOrderOnTop(false);
                                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                                surfaceView.setZOrderMediaOverlay(true);
                                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                                surfaceView.setZOrderOnTop(true);
                                            }
                                            surfaceView.setSecure(z9);
                                        }
                                    };
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                composerStartRestartGroup.endReplaceableGroup();
                                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function2, companion, androidExternalSurface_androidKt$AndroidExternalSurface$2, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                                jM5970getZeroYbymL2g = j2;
                                z6 = z3;
                                modifier2 = companion;
                                z7 = z5;
                                i12 = i11;
                            } else {
                                composerStartRestartGroup.skipToGroupEnd();
                                if ((i3 & 4) != 0) {
                                    i4 &= -897;
                                }
                                companion = modifier2;
                                j2 = jM5970getZeroYbymL2g;
                            }
                            z5 = z4;
                            i10 = i4;
                            i11 = iM265getBehindB_4ceCc;
                            composerStartRestartGroup.endDefaults();
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                            }
                            final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState2 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                            kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function3 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final android.view.SurfaceView invoke(android.content.Context context) {
                                    android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                    kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function4 = function1;
                                    androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState2;
                                    function4.invoke(androidExternalSurfaceState);
                                    surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                    return surfaceView;
                                }
                            };
                            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$3 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.startReplaceableGroup(1187629681);
                            zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged) {
                                final long j4 = j2;
                                final boolean z10 = z3;
                                final boolean z11 = z5;
                                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                        invoke2(surfaceView);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(android.view.SurfaceView surfaceView) {
                                        if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j4, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                            surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j4), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j4));
                                        } else {
                                            surfaceView.getHolder().setSizeFromLayout();
                                        }
                                        surfaceView.getHolder().setFormat(z10 ? -1 : -3);
                                        int i16 = i11;
                                        if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                            surfaceView.setZOrderOnTop(false);
                                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                            surfaceView.setZOrderMediaOverlay(true);
                                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                            surfaceView.setZOrderOnTop(true);
                                        }
                                        surfaceView.setSecure(z11);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                final long j5 = j2;
                                final boolean z12 = z3;
                                final boolean z13 = z5;
                                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                        invoke2(surfaceView);
                                        return kotlin.Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(android.view.SurfaceView surfaceView) {
                                        if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j5, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                            surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j5), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j5));
                                        } else {
                                            surfaceView.getHolder().setSizeFromLayout();
                                        }
                                        surfaceView.getHolder().setFormat(z12 ? -1 : -3);
                                        int i16 = i11;
                                        if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                            surfaceView.setZOrderOnTop(false);
                                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                            surfaceView.setZOrderMediaOverlay(true);
                                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                            surfaceView.setZOrderOnTop(true);
                                        }
                                        surfaceView.setSecure(z13);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            composerStartRestartGroup.endReplaceableGroup();
                            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function3, companion, androidExternalSurface_androidKt$AndroidExternalSurface$3, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                androidx.compose.runtime.ComposerKt.traceEventEnd();
                            }
                            jM5970getZeroYbymL2g = j2;
                            z6 = z3;
                            modifier2 = companion;
                            z7 = z5;
                            i12 = i11;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            z6 = z3;
                            i12 = iM265getBehindB_4ceCc;
                            z7 = z4;
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            final androidx.compose.ui.Modifier modifier3 = modifier2;
                            final long j6 = jM5970getZeroYbymL2g;
                            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                                    androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier3, z6, j6, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                                }
                            });
                        }
                    }
                    i9 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    i4 |= i9;
                    if ((374491 & i4) == 74898) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        } else {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        }
                        i10 = i4;
                        i11 = iM265getBehindB_4ceCc;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState3 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                        kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function4 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final android.view.SurfaceView invoke(android.content.Context context) {
                                android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function5 = function1;
                                androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState3;
                                function5.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$4 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(1187629681);
                        zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            final long j7 = j2;
                            final boolean z14 = z3;
                            final boolean z15 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j7, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j7), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j7));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z14 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z15);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j8 = j2;
                            final boolean z16 = z3;
                            final boolean z17 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j8, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j8), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j8));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z16 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z17);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function4, companion, androidExternalSurface_androidKt$AndroidExternalSurface$4, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        jM5970getZeroYbymL2g = j2;
                        z6 = z3;
                        modifier2 = companion;
                        z7 = z5;
                        i12 = i11;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        } else {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        }
                        i10 = i4;
                        i11 = iM265getBehindB_4ceCc;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState4 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                        kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function5 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final android.view.SurfaceView invoke(android.content.Context context) {
                                android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function6 = function1;
                                androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState4;
                                function6.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$5 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(1187629681);
                        zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            final long j9 = j2;
                            final boolean z18 = z3;
                            final boolean z19 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j9, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j9), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j9));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z18 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z19);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j10 = j2;
                            final boolean z110 = z3;
                            final boolean z111 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j10, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j10), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j10));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z110 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z111);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function5, companion, androidExternalSurface_androidKt$AndroidExternalSurface$5, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        jM5970getZeroYbymL2g = j2;
                        z6 = z3;
                        modifier2 = companion;
                        z7 = z5;
                        i12 = i11;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier4 = modifier2;
                        final long j11 = jM5970getZeroYbymL2g;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                                androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier4, z6, j11, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i4 |= 24576;
                z4 = z2;
                if ((i3 & 32) != 0) {
                    if ((458752 & i2) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if ((374491 & i4) == 74898) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        } else {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        }
                        i10 = i4;
                        i11 = iM265getBehindB_4ceCc;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState5 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                        kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function6 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final android.view.SurfaceView invoke(android.content.Context context) {
                                android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function7 = function1;
                                androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState5;
                                function7.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$6 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(1187629681);
                        zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            final long j12 = j2;
                            final boolean z112 = z3;
                            final boolean z113 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j12, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j12), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j12));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z112 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z113);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j13 = j2;
                            final boolean z114 = z3;
                            final boolean z115 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j13, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j13), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j13));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z114 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z115);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function6, companion, androidExternalSurface_androidKt$AndroidExternalSurface$6, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        jM5970getZeroYbymL2g = j2;
                        z6 = z3;
                        modifier2 = companion;
                        z7 = z5;
                        i12 = i11;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        } else {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        }
                        i10 = i4;
                        i11 = iM265getBehindB_4ceCc;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState6 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                        kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function7 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final android.view.SurfaceView invoke(android.content.Context context) {
                                android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function8 = function1;
                                androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState6;
                                function8.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$7 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(1187629681);
                        zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            final long j14 = j2;
                            final boolean z116 = z3;
                            final boolean z117 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j14, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j14), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j14));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z116 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z117);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j15 = j2;
                            final boolean z118 = z3;
                            final boolean z119 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j15, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j15), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j15));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z118 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z119);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function7, companion, androidExternalSurface_androidKt$AndroidExternalSurface$7, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        jM5970getZeroYbymL2g = j2;
                        z6 = z3;
                        modifier2 = companion;
                        z7 = z5;
                        i12 = i11;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier5 = modifier2;
                        final long j16 = jM5970getZeroYbymL2g;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                                androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier5, z6, j16, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i9 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i4 |= i9;
                if ((374491 & i4) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState7 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function8 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function9 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState7;
                            function9.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$8 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j17 = j2;
                        final boolean z1110 = z3;
                        final boolean z1111 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j17, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j17), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j17));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z1110 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1111);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j18 = j2;
                        final boolean z1112 = z3;
                        final boolean z1113 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j18, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j18), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j18));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z1112 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1113);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function8, companion, androidExternalSurface_androidKt$AndroidExternalSurface$8, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState8 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function9 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function10 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState8;
                            function10.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$9 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j19 = j2;
                        final boolean z1114 = z3;
                        final boolean z1115 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j19, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j19), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j19));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z1114 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1115);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j110 = j2;
                        final boolean z1116 = z3;
                        final boolean z1117 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j110, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j110), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j110));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z1116 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1117);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function9, companion, androidExternalSurface_androidKt$AndroidExternalSurface$9, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier6 = modifier2;
                    final long j111 = jM5970getZeroYbymL2g;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                            androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier6, z6, j111, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 3072;
            iM265getBehindB_4ceCc = i;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((57344 & i2) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i3 & 32) != 0) {
                    if ((458752 & i2) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if ((374491 & i4) == 74898) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        } else {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        }
                        i10 = i4;
                        i11 = iM265getBehindB_4ceCc;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState9 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                        kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function10 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final android.view.SurfaceView invoke(android.content.Context context) {
                                android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function11 = function1;
                                androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState9;
                                function11.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$10 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(1187629681);
                        zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            final long j112 = j2;
                            final boolean z1118 = z3;
                            final boolean z1119 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j112, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j112), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j112));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z1118 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z1119);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j113 = j2;
                            final boolean z11110 = z3;
                            final boolean z11111 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j113, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j113), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j113));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z11110 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z11111);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function10, companion, androidExternalSurface_androidKt$AndroidExternalSurface$10, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        jM5970getZeroYbymL2g = j2;
                        z6 = z3;
                        modifier2 = companion;
                        z7 = z5;
                        i12 = i11;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        } else {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        }
                        i10 = i4;
                        i11 = iM265getBehindB_4ceCc;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState10 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                        kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function11 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final android.view.SurfaceView invoke(android.content.Context context) {
                                android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function12 = function1;
                                androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState10;
                                function12.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$11 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(1187629681);
                        zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            final long j114 = j2;
                            final boolean z11112 = z3;
                            final boolean z11113 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j114, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j114), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j114));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z11112 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z11113);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j115 = j2;
                            final boolean z11114 = z3;
                            final boolean z11115 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j115, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j115), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j115));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z11114 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z11115);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function11, companion, androidExternalSurface_androidKt$AndroidExternalSurface$11, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        jM5970getZeroYbymL2g = j2;
                        z6 = z3;
                        modifier2 = companion;
                        z7 = z5;
                        i12 = i11;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier7 = modifier2;
                        final long j116 = jM5970getZeroYbymL2g;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                                androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier7, z6, j116, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i9 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i4 |= i9;
                if ((374491 & i4) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState11 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function12 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function13 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState11;
                            function13.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$12 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j117 = j2;
                        final boolean z11116 = z3;
                        final boolean z11117 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j117, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j117), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j117));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z11116 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z11117);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j118 = j2;
                        final boolean z11118 = z3;
                        final boolean z11119 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j118, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j118), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j118));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z11118 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z11119);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function12, companion, androidExternalSurface_androidKt$AndroidExternalSurface$12, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState12 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function13 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function14 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState12;
                            function14.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$13 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j119 = j2;
                        final boolean z111110 = z3;
                        final boolean z111111 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j119, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j119), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j119));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111110 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111111);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j1110 = j2;
                        final boolean z111112 = z3;
                        final boolean z111113 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1110, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1110), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1110));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111112 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111113);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function13, companion, androidExternalSurface_androidKt$AndroidExternalSurface$13, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier8 = modifier2;
                    final long j1111 = jM5970getZeroYbymL2g;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                            androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier8, z6, j1111, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 24576;
            z4 = z2;
            if ((i3 & 32) != 0) {
                if ((458752 & i2) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if ((374491 & i4) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState13 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function14 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function15 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState13;
                            function15.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$14 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j1112 = j2;
                        final boolean z111114 = z3;
                        final boolean z111115 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1112, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1112), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1112));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111114 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111115);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j1113 = j2;
                        final boolean z111116 = z3;
                        final boolean z111117 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1113, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1113), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1113));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111116 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111117);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function14, companion, androidExternalSurface_androidKt$AndroidExternalSurface$14, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState14 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function15 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function16 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState14;
                            function16.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$15 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j1114 = j2;
                        final boolean z111118 = z3;
                        final boolean z111119 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1114, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1114), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1114));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111118 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111119);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j1115 = j2;
                        final boolean z1111110 = z3;
                        final boolean z1111111 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1115, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1115), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1115));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z1111110 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1111111);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function15, companion, androidExternalSurface_androidKt$AndroidExternalSurface$15, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier9 = modifier2;
                    final long j1116 = jM5970getZeroYbymL2g;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                            androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier9, z6, j1116, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i9 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i4 |= i9;
            if ((374491 & i4) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                i10 = i4;
                i11 = iM265getBehindB_4ceCc;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState15 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function16 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final android.view.SurfaceView invoke(android.content.Context context) {
                        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function17 = function1;
                        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState15;
                        function17.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$16 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(1187629681);
                zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j1117 = j2;
                    final boolean z1111112 = z3;
                    final boolean z1111113 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1117, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1117), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1117));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111112 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111113);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j1118 = j2;
                    final boolean z1111114 = z3;
                    final boolean z1111115 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1118, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1118), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1118));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111114 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111115);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function16, companion, androidExternalSurface_androidKt$AndroidExternalSurface$16, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                jM5970getZeroYbymL2g = j2;
                z6 = z3;
                modifier2 = companion;
                z7 = z5;
                i12 = i11;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                i10 = i4;
                i11 = iM265getBehindB_4ceCc;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState16 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function17 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final android.view.SurfaceView invoke(android.content.Context context) {
                        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function18 = function1;
                        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState16;
                        function18.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$17 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(1187629681);
                zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j1119 = j2;
                    final boolean z1111116 = z3;
                    final boolean z1111117 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1119, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1119), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1119));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111116 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111117);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j11110 = j2;
                    final boolean z1111118 = z3;
                    final boolean z1111119 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11110, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11110), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11110));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111118 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111119);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function17, companion, androidExternalSurface_androidKt$AndroidExternalSurface$17, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                jM5970getZeroYbymL2g = j2;
                z6 = z3;
                modifier2 = companion;
                z7 = z5;
                i12 = i11;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier10 = modifier2;
                final long j11111 = jM5970getZeroYbymL2g;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                        androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier10, z6, j11111, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 48;
        z3 = z;
        if ((i2 & 896) == 0) {
            if ((i3 & 4) == 0) {
                jM5970getZeroYbymL2g = j;
                if (composerStartRestartGroup.changed(jM5970getZeroYbymL2g)) {
                }
                i4 |= i15;
            } else {
                jM5970getZeroYbymL2g = j;
            }
            i4 |= i15;
        } else {
            jM5970getZeroYbymL2g = j;
        }
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 7168) == 0) {
                iM265getBehindB_4ceCc = i;
                if (composerStartRestartGroup.changed(iM265getBehindB_4ceCc)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((57344 & i2) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i3 & 32) != 0) {
                    if ((458752 & i2) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                    }
                    if ((374491 & i4) == 74898) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        } else {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        }
                        i10 = i4;
                        i11 = iM265getBehindB_4ceCc;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState17 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                        kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function18 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final android.view.SurfaceView invoke(android.content.Context context) {
                                android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function19 = function1;
                                androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState17;
                                function19.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$18 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(1187629681);
                        zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            final long j11112 = j2;
                            final boolean z11111110 = z3;
                            final boolean z11111111 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11112, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11112), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11112));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z11111110 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z11111111);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j11113 = j2;
                            final boolean z11111112 = z3;
                            final boolean z11111113 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11113, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11113), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11113));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z11111112 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z11111113);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function18, companion, androidExternalSurface_androidKt$AndroidExternalSurface$18, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        jM5970getZeroYbymL2g = j2;
                        z6 = z3;
                        modifier2 = companion;
                        z7 = z5;
                        i12 = i11;
                    } else {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        } else {
                            if (i13 != 0) {
                                companion = androidx.compose.ui.Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i14 != 0) {
                                z3 = true;
                            }
                            if ((i3 & 4) != 0) {
                                i4 &= -897;
                                jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                            }
                            if (i5 != 0) {
                                iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                            }
                            j2 = jM5970getZeroYbymL2g;
                            if (i7 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                        }
                        i10 = i4;
                        i11 = iM265getBehindB_4ceCc;
                        composerStartRestartGroup.endDefaults();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                        }
                        final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState18 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                        kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function19 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final android.view.SurfaceView invoke(android.content.Context context) {
                                android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                                kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function110 = function1;
                                androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState18;
                                function110.invoke(androidExternalSurfaceState);
                                surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                                return surfaceView;
                            }
                        };
                        androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$19 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.startReplaceableGroup(1187629681);
                        zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            final long j11114 = j2;
                            final boolean z11111114 = z3;
                            final boolean z11111115 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11114, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11114), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11114));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z11111114 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z11111115);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            final long j11115 = j2;
                            final boolean z11111116 = z3;
                            final boolean z11111117 = z5;
                            objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                    invoke2(surfaceView);
                                    return kotlin.Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(android.view.SurfaceView surfaceView) {
                                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11115, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                        surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11115), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11115));
                                    } else {
                                        surfaceView.getHolder().setSizeFromLayout();
                                    }
                                    surfaceView.getHolder().setFormat(z11111116 ? -1 : -3);
                                    int i16 = i11;
                                    if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(false);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                        surfaceView.setZOrderMediaOverlay(true);
                                    } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                        surfaceView.setZOrderOnTop(true);
                                    }
                                    surfaceView.setSecure(z11111117);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        composerStartRestartGroup.endReplaceableGroup();
                        androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function19, companion, androidExternalSurface_androidKt$AndroidExternalSurface$19, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        jM5970getZeroYbymL2g = j2;
                        z6 = z3;
                        modifier2 = companion;
                        z7 = z5;
                        i12 = i11;
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        final androidx.compose.ui.Modifier modifier11 = modifier2;
                        final long j11116 = jM5970getZeroYbymL2g;
                        scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                                androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier11, z6, j11116, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                            }
                        });
                    }
                }
                i9 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                i4 |= i9;
                if ((374491 & i4) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState19 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function110 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function111 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState19;
                            function111.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$110 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j11117 = j2;
                        final boolean z11111118 = z3;
                        final boolean z11111119 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11117, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11117), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11117));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z11111118 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z11111119);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j11118 = j2;
                        final boolean z111111110 = z3;
                        final boolean z111111111 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11118, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11118), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11118));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111111110 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111111111);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function110, companion, androidExternalSurface_androidKt$AndroidExternalSurface$110, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState110 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function111 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function112 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState110;
                            function112.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$111 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j11119 = j2;
                        final boolean z111111112 = z3;
                        final boolean z111111113 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11119, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11119), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11119));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111111112 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111111113);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j111110 = j2;
                        final boolean z111111114 = z3;
                        final boolean z111111115 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j111110, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j111110), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j111110));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111111114 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111111115);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function111, companion, androidExternalSurface_androidKt$AndroidExternalSurface$111, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier12 = modifier2;
                    final long j111111 = jM5970getZeroYbymL2g;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                            androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier12, z6, j111111, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i4 |= 24576;
            z4 = z2;
            if ((i3 & 32) != 0) {
                if ((458752 & i2) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if ((374491 & i4) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState111 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function112 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function113 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState111;
                            function113.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$112 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j111112 = j2;
                        final boolean z111111116 = z3;
                        final boolean z111111117 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j111112, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j111112), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j111112));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111111116 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111111117);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j111113 = j2;
                        final boolean z111111118 = z3;
                        final boolean z111111119 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j111113, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j111113), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j111113));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z111111118 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z111111119);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function112, companion, androidExternalSurface_androidKt$AndroidExternalSurface$112, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState112 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function113 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function114 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState112;
                            function114.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$113 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j111114 = j2;
                        final boolean z1111111110 = z3;
                        final boolean z1111111111 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j111114, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j111114), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j111114));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z1111111110 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1111111111);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j111115 = j2;
                        final boolean z1111111112 = z3;
                        final boolean z1111111113 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j111115, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j111115), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j111115));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z1111111112 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z1111111113);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function113, companion, androidExternalSurface_androidKt$AndroidExternalSurface$113, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier13 = modifier2;
                    final long j111116 = jM5970getZeroYbymL2g;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                            androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier13, z6, j111116, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i9 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i4 |= i9;
            if ((374491 & i4) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                i10 = i4;
                i11 = iM265getBehindB_4ceCc;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState113 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function114 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final android.view.SurfaceView invoke(android.content.Context context) {
                        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function115 = function1;
                        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState113;
                        function115.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$114 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(1187629681);
                zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j111117 = j2;
                    final boolean z1111111114 = z3;
                    final boolean z1111111115 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j111117, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j111117), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j111117));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111111114 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111111115);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j111118 = j2;
                    final boolean z1111111116 = z3;
                    final boolean z1111111117 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j111118, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j111118), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j111118));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111111116 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111111117);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function114, companion, androidExternalSurface_androidKt$AndroidExternalSurface$114, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                jM5970getZeroYbymL2g = j2;
                z6 = z3;
                modifier2 = companion;
                z7 = z5;
                i12 = i11;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                i10 = i4;
                i11 = iM265getBehindB_4ceCc;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState114 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function115 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final android.view.SurfaceView invoke(android.content.Context context) {
                        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function116 = function1;
                        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState114;
                        function116.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$115 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(1187629681);
                zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j111119 = j2;
                    final boolean z1111111118 = z3;
                    final boolean z1111111119 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j111119, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j111119), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j111119));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111111118 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111111119);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j1111110 = j2;
                    final boolean z11111111110 = z3;
                    final boolean z11111111111 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1111110, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1111110), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1111110));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z11111111110 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z11111111111);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function115, companion, androidExternalSurface_androidKt$AndroidExternalSurface$115, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                jM5970getZeroYbymL2g = j2;
                z6 = z3;
                modifier2 = companion;
                z7 = z5;
                i12 = i11;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier14 = modifier2;
                final long j1111111 = jM5970getZeroYbymL2g;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                        androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier14, z6, j1111111, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 3072;
        iM265getBehindB_4ceCc = i;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((57344 & i2) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i3 & 32) != 0) {
                if ((458752 & i2) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                }
                if ((374491 & i4) == 74898) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState115 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function116 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function117 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState115;
                            function117.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$116 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j1111112 = j2;
                        final boolean z11111111112 = z3;
                        final boolean z11111111113 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1111112, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1111112), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1111112));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z11111111112 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z11111111113);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j1111113 = j2;
                        final boolean z11111111114 = z3;
                        final boolean z11111111115 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1111113, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1111113), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1111113));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z11111111114 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z11111111115);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function116, companion, androidExternalSurface_androidKt$AndroidExternalSurface$116, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                } else {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    } else {
                        if (i13 != 0) {
                            companion = androidx.compose.ui.Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i14 != 0) {
                            z3 = true;
                        }
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                            jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        }
                        if (i5 != 0) {
                            iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                        }
                        j2 = jM5970getZeroYbymL2g;
                        if (i7 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                    }
                    i10 = i4;
                    i11 = iM265getBehindB_4ceCc;
                    composerStartRestartGroup.endDefaults();
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                    }
                    final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState116 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                    kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function117 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final android.view.SurfaceView invoke(android.content.Context context) {
                            android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                            kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function118 = function1;
                            androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState116;
                            function118.invoke(androidExternalSurfaceState);
                            surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                            return surfaceView;
                        }
                    };
                    androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$117 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.startReplaceableGroup(1187629681);
                    zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        final long j1111114 = j2;
                        final boolean z11111111116 = z3;
                        final boolean z11111111117 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1111114, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1111114), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1111114));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z11111111116 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z11111111117);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        final long j1111115 = j2;
                        final boolean z11111111118 = z3;
                        final boolean z11111111119 = z5;
                        objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                                invoke2(surfaceView);
                                return kotlin.Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(android.view.SurfaceView surfaceView) {
                                if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1111115, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                    surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1111115), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1111115));
                                } else {
                                    surfaceView.getHolder().setSizeFromLayout();
                                }
                                surfaceView.getHolder().setFormat(z11111111118 ? -1 : -3);
                                int i16 = i11;
                                if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(false);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                    surfaceView.setZOrderMediaOverlay(true);
                                } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                    surfaceView.setZOrderOnTop(true);
                                }
                                surfaceView.setSecure(z11111111119);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    composerStartRestartGroup.endReplaceableGroup();
                    androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function117, companion, androidExternalSurface_androidKt$AndroidExternalSurface$117, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                    if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                        androidx.compose.runtime.ComposerKt.traceEventEnd();
                    }
                    jM5970getZeroYbymL2g = j2;
                    z6 = z3;
                    modifier2 = companion;
                    z7 = z5;
                    i12 = i11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final androidx.compose.ui.Modifier modifier15 = modifier2;
                    final long j1111116 = jM5970getZeroYbymL2g;
                    scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                            androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier15, z6, j1111116, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                        }
                    });
                }
            }
            i9 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            i4 |= i9;
            if ((374491 & i4) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                i10 = i4;
                i11 = iM265getBehindB_4ceCc;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState117 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function118 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final android.view.SurfaceView invoke(android.content.Context context) {
                        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function119 = function1;
                        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState117;
                        function119.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$118 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(1187629681);
                zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j1111117 = j2;
                    final boolean z111111111110 = z3;
                    final boolean z111111111111 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1111117, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1111117), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1111117));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z111111111110 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z111111111111);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j1111118 = j2;
                    final boolean z111111111112 = z3;
                    final boolean z111111111113 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1111118, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1111118), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1111118));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z111111111112 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z111111111113);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function118, companion, androidExternalSurface_androidKt$AndroidExternalSurface$118, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                jM5970getZeroYbymL2g = j2;
                z6 = z3;
                modifier2 = companion;
                z7 = z5;
                i12 = i11;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                i10 = i4;
                i11 = iM265getBehindB_4ceCc;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState118 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function119 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final android.view.SurfaceView invoke(android.content.Context context) {
                        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function1110 = function1;
                        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState118;
                        function1110.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$119 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(1187629681);
                zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j1111119 = j2;
                    final boolean z111111111114 = z3;
                    final boolean z111111111115 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j1111119, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j1111119), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j1111119));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z111111111114 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z111111111115);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j11111110 = j2;
                    final boolean z111111111116 = z3;
                    final boolean z111111111117 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11111110, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11111110), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11111110));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z111111111116 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z111111111117);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function119, companion, androidExternalSurface_androidKt$AndroidExternalSurface$119, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                jM5970getZeroYbymL2g = j2;
                z6 = z3;
                modifier2 = companion;
                z7 = z5;
                i12 = i11;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier16 = modifier2;
                final long j11111111 = jM5970getZeroYbymL2g;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                        androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier16, z6, j11111111, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i4 |= 24576;
        z4 = z2;
        if ((i3 & 32) != 0) {
            if ((458752 & i2) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
            }
            if ((374491 & i4) == 74898) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                i10 = i4;
                i11 = iM265getBehindB_4ceCc;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState119 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function1110 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final android.view.SurfaceView invoke(android.content.Context context) {
                        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function1111 = function1;
                        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState119;
                        function1111.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$1110 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(1187629681);
                zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j11111112 = j2;
                    final boolean z111111111118 = z3;
                    final boolean z111111111119 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11111112, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11111112), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11111112));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z111111111118 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z111111111119);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j11111113 = j2;
                    final boolean z1111111111110 = z3;
                    final boolean z1111111111111 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11111113, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11111113), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11111113));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111111111110 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111111111111);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1110, companion, androidExternalSurface_androidKt$AndroidExternalSurface$1110, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                jM5970getZeroYbymL2g = j2;
                z6 = z3;
                modifier2 = companion;
                z7 = z5;
                i12 = i11;
            } else {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i14 != 0) {
                        z3 = true;
                    }
                    if ((i3 & 4) != 0) {
                        i4 &= -897;
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    }
                    if (i5 != 0) {
                        iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                    }
                    j2 = jM5970getZeroYbymL2g;
                    if (i7 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                }
                i10 = i4;
                i11 = iM265getBehindB_4ceCc;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
                }
                final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState1110 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
                kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function1111 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final android.view.SurfaceView invoke(android.content.Context context) {
                        android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function1112 = function1;
                        androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState1110;
                        function1112.invoke(androidExternalSurfaceState);
                        surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                        return surfaceView;
                    }
                };
                androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$1111 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.startReplaceableGroup(1187629681);
                zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    final long j11111114 = j2;
                    final boolean z1111111111112 = z3;
                    final boolean z1111111111113 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11111114, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11111114), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11111114));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111111111112 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111111111113);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    final long j11111115 = j2;
                    final boolean z1111111111114 = z3;
                    final boolean z1111111111115 = z5;
                    objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                            invoke2(surfaceView);
                            return kotlin.Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(android.view.SurfaceView surfaceView) {
                            if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11111115, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                                surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11111115), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11111115));
                            } else {
                                surfaceView.getHolder().setSizeFromLayout();
                            }
                            surfaceView.getHolder().setFormat(z1111111111114 ? -1 : -3);
                            int i16 = i11;
                            if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                                surfaceView.setZOrderOnTop(false);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                                surfaceView.setZOrderMediaOverlay(true);
                            } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                                surfaceView.setZOrderOnTop(true);
                            }
                            surfaceView.setSecure(z1111111111115);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                composerStartRestartGroup.endReplaceableGroup();
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1111, companion, androidExternalSurface_androidKt$AndroidExternalSurface$1111, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                jM5970getZeroYbymL2g = j2;
                z6 = z3;
                modifier2 = companion;
                z7 = z5;
                i12 = i11;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier17 = modifier2;
                final long j11111116 = jM5970getZeroYbymL2g;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                        androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier17, z6, j11111116, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                    }
                });
            }
        }
        i9 = androidx.profileinstaller.ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i4 |= i9;
        if ((374491 & i4) == 74898) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i13 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i14 != 0) {
                    z3 = true;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                }
                if (i5 != 0) {
                    iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                }
                j2 = jM5970getZeroYbymL2g;
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
            } else {
                if (i13 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i14 != 0) {
                    z3 = true;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                }
                if (i5 != 0) {
                    iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                }
                j2 = jM5970getZeroYbymL2g;
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
            }
            i10 = i4;
            i11 = iM265getBehindB_4ceCc;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
            }
            final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState1111 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
            kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function1112 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final android.view.SurfaceView invoke(android.content.Context context) {
                    android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                    kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function1113 = function1;
                    androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState1111;
                    function1113.invoke(androidExternalSurfaceState);
                    surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                    return surfaceView;
                }
            };
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$1112 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(android.view.SurfaceView surfaceView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                    invoke2(surfaceView);
                    return kotlin.Unit.INSTANCE;
                }
            };
            composerStartRestartGroup.startReplaceableGroup(1187629681);
            zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                final long j11111117 = j2;
                final boolean z1111111111116 = z3;
                final boolean z1111111111117 = z5;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                        if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11111117, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                            surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11111117), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11111117));
                        } else {
                            surfaceView.getHolder().setSizeFromLayout();
                        }
                        surfaceView.getHolder().setFormat(z1111111111116 ? -1 : -3);
                        int i16 = i11;
                        if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z1111111111117);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                final long j11111118 = j2;
                final boolean z1111111111118 = z3;
                final boolean z1111111111119 = z5;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                        if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11111118, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                            surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11111118), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11111118));
                        } else {
                            surfaceView.getHolder().setSizeFromLayout();
                        }
                        surfaceView.getHolder().setFormat(z1111111111118 ? -1 : -3);
                        int i16 = i11;
                        if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z1111111111119);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1112, companion, androidExternalSurface_androidKt$AndroidExternalSurface$1112, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            jM5970getZeroYbymL2g = j2;
            z6 = z3;
            modifier2 = companion;
            z7 = z5;
            i12 = i11;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i13 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i14 != 0) {
                    z3 = true;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                }
                if (i5 != 0) {
                    iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                }
                j2 = jM5970getZeroYbymL2g;
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
            } else {
                if (i13 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i14 != 0) {
                    z3 = true;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                    jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                }
                if (i5 != 0) {
                    iM265getBehindB_4ceCc = androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc();
                }
                j2 = jM5970getZeroYbymL2g;
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
            }
            i10 = i4;
            i11 = iM265getBehindB_4ceCc;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(640888974, i10, -1, "androidx.compose.foundation.AndroidExternalSurface (AndroidExternalSurface.android.kt:287)");
            }
            final androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceStateRememberAndroidExternalSurfaceState1112 = rememberAndroidExternalSurfaceState(composerStartRestartGroup, 0);
            kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView> function1113 = new kotlin.jvm.functions.Function1<android.content.Context, android.view.SurfaceView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final android.view.SurfaceView invoke(android.content.Context context) {
                    android.view.SurfaceView surfaceView = new android.view.SurfaceView(context);
                    kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function1114 = function1;
                    androidx.compose.foundation.AndroidExternalSurfaceState androidExternalSurfaceState = androidExternalSurfaceStateRememberAndroidExternalSurfaceState1112;
                    function1114.invoke(androidExternalSurfaceState);
                    surfaceView.getHolder().addCallback(androidExternalSurfaceState);
                    return surfaceView;
                }
            };
            androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2 androidExternalSurface_androidKt$AndroidExternalSurface$1113 = new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(android.view.SurfaceView surfaceView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                    invoke2(surfaceView);
                    return kotlin.Unit.INSTANCE;
                }
            };
            composerStartRestartGroup.startReplaceableGroup(1187629681);
            zChanged = composerStartRestartGroup.changed(j2) | composerStartRestartGroup.changed(z3) | composerStartRestartGroup.changed(i11) | composerStartRestartGroup.changed(z5);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                final long j11111119 = j2;
                final boolean z11111111111110 = z3;
                final boolean z11111111111111 = z5;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                        if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j11111119, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                            surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j11111119), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j11111119));
                        } else {
                            surfaceView.getHolder().setSizeFromLayout();
                        }
                        surfaceView.getHolder().setFormat(z11111111111110 ? -1 : -3);
                        int i16 = i11;
                        if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z11111111111111);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                final long j111111110 = j2;
                final boolean z11111111111112 = z3;
                final boolean z11111111111113 = z5;
                objRememberedValue = (kotlin.jvm.functions.Function1) new kotlin.jvm.functions.Function1<android.view.SurfaceView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.SurfaceView surfaceView) {
                        invoke2(surfaceView);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.SurfaceView surfaceView) {
                        if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j111111110, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g())) {
                            surfaceView.getHolder().setFixedSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j111111110), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j111111110));
                        } else {
                            surfaceView.getHolder().setSizeFromLayout();
                        }
                        surfaceView.getHolder().setFormat(z11111111111112 ? -1 : -3);
                        int i16 = i11;
                        if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m265getBehindB_4ceCc())) {
                            surfaceView.setZOrderOnTop(false);
                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m266getMediaOverlayB_4ceCc())) {
                            surfaceView.setZOrderMediaOverlay(true);
                        } else if (androidx.compose.foundation.AndroidExternalSurfaceZOrder.m261equalsimpl0(i16, androidx.compose.foundation.AndroidExternalSurfaceZOrder.INSTANCE.m267getOnTopB_4ceCc())) {
                            surfaceView.setZOrderOnTop(true);
                        }
                        surfaceView.setSecure(z11111111111113);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            composerStartRestartGroup.endReplaceableGroup();
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(function1113, companion, androidExternalSurface_androidKt$AndroidExternalSurface$1113, null, (kotlin.jvm.functions.Function1) objRememberedValue, composerStartRestartGroup, ((i10 << 3) & 112) | 384, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            jM5970getZeroYbymL2g = j2;
            z6 = z3;
            modifier2 = companion;
            z7 = z5;
            i12 = i11;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier18 = modifier2;
            final long j111111111 = jM5970getZeroYbymL2g;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidExternalSurface$4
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
                    androidx.compose.foundation.AndroidExternalSurface_androidKt.m269AndroidExternalSurface58FFMhA(modifier18, z6, j111111111, i12, z7, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
                }
            });
        }
    }

    private static final androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState rememberAndroidEmbeddedExternalSurfaceState(androidx.compose.runtime.Composer composer, int i) {
        composer.startReplaceableGroup(-1057437053);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "C(rememberAndroidEmbeddedExternalSurfaceState)384@15036L24,385@15072L55:AndroidExternalSurface.android.kt#71ulvw");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1057437053, i, -1, "androidx.compose.foundation.rememberAndroidEmbeddedExternalSurfaceState (AndroidExternalSurface.android.kt:383)");
        }
        composer.startReplaceableGroup(773894976);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
        composer.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
        java.lang.Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, composer));
            composer.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
            objRememberedValue = compositionScopedCoroutineScopeCanceller;
        }
        composer.endReplaceableGroup();
        kotlinx.coroutines.CoroutineScope coroutineScope = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) objRememberedValue).getCoroutineScope();
        composer.endReplaceableGroup();
        composer.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ComposerKt.sourceInformation(composer, "CC(remember):Composables.kt#9igjgp");
        java.lang.Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState(coroutineScope);
            composer.updateRememberedValue(objRememberedValue2);
        }
        composer.endReplaceableGroup();
        androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = (androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState) objRememberedValue2;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        composer.endReplaceableGroup();
        return androidEmbeddedExternalSurfaceState;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:76:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x012b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0138  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: AndroidEmbeddedExternalSurface-sv6N_fY, reason: not valid java name */
    public static final void m268AndroidEmbeddedExternalSurfacesv6N_fY(androidx.compose.ui.Modifier modifier, boolean z, long j, float[] fArr, final kotlin.jvm.functions.Function1<? super androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function1, androidx.compose.runtime.Composer composer, final int i, final int i2) {
        androidx.compose.ui.Modifier modifier2;
        int i3;
        boolean z2;
        long jM5970getZeroYbymL2g;
        int i4;
        int i5;
        androidx.compose.ui.Modifier.Companion companion;
        float[] fArr2;
        int i6;
        final long j2;
        final float[] fArr3;
        androidx.compose.runtime.ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        androidx.compose.runtime.Composer composerStartRestartGroup = composer.startRestartGroup(217541314);
        androidx.compose.runtime.ComposerKt.sourceInformation(composerStartRestartGroup, "C(AndroidEmbeddedExternalSurface)P(1!1,3:c#ui.unit.IntSize,4:c#ui.graphics.Matrix)455@18917L45,457@18968L796:AndroidExternalSurface.android.kt#71ulvw");
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 14) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 == 0) {
            if ((i & 112) == 0) {
                z2 = z;
                i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
            }
            if ((i & 896) == 0) {
                if ((i2 & 4) == 0) {
                    jM5970getZeroYbymL2g = j;
                    int i9 = composerStartRestartGroup.changed(jM5970getZeroYbymL2g) ? 256 : 128;
                    i3 |= i9;
                } else {
                    jM5970getZeroYbymL2g = j;
                }
                i3 |= i9;
            } else {
                jM5970getZeroYbymL2g = j;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                i3 |= 1024;
            }
            if ((i2 & 16) != 0) {
                i3 |= 24576;
            } else if ((57344 & i) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if (i4 == 8 || (46811 & i3) != 9362 || !composerStartRestartGroup.getSkipping()) {
                composerStartRestartGroup.startDefaults();
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i7 != 0) {
                        companion = androidx.compose.ui.Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i8 != 0) {
                        z2 = true;
                    }
                    if ((i2 & 4) != 0) {
                        jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                        i3 &= -897;
                    }
                    if (i4 != 0) {
                        fArr2 = null;
                    } else {
                        fArr2 = fArr;
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    fArr2 = fArr;
                    companion = modifier2;
                }
                i6 = i3;
                final boolean z3 = z2;
                final long j3 = jM5970getZeroYbymL2g;
                composerStartRestartGroup.endDefaults();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventStart(217541314, i6, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
                }
                final androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState = rememberAndroidEmbeddedExternalSurfaceState(composerStartRestartGroup, 0);
                final float[] fArr4 = fArr2;
                androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(new kotlin.jvm.functions.Function1<android.content.Context, android.view.TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final android.view.TextureView invoke(android.content.Context context) {
                        android.view.TextureView textureView = new android.view.TextureView(context);
                        androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState;
                        long j4 = j3;
                        kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function2 = function1;
                        androidEmbeddedExternalSurfaceState.m257setSurfaceSizeozmzZPI(j4);
                        function2.invoke(androidEmbeddedExternalSurfaceState);
                        textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                        return textureView;
                    }
                }, companion, new kotlin.jvm.functions.Function1<android.view.TextureView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.TextureView textureView) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.TextureView textureView) {
                        invoke2(textureView);
                        return kotlin.Unit.INSTANCE;
                    }
                }, null, new kotlin.jvm.functions.Function1<android.view.TextureView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.TextureView textureView) {
                        invoke2(textureView);
                        return kotlin.Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(android.view.TextureView textureView) {
                        android.graphics.Matrix matrix;
                        android.graphics.SurfaceTexture surfaceTexture;
                        if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j3, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                            surfaceTexture.setDefaultBufferSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j3), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j3));
                        }
                        androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState.m257setSurfaceSizeozmzZPI(j3);
                        textureView.setOpaque(z3);
                        float[] fArr5 = fArr4;
                        if (fArr5 != null) {
                            matrix = androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState.getMatrix();
                            androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3344setFromEL8BTi8(matrix, fArr5);
                        } else {
                            matrix = null;
                        }
                        textureView.setTransform(matrix);
                    }
                }, composerStartRestartGroup, ((i6 << 3) & 112) | 384, 8);
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                z2 = z3;
                j2 = j3;
                fArr3 = fArr2;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                fArr3 = fArr;
                companion = modifier2;
                j2 = jM5970getZeroYbymL2g;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final androidx.compose.ui.Modifier modifier3 = companion;
                final boolean z4 = z2;
                scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$4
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
                        androidx.compose.foundation.AndroidExternalSurface_androidKt.m268AndroidEmbeddedExternalSurfacesv6N_fY(modifier3, z4, j2, fArr3, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    }
                });
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                jM5970getZeroYbymL2g = j;
                if (composerStartRestartGroup.changed(jM5970getZeroYbymL2g)) {
                }
                i3 |= i9;
            } else {
                jM5970getZeroYbymL2g = j;
            }
            i3 |= i9;
        } else {
            jM5970getZeroYbymL2g = j;
        }
        i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 1024;
        }
        if ((i2 & 16) != 0) {
            i3 |= 24576;
        } else if ((57344 & i) == 0) {
            if (composerStartRestartGroup.changedInstance(function1)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        if (i4 == 8) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    fArr2 = null;
                } else {
                    fArr2 = fArr;
                }
            } else {
                if (i7 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    fArr2 = null;
                } else {
                    fArr2 = fArr;
                }
            }
            i6 = i3;
            final boolean z5 = z2;
            final long j4 = jM5970getZeroYbymL2g;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(217541314, i6, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
            }
            final androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState2 = rememberAndroidEmbeddedExternalSurfaceState(composerStartRestartGroup, 0);
            final float[] fArr5 = fArr2;
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(new kotlin.jvm.functions.Function1<android.content.Context, android.view.TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final android.view.TextureView invoke(android.content.Context context) {
                    android.view.TextureView textureView = new android.view.TextureView(context);
                    androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState2;
                    long j5 = j4;
                    kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function2 = function1;
                    androidEmbeddedExternalSurfaceState.m257setSurfaceSizeozmzZPI(j5);
                    function2.invoke(androidEmbeddedExternalSurfaceState);
                    textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                    return textureView;
                }
            }, companion, new kotlin.jvm.functions.Function1<android.view.TextureView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(android.view.TextureView textureView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.TextureView textureView) {
                    invoke2(textureView);
                    return kotlin.Unit.INSTANCE;
                }
            }, null, new kotlin.jvm.functions.Function1<android.view.TextureView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.TextureView textureView) {
                    invoke2(textureView);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(android.view.TextureView textureView) {
                    android.graphics.Matrix matrix;
                    android.graphics.SurfaceTexture surfaceTexture;
                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j4, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                        surfaceTexture.setDefaultBufferSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j4), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j4));
                    }
                    androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState2.m257setSurfaceSizeozmzZPI(j4);
                    textureView.setOpaque(z5);
                    float[] fArr6 = fArr5;
                    if (fArr6 != null) {
                        matrix = androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState2.getMatrix();
                        androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3344setFromEL8BTi8(matrix, fArr6);
                    } else {
                        matrix = null;
                    }
                    textureView.setTransform(matrix);
                }
            }, composerStartRestartGroup, ((i6 << 3) & 112) | 384, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            z2 = z5;
            j2 = j4;
            fArr3 = fArr2;
        } else {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    fArr2 = null;
                } else {
                    fArr2 = fArr;
                }
            } else {
                if (i7 != 0) {
                    companion = androidx.compose.ui.Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i8 != 0) {
                    z2 = true;
                }
                if ((i2 & 4) != 0) {
                    jM5970getZeroYbymL2g = androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g();
                    i3 &= -897;
                }
                if (i4 != 0) {
                    fArr2 = null;
                } else {
                    fArr2 = fArr;
                }
            }
            i6 = i3;
            final boolean z6 = z2;
            final long j5 = jM5970getZeroYbymL2g;
            composerStartRestartGroup.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(217541314, i6, -1, "androidx.compose.foundation.AndroidEmbeddedExternalSurface (AndroidExternalSurface.android.kt:454)");
            }
            final androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState3 = rememberAndroidEmbeddedExternalSurfaceState(composerStartRestartGroup, 0);
            final float[] fArr6 = fArr2;
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(new kotlin.jvm.functions.Function1<android.content.Context, android.view.TextureView>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final android.view.TextureView invoke(android.content.Context context) {
                    android.view.TextureView textureView = new android.view.TextureView(context);
                    androidx.compose.foundation.AndroidEmbeddedExternalSurfaceState androidEmbeddedExternalSurfaceState = androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState3;
                    long j6 = j5;
                    kotlin.jvm.functions.Function1<androidx.compose.foundation.AndroidExternalSurfaceScope, kotlin.Unit> function2 = function1;
                    androidEmbeddedExternalSurfaceState.m257setSurfaceSizeozmzZPI(j6);
                    function2.invoke(androidEmbeddedExternalSurfaceState);
                    textureView.setSurfaceTextureListener(androidEmbeddedExternalSurfaceState);
                    return textureView;
                }
            }, companion, new kotlin.jvm.functions.Function1<android.view.TextureView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(android.view.TextureView textureView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.TextureView textureView) {
                    invoke2(textureView);
                    return kotlin.Unit.INSTANCE;
                }
            }, null, new kotlin.jvm.functions.Function1<android.view.TextureView, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.view.TextureView textureView) {
                    invoke2(textureView);
                    return kotlin.Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(android.view.TextureView textureView) {
                    android.graphics.Matrix matrix;
                    android.graphics.SurfaceTexture surfaceTexture;
                    if (!androidx.compose.ui.unit.IntSize.m5963equalsimpl0(j5, androidx.compose.ui.unit.IntSize.INSTANCE.m5970getZeroYbymL2g()) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                        surfaceTexture.setDefaultBufferSize(androidx.compose.ui.unit.IntSize.m5965getWidthimpl(j5), androidx.compose.ui.unit.IntSize.m5964getHeightimpl(j5));
                    }
                    androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState3.m257setSurfaceSizeozmzZPI(j5);
                    textureView.setOpaque(z6);
                    float[] fArr7 = fArr6;
                    if (fArr7 != null) {
                        matrix = androidEmbeddedExternalSurfaceStateRememberAndroidEmbeddedExternalSurfaceState3.getMatrix();
                        androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3344setFromEL8BTi8(matrix, fArr7);
                    } else {
                        matrix = null;
                    }
                    textureView.setTransform(matrix);
                }
            }, composerStartRestartGroup, ((i6 << 3) & 112) | 384, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            z2 = z6;
            j2 = j5;
            fArr3 = fArr2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final androidx.compose.ui.Modifier modifier4 = companion;
            final boolean z7 = z2;
            scopeUpdateScopeEndRestartGroup.updateScope(new kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$4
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
                    androidx.compose.foundation.AndroidExternalSurface_androidKt.m268AndroidEmbeddedExternalSurfacesv6N_fY(modifier4, z7, j2, fArr3, function1, composer2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                }
            });
        }
    }
}
